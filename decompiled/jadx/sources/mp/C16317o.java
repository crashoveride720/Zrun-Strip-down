package mp;

import java.util.List;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15546l;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C16317o {

    /* JADX INFO: renamed from: a */
    public static final boolean f85527a;

    static {
        boolean z10;
        try {
            Class.forName("java.lang.ClassValue");
            z10 = true;
        } catch (Throwable unused) {
            z10 = false;
        }
        f85527a = z10;
    }

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC16344t2<T> m82364a(InterfaceC16567l<? super InterfaceC15538d<?>, ? extends InterfaceC14675b<T>> interfaceC16567l) {
        interfaceC16567l.getClass();
        return f85527a ? new C16341t(interfaceC16567l) : new C16361y(interfaceC16567l);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC16250a2<T> m82365b(InterfaceC16571p<? super InterfaceC15538d<Object>, ? super List<? extends InterfaceC15546l>, ? extends InterfaceC14675b<T>> interfaceC16571p) {
        interfaceC16571p.getClass();
        return f85527a ? new C16345u(interfaceC16571p) : new C16365z(interfaceC16571p);
    }
}
