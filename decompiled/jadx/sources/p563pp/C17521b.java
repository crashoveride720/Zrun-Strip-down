package p563pp;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.reflect.InterfaceC15538d;
import no.InterfaceC16567l;
import p399ip.InterfaceC14674a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14685l;
import p508o6.C16666h;

/* JADX INFO: renamed from: pp.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C17521b extends AbstractC17522c {

    /* JADX INFO: renamed from: a */
    public final Map<InterfaceC15538d<?>, AbstractC17520a> f89324a;

    /* JADX INFO: renamed from: b */
    public final Map<InterfaceC15538d<?>, Map<InterfaceC15538d<?>, InterfaceC14675b<?>>> f89325b;

    /* JADX INFO: renamed from: c */
    public final Map<InterfaceC15538d<?>, InterfaceC16567l<?, InterfaceC14685l<?>>> f89326c;

    /* JADX INFO: renamed from: d */
    public final Map<InterfaceC15538d<?>, Map<String, InterfaceC14675b<?>>> f89327d;

    /* JADX INFO: renamed from: e */
    public final Map<InterfaceC15538d<?>, InterfaceC16567l<String, InterfaceC14674a<?>>> f89328e;

    /* JADX INFO: renamed from: f */
    public final boolean f89329f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C17521b(Map<InterfaceC15538d<?>, ? extends AbstractC17520a> map, Map<InterfaceC15538d<?>, ? extends Map<InterfaceC15538d<?>, ? extends InterfaceC14675b<?>>> map2, Map<InterfaceC15538d<?>, ? extends InterfaceC16567l<?, ? extends InterfaceC14685l<?>>> map3, Map<InterfaceC15538d<?>, ? extends Map<String, ? extends InterfaceC14675b<?>>> map4, Map<InterfaceC15538d<?>, ? extends InterfaceC16567l<? super String, ? extends InterfaceC14674a<?>>> map5, boolean z10) {
        super(null);
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        map5.getClass();
        this.f89324a = map;
        this.f89325b = map2;
        this.f89326c = map3;
        this.f89327d = map4;
        this.f89328e = map5;
        this.f89329f = z10;
    }

    @Override // p563pp.AbstractC17522c
    /* JADX INFO: renamed from: a */
    public void mo85537a(InterfaceC17525f interfaceC17525f) {
        interfaceC17525f.getClass();
        for (Map.Entry<InterfaceC15538d<?>, AbstractC17520a> entry : this.f89324a.entrySet()) {
            InterfaceC15538d<?> key = entry.getKey();
            AbstractC17520a value = entry.getValue();
            if (value instanceof AbstractC17520a.a) {
                key.getClass();
                InterfaceC14675b<?> interfaceC14675bM85535b = ((AbstractC17520a.a) value).m85535b();
                interfaceC14675bM85535b.getClass();
                interfaceC17525f.mo84653d(key, interfaceC14675bM85535b);
            } else {
                if (!(value instanceof AbstractC17520a.b)) {
                    C16666h.m83504a();
                    return;
                }
                interfaceC17525f.mo84651b(key, ((AbstractC17520a.b) value).m85536b());
            }
        }
        for (Map.Entry<InterfaceC15538d<?>, Map<InterfaceC15538d<?>, InterfaceC14675b<?>>> entry2 : this.f89325b.entrySet()) {
            InterfaceC15538d<?> key2 = entry2.getKey();
            for (Map.Entry<InterfaceC15538d<?>, InterfaceC14675b<?>> entry3 : entry2.getValue().entrySet()) {
                InterfaceC15538d<?> key3 = entry3.getKey();
                InterfaceC14675b<?> value2 = entry3.getValue();
                key2.getClass();
                key3.getClass();
                value2.getClass();
                interfaceC17525f.mo84654e(key2, key3, value2);
            }
        }
        for (Map.Entry<InterfaceC15538d<?>, InterfaceC16567l<?, InterfaceC14685l<?>>> entry4 : this.f89326c.entrySet()) {
            InterfaceC15538d<?> key4 = entry4.getKey();
            InterfaceC16567l<?, InterfaceC14685l<?>> value3 = entry4.getValue();
            key4.getClass();
            value3.getClass();
            interfaceC17525f.mo84655f(key4, (InterfaceC16567l) C15520o0.m79916e(value3, 1));
        }
        for (Map.Entry<InterfaceC15538d<?>, InterfaceC16567l<String, InterfaceC14674a<?>>> entry5 : this.f89328e.entrySet()) {
            InterfaceC15538d<?> key5 = entry5.getKey();
            InterfaceC16567l<String, InterfaceC14674a<?>> value4 = entry5.getValue();
            key5.getClass();
            value4.getClass();
            interfaceC17525f.mo84652c(key5, (InterfaceC16567l) C15520o0.m79916e(value4, 1));
        }
    }

    @Override // p563pp.AbstractC17522c
    /* JADX INFO: renamed from: b */
    public <T> InterfaceC14675b<T> mo85538b(InterfaceC15538d<T> interfaceC15538d, List<? extends InterfaceC14675b<?>> list) {
        interfaceC15538d.getClass();
        list.getClass();
        AbstractC17520a abstractC17520a = this.f89324a.get(interfaceC15538d);
        InterfaceC14675b<T> interfaceC14675b = abstractC17520a != null ? (InterfaceC14675b<T>) abstractC17520a.m85534a(list) : null;
        if (interfaceC14675b instanceof InterfaceC14675b) {
            return interfaceC14675b;
        }
        return null;
    }

    @Override // p563pp.AbstractC17522c
    /* JADX INFO: renamed from: d */
    public boolean mo85539d() {
        return this.f89329f;
    }

    @Override // p563pp.AbstractC17522c
    /* JADX INFO: renamed from: e */
    public <T> InterfaceC14674a<T> mo85540e(InterfaceC15538d<? super T> interfaceC15538d, String str) {
        interfaceC15538d.getClass();
        Map<String, InterfaceC14675b<?>> map = this.f89327d.get(interfaceC15538d);
        InterfaceC14675b<?> interfaceC14675b = map != null ? map.get(str) : null;
        if (!(interfaceC14675b instanceof InterfaceC14675b)) {
            interfaceC14675b = null;
        }
        if (interfaceC14675b != null) {
            return interfaceC14675b;
        }
        InterfaceC16567l<String, InterfaceC14674a<?>> interfaceC16567l = this.f89328e.get(interfaceC15538d);
        InterfaceC16567l<String, InterfaceC14674a<?>> interfaceC16567l2 = C15520o0.m79922k(interfaceC16567l, 1) ? interfaceC16567l : null;
        if (interfaceC16567l2 != null) {
            return (InterfaceC14674a) interfaceC16567l2.invoke(str);
        }
        return null;
    }

    @Override // p563pp.AbstractC17522c
    /* JADX INFO: renamed from: f */
    public <T> InterfaceC14685l<T> mo85541f(InterfaceC15538d<? super T> interfaceC15538d, T t10) {
        interfaceC15538d.getClass();
        t10.getClass();
        if (!interfaceC15538d.mo79882f(t10)) {
            return null;
        }
        Map<InterfaceC15538d<?>, InterfaceC14675b<?>> map = this.f89325b.get(interfaceC15538d);
        InterfaceC14675b<?> interfaceC14675b = map != null ? map.get(C15512k0.m79893b(t10.getClass())) : null;
        InterfaceC14675b<?> interfaceC14675b2 = interfaceC14675b instanceof InterfaceC14685l ? interfaceC14675b : null;
        if (interfaceC14675b2 != null) {
            return interfaceC14675b2;
        }
        InterfaceC16567l<?, InterfaceC14685l<?>> interfaceC16567l = this.f89326c.get(interfaceC15538d);
        InterfaceC16567l<?, InterfaceC14685l<?>> interfaceC16567l2 = C15520o0.m79922k(interfaceC16567l, 1) ? interfaceC16567l : null;
        if (interfaceC16567l2 != null) {
            return (InterfaceC14685l) interfaceC16567l2.invoke(t10);
        }
        return null;
    }
}
