package p472m3;

import androidx.media3.common.C1072a;
import java.io.IOException;
import p567q2.InterfaceC17566j;
import p614rp.C18221f;
import p631t2.C18615i0;

/* JADX INFO: renamed from: m3.n */
/* JADX INFO: loaded from: classes.dex */
public final class C15885n implements InterfaceC15888o0 {

    /* JADX INFO: renamed from: a */
    public final byte[] f84302a = new byte[4096];

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: a */
    public void mo72592a(C1072a c1072a) {
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: b */
    public void mo72593b(long j10, int i10, int i11, int i12, InterfaceC15888o0.a aVar) {
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: c */
    public int mo72594c(InterfaceC17566j interfaceC17566j, int i10, boolean z10, int i11) throws IOException {
        int i12 = interfaceC17566j.read(this.f84302a, 0, Math.min(this.f84302a.length, i10));
        if (i12 != -1) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: g */
    public void mo72595g(C18615i0 c18615i0, int i10, int i11) {
        c18615i0.m90114b0(i10);
    }
}
