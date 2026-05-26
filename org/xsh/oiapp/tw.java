package org.xsh.oiapp;
import android.content.Context;
import android.widget.Toast;
import java.lang.CharSequence;
import java.lang.reflect.Method;
import java.lang.Exception;
import java.lang.Class;
import android.app.Application;
// Toast封装类 iyu v3 
public class tw{
  public static void tw(CharSequence message)
  {
    Context context = getAppContextByReflect();
    Toast.makeText(context,message,Toast.LENGTH_SHORT).show();
  }
  public static void tw(CharSequence message, int length)
  {
    Context context = getAppContextByReflect();
    if (length == 0)
    {
      Toast.makeText(context,message,Toast.LENGTH_SHORT).show();
    }
  else if (length == 1)
    {
      Toast.makeText(context,message,Toast.LENGTH_LONG).show();
    }
  }
  public static Context getAppContextByReflect() {
    try {
      // 方法1: 使用 ActivityThread 的 currentApplication 方法 (API 1+)
      Class<?> activityThreadClass = Class.forName("android.app.ActivityThread");
      Method currentApplicationMethod = activityThreadClass.getMethod("currentApplication");
      Application app = (Application) currentApplicationMethod.invoke(null);
      if (app != null) {
        return app.getApplicationContext(); // 或者直接 return app;
      }

      // 方法2: 备选，使用 AppGlobals.getInitialApplication() (API 14+ 更可靠)
      Class<?> appGlobalsClass = Class.forName("android.app.AppGlobals");
      Method getInitialAppMethod = appGlobalsClass.getMethod("getInitialApplication");
      return (Application) getInitialAppMethod.invoke(null);
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }
}