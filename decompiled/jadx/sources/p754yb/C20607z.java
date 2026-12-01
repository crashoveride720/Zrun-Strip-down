package p754yb;

import java.io.IOException;
import p456ld.C15678a;
import p679vb.C19286b;

/* JADX INFO: renamed from: yb.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C20607z {

    /* JADX INFO: renamed from: a */
    public final byte[] f101381a = new byte[10];

    /* JADX INFO: renamed from: b */
    public boolean f101382b;

    /* JADX INFO: renamed from: c */
    public int f101383c;

    /* JADX INFO: renamed from: d */
    public long f101384d;

    /* JADX INFO: renamed from: e */
    public int f101385e;

    /* JADX INFO: renamed from: f */
    public int f101386f;

    /* JADX INFO: renamed from: g */
    public int f101387g;

    /* JADX INFO: renamed from: a */
    public void m97152a(InterfaceC20606y interfaceC20606y, InterfaceC20606y.a aVar) {
        if (this.f101383c > 0) {
            interfaceC20606y.mo88146b(this.f101384d, this.f101385e, this.f101386f, this.f101387g, aVar);
            this.f101383c = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m97153b() {
        this.f101382b = false;
        this.f101383c = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m97154c(InterfaceC20606y interfaceC20606y, long j10, int i10, int i11, int i12, InterfaceC20606y.a aVar) {
        C15678a.m80395g(this.f101387g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f101382b) {
            int i13 = this.f101383c;
            int i14 = i13 + 1;
            this.f101383c = i14;
            if (i13 == 0) {
                this.f101384d = j10;
                this.f101385e = i10;
                this.f101386f = 0;
            }
            this.f101386f += i11;
            this.f101387g = i12;
            if (i14 >= 16) {
                m97152a(interfaceC20606y, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m97155d(InterfaceC20590i interfaceC20590i) throws IOException {
        if (this.f101382b) {
            return;
        }
        interfaceC20590i.mo97096k(this.f101381a, 0, 10);
        interfaceC20590i.mo97090d();
        if (C19286b.m93166i(this.f101381a) == 0) {
            return;
        }
        this.f101382b = true;
    }
}
