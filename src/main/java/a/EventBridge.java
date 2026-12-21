package a;

import tech.naven.c.a.Subscribe;

public final class EventBridge {
   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      DispatchEventBus.a.a((DispatchEvent)(new PlayerUpdateDispatchEvent()));
   }

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      MovementInputDispatchEvent localMovementInputDispatchEvent = new MovementInputDispatchEvent(paramMoveInputEvent.getForward(), paramMoveInputEvent.getStrafe(), paramMoveInputEvent.isJumping(), paramMoveInputEvent.isSneaking());
      DispatchEventBus.a.a((DispatchEvent)localMovementInputDispatchEvent);
      paramMoveInputEvent.setForward(localMovementInputDispatchEvent.getForward());
      paramMoveInputEvent.setStrafe(localMovementInputDispatchEvent.getStrafe());
      paramMoveInputEvent.setJumping(localMovementInputDispatchEvent.isJumping());
      paramMoveInputEvent.setSneaking(localMovementInputDispatchEvent.isSneaking());
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      PacketDispatchEvent localPacketDispatchEvent = new PacketDispatchEvent(paramMonitoredPacketEvent.getPhase() == EventPhase.SEND ? PacketDirection.SEND : PacketDirection.RECEIVE, paramMonitoredPacketEvent.getPacket());
      DispatchEventBus.a.a((DispatchEvent)localPacketDispatchEvent);
      if (localPacketDispatchEvent.isConsumed()) {
         paramMonitoredPacketEvent.setCancelled(true);
      }
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      DispatchEventBus.a.a((DispatchEvent)(new TickDispatchEvent()));
   }
}
