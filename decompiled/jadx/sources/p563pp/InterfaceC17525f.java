package p563pp;

import java.util.List;
import kotlin.reflect.InterfaceC15538d;
import no.InterfaceC16567l;
import p399ip.InterfaceC14674a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14685l;

/* JADX INFO: renamed from: pp.f */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC17525f {
    /* JADX INFO: renamed from: a */
    static InterfaceC14675b m85544a(InterfaceC14675b interfaceC14675b, List list) {
        list.getClass();
        return interfaceC14675b;
    }

    /* JADX INFO: renamed from: b */
    <T> void mo84651b(InterfaceC15538d<T> interfaceC15538d, InterfaceC16567l<? super List<? extends InterfaceC14675b<?>>, ? extends InterfaceC14675b<?>> interfaceC16567l);

    /* JADX INFO: renamed from: c */
    <Base> void mo84652c(InterfaceC15538d<Base> interfaceC15538d, InterfaceC16567l<? super String, ? extends InterfaceC14674a<? extends Base>> interfaceC16567l);

    /* JADX INFO: renamed from: d */
    default <T> void mo84653d(InterfaceC15538d<T> interfaceC15538d, final InterfaceC14675b<T> interfaceC14675b) {
        interfaceC15538d.getClass();
        interfaceC14675b.getClass();
        mo84651b(interfaceC15538d, new InterfaceC16567l() { // from class: pp.e
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return InterfaceC17525f.m85544a(interfaceC14675b, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    <Base, Sub extends Base> void mo84654e(InterfaceC15538d<Base> interfaceC15538d, InterfaceC15538d<Sub> interfaceC15538d2, InterfaceC14675b<Sub> interfaceC14675b);

    /* JADX INFO: renamed from: f */
    <Base> void mo84655f(InterfaceC15538d<Base> interfaceC15538d, InterfaceC16567l<? super Base, ? extends InterfaceC14685l<? super Base>> interfaceC16567l);
}
