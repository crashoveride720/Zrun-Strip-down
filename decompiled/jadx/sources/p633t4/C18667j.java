package p633t4;

import android.util.SparseArray;
import androidx.media3.common.C1072a;
import com.qix.library.command.CommandCode;
import java.util.ArrayList;
import java.util.List;
import kg.AbstractC15407z;
import p631t2.C18615i0;
import p631t2.C18616j;

/* JADX INFO: renamed from: t4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C18667j implements InterfaceC18672l0.c {

    /* JADX INFO: renamed from: a */
    public final int f94699a;

    /* JADX INFO: renamed from: b */
    public final List<C1072a> f94700b;

    public C18667j(int i10) {
        this(i10, AbstractC15407z.m79719C());
    }

    @Override // p633t4.InterfaceC18672l0.c
    /* JADX INFO: renamed from: a */
    public SparseArray<InterfaceC18672l0> mo90576a() {
        return new SparseArray<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0059  */
    @Override // p633t4.InterfaceC18672l0.c
    /* JADX INFO: renamed from: b */
    public InterfaceC18672l0 mo90577b(int i10, InterfaceC18672l0.b bVar) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new C18688y(new C18683t(bVar.f94758b, bVar.m90611a(), "video/mp2t"));
            }
            if (i10 == 21) {
                return new C18688y(new C18681r("video/mp2t"));
            }
            if (i10 == 27) {
                if (m90581f(4)) {
                    return null;
                }
                return new C18688y(new C18679p(m90578c(bVar), m90581f(1), m90581f(8), "video/mp2t"));
            }
            if (i10 == 36) {
                return new C18688y(new C18680q(m90578c(bVar), "video/mp2t"));
            }
            if (i10 == 45) {
                return new C18688y(new C18684u("video/mp2t"));
            }
            if (i10 == 89) {
                return new C18688y(new C18671l(bVar.f94760d, "video/mp2t"));
            }
            if (i10 == 172) {
                return new C18688y(new C18659f(bVar.f94758b, bVar.m90611a(), "video/mp2t"));
            }
            if (i10 == 257) {
                return new C18658e0(new C18687x("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i10 != 138) {
                if (i10 == 139) {
                    return new C18688y(new C18669k(bVar.f94758b, bVar.m90611a(), 5408, "video/mp2t"));
                }
                switch (i10) {
                    case 15:
                        if (m90581f(2)) {
                            return null;
                        }
                        return new C18688y(new C18665i(false, bVar.f94758b, bVar.m90611a(), "video/mp2t"));
                    case 16:
                        return new C18688y(new C18677o(m90579d(bVar), "video/mp2t"));
                    case 17:
                        if (m90581f(2)) {
                            return null;
                        }
                        return new C18688y(new C18682s(bVar.f94758b, bVar.m90611a(), "video/mp2t"));
                    default:
                        switch (i10) {
                            case 128:
                                break;
                            case 129:
                                return new C18688y(new C18653c(bVar.f94758b, bVar.m90611a(), "video/mp2t"));
                            case 130:
                                if (!m90581f(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 134:
                                        if (m90581f(16)) {
                                            return null;
                                        }
                                        return new C18658e0(new C18687x("application/x-scte35", "video/mp2t"));
                                    case 135:
                                        return new C18688y(new C18653c(bVar.f94758b, bVar.m90611a(), "video/mp2t"));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new C18688y(new C18669k(bVar.f94758b, bVar.m90611a(), 4096, "video/mp2t"));
        }
        return new C18688y(new C18675n(m90579d(bVar), "video/mp2t"));
    }

    /* JADX INFO: renamed from: c */
    public final C18662g0 m90578c(InterfaceC18672l0.b bVar) {
        return new C18662g0(m90580e(bVar), "video/mp2t");
    }

    /* JADX INFO: renamed from: d */
    public final C18678o0 m90579d(InterfaceC18672l0.b bVar) {
        return new C18678o0(m90580e(bVar), "video/mp2t");
    }

    /* JADX INFO: renamed from: e */
    public final List<C1072a> m90580e(InterfaceC18672l0.b bVar) {
        String str;
        int i10;
        if (m90581f(32)) {
            return this.f94700b;
        }
        C18615i0 c18615i0 = new C18615i0(bVar.f94761e);
        List<C1072a> arrayList = this.f94700b;
        while (c18615i0.m90111a() > 0) {
            int iM90096L = c18615i0.m90096L();
            int iM90120g = c18615i0.m90120g() + c18615i0.m90096L();
            if (iM90096L == 134) {
                arrayList = new ArrayList<>();
                int iM90096L2 = c18615i0.m90096L() & 31;
                for (int i11 = 0; i11 < iM90096L2; i11++) {
                    String strM90093I = c18615i0.m90093I(3);
                    int iM90096L3 = c18615i0.m90096L();
                    boolean z10 = (iM90096L3 & 128) != 0;
                    if (z10) {
                        i10 = iM90096L3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bM90096L = (byte) c18615i0.m90096L();
                    c18615i0.m90114b0(1);
                    arrayList.add(new C1072a.b().m5489y0(str).m5478n0(strM90093I).m5455Q(i10).m5475k0(z10 ? C18616j.m90151g((bM90096L & CommandCode.COMMAND_SET_NOTIFY) != 0) : null).m5454P());
                }
            }
            c18615i0.m90112a0(iM90120g);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m90581f(int i10) {
        return (i10 & this.f94699a) != 0;
    }

    public C18667j(int i10, List<C1072a> list) {
        this.f94699a = i10;
        this.f94700b = list;
    }
}
