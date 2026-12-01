package p278d8;

import android.app.Application;
import android.content.Context;
import com.baidu.p057b.C3582i;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: d8.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13032i {

    /* JADX INFO: renamed from: a */
    public static Application f73499a;

    /* JADX INFO: renamed from: a */
    public static Application m70189a() {
        Application application = f73499a;
        return application != null ? application : m70192d();
    }

    /* JADX INFO: renamed from: b */
    public static void m70190b(Application application) {
        if (f73499a == null) {
            if (application == null) {
                f73499a = m70192d();
            } else {
                f73499a = application;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m70191c(Context context) {
        if (context == null) {
            m70190b(m70192d());
        } else {
            m70190b((Application) context.getApplicationContext());
        }
    }

    /* JADX INFO: renamed from: d */
    public static Application m70192d() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("getApplication", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
            if (objInvoke == null) {
                throw new NullPointerException("u should init first");
            }
            m70190b((Application) objInvoke);
            return f73499a;
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
            C3582i.m15514a("u should init first");
            return null;
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            C3582i.m15514a("u should init first");
            return null;
        } catch (NoSuchMethodException e12) {
            e12.printStackTrace();
            C3582i.m15514a("u should init first");
            return null;
        } catch (InvocationTargetException e13) {
            e13.printStackTrace();
            C3582i.m15514a("u should init first");
            return null;
        }
    }
}
