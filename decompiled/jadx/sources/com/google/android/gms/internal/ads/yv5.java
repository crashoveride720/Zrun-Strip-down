package com.google.android.gms.internal.ads;

import com.artillery.ctc.uitls.MemoryConstants;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class yv5 extends wi5 {

    /* JADX INFO: renamed from: h */
    public long f60520h;

    /* JADX INFO: renamed from: i */
    public int f60521i;

    /* JADX INFO: renamed from: j */
    public int f60522j;

    public yv5() {
        super(2, 0);
        this.f60522j = 32;
    }

    @Override // com.google.android.gms.internal.ads.wi5, com.google.android.gms.internal.ads.qi5
    /* JADX INFO: renamed from: a */
    public final void mo54705a() {
        super.mo54705a();
        this.f60521i = 0;
    }

    /* JADX INFO: renamed from: o */
    public final void m58384o(int i10) {
        this.f60522j = i10;
    }

    /* JADX INFO: renamed from: p */
    public final long m58385p() {
        return this.f60520h;
    }

    /* JADX INFO: renamed from: q */
    public final int m58386q() {
        return this.f60521i;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m58387r() {
        return this.f60521i > 0;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m58388s(wi5 wi5Var) {
        ByteBuffer byteBuffer;
        g64.m49630a(!wi5Var.m54713i(MemoryConstants.f12967GB));
        g64.m49630a(!wi5Var.m54713i(268435456));
        g64.m49630a(!wi5Var.m54713i(4));
        if (m58387r()) {
            if (this.f60521i >= this.f60522j) {
                return false;
            }
            ByteBuffer byteBuffer2 = wi5Var.f59110d;
            if (byteBuffer2 != null && (byteBuffer = this.f59110d) != null && byteBuffer.position() + byteBuffer2.remaining() > 3072000) {
                return false;
            }
        }
        int i10 = this.f60521i;
        this.f60521i = i10 + 1;
        if (i10 == 0) {
            this.f59111e = wi5Var.f59111e;
            if (wi5Var.m54713i(1)) {
                m54711g(1);
            }
        }
        ByteBuffer byteBuffer3 = wi5Var.f59110d;
        if (byteBuffer3 != null) {
            m57432k(byteBuffer3.remaining());
            this.f59110d.put(byteBuffer3);
        }
        this.f60520h = wi5Var.f59111e;
        return true;
    }
}
