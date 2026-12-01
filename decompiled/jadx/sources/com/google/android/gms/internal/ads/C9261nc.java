package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.nc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9261nc implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final long f53251a;

    /* JADX INFO: renamed from: b */
    public final C9298oc[] f53252b;

    /* JADX INFO: renamed from: c */
    public final int f53253c;

    public C9261nc(long j10, C9298oc[] c9298ocArr, int i10) {
        this.f53251a = j10;
        this.f53252b = c9298ocArr;
        this.f53253c = i10;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0075 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        long j11;
        long j12;
        long j13;
        long j14;
        int i10;
        long jM54213b;
        long jM54213b2;
        C8778ad c8778ad;
        int iM46195c;
        C9298oc[] c9298ocArr = this.f53252b;
        if (c9298ocArr.length == 0) {
            C8958f7 c8958f7 = C8958f7.f47379c;
            return new C8846c7(c8958f7, c8958f7);
        }
        int i11 = this.f53253c;
        if (i11 != -1) {
            C8778ad c8778ad2 = c9298ocArr[i11].f53780b;
            int iM54216j = C9335pc.m54216j(c8778ad2, j10);
            if (iM54216j == -1) {
                C8958f7 c8958f8 = C8958f7.f47379c;
                return new C8846c7(c8958f8, c8958f8);
            }
            long[] jArr = c8778ad2.f42699f;
            j12 = jArr[iM54216j];
            long[] jArr2 = c8778ad2.f42696c;
            j11 = jArr2[iM54216j];
            if (j12 < j10 && iM54216j < c8778ad2.f42695b - 1 && (iM46195c = c8778ad2.m46195c(j10)) != -1 && iM46195c != iM54216j) {
                j13 = jArr[iM46195c];
                j14 = jArr2[iM46195c];
            }
            jM54213b = j11;
            jM54213b2 = j14;
            for (i10 = 0; i10 < c9298ocArr.length; i10++) {
                if (i10 != i11) {
                    c8778ad = c9298ocArr[i10].f53780b;
                    jM54213b = C9335pc.m54213b(c8778ad, j12, jM54213b);
                    if (j13 != -9223372036854775807L) {
                        jM54213b2 = C9335pc.m54213b(c8778ad, j13, jM54213b2);
                    }
                }
            }
            C8958f7 c8958f9 = new C8958f7(j12, jM54213b);
            return j13 == -9223372036854775807L ? new C8846c7(c8958f9, c8958f9) : new C8846c7(c8958f9, new C8958f7(j13, jM54213b2));
        }
        j11 = Long.MAX_VALUE;
        j12 = j10;
        j13 = -9223372036854775807L;
        j14 = -1;
        jM54213b = j11;
        jM54213b2 = j14;
        while (i10 < c9298ocArr.length) {
            if (i10 != i11) {
                c8778ad = c9298ocArr[i10].f53780b;
                jM54213b = C9335pc.m54213b(c8778ad, j12, jM54213b);
                if (j13 != -9223372036854775807L) {
                    jM54213b2 = C9335pc.m54213b(c8778ad, j13, jM54213b2);
                }
            }
        }
        C8958f7 c8958f10 = new C8958f7(j12, jM54213b);
        if (j13 == -9223372036854775807L) {
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f53251a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }
}
