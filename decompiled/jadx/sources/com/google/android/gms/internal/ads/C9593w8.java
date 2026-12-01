package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.w8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9593w8 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8809b6 f58962a = new C8996g7(65496, 2, "image/jpeg");

    /* JADX INFO: renamed from: b */
    public final InterfaceC8809b6 f58963b = new C9630x8();

    /* JADX INFO: renamed from: c */
    public InterfaceC8919e6 f58964c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8809b6 f58965d;

    /* JADX INFO: renamed from: e */
    public Pair f58966e;

    public C9593w8(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        InterfaceC8809b6 interfaceC8809b6 = this.f58965d;
        if (interfaceC8809b6 != null) {
            interfaceC8809b6.mo46837a(j10, j11);
        } else {
            this.f58966e = Pair.create(Long.valueOf(j10), Long.valueOf(j11));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        if (this.f58963b.mo46838c(interfaceC8845c6)) {
            return true;
        }
        interfaceC8845c6.mo47642K0();
        return this.f58962a.mo46838c(interfaceC8845c6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        if (this.f58965d == null) {
            InterfaceC8809b6 interfaceC8809b6 = this.f58963b;
            if (!interfaceC8809b6.mo46838c(interfaceC8845c6)) {
                interfaceC8809b6 = this.f58962a;
            }
            this.f58965d = interfaceC8809b6;
            interfaceC8845c6.mo47642K0();
            Pair pair = this.f58966e;
            if (pair != null) {
                this.f58965d.mo46837a(((Long) pair.first).longValue(), ((Long) this.f58966e.second).longValue());
                this.f58966e = null;
            }
            InterfaceC8809b6 interfaceC8809b7 = this.f58965d;
            InterfaceC8919e6 interfaceC8919e6 = this.f58964c;
            interfaceC8919e6.getClass();
            interfaceC8809b7.mo46841f(interfaceC8919e6);
        }
        return this.f58965d.mo46839d(interfaceC8845c6, c8810b7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f58964c = interfaceC8919e6;
    }
}
