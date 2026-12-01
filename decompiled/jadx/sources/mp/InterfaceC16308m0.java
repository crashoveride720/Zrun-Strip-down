package mp;

import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.m0 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16308m0<T> extends InterfaceC14675b<T> {

    /* JADX INFO: renamed from: mp.m0$a */
    public static final class a {
        @Deprecated
        /* JADX INFO: renamed from: a */
        public static <T> InterfaceC14675b<?>[] m82349a(InterfaceC16308m0<T> interfaceC16308m0) {
            return InterfaceC16308m0.super.typeParametersSerializers();
        }
    }

    InterfaceC14675b<?>[] childSerializers();

    default InterfaceC14675b<?>[] typeParametersSerializers() {
        return C16300k2.f85505a;
    }
}
