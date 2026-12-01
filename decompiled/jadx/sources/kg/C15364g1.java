package kg;

import p416jg.C14892o;

/* JADX INFO: renamed from: kg.g1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15364g1<E> extends AbstractC15357e0<E> {

    /* JADX INFO: renamed from: c */
    public final transient E f83019c;

    public C15364g1(E e10) {
        this.f83019c = (E) C14892o.m77294l(e10);
    }

    @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f83019c.equals(obj);
    }

    @Override // kg.AbstractC15357e0, kg.AbstractC15403x
    /* JADX INFO: renamed from: e */
    public AbstractC15407z<E> mo79366e() {
        return AbstractC15407z.m79720D(this.f83019c);
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: g */
    public int mo79320g(Object[] objArr, int i10) {
        objArr[i10] = this.f83019c;
        return i10 + 1;
    }

    @Override // kg.AbstractC15357e0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f83019c.hashCode();
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: m */
    public boolean mo79324m() {
        return false;
    }

    @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: o */
    public AbstractC15379l1<E> iterator() {
        return C15372j0.m79544s(this.f83019c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return "[" + this.f83019c.toString() + ']';
    }
}
