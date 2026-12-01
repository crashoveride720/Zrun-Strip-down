package p603rc;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p438kd.C15321r;
import p438kd.InterfaceC15313k0;
import p438kd.InterfaceC15317n;
import p456ld.C15678a;
import p456ld.C15681b0;

/* JADX INFO: renamed from: rc.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C18068k implements InterfaceC15317n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15317n f92895a;

    /* JADX INFO: renamed from: b */
    public final int f92896b;

    /* JADX INFO: renamed from: c */
    public final a f92897c;

    /* JADX INFO: renamed from: d */
    public final byte[] f92898d;

    /* JADX INFO: renamed from: e */
    public int f92899e;

    /* JADX INFO: renamed from: rc.k$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo88075c(C15681b0 c15681b0);
    }

    public C18068k(InterfaceC15317n interfaceC15317n, int i10, a aVar) {
        C15678a.m80389a(i10 > 0);
        this.f92895a = interfaceC15317n;
        this.f92896b = i10;
        this.f92897c = aVar;
        this.f92898d = new byte[1];
        this.f92899e = i10;
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: c */
    public Map<String, List<String>> mo79212c() {
        return this.f92895a.mo79212c();
    }

    @Override // p438kd.InterfaceC15317n
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        return this.f92895a.getUri();
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) {
        throw new UnsupportedOperationException();
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: m */
    public void mo79196m(InterfaceC15313k0 interfaceC15313k0) {
        C15678a.m80393e(interfaceC15313k0);
        this.f92895a.mo79196m(interfaceC15313k0);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m88176n() throws IOException {
        if (this.f92895a.read(this.f92898d, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.f92898d[0] & 255) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int i13 = this.f92895a.read(bArr, i12, i11);
            if (i13 == -1) {
                return false;
            }
            i12 += i13;
            i11 -= i13;
        }
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        if (i10 > 0) {
            this.f92897c.mo88075c(new C15681b0(bArr, i10));
        }
        return true;
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f92899e == 0) {
            if (!m88176n()) {
                return -1;
            }
            this.f92899e = this.f92896b;
        }
        int i12 = this.f92895a.read(bArr, i10, Math.min(this.f92899e, i11));
        if (i12 != -1) {
            this.f92899e -= i12;
        }
        return i12;
    }
}
