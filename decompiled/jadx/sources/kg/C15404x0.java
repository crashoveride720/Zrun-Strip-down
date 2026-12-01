package kg;

import java.util.Map;

/* JADX INFO: renamed from: kg.x0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15404x0<K, V> extends AbstractC15401w<K, V> {

    /* JADX INFO: renamed from: j */
    public static final C15404x0<Object, Object> f83101j = new C15404x0<>();

    /* JADX INFO: renamed from: e */
    public final transient Object f83102e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f83103f;

    /* JADX INFO: renamed from: g */
    public final transient int f83104g;

    /* JADX INFO: renamed from: h */
    public final transient int f83105h;

    /* JADX INFO: renamed from: i */
    public final transient C15404x0<V, K> f83106i;

    public C15404x0(Object[] objArr, int i10) {
        this.f83103f = objArr;
        this.f83105h = i10;
        this.f83104g = 0;
        int iM79448s = i10 >= 2 ? AbstractC15357e0.m79448s(i10) : 0;
        this.f83102e = C15408z0.m79753t(objArr, i10, iM79448s, 0);
        this.f83106i = new C15404x0<>(C15408z0.m79753t(objArr, i10, iM79448s, 1), objArr, i10, this);
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: f */
    public AbstractC15357e0<Map.Entry<K, V>> mo79338f() {
        return new C15408z0.a(this, this.f83103f, this.f83104g, this.f83105h);
    }

    @Override // kg.AbstractC15348b0, java.util.Map
    public V get(Object obj) {
        V v10 = (V) C15408z0.m79754u(this.f83102e, this.f83103f, this.f83105h, this.f83104g, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: i */
    public AbstractC15357e0<K> mo79339i() {
        return new C15408z0.b(this, new C15408z0.c(this.f83103f, this.f83104g, this.f83105h));
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: n */
    public boolean mo79343n() {
        return false;
    }

    @Override // kg.AbstractC15401w
    /* JADX INFO: renamed from: s */
    public AbstractC15401w<V, K> mo79701s() {
        return this.f83106i;
    }

    @Override // java.util.Map
    public int size() {
        return this.f83105h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C15404x0() {
        this.f83102e = null;
        this.f83103f = new Object[0];
        this.f83104g = 0;
        this.f83105h = 0;
        this.f83106i = this;
    }

    public C15404x0(Object obj, Object[] objArr, int i10, C15404x0<V, K> c15404x0) {
        this.f83102e = obj;
        this.f83103f = objArr;
        this.f83104g = 1;
        this.f83105h = i10;
        this.f83106i = c15404x0;
    }
}
