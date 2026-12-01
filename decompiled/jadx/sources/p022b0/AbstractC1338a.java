package p022b0;

import android.util.Range;
import android.util.Size;
import java.util.List;
import p742y.C20286d0;

/* JADX INFO: renamed from: b0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1338a {
    /* JADX INFO: renamed from: a */
    public static AbstractC1338a m7168a(AbstractC1426u2 abstractC1426u2, int i10, Size size, C20286d0 c20286d0, List<InterfaceC1362e3.b> list, InterfaceC1420t0 interfaceC1420t0, Range<Integer> range) {
        return new C1343b(abstractC1426u2, i10, size, c20286d0, list, interfaceC1420t0, range);
    }

    /* JADX INFO: renamed from: b */
    public abstract List<InterfaceC1362e3.b> mo7169b();

    /* JADX INFO: renamed from: c */
    public abstract C20286d0 mo7170c();

    /* JADX INFO: renamed from: d */
    public abstract int mo7171d();

    /* JADX INFO: renamed from: e */
    public abstract InterfaceC1420t0 mo7172e();

    /* JADX INFO: renamed from: f */
    public abstract Size mo7173f();

    /* JADX INFO: renamed from: g */
    public abstract AbstractC1426u2 mo7174g();

    /* JADX INFO: renamed from: h */
    public abstract Range<Integer> mo7175h();

    /* JADX INFO: renamed from: i */
    public AbstractC1418s2 m7176i(InterfaceC1420t0 interfaceC1420t0) {
        AbstractC1418s2.a aVarMo7364d = AbstractC1418s2.m7576a(mo7173f()).mo7362b(mo7170c()).mo7364d(interfaceC1420t0);
        if (mo7175h() != null) {
            aVarMo7364d.mo7363c(mo7175h());
        }
        return aVarMo7364d.mo7361a();
    }
}
