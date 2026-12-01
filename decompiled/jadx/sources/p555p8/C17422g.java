package p555p8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p555p8.InterfaceC17427l;

/* JADX INFO: renamed from: p8.g */
/* JADX INFO: loaded from: classes3.dex */
public class C17422g<K extends InterfaceC17427l, V> {

    /* JADX INFO: renamed from: a */
    public final a<K, V> f88948a = new a<>();

    /* JADX INFO: renamed from: b */
    public final Map<K, a<K, V>> f88949b = new HashMap();

    /* JADX INFO: renamed from: e */
    public static <K, V> void m85187e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f88953d;
        aVar2.f88952c = aVar.f88952c;
        aVar.f88952c.f88953d = aVar2;
    }

    /* JADX INFO: renamed from: g */
    public static <K, V> void m85188g(a<K, V> aVar) {
        aVar.f88952c.f88953d = aVar;
        aVar.f88953d.f88952c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public V m85189a(K k10) {
        a<K, V> aVar = this.f88949b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            this.f88949b.put(k10, aVar);
        } else {
            k10.mo85210a();
        }
        m85190b(aVar);
        return aVar.m85195b();
    }

    /* JADX INFO: renamed from: b */
    public final void m85190b(a<K, V> aVar) {
        m85187e(aVar);
        a<K, V> aVar2 = this.f88948a;
        aVar.f88953d = aVar2;
        aVar.f88952c = aVar2.f88952c;
        m85188g(aVar);
    }

    /* JADX INFO: renamed from: c */
    public final void m85191c(a<K, V> aVar) {
        m85187e(aVar);
        a<K, V> aVar2 = this.f88948a;
        aVar.f88953d = aVar2.f88953d;
        aVar.f88952c = aVar2;
        m85188g(aVar);
    }

    /* JADX INFO: renamed from: d */
    public void m85192d(K k10, V v10) {
        a<K, V> aVar = this.f88949b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            m85191c(aVar);
            this.f88949b.put(k10, aVar);
        } else {
            k10.mo85210a();
        }
        aVar.m85194a(v10);
    }

    /* JADX INFO: renamed from: f */
    public V m85193f() {
        for (a aVar = this.f88948a.f88953d; !aVar.equals(this.f88948a); aVar = aVar.f88953d) {
            V v10 = (V) aVar.m85195b();
            if (v10 != null) {
                return v10;
            }
            m85187e(aVar);
            this.f88949b.remove(aVar.f88950a);
            ((InterfaceC17427l) aVar.f88950a).mo85210a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f88948a.f88952c;
        boolean z10 = false;
        while (!aVar.equals(this.f88948a)) {
            sb2.append('{');
            sb2.append(aVar.f88950a);
            sb2.append(':');
            sb2.append(aVar.m85196c());
            sb2.append("}, ");
            aVar = aVar.f88952c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p8.g$a */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a */
        public final K f88950a;

        /* JADX INFO: renamed from: b */
        public List<V> f88951b;

        /* JADX INFO: renamed from: c */
        public a<K, V> f88952c;

        /* JADX INFO: renamed from: d */
        public a<K, V> f88953d;

        public a(K k10) {
            this.f88953d = this;
            this.f88952c = this;
            this.f88950a = k10;
        }

        /* JADX INFO: renamed from: a */
        public void m85194a(V v10) {
            if (this.f88951b == null) {
                this.f88951b = new ArrayList();
            }
            this.f88951b.add(v10);
        }

        /* JADX INFO: renamed from: b */
        public V m85195b() {
            int iM85196c = m85196c();
            if (iM85196c > 0) {
                return this.f88951b.remove(iM85196c - 1);
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public int m85196c() {
            List<V> list = this.f88951b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public a() {
            this(null);
        }
    }
}
