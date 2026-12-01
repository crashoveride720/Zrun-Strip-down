package p554p7;

import java.util.Arrays;
import java.util.List;
import p697w7.C19677a;

/* JADX INFO: renamed from: p7.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC17415p<V, O> implements InterfaceC17414o<V, O> {

    /* JADX INFO: renamed from: a */
    public final List<C19677a<V>> f88946a;

    public AbstractC17415p(List<C19677a<V>> list) {
        this.f88946a = list;
    }

    @Override // p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: b */
    public List<C19677a<V>> mo85149b() {
        return this.f88946a;
    }

    @Override // p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: c */
    public boolean mo85150c() {
        return this.f88946a.isEmpty() || (this.f88946a.size() == 1 && this.f88946a.get(0).m94143i());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f88946a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f88946a.toArray()));
        }
        return sb2.toString();
    }
}
