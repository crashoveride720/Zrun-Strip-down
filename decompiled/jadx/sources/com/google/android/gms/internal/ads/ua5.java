package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.p057b.p065d.C3573d;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p490n6.C16412h0;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
public final class ua5<T> implements hb5<T> {

    /* JADX INFO: renamed from: m */
    public static final int[] f57851m = new int[0];

    /* JADX INFO: renamed from: n */
    public static final Unsafe f57852n = ac5.m46182n();

    /* JADX INFO: renamed from: a */
    public final int[] f57853a;

    /* JADX INFO: renamed from: b */
    public final Object[] f57854b;

    /* JADX INFO: renamed from: c */
    public final int f57855c;

    /* JADX INFO: renamed from: d */
    public final int f57856d;

    /* JADX INFO: renamed from: e */
    public final ra5 f57857e;

    /* JADX INFO: renamed from: f */
    public final boolean f57858f;

    /* JADX INFO: renamed from: g */
    public final boolean f57859g;

    /* JADX INFO: renamed from: h */
    public final int[] f57860h;

    /* JADX INFO: renamed from: i */
    public final int f57861i;

    /* JADX INFO: renamed from: j */
    public final int f57862j;

    /* JADX INFO: renamed from: k */
    public final tb5 f57863k;

    /* JADX INFO: renamed from: l */
    public final u85 f57864l;

    public ua5(int[] iArr, Object[] objArr, int i10, int i11, ra5 ra5Var, boolean z10, int[] iArr2, int i12, int i13, wa5 wa5Var, ga5 ga5Var, tb5 tb5Var, u85 u85Var, na5 na5Var) {
        this.f57853a = iArr;
        this.f57854b = objArr;
        this.f57855c = i10;
        this.f57856d = i11;
        this.f57859g = ra5Var instanceof l95;
        boolean z11 = false;
        if (u85Var != null && (ra5Var instanceof f95)) {
            z11 = true;
        }
        this.f57858f = z11;
        this.f57860h = iArr2;
        this.f57861i = i12;
        this.f57862j = i13;
        this.f57863k = tb5Var;
        this.f57864l = u85Var;
        this.f57857e = ra5Var;
    }

    /* JADX INFO: renamed from: B */
    public static final int m56456B(byte[] bArr, int i10, int i11, fc5 fc5Var, Class cls, p75 p75Var) throws IOException {
        fc5 fc5Var2 = fc5.f47461c;
        switch (fc5Var.ordinal()) {
            case 0:
                int i12 = i10 + 8;
                p75Var.f54268c = Double.valueOf(Double.longBitsToDouble(r75.m54988f(bArr, i10)));
                return i12;
            case 1:
                int i13 = i10 + 4;
                p75Var.f54268c = Float.valueOf(Float.intBitsToFloat(r75.m54987e(bArr, i10)));
                return i13;
            case 2:
            case 3:
                int iM54986d = r75.m54986d(bArr, i10, p75Var);
                p75Var.f54268c = Long.valueOf(p75Var.f54267b);
                return iM54986d;
            case 4:
            case 12:
            case 13:
                int iM54983a = r75.m54983a(bArr, i10, p75Var);
                p75Var.f54268c = Integer.valueOf(p75Var.f54266a);
                return iM54983a;
            case 5:
            case 15:
                int i14 = i10 + 8;
                p75Var.f54268c = Long.valueOf(r75.m54988f(bArr, i10));
                return i14;
            case 6:
            case 14:
                int i15 = i10 + 4;
                p75Var.f54268c = Integer.valueOf(r75.m54987e(bArr, i10));
                return i15;
            case 7:
                int iM54986d2 = r75.m54986d(bArr, i10, p75Var);
                p75Var.f54268c = Boolean.valueOf(p75Var.f54267b != 0);
                return iM54986d2;
            case 8:
                return r75.m54989g(bArr, i10, p75Var);
            case 9:
            default:
                C3552j.m15396a("unsupported field type.");
                return 0;
            case 10:
                return r75.m54991i(ab5.m46159a().m46160b(cls), bArr, i10, i11, p75Var);
            case 11:
                return r75.m54990h(bArr, i10, p75Var);
            case 16:
                int iM54983a2 = r75.m54983a(bArr, i10, p75Var);
                int i16 = p75Var.f54266a;
                int i17 = i85.f49787e;
                p75Var.f54268c = Integer.valueOf((-(i16 & 1)) ^ (i16 >>> 1));
                return iM54983a2;
            case 17:
                int iM54986d3 = r75.m54986d(bArr, i10, p75Var);
                long j10 = p75Var.f54267b;
                int i18 = i85.f49787e;
                p75Var.f54268c = Long.valueOf((-(j10 & 1)) ^ (j10 >>> 1));
                return iM54986d3;
        }
    }

    /* JADX INFO: renamed from: C */
    public static final void m56457C(int i10, Object obj, p85 p85Var) throws IOException {
        if (obj instanceof String) {
            p85Var.m54182z(i10, (String) obj);
        } else {
            p85Var.m54145A(i10, (c85) obj);
        }
    }

