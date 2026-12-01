package p294e1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import p023b1.C1448b;
import p023b1.C1450d;
import p023b1.C1455i;

/* JADX INFO: renamed from: e1.b */
/* JADX INFO: loaded from: classes.dex */
public class C13242b {
    /* JADX WARN: Code duplicated, block: B:101:0x0167  */
    /* JADX WARN: Code duplicated, block: B:103:0x016d  */
    /* JADX WARN: Code duplicated, block: B:105:0x018e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r15 r16
      0x0033: PHI (r15v26 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r15 r16
      0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:219:0x0384  */
    /* JADX WARN: Code duplicated, block: B:290:0x04af  */
    /* JADX WARN: Code duplicated, block: B:293:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:294:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:297:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:298:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:300:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:302:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:305:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:318:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0164  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [b1.d] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [b1.d] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [e1.e] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [b1.i] */
    /* JADX INFO: renamed from: a */
    public static void m71041a(C13246f c13246f, C1450d c1450d, int i10, int i11, C13243c c13243c) {
        boolean z10;
        boolean z11;
        boolean z12;
        float f10;
        ?? r10;
        C13244d c13244d;
        C1455i c1455i;
        C1455i c1455i2;
        int i12;
        C13244d c13244d2;
        C1455i c1455i3;
        int i13;
        C13244d[] c13244dArr;
        int i14;
        C13244d c13244d3;
        C13244d c13244d4;
        C1455i c1455i4;
        C13244d c13244d5;
        Object obj;
        int size;
        C13244d c13244d6;
        int i15;
        int i16 = i10;
        C13245e c13245e = c13243c.f74409a;
        C13245e c13245e2 = c13243c.f74411c;
        C13245e c13245e3 = c13243c.f74410b;
        C13245e c13245e4 = c13243c.f74412d;
        C13245e c13245e5 = c13243c.f74413e;
        float f11 = c13243c.f74419k;
        boolean z13 = c13246f.f74500b0[i16] == C13245e.b.WRAP_CONTENT;
        if (i16 == 0) {
            int i17 = c13245e5.f74470J0;
            z10 = i17 == 0;
            z11 = i17 == 1;
            if (i17 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            int i18 = c13245e5.f74472K0;
            z10 = i18 == 0;
            z11 = i18 == 1;
            if (i18 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        ?? r14 = c13245e;
        boolean z14 = false;
        while (true) {
            f10 = f11;
            Object obj2 = null;
            if (z14) {
                break;
            }
            C13244d c13244d7 = r14.f74495Y[i11];
            int i19 = z12 ? 1 : 4;
            int iM71051f = c13244d7.m71051f();
            C13245e.b bVar = r14.f74500b0[i16];
            boolean z15 = z13;
            C13245e.b bVar2 = C13245e.b.MATCH_CONSTRAINT;
            boolean z16 = bVar == bVar2 && r14.f74545y[i16] == 0;
            boolean z17 = z12;
            C13244d c13244d8 = c13244d7.f74436f;
            if (c13244d8 != null && r14 != c13245e) {
                iM71051f += c13244d8.m71051f();
            }
            int i20 = iM71051f;
            if (z17 && r14 != c13245e && r14 != c13245e3) {
                i19 = 8;
            }
            boolean z18 = z16;
            C13244d c13244d9 = c13244d7.f74436f;
            boolean z19 = z14;
            if (c13244d9 != null) {
                C1455i c1455i5 = c13244d7.f74439i;
                if (r14 == c13245e3) {
                    c1450d.m7701h(c1455i5, c13244d9.f74439i, i20, 6);
                } else {
                    c1450d.m7701h(c1455i5, c13244d9.f74439i, i20, 8);
                }
                if (z18 && !z17) {
                    i19 = 5;
                }
                c1450d.m7698e(c13244d7.f74439i, c13244d7.f74436f.f74439i, i20, (r14 == c13245e3 && z17 && r14.m71143j0(i16)) ? 5 : i19);
            } else {
                z10 = z10;
            }
            if (z15) {
                if (r14.m71114X() == 8 || r14.f74500b0[i16] != bVar2) {
                    i15 = 0;
                } else {
                    C13244d[] c13244dArr2 = r14.f74495Y;
                    i15 = 0;
                    c1450d.m7701h(c13244dArr2[i11 + 1].f74439i, c13244dArr2[i11].f74439i, 0, 5);
                }
                c1450d.m7701h(r14.f74495Y[i11].f74439i, c13246f.f74495Y[i11].f74439i, i15, 8);
            }
            C13244d c13244d10 = r14.f74495Y[i11 + 1].f74436f;
            if (c13244d10 != null) {
                C13245e c13245e6 = c13244d10.f74434d;
                C13244d c13244d11 = c13245e6.f74495Y[i11].f74436f;
                if (c13244d11 != null && c13244d11.f74434d == r14) {
                    obj2 = c13245e6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z14 = z19;
            } else {
                z14 = true;
            }
            f11 = f10;
            z13 = z15;
            z12 = z17;
            z10 = z10;
            r14 = r14;
        }
        boolean z20 = z13;
        boolean z21 = z12;
        boolean z22 = z10;
        if (c13245e4 != null) {
            int i21 = i11 + 1;
            if (c13245e2.f74495Y[i21].f74436f != null) {
                C13244d c13244d12 = c13245e4.f74495Y[i21];
                if (c13245e4.f74500b0[i16] == C13245e.b.MATCH_CONSTRAINT && c13245e4.f74545y[i16] == 0 && !z21) {
                    C13244d c13244d13 = c13244d12.f74436f;
                    if (c13244d13.f74434d == c13246f) {
                        c1450d.m7698e(c13244d12.f74439i, c13244d13.f74439i, -c13244d12.m71051f(), 5);
                    } else if (z21) {
                        c13244d6 = c13244d12.f74436f;
                        if (c13244d6.f74434d == c13246f) {
                            c1450d.m7698e(c13244d12.f74439i, c13244d6.f74439i, -c13244d12.m71051f(), 4);
                        }
                    }
                } else if (z21) {
                    c13244d6 = c13244d12.f74436f;
                    if (c13244d6.f74434d == c13246f) {
                        c1450d.m7698e(c13244d12.f74439i, c13244d6.f74439i, -c13244d12.m71051f(), 4);
                    }
                }
                c1450d.m7703j(c13244d12.f74439i, c13245e2.f74495Y[i21].f74436f.f74439i, -c13244d12.m71051f(), 6);
            }
        }
        if (z20) {
            int i22 = i11 + 1;
            C1455i c1455i6 = c13246f.f74495Y[i22].f74439i;
            C13244d c13244d14 = c13245e2.f74495Y[i22];
            c1450d.m7701h(c1455i6, c13244d14.f74439i, c13244d14.m71051f(), 8);
        }
        ArrayList<C13245e> arrayList = c13243c.f74416h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f12 = (!c13243c.f74426r || c13243c.f74428t) ? f10 : c13243c.f74418j;
            float f13 = LlmConfig.TEMPERATURE_MIN;
            float f14 = 0.0f;
            C13245e c13245e7 = null;
            int i23 = 0;
            while (i23 < size) {
                C13245e c13245e8 = arrayList.get(i23);
                float f15 = c13245e8.f74478N0[i16];
                if (f15 < f13) {
                    if (c13243c.f74428t) {
                        C13244d[] c13244dArr3 = c13245e8.f74495Y;
                        f13 = f13;
                        c1450d.m7698e(c13244dArr3[i11 + 1].f74439i, c13244dArr3[i11].f74439i, 0, 4);
                    } else {
                        f15 = 1.0f;
                    }
                    arrayList = arrayList;
                    i23++;
                    f13 = f13;
                    arrayList = arrayList;
                }
                float f16 = f15;
                if (f16 == f13) {
                    C13244d[] c13244dArr4 = c13245e8.f74495Y;
                    c1450d.m7698e(c13244dArr4[i11 + 1].f74439i, c13244dArr4[i11].f74439i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (c13245e7 != null) {
                        C13244d[] c13244dArr5 = c13245e7.f74495Y;
                        C1455i c1455i7 = c13244dArr5[i11].f74439i;
                        int i24 = i11 + 1;
                        C1455i c1455i8 = c13244dArr5[i24].f74439i;
                        C13244d[] c13244dArr6 = c13245e8.f74495Y;
                        C1455i c1455i9 = c13244dArr6[i11].f74439i;
                        C1455i c1455i10 = c13244dArr6[i24].f74439i;
                        C1448b c1448bM7711r = c1450d.m7711r();
                        c1448bM7711r.m7672l(f14, f12, f16, c1455i7, c1455i8, c1455i9, c1455i10);
                        c1450d.m7697d(c1448bM7711r);
                    }
                    c13245e7 = c13245e8;
                    f14 = f16;
                }
                i23++;
                f13 = f13;
                arrayList = arrayList;
            }
        }
        if (c13245e3 != null && (c13245e3 == c13245e4 || z21)) {
            C13244d c13244d15 = c13245e.f74495Y[i11];
            int i25 = i11 + 1;
            C13244d c13244d16 = c13245e2.f74495Y[i25];
            C13244d c13244d17 = c13244d15.f74436f;
            C1455i c1455i11 = c13244d17 != null ? c13244d17.f74439i : null;
            C13244d c13244d18 = c13244d16.f74436f;
            C1455i c1455i12 = c13244d18 != null ? c13244d18.f74439i : null;
            C13244d c13244d19 = c13245e3.f74495Y[i11];
            if (c13245e4 != null) {
                c13244d16 = c13245e4.f74495Y[i25];
            }
            if (c1455i11 != null && c1455i12 != null) {
                c1450d.m7696c(c13244d19.f74439i, c1455i11, c13244d19.m71051f(), i16 == 0 ? c13245e5.f74530q0 : c13245e5.f74532r0, c1455i12, c13244d16.f74439i, c13244d16.m71051f(), 7);
            }
        } else {
            if (!z22 || c13245e3 == null) {
                if (z11 && c13245e3 != null) {
                    int i26 = c13243c.f74418j;
                    boolean z23 = i26 > 0 && c13243c.f74417i == i26;
                    C13245e c13245e9 = c13245e3;
                    C13245e c13245e10 = c13245e9;
                    while (c13245e9 != null) {
                        C13245e c13245e11 = c13245e9.f74482P0[i10];
                        while (c13245e11 != null && c13245e11.m71114X() == 8) {
                            c13245e11 = c13245e11.f74482P0[i10];
                        }
                        if (c13245e9 != c13245e3 && c13245e9 != c13245e4 && c13245e11 != null) {
                            if (c13245e11 == c13245e4) {
                                c13245e11 = null;
                            }
                            C13244d c13244d20 = c13245e9.f74495Y[i11];
                            C1455i c1455i13 = c13244d20.f74439i;
                            C13244d c13244d21 = c13244d20.f74436f;
                            if (c13244d21 != null) {
                                C1455i c1455i14 = c13244d21.f74439i;
                            }
                            int i27 = i11 + 1;
                            C1455i c1455i15 = c13245e10.f74495Y[i27].f74439i;
                            int iM71051f2 = c13244d20.m71051f();
                            int iM71051f3 = c13245e9.f74495Y[i27].m71051f();
                            if (c13245e11 != null) {
                                c13244d = c13245e11.f74495Y[i11];
                                c1455i = c13244d.f74439i;
                                C13244d c13244d22 = c13244d.f74436f;
                                c1455i2 = c13244d22 != null ? c13244d22.f74439i : null;
                            } else {
                                c13244d = c13245e4.f74495Y[i11];
                                c1455i = c13244d != null ? c13244d.f74439i : null;
                                c1455i2 = c13245e9.f74495Y[i27].f74439i;
                            }
                            if (c13244d != null) {
                                iM71051f3 += c13244d.m71051f();
                            }
                            int iM71051f4 = iM71051f2 + c13245e10.f74495Y[i27].m71051f();
                            int i28 = z23 ? 8 : 4;
                            if (c1455i13 != null && c1455i15 != null && c1455i != null && c1455i2 != null) {
                                c1450d.m7696c(c1455i13, c1455i15, iM71051f4, 0.5f, c1455i, c1455i2, iM71051f3, i28);
                            }
                            c13245e11 = c13245e11;
                        }
                        if (c13245e9.m71114X() != 8) {
                            c13245e10 = c13245e9;
                        }
                        c13245e9 = c13245e11;
                    }
                    C13244d c13244d23 = c13245e3.f74495Y[i11];
                    C13244d c13244d24 = c13245e.f74495Y[i11].f74436f;
                    int i29 = i11 + 1;
                    C13244d c13244d25 = c13245e4.f74495Y[i29];
                    C13244d c13244d26 = c13245e2.f74495Y[i29].f74436f;
                    if (c13244d24 == null) {
                        r10 = c1450d;
                    } else {
                        if (c13245e3 != c13245e4) {
                            c1450d.m7698e(c13244d23.f74439i, c13244d24.f74439i, c13244d23.m71051f(), 5);
                        } else if (c13244d26 != null) {
                            C1450d c1450d2 = c1450d;
                            c1450d2.m7696c(c13244d23.f74439i, c13244d24.f74439i, c13244d23.m71051f(), 0.5f, c13244d25.f74439i, c13244d26.f74439i, c13244d25.m71051f(), 5);
                            r10 = c1450d2;
                        }
                        r10 = c1450d;
                    }
                    if (c13244d26 != null && c13245e3 != c13245e4) {
                        r10.m7698e(c13244d25.f74439i, c13244d26.f74439i, -c13244d25.m71051f(), 5);
                    }
                }
                if ((z22 && !z11) || c13245e3 == null || c13245e3 == c13245e4) {
                    return;
                }
                c13244dArr = c13245e3.f74495Y;
                C13244d c13244d27 = c13244dArr[i11];
                if (c13245e4 == null) {
                    c13245e4 = c13245e3;
                }
                i14 = i11 + 1;
                c13244d3 = c13245e4.f74495Y[i14];
                c13244d4 = c13244d27.f74436f;
                if (c13244d4 != null) {
                    c1455i4 = c13244d4.f74439i;
                } else {
                    c1455i4 = null;
                }
                c13244d5 = c13244d3.f74436f;
                if (c13244d5 != null) {
                    obj = c13244d5.f74439i;
                } else {
                    obj = null;
                }
                if (c13245e2 != c13245e4) {
                    C13244d c13244d28 = c13245e2.f74495Y[i14].f74436f;
                    obj = c13244d28 != null ? c13244d28.f74439i : null;
                }
                if (c13245e3 == c13245e4) {
                    c13244d3 = c13244dArr[i14];
                }
                if (c1455i4 != null || obj == null) {
                }
                r10.m7696c(c13244d27.f74439i, c1455i4, c13244d27.m71051f(), 0.5f, obj, c13244d3.f74439i, c13245e4.f74495Y[i14].m71051f(), 5);
                return;
            }
            int i30 = c13243c.f74418j;
            boolean z24 = i30 > 0 && c13243c.f74417i == i30;
            C13245e c13245e12 = c13245e3;
            C13245e c13245e13 = c13245e12;
            while (c13245e12 != null) {
                C13245e c13245e14 = c13245e12.f74482P0[i16];
                while (true) {
                    if (c13245e14 == null) {
                        i12 = 8;
                        break;
                    }
                    i12 = 8;
                    if (c13245e14.m71114X() != 8) {
                        break;
                    } else {
                        c13245e14 = c13245e14.f74482P0[i16];
                    }
                }
                if (c13245e14 != null || c13245e12 == c13245e4) {
                    C13244d c13244d29 = c13245e12.f74495Y[i11];
                    C1455i c1455i16 = c13244d29.f74439i;
                    C13244d c13244d30 = c13244d29.f74436f;
                    C1455i c1455i17 = c13244d30 != null ? c13244d30.f74439i : null;
                    if (c13245e13 != c13245e12) {
                        c1455i17 = c13245e13.f74495Y[i11 + 1].f74439i;
                    } else if (c13245e12 == c13245e3) {
                        C13244d c13244d31 = c13245e.f74495Y[i11].f74436f;
                        c1455i17 = c13244d31 != null ? c13244d31.f74439i : null;
                    }
                    int iM71051f5 = c13244d29.m71051f();
                    int i31 = i11 + 1;
                    int iM71051f6 = c13245e12.f74495Y[i31].m71051f();
                    if (c13245e14 != null) {
                        c13244d2 = c13245e14.f74495Y[i11];
                        c1455i3 = c13244d2.f74439i;
                    } else {
                        c13244d2 = c13245e2.f74495Y[i31].f74436f;
                        c1455i3 = c13244d2 != null ? c13244d2.f74439i : null;
                    }
                    C1455i c1455i18 = c13245e12.f74495Y[i31].f74439i;
                    if (c13244d2 != null) {
                        iM71051f6 += c13244d2.m71051f();
                    }
                    int iM71051f7 = iM71051f5 + c13245e13.f74495Y[i31].m71051f();
                    if (c1455i16 == null || c1455i17 == null || c1455i3 == null || c1455i18 == null) {
                        i13 = 8;
                    } else {
                        if (c13245e12 == c13245e3) {
                            iM71051f7 = c13245e3.f74495Y[i11].m71051f();
                        }
                        if (c13245e12 == c13245e4) {
                            iM71051f6 = c13245e4.f74495Y[i31].m71051f();
                        }
                        c13245e14 = c13245e14;
                        i13 = 8;
                        c1450d.m7696c(c1455i16, c1455i17, iM71051f7, 0.5f, c1455i3, c1455i18, iM71051f6, z24 ? 8 : 5);
                    }
                    if (c13245e12.m71114X() != i13) {
                        c13245e13 = c13245e12;
                    }
                    i16 = i10;
                    c13245e12 = c13245e14;
                } else {
                    i13 = i12;
                }
                if (c13245e12.m71114X() != i13) {
                    c13245e13 = c13245e12;
                }
                i16 = i10;
                c13245e12 = c13245e14;
            }
        }
        r10 = c1450d;
        if (z22) {
        }
        c13244dArr = c13245e3.f74495Y;
        C13244d c13244d210 = c13244dArr[i11];
        if (c13245e4 == null) {
            c13245e4 = c13245e3;
        }
        i14 = i11 + 1;
        c13244d3 = c13245e4.f74495Y[i14];
        c13244d4 = c13244d210.f74436f;
        if (c13244d4 != null) {
            c1455i4 = c13244d4.f74439i;
        } else {
            c1455i4 = null;
        }
        c13244d5 = c13244d3.f74436f;
        if (c13244d5 != null) {
            obj = c13244d5.f74439i;
        } else {
            obj = null;
        }
        if (c13245e2 != c13245e4) {
            C13244d c13244d211 = c13245e2.f74495Y[i14].f74436f;
            obj = c13244d211 != null ? c13244d211.f74439i : null;
        }
        if (c13245e3 == c13245e4) {
            c13244d3 = c13244dArr[i14];
        }
        if (c1455i4 != null) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71042b(C13246f c13246f, C1450d c1450d, ArrayList<C13245e> arrayList, int i10) {
        int i11;
        C13243c[] c13243cArr;
        int i12;
        if (i10 == 0) {
            i11 = c13246f.f74565g1;
            c13243cArr = c13246f.f74568j1;
            i12 = 0;
        } else {
            i11 = c13246f.f74566h1;
            c13243cArr = c13246f.f74567i1;
            i12 = 2;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            C13243c c13243c = c13243cArr[i13];
            c13243c.m71044a();
            if (arrayList == null || arrayList.contains(c13243c.f74409a)) {
                m71041a(c13246f, c1450d, i10, i12, c13243c);
            }
        }
    }
}
