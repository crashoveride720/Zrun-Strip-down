package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.r0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9398r0 extends AbstractC9510u0 {
    @Override // com.google.android.gms.internal.ads.AbstractC9510u0
    /* JADX INFO: renamed from: h */
    public final void mo54904h(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9510u0
    /* JADX INFO: renamed from: i */
    public final C9547v0 mo54905i(kn5[] kn5VarArr, n06 n06Var, iy5 iy5Var, AbstractC9653xv abstractC9653xv) throws lj5 {
        int[] iArr;
        int[] iArr2 = new int[3];
        C9691yw[][] c9691ywArr = new C9691yw[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = n06Var.f53060a;
            c9691ywArr[i10] = new C9691yw[i11];
            iArr3[i10] = new int[i11][];
        }
        int i12 = 2;
        int[] iArr4 = new int[2];
        for (int i13 = 0; i13 < 2; i13++) {
            iArr4[i13] = kn5VarArr[i13].mo51868m();
        }
        int i14 = 0;
        while (i14 < n06Var.f53060a) {
            C9691yw c9691ywM53225a = n06Var.m53225a(i14);
            int i15 = c9691ywM53225a.f60525c;
            int i16 = i12;
            int i17 = 0;
            int i18 = 0;
            boolean z10 = true;
            while (i17 < i12) {
                kn5 kn5Var = kn5VarArr[i17];
                int iMax = 0;
                for (int i19 = 0; i19 < c9691ywM53225a.f60523a; i19++) {
                    iMax = Math.max(iMax, kn5Var.mo47995g(c9691ywM53225a.m58391a(i19)) & 7);
                }
                boolean z11 = iArr2[i17] == 0;
                if (iMax > i18) {
                    z10 = z11;
                    i16 = i17;
                    i18 = iMax;
                } else if (iMax == i18 && i15 == 5 && !z10 && z11) {
                    i16 = i17;
                    i18 = iMax;
                    z10 = true;
                }
                i17++;
                i12 = 2;
            }
            if (i16 == i12) {
                iArr = new int[c9691ywM53225a.f60523a];
            } else {
                kn5 kn5Var2 = kn5VarArr[i16];
                int i20 = c9691ywM53225a.f60523a;
                int[] iArr5 = new int[i20];
                for (int i21 = 0; i21 < i20; i21++) {
                    iArr5[i21] = kn5Var2.mo47995g(c9691ywM53225a.m58391a(i21));
                }
                iArr = iArr5;
            }
            int i22 = iArr2[i16];
            c9691ywArr[i16][i22] = c9691ywM53225a;
            iArr3[i16][i22] = iArr;
            iArr2[i16] = i22 + 1;
            i14++;
            i12 = 2;
        }
        n06[] n06VarArr = new n06[i12];
        String[] strArr = new String[i12];
        int[] iArr6 = new int[i12];
        int i23 = 0;
        while (i23 < i12) {
            int i24 = iArr2[i23];
            n06VarArr[i23] = new n06((C9691yw[]) m93.m52681B(c9691ywArr[i23], i24));
            iArr3[i23] = (int[][]) m93.m52681B(iArr3[i23], i24);
            strArr[i23] = kn5VarArr[i23].mo45976c();
            iArr6[i23] = kn5VarArr[i23].mo50788k();
            i23++;
            i12 = 2;
        }
        int i25 = i12;
        C9361q0 c9361q0 = new C9361q0(strArr, iArr6, n06VarArr, iArr4, iArr3, new n06((C9691yw[]) m93.m52681B(c9691ywArr[i25], iArr2[i25])));
        Pair pairMo52101l = mo52101l(c9361q0, iArr3, iArr4, iy5Var, abstractC9653xv);
        InterfaceC9435s0[] interfaceC9435s0Arr = (InterfaceC9435s0[]) pairMo52101l.second;
        int length = interfaceC9435s0Arr.length;
        List[] listArr = new List[length];
        for (int i26 = 0; i26 < interfaceC9435s0Arr.length; i26++) {
            InterfaceC9435s0 interfaceC9435s0 = interfaceC9435s0Arr[i26];
            listArr[i26] = interfaceC9435s0 != null ? m94.m52736s(interfaceC9435s0) : m94.m52735r();
        }
        i94 i94Var = new i94();
        for (int i27 = 0; i27 < 2; i27++) {
            n06 n06VarM54503b = c9361q0.m54503b(i27);
            int i28 = 0;
            while (i28 < n06VarM54503b.f53060a) {
                C9691yw c9691ywM53225a2 = n06VarM54503b.m53225a(i28);
                boolean z12 = c9361q0.m54505d(i27, i28, false) != 0;
                int i29 = c9691ywM53225a2.f60523a;
                int[] iArr7 = new int[i29];
                boolean[] zArr = new boolean[i29];
                for (int i30 = 0; i30 < i29; i30++) {
                    iArr7[i30] = c9361q0.m54504c(i27, i28, i30) & 7;
                    int i31 = 0;
                    boolean z13 = false;
                    while (i31 < length) {
                        List list = listArr[i31];
                        int i32 = length;
                        List[] listArr2 = listArr;
                        int i33 = 0;
                        while (i33 < list.size()) {
                            InterfaceC9435s0 interfaceC9435s1 = (InterfaceC9435s0) list.get(i33);
                            int i34 = i33;
                            if (interfaceC9435s1.mo50510k().equals(c9691ywM53225a2) && interfaceC9435s1.mo50511r0(i30) != -1) {
                                z13 = true;
                                break;
                            }
                            i33 = i34 + 1;
                        }
                        i31++;
                        length = i32;
                        listArr = listArr2;
                    }
                    zArr[i30] = z13;
                }
                i94Var.m50653g(new m60(c9691ywM53225a2, z12, iArr7, zArr));
                i28++;
                length = length;
            }
        }
        n06 n06VarM54506e = c9361q0.m54506e();
        for (int i35 = 0; i35 < n06VarM54506e.f53060a; i35++) {
            C9691yw c9691ywM53225a3 = n06VarM54506e.m53225a(i35);
            int i36 = c9691ywM53225a3.f60523a;
            int[] iArr8 = new int[i36];
            Arrays.fill(iArr8, 0);
            i94Var.m50653g(new m60(c9691ywM53225a3, false, iArr8, new boolean[i36]));
        }
        return new C9547v0((ln5[]) pairMo52101l.first, (InterfaceC9248n0[]) pairMo52101l.second, new m70(i94Var.m50656j()), c9361q0);
    }

    /* JADX INFO: renamed from: l */
    public abstract Pair mo52101l(C9361q0 c9361q0, int[][][] iArr, int[] iArr2, iy5 iy5Var, AbstractC9653xv abstractC9653xv) throws lj5;
}
