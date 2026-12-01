package p472m3;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import ng.C16475f;
import ng.C16477h;

/* JADX INFO: renamed from: m3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C15873h {

    /* JADX INFO: renamed from: a */
    public final Map<Long, C15871g> f84247a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public void m81200a(C15871g c15871g) {
        long[] jArr = c15871g.f84245e;
        if (jArr.length <= 0 || this.f84247a.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        this.f84247a.put(Long.valueOf(c15871g.f84245e[0]), c15871g);
    }

    /* JADX INFO: renamed from: b */
    public C15871g m81201b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C15871g c15871g : this.f84247a.values()) {
            arrayList.add(c15871g.f84242b);
            arrayList2.add(c15871g.f84243c);
            arrayList3.add(c15871g.f84244d);
            arrayList4.add(c15871g.f84245e);
        }
        return new C15871g(C16475f.m82783f((int[][]) arrayList.toArray(new int[arrayList.size()][])), C16477h.m82798b((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), C16477h.m82798b((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), C16477h.m82798b((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    /* JADX INFO: renamed from: c */
    public int m81202c() {
        return this.f84247a.size();
    }
}
