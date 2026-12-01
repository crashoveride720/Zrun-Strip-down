package kg;

/* JADX INFO: renamed from: kg.a1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15346a1<E> extends AbstractC15357e0<E> {

    /* JADX INFO: renamed from: h */
    public static final Object[] f82917h;

    /* JADX INFO: renamed from: i */
    public static final C15346a1<Object> f82918i;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f82919c;

    /* JADX INFO: renamed from: d */
    public final transient int f82920d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f82921e;

    /* JADX INFO: renamed from: f */
    public final transient int f82922f;

    /* JADX INFO: renamed from: g */
    public final transient int f82923g;

    static {
        Object[] objArr = new Object[0];
        f82917h = objArr;
        f82918i = new C15346a1<>(objArr, 0, objArr, 0, 0);
    }

    public C15346a1(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f82919c = objArr;
        this.f82920d = i10;
        this.f82921e = objArr2;
        this.f82922f = i11;
        this.f82923g = i12;
    }

    @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f82921e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM79692c = C15399v.m79692c(obj);
        while (true) {
            int i10 = iM79692c & this.f82922f;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM79692c = i10 + 1;
        }
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: g */
    public int mo79320g(Object[] objArr, int i10) {
        System.arraycopy(this.f82919c, 0, objArr, i10, this.f82923g);
        return i10 + this.f82923g;
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: h */
    public Object[] mo79321h() {
        return this.f82919c;
    }

    @Override // kg.AbstractC15357e0, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f82920d;
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: i */
    public int mo79322i() {
        return this.f82923g;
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

    @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: o */
    public AbstractC15379l1<E> iterator() {
        return mo79366e().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f82923g;
    }

    @Override // kg.AbstractC15357e0
    /* JADX INFO: renamed from: w */
    public AbstractC15407z<E> mo79326w() {
        return AbstractC15407z.m79730r(this.f82919c, this.f82923g);
    }

    @Override // kg.AbstractC15357e0
    /* JADX INFO: renamed from: x */
    public boolean mo79327x() {
        return true;
    }
}
