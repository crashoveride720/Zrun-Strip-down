package bf;

import java.io.Serializable;

/* JADX INFO: renamed from: bf.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C1598j {
    /* JADX INFO: renamed from: a */
    public static InterfaceC1595g m8289a(InterfaceC1595g interfaceC1595g) {
        if ((interfaceC1595g instanceof C1597i) || (interfaceC1595g instanceof C1596h)) {
            return interfaceC1595g;
        }
        return interfaceC1595g instanceof Serializable ? new C1596h(interfaceC1595g) : new C1597i(interfaceC1595g);
    }
}
