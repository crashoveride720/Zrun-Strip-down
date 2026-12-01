package p505o3;

import kg.AbstractC15379l1;
import kg.AbstractC15407z;
import p631t2.C18615i0;

/* JADX INFO: renamed from: o3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C16645f implements InterfaceC16640a {

    /* JADX INFO: renamed from: a */
    public final AbstractC15407z<InterfaceC16640a> f86535a;

    /* JADX INFO: renamed from: b */
    public final int f86536b;

    public C16645f(int i10, AbstractC15407z<InterfaceC16640a> abstractC15407z) {
        this.f86536b = i10;
        this.f86535a = abstractC15407z;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16640a m83446a(int i10, int i11, C18615i0 c18615i0) {
        switch (i10) {
            case 1718776947:
                return C16646g.m83452d(i11, c18615i0);
            case 1751742049:
                return C16642c.m83426b(c18615i0);
            case 1752331379:
                return C16643d.m83428c(c18615i0);
            case 1852994675:
                return C16647h.m83454a(c18615i0);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C16645f m83447c(int i10, C18615i0 c18615i0) {
        AbstractC15407z.a aVar = new AbstractC15407z.a();
        int iM90121j = c18615i0.m90121j();
        int iM83430b = -2;
        while (c18615i0.m90111a() > 8) {
            int iM90136y = c18615i0.m90136y();
            int iM90120g = c18615i0.m90120g() + c18615i0.m90136y();
            c18615i0.m90110Z(iM90120g);
            InterfaceC16640a interfaceC16640aM83447c = iM90136y == 1414744396 ? m83447c(c18615i0.m90136y(), c18615i0) : m83446a(iM90136y, iM83430b, c18615i0);
            if (interfaceC16640aM83447c != null) {
                if (interfaceC16640aM83447c.getType() == 1752331379) {
                    iM83430b = ((C16643d) interfaceC16640aM83447c).m83430b();
                }
                aVar.mo79454a(interfaceC16640aM83447c);
            }
            c18615i0.m90112a0(iM90120g);
            c18615i0.m90110Z(iM90121j);
        }
        return new C16645f(i10, aVar.m79747m());
    }

    /* JADX INFO: renamed from: b */
    public <T extends InterfaceC16640a> T m83448b(Class<T> cls) {
        AbstractC15379l1<InterfaceC16640a> it = this.f86535a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    @Override // p505o3.InterfaceC16640a
    public int getType() {
        return this.f86536b;
    }
}
