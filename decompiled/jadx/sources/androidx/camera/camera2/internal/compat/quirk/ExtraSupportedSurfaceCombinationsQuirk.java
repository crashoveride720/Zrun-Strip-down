package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p022b0.AbstractC1426u2;
import p022b0.C1422t2;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final C1422t2 f2809a = m2910c();

    /* JADX INFO: renamed from: b */
    public static final C1422t2 f2810b = m2911d();

    /* JADX INFO: renamed from: c */
    public static final Set<String> f2811c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO"));

    /* JADX INFO: renamed from: d */
    public static final Set<String> f2812d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26"));

    /* JADX INFO: renamed from: c */
    public static C1422t2 m2910c() {
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.YUV;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, AbstractC1426u2.a.VGA));
        c1422t2.m7588a(AbstractC1426u2.m7596a(AbstractC1426u2.b.PRIV, AbstractC1426u2.a.PREVIEW));
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, AbstractC1426u2.a.MAXIMUM));
        return c1422t2;
    }

    /* JADX INFO: renamed from: d */
    public static C1422t2 m2911d() {
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.PRIV;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, AbstractC1426u2.a.PREVIEW));
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, AbstractC1426u2.a.VGA));
        c1422t2.m7588a(AbstractC1426u2.m7596a(AbstractC1426u2.b.YUV, AbstractC1426u2.a.MAXIMUM));
        return c1422t2;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m2912g() {
        String str = Build.DEVICE;
        return "heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m2913h() {
        return m2912g() || m2914i() || m2915j();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m2914i() {
        if (!"google".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return f2811c.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m2915j() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator<String> it = f2812d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public List<C1422t2> m2916e(String str) {
        if (m2912g()) {
            return m2917f(str);
        }
        return (m2914i() || m2915j()) ? Collections.singletonList(f2810b) : Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: f */
    public final List<C1422t2> m2917f(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("1")) {
            arrayList.add(f2809a);
        }
        return arrayList;
    }
}
