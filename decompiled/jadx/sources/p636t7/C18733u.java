package p636t7;

import com.airbnb.lottie.C2547j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p453l7.C15645i;
import p652u7.AbstractC18971c;
import p697w7.C19677a;

/* JADX INFO: renamed from: t7.u */
/* JADX INFO: loaded from: classes.dex */
public class C18733u {

    /* JADX INFO: renamed from: a */
    public static AbstractC18971c.a f95144a = AbstractC18971c.a.m92191a("k");

    /* JADX INFO: renamed from: a */
    public static <T> List<C19677a<T>> m90858a(AbstractC18971c abstractC18971c, C2547j c2547j, float f10, InterfaceC18726n0<T> interfaceC18726n0, boolean z10) throws IOException {
        AbstractC18971c abstractC18971c2;
        C2547j c2547j2;
        float f11;
        InterfaceC18726n0<T> interfaceC18726n1;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (abstractC18971c.mo92179a0() == AbstractC18971c.b.STRING) {
            c2547j.m10833a("Lottie doesn't support expressions.");
            return arrayList;
        }
        abstractC18971c.mo92185j();
        while (abstractC18971c.mo92188m()) {
            if (abstractC18971c.mo92181e0(f95144a) != 0) {
                abstractC18971c.mo92184h0();
            } else if (abstractC18971c.mo92179a0() == AbstractC18971c.b.BEGIN_ARRAY) {
                abstractC18971c.mo92183g();
                if (abstractC18971c.mo92179a0() == AbstractC18971c.b.NUMBER) {
                    AbstractC18971c abstractC18971c3 = abstractC18971c;
                    C2547j c2547j3 = c2547j;
                    float f12 = f10;
                    InterfaceC18726n0<T> interfaceC18726n2 = interfaceC18726n0;
                    boolean z12 = z10;
                    C19677a c19677aM90852c = C18732t.m90852c(abstractC18971c3, c2547j3, f12, interfaceC18726n2, false, z12);
                    abstractC18971c2 = abstractC18971c3;
                    c2547j2 = c2547j3;
                    f11 = f12;
                    interfaceC18726n1 = interfaceC18726n2;
                    z11 = z12;
                    arrayList.add(c19677aM90852c);
                } else {
                    abstractC18971c2 = abstractC18971c;
                    c2547j2 = c2547j;
                    f11 = f10;
                    interfaceC18726n1 = interfaceC18726n0;
                    z11 = z10;
                    while (abstractC18971c2.mo92188m()) {
                        arrayList.add(C18732t.m90852c(abstractC18971c2, c2547j2, f11, interfaceC18726n1, true, z11));
                    }
                }
                abstractC18971c2.mo92186k();
                abstractC18971c = abstractC18971c2;
                c2547j = c2547j2;
                f10 = f11;
                interfaceC18726n0 = interfaceC18726n1;
                z10 = z11;
            } else {
                AbstractC18971c abstractC18971c4 = abstractC18971c;
                arrayList.add(C18732t.m90852c(abstractC18971c4, c2547j, f10, interfaceC18726n0, false, z10));
                abstractC18971c = abstractC18971c4;
            }
        }
        abstractC18971c.mo92187l();
        m90859b(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static <T> void m90859b(List<? extends C19677a<T>> list) {
        int i10;
        T t10;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            C19677a<T> c19677a = list.get(i11);
            i11++;
            C19677a<T> c19677a2 = list.get(i11);
            c19677a.f98319h = Float.valueOf(c19677a2.f98318g);
            if (c19677a.f98314c == null && (t10 = c19677a2.f98313b) != null) {
                c19677a.f98314c = t10;
                if (c19677a instanceof C15645i) {
                    ((C15645i) c19677a).m80292j();
                }
            }
        }
        C19677a<T> c19677a3 = list.get(i10);
        if ((c19677a3.f98313b == null || c19677a3.f98314c == null) && list.size() > 1) {
            list.remove(c19677a3);
        }
    }
}
