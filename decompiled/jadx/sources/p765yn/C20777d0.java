package p765yn;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: yn.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20777d0 implements Map, Serializable, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public static final C20777d0 f102001a = new C20777d0();

    /* JADX INFO: renamed from: a */
    public boolean m97581a(Void r10) {
        r10.getClass();
        return false;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void get(Object obj) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public Set<Map.Entry> m97583c() {
        return C20779e0.f102002a;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof Void) {
            return m97581a((Void) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public Set<Object> m97584d() {
        return C20779e0.f102002a;
    }

    /* JADX INFO: renamed from: e */
    public int m97585e() {
        return 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry> entrySet() {
        return m97583c();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    /* JADX INFO: renamed from: f */
    public Collection m97586f() {
        return C20775c0.f101993a;
    }

    @Override // java.util.Map
    public int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Void remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return m97584d();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m97585e();
    }

    public String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return m97586f();
    }
}
