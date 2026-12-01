package p409j8;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.blankj.utilcode.util.C8196h;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: j8.r */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ApplySharedPref"})
public final class C14796r {

    /* JADX INFO: renamed from: b */
    public static final Map<String, C14796r> f80538b = new HashMap();

    /* JADX INFO: renamed from: a */
    public SharedPreferences f80539a;

    public C14796r(String str, int i10) {
        this.f80539a = C8196h.m43469a().getSharedPreferences(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public static C14796r m76678a(String str) {
        return m76679b(str, 0);
    }

    /* JADX INFO: renamed from: b */
    public static C14796r m76679b(String str, int i10) {
        C14796r c14796r;
        if (m76680f(str)) {
            str = "spUtils";
        }
        Map<String, C14796r> map = f80538b;
        C14796r c14796r2 = map.get(str);
        if (c14796r2 != null) {
            return c14796r2;
        }
        synchronized (C14796r.class) {
            try {
                c14796r = map.get(str);
                if (c14796r == null) {
                    c14796r = new C14796r(str, i10);
                    map.put(str, c14796r);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c14796r;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m76680f(String str) {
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

    /* JADX INFO: renamed from: c */
    public long m76681c(String str, long j10) {
        return this.f80539a.getLong(str, j10);
    }

    /* JADX INFO: renamed from: d */
    public String m76682d(String str) {
        return m76683e(str, "");
    }

    /* JADX INFO: renamed from: e */
    public String m76683e(String str, String str2) {
        return this.f80539a.getString(str, str2);
    }

    /* JADX INFO: renamed from: g */
    public void m76684g(String str, long j10) {
        m76685h(str, j10, false);
    }

    /* JADX INFO: renamed from: h */
    public void m76685h(String str, long j10, boolean z10) {
        SharedPreferences sharedPreferences = this.f80539a;
        if (z10) {
            sharedPreferences.edit().putLong(str, j10).commit();
        } else {
            sharedPreferences.edit().putLong(str, j10).apply();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m76686i(String str, String str2) {
        m76687j(str, str2, false);
    }

    /* JADX INFO: renamed from: j */
    public void m76687j(String str, String str2, boolean z10) {
        SharedPreferences sharedPreferences = this.f80539a;
        if (z10) {
            sharedPreferences.edit().putString(str, str2).commit();
        } else {
            sharedPreferences.edit().putString(str, str2).apply();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m76688k(String str) {
        m76689l(str, false);
    }

    /* JADX INFO: renamed from: l */
    public void m76689l(String str, boolean z10) {
        SharedPreferences sharedPreferences = this.f80539a;
        if (z10) {
            sharedPreferences.edit().remove(str).commit();
        } else {
            sharedPreferences.edit().remove(str).apply();
        }
    }
}
