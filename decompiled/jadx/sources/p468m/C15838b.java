package p468m;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: m.b */
/* JADX INFO: loaded from: classes.dex */
public class C15838b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a */
    public c<K, V> f84059a;

    /* JADX INFO: renamed from: b */
    public c<K, V> f84060b;

    /* JADX INFO: renamed from: c */
    public final WeakHashMap<f<K, V>, Boolean> f84061c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d */
    public int f84062d = 0;

    /* JADX INFO: renamed from: m.b$a */
    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p468m.C15838b.e
        /* JADX INFO: renamed from: b */
        public c<K, V> mo80978b(c<K, V> cVar) {
            return cVar.f84066d;
        }

        @Override // p468m.C15838b.e
        /* JADX INFO: renamed from: c */
        public c<K, V> mo80979c(c<K, V> cVar) {
            return cVar.f84065c;
        }
    }

    /* JADX INFO: renamed from: m.b$b */
    public static class b<K, V> extends e<K, V> {
        public b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p468m.C15838b.e
        /* JADX INFO: renamed from: b */
        public c<K, V> mo80978b(c<K, V> cVar) {
            return cVar.f84065c;
        }

        @Override // p468m.C15838b.e
        /* JADX INFO: renamed from: c */
        public c<K, V> mo80979c(c<K, V> cVar) {
            return cVar.f84066d;
        }
    }

    /* JADX INFO: renamed from: m.b$c */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        public final K f84063a;

        /* JADX INFO: renamed from: b */
        public final V f84064b;

        /* JADX INFO: renamed from: c */
        public c<K, V> f84065c;

        /* JADX INFO: renamed from: d */
        public c<K, V> f84066d;

        public c(K k10, V v10) {
            this.f84063a = k10;
            this.f84064b = v10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f84063a.equals(cVar.f84063a) && this.f84064b.equals(cVar.f84064b);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f84063a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f84064b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f84063a.hashCode() ^ this.f84064b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f84063a + "=" + this.f84064b;
        }
    }

    /* JADX INFO: renamed from: m.b$d */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public c<K, V> f84067a;

        /* JADX INFO: renamed from: b */
        public boolean f84068b = true;

        public d() {
        }

        @Override // p468m.C15838b.f
        /* JADX INFO: renamed from: a */
        public void mo80980a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f84067a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f84066d;
                this.f84067a = cVar3;
                this.f84068b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f84068b) {
                this.f84068b = false;
                this.f84067a = C15838b.this.f84059a;
            } else {
                c<K, V> cVar = this.f84067a;
                this.f84067a = cVar != null ? cVar.f84065c : null;
            }
            return this.f84067a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f84068b) {
                return C15838b.this.f84059a != null;
            }
            c<K, V> cVar = this.f84067a;
            return (cVar == null || cVar.f84065c == null) ? false : true;
        }
    }

    /* JADX INFO: renamed from: m.b$e */
    public static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public c<K, V> f84070a;

        /* JADX INFO: renamed from: b */
        public c<K, V> f84071b;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f84070a = cVar2;
            this.f84071b = cVar;
        }

        @Override // p468m.C15838b.f
        /* JADX INFO: renamed from: a */
        public void mo80980a(c<K, V> cVar) {
            if (this.f84070a == cVar && cVar == this.f84071b) {
                this.f84071b = null;
                this.f84070a = null;
            }
            c<K, V> cVar2 = this.f84070a;
            if (cVar2 == cVar) {
                this.f84070a = mo80978b(cVar2);
            }
            if (this.f84071b == cVar) {
                this.f84071b = m80983e();
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract c<K, V> mo80978b(c<K, V> cVar);

        /* JADX INFO: renamed from: c */
        public abstract c<K, V> mo80979c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f84071b;
            this.f84071b = m80983e();
            return cVar;
        }

        /* JADX INFO: renamed from: e */
        public final c<K, V> m80983e() {
            c<K, V> cVar = this.f84071b;
            c<K, V> cVar2 = this.f84070a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return mo80979c(cVar);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f84071b != null;
        }
    }

    /* JADX INFO: renamed from: m.b$f */
    public static abstract class f<K, V> {
        /* JADX INFO: renamed from: a */
        public abstract void mo80980a(c<K, V> cVar);
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        b bVar = new b(this.f84060b, this.f84059a);
        this.f84061c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    /* JADX INFO: renamed from: e */
    public Map.Entry<K, V> m80974e() {
        return this.f84059a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C15838b)) {
            return false;
        }
        C15838b c15838b = (C15838b) obj;
        if (size() != c15838b.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c15838b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public c<K, V> mo80970g(K k10) {
        c<K, V> cVar = this.f84059a;
        while (cVar != null && !cVar.f84063a.equals(k10)) {
            cVar = cVar.f84065c;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: h */
    public C15838b<K, V>.d m80975h() {
        C15838b<K, V>.d dVar = new d();
        this.f84061c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public Map.Entry<K, V> m80976i() {
        return this.f84060b;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f84059a, this.f84060b);
        this.f84061c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    /* JADX INFO: renamed from: j */
    public c<K, V> m80977j(K k10, V v10) {
        c<K, V> cVar = new c<>(k10, v10);
        this.f84062d++;
        c<K, V> cVar2 = this.f84060b;
        if (cVar2 == null) {
            this.f84059a = cVar;
            this.f84060b = cVar;
            return cVar;
        }
        cVar2.f84065c = cVar;
        cVar.f84066d = cVar2;
        this.f84060b = cVar;
        return cVar;
    }

    /* JADX INFO: renamed from: m */
    public V mo80971m(K k10, V v10) {
        c<K, V> cVarMo80970g = mo80970g(k10);
        if (cVarMo80970g != null) {
            return cVarMo80970g.f84064b;
        }
        m80977j(k10, v10);
        return null;
    }

    /* JADX INFO: renamed from: o */
    public V mo80972o(K k10) {
        c<K, V> cVarMo80970g = mo80970g(k10);
        if (cVarMo80970g == null) {
            return null;
        }
        this.f84062d--;
        if (!this.f84061c.isEmpty()) {
            Iterator<f<K, V>> it = this.f84061c.keySet().iterator();
            while (it.hasNext()) {
                it.next().mo80980a(cVarMo80970g);
            }
        }
        c<K, V> cVar = cVarMo80970g.f84066d;
        c<K, V> cVar2 = cVarMo80970g.f84065c;
        if (cVar != null) {
            cVar.f84065c = cVar2;
        } else {
            this.f84059a = cVar2;
        }
        c<K, V> cVar3 = cVarMo80970g.f84065c;
        if (cVar3 != null) {
            cVar3.f84066d = cVar;
        } else {
            this.f84060b = cVar;
        }
        cVarMo80970g.f84065c = null;
        cVarMo80970g.f84066d = null;
        return cVarMo80970g.f84064b;
    }

    public int size() {
        return this.f84062d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
