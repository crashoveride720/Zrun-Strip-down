package kg;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: kg.w */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15401w<K, V> extends AbstractC15348b0<K, V> implements Map {

    /* JADX INFO: renamed from: kg.w$a */
    public static final class a<K, V> extends AbstractC15348b0.a<K, V> {
        @Override // kg.AbstractC15348b0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public AbstractC15401w<K, V> mo79347a() {
            return mo79349c();
        }

        @Override // kg.AbstractC15348b0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public AbstractC15401w<K, V> mo79349c() {
            int i10 = this.f82937c;
            if (i10 == 0) {
                return AbstractC15401w.m79699t();
            }
            if (this.f82935a != null) {
                if (this.f82938d) {
                    this.f82936b = Arrays.copyOf(this.f82936b, i10 * 2);
                }
                AbstractC15348b0.a.m79346i(this.f82936b, this.f82937c, this.f82935a);
            }
            this.f82938d = true;
            return new C15404x0(this.f82936b, this.f82937c);
        }

        @Override // kg.AbstractC15348b0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a<K, V> mo79352f(K k10, V v10) {
            super.mo79352f(k10, v10);
            return this;
        }

        @Override // kg.AbstractC15348b0.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public a<K, V> mo79353g(Map.Entry<? extends K, ? extends V> entry) {
            super.mo79353g(entry);
            return this;
        }

        @Override // kg.AbstractC15348b0.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public a<K, V> mo79354h(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            super.mo79354h(iterable);
            return this;
        }
    }

    /* JADX INFO: renamed from: t */
    public static <K, V> AbstractC15401w<K, V> m79699t() {
        return C15404x0.f83101j;
    }

    @Override // kg.AbstractC15348b0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final AbstractC15357e0<V> mo79340j() {
        throw new AssertionError("should never be called");
    }

    /* JADX INFO: renamed from: s */
    public abstract AbstractC15401w<V, K> mo79701s();

    @Override // kg.AbstractC15348b0, java.util.Map
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public AbstractC15357e0<V> values() {
        return mo79701s().keySet();
    }
}
