import a.Event;
import a.EventBus;
import a.PolygonClipper;
import navenlib.a.a.MessagePack;
import navenlib.a.a.MessageBufferPacker;
import navenlib.a.a.MessageUnpacker;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;
import java.nio.file.*;
import java.util.*;

public class SemanticSmoke {
    public static final class Probe implements Event {}
    public static final class Listener {
        int count;
        @Subscribe public void onProbe(Probe event) { count++; }
    }
    private static float[] polygon(int vertices,float radius){
        float[] points=new float[vertices*2];
        for(int i=0;i<vertices;i++){
            double angle=2*Math.PI*i/vertices;
            points[2*i]=radius*(float)Math.cos(angle);
            points[2*i+1]=radius*(float)Math.sin(angle);
        }
        return points;
    }
    public static void main(String[] args) throws Exception {
        for(int count:new int[]{4,63,64,65,184,256}){
            PolygonClipper.beginMask(false);
            PolygonClipper.setMaskPolygon(polygon(count,10));
            PolygonClipper.beginClip(true);
            float[] inside=polygon(count,5);
            if(PolygonClipper.clipPolygon(inside)!=inside)throw new AssertionError("inside polygon");
            float[] clipped=PolygonClipper.clipPolygon(polygon(count,20));
            if(clipped==null||clipped.length<6)throw new AssertionError("clip");
            PolygonClipper.reset();
        }
        System.out.println("PASS: polygon clipping regression (512 float coordinates)");
        EventBus bus=new EventBus();Listener listener=new Listener();
        bus.register(listener);bus.post(new Probe());bus.unregister(listener);bus.post(new Probe());
        if(listener.count!=1)throw new AssertionError("EventBus dispatch: "+listener.count);
        System.out.println("PASS: EventBus register, dispatch, unregister");
        byte[] payload;
        try(MessageBufferPacker packer=MessagePack.newDefaultBufferPacker()){
            packer.packArrayHeader(3).packString("OpenZyren").packInt(368).packBoolean(true);
            payload=packer.toByteArray();
        }
        try(MessageUnpacker unpacker=MessagePack.newDefaultUnpacker(payload)){
            if(unpacker.unpackArrayHeader()!=3||!unpacker.unpackString().equals("OpenZyren")||
                 unpacker.unpackInt()!=368||!unpacker.unpackBoolean())throw new AssertionError("MessagePack roundtrip");
        }
        System.out.println("PASS: MessagePack roundtrip");
        int loaded=0, modules=0;List<String> failed=new ArrayList<>();
        for(String row:Files.readAllLines(Path.of(args[0])).subList(1,477)){
            String[] cols=row.split("\t",-1);
            String name=cols[3].replace('/','.');
            try{
                Class<?> type=Class.forName(name,false,SemanticSmoke.class.getClassLoader());loaded++;
                if(type.isAnnotationPresent(ModuleInfo.class)){
                    ModuleInfo info=type.getAnnotation(ModuleInfo.class);
                    if(info.name().isBlank()||info.category()==null)throw new AssertionError("Module annotation "+name);
                    modules++;
                }
            } catch(Throwable error){failed.add(name+": "+error);}
        }
        System.out.println("Loaded class symbols without initialization: "+loaded+"/476; module annotations="+modules);
        if(!failed.isEmpty()){failed.forEach(System.out::println);throw new AssertionError("Class linkage");}
        if(modules!=66)throw new AssertionError("Module annotation count");
    }
}
