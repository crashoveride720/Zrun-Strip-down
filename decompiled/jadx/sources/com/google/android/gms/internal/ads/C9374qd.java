package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qd */
/* JADX INFO: loaded from: classes4.dex */
public final class C9374qd extends AbstractC9299od {

    /* JADX INFO: renamed from: n */
    public C9336pd f54909n;

    /* JADX INFO: renamed from: o */
    public int f54910o;

    /* JADX INFO: renamed from: p */
    public boolean f54911p;

    /* JADX INFO: renamed from: q */
    public il4 f54912q;

    /* JADX INFO: renamed from: r */
    public gj4 f54913r;

    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: a */
    public final void mo49187a(boolean z10) {
        super.mo49187a(z10);
        if (z10) {
            this.f54909n = null;
            this.f54912q = null;
            this.f54913r = null;
        }
        this.f54910o = 0;
        this.f54911p = false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: b */
    public final long mo49188b(rq2 rq2Var) {
        if ((rq2Var.m55239H()[0] & 1) == 1) {
            return -1L;
        }
        C9336pd c9336pd = this.f54909n;
        c9336pd.getClass();
        byte b10 = rq2Var.m55239H()[0];
        il4 il4Var = c9336pd.f54414a;
        hk4[] hk4VarArr = c9336pd.f54417d;
        int i10 = hk4VarArr[(b10 >> 1) & (255 >>> (8 - jm4.m51408a(hk4VarArr.length + (-1))))].f49335a ? il4Var.f49968f : il4Var.f49967e;
        int i11 = this.f54911p ? (this.f54910o + i10) / 4 : 0;
        if (rq2Var.m55240I() < rq2Var.m55235D() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(rq2Var.m55239H(), rq2Var.m55235D() + 4);
            rq2Var.m55232A(bArrCopyOf, bArrCopyOf.length);
        } else {
            rq2Var.m55236E(rq2Var.m55235D() + 4);
        }
        long j10 = i11;
        byte[] bArrM55239H = rq2Var.m55239H();
        bArrM55239H[rq2Var.m55235D() - 4] = (byte) (j10 & 255);
        bArrM55239H[rq2Var.m55235D() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrM55239H[rq2Var.m55235D() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrM55239H[rq2Var.m55235D() - 1] = (byte) ((j10 >>> 24) & 255);
        this.f54911p = true;
        this.f54910o = i10;
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x03ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:0x03ec  */
    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: c */
    public final boolean mo49189c(rq2 rq2Var, long j10, C9224md c9224md) throws IOException {
        C9336pd c9336pd;
        int i10;
        int iM49286b;
        int i11;
        int[] iArr;
        if (this.f54909n != null) {
            c9224md.f52560a.getClass();
            return false;
        }
        il4 il4Var = this.f54912q;
        int i12 = 1;
        if (il4Var != null) {
            int i13 = 4;
            gj4 gj4Var = this.f54913r;
            if (gj4Var == null) {
                this.f54913r = jm4.m51409b(rq2Var, true, true);
            } else {
                byte[] bArr = new byte[rq2Var.m55235D()];
                System.arraycopy(rq2Var.m55239H(), 0, bArr, 0, rq2Var.m55235D());
                int i14 = il4Var.f49963a;
                int i15 = 5;
                jm4.m51410c(5, rq2Var, false);
                int iM55249R = rq2Var.m55249R() + 1;
                fi4 fi4Var = new fi4(rq2Var.m55239H());
                fi4Var.m49287c(rq2Var.m55237F() * 8);
                int i16 = 0;
                while (true) {
                    int i17 = 2;
                    int i18 = 16;
                    if (i16 >= iM55249R) {
                        int i19 = i12;
                        int i20 = 6;
                        int iM49286b2 = fi4Var.m49286b(6) + i19;
                        for (int i21 = 0; i21 < iM49286b2; i21++) {
                            if (fi4Var.m49286b(16) != 0) {
                                throw C8896dj.m48237b("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int iM49286b3 = fi4Var.m49286b(6) + i19;
                        int i22 = 0;
                        while (true) {
                            int i23 = 3;
                            if (i22 >= iM49286b3) {
                                int i24 = 1;
                                int iM49286b4 = fi4Var.m49286b(i20) + 1;
                                int i25 = 0;
                                while (i25 < iM49286b4) {
                                    if (fi4Var.m49286b(16) > 2) {
                                        throw C8896dj.m48237b("residueType greater than 2 is not decodable", null);
                                    }
                                    fi4Var.m49287c(24);
                                    fi4Var.m49287c(24);
                                    fi4Var.m49287c(24);
                                    int iM49286b5 = fi4Var.m49286b(i20) + i24;
                                    int i26 = 8;
                                    fi4Var.m49287c(8);
                                    int[] iArr2 = new int[iM49286b5];
                                    for (int i27 = 0; i27 < iM49286b5; i27++) {
                                        iArr2[i27] = ((fi4Var.m49285a() ? fi4Var.m49286b(5) : 0) * 8) + fi4Var.m49286b(3);
                                    }
                                    int i28 = 0;
                                    while (i28 < iM49286b5) {
                                        int i29 = 0;
                                        while (i29 < i26) {
                                            if ((iArr2[i28] & (1 << i29)) != 0) {
                                                fi4Var.m49287c(i26);
                                            }
                                            i29++;
                                            i26 = 8;
                                        }
                                        i28++;
                                        i26 = 8;
                                    }
                                    i25++;
                                    i20 = 6;
                                    i24 = 1;
                                }
                                int iM49286b6 = fi4Var.m49286b(i20) + 1;
                                for (int i30 = 0; i30 < iM49286b6; i30++) {
                                    int iM49286b7 = fi4Var.m49286b(16);
                                    if (iM49286b7 != 0) {
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM49286b7).length() + 41);
                                        sb2.append("mapping type other than 0 not supported: ");
                                        sb2.append(iM49286b7);
                                        t82.m56037e("VorbisUtil", sb2.toString());
                                    } else {
                                        if (fi4Var.m49285a()) {
                                            i10 = 1;
                                            iM49286b = fi4Var.m49286b(4) + 1;
                                        } else {
                                            i10 = 1;
                                            iM49286b = 1;
                                        }
                                        if (fi4Var.m49285a()) {
                                            int iM49286b8 = fi4Var.m49286b(8) + i10;
                                            for (int i31 = 0; i31 < iM49286b8; i31++) {
                                                int i32 = i14 - 1;
                                                fi4Var.m49287c(jm4.m51408a(i32));
                                                fi4Var.m49287c(jm4.m51408a(i32));
                                            }
                                        }
                                        if (fi4Var.m49286b(2) != 0) {
                                            throw C8896dj.m48237b("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iM49286b > 1) {
                                            for (int i33 = 0; i33 < i14; i33++) {
                                                fi4Var.m49287c(4);
                                            }
                                        }
                                        for (int i34 = 0; i34 < iM49286b; i34++) {
                                            fi4Var.m49287c(8);
                                            fi4Var.m49287c(8);
                                            fi4Var.m49287c(8);
                                        }
                                    }
                                }
                                int iM49286b9 = fi4Var.m49286b(6);
                                int i35 = iM49286b9 + 1;
                                hk4[] hk4VarArr = new hk4[i35];
                                for (int i36 = 0; i36 < i35; i36++) {
                                    hk4VarArr[i36] = new hk4(fi4Var.m49285a(), fi4Var.m49286b(16), fi4Var.m49286b(16), fi4Var.m49286b(8));
                                }
                                if (!fi4Var.m49285a()) {
                                    throw C8896dj.m48237b("framing bit after modes not set as expected", null);
                                }
                                c9336pd = new C9336pd(il4Var, gj4Var, bArr, hk4VarArr, jm4.m51408a(iM49286b9));
                                break;
                            }
                            int iM49286b10 = fi4Var.m49286b(i18);
                            if (iM49286b10 == 0) {
                                int i37 = 8;
                                fi4Var.m49287c(8);
                                fi4Var.m49287c(16);
                                fi4Var.m49287c(16);
                                fi4Var.m49287c(6);
                                fi4Var.m49287c(8);
                                int iM49286b11 = fi4Var.m49286b(4) + 1;
                                int i38 = 0;
                                while (i38 < iM49286b11) {
                                    fi4Var.m49287c(i37);
                                    i38++;
                                    i37 = 8;
                                }
                            } else {
                                if (iM49286b10 != i19) {
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(iM49286b10).length() + 41);
                                    sb3.append("floor type greater than 1 not decodable: ");
                                    sb3.append(iM49286b10);
                                    throw C8896dj.m48237b(sb3.toString(), null);
                                }
                                int iM49286b12 = fi4Var.m49286b(5);
                                int[] iArr3 = new int[iM49286b12];
                                int i39 = -1;
                                for (int i40 = 0; i40 < iM49286b12; i40++) {
                                    int iM49286b13 = fi4Var.m49286b(4);
                                    iArr3[i40] = iM49286b13;
                                    if (iM49286b13 > i39) {
                                        i39 = iM49286b13;
                                    }
                                }
                                int i41 = i39 + 1;
                                int[] iArr4 = new int[i41];
                                int i42 = 0;
                                while (i42 < i41) {
                                    int i43 = 1;
                                    iArr4[i42] = fi4Var.m49286b(i23) + 1;
                                    int iM49286b14 = fi4Var.m49286b(2);
                                    if (iM49286b14 > 0) {
                                        i11 = 8;
                                        fi4Var.m49287c(8);
                                    } else {
                                        i11 = 8;
                                    }
                                    int i44 = i41;
                                    int i45 = 0;
                                    while (true) {
                                        int i46 = i43 << iM49286b14;
                                        iArr = iArr3;
                                        if (i45 < i46) {
                                            fi4Var.m49287c(i11);
                                            i45++;
                                            iArr3 = iArr;
                                            i11 = 8;
                                            i43 = 1;
                                        }
                                    }
                                    i42++;
                                    iArr3 = iArr;
                                    i41 = i44;
                                    i23 = 3;
                                }
                                int[] iArr5 = iArr3;
                                fi4Var.m49287c(2);
                                int iM49286b15 = fi4Var.m49286b(4);
                                int i47 = 0;
                                int i48 = 0;
                                for (int i49 = 0; i49 < iM49286b12; i49++) {
                                    i47 += iArr4[iArr5[i49]];
                                    while (i48 < i47) {
                                        fi4Var.m49287c(iM49286b15);
                                        i48++;
                                    }
                                }
                            }
                            i22++;
                            i20 = 6;
                            i18 = 16;
                            i19 = 1;
                        }
                    } else {
                        if (fi4Var.m49286b(24) != 5653314) {
                            int iM49288d = fi4Var.m49288d();
                            StringBuilder sb4 = new StringBuilder(String.valueOf(iM49288d).length() + 55);
                            sb4.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb4.append(iM49288d);
                            throw C8896dj.m48237b(sb4.toString(), null);
                        }
                        int iM49286b16 = fi4Var.m49286b(16);
                        int iM49286b17 = fi4Var.m49286b(24);
                        if (fi4Var.m49285a()) {
                            fi4Var.m49287c(i15);
                            for (int iM49286b18 = 0; iM49286b18 < iM49286b17; iM49286b18 += fi4Var.m49286b(jm4.m51408a(iM49286b17 - iM49286b18))) {
                            }
                        } else {
                            boolean zM49285a = fi4Var.m49285a();
                            for (int i50 = 0; i50 < iM49286b17; i50++) {
                                if (!zM49285a) {
                                    fi4Var.m49287c(i15);
                                } else if (fi4Var.m49285a()) {
                                    fi4Var.m49287c(i15);
                                }
                            }
                        }
                        int i51 = i13;
                        int iM49286b19 = fi4Var.m49286b(i51);
                        if (iM49286b19 > 2) {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(iM49286b19).length() + 42);
                            sb5.append("lookup type greater than 2 not decodable: ");
                            sb5.append(iM49286b19);
                            throw C8896dj.m48237b(sb5.toString(), null);
                        }
                        if (iM49286b19 != i12) {
                            if (iM49286b19 != 2) {
                                i12 = i12;
                            }
                            i16++;
                            i12 = i12;
                            i13 = 4;
                            i15 = 5;
                        } else {
                            i17 = iM49286b19;
                        }
                        fi4Var.m49287c(32);
                        fi4Var.m49287c(32);
                        int iM49286b20 = fi4Var.m49286b(i51) + i12;
                        fi4Var.m49287c(i12);
                        fi4Var.m49287c((int) ((i17 == i12 ? iM49286b16 != 0 ? (long) Math.floor(Math.pow(iM49286b17, 1.0d / ((double) iM49286b16))) : 0L : ((long) iM49286b16) * ((long) iM49286b17)) * ((long) iM49286b20)));
                        i16++;
                        i12 = i12;
                        i13 = 4;
                        i15 = 5;
                    }
                }
            }
            this.f54909n = c9336pd;
            if (c9336pd == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            il4 il4Var2 = c9336pd.f54414a;
            arrayList.add(il4Var2.f49969g);
            arrayList.add(c9336pd.f54416c);
            C9524ue c9524ueM54618b = C9368q7.m54618b(m94.m52743z(c9336pd.f54415b.f48385a));
            gt5 gt5Var = new gt5();
            gt5Var.m50020t0("audio/ogg");
            gt5Var.m50022u0("audio/vorbis");
            gt5Var.m50010o0(il4Var2.f49966d);
            gt5Var.m50012p0(il4Var2.f49965c);
            gt5Var.m49995h(il4Var2.f49963a);
            gt5Var.m49999j(il4Var2.f49964b);
            gt5Var.m50028x0(arrayList);
            gt5Var.m50016r0(c9524ueM54618b);
            c9224md.f52560a = gt5Var.m50013q();
            return true;
        }
        jm4.m51410c(1, rq2Var, false);
        int iM55265i = rq2Var.m55265i();
        int iM55249R2 = rq2Var.m55249R();
        int iM55265i2 = rq2Var.m55265i();
        int iM55259c = rq2Var.m55259c();
        int i52 = iM55259c <= 0 ? -1 : iM55259c;
        int iM55259c2 = rq2Var.m55259c();
        int i53 = iM55259c2 <= 0 ? -1 : iM55259c2;
        int iM55259c3 = rq2Var.m55259c();
        int i54 = iM55259c3 <= 0 ? -1 : iM55259c3;
        int iM55249R3 = rq2Var.m55249R();
        this.f54912q = new il4(iM55265i, iM55249R2, iM55265i2, i52, i53, i54, (int) Math.pow(2.0d, iM55249R3 & 15), (int) Math.pow(2.0d, (iM55249R3 & 240) >> 4), 1 == (rq2Var.m55249R() & 1), Arrays.copyOf(rq2Var.m55239H(), rq2Var.m55235D()));
        c9336pd = null;
        this.f54909n = c9336pd;
        if (c9336pd == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        il4 il4Var3 = c9336pd.f54414a;
        arrayList2.add(il4Var3.f49969g);
        arrayList2.add(c9336pd.f54416c);
        C9524ue c9524ueM54618b2 = C9368q7.m54618b(m94.m52743z(c9336pd.f54415b.f48385a));
        gt5 gt5Var2 = new gt5();
        gt5Var2.m50020t0("audio/ogg");
        gt5Var2.m50022u0("audio/vorbis");
        gt5Var2.m50010o0(il4Var3.f49966d);
        gt5Var2.m50012p0(il4Var3.f49965c);
        gt5Var2.m49995h(il4Var3.f49963a);
        gt5Var2.m49999j(il4Var3.f49964b);
        gt5Var2.m50028x0(arrayList2);
        gt5Var2.m50016r0(c9524ueM54618b2);
        c9224md.f52560a = gt5Var2.m50013q();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: i */
    public final void mo53806i(long j10) {
        super.mo53806i(j10);
        this.f54911p = j10 != 0;
        il4 il4Var = this.f54912q;
        this.f54910o = il4Var != null ? il4Var.f49967e : 0;
    }
}
