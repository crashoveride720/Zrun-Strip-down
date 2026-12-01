package kg;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: kg.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C15362g<K, V> extends AbstractC15365h<K, V> {

    /* JADX INFO: renamed from: g */
    public transient int f83011g;

    public C15362g(int i10, int i11) {
        super(C15402w0.m79710c(i10));
        C15374k.m79552b(i11, "expectedValuesPerKey");
        this.f83011g = i11;
    }

    /* JADX INFO: renamed from: D */
    public static <K, V> C15362g<K, V> m79474D() {
        return new C15362g<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kg.AbstractC15350c
    /* JADX INFO: renamed from: C */
    public /* bridge */ /* synthetic */ List get(Object obj) {
        return super.get(obj);
    }

    @Override // kg.AbstractC15353d
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public List<V> mo79390t() {
        return new ArrayList(this.f83011g);
    }

    @Override // kg.AbstractC15353d, kg.AbstractC15359f, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Collection mo79383a() {
        return super.mo79383a();
    }

    @Override // kg.AbstractC15350c, kg.AbstractC15359f, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ Map mo79369b() {
        return super.mo79369b();
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo79427c(Object obj, Object obj2) {
        return super.mo79427c(obj, obj2);
    }

    @Override // kg.AbstractC15353d, kg.InterfaceC15386o0
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ boolean mo79428d(Object obj) {
        return super.mo79428d(obj);
    }

    @Override // kg.AbstractC15350c, kg.AbstractC15359f
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // kg.AbstractC15359f
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo79460j() {
        return super.mo79460j();
    }

    @Override // kg.AbstractC15359f
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ Set mo79461k() {
        return super.mo79461k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kg.AbstractC15350c, kg.AbstractC15353d, kg.InterfaceC15386o0
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // kg.AbstractC15359f, kg.InterfaceC15386o0
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // kg.AbstractC15353d, kg.InterfaceC15386o0
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // kg.AbstractC15359f
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // kg.AbstractC15353d, kg.AbstractC15359f, kg.InterfaceC15386o0
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    public C15362g() {
        this(12, 3);
    }
}
