package com.google.android.gms.internal.ads;

import com.artillery.ctc.uitls.MemoryConstants;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class wi5 extends qi5 {

    /* JADX INFO: renamed from: b */
    public lv5 f59108b;

    /* JADX INFO: renamed from: c */
    public final si5 f59109c = new si5();

    /* JADX INFO: renamed from: d */
    public ByteBuffer f59110d;

    /* JADX INFO: renamed from: e */
    public long f59111e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f59112f;

    /* JADX INFO: renamed from: g */
    public final int f59113g;

    static {
        C9371qa.m54641b("media3.decoder");
    }

    public wi5(int i10, int i11) {
        this.f59113g = i10;
    }

    @Override // com.google.android.gms.internal.ads.qi5
    /* JADX INFO: renamed from: a */
    public void mo54705a() {
        super.mo54705a();
        ByteBuffer byteBuffer = this.f59110d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f59112f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m57431j(int i10) {
        ByteBuffer byteBuffer = this.f59112f;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f59112f = ByteBuffer.allocate(i10);
        } else {
            this.f59112f.clear();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m57432k(int i10) {
        ByteBuffer byteBuffer = this.f59110d;
        if (byteBuffer == null) {
            this.f59110d = m57435n(i10);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i11 = i10 + iPosition;
        if (iCapacity >= i11) {
            this.f59110d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM57435n = m57435n(i11);
        byteBufferM57435n.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM57435n.put(byteBuffer);
        }
        this.f59110d = byteBufferM57435n;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m57433l() {
        return m54713i(MemoryConstants.f12967GB);
    }

    /* JADX INFO: renamed from: m */
    public final void m57434m() {
        ByteBuffer byteBuffer = this.f59110d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f59112f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* JADX INFO: renamed from: n */
    public final ByteBuffer m57435n(int i10) {
        int i11 = this.f59113g;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f59110d;
        throw new vi5(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }
}
