package p472m3;

import androidx.media3.common.C1072a;
import java.io.IOException;
import java.util.Arrays;
import p567q2.InterfaceC17566j;
import p631t2.C18615i0;

/* JADX INFO: renamed from: m3.o0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15888o0 {

    /* JADX INFO: renamed from: m3.o0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f84318a;

        /* JADX INFO: renamed from: b */
        public final byte[] f84319b;

        /* JADX INFO: renamed from: c */
        public final int f84320c;

        /* JADX INFO: renamed from: d */
        public final int f84321d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f84318a = i10;
            this.f84319b = bArr;
            this.f84320c = i11;
            this.f84321d = i12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f84318a == aVar.f84318a && this.f84320c == aVar.f84320c && this.f84321d == aVar.f84321d && Arrays.equals(this.f84319b, aVar.f84319b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f84318a * 31) + Arrays.hashCode(this.f84319b)) * 31) + this.f84320c) * 31) + this.f84321d;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo72592a(C1072a c1072a);

    /* JADX INFO: renamed from: b */
    void mo72593b(long j10, int i10, int i11, int i12, a aVar);

    /* JADX INFO: renamed from: c */
    int mo72594c(InterfaceC17566j interfaceC17566j, int i10, boolean z10, int i11) throws IOException;

    /* JADX INFO: renamed from: d */
    default void m81266d(long j10) {
    }

    /* JADX INFO: renamed from: e */
    default int m81267e(InterfaceC17566j interfaceC17566j, int i10, boolean z10) throws IOException {
        return mo72594c(interfaceC17566j, i10, z10, 0);
    }

    /* JADX INFO: renamed from: f */
    default void m81268f(C18615i0 c18615i0, int i10) {
        mo72595g(c18615i0, i10, 0);
    }

    /* JADX INFO: renamed from: g */
    void mo72595g(C18615i0 c18615i0, int i10, int i11);
}
