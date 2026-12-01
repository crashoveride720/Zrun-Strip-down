package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class z01 implements a21 {

    /* JADX INFO: renamed from: a */
    public final float[] f60637a;

    /* JADX INFO: renamed from: b */
    public float[] f60638b;

    /* JADX INFO: renamed from: c */
    public float[] f60639c;

    /* JADX INFO: renamed from: d */
    public float[] f60640d;

    /* JADX INFO: renamed from: e */
    public double f60641e;

    /* JADX INFO: renamed from: f */
    public double f60642f;

    /* JADX INFO: renamed from: g */
    public double f60643g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ c41 f60644h;

    public z01(c41 c41Var) {
        Objects.requireNonNull(c41Var);
        this.f60644h = c41Var;
        this.f60637a = new float[c41Var.m47599h()];
        this.f60638b = new float[c41Var.m47599h() * c41Var.m47598g()];
        this.f60639c = new float[c41Var.m47599h() * c41Var.m47598g()];
        this.f60640d = new float[c41Var.m47599h() * c41Var.m47598g()];
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: L0 */
    public final void mo45906L0() {
        this.f60643g = this.f60641e;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: N */
    public final void mo45907N(int i10) {
        this.f60638b = m58456o(this.f60638b, this.f60644h.m47600i(), i10);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: N0 */
    public final /* synthetic */ Object mo45908N0() {
        return this.f60639c;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: S0 */
    public final void mo45909S0(int i10) {
        this.f60639c = m58456o(this.f60639c, this.f60644h.m47601j(), i10);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: a */
    public final int mo45910a(int i10, int i11, int i12) {
        return m58455n(this.f60637a, 0, i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: b */
    public final void mo45911b(int i10, int i11) {
        int iM47598g;
        int i12 = 0;
        while (true) {
            c41 c41Var = this.f60644h;
            if (i12 >= c41Var.m47599h() / i11) {
                return;
            }
            double d10 = 0.0d;
            int i13 = 0;
            while (true) {
                iM47598g = c41Var.m47598g() * i11;
                if (i13 < iM47598g) {
                    d10 += (double) this.f60638b[(c41Var.m47598g() * i10) + (iM47598g * i12) + i13];
                    i13++;
                }
            }
            this.f60637a[i12] = (float) (d10 / ((double) iM47598g));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: c */
    public final int mo45912c(int i10, int i11, int i12) {
        return m58455n(this.f60638b, i10, i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: d */
    public final void mo45913d(int i10, long j10, long j11) {
        int i11 = 0;
        while (true) {
            c41 c41Var = this.f60644h;
            if (i11 >= c41Var.m47598g()) {
                return;
            }
            float[] fArr = this.f60639c;
            int iM47598g = c41Var.m47598g();
            int iM47601j = c41Var.m47601j();
            float[] fArr2 = this.f60640d;
            int iM47598g2 = (c41Var.m47598g() * i10) + i11;
            float f10 = fArr2[iM47598g2];
            float f11 = fArr2[iM47598g2 + c41Var.m47598g()];
            long jM47604m = ((long) c41Var.m47604m()) * j10;
            long jM47603l = ((long) c41Var.m47603l()) * j11;
            long jM47603l2 = ((long) (c41Var.m47603l() + 1)) * j11;
            long j12 = jM47603l2 - jM47604m;
            long j13 = jM47603l2 - jM47603l;
            fArr[(iM47601j * iM47598g) + i11] = ((j12 * f10) + ((j13 - j12) * f11)) / j13;
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: e */
    public final void mo45914e() {
        this.f60643g = 0.0d;
        this.f60641e = 0.0d;
        this.f60642f = 0.0d;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: f */
    public final void mo45915f(int i10) {
        this.f60640d = m58456o(this.f60640d, this.f60644h.m47602k(), i10);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object mo45916g() {
        return this.f60640d;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: h */
    public final void mo45917h(ByteBuffer byteBuffer, int i10) {
        c41 c41Var = this.f60644h;
        byteBuffer.asFloatBuffer().put(this.f60639c, 0, c41Var.m47598g() * i10);
        byteBuffer.position(byteBuffer.position() + (i10 * 4 * c41Var.m47598g()));
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: i */
    public final void mo45918i(ByteBuffer byteBuffer, int i10) {
        c41 c41Var = this.f60644h;
        byteBuffer.asFloatBuffer().get(this.f60638b, c41Var.m47600i() * c41Var.m47598g(), i10 / 4);
        byteBuffer.position(byteBuffer.position() + i10);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: j */
    public final void mo45919j(int i10, int i11, int i12, int i13, int i14) {
        float[] fArr = this.f60639c;
        float[] fArr2 = this.f60638b;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i13 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i12 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                fArr[i18] = ((fArr2[i16] * (i10 - i19)) + (fArr2[i17] * i19)) / i10;
                i18 += i11;
                i16 += i11;
                i17 += i11;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: k */
    public final int mo45920k() {
        return 4;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object mo45921l() {
        return this.f60638b;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: m */
    public final void mo45922m(int i10, int i11) {
        for (int i12 = 0; i12 < this.f60644h.m47598g() * i11; i12++) {
            this.f60638b[i10 + i12] = 0.0f;
        }
    }

    /* JADX INFO: renamed from: n */
    public final int m58455n(float[] fArr, int i10, int i11, int i12) {
        int i13 = 255;
        int i14 = 0;
        double d10 = 0.0d;
        double d11 = 1.0d;
        int i15 = i11;
        while (true) {
            double d12 = i13;
            double d13 = i14;
            if (i15 > i12) {
                this.f60641e = d11 / d13;
                this.f60642f = d10 / d12;
                return i14;
            }
            int i16 = 0;
            double dAbs = 0.0d;
            while (i16 < i15) {
                int iM47598g = this.f60644h.m47598g() * i10;
                dAbs += (double) Math.abs(fArr[iM47598g + i16] - fArr[(iM47598g + i15) + i16]);
                i16++;
                i13 = i13;
            }
            int i17 = i13;
            double d14 = d13 * dAbs;
            double d15 = i15;
            double d16 = d11 * d15;
            if (d14 < d16) {
                d11 = dAbs;
            }
            if (d14 < d16) {
                i14 = i15;
            }
            double d17 = d12 * dAbs;
            double d18 = d15 * d10;
            if (d17 > d18) {
                d10 = dAbs;
            }
            i13 = d17 > d18 ? i15 : i17;
            i15++;
        }
    }

    /* JADX INFO: renamed from: o */
    public final float[] m58456o(float[] fArr, int i10, int i11) {
        c41 c41Var = this.f60644h;
        int length = fArr.length / c41Var.m47598g();
        return i10 + i11 <= length ? fArr : Arrays.copyOf(fArr, (((length * 3) / 2) + i11) * c41Var.m47598g());
    }

    @Override // com.google.android.gms.internal.ads.a21
    public final boolean zzc() {
        double d10 = this.f60641e;
        return d10 != 0.0d && this.f60644h.m47605n() != 0 && this.f60642f <= d10 * 3.0d && d10 + d10 > this.f60643g * 3.0d;
    }
}
