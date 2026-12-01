package p472m3;

import java.io.EOFException;
import p005a4.C0131h;
import p567q2.C17593z;
import p631t2.C18615i0;

/* JADX INFO: renamed from: m3.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15866d0 {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f84200a = new C18615i0(10);

    /* JADX INFO: renamed from: a */
    public C17593z m81137a(InterfaceC15891q interfaceC15891q, C0131h.a aVar) throws Throwable {
        C17593z c17593zM688e = null;
        int i10 = 0;
        while (true) {
            try {
                interfaceC15891q.mo81226k(this.f84200a.m90119f(), 0, 10);
                this.f84200a.m90112a0(0);
                if (this.f84200a.m90099O() != 4801587) {
                    break;
                }
                this.f84200a.m90114b0(3);
                int iM90095K = this.f84200a.m90095K();
                int i11 = iM90095K + 10;
                if (c17593zM688e == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f84200a.m90119f(), 0, bArr, 0, 10);
                    interfaceC15891q.mo81226k(bArr, 10, iM90095K);
                    c17593zM688e = new C0131h(aVar).m688e(bArr, i11);
                } else {
                    interfaceC15891q.mo81222g(iM90095K);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81222g(i10);
        return c17593zM688e;
    }
}
