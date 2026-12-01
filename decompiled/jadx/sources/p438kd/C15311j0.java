package p438kd;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p456ld.C15678a;

/* JADX INFO: renamed from: kd.j0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15311j0 implements InterfaceC15317n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15317n f82765a;

    /* JADX INFO: renamed from: b */
    public long f82766b;

    /* JADX INFO: renamed from: c */
    public Uri f82767c = Uri.EMPTY;

    /* JADX INFO: renamed from: d */
    public Map<String, List<String>> f82768d = Collections.EMPTY_MAP;

    public C15311j0(InterfaceC15317n interfaceC15317n) {
        this.f82765a = (InterfaceC15317n) C15678a.m80393e(interfaceC15317n);
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: c */
    public Map<String, List<String>> mo79212c() {
        return this.f82765a.mo79212c();
    }

    @Override // p438kd.InterfaceC15317n
    public void close() throws IOException {
        this.f82765a.close();
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        return this.f82765a.getUri();
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) throws IOException {
        this.f82767c = c15321r.f82795a;
        this.f82768d = Collections.EMPTY_MAP;
        long jMo79138l = this.f82765a.mo79138l(c15321r);
        this.f82767c = (Uri) C15678a.m80393e(getUri());
        this.f82768d = mo79212c();
        return jMo79138l;
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: m */
    public void mo79196m(InterfaceC15313k0 interfaceC15313k0) {
        C15678a.m80393e(interfaceC15313k0);
        this.f82765a.mo79196m(interfaceC15313k0);
    }

    /* JADX INFO: renamed from: n */
    public long m79213n() {
        return this.f82766b;
    }

    /* JADX INFO: renamed from: o */
    public Uri m79214o() {
        return this.f82767c;
    }

    /* JADX INFO: renamed from: p */
    public Map<String, List<String>> m79215p() {
        return this.f82768d;
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f82765a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f82766b += (long) i12;
        }
        return i12;
    }
}
