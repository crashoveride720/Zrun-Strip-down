package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.lifecycle.a1 */
/* JADX INFO: loaded from: classes.dex */
public class C1015a1 {

    /* JADX INFO: renamed from: a */
    public final Map<String, AbstractC1062w0> f4465a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m5248a() {
        Iterator<AbstractC1062w0> it = this.f4465a.values().iterator();
        while (it.hasNext()) {
            it.next().clear$lifecycle_viewmodel_release();
        }
        this.f4465a.clear();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1062w0 m5249b(String str) {
        str.getClass();
        return this.f4465a.get(str);
    }

    /* JADX INFO: renamed from: c */
    public final Set<String> m5250c() {
        return new HashSet(this.f4465a.keySet());
    }

    /* JADX INFO: renamed from: d */
    public final void m5251d(String str, AbstractC1062w0 abstractC1062w0) {
        str.getClass();
        abstractC1062w0.getClass();
        AbstractC1062w0 abstractC1062w0Put = this.f4465a.put(str, abstractC1062w0);
        if (abstractC1062w0Put != null) {
            abstractC1062w0Put.clear$lifecycle_viewmodel_release();
        }
    }
}
