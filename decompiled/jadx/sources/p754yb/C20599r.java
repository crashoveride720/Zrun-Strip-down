package p754yb;

import java.io.IOException;

/* JADX INFO: renamed from: yb.r */
/* JADX INFO: loaded from: classes3.dex */
public class C20599r implements InterfaceC20590i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20590i f101360a;

    public C20599r(InterfaceC20590i interfaceC20590i) {
        this.f101360a = interfaceC20590i;
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: a */
    public int mo97088a(int i10) throws IOException {
        return this.f101360a.mo97088a(i10);
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: b */
    public boolean mo97089b(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f101360a.mo97089b(bArr, i10, i11, z10);
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: d */
    public void mo97090d() {
        this.f101360a.mo97090d();
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: e */
    public boolean mo97091e(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f101360a.mo97091e(bArr, i10, i11, z10);
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: f */
    public long mo9212f() {
        return this.f101360a.mo9212f();
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: g */
    public void mo97092g(int i10) throws IOException {
        this.f101360a.mo97092g(i10);
    }

    @Override // p754yb.InterfaceC20590i
    public long getLength() {
        return this.f101360a.getLength();
    }

    @Override // p754yb.InterfaceC20590i
    public long getPosition() {
        return this.f101360a.getPosition();
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: h */
    public int mo97093h(byte[] bArr, int i10, int i11) throws IOException {
        return this.f101360a.mo97093h(bArr, i10, i11);
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: i */
    public void mo97094i(int i10) throws IOException {
        this.f101360a.mo97094i(i10);
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: j */
    public boolean mo97095j(int i10, boolean z10) throws IOException {
        return this.f101360a.mo97095j(i10, z10);
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: k */
    public void mo97096k(byte[] bArr, int i10, int i11) throws IOException {
        this.f101360a.mo97096k(bArr, i10, i11);
    }

    @Override // p754yb.InterfaceC20590i, p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f101360a.read(bArr, i10, i11);
    }

    @Override // p754yb.InterfaceC20590i
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f101360a.readFully(bArr, i10, i11);
    }
}
