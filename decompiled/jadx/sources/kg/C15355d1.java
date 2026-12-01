package kg;

import java.io.Serializable;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.d1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15355d1<T> extends AbstractC15400v0<T> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final AbstractC15400v0<? super T> f82996a;

    public C15355d1(AbstractC15400v0<? super T> abstractC15400v0) {
        this.f82996a = (AbstractC15400v0) C14892o.m77294l(abstractC15400v0);
    }

    @Override // kg.AbstractC15400v0, java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f82996a.compare(t11, t10);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C15355d1) {
            return this.f82996a.equals(((C15355d1) obj).f82996a);
        }
        return false;
    }

    @Override // kg.AbstractC15400v0
    /* JADX INFO: renamed from: g */
    public <S extends T> AbstractC15400v0<S> mo79372g() {
        return this.f82996a;
    }

    public int hashCode() {
        return -this.f82996a.hashCode();
    }

    public String toString() {
        return this.f82996a + ".reverse()";
    }
}
