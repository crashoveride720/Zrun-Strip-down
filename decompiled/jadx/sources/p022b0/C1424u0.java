package p022b0;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import p742y.C20303h1;

/* JADX INFO: renamed from: b0.u0 */
/* JADX INFO: loaded from: classes.dex */
public class C1424u0 {

    /* JADX INFO: renamed from: a */
    public static final Set<EnumC1415s> f6561a = Collections.unmodifiableSet(EnumSet.of(EnumC1415s.PASSIVE_FOCUSED, EnumC1415s.PASSIVE_NOT_FOCUSED, EnumC1415s.LOCKED_FOCUSED, EnumC1415s.LOCKED_NOT_FOCUSED));

    /* JADX INFO: renamed from: b */
    public static final Set<EnumC1423u> f6562b = Collections.unmodifiableSet(EnumSet.of(EnumC1423u.CONVERGED, EnumC1423u.UNKNOWN));

    /* JADX INFO: renamed from: c */
    public static final Set<EnumC1407q> f6563c;

    /* JADX INFO: renamed from: d */
    public static final Set<EnumC1407q> f6564d;

    static {
        EnumC1407q enumC1407q = EnumC1407q.CONVERGED;
        EnumC1407q enumC1407q2 = EnumC1407q.FLASH_REQUIRED;
        EnumC1407q enumC1407q3 = EnumC1407q.UNKNOWN;
        Set<EnumC1407q> setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(enumC1407q, enumC1407q2, enumC1407q3));
        f6563c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(enumC1407q2);
        enumSetCopyOf.remove(enumC1407q3);
        f6564d = Collections.unmodifiableSet(enumSetCopyOf);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7592a(InterfaceC1431w interfaceC1431w, boolean z10) {
        boolean z11 = interfaceC1431w.mo3173i() == EnumC1411r.OFF || interfaceC1431w.mo3173i() == EnumC1411r.UNKNOWN || f6561a.contains(interfaceC1431w.mo3171g());
        boolean z12 = interfaceC1431w.mo3170f() == EnumC1403p.OFF;
        boolean z13 = !z10 ? !(z12 || f6563c.contains(interfaceC1431w.mo3174j())) : !(z12 || f6564d.contains(interfaceC1431w.mo3174j()));
        boolean z14 = interfaceC1431w.mo3168d() == EnumC1419t.OFF || f6562b.contains(interfaceC1431w.mo3172h());
        C20303h1.m95784a("ConvergenceUtils", "checkCaptureResult, AE=" + interfaceC1431w.mo3174j() + " AF =" + interfaceC1431w.mo3171g() + " AWB=" + interfaceC1431w.mo3172h());
        return z11 && z13 && z14;
    }
}
