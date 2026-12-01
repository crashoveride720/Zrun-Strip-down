package bf;

import java.io.Serializable;

/* JADX INFO: renamed from: bf.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C1596h implements Serializable, InterfaceC1595g {

    /* JADX INFO: renamed from: a */
    public final transient C1599k f7265a = new C1599k();

    /* JADX INFO: renamed from: b */
    public final InterfaceC1595g f7266b;

    /* JADX INFO: renamed from: c */
    public volatile transient boolean f7267c;

    /* JADX INFO: renamed from: d */
    public transient Object f7268d;

    public C1596h(InterfaceC1595g interfaceC1595g) {
        this.f7266b = interfaceC1595g;
    }

    @Override // bf.InterfaceC1595g
    /* JADX INFO: renamed from: k */
    public final Object mo8288k() {
        if (!this.f7267c) {
            synchronized (this.f7265a) {
                try {
                    if (!this.f7267c) {
                        Object objMo8288k = this.f7266b.mo8288k();
                        this.f7268d = objMo8288k;
                        this.f7267c = true;
                        return objMo8288k;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f7268d;
    }

    public final String toString() {
        Object obj;
        if (this.f7267c) {
            obj = "<supplier that returned " + String.valueOf(this.f7268d) + ">";
        } else {
            obj = this.f7266b;
        }
        return "Suppliers.memoize(" + obj.toString() + ")";
    }
}
