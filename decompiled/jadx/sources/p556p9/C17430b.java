package p556p9;

import java.util.LinkedHashMap;
import java.util.Map;
import p434k9.C15269a;

/* JADX INFO: renamed from: p9.b */
/* JADX INFO: loaded from: classes3.dex */
public class C17430b<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: a */
    public final int f88987a;

    public C17430b(int i10) {
        super(((int) Math.ceil(((double) i10) / 0.75d)) + 1, 0.75f, true);
        this.f88987a = i10;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        if (size() > this.f88987a && (entry.getValue() instanceof C15269a)) {
            ((C15269a) entry.getValue()).m79024z();
        }
        return size() > this.f88987a;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<K, V> entry : entrySet()) {
            sb2.append(String.format("%s:%s ", entry.getKey(), entry.getValue()));
        }
        return sb2.toString();
    }
}
