package p566q1;

import android.os.Build;
import android.os.ext.SdkExtensions;
import com.p259uc.crashsdk.export.CrashStatKey;
import java.util.Locale;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: q1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17531a {

    /* JADX INFO: renamed from: a */
    public static final C17531a f89341a = new C17531a();

    /* JADX INFO: renamed from: b */
    public static final int f89342b;

    /* JADX INFO: renamed from: c */
    public static final int f89343c;

    /* JADX INFO: renamed from: d */
    public static final int f89344d;

    /* JADX INFO: renamed from: e */
    public static final int f89345e;

    /* JADX INFO: renamed from: q1.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f89346a = new a();

        /* JADX INFO: renamed from: a */
        public final int m85566a(int i10) {
            return SdkExtensions.getExtensionVersion(i10);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f89342b = i10 >= 30 ? a.f89346a.m85566a(30) : 0;
        f89343c = i10 >= 30 ? a.f89346a.m85566a(31) : 0;
        f89344d = i10 >= 30 ? a.f89346a.m85566a(33) : 0;
        f89345e = i10 >= 30 ? a.f89346a.m85566a(CrashStatKey.STATS_REPORT_FINISHED) : 0;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m85562a(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (C15526s.m79938b("REL", str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        upperCase.getClass();
        String upperCase2 = str.toUpperCase(locale);
        upperCase2.getClass();
        return upperCase.compareTo(upperCase2) >= 0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m85563b() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return true;
        }
        if (i10 < 30) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        str.getClass();
        return m85562a("S", str);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m85564c() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            return true;
        }
        if (i10 < 33) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        str.getClass();
        return m85562a("UpsideDownCake", str);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m85565d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            return true;
        }
        if (i10 < 34) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        str.getClass();
        return m85562a("VanillaIceCream", str);
    }
}
