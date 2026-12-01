package com.baidu.mshield.p102x0.p109h;

import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.mshield.p088b.p093e.C4141c;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.baidu.mshield.x0.h.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4192b {

    /* JADX INFO: renamed from: com.baidu.mshield.x0.h.b$a */
    public static class a extends Handler {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String[] f20823a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper, String[] strArr) {
            super(looper);
            this.f20823a = strArr;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
                Field declaredField = cls.getDeclaredField("mInstrumentation");
                declaredField.setAccessible(true);
                this.f20823a[0] = declaredField.get(objInvoke).getClass().getCanonicalName();
                Method declaredMethod = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", null);
                declaredMethod.setAccessible(true);
                this.f20823a[1] = declaredMethod.invoke(null, null).getClass().getCanonicalName();
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m18350a(Context context) {
        String[] strArr = new String[2];
        try {
            if (C4179d.m18272a(context, "plc94", false)) {
                return strArr;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            a aVar = new a(context.getMainLooper(), strArr);
            aVar.sendEmptyMessage(1);
            while (System.currentTimeMillis() - jCurrentTimeMillis < 100) {
                Thread.sleep(10L);
                if (TextUtils.isEmpty(strArr[0]) && TextUtils.isEmpty(strArr[1])) {
                    break;
                }
            }
            aVar.removeCallbacksAndMessages(null);
            C4134a.m17967b(" spend time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "");
            return strArr;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return strArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18351b(Context context) {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = objInvoke.getClass().getDeclaredField("mPackages");
            boolean z10 = true;
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objInvoke);
            if (map == null || map.size() <= 0) {
                return "";
            }
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : map.keySet()) {
                String string = obj.toString();
                if (obj.toString().length() > 1 && !string.equals(context.getPackageName()) && !string.endsWith("android.webview") && !string.startsWith("com.baidu.")) {
                    context.getPackageManager().getApplicationInfo(obj.toString(), 0);
                    File file = new File("/data/data" + WatchConstant.FAT_FS_ROOT + obj.toString());
                    if (file.exists() && file.canWrite()) {
                        arrayList.add(obj.toString());
                    }
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : arrayList) {
                if (!z10) {
                    stringBuffer.append(";");
                }
                stringBuffer.append(str);
                z10 = false;
            }
            return stringBuffer.toString();
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m18352c(Context context) {
        try {
            Class clsM17995c = C4139a.m17995c(context);
            if (clsM17995c != null) {
                return clsM17995c.getMethod("getService", String.class).invoke(clsM17995c.newInstance(), "phone").getClass().getCanonicalName();
            }
            return null;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static List<String> m18353d(Context context) {
        try {
            List<String> listM18347a = m18347a(context, C4179d.m18289f());
            if (listM18347a != null && listM18347a.size() > 0) {
                Iterator<String> it = listM18347a.iterator();
                while (it.hasNext()) {
                    C4134a.m17967b("vpn app:" + it.next());
                }
            }
            return listM18347a;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m18354e(Context context) {
        int callingUid;
        try {
            String strM18352c = m18352c(context);
            String[] strArrM18350a = m18350a(context);
            try {
                callingUid = Binder.getCallingUid();
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
                callingUid = 0;
            }
            int length = String.valueOf(callingUid).length();
            if (m18349a(strArrM18350a) && m18348a(strM18352c) && length < 6) {
                return 1;
            }
            if (!(m18349a(strArrM18350a) && m18348a(strM18352c)) && length >= 6) {
                return 2;
            }
            if (m18349a(strArrM18350a) && m18348a(strM18352c) && length >= 6) {
                return 3;
            }
        } catch (Throwable th3) {
            C4179d.m18270a(th3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18349a(String[] strArr) {
        if (strArr == null) {
            return false;
        }
        try {
            String str = strArr[0];
            if (str != null && !str.equals("android.app.Instrumentation")) {
                return true;
            }
            String str2 = strArr[1];
            if (str2 != null && !str2.equals("android.app.ActivityManagerProxy")) {
                return true;
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18348a(String str) {
        try {
            return (TextUtils.isEmpty(str) || "android.os.BinderProxy".equals(str)) ? false : true;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m18347a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (C4141c.m17999a(context, string, 0) != null) {
                    arrayList.add(string);
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return null;
        }
    }
}