    /* JADX INFO: renamed from: D */
    public static ub5 m56458D(Object obj) {
        l95 l95Var = (l95) obj;
        ub5 ub5Var = l95Var.zzt;
        if (ub5Var != ub5.m56498a()) {
            return ub5Var;
        }
        ub5 ub5VarM56499b = ub5.m56499b();
        l95Var.zzt = ub5VarM56499b;
        return ub5VarM56499b;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0260  */
    /* JADX WARN: Code duplicated, block: B:129:0x0264  */
    /* JADX WARN: Code duplicated, block: B:132:0x0282  */
    /* JADX WARN: Code duplicated, block: B:134:0x0286  */
    /* JADX INFO: renamed from: F */
    public static ua5 m56459F(Class cls, pa5 pa5Var, wa5 wa5Var, ga5 ga5Var, tb5 tb5Var, u85 u85Var, na5 na5Var) {
        int i10;
        int iCharAt;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int i17;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        Field fieldM56460G;
        int i31;
        char cCharAt8;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        Object obj;
        Field fieldM56460G2;
        int i38;
        Object obj2;
        Field fieldM56460G3;
        int i39;
        char cCharAt9;
        int i40;
        char cCharAt10;
        int i41;
        char cCharAt11;
        int i42;
        char cCharAt12;
        Unsafe unsafe = f57852n;
        if (unsafe == null) {
            C3552j.m15396a("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
            return null;
        }
        if (!(pa5Var instanceof cb5)) {
            throw null;
        }
        cb5 cb5Var = (cb5) pa5Var;
        String strM47711a = cb5Var.m47711a();
        int length = strM47711a.length();
        int i43 = 0;
        char c10 = 55296;
        if (strM47711a.charAt(0) >= 55296) {
            int i44 = 1;
            while (true) {
                i10 = i44 + 1;
                if (strM47711a.charAt(i44) < 55296) {
                    break;
                }
                i44 = i10;
            }
        } else {
            i10 = 1;
        }
        int i45 = i10 + 1;
        int iCharAt2 = strM47711a.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i46 = iCharAt2 & 8191;
            int i47 = 13;
            while (true) {
                i42 = i45 + 1;
                cCharAt12 = strM47711a.charAt(i45);
                if (cCharAt12 < 55296) {
                    break;
                }
                i46 |= (cCharAt12 & 8191) << i47;
                i47 += 13;
                i45 = i42;
            }
            iCharAt2 = i46 | (cCharAt12 << i47);
            i45 = i42;
        }
        if (iCharAt2 == 0) {
            iCharAt = 0;
            i14 = 0;
            i15 = 0;
            i11 = 0;
            i13 = 0;
            iArr = f57851m;
            i12 = 0;
        } else {
            int i48 = i45 + 1;
            int iCharAt3 = strM47711a.charAt(i45);
            if (iCharAt3 >= 55296) {
                int i49 = iCharAt3 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    cCharAt7 = strM47711a.charAt(i48);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                iCharAt3 = i49 | (cCharAt7 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int iCharAt4 = strM47711a.charAt(i48);
            if (iCharAt4 >= 55296) {
                int i52 = iCharAt4 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    cCharAt6 = strM47711a.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                iCharAt4 = i52 | (cCharAt6 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            int iCharAt5 = strM47711a.charAt(i51);
            if (iCharAt5 >= 55296) {
                int i55 = iCharAt5 & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    cCharAt5 = strM47711a.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                iCharAt5 = i55 | (cCharAt5 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            int iCharAt6 = strM47711a.charAt(i54);
            if (iCharAt6 >= 55296) {
                int i58 = iCharAt6 & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    cCharAt4 = strM47711a.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                iCharAt6 = i58 | (cCharAt4 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            iCharAt = strM47711a.charAt(i57);
            if (iCharAt >= 55296) {
                int i61 = iCharAt & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    cCharAt3 = strM47711a.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                iCharAt = i61 | (cCharAt3 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            int iCharAt7 = strM47711a.charAt(i60);
            if (iCharAt7 >= 55296) {
                int i64 = iCharAt7 & 8191;
                int i65 = 13;
                while (true) {
                    i18 = i63 + 1;
                    cCharAt2 = strM47711a.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i18;
                }
                iCharAt7 = i64 | (cCharAt2 << i65);
                i63 = i18;
            }
            int i66 = i63 + 1;
            if (strM47711a.charAt(i63) >= 55296) {
                while (true) {
                    i17 = i66 + 1;
                    if (strM47711a.charAt(i66) < 55296) {
                        break;
                    }
                    i66 = i17;
                }
                i66 = i17;
            }
            int i67 = i66 + 1;
            int iCharAt8 = strM47711a.charAt(i66);
            if (iCharAt8 >= 55296) {
                int i68 = iCharAt8 & 8191;
                int i69 = 13;
                while (true) {
                    i16 = i67 + 1;
                    cCharAt = strM47711a.charAt(i67);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i68 |= (cCharAt & 8191) << i69;
                    i69 += 13;
                    i67 = i16;
                }
                iCharAt8 = i68 | (cCharAt << i69);
                i67 = i16;
            }
            i11 = iCharAt3 + iCharAt3 + iCharAt4;
            i43 = iCharAt3;
            iArr = new int[iCharAt8 + iCharAt7 + iCharAt3];
            i12 = iCharAt7;
            i45 = i67;
            i13 = iCharAt8;
            i14 = iCharAt5;
            i15 = iCharAt6;
        }
        Object[] objArrM47712b = cb5Var.m47712b();
        Class<?> cls2 = cb5Var.mo47714p().getClass();
        int i70 = i13 + i12;
        int i71 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i71];
        int i72 = i13;
        int i73 = i70;
        int i74 = 0;
        int i75 = 0;
        while (i45 < length) {
            int i76 = i45 + 1;
            int iCharAt9 = strM47711a.charAt(i45);
            if (iCharAt9 >= c10) {
                int i77 = iCharAt9 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i41 = i78 + 1;
                    cCharAt11 = strM47711a.charAt(i78);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i41;
                }
                iCharAt9 = i77 | (cCharAt11 << i79);
                i24 = i41;
            } else {
                i24 = i76;
            }
            int i80 = i24 + 1;
            int iCharAt10 = strM47711a.charAt(i24);
            if (iCharAt10 >= c10) {
                int i81 = iCharAt10 & 8191;
                int i82 = i80;
                int i83 = 13;
                while (true) {
                    i40 = i82 + 1;
                    cCharAt10 = strM47711a.charAt(i82);
                    if (cCharAt10 < c10) {
                        break;
                    }
                    i81 |= (cCharAt10 & 8191) << i83;
                    i83 += 13;
                    i82 = i40;
                }
                iCharAt10 = i81 | (cCharAt10 << i83);
                i25 = i40;
            } else {
                i25 = i80;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i74] = i75;
                i74++;
            }
            int i84 = iCharAt10 & 255;
            cb5 cb5Var2 = cb5Var;
            int i85 = iCharAt10 & 2048;
            if (i84 >= 51) {
                int i86 = i25 + 1;
                int iCharAt11 = strM47711a.charAt(i25);
                char c11 = 55296;
                if (iCharAt11 >= 55296) {
                    int i87 = iCharAt11 & 8191;
                    int i88 = i86;
                    int i89 = 13;
                    while (true) {
                        i39 = i88 + 1;
                        cCharAt9 = strM47711a.charAt(i88);
                        if (cCharAt9 < c11) {
                            break;
                        }
                        i87 |= (cCharAt9 & 8191) << i89;
                        i89 += 13;
                        i88 = i39;
                        c11 = 55296;
                    }
                    iCharAt11 = i87 | (cCharAt9 << i89);
                    i34 = i39;
                } else {
                    i34 = i86;
                }
                int i90 = i34;
                int i91 = i84 - 51;
                i26 = length;
                if (i91 == 9 || i91 == 17) {
                    i35 = i11 + 1;
                    int i92 = i75 / 3;
                    objArr[i92 + i92 + 1] = objArrM47712b[i11];
                } else {
                    if (i91 != 12) {
                        i36 = i85;
                    } else if (cb5Var2.zzc() == 1 || i85 != 0) {
                        i35 = i11 + 1;
                        int i93 = i75 / 3;
                        objArr[i93 + i93 + 1] = objArrM47712b[i11];
                    } else {
                        i36 = 0;
                    }
                    i37 = iCharAt11 + iCharAt11;
                    obj = objArrM47712b[i37];
                    int i94 = i36;
                    if (obj instanceof Field) {
                        fieldM56460G2 = (Field) obj;
                    } else {
                        fieldM56460G2 = m56460G(cls2, (String) obj);
                        objArrM47712b[i37] = fieldM56460G2;
                        iArr[i73] = i75;
                        i73++;
                    }
                    int i95 = i43;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM56460G2);
                    i38 = i37 + 1;
                    obj2 = objArrM47712b[i38];
                    i27 = i95;
                    if (obj2 instanceof Field) {
                        fieldM56460G3 = (Field) obj2;
                    } else {
                        fieldM56460G3 = m56460G(cls2, (String) obj2);
                        objArrM47712b[i38] = fieldM56460G3;
                    }
                    i25 = i90;
                    i30 = 0;
                    i28 = i11;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM56460G3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i29 = i94;
                }
                i11 = i35;
                i36 = i85;
                i37 = iCharAt11 + iCharAt11;
                obj = objArrM47712b[i37];
                int i96 = i36;
                if (obj instanceof Field) {
                    fieldM56460G2 = (Field) obj;
                } else {
                    fieldM56460G2 = m56460G(cls2, (String) obj);
                    objArrM47712b[i37] = fieldM56460G2;
                    iArr[i73] = i75;
                    i73++;
                }
                int i97 = i43;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM56460G2);
                i38 = i37 + 1;
                obj2 = objArrM47712b[i38];
                i27 = i97;
                if (obj2 instanceof Field) {
                    fieldM56460G3 = (Field) obj2;
                } else {
                    fieldM56460G3 = m56460G(cls2, (String) obj2);
                    objArrM47712b[i38] = fieldM56460G3;
                }
                i25 = i90;
                i30 = 0;
                i28 = i11;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM56460G3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i29 = i96;
            } else {
                i26 = length;
                i27 = i43;
                int i98 = i11 + 1;
                Field fieldM56460G4 = m56460G(cls2, (String) objArrM47712b[i11]);
                if (i84 == 9 || i84 == 17) {
                    i28 = i98;
                    int i99 = i75 / 3;
                    objArr[i99 + i99 + 1] = fieldM56460G4.getType();
                } else {
                    if (i84 == 27) {
                        i32 = 1;
                        i33 = i11 + 2;
                    } else if (i84 == 49) {
                        i33 = i11 + 2;
                        i32 = 1;
                    } else if (i84 == 12 || i84 == 30 || i84 == 44) {
                        i28 = i98;
                        if (cb5Var2.zzc() == 1 || i85 != 0) {
                            i33 = i11 + 2;
                            int i100 = i75 / 3;
                            objArr[i100 + i100 + 1] = objArrM47712b[i28];
                            i28 = i33;
                        } else {
                            i85 = 0;
                        }
                    } else if (i84 == 50) {
                        int i101 = i11 + 2;
                        int i102 = i72 + 1;
                        iArr[i72] = i75;
                        int i103 = i75 / 3;
                        int i104 = i103 + i103;
                        objArr[i104] = objArrM47712b[i98];
                        if (i85 != 0) {
                            i98 = i11 + 3;
                            objArr[i104 + 1] = objArrM47712b[i101];
                            i72 = i102;
                            i28 = i98;
                        } else {
                            i72 = i102;
                            i85 = 0;
                            i28 = i101;
                        }
                    } else {
                        i28 = i98;
                    }
                    int i105 = i75 / 3;
                    objArr[i105 + i105 + i32] = objArrM47712b[i98];
                    i28 = i33;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM56460G4);
                int i106 = iCharAt10 & 4096;
                iObjectFieldOffset2 = ErrorCode.ERR_UNKNOWN;
                if (i106 == 0 || i84 > 17) {
                    i29 = i85;
                    i30 = 0;
                } else {
                    int i107 = i25 + 1;
                    int iCharAt12 = strM47711a.charAt(i25);
                    if (iCharAt12 >= 55296) {
                        int i108 = iCharAt12 & 8191;
                        int i109 = 13;
                        while (true) {
                            i31 = i107 + 1;
                            cCharAt8 = strM47711a.charAt(i107);
                            if (cCharAt8 < 55296) {
                                break;
                            }
                            i108 |= (cCharAt8 & 8191) << i109;
                            i109 += 13;
                            i107 = i31;
                        }
                        iCharAt12 = i108 | (cCharAt8 << i109);
                        i107 = i31;
                    }
                    int i110 = i27 + i27 + (iCharAt12 / 32);
                    Object obj3 = objArrM47712b[i110];
                    if (obj3 instanceof Field) {
                        fieldM56460G = (Field) obj3;
                    } else {
                        fieldM56460G = m56460G(cls2, (String) obj3);
                        objArrM47712b[i110] = fieldM56460G;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM56460G);
                    i30 = iCharAt12 % 32;
                    i29 = i85;
                    iObjectFieldOffset = iObjectFieldOffset;
                    i25 = i107;
                }
            }
            int i111 = i75 + 1;
            iArr2[i75] = iCharAt9;
            int i112 = i75 + 2;
            iArr2[i111] = ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | (i29 != 0 ? Integer.MIN_VALUE : 0) | (i84 << 20) | iObjectFieldOffset;
            i75 += 3;
            iArr2[i112] = (i30 << 20) | iObjectFieldOffset2;
            i45 = i25;
            cb5Var = cb5Var2;
            i11 = i28;
            strM47711a = strM47711a;
            length = i26;
            i43 = i27;
            c10 = 55296;
        }
        return new ua5(iArr2, objArr, i14, i15, cb5Var.mo47714p(), false, iArr, i13, i70, wa5Var, ga5Var, tb5Var, u85Var, na5Var);
    }

    /* JADX INFO: renamed from: G */
    public static Field m56460G(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            sb2.append("Field ");
            sb2.append(str);
            sb2.append(" for ");
            sb2.append(name);
            sb2.append(" not found. Known fields are ");
            sb2.append(string);
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: R */
    public static boolean m56461R(Object obj, int i10, hb5 hb5Var) {
        return hb5Var.mo50305e(ac5.m46180l(obj, i10 & ErrorCode.ERR_UNKNOWN));
    }

    /* JADX INFO: renamed from: m */
    public static boolean m56462m(int i10) {
        return (i10 & 536870912) != 0;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m56463n(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof l95) {
            return ((l95) obj).m52210p();
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static void m56464o(Object obj) {
        if (m56463n(obj)) {
            return;
        }
        C16412h0.m82600a("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    /* JADX INFO: renamed from: p */
    public static int m56465p(Object obj, long j10) {
        return ((Integer) ac5.m46180l(obj, j10)).intValue();
    }

    /* JADX INFO: renamed from: q */
    public static long m56466q(Object obj, long j10) {
        return ((Long) ac5.m46180l(obj, j10)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final boolean m56467A() {
        throw new IllegalArgumentException();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36541. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: E */
    public final int m56468E(java.lang.Object r35, byte[] r36, int r37, int r38, int r39, com.google.android.gms.internal.ads.p75 r40) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.ua5.m56468E(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.p75):int");
    }

    /* JADX INFO: renamed from: H */
    public final void m56469H(Object obj, Object obj2, int i10) {
        if (m56484t(obj2, i10)) {
            int iM56480j = m56480j(i10) & ErrorCode.ERR_UNKNOWN;
            Unsafe unsafe = f57852n;
            long j10 = iM56480j;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i11 = this.f57853a[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            hb5 hb5VarM56471J = m56471J(i10);
            if (!m56484t(obj, i10)) {
                if (m56463n(object)) {
                    Object objMo50310k = hb5VarM56471J.mo50310k();
                    hb5VarM56471J.mo50306f(objMo50310k, object);
                    unsafe.putObject(obj, j10, objMo50310k);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m56485u(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m56463n(object2)) {
                Object objMo50310k2 = hb5VarM56471J.mo50310k();
                hb5VarM56471J.mo50306f(objMo50310k2, object2);
                unsafe.putObject(obj, j10, objMo50310k2);
                object2 = objMo50310k2;
            }
            hb5VarM56471J.mo50306f(object2, object);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m56470I(Object obj, Object obj2, int i10) {
        int[] iArr = this.f57853a;
        int i11 = iArr[i10];
        if (m56486v(obj2, i11, i10)) {
            int iM56480j = m56480j(i10) & ErrorCode.ERR_UNKNOWN;
            Unsafe unsafe = f57852n;
            long j10 = iM56480j;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i12 = iArr[i10];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i12);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            hb5 hb5VarM56471J = m56471J(i10);
            if (!m56486v(obj, i11, i10)) {
                if (m56463n(object)) {
                    Object objMo50310k = hb5VarM56471J.mo50310k();
                    hb5VarM56471J.mo50306f(objMo50310k, object);
                    unsafe.putObject(obj, j10, objMo50310k);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m56488x(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m56463n(object2)) {
                Object objMo50310k2 = hb5VarM56471J.mo50310k();
                hb5VarM56471J.mo50306f(objMo50310k2, object2);
                unsafe.putObject(obj, j10, objMo50310k2);
                object2 = objMo50310k2;
            }
            hb5VarM56471J.mo50306f(object2, object);
        }
    }

    /* JADX INFO: renamed from: J */
    public final hb5 m56471J(int i10) {
        Object[] objArr = this.f57854b;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        hb5 hb5Var = (hb5) objArr[i12];
        if (hb5Var != null) {
            return hb5Var;
        }
        hb5 hb5VarM46160b = ab5.m46159a().m46160b((Class) objArr[i12 + 1]);
        objArr[i12] = hb5VarM46160b;
        return hb5VarM46160b;
    }

    /* JADX INFO: renamed from: K */
    public final Object m56472K(int i10) {
        int i11 = i10 / 3;
        return this.f57854b[i11 + i11];
    }

    /* JADX INFO: renamed from: L */
    public final r95 m56473L(int i10) {
        int i11 = i10 / 3;
        return (r95) this.f57854b[i11 + i11 + 1];
    }

    /* JADX INFO: renamed from: M */
    public final Object m56474M(Object obj, int i10) {
        hb5 hb5VarM56471J = m56471J(i10);
        int iM56480j = m56480j(i10) & ErrorCode.ERR_UNKNOWN;
        if (!m56484t(obj, i10)) {
            return hb5VarM56471J.mo50310k();
        }
        Object object = f57852n.getObject(obj, iM56480j);
        if (m56463n(object)) {
            return object;
        }
        Object objMo50310k = hb5VarM56471J.mo50310k();
        if (object != null) {
            hb5VarM56471J.mo50306f(objMo50310k, object);
        }
        return objMo50310k;
    }

    /* JADX INFO: renamed from: N */
    public final void m56475N(Object obj, int i10, Object obj2) {
        f57852n.putObject(obj, m56480j(i10) & ErrorCode.ERR_UNKNOWN, obj2);
        m56485u(obj, i10);
    }

    /* JADX INFO: renamed from: O */
    public final Object m56476O(Object obj, int i10, int i11) {
        hb5 hb5VarM56471J = m56471J(i11);
        if (!m56486v(obj, i10, i11)) {
            return hb5VarM56471J.mo50310k();
        }
        Object object = f57852n.getObject(obj, m56480j(i11) & ErrorCode.ERR_UNKNOWN);
        if (m56463n(object)) {
            return object;
        }
        Object objMo50310k = hb5VarM56471J.mo50310k();
        if (object != null) {
            hb5VarM56471J.mo50306f(objMo50310k, object);
        }
        return objMo50310k;
    }

    /* JADX INFO: renamed from: P */
    public final void m56477P(Object obj, int i10, int i11, Object obj2) {
        f57852n.putObject(obj, m56480j(i11) & ErrorCode.ERR_UNKNOWN, obj2);
        m56488x(obj, i10, i11);
    }

    /* JADX INFO: renamed from: Q */
    public final Object m56478Q(Object obj, int i10, Object obj2, tb5 tb5Var, Object obj3) {
        r95 r95VarM56473L;
        int i11 = this.f57853a[i10];
        Object objM46180l = ac5.m46180l(obj, m56480j(i10) & ErrorCode.ERR_UNKNOWN);
        if (objM46180l == null || (r95VarM56473L = m56473L(i10)) == null) {
            return obj2;
        }
        ka5 ka5VarM52228e = ((la5) m56472K(i10)).m52228e();
        Iterator it = ((ma5) objM46180l).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!r95VarM56473L.mo46219a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = vb5.m56919j(obj3);
                }
                int iM52226c = la5.m52226c(ka5VarM52228e, entry.getKey(), entry.getValue());
                c85 c85Var = c85.f45180b;
                byte[] bArr = new byte[iM52226c];
                k85 k85Var = new k85(bArr, 0, iM52226c, null);
                try {
                    la5.m52225b(k85Var, ka5VarM52228e, entry.getKey(), entry.getValue());
                    ((ub5) obj2).m56508k((i11 << 3) | 2, y75.m58155a(k85Var, bArr));
                    it.remove();
                } catch (IOException e10) {
                    C3573d.m15456a(e10);
                    return null;
                }
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: S */
    public final void m56479S(Object obj, int i10, j85 j85Var) throws IOException {
        boolean zM56462m = m56462m(i10);
        long j10 = i10 & ErrorCode.ERR_UNKNOWN;
        if (zM56462m) {
            ac5.m46181m(obj, j10, j85Var.m51149L());
        } else if (this.f57859g) {
            ac5.m46181m(obj, j10, j85Var.m51148K());
        } else {
            ac5.m46181m(obj, j10, j85Var.m51152O());
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0421  */
    /* JADX WARN: Code duplicated, block: B:87:0x0233  */
    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: a */
    public final int mo50301a(Object obj) {
        int i10;
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iNumberOfLeadingZeros3;
        int iNumberOfLeadingZeros4;
        int iNumberOfLeadingZeros5;
        int iNumberOfLeadingZeros6;
        int iM48658b;
        int iNumberOfLeadingZeros7;
        int iNumberOfLeadingZeros8;
        int iMo51690l;
        int iNumberOfLeadingZeros9;
        int iNumberOfLeadingZeros10;
        int iNumberOfLeadingZeros11;
        int i11;
        int i12;
        int iM51226b;
        int iM51217A;
        int size;
        int iM51218B;
        int iNumberOfLeadingZeros12;
        int iM48658b2;
        int iNumberOfLeadingZeros13;
        int iM48658b3;
        int iNumberOfLeadingZeros14;
        int iNumberOfLeadingZeros15;
        int iNumberOfLeadingZeros16;
        int i13;
        int size2;
        int iNumberOfLeadingZeros17;
        int iNumberOfLeadingZeros18;
        int iM51226b2;
        int iNumberOfLeadingZeros19;
        int iNumberOfLeadingZeros20;
        int iNumberOfLeadingZeros21;
        int iNumberOfLeadingZeros22;
        int iNumberOfLeadingZeros23;
        int iNumberOfLeadingZeros24;
        int i14;
        ua5<T> ua5Var = this;
        Unsafe unsafe = f57852n;
        int i15 = 0;
        int i16 = 0;
        int iNumberOfLeadingZeros25 = 0;
        int i17 = 1048575;
        while (true) {
            int[] iArr = ua5Var.f57853a;
            if (i15 >= iArr.length) {
                int iM56506i = iNumberOfLeadingZeros25 + ((l95) obj).zzt.m56506i();
                if (!ua5Var.f57858f) {
                    return iM56506i;
                }
                nb5 nb5Var = ((f95) obj).zza.f60156a;
                int size3 = nb5Var.size();
                int iM58168h = 0;
                for (int i18 = 0; i18 < size3; i18++) {
                    Map.Entry entryM53373b = nb5Var.m53373b(i18);
                    iM58168h += y85.m58168h(((kb5) entryM53373b).m51767a(), entryM53373b.getValue());
                }
                return iM56506i + iM58168h;
            }
            int iM56480j = ua5Var.m56480j(i15);
            int i19 = iArr[i15];
            int i20 = iArr[i15 + 2];
            int i21 = i20 & ErrorCode.ERR_UNKNOWN;
            int i22 = (iM56480j >>> 20) & 255;
            if (i22 <= 17) {
                if (i21 != i17) {
                    i16 = i21 == 1048575 ? 0 : unsafe.getInt(obj, i21);
                    i17 = i21;
                }
                i10 = 1 << (i20 >>> 20);
            } else {
                i10 = 0;
            }
            int i23 = iM56480j & ErrorCode.ERR_UNKNOWN;
            if (i22 >= z85.f60872K.m58560k()) {
                z85.f60885X.m58560k();
            }
            long j10 = i23;
            switch (i22) {
                case 0:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        iNumberOfLeadingZeros25 += ((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6) + 8;
                    }
                    break;
                case 1:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i19 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 2:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j11);
                        i11 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i12 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i11 + (i12 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 3:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        long j12 = unsafe.getLong(obj, j10);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j12);
                        i11 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i12 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i11 + (i12 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 4:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        int i24 = unsafe.getInt(obj, j10);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(i24);
                        i11 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i12 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i11 + (i12 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 5:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i19 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros4 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 6:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i19 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 7:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        iNumberOfLeadingZeros5 = ((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6) + 1;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 8:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        int i25 = i19 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof c85) {
                            iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i25) * 9;
                            iM48658b = ((c85) object).mo46096o();
                            iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iM48658b);
                        } else {
                            iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i25) * 9;
                            iM48658b = ec5.m48658b((String) object);
                            iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iM48658b);
                        }
                        iNumberOfLeadingZeros5 = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iM48658b;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 9:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        int i26 = i19 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        hb5 hb5VarM56471J = ua5Var.m56471J(i15);
                        tb5 tb5Var = jb5.f50709a;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i26) * 9;
                        iMo51690l = ((k75) object2).mo51690l(hb5VarM56471J);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iMo51690l);
                        iM51226b = ((352 - iNumberOfLeadingZeros8) >>> 6) + ((352 - (iNumberOfLeadingZeros9 * 9)) >>> 6) + iMo51690l;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 10:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        c85 c85Var = (c85) unsafe.getObject(obj, j10);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iM48658b = c85Var.mo46096o();
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iM48658b);
                        iNumberOfLeadingZeros5 = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iM48658b;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 11:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        int i27 = unsafe.getInt(obj, j10);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(i27);
                        i11 = (352 - iNumberOfLeadingZeros10) >>> 6;
                        i12 = 352 - (iNumberOfLeadingZeros11 * 9);
                        iNumberOfLeadingZeros5 = i11 + (i12 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 12:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        int i28 = unsafe.getInt(obj, j10);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(i28);
                        i11 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i12 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i11 + (i12 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 13:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i19 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 14:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i19 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros4 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 15:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        int i29 = unsafe.getInt(obj, j10);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros((i29 >> 31) ^ (i29 + i29));
                        i11 = (352 - iNumberOfLeadingZeros10) >>> 6;
                        i12 = 352 - (iNumberOfLeadingZeros11 * 9);
                        iNumberOfLeadingZeros5 = i11 + (i12 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 16:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        long j13 = unsafe.getLong(obj, j10);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros((j13 >> 63) ^ (j13 + j13));
                        i11 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i12 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i11 + (i12 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    ua5Var = this;
                    break;
                case 17:
                    if (ua5Var.m56483s(obj, i15, i17, i16, i10)) {
                        iM51226b = jb5.m51226b(i19, (ra5) unsafe.getObject(obj, j10), ua5Var.m56471J(i15));
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 18:
                    iM51226b = jb5.m51225a(i19, (List) unsafe.getObject(obj, j10), false);
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 19:
                    iM51226b = jb5.m51224H(i19, (List) unsafe.getObject(obj, j10), false);
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var2 = jb5.f50709a;
                    if (list.size() == 0) {
                        iM51217A = 0;
                    } else {
                        iM51217A = jb5.m51217A(list) + (list.size() * ((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6));
                    }
                    iNumberOfLeadingZeros25 += iM51217A;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var3 = jb5.f50709a;
                    size = list2.size();
                    if (size == 0) {
                        iM51226b = 0;
                    } else {
                        iM51218B = jb5.m51218B(list2);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i19 << 3);
                        i13 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iM51226b = iM51218B + i13;
                    }
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var4 = jb5.f50709a;
                    size = list3.size();
                    if (size == 0) {
                        iM51226b = 0;
                    } else {
                        iM51218B = jb5.m51221E(list3);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i19 << 3);
                        i13 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iM51226b = iM51218B + i13;
                    }
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 23:
                    iM51226b = jb5.m51225a(i19, (List) unsafe.getObject(obj, j10), false);
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 24:
                    iM51226b = jb5.m51224H(i19, (List) unsafe.getObject(obj, j10), false);
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var5 = jb5.f50709a;
                    int size4 = list4.size();
                    if (size4 == 0) {
                        iM51226b = 0;
                    } else {
                        iM51226b = size4 * (((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6) + 1);
                    }
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var6 = jb5.f50709a;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iM51217A = 0;
                    } else {
                        iM51217A = ((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6) * size5;
                        if (list5 instanceof fa5) {
                            fa5 fa5Var = (fa5) list5;
                            for (int i30 = 0; i30 < size5; i30++) {
                                Object objZzc = fa5Var.zzc();
                                if (objZzc instanceof c85) {
                                    iM48658b3 = ((c85) objZzc).mo46096o();
                                    iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(iM48658b3);
                                } else {
                                    iM48658b3 = ec5.m48658b((String) objZzc);
                                    iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(iM48658b3);
                                }
                                iM51217A += ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + iM48658b3;
                            }
                        } else {
                            for (int i31 = 0; i31 < size5; i31++) {
                                Object obj2 = list5.get(i31);
                                if (obj2 instanceof c85) {
                                    iM48658b2 = ((c85) obj2).mo46096o();
                                    iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(iM48658b2);
                                } else {
                                    iM48658b2 = ec5.m48658b((String) obj2);
                                    iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(iM48658b2);
                                }
                                iM51217A += ((352 - (iNumberOfLeadingZeros13 * 9)) >>> 6) + iM48658b2;
                            }
                        }
                    }
                    iNumberOfLeadingZeros25 += iM51217A;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j10);
                    hb5 hb5VarM56471J2 = ua5Var.m56471J(i15);
                    tb5 tb5Var7 = jb5.f50709a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iNumberOfLeadingZeros15 = 0;
                    } else {
                        iNumberOfLeadingZeros15 = ((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6) * size6;
                        for (int i32 = 0; i32 < size6; i32++) {
                            int iMo51690l2 = ((k75) list6.get(i32)).mo51690l(hb5VarM56471J2);
                            iNumberOfLeadingZeros15 += ((352 - (Integer.numberOfLeadingZeros(iMo51690l2) * 9)) >>> 6) + iMo51690l2;
                        }
                    }
                    iNumberOfLeadingZeros25 += iNumberOfLeadingZeros15;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var8 = jb5.f50709a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iNumberOfLeadingZeros16 = 0;
                    } else {
                        iNumberOfLeadingZeros16 = size7 * ((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6);
                        for (int i33 = 0; i33 < list7.size(); i33++) {
                            int iMo46096o = ((c85) list7.get(i33)).mo46096o();
                            iNumberOfLeadingZeros16 += ((352 - (Integer.numberOfLeadingZeros(iMo46096o) * 9)) >>> 6) + iMo46096o;
                        }
                    }
                    iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var9 = jb5.f50709a;
                    size = list8.size();
                    if (size == 0) {
                        iM51226b = 0;
                    } else {
                        iM51218B = jb5.m51222F(list8);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i19 << 3);
                        i13 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iM51226b = iM51218B + i13;
                    }
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var10 = jb5.f50709a;
                    size = list9.size();
                    if (size == 0) {
                        iM51226b = 0;
                    } else {
                        iM51218B = jb5.m51220D(list9);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i19 << 3);
                        i13 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iM51226b = iM51218B + i13;
                    }
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 31:
                    iM51226b = jb5.m51224H(i19, (List) unsafe.getObject(obj, j10), false);
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 32:
                    iM51226b = jb5.m51225a(i19, (List) unsafe.getObject(obj, j10), false);
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var11 = jb5.f50709a;
                    size = list10.size();
                    if (size == 0) {
                        iM51226b = 0;
                    } else {
                        iM51218B = jb5.m51223G(list10);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i19 << 3);
                        i13 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iM51226b = iM51218B + i13;
                    }
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var12 = jb5.f50709a;
                    size = list11.size();
                    if (size == 0) {
                        iM51226b = 0;
                    } else {
                        iM51218B = jb5.m51219C(list11);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i19 << 3);
                        i13 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iM51226b = iM51218B + i13;
                    }
                    iNumberOfLeadingZeros25 += iM51226b;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var13 = jb5.f50709a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var14 = jb5.f50709a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 37:
                    size2 = jb5.m51217A((List) unsafe.getObject(obj, j10));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 38:
                    size2 = jb5.m51218B((List) unsafe.getObject(obj, j10));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 39:
                    size2 = jb5.m51221E((List) unsafe.getObject(obj, j10));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var15 = jb5.f50709a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var16 = jb5.f50709a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var17 = jb5.f50709a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 43:
                    size2 = jb5.m51222F((List) unsafe.getObject(obj, j10));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 44:
                    size2 = jb5.m51220D((List) unsafe.getObject(obj, j10));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var18 = jb5.f50709a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(obj, j10);
                    tb5 tb5Var19 = jb5.f50709a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 47:
                    size2 = jb5.m51223G((List) unsafe.getObject(obj, j10));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 48:
                    size2 = jb5.m51219C((List) unsafe.getObject(obj, j10));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(obj, j10);
                    hb5 hb5VarM56471J3 = ua5Var.m56471J(i15);
                    tb5 tb5Var20 = jb5.f50709a;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        iM51226b2 = 0;
                    } else {
                        iM51226b2 = 0;
                        for (int i34 = 0; i34 < size8; i34++) {
                            iM51226b2 += jb5.m51226b(i19, (ra5) list19.get(i34), hb5VarM56471J3);
                        }
                    }
                    iNumberOfLeadingZeros25 += iM51226b2;
                    break;
                case 50:
                    ma5 ma5Var = (ma5) unsafe.getObject(obj, j10);
                    la5 la5Var = (la5) ua5Var.m56472K(i15);
                    if (ma5Var.isEmpty()) {
                        iM51217A = 0;
                    } else {
                        iM51217A = 0;
                        for (Map.Entry entry : ma5Var.entrySet()) {
                            iM51217A += la5Var.m52227d(i19, entry.getKey(), entry.getValue());
                        }
                    }
                    iNumberOfLeadingZeros25 += iM51217A;
                    break;
                case 51:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        iNumberOfLeadingZeros19 = Integer.numberOfLeadingZeros(i19 << 3);
                        iM51226b = ((352 - (iNumberOfLeadingZeros19 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 52:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        iNumberOfLeadingZeros20 = Integer.numberOfLeadingZeros(i19 << 3);
                        iM51226b = ((352 - (iNumberOfLeadingZeros20 * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 53:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        long jM56466q = m56466q(obj, j10);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros(jM56466q);
                        iM51218B = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i14 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i13 = i14 >>> 6;
                        iM51226b = iM51218B + i13;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 54:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        long jM56466q2 = m56466q(obj, j10);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros(jM56466q2);
                        iM51218B = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i14 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i13 = i14 >>> 6;
                        iM51226b = iM51218B + i13;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 55:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        int iM56465p = m56465p(obj, j10);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros(iM56465p);
                        iM51218B = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i14 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i13 = i14 >>> 6;
                        iM51226b = iM51218B + i13;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 56:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        iNumberOfLeadingZeros19 = Integer.numberOfLeadingZeros(i19 << 3);
                        iM51226b = ((352 - (iNumberOfLeadingZeros19 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 57:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        iNumberOfLeadingZeros20 = Integer.numberOfLeadingZeros(i19 << 3);
                        iM51226b = ((352 - (iNumberOfLeadingZeros20 * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 58:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        iM51226b = ((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6) + 1;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 59:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        int i35 = i19 << 3;
                        Object object3 = unsafe.getObject(obj, j10);
                        if (object3 instanceof c85) {
                            iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i35) * 9;
                            iMo51690l = ((c85) object3).mo46096o();
                            iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iMo51690l);
                        } else {
                            iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i35) * 9;
                            iMo51690l = ec5.m48658b((String) object3);
                            iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iMo51690l);
                        }
                        iM51226b = ((352 - iNumberOfLeadingZeros8) >>> 6) + ((352 - (iNumberOfLeadingZeros9 * 9)) >>> 6) + iMo51690l;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 60:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        int i36 = i19 << 3;
                        Object object4 = unsafe.getObject(obj, j10);
                        hb5 hb5VarM56471J4 = ua5Var.m56471J(i15);
                        tb5 tb5Var21 = jb5.f50709a;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i36) * 9;
                        iMo51690l = ((k75) object4).mo51690l(hb5VarM56471J4);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iMo51690l);
                        iM51226b = ((352 - iNumberOfLeadingZeros8) >>> 6) + ((352 - (iNumberOfLeadingZeros9 * 9)) >>> 6) + iMo51690l;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 61:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        c85 c85Var2 = (c85) unsafe.getObject(obj, j10);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iMo51690l = c85Var2.mo46096o();
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iMo51690l);
                        iM51226b = ((352 - iNumberOfLeadingZeros8) >>> 6) + ((352 - (iNumberOfLeadingZeros9 * 9)) >>> 6) + iMo51690l;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 62:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        int iM56465p2 = m56465p(obj, j10);
                        iNumberOfLeadingZeros23 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros24 = Integer.numberOfLeadingZeros(iM56465p2);
                        iM51218B = (352 - iNumberOfLeadingZeros23) >>> 6;
                        i14 = 352 - (iNumberOfLeadingZeros24 * 9);
                        i13 = i14 >>> 6;
                        iM51226b = iM51218B + i13;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 63:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        int iM56465p3 = m56465p(obj, j10);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros(iM56465p3);
                        iM51218B = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i14 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i13 = i14 >>> 6;
                        iM51226b = iM51218B + i13;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 64:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        iNumberOfLeadingZeros20 = Integer.numberOfLeadingZeros(i19 << 3);
                        iM51226b = ((352 - (iNumberOfLeadingZeros20 * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 65:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        iNumberOfLeadingZeros19 = Integer.numberOfLeadingZeros(i19 << 3);
                        iM51226b = ((352 - (iNumberOfLeadingZeros19 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 66:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        int iM56465p4 = m56465p(obj, j10);
                        iNumberOfLeadingZeros23 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros24 = Integer.numberOfLeadingZeros((iM56465p4 >> 31) ^ (iM56465p4 + iM56465p4));
                        iM51218B = (352 - iNumberOfLeadingZeros23) >>> 6;
                        i14 = 352 - (iNumberOfLeadingZeros24 * 9);
                        i13 = i14 >>> 6;
                        iM51226b = iM51218B + i13;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 67:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        long jM56466q3 = m56466q(obj, j10);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros((jM56466q3 >> 63) ^ (jM56466q3 + jM56466q3));
                        iM51218B = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i14 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i13 = i14 >>> 6;
                        iM51226b = iM51218B + i13;
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
                case 68:
                    if (ua5Var.m56486v(obj, i19, i15)) {
                        iM51226b = jb5.m51226b(i19, (ra5) unsafe.getObject(obj, j10), ua5Var.m56471J(i15));
                        iNumberOfLeadingZeros25 += iM51226b;
                    }
                    break;
            }
            i15 += 3;
        }
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: b */
    public final void mo50302b(Object obj, byte[] bArr, int i10, int i11, p75 p75Var) throws IOException {
        m56468E(obj, bArr, i10, i11, 0, p75Var);
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: c */
    public final int mo50303c(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i11;
        int iHashCode = 0;
        for (int i12 = 0; i12 < this.f57853a.length; i12 += 3) {
            int iM56480j = m56480j(i12);
            int i13 = (iM56480j >>> 20) & 255;
            if (i13 <= 50 || i13 >= 69) {
                long j10 = iM56480j & ErrorCode.ERR_UNKNOWN;
                int iHashCode2 = 37;
                switch (i13) {
                    case 0:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(ac5.m46178j(obj, j10));
                        byte[] bArr = x95.f59669a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 1:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(ac5.m46176h(obj, j10));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 2:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = ac5.m46172d(obj, j10);
                        byte[] bArr2 = x95.f59669a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 3:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = ac5.m46172d(obj, j10);
                        byte[] bArr3 = x95.f59669a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 4:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ac5.m46170b(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 5:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = ac5.m46172d(obj, j10);
                        byte[] bArr4 = x95.f59669a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 6:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ac5.m46170b(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 7:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = x95.m57778b(ac5.m46174f(obj, j10));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 8:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ((String) ac5.m46180l(obj, j10)).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 9:
                        i11 = iHashCode * 53;
                        Object objM46180l = ac5.m46180l(obj, j10);
                        if (objM46180l != null) {
                            iHashCode2 = objM46180l.hashCode();
                        }
                        iHashCode = i11 + iHashCode2;
                        break;
                    case 10:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ac5.m46180l(obj, j10).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 11:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ac5.m46170b(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 12:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ac5.m46170b(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 13:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ac5.m46170b(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 14:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = ac5.m46172d(obj, j10);
                        byte[] bArr5 = x95.f59669a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 15:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ac5.m46170b(obj, j10);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 16:
                        i10 = iHashCode * 53;
                        jDoubleToLongBits = ac5.m46172d(obj, j10);
                        byte[] bArr6 = x95.f59669a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 17:
                        i11 = iHashCode * 53;
                        Object objM46180l2 = ac5.m46180l(obj, j10);
                        if (objM46180l2 != null) {
                            iHashCode2 = objM46180l2.hashCode();
                        }
                        iHashCode = i11 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ac5.m46180l(obj, j10).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 50:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ac5.m46180l(obj, j10).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i14 = this.f57862j;
        while (true) {
            int[] iArr = this.f57860h;
            if (i14 >= iArr.length) {
                int iHashCode3 = (iHashCode * 53) + ((l95) obj).zzt.hashCode();
                return this.f57858f ? (iHashCode3 * 53) + ((f95) obj).zza.f60156a.hashCode() : iHashCode3;
            }
            int i15 = iArr[i14];
            if (!m56486v(obj, 0, i15)) {
                iHashCode = (iHashCode * 53) + ac5.m46180l(obj, m56480j(i15) & ErrorCode.ERR_UNKNOWN).hashCode();
            }
            i14++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0573 A[LOOP:3: B:172:0x056f->B:174:0x0573, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0585  */
    /* JADX WARN: Code duplicated, block: B:179:0x058d  */
    /* JADX WARN: Code duplicated, block: B:190:0x05a3 A[LOOP:2: B:188:0x059f->B:190:0x05a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:192:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:197:0x055c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x056c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:? A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: d */
    public final void mo50304d(Object obj, j85 j85Var, t85 t85Var) throws Throwable {
        ua5<T> ua5Var;
        Object obj2;
        Throwable th2;
        int i10;
        Object objM56478Q;
        Object objM56478Q2;
        Object obj3;
        ua5<T> ua5Var2;
        int i11;
        t85Var.getClass();
        m56464o(obj);
        tb5 tb5Var = this.f57863k;
        Object objM56919j = null;
        while (true) {
            try {
                int iM51184z = j85Var.m51184z();
                int iM56489y = m56489y(iM51184z);
                if (iM56489y >= 0) {
                    obj3 = obj;
                    ua5Var2 = this;
                    try {
                        int iM56480j = m56480j(iM56489y);
                        switch ((iM56480j >>> 20) & 255) {
                            case 0:
                                obj2 = obj3;
                                ac5.m46179k(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51140C());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 1:
                                obj2 = obj3;
                                ac5.m46177i(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51141D());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 2:
                                obj2 = obj3;
                                ac5.m46173e(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51143F());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 3:
                                obj2 = obj3;
                                ac5.m46173e(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51142E());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 4:
                                obj2 = obj3;
                                ac5.m46171c(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51144G());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 5:
                                obj2 = obj3;
                                ac5.m46173e(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51145H());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 6:
                                obj2 = obj3;
                                ac5.m46171c(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51146I());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 7:
                                obj2 = obj3;
                                ac5.m46175g(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51147J());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 8:
                                obj2 = obj3;
                                m56479S(obj2, iM56480j, j85Var);
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 9:
                                obj2 = obj3;
                                ra5 ra5Var = (ra5) m56474M(obj2, iM56489y);
                                j85Var.m51150M(ra5Var, m56471J(iM56489y), t85Var);
                                m56475N(obj2, iM56489y, ra5Var);
                                obj = obj2;
                                break;
                            case 10:
                                obj2 = obj3;
                                ac5.m46181m(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51152O());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 11:
                                obj2 = obj3;
                                ac5.m46171c(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51153P());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 12:
                                obj2 = obj3;
                                int iM51154Q = j85Var.m51154Q();
                                r95 r95VarM56473L = m56473L(iM56489y);
                                if (r95VarM56473L == null || r95VarM56473L.mo46219a(iM51154Q)) {
                                    ac5.m46171c(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, iM51154Q);
                                    m56485u(obj2, iM56489y);
                                } else {
                                    objM56919j = jb5.m51232h(obj2, iM51184z, iM51154Q, objM56919j, tb5Var);
                                }
                                obj = obj2;
                                break;
                            case 13:
                                obj2 = obj3;
                                ac5.m46171c(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51155R());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 14:
                                obj2 = obj3;
                                ac5.m46173e(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51156S());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 15:
                                obj2 = obj3;
                                ac5.m46171c(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51157T());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 16:
                                obj2 = obj3;
                                ac5.m46173e(obj2, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51158U());
                                m56485u(obj2, iM56489y);
                                obj = obj2;
                                break;
                            case 17:
                                obj2 = obj3;
                                ra5 ra5Var2 = (ra5) m56474M(obj2, iM56489y);
                                j85Var.m51151N(ra5Var2, m56471J(iM56489y), t85Var);
                                m56475N(obj2, iM56489y, ra5Var2);
                                obj = obj2;
                                break;
                            case 18:
                                obj2 = obj3;
                                j85Var.m51159V(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 19:
                                obj2 = obj3;
                                j85Var.m51160W(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 20:
                                obj2 = obj3;
                                j85Var.m51162a(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 21:
                                obj2 = obj3;
                                j85Var.m51161X(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 22:
                                obj2 = obj3;
                                j85Var.m51163b(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 23:
                                obj2 = obj3;
                                j85Var.m51164c(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 24:
                                obj2 = obj3;
                                j85Var.m51165d(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 25:
                                obj2 = obj3;
                                j85Var.m51166e(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 26:
                                obj2 = obj3;
                                if (m56462m(iM56480j)) {
                                    j85Var.m51167f(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN), true);
                                } else {
                                    j85Var.m51167f(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN), false);
                                }
                                obj = obj2;
                                break;
                            case 27:
                                obj2 = obj3;
                                j85Var.m51168g(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN), m56471J(iM56489y), t85Var);
                                obj = obj2;
                                break;
                            case 28:
                                obj2 = obj3;
                                j85Var.m51170i(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 29:
                                obj2 = obj3;
                                j85Var.m51171j(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 30:
                                List listM49667a = ga5.m49667a(obj3, iM56480j & ErrorCode.ERR_UNKNOWN);
                                j85Var.m51172k(listM49667a);
                                objM56919j = jb5.m51231g(obj3, iM51184z, listM49667a, m56473L(iM56489y), objM56919j, tb5Var);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 31:
                                obj2 = obj3;
                                j85Var.m51173l(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 32:
                                obj2 = obj3;
                                j85Var.m51174m(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 33:
                                obj2 = obj3;
                                j85Var.m51175n(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 34:
                                obj2 = obj3;
                                j85Var.m51176o(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 35:
                                obj2 = obj3;
                                j85Var.m51159V(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 36:
                                obj2 = obj3;
                                j85Var.m51160W(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 37:
                                obj2 = obj3;
                                j85Var.m51162a(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 38:
                                obj2 = obj3;
                                j85Var.m51161X(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 39:
                                obj2 = obj3;
                                j85Var.m51163b(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 40:
                                obj2 = obj3;
                                j85Var.m51164c(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 41:
                                obj2 = obj3;
                                j85Var.m51165d(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 42:
                                obj2 = obj3;
                                j85Var.m51166e(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj = obj2;
                                break;
                            case 43:
                                obj2 = obj3;
                                try {
                                    j85Var.m51171j(ga5.m49667a(obj2, iM56480j & ErrorCode.ERR_UNKNOWN));
                                    break;
                                } catch (ba5 unused) {
                                    if (objM56919j == null) {
                                        try {
                                            objM56919j = vb5.m56919j(obj2);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            th2 = th;
                                            ua5Var = ua5Var2;
                                            i10 = ua5Var.f57861i;
                                            objM56478Q = objM56919j;
                                            while (i10 < ua5Var.f57862j) {
                                                tb5 tb5Var2 = tb5Var;
                                                objM56478Q = ua5Var.m56478Q(obj2, ua5Var.f57860h[i10], objM56478Q, tb5Var2, obj2);
                                                i10++;
                                                ua5Var = this;
                                                tb5Var = tb5Var2;
                                            }
                                            if (objM56478Q != null) {
                                                throw th2;
                                            }
                                            ((l95) obj2).zzt = (ub5) objM56478Q;
                                            throw th2;
                                        }
                                    }
                                    try {
                                        if (tb5Var.m56091h(objM56919j, j85Var, 0)) {
                                            objM56478Q2 = objM56919j;
                                            for (i11 = ua5Var2.f57861i; i11 < ua5Var2.f57862j; i11++) {
                                                tb5 tb5Var3 = tb5Var;
                                                objM56478Q2 = ua5Var2.m56478Q(obj2, ua5Var2.f57860h[i11], objM56478Q2, tb5Var3, obj2);
                                                tb5Var = tb5Var3;
                                            }
                                            if (objM56478Q2 != null) {
                                                ((l95) obj2).zzt = (ub5) objM56478Q2;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        ua5Var = ua5Var2;
                                        th2 = th;
                                        i10 = ua5Var.f57861i;
                                        objM56478Q = objM56919j;
                                        while (i10 < ua5Var.f57862j) {
                                            tb5 tb5Var4 = tb5Var;
                                            objM56478Q = ua5Var.m56478Q(obj2, ua5Var.f57860h[i10], objM56478Q, tb5Var4, obj2);
                                            i10++;
                                            ua5Var = this;
                                            tb5Var = tb5Var4;
                                        }
                                        if (objM56478Q != null) {
                                            throw th2;
                                        }
                                        ((l95) obj2).zzt = (ub5) objM56478Q;
                                        throw th2;
                                    }
                                }
                                obj = obj2;
                                break;
                            case 44:
                                try {
                                    List listM49667a2 = ga5.m49667a(obj3, iM56480j & ErrorCode.ERR_UNKNOWN);
                                    j85Var.m51172k(listM49667a2);
                                    try {
                                        objM56919j = jb5.m51231g(obj3, iM51184z, listM49667a2, m56473L(iM56489y), objM56919j, tb5Var);
                                        obj2 = obj3;
                                    } catch (ba5 unused2) {
                                        obj2 = obj3;
                                        if (objM56919j == null) {
                                            objM56919j = vb5.m56919j(obj2);
                                        }
                                        if (tb5Var.m56091h(objM56919j, j85Var, 0)) {
                                            objM56478Q2 = objM56919j;
                                            while (i11 < ua5Var2.f57862j) {
                                                tb5 tb5Var5 = tb5Var;
                                                objM56478Q2 = ua5Var2.m56478Q(obj2, ua5Var2.f57860h[i11], objM56478Q2, tb5Var5, obj2);
                                                tb5Var = tb5Var5;
                                            }
                                            if (objM56478Q2 != null) {
                                                ((l95) obj2).zzt = (ub5) objM56478Q2;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        obj2 = obj3;
                                        th2 = th;
                                        ua5Var = ua5Var2;
                                        i10 = ua5Var.f57861i;
                                        objM56478Q = objM56919j;
                                        while (i10 < ua5Var.f57862j) {
                                            tb5 tb5Var6 = tb5Var;
                                            objM56478Q = ua5Var.m56478Q(obj2, ua5Var.f57860h[i10], objM56478Q, tb5Var6, obj2);
                                            i10++;
                                            ua5Var = this;
                                            tb5Var = tb5Var6;
                                        }
                                        if (objM56478Q != null) {
                                            throw th2;
                                        }
                                        ((l95) obj2).zzt = (ub5) objM56478Q;
                                        throw th2;
                                    }
                                    obj = obj2;
                                } catch (Throwable th6) {
                                    th = th6;
                                    obj2 = obj3;
                                }
                                break;
                            case 45:
                                j85Var.m51173l(ga5.m49667a(obj3, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 46:
                                j85Var.m51174m(ga5.m49667a(obj3, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 47:
                                j85Var.m51175n(ga5.m49667a(obj3, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 48:
                                j85Var.m51176o(ga5.m49667a(obj3, iM56480j & ErrorCode.ERR_UNKNOWN));
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 49:
                                j85Var.m51169h(ga5.m49667a(obj3, iM56480j & ErrorCode.ERR_UNKNOWN), m56471J(iM56489y), t85Var);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 50:
                                Object objM56472K = m56472K(iM56489y);
                                long jM56480j = m56480j(iM56489y) & ErrorCode.ERR_UNKNOWN;
                                Object objM46180l = ac5.m46180l(obj3, jM56480j);
                                if (objM46180l == null) {
                                    objM46180l = ma5.m52754a().m52757c();
                                    ac5.m46181m(obj3, jM56480j, objM46180l);
                                } else if (na5.m53339a(objM46180l)) {
                                    Object objM52757c = ma5.m52754a().m52757c();
                                    na5.m53340b(objM52757c, objM46180l);
                                    ac5.m46181m(obj3, jM56480j, objM52757c);
                                    objM46180l = objM52757c;
                                }
                                j85Var.m51177p((ma5) objM46180l, ((la5) objM56472K).m52228e(), t85Var);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 51:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Double.valueOf(j85Var.m51140C()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 52:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Float.valueOf(j85Var.m51141D()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 53:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Long.valueOf(j85Var.m51143F()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 54:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Long.valueOf(j85Var.m51142E()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 55:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Integer.valueOf(j85Var.m51144G()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 56:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Long.valueOf(j85Var.m51145H()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 57:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Integer.valueOf(j85Var.m51146I()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 58:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Boolean.valueOf(j85Var.m51147J()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 59:
                                m56479S(obj3, iM56480j, j85Var);
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 60:
                                ra5 ra5Var3 = (ra5) m56476O(obj3, iM51184z, iM56489y);
                                j85Var.m51150M(ra5Var3, m56471J(iM56489y), t85Var);
                                m56477P(obj3, iM51184z, iM56489y, ra5Var3);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 61:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, j85Var.m51152O());
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 62:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Integer.valueOf(j85Var.m51153P()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 63:
                                int iM51154Q2 = j85Var.m51154Q();
                                r95 r95VarM56473L2 = m56473L(iM56489y);
                                if (r95VarM56473L2 != null && !r95VarM56473L2.mo46219a(iM51154Q2)) {
                                    objM56919j = jb5.m51232h(obj3, iM51184z, iM51154Q2, objM56919j, tb5Var);
                                    obj = obj3;
                                }
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Integer.valueOf(iM51154Q2));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 64:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Integer.valueOf(j85Var.m51155R()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 65:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Long.valueOf(j85Var.m51156S()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 66:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Integer.valueOf(j85Var.m51157T()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 67:
                                ac5.m46181m(obj3, iM56480j & ErrorCode.ERR_UNKNOWN, Long.valueOf(j85Var.m51158U()));
                                m56488x(obj3, iM51184z, iM56489y);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            case 68:
                                ra5 ra5Var4 = (ra5) m56476O(obj3, iM51184z, iM56489y);
                                j85Var.m51151N(ra5Var4, m56471J(iM56489y), t85Var);
                                m56477P(obj3, iM51184z, iM56489y, ra5Var4);
                                obj2 = obj3;
                                obj = obj2;
                                break;
                            default:
                                if (objM56919j == null) {
                                    try {
                                        try {
                                            objM56919j = vb5.m56919j(obj3);
                                        } catch (Throwable th7) {
                                            th2 = th7;
                                            ua5Var = ua5Var2;
                                            obj2 = obj3;
                                            i10 = ua5Var.f57861i;
                                            objM56478Q = objM56919j;
                                            while (i10 < ua5Var.f57862j) {
                                                tb5 tb5Var7 = tb5Var;
                                                objM56478Q = ua5Var.m56478Q(obj2, ua5Var.f57860h[i10], objM56478Q, tb5Var7, obj2);
                                                i10++;
                                                ua5Var = this;
                                                tb5Var = tb5Var7;
                                            }
                                            if (objM56478Q != null) {
                                                throw th2;
                                            }
                                            ((l95) obj2).zzt = (ub5) objM56478Q;
                                            throw th2;
                                        }
                                    } catch (ba5 unused3) {
                                        obj2 = obj3;
                                        if (objM56919j == null) {
                                            objM56919j = vb5.m56919j(obj2);
                                        }
                                        if (tb5Var.m56091h(objM56919j, j85Var, 0)) {
                                            obj = obj2;
                                        } else {
                                            objM56478Q2 = objM56919j;
                                            while (i11 < ua5Var2.f57862j) {
                                                tb5 tb5Var8 = tb5Var;
                                                objM56478Q2 = ua5Var2.m56478Q(obj2, ua5Var2.f57860h[i11], objM56478Q2, tb5Var8, obj2);
                                                tb5Var = tb5Var8;
                                            }
                                        }
                                        break;
                                    }
                                }
                                if (!tb5Var.m56091h(objM56919j, j85Var, 0)) {
                                    objM56478Q2 = objM56919j;
                                    for (int i12 = ua5Var2.f57861i; i12 < ua5Var2.f57862j; i12++) {
                                        tb5 tb5Var9 = tb5Var;
                                        Object obj4 = obj3;
                                        objM56478Q2 = ua5Var2.m56478Q(obj4, ua5Var2.f57860h[i12], objM56478Q2, tb5Var9, obj3);
                                        obj3 = obj4;
                                        tb5Var = tb5Var9;
                                    }
                                    obj2 = obj3;
                                }
                                obj = obj3;
                                break;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        ua5Var = ua5Var2;
                        obj2 = obj3;
                    }
                } else if (iM51184z == Integer.MAX_VALUE) {
                    objM56478Q2 = objM56919j;
                    for (int i13 = this.f57861i; i13 < this.f57862j; i13++) {
                        tb5 tb5Var10 = tb5Var;
                        objM56478Q2 = m56478Q(obj, this.f57860h[i13], objM56478Q2, tb5Var10, obj);
                        tb5Var = tb5Var10;
                    }
                    obj2 = obj;
                } else {
                    ua5Var = this;
                    try {
                        if ((!ua5Var.f57858f ? null : t85Var.m56049d(ua5Var.f57857e, iM51184z)) != null) {
                            obj3 = obj;
                            ua5Var2 = ua5Var;
                            throw null;
                        }
                        if (objM56919j == null) {
                            try {
                                objM56919j = vb5.m56919j(obj);
                            } catch (Throwable th9) {
                                th2 = th9;
                                obj2 = obj;
                                i10 = ua5Var.f57861i;
                                objM56478Q = objM56919j;
                                while (i10 < ua5Var.f57862j) {
                                    tb5 tb5Var11 = tb5Var;
                                    objM56478Q = ua5Var.m56478Q(obj2, ua5Var.f57860h[i10], objM56478Q, tb5Var11, obj2);
                                    i10++;
                                    ua5Var = this;
                                    tb5Var = tb5Var11;
                                }
                                if (objM56478Q != null) {
                                    throw th2;
                                }
                                ((l95) obj2).zzt = (ub5) objM56478Q;
                                throw th2;
                            }
                        }
                        if (tb5Var.m56091h(objM56919j, j85Var, 0)) {
                            obj3 = obj;
                            obj = obj3;
                        } else {
                            int i14 = ua5Var.f57861i;
                            objM56478Q2 = objM56919j;
                            while (i14 < ua5Var.f57862j) {
                                tb5 tb5Var12 = tb5Var;
                                Object obj5 = obj;
                                objM56478Q2 = ua5Var.m56478Q(obj5, ua5Var.f57860h[i14], objM56478Q2, tb5Var12, obj);
                                tb5Var = tb5Var12;
                                i14++;
                                obj = obj5;
                            }
                            obj3 = obj;
                            obj2 = obj3;
                        }
                    } catch (Throwable th10) {
                        obj3 = obj;
                        th2 = th10;
                        obj2 = obj3;
                        i10 = ua5Var.f57861i;
                        objM56478Q = objM56919j;
                        while (i10 < ua5Var.f57862j) {
                            tb5 tb5Var13 = tb5Var;
                            objM56478Q = ua5Var.m56478Q(obj2, ua5Var.f57860h[i10], objM56478Q, tb5Var13, obj2);
                            i10++;
                            ua5Var = this;
                            tb5Var = tb5Var13;
                        }
                        if (objM56478Q != null) {
                            throw th2;
                        }
                        ((l95) obj2).zzt = (ub5) objM56478Q;
                        throw th2;
                    }
                }
            } catch (Throwable th11) {
                th = th11;
                ua5Var = this;
                obj2 = obj;
            }
        }
        if (objM56478Q2 != null) {
            ((l95) obj2).zzt = (ub5) objM56478Q2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7 A[LOOP:2: B:53:0x00d6->B:58:0x00e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: e */
    public final boolean mo50305e(Object obj) {
        int i10;
        int i11;
        List list;
        hb5 hb5VarM56471J;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i13 < this.f57861i) {
            int i16 = this.f57860h[i13];
            int iM56480j = m56480j(i16);
            int[] iArr = this.f57853a;
            int i17 = iArr[i16 + 2];
            int i18 = i17 & ErrorCode.ERR_UNKNOWN;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i15) {
                if (i18 != 1048575) {
                    i14 = f57852n.getInt(obj, i18);
                }
                i11 = i14;
                i10 = i18;
            } else {
                i10 = i15;
                i11 = i14;
            }
            Object obj2 = obj;
            if ((268435456 & iM56480j) != 0 && !m56483s(obj2, i16, i10, i11, i19)) {
                return false;
            }
            int i20 = (iM56480j >>> 20) & 255;
            if (i20 == 9 || i20 == 17) {
                if (m56483s(obj2, i16, i10, i11, i19) && !m56461R(obj2, iM56480j, m56471J(i16))) {
                    return false;
                }
            } else if (i20 == 27) {
                list = (List) ac5.m46180l(obj2, iM56480j & ErrorCode.ERR_UNKNOWN);
                if (list.isEmpty()) {
                    continue;
                } else {
                    hb5VarM56471J = m56471J(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!hb5VarM56471J.mo50305e(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (i20 == 60 || i20 == 68) {
                if (m56486v(obj2, iArr[i16], i16) && !m56461R(obj2, iM56480j, m56471J(i16))) {
                    return false;
                }
            } else if (i20 == 49) {
                list = (List) ac5.m46180l(obj2, iM56480j & ErrorCode.ERR_UNKNOWN);
                if (list.isEmpty()) {
                    hb5VarM56471J = m56471J(i16);
                    while (i12 < list.size()) {
                        if (!hb5VarM56471J.mo50305e(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i20 != 50) {
                continue;
            } else {
                ma5 ma5Var = (ma5) ac5.m46180l(obj2, iM56480j & ErrorCode.ERR_UNKNOWN);
                if (!ma5Var.isEmpty() && ((la5) m56472K(i16)).m52228e().f51277c.m49184a() == gc5.MESSAGE) {
                    hb5 hb5VarM46160b = null;
                    for (Object obj3 : ma5Var.values()) {
                        if (hb5VarM46160b == null) {
                            hb5VarM46160b = ab5.m46159a().m46160b(((l95) obj3).getClass());
                        }
                        if (!hb5VarM46160b.mo50305e(obj3)) {
                            return false;
                        }
                    }
                }
            }
            i13++;
            obj = obj2;
            i15 = i10;
            i14 = i11;
        }
        return !this.f57858f || ((f95) obj).zza.m58173d();
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: f */
    public final void mo50306f(Object obj, Object obj2) {
        m56464o(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f57853a;
            if (i10 >= iArr.length) {
                jb5.m51230f(this.f57863k, obj, obj2);
                if (this.f57858f) {
                    jb5.m51229e(this.f57864l, obj, obj2);
                    return;
                }
                return;
            }
            int iM56480j = m56480j(i10);
            int i11 = iArr[i10];
            long j10 = 1048575 & iM56480j;
            switch ((iM56480j >>> 20) & 255) {
                case 0:
                    if (m56484t(obj2, i10)) {
                        ac5.m46179k(obj, j10, ac5.m46178j(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 1:
                    if (m56484t(obj2, i10)) {
                        ac5.m46177i(obj, j10, ac5.m46176h(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 2:
                    if (m56484t(obj2, i10)) {
                        ac5.m46173e(obj, j10, ac5.m46172d(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 3:
                    if (m56484t(obj2, i10)) {
                        ac5.m46173e(obj, j10, ac5.m46172d(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 4:
                    if (m56484t(obj2, i10)) {
                        ac5.m46171c(obj, j10, ac5.m46170b(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 5:
                    if (m56484t(obj2, i10)) {
                        ac5.m46173e(obj, j10, ac5.m46172d(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 6:
                    if (m56484t(obj2, i10)) {
                        ac5.m46171c(obj, j10, ac5.m46170b(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 7:
                    if (m56484t(obj2, i10)) {
                        ac5.m46175g(obj, j10, ac5.m46174f(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 8:
                    if (m56484t(obj2, i10)) {
                        ac5.m46181m(obj, j10, ac5.m46180l(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 9:
                    m56469H(obj, obj2, i10);
                    break;
                case 10:
                    if (m56484t(obj2, i10)) {
                        ac5.m46181m(obj, j10, ac5.m46180l(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 11:
                    if (m56484t(obj2, i10)) {
                        ac5.m46171c(obj, j10, ac5.m46170b(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 12:
                    if (m56484t(obj2, i10)) {
                        ac5.m46171c(obj, j10, ac5.m46170b(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 13:
                    if (m56484t(obj2, i10)) {
                        ac5.m46171c(obj, j10, ac5.m46170b(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 14:
                    if (m56484t(obj2, i10)) {
                        ac5.m46173e(obj, j10, ac5.m46172d(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 15:
                    if (m56484t(obj2, i10)) {
                        ac5.m46171c(obj, j10, ac5.m46170b(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 16:
                    if (m56484t(obj2, i10)) {
                        ac5.m46173e(obj, j10, ac5.m46172d(obj2, j10));
                        m56485u(obj, i10);
                    }
                    break;
                case 17:
                    m56469H(obj, obj2, i10);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    w95 w95VarMo46118d = (w95) ac5.m46180l(obj, j10);
                    w95 w95Var = (w95) ac5.m46180l(obj2, j10);
                    int size = w95VarMo46118d.size();
                    int size2 = w95Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!w95VarMo46118d.mo53306k()) {
                            w95VarMo46118d = w95VarMo46118d.mo46118d(size2 + size);
                        }
                        w95VarMo46118d.addAll(w95Var);
                    }
                    if (size > 0) {
                        w95Var = w95VarMo46118d;
                    }
                    ac5.m46181m(obj, j10, w95Var);
                    break;
                case 50:
                    tb5 tb5Var = jb5.f50709a;
                    ac5.m46181m(obj, j10, na5.m53340b(ac5.m46180l(obj, j10), ac5.m46180l(obj2, j10)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m56486v(obj2, i11, i10)) {
                        ac5.m46181m(obj, j10, ac5.m46180l(obj2, j10));
                        m56488x(obj, i11, i10);
                    }
                    break;
                case 60:
                    m56470I(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m56486v(obj2, i11, i10)) {
                        ac5.m46181m(obj, j10, ac5.m46180l(obj2, j10));
                        m56488x(obj, i11, i10);
                    }
                    break;
                case 68:
                    m56470I(obj, obj2, i10);
                    break;
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: g */
    public final void mo50307g(Object obj) {
        if (m56463n(obj)) {
            if (obj instanceof l95) {
                l95 l95Var = (l95) obj;
                l95Var.m52204R();
                l95Var.m52194H();
                l95Var.m52211q();
            }
            int[] iArr = this.f57853a;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iM56480j = m56480j(i10);
                int i11 = 1048575 & iM56480j;
                int i12 = (iM56480j >>> 20) & 255;
                long j10 = i11;
                if (i12 != 9) {
                    if (i12 != 60 && i12 != 68) {
                        switch (i12) {
                            case 17:
                                if (m56484t(obj, i10)) {
                                    m56471J(i10).mo50307g(f57852n.getObject(obj, j10));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((w95) ac5.m46180l(obj, j10)).mo53307p();
                                break;
                            case 50:
                                Unsafe unsafe = f57852n;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((ma5) object).m52758d();
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (m56486v(obj, iArr[i10], i10)) {
                        m56471J(i10).mo50307g(f57852n.getObject(obj, j10));
                    }
                } else if (m56484t(obj, i10)) {
                    m56471J(i10).mo50307g(f57852n.getObject(obj, j10));
                }
            }
            ((l95) obj).zzt.m56501d();
            if (this.f57858f) {
                ((f95) obj).zza.m58171b();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: h */
    public final void mo50308h(Object obj, p85 p85Var) throws IOException {
        Map.Entry entry;
        Iterator it;
        boolean z10;
        int i10;
        int i11;
        int i12;
        ua5<T> ua5Var = this;
        if (ua5Var.f57858f) {
            y85 y85Var = ((f95) obj).zza;
            if (y85Var.f60156a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itM58172c = y85Var.m58172c();
                entry = (Map.Entry) itM58172c.next();
                it = itM58172c;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = ua5Var.f57853a;
        Unsafe unsafe = f57852n;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < iArr.length) {
            int iM56480j = ua5Var.m56480j(i14);
            int i16 = iArr[i14];
            int i17 = (iM56480j >>> 20) & 255;
            if (i17 <= 17) {
                int i18 = iArr[i14 + 2];
                z10 = true;
                int i19 = i18 & ErrorCode.ERR_UNKNOWN;
                if (i19 != i13) {
                    i15 = i19 == 1048575 ? 0 : unsafe.getInt(obj, i19);
                    i13 = i19;
                }
                i10 = i13;
                i11 = i15;
                i12 = 1 << (i18 >>> 20);
            } else {
                z10 = true;
                i10 = i13;
                i11 = i15;
                i12 = 0;
            }
            while (entry != null && ((g95) entry.getKey()).f48232a <= i16) {
                ua5Var.f57864l.mo56438a(p85Var, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j10 = iM56480j & ErrorCode.ERR_UNKNOWN;
            switch (i17) {
                case 0:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54175s(i16, ac5.m46178j(obj, j10));
                    }
                    break;
                case 1:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54174r(i16, ac5.m46176h(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 2:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54172p(i16, unsafe.getLong(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 3:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54177u(i16, unsafe.getLong(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 4:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54178v(i16, unsafe.getInt(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 5:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54179w(i16, unsafe.getLong(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 6:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54180x(i16, unsafe.getInt(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 7:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54181y(i16, ac5.m46174f(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 8:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        m56457C(i16, unsafe.getObject(obj, j10), p85Var);
                    }
                    ua5Var = this;
                    break;
                case 9:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54149E(i16, unsafe.getObject(obj, j10), ua5Var.m56471J(i14));
                    }
                    break;
                case 10:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54145A(i16, (c85) unsafe.getObject(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 11:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54146B(i16, unsafe.getInt(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 12:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54176t(i16, unsafe.getInt(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 13:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54171o(i16, unsafe.getInt(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 14:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54173q(i16, unsafe.getLong(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 15:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54147C(i16, unsafe.getInt(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 16:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54148D(i16, unsafe.getLong(obj, j10));
                    }
                    ua5Var = this;
                    break;
                case 17:
                    if (ua5Var.m56483s(obj, i14, i10, i11, i12)) {
                        p85Var.m54150F(i16, unsafe.getObject(obj, j10), ua5Var.m56471J(i14));
                    }
                    break;
                case 18:
                    jb5.m51233i(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 19:
                    jb5.m51234j(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 20:
                    jb5.m51235k(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 21:
                    jb5.m51236l(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 22:
                    jb5.m51240p(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 23:
                    jb5.m51238n(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 24:
                    jb5.m51243s(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 25:
                    jb5.m51246v(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 26:
                    jb5.m51247w(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var);
                    break;
                case 27:
                    jb5.m51249y(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, ua5Var.m56471J(i14));
                    break;
                case 28:
                    jb5.m51248x(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var);
                    break;
                case 29:
                    jb5.m51241q(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 30:
                    jb5.m51245u(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 31:
                    jb5.m51244t(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 32:
                    jb5.m51239o(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 33:
                    jb5.m51242r(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 34:
                    jb5.m51237m(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, false);
                    break;
                case 35:
                    jb5.m51233i(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 36:
                    jb5.m51234j(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 37:
                    jb5.m51235k(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 38:
                    jb5.m51236l(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 39:
                    jb5.m51240p(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 40:
                    jb5.m51238n(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 41:
                    jb5.m51243s(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 42:
                    jb5.m51246v(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 43:
                    jb5.m51241q(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 44:
                    jb5.m51245u(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 45:
                    jb5.m51244t(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 46:
                    jb5.m51239o(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 47:
                    jb5.m51242r(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 48:
                    jb5.m51237m(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, z10);
                    break;
                case 49:
                    jb5.m51250z(iArr[i14], (List) unsafe.getObject(obj, j10), p85Var, ua5Var.m56471J(i14));
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j10);
                    if (object != null) {
                        p85Var.m54170m(i16, ((la5) ua5Var.m56472K(i14)).m52228e(), (ma5) object);
                    }
                    break;
                case 51:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54175s(i16, ((Double) ac5.m46180l(obj, j10)).doubleValue());
                    }
                    break;
                case 52:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54174r(i16, ((Float) ac5.m46180l(obj, j10)).floatValue());
                    }
                    break;
                case 53:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54172p(i16, m56466q(obj, j10));
                    }
                    break;
                case 54:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54177u(i16, m56466q(obj, j10));
                    }
                    break;
                case 55:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54178v(i16, m56465p(obj, j10));
                    }
                    break;
                case 56:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54179w(i16, m56466q(obj, j10));
                    }
                    break;
                case 57:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54180x(i16, m56465p(obj, j10));
                    }
                    break;
                case 58:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54181y(i16, ((Boolean) ac5.m46180l(obj, j10)).booleanValue());
                    }
                    break;
                case 59:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        m56457C(i16, unsafe.getObject(obj, j10), p85Var);
                    }
                    break;
                case 60:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54149E(i16, unsafe.getObject(obj, j10), ua5Var.m56471J(i14));
                    }
                    break;
                case 61:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54145A(i16, (c85) unsafe.getObject(obj, j10));
                    }
                    break;
                case 62:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54146B(i16, m56465p(obj, j10));
                    }
                    break;
                case 63:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54176t(i16, m56465p(obj, j10));
                    }
                    break;
                case 64:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54171o(i16, m56465p(obj, j10));
                    }
                    break;
                case 65:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54173q(i16, m56466q(obj, j10));
                    }
                    break;
                case 66:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54147C(i16, m56465p(obj, j10));
                    }
                    break;
                case 67:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54148D(i16, m56466q(obj, j10));
                    }
                    break;
                case 68:
                    if (ua5Var.m56486v(obj, i16, i14)) {
                        p85Var.m54150F(i16, unsafe.getObject(obj, j10), ua5Var.m56471J(i14));
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i15 = i11;
            i13 = i10;
            entry = entry;
        }
        while (entry != null) {
            ua5Var.f57864l.mo56438a(p85Var, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((l95) obj).zzt.m56504g(p85Var);
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: i */
    public final boolean mo50309i(Object obj, Object obj2) {
        boolean zM51228d;
        for (int i10 = 0; i10 < this.f57853a.length; i10 += 3) {
            int iM56480j = m56480j(i10);
            int i11 = (iM56480j >>> 20) & 255;
            if (i11 <= 50 || i11 >= 69) {
                long j10 = iM56480j & ErrorCode.ERR_UNKNOWN;
                switch (i11) {
                    case 0:
                        if (!m56482r(obj, obj2, i10) || Double.doubleToLongBits(ac5.m46178j(obj, j10)) != Double.doubleToLongBits(ac5.m46178j(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 1:
                        if (!m56482r(obj, obj2, i10) || Float.floatToIntBits(ac5.m46176h(obj, j10)) != Float.floatToIntBits(ac5.m46176h(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 2:
                        if (!m56482r(obj, obj2, i10) || ac5.m46172d(obj, j10) != ac5.m46172d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 3:
                        if (!m56482r(obj, obj2, i10) || ac5.m46172d(obj, j10) != ac5.m46172d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 4:
                        if (!m56482r(obj, obj2, i10) || ac5.m46170b(obj, j10) != ac5.m46170b(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 5:
                        if (!m56482r(obj, obj2, i10) || ac5.m46172d(obj, j10) != ac5.m46172d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 6:
                        if (!m56482r(obj, obj2, i10) || ac5.m46170b(obj, j10) != ac5.m46170b(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 7:
                        if (!m56482r(obj, obj2, i10) || ac5.m46174f(obj, j10) != ac5.m46174f(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 8:
                        if (!m56482r(obj, obj2, i10) || !jb5.m51228d(ac5.m46180l(obj, j10), ac5.m46180l(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 9:
                        if (!m56482r(obj, obj2, i10) || !jb5.m51228d(ac5.m46180l(obj, j10), ac5.m46180l(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 10:
                        if (!m56482r(obj, obj2, i10) || !jb5.m51228d(ac5.m46180l(obj, j10), ac5.m46180l(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 11:
                        if (!m56482r(obj, obj2, i10) || ac5.m46170b(obj, j10) != ac5.m46170b(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 12:
                        if (!m56482r(obj, obj2, i10) || ac5.m46170b(obj, j10) != ac5.m46170b(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 13:
                        if (!m56482r(obj, obj2, i10) || ac5.m46170b(obj, j10) != ac5.m46170b(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 14:
                        if (!m56482r(obj, obj2, i10) || ac5.m46172d(obj, j10) != ac5.m46172d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 15:
                        if (!m56482r(obj, obj2, i10) || ac5.m46170b(obj, j10) != ac5.m46170b(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 16:
                        if (!m56482r(obj, obj2, i10) || ac5.m46172d(obj, j10) != ac5.m46172d(obj2, j10)) {
                            return false;
                        }
                        continue;
                        break;
                    case 17:
                        if (!m56482r(obj, obj2, i10) || !jb5.m51228d(ac5.m46180l(obj, j10), ac5.m46180l(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zM51228d = jb5.m51228d(ac5.m46180l(obj, j10), ac5.m46180l(obj2, j10));
                        break;
                    case 50:
                        zM51228d = jb5.m51228d(ac5.m46180l(obj, j10), ac5.m46180l(obj2, j10));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        if (!m56487w(obj, obj2, i10) || !jb5.m51228d(ac5.m46180l(obj, j10), ac5.m46180l(obj2, j10))) {
                            return false;
                        }
                        continue;
                        break;
                    default:
                        continue;
                }
                if (!zM51228d) {
                    return false;
                }
            }
        }
        int i12 = this.f57862j;
        while (true) {
            int[] iArr = this.f57860h;
            if (i12 >= iArr.length) {
                if (!((l95) obj).zzt.equals(((l95) obj2).zzt)) {
                    return false;
                }
                if (this.f57858f) {
                    return ((f95) obj).zza.equals(((f95) obj2).zza);
                }
                return true;
            }
            int i13 = iArr[i12];
            if (!m56487w(obj, obj2, i13)) {
                return false;
            }
            if (!m56486v(obj, 0, i13)) {
                long jM56480j = m56480j(i13) & ErrorCode.ERR_UNKNOWN;
                if (!jb5.m51228d(ac5.m46180l(obj, jM56480j), ac5.m46180l(obj2, jM56480j))) {
                    return false;
                }
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m56480j(int i10) {
        return this.f57853a[i10 + 1];
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: k */
    public final Object mo50310k() {
        return ((l95) this.f57857e).m52198L();
    }

    /* JADX INFO: renamed from: l */
    public final int m56481l(int i10) {
        return this.f57853a[i10 + 2];
    }

    /* JADX INFO: renamed from: r */
    public final boolean m56482r(Object obj, Object obj2, int i10) {
        return m56484t(obj, i10) == m56484t(obj2, i10);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m56483s(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m56484t(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m56484t(Object obj, int i10) {
        int iM56481l = m56481l(i10);
        long j10 = iM56481l & ErrorCode.ERR_UNKNOWN;
        if (j10 != 1048575) {
            return (ac5.m46170b(obj, j10) & (1 << (iM56481l >>> 20))) != 0;
        }
        int iM56480j = m56480j(i10);
        long j11 = iM56480j & ErrorCode.ERR_UNKNOWN;
        switch ((iM56480j >>> 20) & 255) {
            case 0:
                return Double.doubleToRawLongBits(ac5.m46178j(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(ac5.m46176h(obj, j11)) != 0;
            case 2:
                return ac5.m46172d(obj, j11) != 0;
            case 3:
                return ac5.m46172d(obj, j11) != 0;
            case 4:
                return ac5.m46170b(obj, j11) != 0;
            case 5:
                return ac5.m46172d(obj, j11) != 0;
            case 6:
                return ac5.m46170b(obj, j11) != 0;
            case 7:
                return ac5.m46174f(obj, j11);
            case 8:
                Object objM46180l = ac5.m46180l(obj, j11);
                if (objM46180l instanceof String) {
                    return !((String) objM46180l).isEmpty();
                }
                if (objM46180l instanceof c85) {
                    return !c85.f45180b.equals(objM46180l);
                }
                return m56467A();
            case 9:
                return ac5.m46180l(obj, j11) != null;
            case 10:
                return !c85.f45180b.equals(ac5.m46180l(obj, j11));
            case 11:
                return ac5.m46170b(obj, j11) != 0;
            case 12:
                return ac5.m46170b(obj, j11) != 0;
            case 13:
                return ac5.m46170b(obj, j11) != 0;
            case 14:
                return ac5.m46172d(obj, j11) != 0;
            case 15:
                return ac5.m46170b(obj, j11) != 0;
            case 16:
                return ac5.m46172d(obj, j11) != 0;
            case 17:
                return ac5.m46180l(obj, j11) != null;
            default:
                return m56467A();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m56485u(Object obj, int i10) {
        int iM56481l = m56481l(i10);
        long j10 = 1048575 & iM56481l;
        if (j10 == 1048575) {
            return;
        }
        ac5.m46171c(obj, j10, (1 << (iM56481l >>> 20)) | ac5.m46170b(obj, j10));
    }

    /* JADX INFO: renamed from: v */
    public final boolean m56486v(Object obj, int i10, int i11) {
        return ac5.m46170b(obj, (long) (m56481l(i11) & ErrorCode.ERR_UNKNOWN)) == i10;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m56487w(Object obj, Object obj2, int i10) {
        long jM56481l = m56481l(i10) & ErrorCode.ERR_UNKNOWN;
        return ac5.m46170b(obj, jM56481l) == ac5.m46170b(obj2, jM56481l);
    }

    /* JADX INFO: renamed from: x */
    public final void m56488x(Object obj, int i10, int i11) {
        ac5.m46171c(obj, m56481l(i11) & ErrorCode.ERR_UNKNOWN, i10);
    }

    /* JADX INFO: renamed from: y */
    public final int m56489y(int i10) {
        if (i10 < this.f57855c || i10 > this.f57856d) {
            return -1;
        }
        return m56490z(i10, 0);
    }

    /* JADX INFO: renamed from: z */
    public final int m56490z(int i10, int i11) {
        int[] iArr = this.f57853a;
        int length = (iArr.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }
}
