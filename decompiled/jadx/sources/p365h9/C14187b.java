package p365h9;

import p743y0.C20363a;
import p743y0.C20374l;

/* JADX INFO: renamed from: h9.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C14187b<K, V> extends C20363a<K, V> {

    /* JADX INFO: renamed from: g */
    public int f78299g;

    @Override // p743y0.C20374l, java.util.Map
    public void clear() {
        this.f78299g = 0;
        super.clear();
    }

    @Override // p743y0.C20374l, java.util.Map
    public int hashCode() {
        if (this.f78299g == 0) {
            this.f78299g = super.hashCode();
        }
        return this.f78299g;
    }

    @Override // p743y0.C20374l
    /* JADX INFO: renamed from: i */
    public void mo74627i(C20374l<? extends K, ? extends V> c20374l) {
        this.f78299g = 0;
        super.mo74627i(c20374l);
    }

    @Override // p743y0.C20374l
    /* JADX INFO: renamed from: j */
    public V mo74628j(int i10) {
        this.f78299g = 0;
        return (V) super.mo74628j(i10);
    }

    @Override // p743y0.C20374l
    /* JADX INFO: renamed from: k */
    public V mo74629k(int i10, V v10) {
        this.f78299g = 0;
        return (V) super.mo74629k(i10, v10);
    }

    @Override // p743y0.C20374l, java.util.Map
    public V put(K k10, V v10) {
        this.f78299g = 0;
        return (V) super.put(k10, v10);
    }
}
