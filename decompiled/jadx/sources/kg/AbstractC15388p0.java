package kg;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p416jg.C14892o;
import p416jg.InterfaceC14897t;

/* JADX INFO: renamed from: kg.p0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15388p0<K0, V0> {

    /* JADX INFO: renamed from: kg.p0$a */
    public class a extends e<Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f83085a;

        public a(int i10) {
            this.f83085a = i10;
        }

        @Override // kg.AbstractC15388p0.e
        /* JADX INFO: renamed from: c */
        public <K, V> Map<K, Collection<V>> mo79667c() {
            return C15402w0.m79710c(this.f83085a);
        }
    }

    /* JADX INFO: renamed from: kg.p0$b */
    public class b extends e<K0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Comparator f83086a;

        public b(Comparator comparator) {
            this.f83086a = comparator;
        }

        @Override // kg.AbstractC15388p0.e
        /* JADX INFO: renamed from: c */
        public <K extends K0, V> Map<K, Collection<V>> mo79667c() {
            return new TreeMap(this.f83086a);
        }
    }

    /* JADX INFO: renamed from: kg.p0$c */
    public static final class c<V> implements InterfaceC14897t<List<V>>, Serializable {

        /* JADX INFO: renamed from: a */
        public final int f83087a;

        public c(int i10) {
            this.f83087a = C15374k.m79552b(i10, "expectedValuesPerKey");
        }

        @Override // p416jg.InterfaceC14897t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<V> get() {
            return new ArrayList(this.f83087a);
        }
    }

    /* JADX INFO: renamed from: kg.p0$d */
    public static abstract class d<K0, V0> extends AbstractC15388p0<K0, V0> {
        public d() {
            super(null);
        }

        /* JADX INFO: renamed from: e */
        public abstract <K extends K0, V extends V0> InterfaceC15375k0<K, V> mo79669e();
    }

    /* JADX INFO: renamed from: kg.p0$e */
    public static abstract class e<K0> {

        /* JADX INFO: renamed from: kg.p0$e$a */
        public class a extends d<K0, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f83088a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ e f83089b;

            public a(e eVar, int i10) {
                this.f83088a = i10;
                this.f83089b = eVar;
            }

            @Override // kg.AbstractC15388p0.d
            /* JADX INFO: renamed from: e */
            public <K extends K0, V> InterfaceC15375k0<K, V> mo79669e() {
                return C15390q0.m79673b(this.f83089b.mo79667c(), new c(this.f83088a));
            }
        }

        /* JADX INFO: renamed from: a */
        public d<K0, Object> m79670a() {
            return m79671b(2);
        }

        /* JADX INFO: renamed from: b */
        public d<K0, Object> m79671b(int i10) {
            C15374k.m79552b(i10, "expectedValuesPerKey");
            return new a(this, i10);
        }

        /* JADX INFO: renamed from: c */
        public abstract <K extends K0, V> Map<K, Collection<V>> mo79667c();
    }

    public /* synthetic */ AbstractC15388p0(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static e<Object> m79663a() {
        return m79664b(8);
    }

    /* JADX INFO: renamed from: b */
    public static e<Object> m79664b(int i10) {
        C15374k.m79552b(i10, "expectedKeys");
        return new a(i10);
    }

    /* JADX INFO: renamed from: c */
    public static e<Comparable> m79665c() {
        return m79666d(AbstractC15400v0.m79694d());
    }

    /* JADX INFO: renamed from: d */
    public static <K0> e<K0> m79666d(Comparator<K0> comparator) {
        C14892o.m77294l(comparator);
        return new b(comparator);
    }

    public AbstractC15388p0() {
    }
}
