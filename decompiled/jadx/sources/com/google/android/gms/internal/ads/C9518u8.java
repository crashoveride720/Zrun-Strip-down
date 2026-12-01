package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.u8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9518u8 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8809b6 f57815a = new C8996g7(-1, -1, "image/heif");

    /* JADX INFO: renamed from: b */
    public final InterfaceC8809b6 f57816b = new C9481t8();

    /* JADX INFO: renamed from: c */
    public InterfaceC8919e6 f57817c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8809b6 f57818d;

    /* JADX INFO: renamed from: e */
    public Pair f57819e;

    public C9518u8(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
        this.f57816b.mo46836G0();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        InterfaceC8809b6 interfaceC8809b6 = this.f57818d;
        if (interfaceC8809b6 != null) {
            interfaceC8809b6.mo46837a(j10, j11);
        } else {
            this.f57819e = Pair.create(Long.valueOf(j10), Long.valueOf(j11));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        if (C9555v8.m56862a(interfaceC8845c6, true)) {
            return true;
        }
        interfaceC8845c6.mo47642K0();
        return C9555v8.m56862a(interfaceC8845c6, false);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        if (this.f57818d == null) {
            InterfaceC8809b6 interfaceC8809b6 = this.f57816b;
            if (!interfaceC8809b6.mo46838c(interfaceC8845c6)) {
                interfaceC8809b6 = this.f57815a;
            }
            this.f57818d = interfaceC8809b6;
            interfaceC8845c6.mo47642K0();
            Pair pair = this.f57819e;
            if (pair != null) {
                this.f57818d.mo46837a(((Long) pair.first).longValue(), ((Long) this.f57819e.second).longValue());
                this.f57819e = null;
            }
            InterfaceC8809b6 interfaceC8809b7 = this.f57818d;
            InterfaceC8919e6 interfaceC8919e6 = this.f57817c;
            interfaceC8919e6.getClass();
            interfaceC8809b7.mo46841f(interfaceC8919e6);
        }
        return this.f57818d.mo46839d(interfaceC8845c6, c8810b7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f57817c = interfaceC8919e6;
    }
}
