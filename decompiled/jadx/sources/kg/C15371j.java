package kg;

import java.io.Serializable;
import p416jg.C14888k;
import p416jg.C14892o;
import p416jg.InterfaceC14884g;

/* JADX INFO: renamed from: kg.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C15371j<F, T> extends AbstractC15400v0<F> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14884g<F, ? extends T> f83026a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15400v0<T> f83027b;

    public C15371j(InterfaceC14884g<F, ? extends T> interfaceC14884g, AbstractC15400v0<T> abstractC15400v0) {
        this.f83026a = (InterfaceC14884g) C14892o.m77294l(interfaceC14884g);
        this.f83027b = (AbstractC15400v0) C14892o.m77294l(abstractC15400v0);
    }

    @Override // kg.AbstractC15400v0, java.util.Comparator
    public int compare(F f10, F f11) {
        return this.f83027b.compare(this.f83026a.apply(f10), this.f83026a.apply(f11));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C15371j) {
            C15371j c15371j = (C15371j) obj;
            if (this.f83026a.equals(c15371j.f83026a) && this.f83027b.equals(c15371j.f83027b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return C14888k.m77277b(this.f83026a, this.f83027b);
    }

    public String toString() {
        return this.f83027b + ".onResultOf(" + this.f83026a + ")";
    }
}
