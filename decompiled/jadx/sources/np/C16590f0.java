package np;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p527oo.InterfaceC16999a;
import p528op.C17031n0;
import p765yn.C20771a0;

/* JADX INFO: renamed from: np.f0 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j(with = C16594h0.class)
public final class C16590f0 extends AbstractC16597j implements Map<String, AbstractC16597j>, InterfaceC16999a {
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a */
    public final Map<String, AbstractC16597j> f86328a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C16590f0(Map<String, ? extends AbstractC16597j> map) {
        super(null);
        map.getClass();
        this.f86328a = map;
    }

    /* JADX INFO: renamed from: e */
    public static CharSequence m83188e(Map.Entry entry) {
        entry.getClass();
        String str = (String) entry.getKey();
        AbstractC16597j abstractC16597j = (AbstractC16597j) entry.getValue();
        StringBuilder sb2 = new StringBuilder();
        C17031n0.m84606c(sb2, str);
        sb2.append(':');
        sb2.append(abstractC16597j);
        return sb2.toString();
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ AbstractC16597j compute(String str, BiFunction<? super String, ? super AbstractC16597j, ? extends AbstractC16597j> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ AbstractC16597j computeIfAbsent(String str, Function<? super String, ? extends AbstractC16597j> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ AbstractC16597j computeIfPresent(String str, BiFunction<? super String, ? super AbstractC16597j, ? extends AbstractC16597j> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return m83189i((String) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof AbstractC16597j) {
            return m83190j((AbstractC16597j) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<String, AbstractC16597j>> entrySet() {
        return m83192q();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return C15526s.m79938b(this.f86328a, obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC16597j get(Object obj) {
        if (obj instanceof String) {
            return m83191o((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f86328a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m83189i(String str) {
        str.getClass();
        return this.f86328a.containsKey(str);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f86328a.isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public boolean m83190j(AbstractC16597j abstractC16597j) {
        abstractC16597j.getClass();
        return this.f86328a.containsValue(abstractC16597j);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return m83193r();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ AbstractC16597j merge(String str, AbstractC16597j abstractC16597j, BiFunction<? super AbstractC16597j, ? super AbstractC16597j, ? extends AbstractC16597j> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: o */
    public AbstractC16597j m83191o(String str) {
        str.getClass();
        return this.f86328a.get(str);
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ AbstractC16597j put(String str, AbstractC16597j abstractC16597j) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends AbstractC16597j> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ AbstractC16597j putIfAbsent(String str, AbstractC16597j abstractC16597j) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: q */
    public Set<Map.Entry<String, AbstractC16597j>> m83192q() {
        return this.f86328a.entrySet();
    }

    /* JADX INFO: renamed from: r */
    public Set<String> m83193r() {
        return this.f86328a.keySet();
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ AbstractC16597j replace(String str, AbstractC16597j abstractC16597j) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super String, ? super AbstractC16597j, ? extends AbstractC16597j> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: s */
    public int m83194s() {
        return this.f86328a.size();
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m83194s();
    }

    /* JADX INFO: renamed from: t */
    public Collection<AbstractC16597j> m83195t() {
        return this.f86328a.values();
    }

    public String toString() {
        return C20771a0.m97542h0(this.f86328a.entrySet(), SystemInfoUtil.COMMA, "{", "}", 0, null, new InterfaceC16567l() { // from class: np.e0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16590f0.m83188e((Map.Entry) obj);
            }
        }, 24, null);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public AbstractC16597j remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<AbstractC16597j> values() {
        return m83195t();
    }

    /* JADX INFO: renamed from: np.f0$a */
    public static final class a {
        public a() {
        }

        public final InterfaceC14675b<C16590f0> serializer() {
            return C16594h0.f86346a;
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ boolean replace(String str, AbstractC16597j abstractC16597j, AbstractC16597j abstractC16597j2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
