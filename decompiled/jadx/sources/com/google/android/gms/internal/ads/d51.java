package com.google.android.gms.internal.ads;

import com.zijun.voicelib.llm.LlmConfig;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class d51 implements xy0 {

    /* JADX INFO: renamed from: b */
    public int f45723b;

    /* JADX INFO: renamed from: c */
    public float f45724c = 1.0f;

    /* JADX INFO: renamed from: d */
    public float f45725d = 1.0f;

    /* JADX INFO: renamed from: e */
    public tu0 f45726e;

    /* JADX INFO: renamed from: f */
    public tu0 f45727f;

    /* JADX INFO: renamed from: g */
    public tu0 f45728g;

    /* JADX INFO: renamed from: h */
    public tu0 f45729h;

    /* JADX INFO: renamed from: i */
    public boolean f45730i;

    /* JADX INFO: renamed from: j */
    public c41 f45731j;

    /* JADX INFO: renamed from: k */
    public ByteBuffer f45732k;

    /* JADX INFO: renamed from: l */
    public ByteBuffer f45733l;

    /* JADX INFO: renamed from: m */
    public long f45734m;

    /* JADX INFO: renamed from: n */
    public long f45735n;

    /* JADX INFO: renamed from: o */
    public boolean f45736o;

    public d51() {
        tu0 tu0Var = tu0.f57386e;
        this.f45726e = tu0Var;
        this.f45727f = tu0Var;
        this.f45728g = tu0Var;
        this.f45729h = tu0Var;
        ByteBuffer byteBuffer = xy0.f59964a;
        this.f45732k = byteBuffer;
        this.f45733l = byteBuffer;
        this.f45723b = -1;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: G0 */
    public final ByteBuffer mo48069G0() {
        int iM47597f;
        c41 c41Var = this.f45731j;
        if (c41Var != null && (iM47597f = c41Var.m47597f()) > 0) {
            if (this.f45732k.capacity() < iM47597f) {
                this.f45732k = ByteBuffer.allocateDirect(iM47597f).order(ByteOrder.nativeOrder());
            } else {
                this.f45732k.clear();
            }
            c41Var.m47594c(this.f45732k);
            this.f45732k.flip();
            this.f45735n += (long) iM47597f;
            this.f45733l = this.f45732k;
        }
        ByteBuffer byteBuffer = this.f45733l;
        this.f45733l = xy0.f59964a;
        return byteBuffer;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: I0 */
    public final void mo48070I0() {
        this.f45724c = 1.0f;
        this.f45725d = 1.0f;
        tu0 tu0Var = tu0.f57386e;
        this.f45726e = tu0Var;
        this.f45727f = tu0Var;
        this.f45728g = tu0Var;
        this.f45729h = tu0Var;
        ByteBuffer byteBuffer = xy0.f59964a;
        this.f45732k = byteBuffer;
        this.f45733l = byteBuffer;
        this.f45723b = -1;
        this.f45730i = false;
        this.f45731j = null;
        this.f45734m = 0L;
        this.f45735n = 0L;
        this.f45736o = false;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: a */
    public final long mo48071a(long j10) {
        if (this.f45735n < 1024) {
            return (long) (j10 / ((double) this.f45724c));
        }
        long j11 = this.f45734m;
        c41 c41Var = this.f45731j;
        c41Var.getClass();
        long jM47592a = j11 - ((long) c41Var.m47592a());
        int i10 = this.f45729h.f57387a;
        int i11 = this.f45728g.f57387a;
        long j12 = this.f45735n;
        return i10 == i11 ? m93.m52702W(j10, j12, jM47592a, RoundingMode.DOWN) : m93.m52702W(j10, j12 * ((long) i11), jM47592a * ((long) i10), RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: b */
    public final void mo48072b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            c41 c41Var = this.f45731j;
            c41Var.getClass();
            this.f45734m += (long) byteBuffer.remaining();
            c41Var.m47593b(byteBuffer);
        }
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: c */
    public final void mo48073c(vw0 vw0Var) {
        if (zzc()) {
            tu0 tu0Var = this.f45726e;
            this.f45728g = tu0Var;
            tu0 tu0Var2 = this.f45727f;
            this.f45729h = tu0Var2;
            if (this.f45730i) {
                this.f45731j = new c41(tu0Var.f57387a, tu0Var.f57388b, this.f45724c, this.f45725d, tu0Var2.f57387a, tu0Var.f57389c == 4);
            } else {
                c41 c41Var = this.f45731j;
                if (c41Var != null) {
                    c41Var.m47596e();
                }
            }
        }
        this.f45733l = xy0.f59964a;
        this.f45734m = 0L;
        this.f45735n = 0L;
        this.f45736o = false;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: d */
    public final tu0 mo48074d(tu0 tu0Var) throws wx0 {
        int i10 = tu0Var.f57389c;
        if (i10 != 2 && i10 != 4) {
            throw new wx0("Unhandled input format:", tu0Var);
        }
        int i11 = this.f45723b;
        if (i11 == -1) {
            i11 = tu0Var.f57387a;
        }
        this.f45726e = tu0Var;
        tu0 tu0Var2 = new tu0(i11, tu0Var.f57388b, i10);
        this.f45727f = tu0Var2;
        this.f45730i = true;
        return tu0Var2;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: e */
    public final boolean mo48075e() {
        if (!this.f45736o) {
            return false;
        }
        c41 c41Var = this.f45731j;
        return c41Var == null || c41Var.m47597f() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m48076f(float f10) {
        g64.m49630a(f10 > LlmConfig.TEMPERATURE_MIN);
        if (this.f45724c != f10) {
            this.f45724c = f10;
            this.f45730i = true;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m48077g(float f10) {
        g64.m49630a(f10 > LlmConfig.TEMPERATURE_MIN);
        if (this.f45725d != f10) {
            this.f45725d = f10;
            this.f45730i = true;
        }
    }

    /* JADX INFO: renamed from: h */
    public final long m48078h(long j10) {
        if (this.f45735n < 1024) {
            return (long) (((double) this.f45724c) * j10);
        }
        long j11 = this.f45734m;
        c41 c41Var = this.f45731j;
        c41Var.getClass();
        long jM47592a = j11 - ((long) c41Var.m47592a());
        int i10 = this.f45729h.f57387a;
        int i11 = this.f45728g.f57387a;
        long j12 = this.f45735n;
        return i10 == i11 ? m93.m52702W(j10, jM47592a, j12, RoundingMode.DOWN) : m93.m52702W(j10, jM47592a * ((long) i10), j12 * ((long) i11), RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: i */
    public final void mo48079i() {
        c41 c41Var = this.f45731j;
        if (c41Var != null) {
            c41Var.m47595d();
        }
        this.f45736o = true;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    public final boolean zzc() {
        if (this.f45727f.f57387a != -1) {
            return Math.abs(this.f45724c + (-1.0f)) >= 1.0E-4f || Math.abs(this.f45725d + (-1.0f)) >= 1.0E-4f || this.f45727f.f57387a != this.f45726e.f57387a;
        }
        return false;
    }
}
