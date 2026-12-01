package p472m3;

import java.io.IOException;

/* JADX INFO: renamed from: m3.z */
/* JADX INFO: loaded from: classes.dex */
public class C15903z implements InterfaceC15891q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15891q f84370a;

    public C15903z(InterfaceC15891q interfaceC15891q) {
        this.f84370a = interfaceC15891q;
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: a */
    public int mo81217a(int i10) throws IOException {
        return this.f84370a.mo81217a(i10);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: b */
    public boolean mo81218b(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f84370a.mo81218b(bArr, i10, i11, z10);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: d */
    public void mo81219d() {
        this.f84370a.mo81219d();
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: e */
    public boolean mo81220e(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f84370a.mo81220e(bArr, i10, i11, z10);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: f */
    public long mo81221f() {
        return this.f84370a.mo81221f();
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: g */
    public void mo81222g(int i10) throws IOException {
        this.f84370a.mo81222g(i10);
    }

    @Override // p472m3.InterfaceC15891q
    public long getLength() {
        return this.f84370a.getLength();
    }

    @Override // p472m3.InterfaceC15891q
    public long getPosition() {
        return this.f84370a.getPosition();
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: h */
    public int mo81223h(byte[] bArr, int i10, int i11) throws IOException {
        return this.f84370a.mo81223h(bArr, i10, i11);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: i */
    public void mo81224i(int i10) throws IOException {
        this.f84370a.mo81224i(i10);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: j */
    public boolean mo81225j(int i10, boolean z10) throws IOException {
        return this.f84370a.mo81225j(i10, z10);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: k */
    public void mo81226k(byte[] bArr, int i10, int i11) throws IOException {
        this.f84370a.mo81226k(bArr, i10, i11);
    }

    @Override // p472m3.InterfaceC15891q
    /* JADX INFO: renamed from: m */
    public boolean mo81227m(int i10, boolean z10) throws IOException {
        return this.f84370a.mo81227m(i10, z10);
    }

    @Override // p472m3.InterfaceC15891q, p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f84370a.read(bArr, i10, i11);
    }

    @Override // p472m3.InterfaceC15891q
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f84370a.readFully(bArr, i10, i11);
    }
}
