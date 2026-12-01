package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class b31 implements a21 {

    /* JADX INFO: renamed from: a */
    public final short[] f43326a;

    /* JADX INFO: renamed from: b */
    public short[] f43327b;

    /* JADX INFO: renamed from: c */
    public short[] f43328c;

    /* JADX INFO: renamed from: d */
    public short[] f43329d;

    /* JADX INFO: renamed from: e */
    public int f43330e;

    /* JADX INFO: renamed from: f */
    public int f43331f;

    /* JADX INFO: renamed from: g */
    public int f43332g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ c41 f43333h;

    public b31(c41 c41Var) {
        Objects.requireNonNull(c41Var);
        this.f43333h = c41Var;
        this.f43326a = new short[c41Var.m47599h()];
        this.f43327b = new short[c41Var.m47599h() * c41Var.m47598g()];
        this.f43328c = new short[c41Var.m47599h() * c41Var.m47598g()];
        this.f43329d = new short[c41Var.m47599h() * c41Var.m47598g()];
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: L0 */
    public final void mo45906L0() {
        this.f43332g = this.f43330e;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: N */
    public final void mo45907N(int i10) {
        this.f43327b = m46808o(this.f43327b, this.f43333h.m47600i(), i10);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: N0 */
    public final /* synthetic */ Object mo45908N0() {
        return this.f43328c;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: S0 */
    public final void mo45909S0(int i10) {
        this.f43328c = m46808o(this.f43328c, this.f43333h.m47601j(), i10);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: a */
    public final int mo45910a(int i10, int i11, int i12) {
        return m46807n(this.f43326a, 0, i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: b */
    public final void mo45911b(int i10, int i11) {
        int iM47598g;
        short[] sArr = this.f43327b;
        int i12 = 0;
        while (true) {
            c41 c41Var = this.f43333h;
            if (i12 >= c41Var.m47599h() / i11) {
                return;
            }
            int i13 = 0;
            int i14 = 0;
            while (true) {
                iM47598g = c41Var.m47598g() * i11;
                if (i13 < iM47598g) {
                    i14 += sArr[(c41Var.m47598g() * i10) + (iM47598g * i12) + i13];
                    i13++;
                }
            }
            this.f43326a[i12] = (short) (i14 / iM47598g);
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: c */
    public final int mo45912c(int i10, int i11, int i12) {
        return m46807n(this.f43327b, i10, i11, i12);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: d */
    public final void mo45913d(int i10, long j10, long j11) {
        int i11 = 0;
        while (true) {
            c41 c41Var = this.f43333h;
            if (i11 >= c41Var.m47598g()) {
                return;
            }
            short[] sArr = this.f43328c;
            int iM47598g = c41Var.m47598g();
            int iM47601j = c41Var.m47601j();
            short[] sArr2 = this.f43329d;
            int iM47598g2 = (c41Var.m47598g() * i10) + i11;
            short s10 = sArr2[iM47598g2];
            short s11 = sArr2[iM47598g2 + c41Var.m47598g()];
            long jM47604m = ((long) c41Var.m47604m()) * j10;
            long jM47603l = ((long) c41Var.m47603l()) * j11;
            long jM47603l2 = ((long) (c41Var.m47603l() + 1)) * j11;
            int i12 = i11;
            long j12 = jM47603l2 - jM47603l;
            long j13 = jM47603l2 - jM47604m;
            sArr[(iM47601j * iM47598g) + i12] = (short) (((j13 * ((long) s10)) + ((j12 - j13) * ((long) s11))) / j12);
            i11 = i12 + 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: e */
    public final void mo45914e() {
        this.f43332g = 0;
        this.f43330e = 0;
        this.f43331f = 0;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: f */
    public final void mo45915f(int i10) {
        this.f43329d = m46808o(this.f43329d, this.f43333h.m47602k(), i10);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object mo45916g() {
        return this.f43329d;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: h */
    public final void mo45917h(ByteBuffer byteBuffer, int i10) {
        c41 c41Var = this.f43333h;
        byteBuffer.asShortBuffer().put(this.f43328c, 0, c41Var.m47598g() * i10);
        byteBuffer.position(byteBuffer.position() + ((i10 + i10) * c41Var.m47598g()));
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: i */
    public final void mo45918i(ByteBuffer byteBuffer, int i10) {
        c41 c41Var = this.f43333h;
        byteBuffer.asShortBuffer().get(this.f43327b, c41Var.m47600i() * c41Var.m47598g(), i10 / 2);
        byteBuffer.position(byteBuffer.position() + i10);
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: j */
    public final void mo45919j(int i10, int i11, int i12, int i13, int i14) {
        short[] sArr = this.f43328c;
        short[] sArr2 = this.f43327b;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i13 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i12 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i18] = (short) (((sArr2[i16] * (i10 - i19)) + (sArr2[i17] * i19)) / i10);
                i18 += i11;
                i16 += i11;
                i17 += i11;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: k */
    public final int mo45920k() {
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object mo45921l() {
        return this.f43327b;
    }

    @Override // com.google.android.gms.internal.ads.a21
    /* JADX INFO: renamed from: m */
    public final void mo45922m(int i10, int i11) {
        for (int i12 = 0; i12 < this.f43333h.m47598g() * i11; i12++) {
            this.f43327b[i10 + i12] = 0;
        }
    }

    /* JADX INFO: renamed from: n */
    public final int m46807n(short[] sArr, int i10, int i11, int i12) {
        int i13 = 1;
        int i14 = 255;
        int i15 = 0;
        int i16 = 0;
        while (i11 <= i12) {
            int iAbs = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                int iM47598g = this.f43333h.m47598g() * i10;
                iAbs += Math.abs(sArr[iM47598g + i17] - sArr[(iM47598g + i11) + i17]);
            }
            int i18 = iAbs * i15;
            int i19 = i13 * i11;
            if (i18 < i19) {
                i13 = iAbs;
            }
            if (i18 < i19) {
                i15 = i11;
            }
            int i20 = iAbs * i14;
            int i21 = i16 * i11;
            if (i20 > i21) {
                i16 = iAbs;
            }
            if (i20 > i21) {
                i14 = i11;
            }
            i11++;
        }
        this.f43330e = i13 / i15;
        this.f43331f = i16 / i14;
        return i15;
    }

    /* JADX INFO: renamed from: o */
    public final short[] m46808o(short[] sArr, int i10, int i11) {
        c41 c41Var = this.f43333h;
        int length = sArr.length / c41Var.m47598g();
        return i10 + i11 <= length ? sArr : Arrays.copyOf(sArr, (((length * 3) / 2) + i11) * c41Var.m47598g());
    }

    @Override // com.google.android.gms.internal.ads.a21
    public final boolean zzc() {
        int i10 = this.f43330e;
        return i10 != 0 && this.f43333h.m47605n() != 0 && this.f43331f <= i10 * 3 && i10 + i10 > this.f43332g * 3;
    }
}
