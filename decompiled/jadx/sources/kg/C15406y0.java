package kg;

import java.util.Objects;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.y0 */
/* JADX INFO: loaded from: classes4.dex */
public class C15406y0<E> extends AbstractC15407z<E> {

    /* JADX INFO: renamed from: e */
    public static final AbstractC15407z<Object> f83109e = new C15406y0(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f83110c;

    /* JADX INFO: renamed from: d */
    public final transient int f83111d;

    public C15406y0(Object[] objArr, int i10) {
        this.f83110c = objArr;
        this.f83111d = i10;
    }

    @Override // kg.AbstractC15407z, kg.AbstractC15403x
    /* JADX INFO: renamed from: g */
    public int mo79320g(Object[] objArr, int i10) {
        System.arraycopy(this.f83110c, 0, objArr, i10, this.f83111d);
        return i10 + this.f83111d;
    }

    @Override // java.util.List
    public E get(int i10) {
        C14892o.m77292j(i10, this.f83111d);
        E e10 = (E) this.f83110c[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: h */
    public Object[] mo79321h() {
        return this.f83110c;
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: i */
    public int mo79322i() {
        return this.f83111d;
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: j */
    public int mo79323j() {
        return 0;
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: m */
    public boolean mo79324m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f83111d;
    }
}
