package p754yb;

import java.io.IOException;
import java.util.Arrays;
import p438kd.InterfaceC15314l;
import p456ld.C15681b0;
import p640tb.C18822o1;

/* JADX INFO: renamed from: yb.y */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC20606y {

    /* JADX INFO: renamed from: yb.y$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f101377a;

        /* JADX INFO: renamed from: b */
        public final byte[] f101378b;

        /* JADX INFO: renamed from: c */
        public final int f101379c;

        /* JADX INFO: renamed from: d */
        public final int f101380d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f101377a = i10;
            this.f101378b = bArr;
            this.f101379c = i11;
            this.f101380d = i12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f101377a == aVar.f101377a && this.f101379c == aVar.f101379c && this.f101380d == aVar.f101380d && Arrays.equals(this.f101378b, aVar.f101378b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f101377a * 31) + Arrays.hashCode(this.f101378b)) * 31) + this.f101379c) * 31) + this.f101380d;
        }
    }

    /* JADX INFO: renamed from: a */
    default void m97150a(C15681b0 c15681b0, int i10) {
        mo88148d(c15681b0, i10, 0);
    }

    /* JADX INFO: renamed from: b */
    void mo88146b(long j10, int i10, int i11, int i12, a aVar);

    /* JADX INFO: renamed from: c */
    int mo88147c(InterfaceC15314l interfaceC15314l, int i10, boolean z10, int i11) throws IOException;

    /* JADX INFO: renamed from: d */
    void mo88148d(C15681b0 c15681b0, int i10, int i11);

    /* JADX INFO: renamed from: e */
    void mo88149e(C18822o1 c18822o1);

    /* JADX INFO: renamed from: f */
    default int m97151f(InterfaceC15314l interfaceC15314l, int i10, boolean z10) throws IOException {
        return mo88147c(interfaceC15314l, i10, z10, 0);
    }
}
