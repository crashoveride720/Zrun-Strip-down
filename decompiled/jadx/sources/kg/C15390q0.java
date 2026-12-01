package kg;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p416jg.C14892o;
import p416jg.InterfaceC14897t;

/* JADX INFO: renamed from: kg.q0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15390q0 {

    /* JADX INFO: renamed from: kg.q0$a */
    public static class a<K, V> extends AbstractC15350c<K, V> {

        /* JADX INFO: renamed from: g */
        public transient InterfaceC14897t<? extends List<V>> f83091g;

        public a(Map<K, Collection<V>> map, InterfaceC14897t<? extends List<V>> interfaceC14897t) {
            super(map);
            this.f83091g = (InterfaceC14897t) C14892o.m77294l(interfaceC14897t);
        }

        @Override // kg.AbstractC15353d
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public List<V> mo79390t() {
            return this.f83091g.get();
        }

        @Override // kg.AbstractC15353d, kg.AbstractC15359f
        /* JADX INFO: renamed from: e */
        public Map<K, Collection<V>> mo79384e() {
            return m79392v();
        }

        @Override // kg.AbstractC15353d, kg.AbstractC15359f
        /* JADX INFO: renamed from: g */
        public Set<K> mo79386g() {
            return m79393w();
        }
    }

    /* JADX INFO: renamed from: kg.q0$b */
    public static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo79462e().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo79462e().mo79427c(entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: e */
        public abstract InterfaceC15386o0<K, V> mo79462e();

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo79462e().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo79462e().size();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79672a(InterfaceC15386o0<?, ?> interfaceC15386o0, Object obj) {
        if (obj == interfaceC15386o0) {
            return true;
        }
        if (obj instanceof InterfaceC15386o0) {
            return interfaceC15386o0.mo79369b().equals(((InterfaceC15386o0) obj).mo79369b());
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> InterfaceC15375k0<K, V> m79673b(Map<K, Collection<V>> map, InterfaceC14897t<? extends List<V>> interfaceC14897t) {
        return new a(map, interfaceC14897t);
    }
}
