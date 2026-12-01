package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C8987g extends C9062i {
    public C8987g(C9691yw c9691yw, int[] iArr, int i10, InterfaceC8914e1 interfaceC8914e1, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List list, zp1 zp1Var, Comparator comparator) {
        super(c9691yw, iArr, 0, comparator);
        m94.m52742y(list);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ m94 m49526a(C9211m0[] c9211m0Arr) {
        int i10;
        int i11;
        long[][] jArr;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i10 = 1;
            if (i13 >= 2) {
                break;
            }
            C9211m0 c9211m0 = c9211m0Arr[i13];
            if (c9211m0 == null || c9211m0.f52347b.length <= 1) {
                arrayList.add(null);
            } else {
                dc4 dc4Var = m94.f52503b;
                i94 i94Var = new i94();
                i94Var.m50653g(new C8912e(0L, 0L));
                arrayList.add(i94Var);
            }
            i13++;
        }
        long[][] jArr2 = new long[2][];
        for (int i14 = 0; i14 < 2; i14++) {
            C9211m0 c9211m1 = c9211m0Arr[i14];
            if (c9211m1 == null) {
                jArr2[i14] = new long[0];
            } else {
                int[] iArr = c9211m1.f52347b;
                jArr2[i14] = new long[iArr.length];
                for (int i15 = 0; i15 < iArr.length; i15++) {
                    long j10 = c9211m1.f52346a.m58391a(iArr[i15]).f52275j;
                    long[] jArr3 = jArr2[i14];
                    if (j10 == -1) {
                        j10 = 0;
                    }
                    jArr3[i15] = j10;
                }
                Arrays.sort(jArr2[i14]);
            }
        }
        int[] iArr2 = new int[2];
        long[] jArr4 = new long[2];
        for (int i16 = 0; i16 < 2; i16++) {
            long[] jArr5 = jArr2[i16];
            jArr4[i16] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        m49527d(arrayList, jArr4);
        ha4 ha4VarMo46158c = cb4.m47710b(hb4.m50298b()).m46903b(2).mo46158c();
        int i17 = 0;
        while (i17 < 2) {
            int length = jArr2[i17].length;
            if (length <= i10) {
                i11 = i12;
                jArr = jArr2;
            } else {
                double[] dArr = new double[length];
                int i18 = i12;
                while (true) {
                    long[] jArr6 = jArr2[i17];
                    double dLog = 0.0d;
                    if (i18 >= jArr6.length) {
                        break;
                    }
                    int i19 = i12;
                    long[][] jArr7 = jArr2;
                    long j11 = jArr6[i18];
                    if (j11 != -1) {
                        dLog = Math.log(j11);
                    }
                    dArr[i18] = dLog;
                    i18++;
                    i12 = i19;
                    jArr2 = jArr7;
                }
                i11 = i12;
                jArr = jArr2;
                int i20 = length - 1;
                double d10 = dArr[i20] - dArr[i11];
                int i21 = i11;
                while (i21 < i20) {
                    double d11 = dArr[i21];
                    i21++;
                    ha4VarMo46158c.mo46080c(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i21]) * 0.5d) - dArr[i11]) / d10), Integer.valueOf(i17));
                    i10 = i10;
                }
            }
            i17++;
            i12 = i11;
            jArr2 = jArr;
            i10 = i10;
        }
        int i22 = i12;
        long[][] jArr8 = jArr2;
        m94 m94VarM52742y = m94.m52742y(ha4VarMo46158c.mo48111Q0());
        for (int i23 = i22; i23 < m94VarM52742y.size(); i23++) {
            int iIntValue = ((Integer) m94VarM52742y.get(i23)).intValue();
            int i24 = iArr2[iIntValue] + 1;
            iArr2[iIntValue] = i24;
            jArr4[iIntValue] = jArr8[iIntValue][i24];
            m49527d(arrayList, jArr4);
        }
        for (int i25 = i22; i25 < 2; i25++) {
            if (arrayList.get(i25) != null) {
                long j12 = jArr4[i25];
                jArr4[i25] = j12 + j12;
            }
        }
        m49527d(arrayList, jArr4);
        i94 i94Var2 = new i94();
        while (i22 < arrayList.size()) {
            i94 i94Var3 = (i94) arrayList.get(i22);
            i94Var2.m50653g(i94Var3 == null ? m94.m52735r() : i94Var3.m50656j());
            i22++;
        }
        return i94Var2.m50656j();
    }

    /* JADX INFO: renamed from: d */
    public static void m49527d(List list, long[] jArr) {
        long j10 = 0;
        for (int i10 = 0; i10 < 2; i10++) {
            j10 += jArr[i10];
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            i94 i94Var = (i94) list.get(i11);
            if (i94Var != null) {
                i94Var.m50653g(new C8912e(j10, jArr[i11]));
            }
        }
    }
}
