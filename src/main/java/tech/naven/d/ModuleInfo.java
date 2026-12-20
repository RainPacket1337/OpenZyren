package tech.naven.d;

import a.ModuleCategory;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface ModuleInfo {
   String b();

   String c();

   ModuleCategory d();
}
