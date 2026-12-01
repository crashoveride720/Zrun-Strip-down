package p368hc;

import android.util.SparseArray;
import com.qix.library.command.CommandCode;
import java.util.ArrayList;
import java.util.List;
import kg.AbstractC15407z;
import p456ld.C15681b0;
import p456ld.C15686e;
import p640tb.C18822o1;

/* JADX INFO: renamed from: hc.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C14222j implements InterfaceC14221i0.c {

    /* JADX INFO: renamed from: a */
    public final int f78490a;

    /* JADX INFO: renamed from: b */
    public final List<C18822o1> f78491b;

    public C14222j(int i10) {
        this(i10, AbstractC15407z.m79719C());
    }

    @Override // p368hc.InterfaceC14221i0.c
    /* JADX INFO: renamed from: a */
    public SparseArray<InterfaceC14221i0> mo74781a() {
        return new SparseArray<>();
    }

    @Override // p368hc.InterfaceC14221i0.c
    /* JADX INFO: renamed from: b */
    public InterfaceC14221i0 mo74782b(int i10, InterfaceC14221i0.b bVar) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new C14237w(new C14234t(bVar.f78482b));
            }
            if (i10 == 21) {
                return new C14237w(new C14232r());
            }
            if (i10 == 27) {
                if (m74790f(4)) {
                    return null;
                }
                return new C14237w(new C14230p(m74787c(bVar), m74790f(1), m74790f(8)));
            }
            if (i10 == 36) {
                return new C14237w(new C14231q(m74787c(bVar)));
            }
            if (i10 == 89) {
                return new C14237w(new C14226l(bVar.f78483c));
            }
            if (i10 != 138) {
                if (i10 == 172) {
                    return new C14237w(new C14214f(bVar.f78482b));
                }
                if (i10 == 257) {
                    return new C14209c0(new C14236v("application/vnd.dvb.ait"));
                }
                if (i10 == 134) {
                    if (m74790f(16)) {
                        return null;
                    }
                    return new C14209c0(new C14236v("application/x-scte35"));
                }
                if (i10 != 135) {
                    switch (i10) {
                        case 15:
                            if (m74790f(2)) {
                                return null;
                            }
                            return new C14237w(new C14220i(false, bVar.f78482b));
                        case 16:
                            return new C14237w(new C14229o(m74788d(bVar)));
                        case 17:
                            if (m74790f(2)) {
                                return null;
                            }
                            return new C14237w(new C14233s(bVar.f78482b));
                        default:
                            switch (i10) {
                                case 128:
                                    break;
                                case 129:
                                    break;
                                case 130:
                                    if (!m74790f(64)) {
                                        return null;
                                    }
                                    break;
                                default:
                                    return null;
                            }
                            break;
                    }
                }
                return new C14237w(new C14208c(bVar.f78482b));
            }
            return new C14237w(new C14224k(bVar.f78482b));
        }
        return new C14237w(new C14228n(m74788d(bVar)));
    }

    /* JADX INFO: renamed from: c */
    public final C14211d0 m74787c(InterfaceC14221i0.b bVar) {
        return new C14211d0(m74789e(bVar));
    }

    /* JADX INFO: renamed from: d */
    public final C14225k0 m74788d(InterfaceC14221i0.b bVar) {
        return new C14225k0(m74789e(bVar));
    }

    /* JADX INFO: renamed from: e */
    public final List<C18822o1> m74789e(InterfaceC14221i0.b bVar) {
        String str;
        int i10;
        if (m74790f(32)) {
            return this.f78491b;
        }
        C15681b0 c15681b0 = new C15681b0(bVar.f78484d);
        List<C18822o1> arrayList = this.f78491b;
        while (c15681b0.m80436a() > 0) {
            int iM80422D = c15681b0.m80422D();
            int iM80440e = c15681b0.m80440e() + c15681b0.m80422D();
            if (iM80422D == 134) {
                arrayList = new ArrayList<>();
                int iM80422D2 = c15681b0.m80422D() & 31;
                for (int i11 = 0; i11 < iM80422D2; i11++) {
                    String strM80419A = c15681b0.m80419A(3);
                    int iM80422D3 = c15681b0.m80422D();
                    boolean z10 = (iM80422D3 & 128) != 0;
                    if (z10) {
                        i10 = iM80422D3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bM80422D = (byte) c15681b0.m80422D();
                    c15681b0.m80435Q(1);
                    arrayList.add(new C18822o1.b().m91474e0(str).m91465V(strM80419A).m91449F(i10).m91463T(z10 ? C15686e.m80487b((bM80422D & CommandCode.COMMAND_SET_NOTIFY) != 0) : null).m91448E());
                }
            }
            c15681b0.m80434P(iM80440e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m74790f(int i10) {
        return (i10 & this.f78490a) != 0;
    }

    public C14222j(int i10, List<C18822o1> list) {
        this.f78490a = i10;
        this.f78491b = list;
    }
}
