package dj;

import android.app.Application;
import android.content.SharedPreferences;
import com.baidu.p057b.C3582i;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: dj.j */
/* JADX INFO: loaded from: classes2.dex */
public class C13124j {

    /* JADX INFO: renamed from: b */
    public static final Map<String, C13124j> f73820b = new HashMap();

    /* JADX INFO: renamed from: a */
    public SharedPreferences f73821a;

    public C13124j(String str, int i10) {
        this.f73821a = m70555a().getSharedPreferences(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public static Application m70555a() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("getApplication", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
            if (objInvoke != null) {
                return (Application) objInvoke;
            }
            throw new NullPointerException("u should init first");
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

    /* JADX INFO: renamed from: b */
    public static C13124j m70556b(String str) {
        return m70557c(str, 0);
    }

    /* JADX INFO: renamed from: c */
    public static C13124j m70557c(String str, int i10) {
        C13124j c13124j;
        if (m70559e(str)) {
            str = "spUtils";
        }
        Map<String, C13124j> map = f73820b;
        C13124j c13124j2 = map.get(str);
        if (c13124j2 != null) {
            return c13124j2;
        }
        synchronized (C13124j.class) {
            try {
                c13124j = map.get(str);
                if (c13124j == null) {
                    c13124j = new C13124j(str, i10);
                    map.put(str, c13124j);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c13124j;
    }

    /* JADX INFO: renamed from: d */
    public static C13124j m70558d() {
        return m70556b("PictureSpUtils");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m70559e(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isWhitespace(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public void m70560f(String str, String str2) {
        m70561g(str, str2, false);
    }

    /* JADX INFO: renamed from: g */
    public void m70561g(String str, String str2, boolean z10) {
        SharedPreferences sharedPreferences = this.f73821a;
        if (z10) {
            sharedPreferences.edit().putString(str, str2).commit();
        } else {
            sharedPreferences.edit().putString(str, str2).apply();
        }
    }
}
