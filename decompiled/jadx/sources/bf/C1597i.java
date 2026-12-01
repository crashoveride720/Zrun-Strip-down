package bf;

/* JADX INFO: renamed from: bf.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C1597i implements InterfaceC1595g {

    /* JADX INFO: renamed from: a */
    public final C1599k f7269a = new C1599k();

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC1595g f7270b;

    /* JADX INFO: renamed from: c */
    public Object f7271c;

    public C1597i(InterfaceC1595g interfaceC1595g) {
        this.f7270b = interfaceC1595g;
    }

    @Override // bf.InterfaceC1595g
    /* JADX INFO: renamed from: k */
    public final Object mo8288k() {
        if (this.f7270b != null) {
            synchronized (this.f7269a) {
                try {
                    if (this.f7270b != null) {
                        Object objMo8288k = this.f7270b.mo8288k();
                        this.f7271c = objMo8288k;
                        this.f7270b = null;
                        return objMo8288k;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f7271c;
    }

    public final String toString() {
        Object obj = this.f7270b;
        if (obj == null) {
            obj = "<supplier that returned " + String.valueOf(this.f7271c) + ">";
        }
        return "Suppliers.memoize(" + obj.toString() + ")";
    }
}
