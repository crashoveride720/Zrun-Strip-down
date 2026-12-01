package p468m;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: m.a */
/* JADX INFO: loaded from: classes.dex */
public class C15837a<K, V> extends C15838b<K, V> {

    /* JADX INFO: renamed from: e */
    public final HashMap<K, C15838b.c<K, V>> f84058e = new HashMap<>();

    public boolean contains(K k10) {
        return this.f84058e.containsKey(k10);
    }

    @Override // p468m.C15838b
    /* JADX INFO: renamed from: g */
    public C15838b.c<K, V> mo80970g(K k10) {
        return this.f84058e.get(k10);
    }

    @Override // p468m.C15838b
    /* JADX INFO: renamed from: m */
    public V mo80971m(K k10, V v10) {
        C15838b.c<K, V> cVarMo80970g = mo80970g(k10);
        if (cVarMo80970g != null) {
            return cVarMo80970g.f84064b;
        }
        this.f84058e.put(k10, m80977j(k10, v10));
        return null;
    }

    @Override // p468m.C15838b
    /* JADX INFO: renamed from: o */
    public V mo80972o(K k10) {
        V v10 = (V) super.mo80972o(k10);
        this.f84058e.remove(k10);
        return v10;
    }

    /* JADX INFO: renamed from: q */
    public Map.Entry<K, V> m80973q(K k10) {
        if (contains(k10)) {
            return this.f84058e.get(k10).f84066d;
        }
        return null;
    }
}
