package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class InvalidVideoProfilesQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f2822a = Arrays.asList("pixel 4", "pixel 4a", "pixel 4a (5g)", "pixel 4 xl", "pixel 5", "pixel 5a", "pixel 6", "pixel 6a", "pixel 6 pro", "pixel 7", "pixel 7 pro");

    /* JADX INFO: renamed from: b */
    public static final List<String> f2823b = Arrays.asList("cph2417", "cph2451");

    /* JADX INFO: renamed from: c */
    public static final List<String> f2824c = Arrays.asList("cph2437", "cph2525", "pht110");

    /* JADX INFO: renamed from: c */
    public static boolean m2939c() {
        return Build.VERSION.SDK_INT == 33;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2940d() {
        return m2941e() && m2939c();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2941e() {
        return f2823b.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m2942f() {
        return m2943g() && m2939c();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m2943g() {
        return f2824c.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m2944h() {
        return m2951o() || m2949m();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m2945i() {
        return m2946j() && m2944h();
    }

    /* JADX INFO: renamed from: j */
    public static boolean m2946j() {
        return f2822a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* JADX INFO: renamed from: k */
    public static boolean m2947k() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && m2951o();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m2948l() {
        String str = Build.BRAND;
        if ("redmi".equalsIgnoreCase(str) || "xiaomi".equalsIgnoreCase(str)) {
            return m2950n() || m2951o();
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m2949m() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("td1a");
    }

    /* JADX INFO: renamed from: n */
    public static boolean m2950n() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tkq1");
    }

    /* JADX INFO: renamed from: o */
    public static boolean m2951o() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a");
    }

    /* JADX INFO: renamed from: p */
    public static boolean m2952p() {
        return m2947k() || m2945i() || m2948l() || m2940d() || m2942f();
    }
}
