package p769z0;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: z0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C20934c<K, V> {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap<K, V> f102154a;

    public C20934c(int i10, float f10) {
        this.f102154a = new LinkedHashMap<>(i10, f10, true);
    }

    /* JADX INFO: renamed from: a */
    public final V m98109a(K k10) {
        k10.getClass();
        return this.f102154a.get(k10);
    }

    /* JADX INFO: renamed from: b */
    public final Set<Map.Entry<K, V>> m98110b() {
        Set<Map.Entry<K, V>> setEntrySet = this.f102154a.entrySet();
        setEntrySet.getClass();
        return setEntrySet;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m98111c() {
        return this.f102154a.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public final V m98112d(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        return this.f102154a.put(k10, v10);
    }

    /* JADX INFO: renamed from: e */
    public final V m98113e(K k10) {
        k10.getClass();
        return this.f102154a.remove(k10);
    }
}
