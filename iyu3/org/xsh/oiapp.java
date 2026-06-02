package org.xsh;
import android.content.Context;
import android.widget.Toast;
import java.lang.CharSequence;
import java.lang.reflect.Method;
import java.lang.Exception;
import java.lang.Class;
import android.app.Application;
// Toast封装类 iyu v3 
public class oiapp
{
	/*text=内容、background=背景、width=宽度、height=高度、x=X轴、y=Y轴、paddingleft=左内边距、paddingtop=顶内边距、paddingright右内边距、paddingbottom=底内边距、layout_marginleft=左外边距、layout_margintop=顶外边距、layout_marginright=右外边距、layout_marginbottom=底外边距、
hint=提示字符、imeoptions=虚拟键盘按键状态、visibility=控件可视状态、checked=选项是否被选中、title=浏览器网页标题、url=浏览器网址、lastvisibleposition=列表滑动到项目位置的序号、count=列表项目总数、
selecteditem=获取下拉框选值、rating=评分当前数值、progress=控件当前进度数值、date=日期控件选值、time=时间控件选值、currentitem=获得滑动窗体界面序号、isdraweropen=侧滑是否界面展开状态、selectionstart=获取文本框光标开始位置、selectionend=获取文本框光标结束位置、
cangoback=是否存在可返回的网页、cangoforward=是否存在可前进的网页、collapsecolumns=表格布局获取指定列是否折叠、shrinkcolumns=表格布局获取指定的列是否可收缩、stretchcolumns=表格布局获取指定的列是否可拉伸、shrinkcolumnsall=表格布局获取指示是否所有的列都是可收缩的、
stretchcolumnsall=表格布局获取指示是否所有的列都是可拉伸的*/
	//【ug 获取控件属性】用法：(1为：控件ID，第二个参数为控件属性标识，然后赋值到变量)
	public static void ug(Activith activity, int id, String properties, Object assignVar)
	{
		View v = Activity.findViewById(id);
		if (properties.equals("text"))
		{
			assignVar = v.getText();
		}
		else if(properties.equals("hint")
		{
			assignVar = v.getHint();
		}
		else if(properties.equals("
	}
	//【us 设置控件属性】用法：(1为：控件ID，第二个参数为控件属性标识，第三个是需要设置的数据或变量)
	public static void us(Activity activity, int id, String proerties, Object assignVar)
	{
	}
	public static void utw()
	{
		/*
		【utw 弹出界面】
用法：（在原有的界面弹出界面）
s a = null
s b = "界面标题"
s c = "界面内容"
s d = "退出"
s e = "保存"
s f = "取消"

//三个按钮
//输入图标，输入标题，输入内容，输入按钮名称，输入按钮名称，输入按钮名称，输入是否点击弹窗以外界面是否关闭弹窗，输入赋值变量
utw(a, b, c, d, e, f, false, v)
{
syso("点击了确定")
}
else
{
syso("点击了保存")
}
else
{
syso("点击了取消")
}

//两个按钮
utw(a, b, c, d, e, false, v)
{
syso("点击了确定")
}
else
{
syso("点击了取消")
}

//一个按钮
utw(a, b, c, d, false, v)
{
syso("点击了确定")
}

//没有按钮
utw(a, b, c, false, v)


//将界面添加到弹窗界面上，直接将界面内容设为一个界面文件
s a = "界面标题"
s b = "a.iyu"
s c = "取消"
utw(null, a, b, c, false, v)
{
syso("点击了确定")
}

说明：
常用于询问用户当前的操作，弹窗展示内容。

赋值变量说明：
弹出界面需要设置一个赋值变量，用于自定义界面弹窗的操作。

【endutw 关闭弹出界面】
用法：
endutw()
		*/
	}
	//【utw 弹出界面】用法：（在原有的界面弹出界面）
	}
	public static void end(Activity activity)
	{
		activity.finish();
	}
	//【ends 显示桌面】
	public static void ends()
	{
		
	}
	// 【bfm 播放音频】
	public static void bfm()
	{
	
	}
	// 【ula 列表操作内容】用法：//输入数据列表对象，输入数据项...不限制数量。
	public static void ula()
	{
	
	}
	//【uls 列表显示内容】
	public static void uls()
	{
	}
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