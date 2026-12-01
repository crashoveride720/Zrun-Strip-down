package com.google.android.gms.internal.consent_sdk;

import com.jieli.jl_bt_ota.constant.ErrorCode;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p490n6.C16412h0;
import p614rp.C18246q0;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.fh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9855fh<T> implements InterfaceC10015nh<T> {

    /* JADX INFO: renamed from: i */
    public static final int[] f61766i = new int[0];

    /* JADX INFO: renamed from: j */
    public static final Unsafe f61767j = C9936ji.m59152l();

    /* JADX INFO: renamed from: a */
    public final int[] f61768a;

    /* JADX INFO: renamed from: b */
    public final Object[] f61769b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9792ch f61770c;

    /* JADX INFO: renamed from: d */
    public final boolean f61771d;

    /* JADX INFO: renamed from: e */
    public final int[] f61772e;

    /* JADX INFO: renamed from: f */
    public final int f61773f;

    /* JADX INFO: renamed from: g */
    public final AbstractC9793ci f61774g;

    /* JADX INFO: renamed from: h */
    public final AbstractC10013nf f61775h;

    public C9855fh(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC9792ch interfaceC9792ch, boolean z10, int[] iArr2, int i12, int i13, C9896hh c9896hh, C10034og c10034og, AbstractC9793ci abstractC9793ci, AbstractC10013nf abstractC10013nf, C10214xg c10214xg) {
        this.f61768a = iArr;
        this.f61769b = objArr;
        boolean z11 = false;
        if (abstractC10013nf != null && (interfaceC9792ch instanceof AbstractC10193wf)) {
            z11 = true;
        }
        this.f61771d = z11;
        this.f61772e = iArr2;
        this.f61773f = i12;
        this.f61774g = abstractC9793ci;
        this.f61775h = abstractC10013nf;
        this.f61770c = interfaceC9792ch;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m59005h(Object obj, int i10, InterfaceC10015nh interfaceC10015nh) {
        return interfaceC10015nh.mo59026g(C9936ji.m59151k(obj, i10 & ErrorCode.ERR_UNKNOWN));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m59006i(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC10233yf) {
            return ((AbstractC10233yf) obj).m59481f();
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m59007k(Object obj, long j10) {
        return ((Boolean) C9936ji.m59151k(obj, j10)).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    public static final void m59008l(int i10, Object obj, InterfaceC10056pi interfaceC10056pi) throws IOException {
        if (obj instanceof String) {
            interfaceC10056pi.mo59077f(i10, (String) obj);
        } else {
            interfaceC10056pi.mo59097z(i10, (AbstractC10192we) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    /* JADX INFO: renamed from: m */
    public static C9855fh m59009m(Class cls, InterfaceC10254zg interfaceC10254zg, C9896hh c9896hh, C10034og c10034og, AbstractC9793ci abstractC9793ci, AbstractC10013nf abstractC10013nf, C10214xg c10214xg) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        char cCharAt;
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
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        char c10;
        int iObjectFieldOffset2;
        int i28;
        int i29;
        int i30;
        Field fieldM59015w;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field fieldM59015w2;
        int i36;
        Object obj2;
        Field fieldM59015w3;
        int i37;
        char cCharAt10;
        int i38;
        char cCharAt11;
        int i39;
        char cCharAt12;
        int i40;
        char cCharAt13;
        if (!(interfaceC10254zg instanceof C9975lh)) {
            throw null;
        }
        C9975lh c9975lh = (C9975lh) interfaceC10254zg;
        String strM59188a = c9975lh.m59188a();
        int length = strM59188a.length();
        char c11 = 55296;
        if (strM59188a.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i10 = i41 + 1;
                if (strM59188a.charAt(i41) < 55296) {
                    break;
                }
                i41 = i10;
            }
        } else {
            i10 = 1;
        }
        int i42 = i10 + 1;
        int iCharAt2 = strM59188a.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i43 = iCharAt2 & 8191;
            int i44 = 13;
            while (true) {
                i40 = i42 + 1;
                cCharAt13 = strM59188a.charAt(i42);
                if (cCharAt13 < 55296) {
                    break;
                }
                i43 |= (cCharAt13 & 8191) << i44;
                i44 += 13;
                i42 = i40;
            }
            iCharAt2 = i43 | (cCharAt13 << i44);
            i42 = i40;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i15 = 0;
            iCharAt = 0;
            i11 = 0;
            i13 = 0;
            i14 = 0;
            iArr = f61766i;
            i16 = 0;
        } else {
            int i45 = i42 + 1;
            int iCharAt3 = strM59188a.charAt(i42);
            if (iCharAt3 >= 55296) {
                int i46 = iCharAt3 & 8191;
                int i47 = 13;
                while (true) {
                    i24 = i45 + 1;
                    cCharAt8 = strM59188a.charAt(i45);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt8 & 8191) << i47;
                    i47 += 13;
                    i45 = i24;
                }
                iCharAt3 = i46 | (cCharAt8 << i47);
                i45 = i24;
            }
            int i48 = i45 + 1;
            int iCharAt4 = strM59188a.charAt(i45);
            if (iCharAt4 >= 55296) {
                int i49 = iCharAt4 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    cCharAt7 = strM59188a.charAt(i48);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                iCharAt4 = i49 | (cCharAt7 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int iCharAt5 = strM59188a.charAt(i48);
            if (iCharAt5 >= 55296) {
                int i52 = iCharAt5 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    cCharAt6 = strM59188a.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                iCharAt5 = i52 | (cCharAt6 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            int iCharAt6 = strM59188a.charAt(i51);
            if (iCharAt6 >= 55296) {
                int i55 = iCharAt6 & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    cCharAt5 = strM59188a.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                iCharAt6 = i55 | (cCharAt5 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            iCharAt = strM59188a.charAt(i54);
            if (iCharAt >= 55296) {
                int i58 = iCharAt & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    cCharAt4 = strM59188a.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                iCharAt = i58 | (cCharAt4 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            int iCharAt7 = strM59188a.charAt(i57);
            if (iCharAt7 >= 55296) {
                int i61 = iCharAt7 & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    cCharAt3 = strM59188a.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                iCharAt7 = i61 | (cCharAt3 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            int iCharAt8 = strM59188a.charAt(i60);
            if (iCharAt8 >= 55296) {
                int i64 = iCharAt8 & 8191;
                int i65 = 13;
                while (true) {
                    i18 = i63 + 1;
                    cCharAt2 = strM59188a.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i18;
                }
                iCharAt8 = i64 | (cCharAt2 << i65);
                i63 = i18;
            }
            int i66 = i63 + 1;
            int iCharAt9 = strM59188a.charAt(i63);
            if (iCharAt9 >= 55296) {
                int i67 = iCharAt9 & 8191;
                int i68 = 13;
                while (true) {
                    i17 = i66 + 1;
                    cCharAt = strM59188a.charAt(i66);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i67 |= (cCharAt & 8191) << i68;
                    i68 += 13;
                    i66 = i17;
                }
                iCharAt9 = i67 | (cCharAt << i68);
                i66 = i17;
            }
            int i69 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i70 = iCharAt7;
            i11 = iCharAt5;
            i12 = i70;
            i13 = iCharAt6;
            i14 = iCharAt9;
            i15 = i69;
            iArr = iArr2;
            i16 = iCharAt3;
            i42 = i66;
        }
        Unsafe unsafe = f61767j;
        Object[] objArrM59189b = c9975lh.m59189b();
        Class<?> cls2 = c9975lh.mo59190k().getClass();
        int i71 = i14 + i12;
        int i72 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i72];
        int i73 = i14;
        int i74 = i71;
        int i75 = 0;
        int i76 = 0;
        while (i42 < length) {
            int i77 = i42 + 1;
            int iCharAt10 = strM59188a.charAt(i42);
            if (iCharAt10 >= c11) {
                int i78 = iCharAt10 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i39 = i79 + 1;
                    cCharAt12 = strM59188a.charAt(i79);
                    if (cCharAt12 < c11) {
                        break;
                    }
                    i78 |= (cCharAt12 & 8191) << i80;
                    i80 += 13;
                    i79 = i39;
                }
                iCharAt10 = i78 | (cCharAt12 << i80);
                i25 = i39;
            } else {
                i25 = i77;
            }
            int i81 = i25 + 1;
            int iCharAt11 = strM59188a.charAt(i25);
            if (iCharAt11 >= c11) {
                int i82 = iCharAt11 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i38 = i83 + 1;
                    cCharAt11 = strM59188a.charAt(i83);
                    if (cCharAt11 < c11) {
                        break;
                    }
                    i82 |= (cCharAt11 & 8191) << i84;
                    i84 += 13;
                    i83 = i38;
                }
                iCharAt11 = i82 | (cCharAt11 << i84);
                i26 = i38;
            } else {
                i26 = i81;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i75] = i76;
                i75++;
            }
            int i85 = iCharAt11 & 255;
            C9975lh c9975lh2 = c9975lh;
            int i86 = iCharAt11 & 2048;
            if (i85 >= 51) {
                int i87 = i26 + 1;
                int iCharAt12 = strM59188a.charAt(i26);
                char c12 = 55296;
                if (iCharAt12 >= 55296) {
                    int i88 = iCharAt12 & 8191;
                    int i89 = i87;
                    int i90 = 13;
                    while (true) {
                        i37 = i89 + 1;
                        cCharAt10 = strM59188a.charAt(i89);
                        if (cCharAt10 < c12) {
                            break;
                        }
                        i88 |= (cCharAt10 & 8191) << i90;
                        i90 += 13;
                        i89 = i37;
                        c12 = 55296;
                    }
                    iCharAt12 = i88 | (cCharAt10 << i90);
                    i32 = i37;
                } else {
                    i32 = i87;
                }
                int i91 = i32;
                int i92 = i85 - 51;
                if (i92 == 9 || i92 == 17) {
                    i33 = i15 + 1;
                    int i93 = i76 / 3;
                    objArr[i93 + i93 + 1] = objArrM59189b[i15];
                } else {
                    if (i92 != 12) {
                        i34 = i86;
                    } else if (c9975lh2.zzc() == 1 || i86 != 0) {
                        i33 = i15 + 1;
                        int i94 = i76 / 3;
                        objArr[i94 + i94 + 1] = objArrM59189b[i15];
                    } else {
                        i34 = 0;
                    }
                    i35 = iCharAt12 + iCharAt12;
                    obj = objArrM59189b[i35];
                    int i95 = i34;
                    if (obj instanceof Field) {
                        fieldM59015w2 = (Field) obj;
                    } else {
                        fieldM59015w2 = m59015w(cls2, (String) obj);
                        objArrM59189b[i35] = fieldM59015w2;
                    }
                    int i96 = i16;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM59015w2);
                    i36 = i35 + 1;
                    obj2 = objArrM59189b[i36];
                    i27 = i96;
                    if (obj2 instanceof Field) {
                        fieldM59015w3 = (Field) obj2;
                    } else {
                        fieldM59015w3 = m59015w(cls2, (String) obj2);
                        objArrM59189b[i36] = fieldM59015w3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM59015w3);
                    strM59188a = strM59188a;
                    i29 = i95;
                    i26 = i91;
                    i28 = 0;
                    c10 = 55296;
                }
                i15 = i33;
                i34 = i86;
                i35 = iCharAt12 + iCharAt12;
                obj = objArrM59189b[i35];
                int i97 = i34;
                if (obj instanceof Field) {
                    fieldM59015w2 = (Field) obj;
                } else {
                    fieldM59015w2 = m59015w(cls2, (String) obj);
                    objArrM59189b[i35] = fieldM59015w2;
                }
                int i98 = i16;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM59015w2);
                i36 = i35 + 1;
                obj2 = objArrM59189b[i36];
                i27 = i98;
                if (obj2 instanceof Field) {
                    fieldM59015w3 = (Field) obj2;
                } else {
                    fieldM59015w3 = m59015w(cls2, (String) obj2);
                    objArrM59189b[i36] = fieldM59015w3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM59015w3);
                strM59188a = strM59188a;
                i29 = i97;
                i26 = i91;
                i28 = 0;
                c10 = 55296;
            } else {
                i27 = i16;
                int i99 = i15 + 1;
                Field fieldM59015w4 = m59015w(cls2, (String) objArrM59189b[i15]);
                if (i85 == 9 || i85 == 17) {
                    int i100 = i76 / 3;
                    objArr[i100 + i100 + 1] = fieldM59015w4.getType();
                } else {
                    if (i85 != 27) {
                        if (i85 == 49) {
                            i15 += 2;
                            i31 = 1;
                        } else if (i85 == 12 || i85 == 30 || i85 == 44) {
                            if (c9975lh2.zzc() == 1 || i86 != 0) {
                                i15 += 2;
                                int i101 = i76 / 3;
                                objArr[i101 + i101 + 1] = objArrM59189b[i99];
                            } else {
                                i15 = i99;
                                i86 = 0;
                            }
                        } else if (i85 == 50) {
                            int i102 = i15 + 2;
                            int i103 = i73 + 1;
                            iArr[i73] = i76;
                            int i104 = i76 / 3;
                            int i105 = i104 + i104;
                            objArr[i105] = objArrM59189b[i99];
                            if (i86 != 0) {
                                objArr[i105 + 1] = objArrM59189b[i102];
                                i15 += 3;
                                i73 = i103;
                            } else {
                                i15 = i102;
                                i73 = i103;
                                i86 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM59015w4);
                        if ((iCharAt11 & 4096) != 0 || i85 > 17) {
                            c10 = 55296;
                            iObjectFieldOffset2 = 1048575;
                            i28 = 0;
                        } else {
                            int i106 = i26 + 1;
                            int iCharAt13 = strM59188a.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i107 = iCharAt13 & 8191;
                                int i108 = 13;
                                while (true) {
                                    i30 = i106 + 1;
                                    cCharAt9 = strM59188a.charAt(i106);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i107 |= (cCharAt9 & 8191) << i108;
                                    i108 += 13;
                                    i106 = i30;
                                }
                                iCharAt13 = i107 | (cCharAt9 << i108);
                            } else {
                                i30 = i106;
                            }
                            int i109 = i27 + i27 + (iCharAt13 / 32);
                            Object obj3 = objArrM59189b[i109];
                            if (obj3 instanceof Field) {
                                fieldM59015w = (Field) obj3;
                            } else {
                                fieldM59015w = m59015w(cls2, (String) obj3);
                                objArrM59189b[i109] = fieldM59015w;
                            }
                            int i110 = iCharAt13;
                            int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM59015w);
                            i28 = i110 % 32;
                            i26 = i30;
                            c10 = 55296;
                            iObjectFieldOffset2 = iObjectFieldOffset3;
                        }
                        if (i85 >= 18 && i85 <= 49) {
                            iArr[i74] = iObjectFieldOffset;
                            i74++;
                        }
                        i29 = i86;
                    } else {
                        i31 = 1;
                        i15 += 2;
                    }
                    int i111 = i76 / 3;
                    objArr[i111 + i111 + i31] = objArrM59189b[i99];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM59015w4);
                    if ((iCharAt11 & 4096) != 0) {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    } else {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    }
                    if (i85 >= 18) {
                        iArr[i74] = iObjectFieldOffset;
                        i74++;
                    }
                    i29 = i86;
                }
                i15 = i99;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM59015w4);
                if ((iCharAt11 & 4096) != 0) {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                } else {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                }
                if (i85 >= 18) {
                    iArr[i74] = iObjectFieldOffset;
                    i74++;
                }
                i29 = i86;
            }
            int i112 = i76 + 1;
            iArr3[i76] = iCharAt10;
            int i113 = i76 + 2;
            iArr3[i112] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i29 != 0 ? Integer.MIN_VALUE : 0) | (i85 << 20) | iObjectFieldOffset;
            i76 += 3;
            iArr3[i113] = (i28 << 20) | iObjectFieldOffset2;
            i42 = i26;
            strM59188a = strM59188a;
            c11 = c10;
            c9975lh = c9975lh2;
            length = length;
            i16 = i27;
        }
        return new C9855fh(iArr3, objArr, i11, i13, c9975lh.mo59190k(), false, iArr, i14, i71, c9896hh, c10034og, abstractC9793ci, abstractC10013nf, c10214xg);
    }

    /* JADX INFO: renamed from: n */
    public static double m59010n(Object obj, long j10) {
        return ((Double) C9936ji.m59151k(obj, j10)).doubleValue();
    }

    /* JADX INFO: renamed from: o */
    public static float m59011o(Object obj, long j10) {
        return ((Float) C9936ji.m59151k(obj, j10)).floatValue();
    }

    /* JADX INFO: renamed from: p */
    public static int m59012p(Object obj, long j10) {
        return ((Integer) C9936ji.m59151k(obj, j10)).intValue();
    }

    /* JADX INFO: renamed from: r */
    public static int m59013r(int i10) {
        return (i10 >>> 20) & 255;
    }

    /* JADX INFO: renamed from: t */
    public static long m59014t(Object obj, long j10) {
        return ((Long) C9936ji.m59151k(obj, j10)).longValue();
    }

    /* JADX INFO: renamed from: w */
    public static Field m59015w(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m59016A(Object obj, int i10, int i11) {
        C9936ji.m59162v(obj, m59028q(i11) & ErrorCode.ERR_UNKNOWN, i10);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m59017B(Object obj, Object obj2, int i10) {
        return m59018C(obj, i10) == m59018C(obj2, i10);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m59018C(Object obj, int i10) {
        int iM59028q = m59028q(i10);
        long j10 = iM59028q & ErrorCode.ERR_UNKNOWN;
        if (j10 != 1048575) {
            return (C9936ji.m59148h(obj, j10) & (1 << (iM59028q >>> 20))) != 0;
        }
        int iM59029s = m59029s(i10);
        long j11 = iM59029s & ErrorCode.ERR_UNKNOWN;
        switch (m59013r(iM59029s)) {
            case 0:
                return Double.doubleToRawLongBits(C9936ji.m59146f(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(C9936ji.m59147g(obj, j11)) != 0;
            case 2:
                return C9936ji.m59149i(obj, j11) != 0;
            case 3:
                return C9936ji.m59149i(obj, j11) != 0;
            case 4:
                return C9936ji.m59148h(obj, j11) != 0;
            case 5:
                return C9936ji.m59149i(obj, j11) != 0;
            case 6:
                return C9936ji.m59148h(obj, j11) != 0;
            case 7:
                return C9936ji.m59137B(obj, j11);
            case 8:
                Object objM59151k = C9936ji.m59151k(obj, j11);
                if (objM59151k instanceof String) {
                    return !((String) objM59151k).isEmpty();
                }
                if (objM59151k instanceof AbstractC10192we) {
                    return !AbstractC10192we.f62167b.equals(objM59151k);
                }
                C18246q0.m88765a();
                return false;
            case 9:
                return C9936ji.m59151k(obj, j11) != null;
            case 10:
                return !AbstractC10192we.f62167b.equals(C9936ji.m59151k(obj, j11));
            case 11:
                return C9936ji.m59148h(obj, j11) != 0;
            case 12:
                return C9936ji.m59148h(obj, j11) != 0;
            case 13:
                return C9936ji.m59148h(obj, j11) != 0;
            case 14:
                return C9936ji.m59149i(obj, j11) != 0;
            case 15:
                return C9936ji.m59148h(obj, j11) != 0;
            case 16:
                return C9936ji.m59149i(obj, j11) != 0;
            case 17:
                return C9936ji.m59151k(obj, j11) != null;
            default:
                C18246q0.m88765a();
                return false;
        }
    }

    /* JADX INFO: renamed from: D */
    public final boolean m59019D(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m59018C(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x038e  */
    /* JADX WARN: Code duplicated, block: B:84:0x01df  */
    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: a */
    public final int mo59020a(Object obj) {
        int i10;
        int iM59001d;
        int iM59001d2;
        int iM59002e;
        int iM59001d3;
        int iM59001d4;
        int iM59001d5;
        int iMo59323h;
        int iM59001d6;
        int iM59271n;
        int iM59270m;
        int size;
        int iM59275r;
        int iM59001d7;
        int iM59001d8;
        int iMo59175c;
        int iM59001d9;
        int iM59001d10;
        int iM59002e2;
        int iM59268k;
        int iM59001d11;
        int iM59001d12;
        int iM59263f;
        int iM59001d13;
        int iM59001d14;
        int iM59001d15;
        int iMo59323h2;
        int iM59001d16;
        C9855fh<T> c9855fh = this;
        Unsafe unsafe = f61767j;
        int i11 = 0;
        int i12 = 0;
        int iM59001d17 = 0;
        int i13 = 1048575;
        while (true) {
            int[] iArr = c9855fh.f61768a;
            if (i11 >= iArr.length) {
                int iM58962a = iM59001d17 + ((AbstractC10233yf) obj).zzc.m58962a();
                if (!c9855fh.f61771d) {
                    return iM58962a;
                }
                C10175vh c10175vh = ((AbstractC10193wf) obj).zzb.f62044a;
                int iM59415c = c10175vh.m59415c();
                int iM59327c = 0;
                for (int i14 = 0; i14 < iM59415c; i14++) {
                    Map.Entry entryM59418i = c10175vh.m59418i(i14);
                    iM59327c += C10093rf.m59327c((InterfaceC10073qf) ((C10095rh) entryM59418i).m59340a(), entryM59418i.getValue());
                }
                for (Map.Entry entry : c10175vh.m59416d()) {
                    iM59327c += C10093rf.m59327c((InterfaceC10073qf) entry.getKey(), entry.getValue());
                }
                return iM58962a + iM59327c;
            }
            int iM59029s = c9855fh.m59029s(i11);
            int iM59013r = m59013r(iM59029s);
            int i15 = iArr[i11];
            int i16 = iArr[i11 + 2];
            int i17 = i16 & ErrorCode.ERR_UNKNOWN;
            if (iM59013r <= 17) {
                if (i17 != i13) {
                    i12 = i17 == 1048575 ? 0 : unsafe.getInt(obj, i17);
                    i13 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            int i18 = iM59029s & ErrorCode.ERR_UNKNOWN;
            if (iM59013r >= EnumC10113sf.f62066K.m59346k()) {
                EnumC10113sf.f62079X.m59346k();
            }
            long j10 = i18;
            switch (iM59013r) {
                case 0:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        iM59001d17 += AbstractC9853ff.m59001d(i15 << 3) + 8;
                    }
                    break;
                case 1:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        iM59001d = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d4 = iM59001d + 4;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 2:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        iM59001d2 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e = AbstractC9853ff.m59002e(j11);
                        iM59001d4 = iM59001d2 + iM59002e;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 3:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        long j12 = unsafe.getLong(obj, j10);
                        iM59001d2 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e = AbstractC9853ff.m59002e(j12);
                        iM59001d4 = iM59001d2 + iM59002e;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 4:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        long j13 = unsafe.getInt(obj, j10);
                        iM59001d2 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e = AbstractC9853ff.m59002e(j13);
                        iM59001d4 = iM59001d2 + iM59002e;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 5:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        iM59001d3 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d4 = iM59001d3 + 8;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 6:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        iM59001d = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d4 = iM59001d + 4;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 7:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        iM59001d4 = AbstractC9853ff.m59001d(i15 << 3) + 1;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 8:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        int i19 = i15 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof AbstractC10192we) {
                            iM59001d5 = AbstractC9853ff.m59001d(i19);
                            iMo59323h = ((AbstractC10192we) object).mo59323h();
                            iM59001d6 = AbstractC9853ff.m59001d(iMo59323h);
                            iM59001d4 = iM59001d5 + iM59001d6 + iMo59323h;
                            iM59001d17 += iM59001d4;
                        } else {
                            iM59001d2 = AbstractC9853ff.m59001d(i19);
                            iM59002e = AbstractC9853ff.m59000c((String) object);
                            iM59001d4 = iM59001d2 + iM59002e;
                            iM59001d17 += iM59001d4;
                        }
                    }
                    c9855fh = this;
                    break;
                case 9:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        iM59271n = C10055ph.m59271n(i15, unsafe.getObject(obj, j10), c9855fh.m59030u(i11));
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 10:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        AbstractC10192we abstractC10192we = (AbstractC10192we) unsafe.getObject(obj, j10);
                        iM59001d5 = AbstractC9853ff.m59001d(i15 << 3);
                        iMo59323h = abstractC10192we.mo59323h();
                        iM59001d6 = AbstractC9853ff.m59001d(iMo59323h);
                        iM59001d4 = iM59001d5 + iM59001d6 + iMo59323h;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 11:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        int i20 = unsafe.getInt(obj, j10);
                        iM59001d2 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e = AbstractC9853ff.m59001d(i20);
                        iM59001d4 = iM59001d2 + iM59002e;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 12:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        long j14 = unsafe.getInt(obj, j10);
                        iM59001d2 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e = AbstractC9853ff.m59002e(j14);
                        iM59001d4 = iM59001d2 + iM59002e;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 13:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        iM59001d = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d4 = iM59001d + 4;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 14:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        iM59001d3 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d4 = iM59001d3 + 8;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 15:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        int i21 = unsafe.getInt(obj, j10);
                        iM59001d2 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e = AbstractC9853ff.m59001d((i21 >> 31) ^ (i21 + i21));
                        iM59001d4 = iM59001d2 + iM59002e;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 16:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        long j15 = unsafe.getLong(obj, j10);
                        iM59001d2 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e = AbstractC9853ff.m59002e((j15 >> 63) ^ (j15 + j15));
                        iM59001d4 = iM59001d2 + iM59002e;
                        iM59001d17 += iM59001d4;
                    }
                    c9855fh = this;
                    break;
                case 17:
                    if (c9855fh.m59019D(obj, i11, i13, i12, i10)) {
                        iM59271n = C10055ph.m59263f(i15, (InterfaceC9792ch) unsafe.getObject(obj, j10), c9855fh.m59030u(i11));
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 18:
                    iM59271n = C10055ph.m59267j(i15, (List) unsafe.getObject(obj, j10), false);
                    iM59001d17 += iM59271n;
                    break;
                case 19:
                    iM59271n = C10055ph.m59265h(i15, (List) unsafe.getObject(obj, j10), false);
                    iM59001d17 += iM59271n;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci = C10055ph.f62020a;
                    if (list.size() == 0) {
                        iM59270m = 0;
                    } else {
                        iM59270m = C10055ph.m59270m(list) + (list.size() * AbstractC9853ff.m59001d(i15 << 3));
                    }
                    iM59001d17 += iM59270m;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci2 = C10055ph.f62020a;
                    size = list2.size();
                    if (size == 0) {
                        iM59271n = 0;
                    } else {
                        iM59275r = C10055ph.m59275r(list2);
                        iM59001d7 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = size * iM59001d7;
                        iM59271n = iM59275r + iM59002e2;
                    }
                    iM59001d17 += iM59271n;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci3 = C10055ph.f62020a;
                    size = list3.size();
                    if (size == 0) {
                        iM59271n = 0;
                    } else {
                        iM59275r = C10055ph.m59269l(list3);
                        iM59001d7 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = size * iM59001d7;
                        iM59271n = iM59275r + iM59002e2;
                    }
                    iM59001d17 += iM59271n;
                    break;
                case 23:
                    iM59271n = C10055ph.m59267j(i15, (List) unsafe.getObject(obj, j10), false);
                    iM59001d17 += iM59271n;
                    break;
                case 24:
                    iM59271n = C10055ph.m59265h(i15, (List) unsafe.getObject(obj, j10), false);
                    iM59001d17 += iM59271n;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci4 = C10055ph.f62020a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM59271n = 0;
                    } else {
                        iM59271n = size2 * (AbstractC9853ff.m59001d(i15 << 3) + 1);
                    }
                    iM59001d17 += iM59271n;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci5 = C10055ph.f62020a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iM59270m = 0;
                    } else {
                        iM59270m = AbstractC9853ff.m59001d(i15 << 3) * size3;
                        if (list5 instanceof InterfaceC10014ng) {
                            InterfaceC10014ng interfaceC10014ng = (InterfaceC10014ng) list5;
                            for (int i22 = 0; i22 < size3; i22++) {
                                Object objM59222k = interfaceC10014ng.m59222k();
                                if (objM59222k instanceof AbstractC10192we) {
                                    int iMo59323h3 = ((AbstractC10192we) objM59222k).mo59323h();
                                    iM59270m += AbstractC9853ff.m59001d(iMo59323h3) + iMo59323h3;
                                } else {
                                    iM59270m += AbstractC9853ff.m59000c((String) objM59222k);
                                }
                            }
                        } else {
                            for (int i23 = 0; i23 < size3; i23++) {
                                Object obj2 = list5.get(i23);
                                if (obj2 instanceof AbstractC10192we) {
                                    int iMo59323h4 = ((AbstractC10192we) obj2).mo59323h();
                                    iM59270m += AbstractC9853ff.m59001d(iMo59323h4) + iMo59323h4;
                                } else {
                                    iM59270m += AbstractC9853ff.m59000c((String) obj2);
                                }
                            }
                        }
                    }
                    iM59001d17 += iM59270m;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j10);
                    InterfaceC10015nh interfaceC10015nhM59030u = c9855fh.m59030u(i11);
                    AbstractC9793ci abstractC9793ci6 = C10055ph.f62020a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iM59001d8 = 0;
                    } else {
                        iM59001d8 = AbstractC9853ff.m59001d(i15 << 3) * size4;
                        for (int i24 = 0; i24 < size4; i24++) {
                            Object obj3 = list6.get(i24);
                            if (obj3 instanceof C9994mg) {
                                iMo59175c = ((C9994mg) obj3).m59199a();
                                iM59001d9 = AbstractC9853ff.m59001d(iMo59175c);
                            } else {
                                iMo59175c = ((AbstractC9952ke) obj3).mo59175c(interfaceC10015nhM59030u);
                                iM59001d9 = AbstractC9853ff.m59001d(iMo59175c);
                            }
                            iM59001d8 += iM59001d9 + iMo59175c;
                        }
                    }
                    iM59001d17 += iM59001d8;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci7 = C10055ph.f62020a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iM59001d10 = 0;
                    } else {
                        iM59001d10 = size5 * AbstractC9853ff.m59001d(i15 << 3);
                        for (int i25 = 0; i25 < list7.size(); i25++) {
                            int iMo59323h5 = ((AbstractC10192we) list7.get(i25)).mo59323h();
                            iM59001d10 += AbstractC9853ff.m59001d(iMo59323h5) + iMo59323h5;
                        }
                    }
                    iM59001d17 += iM59001d10;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci8 = C10055ph.f62020a;
                    size = list8.size();
                    if (size == 0) {
                        iM59271n = 0;
                    } else {
                        iM59275r = C10055ph.m59274q(list8);
                        iM59001d7 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = size * iM59001d7;
                        iM59271n = iM59275r + iM59002e2;
                    }
                    iM59001d17 += iM59271n;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci9 = C10055ph.f62020a;
                    size = list9.size();
                    if (size == 0) {
                        iM59271n = 0;
                    } else {
                        iM59275r = C10055ph.m59264g(list9);
                        iM59001d7 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = size * iM59001d7;
                        iM59271n = iM59275r + iM59002e2;
                    }
                    iM59001d17 += iM59271n;
                    break;
                case 31:
                    iM59271n = C10055ph.m59265h(i15, (List) unsafe.getObject(obj, j10), false);
                    iM59001d17 += iM59271n;
                    break;
                case 32:
                    iM59271n = C10055ph.m59267j(i15, (List) unsafe.getObject(obj, j10), false);
                    iM59001d17 += iM59271n;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci10 = C10055ph.f62020a;
                    size = list10.size();
                    if (size == 0) {
                        iM59271n = 0;
                    } else {
                        iM59275r = C10055ph.m59272o(list10);
                        iM59001d7 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = size * iM59001d7;
                        iM59271n = iM59275r + iM59002e2;
                    }
                    iM59001d17 += iM59271n;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci11 = C10055ph.f62020a;
                    size = list11.size();
                    if (size == 0) {
                        iM59271n = 0;
                    } else {
                        iM59275r = C10055ph.m59273p(list11);
                        iM59001d7 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = size * iM59001d7;
                        iM59271n = iM59275r + iM59002e2;
                    }
                    iM59001d17 += iM59271n;
                    break;
                case 35:
                    iM59268k = C10055ph.m59268k((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 36:
                    iM59268k = C10055ph.m59266i((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 37:
                    iM59268k = C10055ph.m59270m((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 38:
                    iM59268k = C10055ph.m59275r((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 39:
                    iM59268k = C10055ph.m59269l((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 40:
                    iM59268k = C10055ph.m59268k((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 41:
                    iM59268k = C10055ph.m59266i((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci12 = C10055ph.f62020a;
                    iM59268k = list12.size();
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 43:
                    iM59268k = C10055ph.m59274q((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 44:
                    iM59268k = C10055ph.m59264g((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 45:
                    iM59268k = C10055ph.m59266i((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 46:
                    iM59268k = C10055ph.m59268k((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 47:
                    iM59268k = C10055ph.m59272o((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 48:
                    iM59268k = C10055ph.m59273p((List) unsafe.getObject(obj, j10));
                    if (iM59268k > 0) {
                        iM59001d11 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59001d12 = AbstractC9853ff.m59001d(iM59268k);
                        iM59001d10 = iM59001d11 + iM59001d12 + iM59268k;
                        iM59001d17 += iM59001d10;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    InterfaceC10015nh interfaceC10015nhM59030u2 = c9855fh.m59030u(i11);
                    AbstractC9793ci abstractC9793ci13 = C10055ph.f62020a;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iM59263f = 0;
                    } else {
                        iM59263f = 0;
                        for (int i26 = 0; i26 < size6; i26++) {
                            iM59263f += C10055ph.m59263f(i15, (InterfaceC9792ch) list13.get(i26), interfaceC10015nhM59030u2);
                        }
                    }
                    iM59001d17 += iM59263f;
                    break;
                case 50:
                    C10194wg c10194wg = (C10194wg) unsafe.getObject(obj, j10);
                    C10174vg c10174vg = (C10174vg) c9855fh.m59031v(i11);
                    if (c10194wg.isEmpty()) {
                        iM59270m = 0;
                    } else {
                        iM59270m = 0;
                        for (Map.Entry entry2 : c10194wg.entrySet()) {
                            iM59270m += c10174vg.m59408a(i15, entry2.getKey(), entry2.getValue());
                        }
                    }
                    iM59001d17 += iM59270m;
                    break;
                case 51:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        iM59001d13 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59271n = iM59001d13 + 8;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 52:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        iM59001d14 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59271n = iM59001d14 + 4;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 53:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        long jM59014t = m59014t(obj, j10);
                        iM59275r = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = AbstractC9853ff.m59002e(jM59014t);
                        iM59271n = iM59275r + iM59002e2;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 54:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        long jM59014t2 = m59014t(obj, j10);
                        iM59275r = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = AbstractC9853ff.m59002e(jM59014t2);
                        iM59271n = iM59275r + iM59002e2;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 55:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        long jM59012p = m59012p(obj, j10);
                        iM59275r = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = AbstractC9853ff.m59002e(jM59012p);
                        iM59271n = iM59275r + iM59002e2;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 56:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        iM59001d13 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59271n = iM59001d13 + 8;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 57:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        iM59001d14 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59271n = iM59001d14 + 4;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 58:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        iM59271n = AbstractC9853ff.m59001d(i15 << 3) + 1;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 59:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        int i27 = i15 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        if (object2 instanceof AbstractC10192we) {
                            iM59001d15 = AbstractC9853ff.m59001d(i27);
                            iMo59323h2 = ((AbstractC10192we) object2).mo59323h();
                            iM59001d16 = AbstractC9853ff.m59001d(iMo59323h2);
                            iM59271n = iM59001d15 + iM59001d16 + iMo59323h2;
                            iM59001d17 += iM59271n;
                        } else {
                            iM59275r = AbstractC9853ff.m59001d(i27);
                            iM59002e2 = AbstractC9853ff.m59000c((String) object2);
                            iM59271n = iM59275r + iM59002e2;
                            iM59001d17 += iM59271n;
                        }
                    }
                    break;
                case 60:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        iM59271n = C10055ph.m59271n(i15, unsafe.getObject(obj, j10), c9855fh.m59030u(i11));
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 61:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        AbstractC10192we abstractC10192we2 = (AbstractC10192we) unsafe.getObject(obj, j10);
                        iM59001d15 = AbstractC9853ff.m59001d(i15 << 3);
                        iMo59323h2 = abstractC10192we2.mo59323h();
                        iM59001d16 = AbstractC9853ff.m59001d(iMo59323h2);
                        iM59271n = iM59001d15 + iM59001d16 + iMo59323h2;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 62:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        int iM59012p = m59012p(obj, j10);
                        iM59275r = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = AbstractC9853ff.m59001d(iM59012p);
                        iM59271n = iM59275r + iM59002e2;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 63:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        long jM59012p2 = m59012p(obj, j10);
                        iM59275r = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = AbstractC9853ff.m59002e(jM59012p2);
                        iM59271n = iM59275r + iM59002e2;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 64:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        iM59001d14 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59271n = iM59001d14 + 4;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 65:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        iM59001d13 = AbstractC9853ff.m59001d(i15 << 3);
                        iM59271n = iM59001d13 + 8;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 66:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        int iM59012p2 = m59012p(obj, j10);
                        iM59275r = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = AbstractC9853ff.m59001d((iM59012p2 >> 31) ^ (iM59012p2 + iM59012p2));
                        iM59271n = iM59275r + iM59002e2;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 67:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        long jM59014t3 = m59014t(obj, j10);
                        iM59275r = AbstractC9853ff.m59001d(i15 << 3);
                        iM59002e2 = AbstractC9853ff.m59002e((jM59014t3 >> 63) ^ (jM59014t3 + jM59014t3));
                        iM59271n = iM59275r + iM59002e2;
                        iM59001d17 += iM59271n;
                    }
                    break;
                case 68:
                    if (c9855fh.m59027j(obj, i15, i11)) {
                        iM59271n = C10055ph.m59263f(i15, (InterfaceC9792ch) unsafe.getObject(obj, j10), c9855fh.m59030u(i11));
                        iM59001d17 += iM59271n;
                    }
                    break;
            }
            i11 += 3;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: b */
    public final int mo59021b(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i11;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f61768a;
            if (i12 >= iArr.length) {
                int iHashCode = (i13 * 53) + ((AbstractC10233yf) obj).zzc.hashCode();
                return this.f61771d ? (iHashCode * 53) + ((AbstractC10193wf) obj).zzb.f62044a.hashCode() : iHashCode;
            }
            int iM59029s = m59029s(i12);
            int i14 = 1048575 & iM59029s;
            int iM59013r = m59013r(iM59029s);
            int i15 = iArr[i12];
            long j10 = i14;
            int iHashCode2 = 37;
            switch (iM59013r) {
                case 0:
                    i10 = i13 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(C9936ji.m59146f(obj, j10));
                    Charset charset = C9833eg.f61743a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 1:
                    i10 = i13 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C9936ji.m59147g(obj, j10));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 2:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C9936ji.m59149i(obj, j10);
                    Charset charset2 = C9833eg.f61743a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 3:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C9936ji.m59149i(obj, j10);
                    Charset charset3 = C9833eg.f61743a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 4:
                    i10 = i13 * 53;
                    iFloatToIntBits = C9936ji.m59148h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 5:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C9936ji.m59149i(obj, j10);
                    Charset charset4 = C9833eg.f61743a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 6:
                    i10 = i13 * 53;
                    iFloatToIntBits = C9936ji.m59148h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 7:
                    i10 = i13 * 53;
                    iFloatToIntBits = C9833eg.m58987a(C9936ji.m59137B(obj, j10));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 8:
                    i10 = i13 * 53;
                    iFloatToIntBits = ((String) C9936ji.m59151k(obj, j10)).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 9:
                    i11 = i13 * 53;
                    Object objM59151k = C9936ji.m59151k(obj, j10);
                    if (objM59151k != null) {
                        iHashCode2 = objM59151k.hashCode();
                    }
                    i13 = i11 + iHashCode2;
                    break;
                case 10:
                    i10 = i13 * 53;
                    iFloatToIntBits = C9936ji.m59151k(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 11:
                    i10 = i13 * 53;
                    iFloatToIntBits = C9936ji.m59148h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 12:
                    i10 = i13 * 53;
                    iFloatToIntBits = C9936ji.m59148h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 13:
                    i10 = i13 * 53;
                    iFloatToIntBits = C9936ji.m59148h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 14:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C9936ji.m59149i(obj, j10);
                    Charset charset5 = C9833eg.f61743a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 15:
                    i10 = i13 * 53;
                    iFloatToIntBits = C9936ji.m59148h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 16:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C9936ji.m59149i(obj, j10);
                    Charset charset6 = C9833eg.f61743a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 17:
                    i11 = i13 * 53;
                    Object objM59151k2 = C9936ji.m59151k(obj, j10);
                    if (objM59151k2 != null) {
                        iHashCode2 = objM59151k2.hashCode();
                    }
                    i13 = i11 + iHashCode2;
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
                    i10 = i13 * 53;
                    iFloatToIntBits = C9936ji.m59151k(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 50:
                    i10 = i13 * 53;
                    iFloatToIntBits = C9936ji.m59151k(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 51:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(m59010n(obj, j10));
                        Charset charset7 = C9833eg.f61743a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = Float.floatToIntBits(m59011o(obj, j10));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m59014t(obj, j10);
                        Charset charset8 = C9833eg.f61743a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m59014t(obj, j10);
                        Charset charset9 = C9833eg.f61743a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m59012p(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m59014t(obj, j10);
                        Charset charset10 = C9833eg.f61743a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m59012p(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C9833eg.m58987a(m59007k(obj, j10));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = ((String) C9936ji.m59151k(obj, j10)).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C9936ji.m59151k(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C9936ji.m59151k(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m59012p(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m59012p(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m59012p(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m59014t(obj, j10);
                        Charset charset11 = C9833eg.f61743a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = m59012p(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = m59014t(obj, j10);
                        Charset charset12 = C9833eg.f61743a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (m59027j(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C9936ji.m59151k(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
            }
            i12 += 3;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: c */
    public final void mo59022c(Object obj, Object obj2) {
        if (!m59006i(obj)) {
            C16412h0.m82600a("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f61768a;
            if (i10 >= iArr.length) {
                C10055ph.m59278u(this.f61774g, obj, obj2);
                if (this.f61771d) {
                    C10055ph.m59277t(this.f61775h, obj, obj2);
                    return;
                }
                return;
            }
            int iM59029s = m59029s(i10);
            int i11 = 1048575 & iM59029s;
            int iM59013r = m59013r(iM59029s);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iM59013r) {
                case 0:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59160t(obj, j10, C9936ji.m59146f(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 1:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59161u(obj, j10, C9936ji.m59147g(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 2:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59163w(obj, j10, C9936ji.m59149i(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 3:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59163w(obj, j10, C9936ji.m59149i(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 4:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59162v(obj, j10, C9936ji.m59148h(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 5:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59163w(obj, j10, C9936ji.m59149i(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 6:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59162v(obj, j10, C9936ji.m59148h(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 7:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59158r(obj, j10, C9936ji.m59137B(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 8:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59164x(obj, j10, C9936ji.m59151k(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 9:
                    m59032x(obj, obj2, i10);
                    break;
                case 10:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59164x(obj, j10, C9936ji.m59151k(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 11:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59162v(obj, j10, C9936ji.m59148h(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 12:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59162v(obj, j10, C9936ji.m59148h(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 13:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59162v(obj, j10, C9936ji.m59148h(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 14:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59163w(obj, j10, C9936ji.m59149i(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 15:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59162v(obj, j10, C9936ji.m59148h(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 16:
                    if (m59018C(obj2, i10)) {
                        C9936ji.m59163w(obj, j10, C9936ji.m59149i(obj2, j10));
                        m59034z(obj, i10);
                    }
                    break;
                case 17:
                    m59032x(obj, obj2, i10);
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
                    InterfaceC9812dg interfaceC9812dgMo58956T0 = (InterfaceC9812dg) C9936ji.m59151k(obj, j10);
                    InterfaceC9812dg interfaceC9812dg = (InterfaceC9812dg) C9936ji.m59151k(obj2, j10);
                    int size = interfaceC9812dgMo58956T0.size();
                    int size2 = interfaceC9812dg.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC9812dgMo58956T0.zzc()) {
                            interfaceC9812dgMo58956T0 = interfaceC9812dgMo58956T0.mo58956T0(size2 + size);
                        }
                        interfaceC9812dgMo58956T0.addAll(interfaceC9812dg);
                    }
                    if (size > 0) {
                        interfaceC9812dg = interfaceC9812dgMo58956T0;
                    }
                    C9936ji.m59164x(obj, j10, interfaceC9812dg);
                    break;
                case 50:
                    AbstractC9793ci abstractC9793ci = C10055ph.f62020a;
                    C10194wg c10194wgM59442b = (C10194wg) C9936ji.m59151k(obj, j10);
                    C10194wg c10194wg = (C10194wg) C9936ji.m59151k(obj2, j10);
                    if (!c10194wg.isEmpty()) {
                        if (!c10194wgM59442b.m59445f()) {
                            c10194wgM59442b = c10194wgM59442b.m59442b();
                        }
                        c10194wgM59442b.m59444d(c10194wg);
                    }
                    C9936ji.m59164x(obj, j10, c10194wgM59442b);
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
                    if (m59027j(obj2, i12, i10)) {
                        C9936ji.m59164x(obj, j10, C9936ji.m59151k(obj2, j10));
                        m59016A(obj, i12, i10);
                    }
                    break;
                case 60:
                    m59033y(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m59027j(obj2, i12, i10)) {
                        C9936ji.m59164x(obj, j10, C9936ji.m59151k(obj2, j10));
                        m59016A(obj, i12, i10);
                    }
                    break;
                case 68:
                    m59033y(obj, obj2, i10);
                    break;
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: d */
    public final void mo59023d(Object obj) {
        if (m59006i(obj)) {
            if (obj instanceof AbstractC10233yf) {
                AbstractC10233yf abstractC10233yf = (AbstractC10233yf) obj;
                abstractC10233yf.m59480d(Integer.MAX_VALUE);
                abstractC10233yf.zza = 0;
                abstractC10233yf.m59487t();
            }
            int[] iArr = this.f61768a;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iM59029s = m59029s(i10);
                int i11 = 1048575 & iM59029s;
                int iM59013r = m59013r(iM59029s);
                long j10 = i11;
                if (iM59013r != 9) {
                    if (iM59013r != 60 && iM59013r != 68) {
                        switch (iM59013r) {
                            case 17:
                                if (m59018C(obj, i10)) {
                                    m59030u(i10).mo59023d(f61767j.getObject(obj, j10));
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
                                ((InterfaceC9812dg) C9936ji.m59151k(obj, j10)).mo58957p();
                                break;
                            case 50:
                                Unsafe unsafe = f61767j;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((C10194wg) object).m59443c();
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (m59027j(obj, iArr[i10], i10)) {
                        m59030u(i10).mo59023d(f61767j.getObject(obj, j10));
                    }
                } else if (m59018C(obj, i10)) {
                    m59030u(i10).mo59023d(f61767j.getObject(obj, j10));
                }
            }
            this.f61774g.mo58941a(obj);
            if (this.f61771d) {
                this.f61775h.mo59221a(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: e */
    public final boolean mo59024e(Object obj, Object obj2) {
        boolean zM59262e;
        for (int i10 = 0; i10 < this.f61768a.length; i10 += 3) {
            int iM59029s = m59029s(i10);
            long j10 = iM59029s & ErrorCode.ERR_UNKNOWN;
            switch (m59013r(iM59029s)) {
                case 0:
                    if (!m59017B(obj, obj2, i10) || Double.doubleToLongBits(C9936ji.m59146f(obj, j10)) != Double.doubleToLongBits(C9936ji.m59146f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!m59017B(obj, obj2, i10) || Float.floatToIntBits(C9936ji.m59147g(obj, j10)) != Float.floatToIntBits(C9936ji.m59147g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59149i(obj, j10) != C9936ji.m59149i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59149i(obj, j10) != C9936ji.m59149i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59148h(obj, j10) != C9936ji.m59148h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59149i(obj, j10) != C9936ji.m59149i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59148h(obj, j10) != C9936ji.m59148h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59137B(obj, j10) != C9936ji.m59137B(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!m59017B(obj, obj2, i10) || !C10055ph.m59262e(C9936ji.m59151k(obj, j10), C9936ji.m59151k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!m59017B(obj, obj2, i10) || !C10055ph.m59262e(C9936ji.m59151k(obj, j10), C9936ji.m59151k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!m59017B(obj, obj2, i10) || !C10055ph.m59262e(C9936ji.m59151k(obj, j10), C9936ji.m59151k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59148h(obj, j10) != C9936ji.m59148h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59148h(obj, j10) != C9936ji.m59148h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59148h(obj, j10) != C9936ji.m59148h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59149i(obj, j10) != C9936ji.m59149i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59148h(obj, j10) != C9936ji.m59148h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!m59017B(obj, obj2, i10) || C9936ji.m59149i(obj, j10) != C9936ji.m59149i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!m59017B(obj, obj2, i10) || !C10055ph.m59262e(C9936ji.m59151k(obj, j10), C9936ji.m59151k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zM59262e = C10055ph.m59262e(C9936ji.m59151k(obj, j10), C9936ji.m59151k(obj2, j10));
                    break;
                case 50:
                    zM59262e = C10055ph.m59262e(C9936ji.m59151k(obj, j10), C9936ji.m59151k(obj2, j10));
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
                    long jM59028q = m59028q(i10) & ErrorCode.ERR_UNKNOWN;
                    if (C9936ji.m59148h(obj, jM59028q) != C9936ji.m59148h(obj2, jM59028q) || !C10055ph.m59262e(C9936ji.m59151k(obj, j10), C9936ji.m59151k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zM59262e) {
                return false;
            }
        }
        if (!((AbstractC10233yf) obj).zzc.equals(((AbstractC10233yf) obj2).zzc)) {
            return false;
        }
        if (this.f61771d) {
            return ((AbstractC10193wf) obj).zzb.equals(((AbstractC10193wf) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: f */
    public final void mo59025f(Object obj, InterfaceC10056pi interfaceC10056pi) throws IOException {
        Map.Entry entry;
        int i10;
        C9855fh<T> c9855fh = this;
        if (c9855fh.f61771d) {
            C10093rf c10093rf = ((AbstractC10193wf) obj).zzb;
            if (c10093rf.f62044a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) c10093rf.m59335f().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = c9855fh.f61768a;
        Unsafe unsafe = f61767j;
        int i11 = ErrorCode.ERR_UNKNOWN;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < iArr.length) {
            int iM59029s = c9855fh.m59029s(i13);
            int iM59013r = m59013r(iM59029s);
            int i15 = iArr[i13];
            if (iM59013r <= 17) {
                int i16 = iArr[i13 + 2];
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j10 = iM59029s & i11;
            switch (iM59013r) {
                case 0:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59082k(i15, C9936ji.m59146f(obj, j10));
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 1:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59065D(i15, C9936ji.m59147g(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 2:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59075d(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 3:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59070I(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 4:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59080i(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 5:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59069H(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 6:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59072a(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 7:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59076e(i15, C9936ji.m59137B(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 8:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        m59008l(i15, unsafe.getObject(obj, j10), interfaceC10056pi);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 9:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59071J(i15, unsafe.getObject(obj, j10), c9855fh.m59030u(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 10:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59097z(i15, (AbstractC10192we) unsafe.getObject(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 11:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59091t(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 12:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59094w(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 13:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59087p(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 14:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59096y(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 15:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59088q(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 16:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59083l(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 17:
                    if (c9855fh.m59019D(obj, i13, i12, i14, i10)) {
                        interfaceC10056pi.mo59086o(i15, unsafe.getObject(obj, j10), c9855fh.m59030u(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 18:
                    C10055ph.m59280w(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 19:
                    C10055ph.m59253A(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 20:
                    C10055ph.m59255C(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 21:
                    C10055ph.m59261d(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 22:
                    C10055ph.m59254B(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 23:
                    C10055ph.m59283z(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 24:
                    C10055ph.m59282y(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 25:
                    C10055ph.m59279v(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 26:
                    int i18 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci = C10055ph.f62020a;
                    if (list != null && !list.isEmpty()) {
                        interfaceC10056pi.mo59064C(i18, list);
                    }
                    break;
                case 27:
                    int i19 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC10015nh interfaceC10015nhM59030u = c9855fh.m59030u(i13);
                    AbstractC9793ci abstractC9793ci2 = C10055ph.f62020a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i20 = 0; i20 < list2.size(); i20++) {
                            ((C9874gf) interfaceC10056pi).mo59071J(i19, list2.get(i20), interfaceC10015nhM59030u);
                        }
                    }
                    break;
                case 28:
                    int i21 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    AbstractC9793ci abstractC9793ci3 = C10055ph.f62020a;
                    if (list3 != null && !list3.isEmpty()) {
                        interfaceC10056pi.mo59073b(i21, list3);
                    }
                    break;
                case 29:
                    C10055ph.m59260c(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 30:
                    C10055ph.m59281x(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 31:
                    C10055ph.m59256D(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 32:
                    C10055ph.m59257E(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 33:
                    C10055ph.m59258a(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 34:
                    C10055ph.m59259b(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, false);
                    continue;
                    i13 += 3;
                    i11 = ErrorCode.ERR_UNKNOWN;
                    c9855fh = this;
                    break;
                case 35:
                    C10055ph.m59280w(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 36:
                    C10055ph.m59253A(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 37:
                    C10055ph.m59255C(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 38:
                    C10055ph.m59261d(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 39:
                    C10055ph.m59254B(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 40:
                    C10055ph.m59283z(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 41:
                    C10055ph.m59282y(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 42:
                    C10055ph.m59279v(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 43:
                    C10055ph.m59260c(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 44:
                    C10055ph.m59281x(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 45:
                    C10055ph.m59256D(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 46:
                    C10055ph.m59257E(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 47:
                    C10055ph.m59258a(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 48:
                    C10055ph.m59259b(iArr[i13], (List) unsafe.getObject(obj, j10), interfaceC10056pi, true);
                    break;
                case 49:
                    int i22 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC10015nh interfaceC10015nhM59030u2 = c9855fh.m59030u(i13);
                    AbstractC9793ci abstractC9793ci4 = C10055ph.f62020a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i23 = 0; i23 < list4.size(); i23++) {
                            ((C9874gf) interfaceC10056pi).mo59086o(i22, list4.get(i23), interfaceC10015nhM59030u2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j10);
                    if (object != null) {
                        interfaceC10056pi.mo59089r(i15, ((C10174vg) c9855fh.m59031v(i13)).m59409c(), (C10194wg) object);
                    }
                    break;
                case 51:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59082k(i15, m59010n(obj, j10));
                    }
                    break;
                case 52:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59065D(i15, m59011o(obj, j10));
                    }
                    break;
                case 53:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59075d(i15, m59014t(obj, j10));
                    }
                    break;
                case 54:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59070I(i15, m59014t(obj, j10));
                    }
                    break;
                case 55:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59080i(i15, m59012p(obj, j10));
                    }
                    break;
                case 56:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59069H(i15, m59014t(obj, j10));
                    }
                    break;
                case 57:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59072a(i15, m59012p(obj, j10));
                    }
                    break;
                case 58:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59076e(i15, m59007k(obj, j10));
                    }
                    break;
                case 59:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        m59008l(i15, unsafe.getObject(obj, j10), interfaceC10056pi);
                    }
                    break;
                case 60:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59071J(i15, unsafe.getObject(obj, j10), c9855fh.m59030u(i13));
                    }
                    break;
                case 61:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59097z(i15, (AbstractC10192we) unsafe.getObject(obj, j10));
                    }
                    break;
                case 62:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59091t(i15, m59012p(obj, j10));
                    }
                    break;
                case 63:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59094w(i15, m59012p(obj, j10));
                    }
                    break;
                case 64:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59087p(i15, m59012p(obj, j10));
                    }
                    break;
                case 65:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59096y(i15, m59014t(obj, j10));
                    }
                    break;
                case 66:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59088q(i15, m59012p(obj, j10));
                    }
                    break;
                case 67:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59083l(i15, m59014t(obj, j10));
                    }
                    break;
                case 68:
                    if (c9855fh.m59027j(obj, i15, i13)) {
                        interfaceC10056pi.mo59086o(i15, unsafe.getObject(obj, j10), c9855fh.m59030u(i13));
                    }
                    break;
            }
            i13 += 3;
            i11 = ErrorCode.ERR_UNKNOWN;
            c9855fh = this;
        }
        if (entry != null) {
            throw null;
        }
        C9814di c9814di = ((AbstractC10233yf) obj).zzc;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[LOOP:2: B:53:0x00d5->B:58:0x00e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fc A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    /* JADX INFO: renamed from: g */
    public final boolean mo59026g(Object obj) {
        int i10;
        int i11;
        List list;
        InterfaceC10015nh interfaceC10015nhM59030u;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i14 < this.f61773f) {
            int[] iArr = this.f61772e;
            int[] iArr2 = this.f61768a;
            int i16 = iArr[i14];
            int i17 = iArr2[i16];
            int iM59029s = m59029s(i16);
            int i18 = iArr2[i16 + 2];
            int i19 = i18 & ErrorCode.ERR_UNKNOWN;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i15) {
                if (i19 != 1048575) {
                    i13 = f61767j.getInt(obj, i19);
                }
                i11 = i13;
                i10 = i19;
            } else {
                int i21 = i13;
                i10 = i15;
                i11 = i21;
            }
            if ((268435456 & iM59029s) != 0 && !m59019D(obj, i16, i10, i11, i20)) {
                return false;
            }
            int iM59013r = m59013r(iM59029s);
            if (iM59013r == 9 || iM59013r == 17) {
                if (m59019D(obj, i16, i10, i11, i20) && !m59005h(obj, iM59029s, m59030u(i16))) {
                    return false;
                }
            } else if (iM59013r == 27) {
                list = (List) C9936ji.m59151k(obj, iM59029s & ErrorCode.ERR_UNKNOWN);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC10015nhM59030u = m59030u(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!interfaceC10015nhM59030u.mo59026g(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iM59013r == 60 || iM59013r == 68) {
                if (m59027j(obj, i17, i16) && !m59005h(obj, iM59029s, m59030u(i16))) {
                    return false;
                }
            } else if (iM59013r == 49) {
                list = (List) C9936ji.m59151k(obj, iM59029s & ErrorCode.ERR_UNKNOWN);
                if (list.isEmpty()) {
                    interfaceC10015nhM59030u = m59030u(i16);
                    while (i12 < list.size()) {
                        if (!interfaceC10015nhM59030u.mo59026g(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iM59013r != 50) {
                continue;
            } else {
                C10194wg c10194wg = (C10194wg) C9936ji.m59151k(obj, iM59029s & ErrorCode.ERR_UNKNOWN);
                if (!c10194wg.isEmpty() && ((C10174vg) m59031v(i16)).m59409c().f62139b.m59202a() == EnumC10036oi.MESSAGE) {
                    InterfaceC10015nh interfaceC10015nhM59135b = null;
                    for (Object obj2 : c10194wg.values()) {
                        if (interfaceC10015nhM59135b == null) {
                            interfaceC10015nhM59135b = C9935jh.m59134a().m59135b(obj2.getClass());
                        }
                        if (!interfaceC10015nhM59135b.mo59026g(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i14++;
            i15 = i10;
            i13 = i11;
        }
        return !this.f61771d || ((AbstractC10193wf) obj).zzb.m59338j();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m59027j(Object obj, int i10, int i11) {
        return C9936ji.m59148h(obj, (long) (m59028q(i11) & ErrorCode.ERR_UNKNOWN)) == i10;
    }

    /* JADX INFO: renamed from: q */
    public final int m59028q(int i10) {
        return this.f61768a[i10 + 2];
    }

    /* JADX INFO: renamed from: s */
    public final int m59029s(int i10) {
        return this.f61768a[i10 + 1];
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC10015nh m59030u(int i10) {
        Object[] objArr = this.f61769b;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        InterfaceC10015nh interfaceC10015nh = (InterfaceC10015nh) objArr[i12];
        if (interfaceC10015nh != null) {
            return interfaceC10015nh;
        }
        InterfaceC10015nh interfaceC10015nhM59135b = C9935jh.m59134a().m59135b((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC10015nhM59135b;
        return interfaceC10015nhM59135b;
    }

    /* JADX INFO: renamed from: v */
    public final Object m59031v(int i10) {
        int i11 = i10 / 3;
        return this.f61769b[i11 + i11];
    }

    /* JADX INFO: renamed from: x */
    public final void m59032x(Object obj, Object obj2, int i10) {
        if (m59018C(obj2, i10)) {
            int iM59029s = m59029s(i10) & ErrorCode.ERR_UNKNOWN;
            Unsafe unsafe = f61767j;
            long j10 = iM59029s;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f61768a[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC10015nh interfaceC10015nhM59030u = m59030u(i10);
            if (!m59018C(obj, i10)) {
                if (m59006i(object)) {
                    Object objZzc = interfaceC10015nhM59030u.zzc();
                    interfaceC10015nhM59030u.mo59022c(objZzc, object);
                    unsafe.putObject(obj, j10, objZzc);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m59034z(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m59006i(object2)) {
                Object objZzc2 = interfaceC10015nhM59030u.zzc();
                interfaceC10015nhM59030u.mo59022c(objZzc2, object2);
                unsafe.putObject(obj, j10, objZzc2);
                object2 = objZzc2;
            }
            interfaceC10015nhM59030u.mo59022c(object2, object);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m59033y(Object obj, Object obj2, int i10) {
        int[] iArr = this.f61768a;
        int i11 = iArr[i10];
        if (m59027j(obj2, i11, i10)) {
            int iM59029s = m59029s(i10) & ErrorCode.ERR_UNKNOWN;
            Unsafe unsafe = f61767j;
            long j10 = iM59029s;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC10015nh interfaceC10015nhM59030u = m59030u(i10);
            if (!m59027j(obj, i11, i10)) {
                if (m59006i(object)) {
                    Object objZzc = interfaceC10015nhM59030u.zzc();
                    interfaceC10015nhM59030u.mo59022c(objZzc, object);
                    unsafe.putObject(obj, j10, objZzc);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m59016A(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m59006i(object2)) {
                Object objZzc2 = interfaceC10015nhM59030u.zzc();
                interfaceC10015nhM59030u.mo59022c(objZzc2, object2);
                unsafe.putObject(obj, j10, objZzc2);
                object2 = objZzc2;
            }
            interfaceC10015nhM59030u.mo59022c(object2, object);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m59034z(Object obj, int i10) {
        int iM59028q = m59028q(i10);
        long j10 = 1048575 & iM59028q;
        if (j10 == 1048575) {
            return;
        }
        C9936ji.m59162v(obj, j10, (1 << (iM59028q >>> 20)) | C9936ji.m59148h(obj, j10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10015nh
    public final Object zzc() {
        return ((AbstractC10233yf) this.f61770c).m59485n();
    }
}
