package p421jl;

import java.util.Arrays;
import no.InterfaceC16567l;
import p765yn.C20796n;

/* JADX INFO: renamed from: jl.w2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C15050w2 {
    /* JADX INFO: renamed from: a */
    public static CharSequence m77841a(byte b10) {
        return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
    }

    /* JADX INFO: renamed from: c */
    public static final String m77843c(byte[] bArr) {
        return C20796n.m97684Z(bArr, "", null, null, 0, null, new InterfaceC16567l() { // from class: jl.v2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C15050w2.m77841a(((Byte) obj).byteValue());
            }
        }, 30, null);
    }
}
