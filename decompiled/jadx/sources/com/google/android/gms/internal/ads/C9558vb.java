package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9558vb {

    /* JADX INFO: renamed from: a */
    public static final byte[] f58394a;

    static {
        String str = m93.f52494a;
        f58394a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    /* JADX WARN: Code duplicated, block: B:270:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:55:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x011d  */
    /* JADX WARN: Code duplicated, block: B:611:0x0df2  */
    /* JADX WARN: Code duplicated, block: B:612:0x0e1d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0132  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:69:0x013d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0146  */
    /* JADX WARN: Code duplicated, block: B:71:0x0148  */
    /* JADX WARN: Code duplicated, block: B:72:0x0150  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0163  */
    /* JADX INFO: renamed from: a */
    public static List m56896a(nm3 nm3Var, C9516u6 c9516u6, long j10, zzq zzqVar, boolean z10, boolean z11, x54 x54Var, boolean z12) throws C8896dj {
        int i10;
        long jM55256Y;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z13;
        boolean z14;
        int i16;
        ArrayList arrayList;
        long jM52702W;
        long j11;
        nm3 nm3Var2;
        dd4 dd4Var;
        dd4 dd4Var2;
        boolean z15;
        C9634xc c9634xcM57342r;
        C9524ue c9524ue;
        nm3 nm3VarM53520e;
        Pair pairM56910o;
        on3 on3VarM53519d;
        long j12;
        int i17;
        zzq zzqVarZzb;
        String str;
        nm3 nm3Var3;
        String str2;
        String str3;
        int i18;
        boolean z16;
        String str4;
        int i19;
        String str5;
        String str6;
        int i20;
        int i21;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        String str7;
        m94 m94VarM52736s;
        long j13;
        boolean z21;
        boolean z22;
        C9634xc c9634xc;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        int i22 = 0;
        while (true) {
            List list = nm3Var.f53421d;
            if (i22 >= list.size()) {
                return arrayList3;
            }
            nm3 nm3Var4 = (nm3) list.get(i22);
            if (nm3Var4.f54583a != 1953653099) {
                arrayList2 = arrayList3;
                i10 = i22;
            } else {
                on3 on3VarM53519d2 = nm3Var.m53519d(1836476516);
                on3VarM53519d2.getClass();
                nm3 nm3VarM53520e2 = nm3Var4.m53520e(1835297121);
                nm3VarM53520e2.getClass();
                on3 on3VarM53519d3 = nm3VarM53520e2.m53519d(1751411826);
                on3VarM53519d3.getClass();
                int iM56905j = m56905j(m56904i(on3VarM53519d3.f53983b));
                if (iM56905j == -1) {
                    arrayList = arrayList3;
                    i10 = i22;
                } else {
                    on3 on3VarM53519d4 = nm3Var4.m53519d(1953196132);
                    on3VarM53519d4.getClass();
                    rq2 rq2Var = on3VarM53519d4.f53983b;
                    rq2Var.m55238G(8);
                    int iM55258b = (rq2Var.m55258b() >> 24) & 255;
                    rq2Var.m55241J(iM55258b == 0 ? 8 : 16);
                    int iM55258b2 = rq2Var.m55258b();
                    int i23 = 4;
                    rq2Var.m55241J(4);
                    int iM55237F = rq2Var.m55237F();
                    int i24 = 0;
                    while (true) {
                        int i25 = iM55258b == 0 ? i23 : 8;
                        i10 = i22;
                        if (i24 >= i25) {
                            rq2Var.m55241J(i25);
                        } else {
                            if (rq2Var.m55239H()[iM55237F + i24] != -1) {
                                jM55256Y = iM55258b == 0 ? rq2Var.m55256Y() : rq2Var.m55266j();
                                if (jM55256Y != 0) {
                                    break;
                                }
                                break;
                            }
                            i24++;
                            i22 = i10;
                            i23 = 4;
                        }
                        jM55256Y = -9223372036854775807L;
                        break;
                    }
                    rq2Var.m55241J(10);
                    int iM55250S = rq2Var.m55250S();
                    rq2Var.m55241J(4);
                    int iM55258b3 = rq2Var.m55258b();
                    int iM55258b4 = rq2Var.m55258b();
                    rq2Var.m55241J(4);
                    int iM55258b5 = rq2Var.m55258b();
                    int iM55258b6 = rq2Var.m55258b();
                    int i26 = 65536;
                    if (iM55258b3 != 0) {
                        if (iM55258b3 == 0) {
                            i11 = iM55258b5;
                            i26 = iM55258b4;
                            i12 = iM55258b3;
                            i13 = -65536;
                        } else if (iM55258b4 == -65536) {
                            if (iM55258b5 != 65536) {
                                if (iM55258b5 == -65536) {
                                    if (iM55258b6 == 0) {
                                        z14 = false;
                                    } else {
                                        z14 = true;
                                    }
                                    i16 = -65536;
                                    i11 = -65536;
                                } else {
                                    i11 = iM55258b5;
                                }
                                i13 = -65536;
                                i12 = 0;
                                iM55258b4 = -65536;
                                i26 = -65536;
                                iM55258b3 = 0;
                            } else {
                                if (iM55258b6 == 0) {
                                    z13 = false;
                                } else {
                                    z13 = true;
                                }
                                i11 = iM55258b5;
                                z14 = z13;
                                i16 = i11;
                            }
                            if (true != z14) {
                                int i27 = iM55258b4;
                                i15 = 270;
                                i26 = i27;
                                iM55258b5 = i16;
                                i14 = iM55258b3;
                            } else {
                                iM55258b5 = i16;
                                i13 = -65536;
                                i12 = 0;
                                iM55258b4 = -65536;
                                i26 = -65536;
                                iM55258b3 = 0;
                            }
                        } else {
                            i11 = iM55258b5;
                            i13 = -65536;
                            i12 = 0;
                            iM55258b3 = 0;
                            i26 = iM55258b4;
                        }
                        if (i12 != i13) {
                            i14 = 65536;
                            if (i12 == 65536) {
                                i14 = iM55258b3;
                            }
                            i15 = 0;
                        } else {
                            i14 = i12;
                        }
                        if (iM55258b4 != 0 && i11 == 0 && iM55258b6 == -65536) {
                            i15 = 180;
                            iM55258b6 = -65536;
                            i26 = i26;
                        } else {
                            i15 = 0;
                        }
                    } else {
                        if (iM55258b4 == 65536) {
                            if (iM55258b5 != -65536) {
                                if (iM55258b5 == 65536) {
                                    z21 = iM55258b6 != 0;
                                    z22 = true;
                                    iM55258b5 = 65536;
                                }
                                iM55258b4 = 65536;
                            } else {
                                z21 = iM55258b6 != 0;
                                z22 = true;
                            }
                            if (z22 != z21) {
                                i15 = 90;
                                i14 = 0;
                            } else {
                                iM55258b4 = 65536;
                            }
                        }
                        iM55258b3 = 0;
                        if (iM55258b3 == 0) {
                            i11 = iM55258b5;
                            i26 = iM55258b4;
                            i12 = iM55258b3;
                            i13 = -65536;
                        } else if (iM55258b4 == -65536) {
                            if (iM55258b5 != 65536) {
                                if (iM55258b5 == -65536) {
                                    if (iM55258b6 == 0) {
                                        z14 = false;
                                    } else {
                                        z14 = true;
                                    }
                                    i16 = -65536;
                                    i11 = -65536;
                                } else {
                                    i11 = iM55258b5;
                                }
                                i13 = -65536;
                                i12 = 0;
                                iM55258b4 = -65536;
                                i26 = -65536;
                                iM55258b3 = 0;
                            } else {
                                if (iM55258b6 == 0) {
                                    z13 = false;
                                } else {
                                    z13 = true;
                                }
                                i11 = iM55258b5;
                                z14 = z13;
                                i16 = i11;
                            }
                            if (true != z14) {
                                int i28 = iM55258b4;
                                i15 = 270;
                                i26 = i28;
                                iM55258b5 = i16;
                                i14 = iM55258b3;
                            } else {
                                iM55258b5 = i16;
                                i13 = -65536;
                                i12 = 0;
                                iM55258b4 = -65536;
                                i26 = -65536;
                                iM55258b3 = 0;
                            }
                        } else {
                            i11 = iM55258b5;
                            i13 = -65536;
                            i12 = 0;
                            iM55258b3 = 0;
                            i26 = iM55258b4;
                        }
                        if (i12 != i13) {
                            i14 = 65536;
                            if (i12 == 65536) {
                                i14 = iM55258b3;
                            }
                            i15 = 0;
                        } else {
                            i14 = i12;
                        }
                        if (iM55258b4 != 0) {
                        }
                        i15 = 0;
                    }
                    rq2Var.m55241J(16);
                    short sM55252U = rq2Var.m55252U();
                    arrayList = arrayList3;
                    rq2Var.m55241J(2);
                    short sM55252U2 = rq2Var.m55252U();
                    int i29 = i15;
                    int i30 = iM56905j;
                    int i31 = iM55250S;
                    boolean z23 = (((long) iM55258b6) * ((long) i14)) - (((long) i26) * ((long) iM55258b5)) < 0;
                    long j14 = j10 == -9223372036854775807L ? jM55256Y : j10;
                    long j15 = m56898c(on3VarM53519d2.f53983b).f55758c;
                    if (j14 == -9223372036854775807L) {
                        j11 = j15;
                        jM52702W = -9223372036854775807L;
                    } else {
                        jM52702W = m93.m52702W(j14, 1000000L, j15, RoundingMode.DOWN);
                        j11 = j15;
                    }
                    nm3 nm3VarM53520e3 = nm3VarM53520e2.m53520e(1835626086);
                    nm3VarM53520e3.getClass();
                    nm3 nm3VarM53520e4 = nm3VarM53520e3.m53520e(1937007212);
                    nm3VarM53520e4.getClass();
                    on3 on3VarM53519d5 = nm3VarM53520e2.m53519d(1835296868);
                    on3VarM53519d5.getClass();
                    C9260nb c9260nbM56906k = m56906k(on3VarM53519d5.f53983b);
                    on3 on3VarM53519d6 = nm3VarM53520e4.m53519d(1937011556);
                    String str8 = "BoxParsers";
                    if (on3VarM53519d6 == null) {
                        t82.m56035c("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                    } else {
                        String strM53343c = c9260nbM56906k.m53343c();
                        rq2 rq2Var2 = on3VarM53519d6.f53983b;
                        rq2Var2.m55238G(12);
                        int iM55258b7 = rq2Var2.m55258b();
                        C9372qb c9372qb = new C9372qb(iM55258b7);
                        long j16 = jM52702W;
                        int i32 = 0;
                        while (i32 < iM55258b7) {
                            int iM55237F2 = rq2Var2.m55237F();
                            int i33 = i32;
                            int iM55258b8 = rq2Var2.m55258b();
                            boolean z24 = iM55258b8 > 0;
                            int i34 = iM55258b8;
                            String str9 = "childAtomSize must be positive";
                            C8957f6.m49062a(z24, "childAtomSize must be positive");
                            int iM55258b9 = rq2Var2.m55258b();
                            String str10 = str8;
                            if (iM55258b9 == 1635148593 || iM55258b9 == 1635148595 || iM55258b9 == 1701733238 || iM55258b9 == 1831958048 || iM55258b9 == 1836070006 || iM55258b9 == 1752589105 || iM55258b9 == 1751479857 || iM55258b9 == 1987470129 || iM55258b9 == 1987471665 || iM55258b9 == 1932670515 || iM55258b9 == 1211250227 || iM55258b9 == 1748121139 || iM55258b9 == 1987063864 || iM55258b9 == 1987063865 || iM55258b9 == 1635135537 || iM55258b9 == 1685479798 || iM55258b9 == 1685479729 || iM55258b9 == 1685481573 || iM55258b9 == 1685481521 || iM55258b9 == 1634760241 || iM55258b9 == 1684108849) {
                                int i35 = iM55258b2;
                                sM55252U2 = sM55252U2;
                                iM55258b7 = iM55258b7;
                                C9372qb c9372qb2 = c9372qb;
                                c9260nbM56906k = c9260nbM56906k;
                                i30 = i30;
                                i31 = i31;
                                j16 = j16;
                                int i36 = i34;
                                String str11 = str10;
                                iM55237F2 = iM55237F2;
                                rq2Var2.m55238G(iM55237F2 + 16);
                                rq2Var2.m55241J(16);
                                int iM55250S2 = rq2Var2.m55250S();
                                i33 = i33;
                                int iM55250S3 = rq2Var2.m55250S();
                                sM55252U = sM55252U;
                                rq2Var2.m55241J(50);
                                int iM55237F3 = rq2Var2.m55237F();
                                j12 = j11;
                                int iIntValue = 1701733238;
                                if (iM55258b9 == 1701733238) {
                                    Pair pairM56914s = m56914s(rq2Var2, iM55237F2, i36);
                                    if (pairM56914s != null) {
                                        iIntValue = ((Integer) pairM56914s.first).intValue();
                                        zzqVarZzb = zzqVar == null ? null : zzqVar.zzb(((C9671yc) pairM56914s.second).f60185b);
                                        c9372qb2.f54890a[i33] = (C9671yc) pairM56914s.second;
                                    } else {
                                        zzqVarZzb = zzqVar;
                                    }
                                    i17 = iIntValue;
                                    rq2Var2.m55238G(iM55237F3);
                                } else {
                                    iM55237F2 = iM55237F2;
                                    i17 = iM55258b9;
                                    zzqVarZzb = zzqVar;
                                }
                                if (i17 == 1831958048) {
                                    str = "video/mpeg";
                                } else if (i17 == 1211250227) {
                                    i17 = 1211250227;
                                    str = "video/3gpp";
                                } else {
                                    str = null;
                                }
                                boolean z25 = z23;
                                String str12 = strM53343c;
                                zzq zzqVar2 = zzqVarZzb;
                                nm3Var3 = nm3Var4;
                                int i37 = iM55237F3;
                                float fM55264h = 1.0f;
                                List listM52736s = null;
                                int i38 = -1;
                                c24 c24Var = null;
                                int i39 = 8;
                                int iM58065c = -1;
                                int iM58064b = -1;
                                int i40 = -1;
                                int i41 = -1;
                                ByteBuffer byteBufferM56909n = null;
                                int i42 = -1;
                                String str13 = null;
                                byte[] bArrCopyOfRange = null;
                                C9110jb c9110jbM56913r = null;
                                C9185lb c9185lb = null;
                                int i43 = -1;
                                int i44 = -1;
                                boolean z26 = false;
                                xj3 xj3VarM57872a = null;
                                String str14 = str;
                                int i45 = 8;
                                while (i37 - iM55237F2 < i36) {
                                    rq2Var2.m55238G(i37);
                                    int iM55237F4 = rq2Var2.m55237F();
                                    int iM55258b10 = rq2Var2.m55258b();
                                    if (iM55258b10 != 0) {
                                        i19 = iM55258b10;
                                    } else {
                                        if (rq2Var2.m55237F() - iM55237F2 == i36) {
                                            break;
                                        }
                                        i19 = 0;
                                    }
                                    C8957f6.m49062a(i19 > 0, str9);
                                    int iM55258b11 = rq2Var2.m55258b();
                                    if (iM55258b11 == 1635148611) {
                                        int i46 = iM55237F4 + 8;
                                        C8957f6.m49062a(str14 == null, null);
                                        rq2Var2.m55238G(i46);
                                        C8956f5 c8956f5M49054a = C8956f5.m49054a(rq2Var2);
                                        List list2 = c8956f5M49054a.f47337a;
                                        c9372qb2.f54892c = c8956f5M49054a.f47338b;
                                        if (z26) {
                                            z20 = true;
                                        } else {
                                            fM55264h = c8956f5M49054a.f47347k;
                                            z20 = false;
                                        }
                                        String str15 = c8956f5M49054a.f47348l;
                                        int i47 = c8956f5M49054a.f47346j;
                                        int i48 = c8956f5M49054a.f47343g;
                                        i21 = i17;
                                        str5 = str9;
                                        z26 = z20;
                                        str13 = str15;
                                        c9372qb2 = c9372qb2;
                                        i38 = c8956f5M49054a.f47344h;
                                        iM58065c = c8956f5M49054a.f47345i;
                                        i20 = c8956f5M49054a.f47341e;
                                        str6 = "video/avc";
                                        str11 = str11;
                                        i42 = i47;
                                        iM58064b = i48;
                                        i39 = c8956f5M49054a.f47342f;
                                        listM52736s = list2;
                                    } else {
                                        int i49 = i17;
                                        if (iM55258b11 == 1752589123) {
                                            int i50 = iM55237F4 + 8;
                                            C8957f6.m49062a(str14 == null, null);
                                            rq2Var2.m55238G(i50);
                                            C9553v6 c9553v6M56846a = C9553v6.m56846a(rq2Var2);
                                            List list3 = c9553v6M56846a.f58346a;
                                            c9372qb2.f54892c = c9553v6M56846a.f58347b;
                                            if (z26) {
                                                z19 = true;
                                            } else {
                                                fM55264h = c9553v6M56846a.f58357l;
                                                z19 = false;
                                            }
                                            int i51 = c9553v6M56846a.f58358m;
                                            int i52 = c9553v6M56846a.f58348c;
                                            String str16 = c9553v6M56846a.f58359n;
                                            int i53 = c9553v6M56846a.f58356k;
                                            if (i53 != -1) {
                                                i40 = i53;
                                            }
                                            int i54 = c9553v6M56846a.f58349d;
                                            int i55 = c9553v6M56846a.f58350e;
                                            int i56 = c9553v6M56846a.f58353h;
                                            int i57 = c9553v6M56846a.f58354i;
                                            int i58 = c9553v6M56846a.f58355j;
                                            int i59 = c9553v6M56846a.f58351f;
                                            int i60 = c9553v6M56846a.f58352g;
                                            c24Var = c9553v6M56846a.f58360o;
                                            listM52736s = list3;
                                            i41 = i52;
                                            str6 = "video/hevc";
                                            str5 = str9;
                                            z26 = z19;
                                            c9372qb2 = c9372qb2;
                                            i44 = i54;
                                            i43 = i55;
                                            i38 = i57;
                                            iM58065c = i58;
                                            i20 = i59;
                                            str11 = str11;
                                            i21 = i49;
                                            i42 = i51;
                                            str13 = str16;
                                            iM58064b = i56;
                                            i39 = i60;
                                        } else {
                                            if (iM55258b11 == 1818785347) {
                                                int i61 = iM55237F4 + 8;
                                                C8957f6.m49062a("video/hevc".equals(str14), "lhvC must follow hvcC atom");
                                                if (c24Var != null) {
                                                    z18 = c24Var.f45055a.size() >= 2;
                                                } else {
                                                    z18 = false;
                                                    c24Var = null;
                                                }
                                                C8957f6.m49062a(z18, "must have at least two layers");
                                                rq2Var2.m55238G(i61);
                                                c24Var.getClass();
                                                C9553v6 c9553v6M56847b = C9553v6.m56847b(rq2Var2, c24Var);
                                                C8957f6.m49062a(c9372qb2.f54892c == c9553v6M56847b.f58347b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                int i62 = c9553v6M56847b.f58353h;
                                                if (i62 != -1) {
                                                    C8957f6.m49062a(iM58064b == i62, "colorSpace must be the same for both views");
                                                }
                                                int i63 = c9553v6M56847b.f58354i;
                                                if (i63 != -1) {
                                                    C8957f6.m49062a(i38 == i63, "colorRange must be the same for both views");
                                                }
                                                int i64 = c9553v6M56847b.f58355j;
                                                if (i64 != -1) {
                                                    C8957f6.m49062a(iM58065c == i64, "colorTransfer must be the same for both views");
                                                }
                                                C8957f6.m49062a(i45 == c9553v6M56847b.f58351f, "bitdepthLuma must be the same for both views");
                                                C8957f6.m49062a(i39 == c9553v6M56847b.f58352g, "bitdepthChroma must be the same for both views");
                                                if (listM52736s == null) {
                                                    throw C8896dj.m48237b("initializationData must be already set from hvcC atom", null);
                                                }
                                                dc4 dc4Var = m94.f52503b;
                                                i94 i94Var = new i94();
                                                i94Var.m50655i(listM52736s);
                                                i94Var.m50655i(c9553v6M56847b.f58346a);
                                                listM52736s = i94Var.m50656j();
                                                str13 = c9553v6M56847b.f58359n;
                                                str6 = "video/mv-hevc";
                                                str5 = str9;
                                            } else if (iM55258b11 == 1987470147) {
                                                int i65 = iM55237F4 + 8;
                                                C8957f6.m49062a(str14 == null, null);
                                                rq2Var2.m55238G(i65);
                                                C9405r7 c9405r7M54975a = C9405r7.m54975a(rq2Var2);
                                                List list4 = c9405r7M54975a.f55382a;
                                                c9372qb2.f54892c = c9405r7M54975a.f55383b;
                                                String str17 = c9405r7M54975a.f55384c;
                                                i39 = c9405r7M54975a.f55385d;
                                                i20 = i39;
                                                listM52736s = list4;
                                                str13 = str17;
                                                str5 = str9;
                                                str6 = "video/vvc";
                                                c9372qb2 = c9372qb2;
                                                str11 = str11;
                                                i21 = i49;
                                                i42 = 16;
                                            } else if (iM55258b11 == 1986361461) {
                                                rq2Var2.m55238G(iM55237F4 + 8);
                                                int iM55237F5 = rq2Var2.m55237F();
                                                C9222mb c9222mb = null;
                                                while (iM55237F5 - iM55237F4 < i19) {
                                                    rq2Var2.m55238G(iM55237F5);
                                                    int iM55258b12 = rq2Var2.m55258b();
                                                    C8957f6.m49062a(iM55258b12 > 0, str9);
                                                    String str18 = str14;
                                                    if (rq2Var2.m55258b() == 1702454643) {
                                                        rq2Var2.m55238G(iM55237F5 + 8);
                                                        int iM55237F6 = rq2Var2.m55237F();
                                                        while (true) {
                                                            if (iM55237F6 - iM55237F5 >= iM55258b12) {
                                                                c9222mb = null;
                                                                break;
                                                            }
                                                            rq2Var2.m55238G(iM55237F6);
                                                            int iM55258b13 = rq2Var2.m55258b();
                                                            C8957f6.m49062a(iM55258b13 > 0, str9);
                                                            int i66 = iM55237F6;
                                                            if (rq2Var2.m55258b() == 1937011305) {
                                                                rq2Var2.m55241J(4);
                                                                int iM55249R = rq2Var2.m55249R();
                                                                c9222mb = new C9222mb(new C9334pb(1 == (iM55249R & 1), (iM55249R & 2) == 2, (iM55249R & 8) == 8));
                                                                break;
                                                            }
                                                            iM55237F6 = i66 + iM55258b13;
                                                        }
                                                    }
                                                    iM55237F5 += iM55258b12;
                                                    str14 = str18;
                                                    str9 = str9;
                                                }
                                                str5 = str9;
                                                str6 = str14;
                                                C9521ub c9521ub = c9222mb == null ? null : new C9521ub(c9222mb);
                                                if (c9521ub != null) {
                                                    if (c24Var == null) {
                                                        c24Var = null;
                                                    } else if (c24Var.f45055a.size() >= 2) {
                                                        C8957f6.m49062a(c9521ub.m56491a(), "both eye views must be marked as available");
                                                        C8957f6.m49062a(!c9521ub.m56492b().m52761a().m54204c(), "for MV-HEVC, eye_views_reversed must be set to false");
                                                    }
                                                    if (i40 != -1) {
                                                        i20 = i45;
                                                        c9372qb2 = c9372qb2;
                                                        str11 = str11;
                                                        i21 = i49;
                                                    } else if (true != c9521ub.m56492b().m52761a().m54204c()) {
                                                        i20 = i45;
                                                        c9372qb2 = c9372qb2;
                                                        str11 = str11;
                                                        i21 = i49;
                                                        i40 = 4;
                                                    } else {
                                                        i40 = 5;
                                                    }
                                                }
                                                i38 = i38;
                                                i20 = i45;
                                                c9372qb2 = c9372qb2;
                                                i39 = i39;
                                                i21 = i49;
                                                c24Var = c24Var;
                                                c24Var = c24Var;
                                                i39 = i39;
                                                i38 = i38;
                                            } else {
                                                str5 = str9;
                                                str6 = str14;
                                                if (iM55258b11 == 1685480259 || iM55258b11 == 1685485123 || iM55258b11 == 1685485379) {
                                                    i38 = i38;
                                                    i20 = i45;
                                                    c9372qb2 = c9372qb2;
                                                    i39 = i39;
                                                    i21 = i49;
                                                    c24Var = c24Var;
                                                    xj3VarM57872a = xj3.m57872a(rq2Var2);
                                                } else if (iM55258b11 == 1987076931) {
                                                    int i67 = iM55237F4 + 12;
                                                    C8957f6.m49062a(str6 == null, null);
                                                    rq2Var2.m55238G(i67);
                                                    byte bM55249R = (byte) rq2Var2.m55249R();
                                                    byte bM55249R2 = (byte) rq2Var2.m55249R();
                                                    int iM55249R2 = rq2Var2.m55249R();
                                                    int i68 = iM55249R2 >> 4;
                                                    int i69 = iM55249R2 >> 1;
                                                    String str19 = i49 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                    if (str19.equals("video/x-vnd.on2.vp9")) {
                                                        listM52736s = bs1.m47250a(bM55249R, bM55249R2, (byte) i68, (byte) (i69 & 7));
                                                    }
                                                    int i70 = iM55249R2 & 1;
                                                    int iM55249R3 = rq2Var2.m55249R();
                                                    int iM55249R4 = rq2Var2.m55249R();
                                                    iM58064b = y15.m58064b(iM55249R3);
                                                    i39 = i68;
                                                    i20 = i39;
                                                    c9372qb2 = c9372qb2;
                                                    i21 = i49;
                                                    str6 = str19;
                                                    str11 = str11;
                                                    i38 = 1 != i70 ? 2 : 1;
                                                    iM58065c = y15.m58065c(iM55249R4);
                                                } else {
                                                    if (iM55258b11 == 1635135811) {
                                                        int i71 = i19 - 8;
                                                        byte[] bArr = new byte[i71];
                                                        rq2Var2.m55243L(bArr, 0, i71);
                                                        listM52736s = m94.m52736s(bArr);
                                                        C8918e5 c8918e5M48525a = C8918e5.m48525a(bArr);
                                                        if (c8918e5M48525a != null) {
                                                            String str20 = c8918e5M48525a.f46732e;
                                                            iM58065c = c8918e5M48525a.f46731d;
                                                            i38 = c8918e5M48525a.f46730c;
                                                            iM58064b = c8918e5M48525a.f46729b;
                                                            i45 = c8918e5M48525a.f46728a;
                                                            str13 = str20;
                                                            i39 = i45;
                                                        }
                                                        str6 = "video/av01";
                                                    } else if (iM55258b11 == 1668050025) {
                                                        if (byteBufferM56909n == null) {
                                                            byteBufferM56909n = m56909n();
                                                        }
                                                        ByteBuffer byteBuffer = byteBufferM56909n;
                                                        byteBuffer.position(21);
                                                        byteBuffer.putShort(rq2Var2.m55252U());
                                                        byteBuffer.putShort(rq2Var2.m55252U());
                                                        byteBufferM56909n = byteBuffer;
                                                    } else if (iM55258b11 == 1835295606) {
                                                        if (byteBufferM56909n == null) {
                                                            byteBufferM56909n = m56909n();
                                                        }
                                                        ByteBuffer byteBuffer2 = byteBufferM56909n;
                                                        short sM55252U3 = rq2Var2.m55252U();
                                                        short sM55252U4 = rq2Var2.m55252U();
                                                        short sM55252U5 = rq2Var2.m55252U();
                                                        c24 c24Var2 = c24Var;
                                                        short sM55252U6 = rq2Var2.m55252U();
                                                        i21 = i49;
                                                        short sM55252U7 = rq2Var2.m55252U();
                                                        short sM55252U8 = rq2Var2.m55252U();
                                                        int i72 = i39;
                                                        short sM55252U9 = rq2Var2.m55252U();
                                                        i20 = i45;
                                                        short sM55252U10 = rq2Var2.m55252U();
                                                        long jM55256Y2 = rq2Var2.m55256Y();
                                                        long jM55256Y3 = rq2Var2.m55256Y();
                                                        byteBuffer2.position(1);
                                                        byteBuffer2.putShort(sM55252U7);
                                                        byteBuffer2.putShort(sM55252U8);
                                                        byteBuffer2.putShort(sM55252U3);
                                                        byteBuffer2.putShort(sM55252U4);
                                                        byteBuffer2.putShort(sM55252U5);
                                                        byteBuffer2.putShort(sM55252U6);
                                                        byteBuffer2.putShort(sM55252U9);
                                                        byteBuffer2.putShort(sM55252U10);
                                                        byteBuffer2.putShort((short) (jM55256Y2 / 10000));
                                                        byteBuffer2.putShort((short) (jM55256Y3 / 10000));
                                                        byteBufferM56909n = byteBuffer2;
                                                        c24Var = c24Var2;
                                                        i39 = i72;
                                                        i38 = i38;
                                                    } else {
                                                        i38 = i38;
                                                        i20 = i45;
                                                        c24Var = c24Var;
                                                        c9372qb2 = c9372qb2;
                                                        i39 = i39;
                                                        i21 = i49;
                                                        if (iM55258b11 == 1681012275) {
                                                            C8957f6.m49062a(str6 == null, null);
                                                            str6 = "video/3gpp";
                                                        } else if (iM55258b11 == 1702061171) {
                                                            C8957f6.m49062a(str6 == null, null);
                                                            C9185lb c9185lbM56912q = m56912q(rq2Var2, iM55237F4);
                                                            String strM52229a = c9185lbM56912q.m52229a();
                                                            byte[] bArrM52230b = c9185lbM56912q.m52230b();
                                                            if (bArrM52230b != null) {
                                                                listM52736s = m94.m52736s(bArrM52230b);
                                                            }
                                                            c9185lb = c9185lbM56912q;
                                                            str6 = strM52229a;
                                                        } else if (iM55258b11 == 1651798644) {
                                                            c9110jbM56913r = m56913r(rq2Var2, iM55237F4);
                                                        } else if (iM55258b11 == 1885434736) {
                                                            rq2Var2.m55238G(iM55237F4 + 8);
                                                            fM55264h = rq2Var2.m55264h() / rq2Var2.m55264h();
                                                            str11 = str11;
                                                            c24Var = c24Var;
                                                            i39 = i39;
                                                            i38 = i38;
                                                            z26 = true;
                                                        } else if (iM55258b11 == 1937126244) {
                                                            int i73 = iM55237F4 + 8;
                                                            while (true) {
                                                                if (i73 - iM55237F4 >= i19) {
                                                                    bArrCopyOfRange = null;
                                                                    break;
                                                                }
                                                                rq2Var2.m55238G(i73);
                                                                int iM55258b14 = rq2Var2.m55258b() + i73;
                                                                if (rq2Var2.m55258b() == 1886547818) {
                                                                    bArrCopyOfRange = Arrays.copyOfRange(rq2Var2.m55239H(), i73, iM55258b14);
                                                                    break;
                                                                }
                                                                i73 = iM55258b14;
                                                            }
                                                        } else if (iM55258b11 == 1936995172) {
                                                            int iM55249R5 = rq2Var2.m55249R();
                                                            rq2Var2.m55241J(3);
                                                            if (iM55249R5 == 0) {
                                                                int iM55249R6 = rq2Var2.m55249R();
                                                                if (iM55249R6 == 0) {
                                                                    str11 = str11;
                                                                    c24Var = c24Var;
                                                                    i39 = i39;
                                                                    i38 = i38;
                                                                    i40 = 0;
                                                                } else if (iM55249R6 == 1) {
                                                                    str11 = str11;
                                                                    c24Var = c24Var;
                                                                    i39 = i39;
                                                                    i38 = i38;
                                                                    i40 = 1;
                                                                } else if (iM55249R6 == 2) {
                                                                    str11 = str11;
                                                                    c24Var = c24Var;
                                                                    i39 = i39;
                                                                    i38 = i38;
                                                                    i40 = 2;
                                                                } else if (iM55249R6 == 3) {
                                                                    i40 = 3;
                                                                }
                                                            }
                                                        } else if (iM55258b11 == 1634760259) {
                                                            int i74 = i19 - 12;
                                                            byte[] bArr2 = new byte[i74];
                                                            rq2Var2.m55238G(iM55237F4 + 12);
                                                            rq2Var2.m55243L(bArr2, 0, i74);
                                                            String strM47253d = bs1.m47253d(bArr2);
                                                            m94 m94VarM52736s2 = m94.m52736s(bArr2);
                                                            y15 y15VarM56908m = m56908m(new rq2(bArr2));
                                                            int i75 = y15VarM56908m.f60045e;
                                                            int i76 = y15VarM56908m.f60046f;
                                                            int i77 = y15VarM56908m.f60041a;
                                                            int i78 = y15VarM56908m.f60042b;
                                                            str13 = strM47253d;
                                                            iM58065c = y15VarM56908m.f60043c;
                                                            listM52736s = m94VarM52736s2;
                                                            i20 = i75;
                                                            iM58064b = i77;
                                                            i38 = i78;
                                                            str6 = "video/apv";
                                                            str11 = str11;
                                                            i39 = i76;
                                                        } else if (iM55258b11 == 1668246642 && iM58064b == -1) {
                                                            if (iM58065c == -1) {
                                                                int iM55258b15 = rq2Var2.m55258b();
                                                                if (iM55258b15 == 1852009592 || iM55258b15 == 1852009571) {
                                                                    str11 = str11;
                                                                    int iM55250S4 = rq2Var2.m55250S();
                                                                    int iM55250S5 = rq2Var2.m55250S();
                                                                    rq2Var2.m55241J(2);
                                                                    if (i19 != 19) {
                                                                        z17 = false;
                                                                    } else if ((rq2Var2.m55249R() & 128) != 0) {
                                                                        i19 = 19;
                                                                        z17 = true;
                                                                    } else {
                                                                        i19 = 19;
                                                                        z17 = false;
                                                                    }
                                                                    int iM58064b2 = y15.m58064b(iM55250S4);
                                                                    int i79 = true != z17 ? 2 : 1;
                                                                    iM58064b = iM58064b2;
                                                                    iM58065c = y15.m58065c(iM55250S5);
                                                                    i38 = i79;
                                                                    c24Var = c24Var;
                                                                    i39 = i39;
                                                                } else {
                                                                    str11 = str11;
                                                                    t82.m56035c(str11, "Unsupported color type: ".concat(po3.m54343a(iM55258b15)));
                                                                    iM58065c = -1;
                                                                    iM58064b = -1;
                                                                    i39 = i39;
                                                                    i38 = i38;
                                                                }
                                                            } else {
                                                                iM58064b = -1;
                                                            }
                                                        }
                                                    }
                                                    i20 = i45;
                                                    i21 = i49;
                                                }
                                                c24Var = c24Var;
                                                i39 = i39;
                                                i38 = i38;
                                            }
                                            i20 = i45;
                                            i21 = i49;
                                        }
                                    }
                                    i37 += i19;
                                    str11 = str11;
                                    i36 = i36;
                                    i17 = i21;
                                    str14 = str6;
                                    c9372qb2 = c9372qb2;
                                    str9 = str5;
                                    i45 = i20;
                                }
                                i34 = i36;
                                int i80 = i38;
                                int i81 = i45;
                                C9372qb c9372qb3 = c9372qb2;
                                int i82 = i39;
                                String str21 = str14;
                                str10 = str11;
                                if (xj3VarM57872a != null) {
                                    str2 = xj3VarM57872a.f59757a;
                                    str3 = "video/dolby-vision";
                                } else {
                                    str2 = str13;
                                    str3 = str21;
                                }
                                if (str3 == null) {
                                    i29 = i29;
                                    str4 = str12;
                                    z16 = z25;
                                    i18 = i35;
                                    c9372qb = c9372qb3;
                                } else {
                                    gt5 gt5Var = new gt5();
                                    i18 = i35;
                                    gt5Var.m49996h0(i18);
                                    gt5Var.m50022u0(str3);
                                    gt5Var.m50014q0(str2);
                                    gt5Var.m49952B0(iM55250S2);
                                    gt5Var.m49954C0(iM55250S3);
                                    gt5Var.m49956D0(i44);
                                    gt5Var.m49958E0(i43);
                                    gt5Var.m49985c(fM55264h);
                                    i29 = i29;
                                    gt5Var.m49981a(i29);
                                    z16 = z25;
                                    gt5Var.m49983b(z16);
                                    gt5Var.m49987d(bArrCopyOfRange);
                                    gt5Var.m49989e(i40);
                                    gt5Var.m50028x0(listM52736s);
                                    gt5Var.m50026w0(i42);
                                    gt5Var.m49993g(i41);
                                    gt5Var.m50030y0(zzqVar2);
                                    str4 = str12;
                                    gt5Var.m50002k0(str4);
                                    la4 la4Var = new la4();
                                    la4Var.m52217a(iM58064b);
                                    la4Var.m52218b(i80);
                                    la4Var.m52219c(iM58065c);
                                    la4Var.m52220d(byteBufferM56909n != null ? byteBufferM56909n.array() : null);
                                    la4Var.m52221e(i81);
                                    la4Var.m52222f(i82);
                                    gt5Var.m49991f(la4Var.m52223g());
                                    if (c9110jbM56913r != null) {
                                        gt5Var.m50010o0(fd4.m49196b(c9110jbM56913r.m51214a()));
                                        gt5Var.m50012p0(fd4.m49196b(c9110jbM56913r.m51215b()));
                                    } else if (c9185lb != null) {
                                        gt5Var.m50010o0(fd4.m49196b(c9185lb.m52231c()));
                                        gt5Var.m50012p0(fd4.m49196b(c9185lb.m52232d()));
                                    }
                                    c9372qb = c9372qb3;
                                    c9372qb.f54891b = gt5Var.m50013q();
                                }
                            } else if (iM55258b9 == 1836069985 || iM55258b9 == 1701733217 || iM55258b9 == 1633889587 || iM55258b9 == 1700998451 || iM55258b9 == 1633889588 || iM55258b9 == 1835823201 || iM55258b9 == 1685353315 || iM55258b9 == 1685353317 || iM55258b9 == 1685353320 || iM55258b9 == 1685353324 || iM55258b9 == 1685353336 || iM55258b9 == 1935764850 || iM55258b9 == 1935767394 || iM55258b9 == 1819304813 || iM55258b9 == 1936684916 || iM55258b9 == 1953984371 || iM55258b9 == 778924082 || iM55258b9 == 778924083 || iM55258b9 == 1835557169 || iM55258b9 == 1835560241 || iM55258b9 == 1634492771 || iM55258b9 == 1634492791 || iM55258b9 == 1970037111 || iM55258b9 == 1332770163 || iM55258b9 == 1716281667 || iM55258b9 == 1767992678 || iM55258b9 == 1768973165 || iM55258b9 == 1718641517) {
                                rq2 rq2Var3 = rq2Var2;
                                int i83 = iM55258b2;
                                sM55252U2 = sM55252U2;
                                iM55258b7 = iM55258b7;
                                c9372qb = c9372qb;
                                c9260nbM56906k = c9260nbM56906k;
                                i30 = i30;
                                i31 = i31;
                                j16 = j16;
                                m56911p(rq2Var3, iM55258b9, iM55237F2, i34, i83, strM53343c, z11, zzqVar, c9372qb, i33);
                                rq2Var2 = rq2Var3;
                                z16 = z23;
                                iM55237F2 = iM55237F2;
                                i34 = i34;
                                str4 = strM53343c;
                                i33 = i33;
                                j12 = j11;
                                nm3Var3 = nm3Var4;
                                sM55252U = sM55252U;
                                i29 = i29;
                                str10 = str10;
                                i18 = i83;
                            } else {
                                if (iM55258b9 == 1414810956 || iM55258b9 == 1954034535 || iM55258b9 == 2004251764 || iM55258b9 == 1937010800 || iM55258b9 == 1664495672 || iM55258b9 == 1836070003 || iM55258b9 == 1952807028) {
                                    rq2Var2.m55238G(iM55237F2 + 16);
                                    if (iM55258b9 == 1414810956) {
                                        str7 = "application/ttml+xml";
                                    } else {
                                        if (iM55258b9 == 1954034535) {
                                            int i84 = i34 - 16;
                                            byte[] bArr3 = new byte[i84];
                                            rq2Var2.m55243L(bArr3, 0, i84);
                                            m94VarM52736s = m94.m52736s(bArr3);
                                            str7 = "application/x-quicktime-tx3g";
                                        } else if (iM55258b9 == 2004251764) {
                                            str7 = "application/x-mp4-vtt";
                                        } else if (iM55258b9 == 1937010800) {
                                            str7 = "application/ttml+xml";
                                            j13 = 0;
                                            m94VarM52736s = null;
                                            if (str7 != null) {
                                                rq2 rq2Var4 = rq2Var2;
                                                gt5 gt5Var2 = new gt5();
                                                gt5Var2.m49996h0(iM55258b2);
                                                gt5Var2.m50022u0(str7);
                                                gt5Var2.m50002k0(strM53343c);
                                                gt5Var2.m50032z0(j13);
                                                gt5Var2.m50028x0(m94VarM52736s);
                                                c9372qb.f54891b = gt5Var2.m50013q();
                                                rq2Var2 = rq2Var4;
                                            }
                                            z16 = z23;
                                            str4 = strM53343c;
                                            i18 = iM55258b2;
                                            j12 = j11;
                                            nm3Var3 = nm3Var4;
                                        } else if (iM55258b9 == 1664495672) {
                                            c9372qb.f54893d = 1;
                                            str7 = "application/x-mp4-cea-608";
                                        } else if (iM55258b9 == 1836070003) {
                                            int iM55237F7 = rq2Var2.m55237F();
                                            rq2Var2.m55241J(4);
                                            if (rq2Var2.m55258b() == 1702061171) {
                                                C9185lb c9185lbM56912q2 = m56912q(rq2Var2, iM55237F7);
                                                if (c9185lbM56912q2.m52230b() != null && c9185lbM56912q2.m52230b().length == 64) {
                                                    String strM56907l = m56907l(c9185lbM56912q2.m52230b(), sM55252U, sM55252U2);
                                                    String str22 = m93.f52494a;
                                                    m94VarM52736s = m94.m52736s(strM56907l.getBytes(StandardCharsets.UTF_8));
                                                    str7 = "application/vobsub";
                                                }
                                                z16 = z23;
                                                str4 = strM53343c;
                                                i18 = iM55258b2;
                                                j12 = j11;
                                                nm3Var3 = nm3Var4;
                                            } else {
                                                m94VarM52736s = null;
                                                str7 = null;
                                            }
                                        } else {
                                            str7 = "text/x-unknown";
                                        }
                                        j13 = Long.MAX_VALUE;
                                        if (str7 != null) {
                                            rq2 rq2Var5 = rq2Var2;
                                            gt5 gt5Var3 = new gt5();
                                            gt5Var3.m49996h0(iM55258b2);
                                            gt5Var3.m50022u0(str7);
                                            gt5Var3.m50002k0(strM53343c);
                                            gt5Var3.m50032z0(j13);
                                            gt5Var3.m50028x0(m94VarM52736s);
                                            c9372qb.f54891b = gt5Var3.m50013q();
                                            rq2Var2 = rq2Var5;
                                        }
                                        z16 = z23;
                                        str4 = strM53343c;
                                        i18 = iM55258b2;
                                        j12 = j11;
                                        nm3Var3 = nm3Var4;
                                    }
                                    j13 = Long.MAX_VALUE;
                                    m94VarM52736s = null;
                                    if (str7 != null) {
                                        rq2 rq2Var6 = rq2Var2;
                                        gt5 gt5Var4 = new gt5();
                                        gt5Var4.m49996h0(iM55258b2);
                                        gt5Var4.m50022u0(str7);
                                        gt5Var4.m50002k0(strM53343c);
                                        gt5Var4.m50032z0(j13);
                                        gt5Var4.m50028x0(m94VarM52736s);
                                        c9372qb.f54891b = gt5Var4.m50013q();
                                        rq2Var2 = rq2Var6;
                                    }
                                    z16 = z23;
                                    str4 = strM53343c;
                                    i18 = iM55258b2;
                                    j12 = j11;
                                    nm3Var3 = nm3Var4;
                                } else if (iM55258b9 == 1835365492 || iM55258b9 == 1769222965) {
                                    rq2Var2.m55238G(iM55237F2 + 16);
                                    if (iM55258b9 == 1835365492) {
                                        rq2Var2.m55269m((char) 0);
                                        String strM55269m = rq2Var2.m55269m((char) 0);
                                        if (strM55269m != null) {
                                            gt5 gt5Var5 = new gt5();
                                            gt5Var5.m49996h0(iM55258b2);
                                            gt5Var5.m50022u0(strM55269m);
                                            c9372qb.f54891b = gt5Var5.m50013q();
                                        }
                                    } else if (iM55258b9 == 1769222965) {
                                        int iM55249R7 = rq2Var2.m55249R();
                                        byte[] bArr4 = new byte[iM55249R7];
                                        rq2Var2.m55243L(bArr4, 0, iM55249R7);
                                        gt5 gt5Var6 = new gt5();
                                        gt5Var6.m49996h0(iM55258b2);
                                        gt5Var6.m50022u0("application/x-itut-t35");
                                        gt5Var6.m50028x0(m94.m52736s(bArr4));
                                        c9372qb.f54891b = gt5Var6.m50013q();
                                    }
                                } else if (iM55258b9 == 1667329389) {
                                    gt5 gt5Var7 = new gt5();
                                    gt5Var7.m49996h0(iM55258b2);
                                    gt5Var7.m50022u0("application/x-camera-motion");
                                    c9372qb.f54891b = gt5Var7.m50013q();
                                }
                                z16 = z23;
                                str4 = strM53343c;
                                i18 = iM55258b2;
                                j12 = j11;
                                nm3Var3 = nm3Var4;
                            }
                            rq2Var2.m55238G(iM55237F2 + i34);
                            i32 = i33 + 1;
                            str8 = str10;
                            i29 = i29;
                            iM55258b2 = i18;
                            c9372qb = c9372qb;
                            iM55258b7 = iM55258b7;
                            sM55252U = sM55252U;
                            nm3Var4 = nm3Var3;
                            j11 = j12;
                            c9260nbM56906k = c9260nbM56906k;
                            i30 = i30;
                            i31 = i31;
                            j16 = j16;
                            strM53343c = str4;
                            z23 = z16;
                            sM55252U2 = sM55252U2;
                        }
                        int i85 = iM55258b2;
                        C9372qb c9372qb4 = c9372qb;
                        long j17 = j11;
                        C9260nb c9260nb = c9260nbM56906k;
                        int i86 = i30;
                        int i87 = i31;
                        long j18 = j16;
                        int iM55258b16 = -1;
                        nm3Var2 = nm3Var4;
                        nm3 nm3VarM53520e5 = nm3Var2.m53520e(1953654118);
                        if (nm3VarM53520e5 != null && (on3VarM53519d = nm3VarM53520e5.m53519d(1667785072)) != null) {
                            rq2 rq2Var7 = on3VarM53519d.f53983b;
                            rq2Var7.m55238G(8);
                            if (rq2Var7.m55234C() >= 4) {
                                iM55258b16 = rq2Var7.m55258b();
                            }
                        }
                        if (z10 || (nm3VarM53520e = nm3Var2.m53520e(1701082227)) == null || (pairM56910o = m56910o(nm3VarM53520e)) == null) {
                            dd4Var = null;
                            dd4Var2 = null;
                        } else {
                            dd4Var2 = (dd4) pairM56910o.first;
                            dd4Var = (dd4) pairM56910o.second;
                        }
                        lv5 lv5VarM50013q = c9372qb4.f54891b;
                        if (lv5VarM50013q == null) {
                            x54Var = x54Var;
                            c9634xcM57342r = null;
                        } else {
                            if (i87 != 0) {
                                ul3 ul3Var = new ul3(i87);
                                gt5 gt5VarM52485a = lv5VarM50013q.m52485a();
                                C9524ue c9524ue2 = lv5VarM50013q.f52277l;
                                if (c9524ue2 != null) {
                                    z15 = true;
                                    c9524ue = c9524ue2.m56548g(ul3Var);
                                } else {
                                    z15 = true;
                                    c9524ue = new C9524ue(-9223372036854775807L, ul3Var);
                                }
                                gt5VarM52485a.m50016r0(c9524ue);
                                lv5VarM50013q = gt5VarM52485a.m50013q();
                            } else {
                                z15 = true;
                            }
                            boolean zEquals = Objects.equals(lv5VarM50013q.f52281p, "text/x-unknown") ^ z15;
                            C9597wc c9597wc = new C9597wc();
                            c9597wc.m57328d(i85);
                            c9597wc.m57329e(i86);
                            c9597wc.m57330f(c9260nb.m53341a());
                            c9597wc.m57331g(j17);
                            c9597wc.m57332h(j18);
                            c9597wc.m57333i(c9260nb.m53342b());
                            c9597wc.m57334j(lv5VarM50013q);
                            c9597wc.m57335k(c9372qb4.f54893d);
                            c9597wc.m57336l(c9372qb4.f54890a);
                            c9597wc.m57337m(c9372qb4.f54892c);
                            c9597wc.m57338n(dd4Var2);
                            c9597wc.m57339o(dd4Var);
                            c9597wc.m57340p(zEquals);
                            c9597wc.m57341q(iM55258b16);
                            c9634xcM57342r = c9597wc.m57342r();
                            x54Var = x54Var;
                        }
                    }
                    c9634xc = (C9634xc) x54Var.apply(c9634xcM57342r);
                    if (c9634xc != null) {
                        nm3 nm3VarM53520e6 = nm3Var2.m53520e(1835297121);
                        nm3VarM53520e6.getClass();
                        nm3 nm3VarM53520e7 = nm3VarM53520e6.m53520e(1835626086);
                        nm3VarM53520e7.getClass();
                        nm3 nm3VarM53520e8 = nm3VarM53520e7.m53520e(1937007212);
                        nm3VarM53520e8.getClass();
                        C8778ad c8778adM56901f = m56901f(c9634xc, nm3VarM53520e8, c9516u6, false);
                        arrayList2 = arrayList;
                        arrayList2.add(c8778adM56901f);
                    } else {
                        arrayList2 = arrayList;
                    }
                    i22 = i10 + 1;
                    arrayList3 = arrayList2;
                }
                nm3Var2 = nm3Var4;
                c9634xcM57342r = null;
                c9634xc = (C9634xc) x54Var.apply(c9634xcM57342r);
                if (c9634xc != null) {
                    nm3 nm3VarM53520e9 = nm3Var2.m53520e(1835297121);
                    nm3VarM53520e9.getClass();
                    nm3 nm3VarM53520e10 = nm3VarM53520e9.m53520e(1835626086);
                    nm3VarM53520e10.getClass();
                    nm3 nm3VarM53520e11 = nm3VarM53520e10.m53520e(1937007212);
                    nm3VarM53520e11.getClass();
                    C8778ad c8778adM56901f2 = m56901f(c9634xc, nm3VarM53520e11, c9516u6, false);
                    arrayList2 = arrayList;
                    arrayList2.add(c8778adM56901f2);
                } else {
                    arrayList2 = arrayList;
                }
                i22 = i10 + 1;
                arrayList3 = arrayList2;
            }
            i22 = i10 + 1;
            arrayList3 = arrayList2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX INFO: renamed from: b */
    public static C9524ue m56897b(on3 on3Var, boolean z10) {
        int iM55262f;
        rq2 rq2Var = on3Var.f53983b;
        rq2Var.m55238G(8);
        C9524ue c9524ue = new C9524ue(-9223372036854775807L, new InterfaceC9486td[0]);
        while (rq2Var.m55234C() >= 8) {
            int iM55237F = rq2Var.m55237F();
            int iM55258b = rq2Var.m55258b() + iM55237F;
            int iM55258b2 = rq2Var.m55258b();
            C9524ue c9524ue2 = null;
            if (iM55258b2 == 1835365473) {
                rq2Var.m55238G(iM55237F);
                rq2Var.m55241J(8);
                m56900e(rq2Var);
                while (rq2Var.m55237F() < iM55258b) {
                    int iM55237F2 = rq2Var.m55237F();
                    int iM55258b3 = rq2Var.m55258b() + iM55237F2;
                    if (rq2Var.m55258b() == 1768715124) {
                        rq2Var.m55238G(iM55237F2);
                        rq2Var.m55241J(8);
                        ArrayList arrayList = new ArrayList();
                        while (rq2Var.m55237F() < iM55258b3) {
                            InterfaceC9486td interfaceC9486tdM49171c = C8963fc.m49171c(rq2Var, false);
                            if (interfaceC9486tdM49171c != null) {
                                arrayList.add(interfaceC9486tdM49171c);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            c9524ue2 = new C9524ue(arrayList);
                            break;
                        }
                        break;
                    }
                    rq2Var.m55238G(iM55258b3);
                }
                c9524ue = c9524ue.m56547f(c9524ue2);
            } else if (iM55258b2 == 1936553057) {
                rq2Var.m55238G(iM55237F);
                rq2Var.m55241J(12);
                while (rq2Var.m55237F() < iM55258b) {
                    int iM55237F3 = rq2Var.m55237F();
                    int iM55258b4 = rq2Var.m55258b();
                    if (rq2Var.m55258b() == 1935766900) {
                        if (iM55258b4 < 16) {
                            break;
                        }
                        rq2Var.m55241J(4);
                        int i10 = -1;
                        int i11 = 0;
                        for (int i12 = 0; i12 < 2; i12++) {
                            int iM55249R = rq2Var.m55249R();
                            int iM55249R2 = rq2Var.m55249R();
                            if (iM55249R == 0) {
                                i10 = iM55249R2;
                            } else if (iM55249R == 1) {
                                i11 = iM55249R2;
                            }
                        }
                        if (i10 == 12) {
                            iM55262f = 240;
                        } else if (i10 == 13) {
                            iM55262f = UMErrorCode.E_UM_BE_NOT_MAINPROCESS;
                        } else if (i10 == 21 && rq2Var.m55234C() >= 8 && rq2Var.m55237F() + 8 <= iM55258b) {
                            int iM55258b5 = rq2Var.m55258b();
                            int iM55258b6 = rq2Var.m55258b();
                            if (iM55258b5 < 12 || iM55258b6 != 1936877170) {
                                iM55262f = -2147483647;
                            } else {
                                iM55262f = rq2Var.m55262f();
                            }
                        } else {
                            iM55262f = -2147483647;
                        }
                        if (iM55262f == -2147483647) {
                            break;
                        }
                        c9524ue2 = new C9524ue(-9223372036854775807L, new C8961fa(iM55262f, i11));
                        break;
                    }
                    rq2Var.m55238G(iM55237F3 + iM55258b4);
                }
                c9524ue = c9524ue.m56547f(c9524ue2);
            } else if (iM55258b2 == -1451722374) {
                c9524ue = c9524ue.m56547f(m56903h(rq2Var));
            } else if (iM55258b2 == 1667788908) {
                c9524ue = c9524ue.m56547f(m56902g(rq2Var));
            }
            rq2Var.m55238G(iM55258b);
        }
        return c9524ue;
    }

    /* JADX INFO: renamed from: c */
    public static rq3 m56898c(rq2 rq2Var) {
        long jM55260d;
        long jM55260d2;
        rq2Var.m55238G(8);
        if (((rq2Var.m55258b() >> 24) & 255) == 0) {
            jM55260d = rq2Var.m55256Y();
            jM55260d2 = rq2Var.m55256Y();
        } else {
            jM55260d = rq2Var.m55260d();
            jM55260d2 = rq2Var.m55260d();
        }
        return new rq3(jM55260d, jM55260d2, rq2Var.m55256Y());
    }

    /* JADX INFO: renamed from: d */
    public static C9524ue m56899d(nm3 nm3Var) {
        xk3 xk3Var;
        on3 on3VarM53519d = nm3Var.m53519d(1751411826);
        on3 on3VarM53519d2 = nm3Var.m53519d(1801812339);
        on3 on3VarM53519d3 = nm3Var.m53519d(1768715124);
        if (on3VarM53519d != null && on3VarM53519d2 != null && on3VarM53519d3 != null && m56904i(on3VarM53519d.f53983b) == 1835299937) {
            rq2 rq2Var = on3VarM53519d2.f53983b;
            rq2Var.m55238G(12);
            int iM55258b = rq2Var.m55258b();
            String[] strArr = new String[iM55258b];
            for (int i10 = 0; i10 < iM55258b; i10++) {
                int iM55258b2 = rq2Var.m55258b();
                rq2Var.m55241J(4);
                strArr[i10] = rq2Var.m55267k(iM55258b2 - 8, StandardCharsets.UTF_8);
            }
            rq2 rq2Var2 = on3VarM53519d3.f53983b;
            rq2Var2.m55238G(8);
            ArrayList arrayList = new ArrayList();
            while (rq2Var2.m55234C() > 8) {
                int iM55237F = rq2Var2.m55237F() + rq2Var2.m55258b();
                int iM55258b3 = rq2Var2.m55258b() - 1;
                if (iM55258b3 < 0 || iM55258b3 >= iM55258b) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM55258b3).length() + 41);
                    sb2.append("Skipped metadata with unknown key index: ");
                    sb2.append(iM55258b3);
                    t82.m56035c("BoxParsers", sb2.toString());
                } else {
                    String str = strArr[iM55258b3];
                    while (true) {
                        int iM55237F2 = rq2Var2.m55237F();
                        if (iM55237F2 < iM55237F) {
                            int iM55258b4 = rq2Var2.m55258b();
                            if (rq2Var2.m55258b() == 1684108385) {
                                int iM55258b5 = rq2Var2.m55258b();
                                int iM55258b6 = rq2Var2.m55258b();
                                int i11 = iM55258b4 - 16;
                                byte[] bArr = new byte[i11];
                                rq2Var2.m55243L(bArr, 0, i11);
                                try {
                                    xk3Var = new xk3(str, bArr, iM55258b6, iM55258b5);
                                    break;
                                } catch (Exception unused) {
                                    t82.m56035c("MetadataUtil", "Failed to parse metadata entry with key: ".concat(String.valueOf(str)));
                                    xk3Var = null;
                                    break;
                                }
                            }
                            rq2Var2.m55238G(iM55237F2 + iM55258b4);
                        }
                        xk3Var = null;
                        break;
                    }
                    if (xk3Var != null) {
                        arrayList.add(xk3Var);
                    }
                }
                rq2Var2.m55238G(iM55237F);
            }
            if (!arrayList.isEmpty()) {
                return new C9524ue(arrayList);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static void m56900e(rq2 rq2Var) {
        int iM55237F = rq2Var.m55237F();
        rq2Var.m55241J(4);
        if (rq2Var.m55258b() != 1751411826) {
            iM55237F += 4;
        }
        rq2Var.m55238G(iM55237F);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026e  */
    /* JADX WARN: Code duplicated, block: B:103:0x027e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0291  */
    /* JADX WARN: Code duplicated, block: B:109:0x029b  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d7 A[DONT_INVERT, LOOP:14: B:119:0x02d7->B:123:0x02e1, LOOP_START, PHI: r33
      0x02d7: PHI (r33v3 int) = (r33v1 int), (r33v4 int) binds: [B:118:0x02d5, B:123:0x02e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e1 A[LOOP:14: B:119:0x02d7->B:123:0x02e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x02e7 A[EDGE_INSN: B:124:0x02e7->B:125:0x02e8 BREAK  A[LOOP:14: B:119:0x02d7->B:123:0x02e1]] */
    /* JADX WARN: Code duplicated, block: B:126:0x02ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x02ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x02ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x02f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:133:0x0309  */
    /* JADX WARN: Code duplicated, block: B:135:0x0315  */
    /* JADX WARN: Code duplicated, block: B:136:0x0320  */
    /* JADX WARN: Code duplicated, block: B:137:0x032c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0339  */
    /* JADX WARN: Code duplicated, block: B:141:0x0391  */
    /* JADX WARN: Code duplicated, block: B:142:0x0394  */
    /* JADX WARN: Code duplicated, block: B:147:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:154:0x0438  */
    /* JADX WARN: Code duplicated, block: B:156:0x0445  */
    /* JADX WARN: Code duplicated, block: B:183:0x0502  */
    /* JADX WARN: Code duplicated, block: B:196:0x0560  */
    /* JADX WARN: Code duplicated, block: B:197:0x0562  */
    /* JADX WARN: Code duplicated, block: B:201:0x0580  */
    /* JADX WARN: Code duplicated, block: B:203:0x058c  */
    /* JADX WARN: Code duplicated, block: B:206:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:208:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:209:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:221:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:223:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:229:0x0604  */
    /* JADX WARN: Code duplicated, block: B:232:0x060c  */
    /* JADX WARN: Code duplicated, block: B:233:0x060e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0614  */
    /* JADX WARN: Code duplicated, block: B:239:0x0630  */
    /* JADX WARN: Code duplicated, block: B:240:0x0632  */
    /* JADX WARN: Code duplicated, block: B:243:0x0637  */
    /* JADX WARN: Code duplicated, block: B:244:0x063a  */
    /* JADX WARN: Code duplicated, block: B:246:0x063d  */
    /* JADX WARN: Code duplicated, block: B:248:0x0641  */
    /* JADX WARN: Code duplicated, block: B:250:0x0645  */
    /* JADX WARN: Code duplicated, block: B:252:0x0649  */
    /* JADX WARN: Code duplicated, block: B:253:0x064c  */
    /* JADX WARN: Code duplicated, block: B:255:0x064f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0655  */
    /* JADX WARN: Code duplicated, block: B:260:0x0665  */
    /* JADX WARN: Code duplicated, block: B:262:0x0673  */
    /* JADX WARN: Code duplicated, block: B:265:0x0682  */
    /* JADX WARN: Code duplicated, block: B:267:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:269:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:284:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:297:0x05cd A[EDGE_INSN: B:297:0x05cd->B:213:0x05cd BREAK  A[LOOP:6: B:204:0x05b6->B:212:0x05ca], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x05ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x025d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x02df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148 A[LOOP:0: B:63:0x0142->B:65:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0160 A[LOOP:1: B:67:0x015e->B:68:0x0160, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Code duplicated, block: B:73:0x0197 A[LOOP:3: B:72:0x0195->B:73:0x0197, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x020e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0214  */
    /* JADX WARN: Code duplicated, block: B:84:0x021a A[LOOP:12: B:81:0x0212->B:84:0x021a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x024b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x024e A[ADDED_TO_REGION, LOOP:13: B:93:0x024e->B:95:0x0252, LOOP_START, PHI: r11 r23 r33
      0x024e: PHI (r11v12 int) = (r11v2 int), (r11v13 int) binds: [B:91:0x024b, B:95:0x0252] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r23v6 int) = (r23v1 int), (r23v10 int) binds: [B:91:0x024b, B:95:0x0252] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r33v6 int) = (r33v1 int), (r33v7 int) binds: [B:91:0x024b, B:95:0x0252] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x0250 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0252 A[LOOP:13: B:93:0x024e->B:95:0x0252, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v6, types: [int[]] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r28v3, types: [int[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r28v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX INFO: renamed from: f */
    public static C8778ad m56901f(C9634xc c9634xc, nm3 nm3Var, C9516u6 c9516u6, boolean z10) throws C8896dj {
        InterfaceC9297ob c9484tb;
        boolean z11;
        int iM55264h;
        int iM55264h2;
        int iM55264h3;
        int i10;
        boolean z12;
        ArrayList arrayList;
        ?? r30;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        rq2 rq2Var;
        ?? r10;
        int i11;
        int iM55264h4;
        long j10;
        long j11;
        long j12;
        int i12;
        int iM55264h5;
        int iM55264h6;
        int i13;
        int iM55258b;
        InterfaceC9297ob interfaceC9297ob;
        int i14;
        int i15;
        int i16;
        int iM55258b2;
        long[] jArr3;
        long[] jArrCopyOf;
        int[] iArr2;
        ?? CopyOf;
        ?? r15;
        long j13;
        boolean z13;
        int i17;
        int i18;
        int i19;
        boolean z14;
        int i20;
        int i21;
        long[] jArr4;
        long j14;
        String str;
        long j15;
        boolean zM51758a;
        int i22;
        int i23;
        int iZzc;
        int i24;
        long j16;
        int[] iArr3;
        ?? r28;
        int i25;
        long j17;
        long j18;
        long jM52702W;
        int[] iArrM49199e;
        dd4 dd4Var;
        long j19;
        long j20;
        long j21;
        long[] jArr5;
        int i26;
        boolean z15;
        int[] iArr4;
        int[] iArr5;
        dd4 dd4Var2;
        int i27;
        int i28;
        boolean z16;
        int i29;
        int[] iArr6;
        ArrayList arrayList2;
        int i30;
        boolean z17;
        boolean z18;
        long[] jArr6;
        int[] iArr7;
        ?? r11;
        ArrayList arrayList3;
        long[] jArr7;
        int i31;
        boolean z19;
        long jM48187c;
        long jM48187c2;
        int i32;
        int i33;
        long[] jArr8;
        int i34;
        long jM52702W2;
        boolean z20;
        int[] iArr8;
        long jM48187c3;
        int i35;
        long jM52702W3;
        int iM52696Q;
        int i36;
        int i37;
        int i38;
        int i39;
        boolean z21;
        boolean z22;
        int length;
        long jM52702W4;
        int i40;
        long[] jArr9;
        int[] iArr9;
        long j22;
        int iMax;
        int i41;
        int i42;
        long[] jArr10;
        int[] iArr10;
        int i43;
        int i44;
        int i45;
        int i46;
        long j23;
        int iMax2;
        int i47;
        int i48;
        C9634xc c9634xcM57342r = c9634xc;
        on3 on3VarM53519d = nm3Var.m53519d(1937011578);
        if (on3VarM53519d != null) {
            c9484tb = new C9446sb(on3VarM53519d, c9634xcM57342r.f59683g);
        } else {
            on3 on3VarM53519d2 = nm3Var.m53519d(1937013298);
            if (on3VarM53519d2 == null) {
                throw C8896dj.m48237b("Track has no sample table size information", null);
            }
            c9484tb = new C9484tb(on3VarM53519d2);
        }
        int iMo53780k = c9484tb.mo53780k();
        if (iMo53780k == 0) {
            return new C8778ad(c9634xcM57342r, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
        }
        if (c9634xcM57342r.f59678b == 2) {
            long j24 = c9634xcM57342r.f59682f;
            if (j24 > 0) {
                gt5 gt5VarM52485a = c9634xcM57342r.f59683g.m52485a();
                gt5VarM52485a.m49960F0(iMo53780k / (j24 / 1000000.0f));
                lv5 lv5VarM50013q = gt5VarM52485a.m50013q();
                C9597wc c9597wc = new C9597wc(c9634xcM57342r, null);
                c9597wc.m57334j(lv5VarM50013q);
                c9634xcM57342r = c9597wc.m57342r();
            }
        }
        on3 on3VarM53519d3 = nm3Var.m53519d(1937007471);
        if (on3VarM53519d3 == null) {
            on3VarM53519d3 = nm3Var.m53519d(1668232756);
            on3VarM53519d3.getClass();
            z11 = true;
        } else {
            z11 = false;
        }
        on3 on3VarM53519d4 = nm3Var.m53519d(1937011555);
        on3VarM53519d4.getClass();
        rq2 rq2Var2 = on3VarM53519d4.f53983b;
        on3 on3VarM53519d5 = nm3Var.m53519d(1937011827);
        on3VarM53519d5.getClass();
        rq2 rq2Var3 = on3VarM53519d5.f53983b;
        on3 on3VarM53519d6 = nm3Var.m53519d(1937011571);
        rq2 rq2Var4 = on3VarM53519d6 != null ? on3VarM53519d6.f53983b : null;
        on3 on3VarM53519d7 = nm3Var.m53519d(1668576371);
        rq2 rq2Var5 = on3VarM53519d7 != null ? on3VarM53519d7.f53983b : null;
        C9147kb c9147kb = new C9147kb(rq2Var2, on3VarM53519d3.f53983b, z11);
        rq2Var3.m55238G(12);
        int iM55264h7 = rq2Var3.m55264h() - 1;
        int iM55264h8 = rq2Var3.m55264h();
        int iM55264h9 = rq2Var3.m55264h();
        if (rq2Var5 != null) {
            rq2Var5.m55238G(12);
            iM55264h = rq2Var5.m55264h();
        } else {
            iM55264h = 0;
        }
        if (rq2Var4 != null) {
            rq2Var4.m55238G(12);
            iM55264h3 = rq2Var4.m55264h();
            if (iM55264h3 > 0) {
                iM55264h2 = rq2Var4.m55264h() - 1;
            } else {
                rq2Var4 = null;
                iM55264h2 = -1;
            }
        } else {
            iM55264h2 = -1;
            iM55264h3 = 0;
        }
        int iMo53781p = c9484tb.mo53781p();
        lv5 lv5Var = c9634xcM57342r.f59683g;
        if (iMo53781p != -1) {
            String str2 = lv5Var.f52281p;
            if (("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && iM55264h7 == 0) {
                z12 = iM55264h == 0 && iM55264h3 == 0;
                i10 = 0;
            }
            arrayList = new ArrayList();
            if (rq2Var4 == null) {
                r30 = 1;
            } else {
                r30 = 0;
            }
            if (z12) {
                i40 = c9147kb.f51279a;
                jArr9 = new long[i40];
                iArr9 = new int[i40];
                while (c9147kb.m51758a()) {
                    int i49 = c9147kb.f51280b;
                    jArr9[i49] = c9147kb.f51282d;
                    iArr9[i49] = c9147kb.f51281c;
                }
                j22 = iM55264h9;
                iMax = Math.max(1, 8192 / iMo53781p);
                i42 = 0;
                for (i41 = 0; i41 < i40; i41++) {
                    int i50 = iArr9[i41];
                    String str3 = m93.f52494a;
                    i42 += ((i50 + iMax) - 1) / iMax;
                }
                jArr10 = new long[i42];
                iArr2 = new int[i42];
                jArr4 = new long[i42];
                iArr10 = new int[i42];
                i43 = 0;
                i44 = 0;
                i45 = 0;
                i16 = 0;
                i46 = 0;
                while (i43 < i40) {
                    int i51 = iArr9[i43];
                    j23 = jArr9[i43];
                    int i52 = i46;
                    int i53 = i40;
                    iMax2 = i16;
                    i47 = i52;
                    int i54 = i43;
                    i48 = i51;
                    while (i48 > 0) {
                        int iMin = Math.min(iMax, i48);
                        jArr10[i47] = j23;
                        int i55 = i48;
                        int i56 = iMo53781p * iMin;
                        iArr2[i47] = i56;
                        iMax2 = Math.max(iMax2, i56);
                        jArr4[i47] = ((long) i44) * j22;
                        iArr10[i47] = 1;
                        j23 += (long) iArr2[i47];
                        i44 += iMin;
                        i47++;
                        i45 += i56;
                        i48 = i55 - iMin;
                        iMax = iMax;
                    }
                    int i57 = iMax;
                    i43 = i54 + 1;
                    int i58 = i47;
                    i16 = iMax2;
                    i40 = i53;
                    i46 = i58;
                    iMax = i57;
                }
                j13 = j22 * ((long) i44);
                j14 = i45;
                jArr3 = jArr10;
                i21 = i42;
                r15 = iArr10;
            } else {
                jArr = new long[iMo53780k];
                iArr = new int[iMo53780k];
                jArr2 = new long[iMo53780k];
                rq2Var = rq2Var5;
                r10 = new int[iMo53780k];
                i11 = iM55264h3;
                iM55264h4 = iM55264h8;
                j10 = 0;
                j11 = 0;
                j12 = 0;
                i12 = iM55264h;
                iM55264h5 = iM55264h2;
                iM55264h6 = 0;
                i13 = 0;
                iM55258b = iM55264h9;
                interfaceC9297ob = c9484tb;
                i14 = i10;
                i15 = 0;
                i16 = 0;
                iM55258b2 = 0;
                while (true) {
                    if (i15 < iMo53780k) {
                        jArr3 = jArr;
                        jArrCopyOf = jArr2;
                        iArr2 = iArr;
                        CopyOf = r10;
                        break;
                    }
                    j15 = j10;
                    zM51758a = true;
                    while (true) {
                        if (i13 != 0) {
                            i22 = i13;
                            break;
                        }
                        zM51758a = c9147kb.m51758a();
                        if (zM51758a) {
                            i22 = 0;
                            break;
                        }
                        j15 = c9147kb.f51282d;
                        i13 = c9147kb.f51281c;
                        iMo53780k = iMo53780k;
                    }
                    i23 = iMo53780k;
                    if (!zM51758a) {
                        t82.m56035c("BoxParsers", "Unexpected end of chunk data");
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr, i15);
                        int[] iArrCopyOf = Arrays.copyOf(iArr, i15);
                        jArrCopyOf = Arrays.copyOf(jArr2, i15);
                        jArr3 = jArrCopyOf2;
                        iArr2 = iArrCopyOf;
                        iMo53780k = i15;
                        CopyOf = Arrays.copyOf((int[]) r10, i15);
                        break;
                    }
                    if (rq2Var != null) {
                        while (iM55264h6 == 0) {
                            if (i12 > 0) {
                                iM55264h6 = 0;
                                break;
                            }
                            i12--;
                            iM55264h6 = rq2Var.m55264h();
                            iM55258b2 = rq2Var.m55258b();
                        }
                        iM55264h6--;
                    }
                    iZzc = interfaceC9297ob.zzc();
                    int[] iArr11 = iArr;
                    C9147kb c9147kb2 = c9147kb;
                    long j25 = iZzc;
                    j12 += j25;
                    if (iZzc > i16) {
                        i16 = iZzc;
                    }
                    jArr[i15] = j15;
                    iArr11[i15] = iZzc;
                    int i59 = i22;
                    jArr2[i15] = j11 + ((long) iM55258b2);
                    r10[i15] = r30;
                    if (i15 == iM55264h5) {
                        r10[i15] = 1;
                        arrayList.add(Integer.valueOf(i15));
                    }
                    if (rq2Var4 != null && i15 == iM55264h5) {
                        i24 = i11 - 1;
                        if (i24 > 0) {
                            i11 = i24;
                            iM55264h5 = rq2Var4.m55264h() - 1;
                        } else {
                            i11 = i24;
                        }
                    }
                    j11 += (long) iM55258b;
                    iM55264h4--;
                    if (iM55264h4 != 0) {
                        if (i14 > 0) {
                            i14--;
                            iM55264h4 = rq2Var3.m55264h();
                            iM55258b = rq2Var3.m55258b();
                        } else {
                            iM55264h4 = 0;
                        }
                    }
                    long j26 = j15 + j25;
                    i13 = i59 - 1;
                    i15++;
                    c9147kb = c9147kb2;
                    iArr = iArr11;
                    iMo53780k = i23;
                    j10 = j26;
                }
                r15 = CopyOf;
                j13 = j11 + ((long) iM55258b2);
                if (rq2Var != null) {
                    z13 = true;
                    break;
                }
                while (true) {
                    if (i12 > 0) {
                        z13 = true;
                        break;
                    }
                    if (rq2Var.m55264h() != 0) {
                        z13 = false;
                        break;
                    }
                    rq2Var.m55258b();
                    i12--;
                }
                if (i11 == 0) {
                    if (iM55264h4 == 0) {
                        i17 = i14;
                        i18 = i13;
                        i19 = iM55264h4;
                    } else if (i13 == 0) {
                        i17 = i14;
                        i18 = i13;
                        i19 = 0;
                    } else if (i14 == 0) {
                        if (iM55264h6 == 0) {
                            i19 = 0;
                            i18 = 0;
                            i17 = 0;
                        } else if (z13) {
                            iMo53780k = iMo53780k;
                            jArrCopyOf = jArrCopyOf;
                        } else {
                            iMo53780k = iMo53780k;
                            jArrCopyOf = jArrCopyOf;
                            i20 = 0;
                            i19 = 0;
                            z14 = false;
                            i18 = 0;
                            i17 = 0;
                            iM55264h6 = 0;
                        }
                        i21 = iMo53780k;
                        jArr4 = jArrCopyOf;
                        j14 = j12;
                    } else {
                        i17 = i14;
                        i19 = 0;
                        i18 = 0;
                    }
                    z14 = z13;
                    i20 = 0;
                } else {
                    iMo53780k = iMo53780k;
                    jArrCopyOf = jArrCopyOf;
                    i17 = i14;
                    iM55264h6 = iM55264h6;
                    i18 = i13;
                    i19 = iM55264h4;
                    z14 = z13;
                    i20 = i11;
                }
                int i60 = c9634xcM57342r.f59677a;
                int length2 = String.valueOf(i60).length() + 66 + String.valueOf(i20).length() + 35 + String.valueOf(i19).length() + 26 + String.valueOf(i18).length() + 33 + String.valueOf(i17).length() + 36;
                int length3 = String.valueOf(iM55264h6).length();
                if (true != z14) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                StringBuilder sb2 = new StringBuilder(length2 + length3 + str.length());
                sb2.append("Inconsistent stbl box for track ");
                sb2.append(i60);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(i20);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i19);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i18);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i17);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(iM55264h6);
                sb2.append(str);
                t82.m56035c("BoxParsers", sb2.toString());
                i21 = iMo53780k;
                jArr4 = jArrCopyOf;
                j14 = j12;
            }
            j16 = j13;
            iArr3 = iArr2;
            r28 = r15;
            i25 = i16;
            j17 = c9634xcM57342r.f59682f;
            if (j17 > 0) {
                jM52702W4 = m93.m52702W(j14 * 8, 1000000L, j17, RoundingMode.HALF_DOWN);
                if (jM52702W4 > 0 && jM52702W4 < 2147483647L) {
                    gt5 gt5VarM52485a2 = lv5Var.m52485a();
                    gt5VarM52485a2.m50010o0((int) jM52702W4);
                    lv5 lv5VarM50013q2 = gt5VarM52485a2.m50013q();
                    C9597wc c9597wc2 = new C9597wc(c9634xcM57342r, null);
                    c9597wc2.m57334j(lv5VarM50013q2);
                    c9634xcM57342r = c9597wc2.m57342r();
                }
            }
            j18 = c9634xcM57342r.f59679c;
            RoundingMode roundingMode = RoundingMode.DOWN;
            jM52702W = m93.m52702W(j16, 1000000L, j18, roundingMode);
            iArrM49199e = fd4.m49199e(arrayList);
            dd4Var = c9634xcM57342r.f59685i;
            if (dd4Var == null) {
                m93.m52703X(jArr4, 1000000L, j18);
                return new C8778ad(c9634xcM57342r, jArr3, iArr3, i25, jArr4, r28, iArrM49199e, r30, jM52702W, i21);
            }
            if (dd4Var.m48186b() == 1 || c9634xcM57342r.f59678b != 1 || (length = jArr4.length) < 2) {
                j19 = j16;
                j20 = j18;
            } else {
                dd4 dd4Var3 = c9634xcM57342r.f59686j;
                dd4Var3.getClass();
                long jM48187c4 = dd4Var3.m48187c(0);
                long jM48187c5 = dd4Var.m48187c(0);
                long j27 = c9634xcM57342r.f59680d;
                long jM52702W5 = jM48187c4 + m93.m52702W(jM48187c5, j18, j27, roundingMode);
                int i61 = length - 1;
                int iMax3 = Math.max(0, Math.min(4, i61));
                int iMax4 = Math.max(0, Math.min(length - 4, i61));
                if (jArr4[0] > jM48187c4 || jM48187c4 >= jArr4[iMax3] || jArr4[iMax4] >= jM52702W5 || jM52702W5 > 2 + j16) {
                    j19 = j16;
                    j20 = j18;
                } else {
                    long jMax = Math.max(0L, j16 - jM52702W5);
                    long j28 = jM48187c4 - jArr4[0];
                    long j29 = c9634xcM57342r.f59683g.f52258K;
                    long jM52702W6 = m93.m52702W(j28, j29, j18, roundingMode);
                    long jM52702W7 = m93.m52702W(jMax, j29, j18, roundingMode);
                    j19 = j16;
                    j20 = j18;
                    if (jM52702W6 != 0) {
                        if (jM52702W6 <= 2147483647L && jM52702W7 <= 2147483647L) {
                            c9516u6.f57785a = (int) jM52702W6;
                            c9516u6.f57786b = (int) jM52702W7;
                            m93.m52703X(jArr4, 1000000L, j20);
                            return new C8778ad(c9634xcM57342r, jArr3, iArr3, i25, jArr4, r28, iArrM49199e, r30, m93.m52702W(dd4Var.m48187c(0), 1000000L, j27, roundingMode), i21);
                        }
                    } else if (jM52702W7 != 0) {
                        jM52702W6 = 0;
                        if (jM52702W6 <= 2147483647L) {
                            c9516u6.f57785a = (int) jM52702W6;
                            c9516u6.f57786b = (int) jM52702W7;
                            m93.m52703X(jArr4, 1000000L, j20);
                            return new C8778ad(c9634xcM57342r, jArr3, iArr3, i25, jArr4, r28, iArrM49199e, r30, m93.m52702W(dd4Var.m48187c(0), 1000000L, j27, roundingMode), i21);
                        }
                    }
                }
            }
            if (dd4Var.m48186b() != 1 && dd4Var.m48187c(0) == 0) {
                dd4 dd4Var4 = c9634xcM57342r.f59686j;
                dd4Var4.getClass();
                long jM48187c6 = dd4Var4.m48187c(0);
                int i62 = 0;
                while (i62 < jArr4.length) {
                    long j30 = j20;
                    jArr4[i62] = m93.m52702W(jArr4[i62] - jM48187c6, 1000000L, j30, RoundingMode.DOWN);
                    i62++;
                    j20 = j30;
                }
                return new C8778ad(c9634xcM57342r, jArr3, iArr3, i25, jArr4, r28, iArrM49199e, r30, m93.m52702W(j19 - jM48187c6, 1000000L, j20, RoundingMode.DOWN), i21);
            }
            j21 = j20;
            jArr5 = jArr3;
            i26 = i21;
            if (c9634xcM57342r.f59678b == 1) {
                z15 = true;
            } else {
                z15 = false;
            }
            iArr4 = new int[dd4Var.m48186b()];
            iArr5 = new int[dd4Var.m48186b()];
            dd4Var2 = c9634xcM57342r.f59686j;
            dd4Var2.getClass();
            i27 = 0;
            i28 = 0;
            z16 = false;
            i29 = 0;
            while (i28 < dd4Var.m48186b()) {
                iArr8 = iArr5;
                jM48187c3 = dd4Var2.m48187c(i28);
                if (jM48187c3 != -1) {
                    i35 = i28;
                    boolean z23 = z16;
                    long j31 = j21;
                    j21 = j31;
                    jM52702W3 = m93.m52702W(dd4Var.m48187c(i28), j31, c9634xcM57342r.f59680d, RoundingMode.DOWN) + jM48187c3;
                    iArr4[i35] = m93.m52694O(jArr4, jM48187c3, true, true);
                    iM52696Q = m93.m52696Q(jArr4, jM52702W3, z15, false);
                    i36 = iM52696Q - 1;
                    i37 = 0;
                    while (iM52696Q < jArr4.length) {
                        if (jArr4[iM52696Q] < jM52702W3) {
                            i37++;
                            if (i37 > c9634xcM57342r.f59683g.f52283r) {
                                break;
                            }
                        } else {
                            i36 = iM52696Q;
                        }
                        iM52696Q++;
                    }
                    iArr8[i35] = i36 + 1;
                    i38 = iArr4[i35];
                    while (true) {
                        i39 = iArr4[i35];
                        if (i39 > 0 || (r28[i39] & 1) != 0) {
                            break;
                            break;
                        }
                        iArr4[i35] = i39 - 1;
                    }
                    if (i39 == 0) {
                        z21 = false;
                        if ((r28[0] & 1) == 0) {
                            iArr4[i35] = i38;
                            while (true) {
                                i39 = iArr4[i35];
                                if (i39 >= iArr8[i35] || (r28[i39] & 1) != 0) {
                                    break;
                                }
                                iArr4[i35] = i39 + 1;
                            }
                        }
                    } else {
                        z21 = false;
                    }
                    int i63 = iArr8[i35];
                    i27 += i63 - i39;
                    if (i29 != i39) {
                        z22 = true;
                    } else {
                        z22 = z21;
                    }
                    i29 = i63;
                    z16 = z23 | z22;
                } else {
                    i35 = i28;
                }
                i28 = i35 + 1;
                arrayList = arrayList;
                iArr5 = iArr8;
                z15 = z15;
            }
            iArr6 = iArr5;
            boolean z24 = z16;
            arrayList2 = arrayList;
            i30 = 0;
            if (i27 != i26) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = z24 | z17;
            if (z18) {
                jArr6 = new long[i27];
            } else {
                jArr6 = jArr5;
            }
            if (z18) {
                iArr7 = new int[i27];
            } else {
                iArr7 = iArr3;
            }
            if (true == z18) {
                i25 = 0;
            }
            if (z18) {
                r11 = new int[i27];
            } else {
                r11 = r28;
            }
            if (z18) {
                arrayList3 = new ArrayList();
            } else {
                arrayList3 = arrayList2;
            }
            jArr7 = new long[i27];
            i31 = 0;
            z19 = false;
            jM48187c = 0;
            while (i31 < dd4Var.m48186b()) {
                jM48187c2 = dd4Var2.m48187c(i31);
                i32 = iArr4[i31];
                dd4 dd4Var5 = dd4Var2;
                i33 = iArr6[i31];
                jArr8 = jArr7;
                if (z18) {
                    int i64 = i33 - i32;
                    System.arraycopy(jArr5, i32, jArr6, i30, i64);
                    System.arraycopy(iArr3, i32, iArr7, i30, i64);
                    System.arraycopy(r28, i32, r11, i30, i64);
                }
                i34 = i25;
                while (i32 < i33) {
                    int i65 = i30;
                    int i66 = i33;
                    long j32 = c9634xcM57342r.f59680d;
                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                    long jM52702W8 = m93.m52702W(jM48187c, 1000000L, j32, roundingMode2);
                    jM52702W2 = m93.m52702W(jArr4[i32] - jM48187c2, 1000000L, j21, roundingMode2);
                    if (jM52702W2 < 0) {
                        z20 = false;
                    } else {
                        z20 = true;
                    }
                    z19 = (!z20) | z19;
                    jArr8[i65] = jM52702W8 + jM52702W2;
                    if (z18 && iArr7[i65] > i34) {
                        i34 = iArr3[i32];
                    }
                    if (!z18 && r30 == 0 && (r11[i65] & 1) != 0) {
                        arrayList3.add(Integer.valueOf(i65));
                    }
                    i30 = i65 + 1;
                    i32++;
                    i33 = i66;
                }
                jM48187c += dd4Var.m48187c(i31);
                i31++;
                i30 = i30;
                i25 = i34;
                dd4Var2 = dd4Var5;
                jArr7 = jArr8;
            }
            long[] jArr11 = jArr7;
            long jM52702W9 = m93.m52702W(jM48187c, 1000000L, c9634xcM57342r.f59680d, RoundingMode.DOWN);
            if (z19) {
                gt5 gt5VarM52485a3 = c9634xcM57342r.f59683g.m52485a();
                gt5VarM52485a3.m49950A0(true);
                lv5 lv5VarM50013q3 = gt5VarM52485a3.m50013q();
                C9597wc c9597wc3 = new C9597wc(c9634xcM57342r, null);
                c9597wc3.m57334j(lv5VarM50013q3);
                c9634xcM57342r = c9597wc3.m57342r();
            }
            return new C8778ad(c9634xcM57342r, jArr6, iArr7, i25, jArr11, r11, fd4.m49199e(arrayList3), r30, jM52702W9, jArr6.length);
        }
        i10 = iM55264h7;
        z12 = false;
        arrayList = new ArrayList();
        if (rq2Var4 == null) {
            r30 = 1;
        } else {
            r30 = 0;
        }
        if (z12) {
            i40 = c9147kb.f51279a;
            jArr9 = new long[i40];
            iArr9 = new int[i40];
            while (c9147kb.m51758a()) {
                int i410 = c9147kb.f51280b;
                jArr9[i410] = c9147kb.f51282d;
                iArr9[i410] = c9147kb.f51281c;
            }
            j22 = iM55264h9;
            iMax = Math.max(1, 8192 / iMo53781p);
            i42 = 0;
            while (i41 < i40) {
                int i510 = iArr9[i41];
                String str4 = m93.f52494a;
                i42 += ((i510 + iMax) - 1) / iMax;
            }
            jArr10 = new long[i42];
            iArr2 = new int[i42];
            jArr4 = new long[i42];
            iArr10 = new int[i42];
            i43 = 0;
            i44 = 0;
            i45 = 0;
            i16 = 0;
            i46 = 0;
            while (i43 < i40) {
                int i511 = iArr9[i43];
                j23 = jArr9[i43];
                int i512 = i46;
                int i513 = i40;
                iMax2 = i16;
                i47 = i512;
                int i514 = i43;
                i48 = i511;
                while (i48 > 0) {
                    int iMin2 = Math.min(iMax, i48);
                    jArr10[i47] = j23;
                    int i515 = i48;
                    int i516 = iMo53781p * iMin2;
                    iArr2[i47] = i516;
                    iMax2 = Math.max(iMax2, i516);
                    jArr4[i47] = ((long) i44) * j22;
                    iArr10[i47] = 1;
                    j23 += (long) iArr2[i47];
                    i44 += iMin2;
                    i47++;
                    i45 += i516;
                    i48 = i515 - iMin2;
                    iMax = iMax;
                }
                int i517 = iMax;
                i43 = i514 + 1;
                int i518 = i47;
                i16 = iMax2;
                i40 = i513;
                i46 = i518;
                iMax = i517;
            }
            j13 = j22 * ((long) i44);
            j14 = i45;
            jArr3 = jArr10;
            i21 = i42;
            r15 = iArr10;
        } else {
            jArr = new long[iMo53780k];
            iArr = new int[iMo53780k];
            jArr2 = new long[iMo53780k];
            rq2Var = rq2Var5;
            r10 = new int[iMo53780k];
            i11 = iM55264h3;
            iM55264h4 = iM55264h8;
            j10 = 0;
            j11 = 0;
            j12 = 0;
            i12 = iM55264h;
            iM55264h5 = iM55264h2;
            iM55264h6 = 0;
            i13 = 0;
            iM55258b = iM55264h9;
            interfaceC9297ob = c9484tb;
            i14 = i10;
            i15 = 0;
            i16 = 0;
            iM55258b2 = 0;
            while (true) {
                if (i15 < iMo53780k) {
                    jArr3 = jArr;
                    jArrCopyOf = jArr2;
                    iArr2 = iArr;
                    CopyOf = r10;
                    break;
                }
                j15 = j10;
                zM51758a = true;
                while (true) {
                    if (i13 != 0) {
                        i22 = i13;
                        break;
                    }
                    zM51758a = c9147kb.m51758a();
                    if (zM51758a) {
                        i22 = 0;
                        break;
                    }
                    j15 = c9147kb.f51282d;
                    i13 = c9147kb.f51281c;
                    iMo53780k = iMo53780k;
                }
                i23 = iMo53780k;
                if (!zM51758a) {
                    t82.m56035c("BoxParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf3 = Arrays.copyOf(jArr, i15);
                    int[] iArrCopyOf2 = Arrays.copyOf(iArr, i15);
                    jArrCopyOf = Arrays.copyOf(jArr2, i15);
                    jArr3 = jArrCopyOf3;
                    iArr2 = iArrCopyOf2;
                    iMo53780k = i15;
                    CopyOf = Arrays.copyOf((int[]) r10, i15);
                    break;
                }
                if (rq2Var != null) {
                    while (iM55264h6 == 0) {
                        if (i12 > 0) {
                            iM55264h6 = 0;
                            break;
                        }
                        i12--;
                        iM55264h6 = rq2Var.m55264h();
                        iM55258b2 = rq2Var.m55258b();
                    }
                    iM55264h6--;
                }
                iZzc = interfaceC9297ob.zzc();
                int[] iArr12 = iArr;
                C9147kb c9147kb3 = c9147kb;
                long j210 = iZzc;
                j12 += j210;
                if (iZzc > i16) {
                    i16 = iZzc;
                }
                jArr[i15] = j15;
                iArr12[i15] = iZzc;
                int i519 = i22;
                jArr2[i15] = j11 + ((long) iM55258b2);
                r10[i15] = r30;
                if (i15 == iM55264h5) {
                    r10[i15] = 1;
                    arrayList.add(Integer.valueOf(i15));
                }
                if (rq2Var4 != null) {
                    i24 = i11 - 1;
                    if (i24 > 0) {
                        i11 = i24;
                        iM55264h5 = rq2Var4.m55264h() - 1;
                    } else {
                        i11 = i24;
                    }
                }
                j11 += (long) iM55258b;
                iM55264h4--;
                if (iM55264h4 != 0) {
                    if (i14 > 0) {
                        i14--;
                        iM55264h4 = rq2Var3.m55264h();
                        iM55258b = rq2Var3.m55258b();
                    } else {
                        iM55264h4 = 0;
                    }
                }
                long j211 = j15 + j210;
                i13 = i519 - 1;
                i15++;
                c9147kb = c9147kb3;
                iArr = iArr12;
                iMo53780k = i23;
                j10 = j211;
            }
            r15 = CopyOf;
            j13 = j11 + ((long) iM55258b2);
            if (rq2Var != null) {
                z13 = true;
                break;
            }
            while (true) {
                if (i12 > 0) {
                    z13 = true;
                    break;
                }
                if (rq2Var.m55264h() != 0) {
                    z13 = false;
                    break;
                }
                rq2Var.m55258b();
                i12--;
            }
            if (i11 == 0) {
                if (iM55264h4 == 0) {
                    i17 = i14;
                    i18 = i13;
                    i19 = iM55264h4;
                } else if (i13 == 0) {
                    i17 = i14;
                    i18 = i13;
                    i19 = 0;
                } else if (i14 == 0) {
                    if (iM55264h6 == 0) {
                        i19 = 0;
                        i18 = 0;
                        i17 = 0;
                    } else if (z13) {
                        iMo53780k = iMo53780k;
                        jArrCopyOf = jArrCopyOf;
                        i20 = 0;
                        i19 = 0;
                        z14 = false;
                        i18 = 0;
                        i17 = 0;
                        iM55264h6 = 0;
                    } else {
                        iMo53780k = iMo53780k;
                        jArrCopyOf = jArrCopyOf;
                    }
                    i21 = iMo53780k;
                    jArr4 = jArrCopyOf;
                    j14 = j12;
                } else {
                    i17 = i14;
                    i19 = 0;
                    i18 = 0;
                }
                z14 = z13;
                i20 = 0;
            } else {
                iMo53780k = iMo53780k;
                jArrCopyOf = jArrCopyOf;
                i17 = i14;
                iM55264h6 = iM55264h6;
                i18 = i13;
                i19 = iM55264h4;
                z14 = z13;
                i20 = i11;
            }
            int i67 = c9634xcM57342r.f59677a;
            int length4 = String.valueOf(i67).length() + 66 + String.valueOf(i20).length() + 35 + String.valueOf(i19).length() + 26 + String.valueOf(i18).length() + 33 + String.valueOf(i17).length() + 36;
            int length5 = String.valueOf(iM55264h6).length();
            if (true != z14) {
                str = ", ctts invalid";
            } else {
                str = "";
            }
            StringBuilder sb3 = new StringBuilder(length4 + length5 + str.length());
            sb3.append("Inconsistent stbl box for track ");
            sb3.append(i67);
            sb3.append(": remainingSynchronizationSamples ");
            sb3.append(i20);
            sb3.append(", remainingSamplesAtTimestampDelta ");
            sb3.append(i19);
            sb3.append(", remainingSamplesInChunk ");
            sb3.append(i18);
            sb3.append(", remainingTimestampDeltaChanges ");
            sb3.append(i17);
            sb3.append(", remainingSamplesAtTimestampOffset ");
            sb3.append(iM55264h6);
            sb3.append(str);
            t82.m56035c("BoxParsers", sb3.toString());
            i21 = iMo53780k;
            jArr4 = jArrCopyOf;
            j14 = j12;
        }
        j16 = j13;
        iArr3 = iArr2;
        r28 = r15;
        i25 = i16;
        j17 = c9634xcM57342r.f59682f;
        if (j17 > 0) {
            jM52702W4 = m93.m52702W(j14 * 8, 1000000L, j17, RoundingMode.HALF_DOWN);
            if (jM52702W4 > 0) {
                gt5 gt5VarM52485a4 = lv5Var.m52485a();
                gt5VarM52485a4.m50010o0((int) jM52702W4);
                lv5 lv5VarM50013q4 = gt5VarM52485a4.m50013q();
                C9597wc c9597wc4 = new C9597wc(c9634xcM57342r, null);
                c9597wc4.m57334j(lv5VarM50013q4);
                c9634xcM57342r = c9597wc4.m57342r();
            }
        }
        j18 = c9634xcM57342r.f59679c;
        RoundingMode roundingMode3 = RoundingMode.DOWN;
        jM52702W = m93.m52702W(j16, 1000000L, j18, roundingMode3);
        iArrM49199e = fd4.m49199e(arrayList);
        dd4Var = c9634xcM57342r.f59685i;
        if (dd4Var == null) {
            m93.m52703X(jArr4, 1000000L, j18);
            return new C8778ad(c9634xcM57342r, jArr3, iArr3, i25, jArr4, r28, iArrM49199e, r30, jM52702W, i21);
        }
        if (dd4Var.m48186b() == 1) {
            j19 = j16;
            j20 = j18;
        } else {
            j19 = j16;
            j20 = j18;
        }
        if (dd4Var.m48186b() != 1) {
        }
        j21 = j20;
        jArr5 = jArr3;
        i26 = i21;
        if (c9634xcM57342r.f59678b == 1) {
            z15 = true;
        } else {
            z15 = false;
        }
        iArr4 = new int[dd4Var.m48186b()];
        iArr5 = new int[dd4Var.m48186b()];
        dd4Var2 = c9634xcM57342r.f59686j;
        dd4Var2.getClass();
        i27 = 0;
        i28 = 0;
        z16 = false;
        i29 = 0;
        while (i28 < dd4Var.m48186b()) {
            iArr8 = iArr5;
            jM48187c3 = dd4Var2.m48187c(i28);
            if (jM48187c3 != -1) {
                i35 = i28;
                boolean z25 = z16;
                long j33 = j21;
                j21 = j33;
                jM52702W3 = m93.m52702W(dd4Var.m48187c(i28), j33, c9634xcM57342r.f59680d, RoundingMode.DOWN) + jM48187c3;
                iArr4[i35] = m93.m52694O(jArr4, jM48187c3, true, true);
                iM52696Q = m93.m52696Q(jArr4, jM52702W3, z15, false);
                i36 = iM52696Q - 1;
                i37 = 0;
                while (iM52696Q < jArr4.length) {
                    if (jArr4[iM52696Q] < jM52702W3) {
                        i37++;
                        if (i37 > c9634xcM57342r.f59683g.f52283r) {
                            break;
                            break;
                        }
                    } else {
                        i36 = iM52696Q;
                    }
                    iM52696Q++;
                }
                iArr8[i35] = i36 + 1;
                i38 = iArr4[i35];
                while (true) {
                    i39 = iArr4[i35];
                    if (i39 > 0) {
                        break;
                    }
                    iArr4[i35] = i39 - 1;
                }
                if (i39 == 0) {
                    z21 = false;
                    if ((r28[0] & 1) == 0) {
                        iArr4[i35] = i38;
                        while (true) {
                            i39 = iArr4[i35];
                            if (i39 >= iArr8[i35]) {
                                break;
                            }
                            break;
                            break;
                            iArr4[i35] = i39 + 1;
                        }
                    }
                } else {
                    z21 = false;
                }
                int i68 = iArr8[i35];
                i27 += i68 - i39;
                if (i29 != i39) {
                    z22 = true;
                } else {
                    z22 = z21;
                }
                i29 = i68;
                z16 = z25 | z22;
            } else {
                i35 = i28;
            }
            i28 = i35 + 1;
            arrayList = arrayList;
            iArr5 = iArr8;
            z15 = z15;
        }
        iArr6 = iArr5;
        boolean z26 = z16;
        arrayList2 = arrayList;
        i30 = 0;
        if (i27 != i26) {
            z17 = true;
        } else {
            z17 = false;
        }
        z18 = z26 | z17;
        if (z18) {
            jArr6 = new long[i27];
        } else {
            jArr6 = jArr5;
        }
        if (z18) {
            iArr7 = new int[i27];
        } else {
            iArr7 = iArr3;
        }
        if (true == z18) {
            i25 = 0;
        }
        if (z18) {
            r11 = new int[i27];
        } else {
            r11 = r28;
        }
        if (z18) {
            arrayList3 = new ArrayList();
        } else {
            arrayList3 = arrayList2;
        }
        jArr7 = new long[i27];
        i31 = 0;
        z19 = false;
        jM48187c = 0;
        while (i31 < dd4Var.m48186b()) {
            jM48187c2 = dd4Var2.m48187c(i31);
            i32 = iArr4[i31];
            dd4 dd4Var6 = dd4Var2;
            i33 = iArr6[i31];
            jArr8 = jArr7;
            if (z18) {
                int i69 = i33 - i32;
                System.arraycopy(jArr5, i32, jArr6, i30, i69);
                System.arraycopy(iArr3, i32, iArr7, i30, i69);
                System.arraycopy(r28, i32, r11, i30, i69);
            }
            i34 = i25;
            while (i32 < i33) {
                int i610 = i30;
                int i611 = i33;
                long j34 = c9634xcM57342r.f59680d;
                RoundingMode roundingMode4 = RoundingMode.DOWN;
                long jM52702W10 = m93.m52702W(jM48187c, 1000000L, j34, roundingMode4);
                jM52702W2 = m93.m52702W(jArr4[i32] - jM48187c2, 1000000L, j21, roundingMode4);
                if (jM52702W2 < 0) {
                    z20 = false;
                } else {
                    z20 = true;
                }
                z19 = (!z20) | z19;
                jArr8[i610] = jM52702W10 + jM52702W2;
                if (z18) {
                    i34 = iArr3[i32];
                }
                if (!z18) {
                }
                i30 = i610 + 1;
                i32++;
                i33 = i611;
            }
            jM48187c += dd4Var.m48187c(i31);
            i31++;
            i30 = i30;
            i25 = i34;
            dd4Var2 = dd4Var6;
            jArr7 = jArr8;
        }
        long[] jArr12 = jArr7;
        long jM52702W11 = m93.m52702W(jM48187c, 1000000L, c9634xcM57342r.f59680d, RoundingMode.DOWN);
        if (z19) {
            gt5 gt5VarM52485a5 = c9634xcM57342r.f59683g.m52485a();
            gt5VarM52485a5.m49950A0(true);
            lv5 lv5VarM50013q5 = gt5VarM52485a5.m50013q();
            C9597wc c9597wc5 = new C9597wc(c9634xcM57342r, null);
            c9597wc5.m57334j(lv5VarM50013q5);
            c9634xcM57342r = c9597wc5.m57342r();
        }
        return new C8778ad(c9634xcM57342r, jArr6, iArr7, i25, jArr12, r11, fd4.m49199e(arrayList3), r30, jM52702W11, jArr6.length);
    }

    /* JADX INFO: renamed from: g */
    public static C9524ue m56902g(rq2 rq2Var) {
        try {
            rq2Var.m55241J(5);
            int iM55258b = rq2Var.m55258b();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < iM55258b; i10++) {
                long jM55260d = rq2Var.m55260d() / 10000;
                if (jM55260d < 0) {
                    jM55260d = -9223372036854775807L;
                }
                String strM55267k = rq2Var.m55267k(rq2Var.m55249R(), StandardCharsets.UTF_8);
                C8812b9 c8812b9 = new C8812b9();
                c8812b9.m46875a(jM55260d);
                c8812b9.m46878d(new ox5(null, strM55267k));
                arrayList.add(c8812b9.m46879e());
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new C9524ue(arrayList);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static C9524ue m56903h(rq2 rq2Var) {
        short sM55252U = rq2Var.m55252U();
        rq2Var.m55241J(2);
        String strM55267k = rq2Var.m55267k(sM55252U, StandardCharsets.UTF_8);
        int iMax = Math.max(strM55267k.lastIndexOf(43), strM55267k.lastIndexOf(45));
        try {
            return new C9524ue(-9223372036854775807L, new qp3(Float.parseFloat(strM55267k.substring(0, iMax)), Float.parseFloat(strM55267k.substring(iMax, strM55267k.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m56904i(rq2 rq2Var) {
        rq2Var.m55238G(16);
        return rq2Var.m55258b();
    }

    /* JADX INFO: renamed from: j */
    public static int m56905j(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728 || i10 == 1937072752) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    /* JADX INFO: renamed from: k */
    public static C9260nb m56906k(rq2 rq2Var) {
        long j10;
        String str;
        rq2Var.m55238G(8);
        int iM55258b = (rq2Var.m55258b() >> 24) & 255;
        rq2Var.m55241J(iM55258b == 0 ? 8 : 16);
        long jM55256Y = rq2Var.m55256Y();
        int iM55237F = rq2Var.m55237F();
        int i10 = 0;
        while (true) {
            int i11 = iM55258b == 0 ? 4 : 8;
            if (i10 >= i11) {
                rq2Var.m55241J(i11);
            } else {
                if (rq2Var.m55239H()[iM55237F + i10] != -1) {
                    long jM55256Y2 = iM55258b == 0 ? rq2Var.m55256Y() : rq2Var.m55266j();
                    if (jM55256Y2 != 0) {
                        long jM52702W = m93.m52702W(jM55256Y2, 1000000L, jM55256Y, RoundingMode.DOWN);
                        jM55256Y = jM55256Y;
                        j10 = jM52702W;
                        break;
                    }
                    break;
                }
                i10++;
            }
            j10 = -9223372036854775807L;
            break;
        }
        int iM55250S = rq2Var.m55250S();
        char[] cArr = {(char) (((iM55250S >> 10) & 31) + 96), (char) (((iM55250S >> 5) & 31) + 96), (char) ((iM55250S & 31) + 96)};
        for (int i12 = 0; i12 < 3; i12++) {
            char c10 = cArr[i12];
            str = null;
            if (c10 < 'a' || c10 > 'z') {
                return new C9260nb(jM55256Y, j10, str);
            }
        }
        str = new String(cArr);
        return new C9260nb(jM55256Y, j10, str);
    }

    /* JADX INFO: renamed from: l */
    public static String m56907l(byte[] bArr, int i10, int i11) {
        g64.m49637h(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i12 = 0; i12 < bArr.length - 3; i12 += 4) {
            int i13 = (bArr[i12] << BTConstants.NOTIFY_TYPE_MEITUAN) | ((bArr[i12 + 1] & 255) << 16) | ((bArr[i12 + 2] & 255) << 8) | (bArr[i12 + 3] & 255);
            String str = m93.f52494a;
            int i14 = ((i13 >> 8) & 255) + ErrorCode.ERR_OUTPUT_EXCEPTION;
            int i15 = (i13 >> 16) & 255;
            int iMax = Math.max(0, Math.min(((i14 * 14075) / 10000) + i15, 255)) << 16;
            int i16 = (i13 & 255) + ErrorCode.ERR_OUTPUT_EXCEPTION;
            arrayList.add(String.format("%06x", Integer.valueOf(Math.max(0, Math.min(i15 + ((i16 * 17790) / 10000), 255)) | iMax | (Math.max(0, Math.min((i15 - ((i16 * 3455) / 10000)) - ((i14 * 7169) / 10000), 255)) << 8))));
        }
        String strM46046d = a64.m46046d(arrayList, ", ");
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 7 + String.valueOf(i11).length() + 10 + strM46046d.length() + 1);
        sb2.append("size: ");
        sb2.append(i10);
        sb2.append("x");
        sb2.append(i11);
        sb2.append("\npalette: ");
        sb2.append(strM46046d);
        sb2.append("\n");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: m */
    public static y15 m56908m(rq2 rq2Var) {
        la4 la4Var = new la4();
        byte[] bArrM55239H = rq2Var.m55239H();
        gl2 gl2Var = new gl2(bArrM55239H, bArrM55239H.length);
        gl2Var.m49762f(rq2Var.m55237F() * 8);
        gl2Var.m49771o(1);
        int iM49766j = gl2Var.m49766j(8);
        for (int i10 = 0; i10 < iM49766j; i10++) {
            gl2Var.m49771o(1);
            int iM49766j2 = gl2Var.m49766j(8);
            for (int i11 = 0; i11 < iM49766j2; i11++) {
                gl2Var.m49764h(6);
                boolean zM49765i = gl2Var.m49765i();
                gl2Var.m49763g();
                gl2Var.m49771o(11);
                gl2Var.m49764h(4);
                int iM49766j3 = gl2Var.m49766j(4) + 8;
                la4Var.m52221e(iM49766j3);
                la4Var.m52222f(iM49766j3);
                gl2Var.m49771o(1);
                if (zM49765i) {
                    int iM49766j4 = gl2Var.m49766j(8);
                    int iM49766j5 = gl2Var.m49766j(8);
                    gl2Var.m49771o(1);
                    boolean zM49765i2 = gl2Var.m49765i();
                    la4Var.m52217a(y15.m58064b(iM49766j4));
                    la4Var.m52218b(true != zM49765i2 ? 2 : 1);
                    la4Var.m52219c(y15.m58065c(iM49766j5));
                }
            }
        }
        return la4Var.m52223g();
    }

    /* JADX INFO: renamed from: n */
    public static ByteBuffer m56909n() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: o */
    public static Pair m56910o(nm3 nm3Var) {
        on3 on3VarM53519d = nm3Var.m53519d(1701606260);
        if (on3VarM53519d == null) {
            return null;
        }
        rq2 rq2Var = on3VarM53519d.f53983b;
        rq2Var.m55238G(8);
        int iM55258b = rq2Var.m55258b() >> 24;
        int iM55264h = rq2Var.m55264h();
        cd4 cd4VarM48184a = dd4.m48184a(iM55264h);
        cd4 cd4VarM48184a2 = dd4.m48184a(iM55264h);
        for (int i10 = 0; i10 < iM55264h; i10++) {
            int i11 = iM55258b & 255;
            cd4VarM48184a.m47736a(i11 == 1 ? rq2Var.m55266j() : rq2Var.m55256Y());
            cd4VarM48184a2.m47736a(i11 == 1 ? rq2Var.m55260d() : rq2Var.m55258b());
            if (rq2Var.m55252U() != 1) {
                C16412h0.m82600a("Unsupported media rate.");
                return null;
            }
            rq2Var.m55241J(2);
        }
        return Pair.create(cd4VarM48184a.m47737b(), cd4VarM48184a2.m47737b());
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0142  */
    /* JADX INFO: renamed from: p */
    public static void m56911p(rq2 rq2Var, int i10, int i11, int i12, int i13, String str, boolean z10, zzq zzqVar, C9372qb c9372qb, int i14) throws C8896dj {
        int iM55250S;
        int iM55258b;
        int iM55264h;
        int iRound;
        int iM52708c;
        String strM52229a;
        int i15;
        int i16;
        int i17 = i10;
        int i18 = i12;
        zzq zzqVarZzb = zzqVar;
        rq2Var.m55238G(i11 + 16);
        if (z10) {
            iM55250S = rq2Var.m55250S();
            rq2Var.m55241J(6);
        } else {
            rq2Var.m55241J(8);
            iM55250S = 0;
        }
        int i19 = 2;
        if (iM55250S == 0 || iM55250S == 1) {
            int iM55250S2 = rq2Var.m55250S();
            rq2Var.m55241J(6);
            int iM55262f = rq2Var.m55262f();
            rq2Var.m55238G(rq2Var.m55237F() - 4);
            iM55258b = rq2Var.m55258b();
            if (iM55250S == 1) {
                rq2Var.m55241J(16);
            }
            iM55264h = iM55250S2;
            iRound = iM55262f;
            iM52708c = -1;
        } else {
            if (iM55250S != 2) {
                return;
            }
            rq2Var.m55241J(16);
            iRound = (int) Math.round(Double.longBitsToDouble(rq2Var.m55260d()));
            iM55264h = rq2Var.m55264h();
            rq2Var.m55241J(4);
            int iM55264h2 = rq2Var.m55264h();
            int iM55264h3 = rq2Var.m55264h();
            int i20 = iM55264h3 & 1;
            int i21 = iM55264h3 & 2;
            if (i20 != 0) {
                iM52708c = m93.m52709d(iM55264h2, i21 != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            } else {
                iM52708c = m93.m52708c(iM55264h2, i21 != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            }
            if (iM52708c == 0) {
                iM52708c = -1;
            }
            rq2Var.m55241J(8);
            iM55258b = 0;
        }
        if (i17 == 1767992678) {
            iRound = -1;
            iM55264h = -1;
        } else {
            if (i17 == 1935764850) {
                iRound = 8000;
            } else if (i17 == 1935767394) {
                iRound = 16000;
                i17 = 1935767394;
            }
            iM55264h = 1;
        }
        int iM55237F = rq2Var.m55237F();
        int iIntValue = 1701733217;
        if (i17 == 1701733217) {
            Pair pairM56914s = m56914s(rq2Var, i11, i18);
            if (pairM56914s != null) {
                iIntValue = ((Integer) pairM56914s.first).intValue();
                zzqVarZzb = zzqVarZzb == null ? null : zzqVarZzb.zzb(((C9671yc) pairM56914s.second).f60185b);
                c9372qb.f54890a[i14] = (C9671yc) pairM56914s.second;
            }
            i17 = iIntValue;
            rq2Var.m55238G(iM55237F);
        }
        String str2 = "audio/mhm1";
        if (i17 == 1633889587) {
            strM52229a = "audio/ac3";
        } else if (i17 == 1700998451) {
            strM52229a = "audio/eac3";
        } else if (i17 == 1633889588) {
            strM52229a = "audio/ac4";
        } else if (i17 == 1685353315) {
            strM52229a = "audio/vnd.dts";
        } else if (i17 == 1685353320 || i17 == 1685353324) {
            strM52229a = "audio/vnd.dts.hd";
        } else if (i17 == 1685353317) {
            strM52229a = "audio/vnd.dts.hd;profile=lbr";
        } else if (i17 == 1685353336) {
            strM52229a = "audio/vnd.dts.uhd;profile=p2";
        } else if (i17 == 1935764850) {
            strM52229a = "audio/3gpp";
        } else if (i17 == 1935767394) {
            strM52229a = "audio/amr-wb";
        } else if (i17 != 1936684916) {
            if (i17 == 1953984371) {
                iM52708c = 268435456;
            } else if (i17 == 1819304813) {
                if (iM52708c == -1) {
                    iM52708c = i19;
                }
            } else if (i17 == 778924082 || i17 == 778924083) {
                strM52229a = "audio/mpeg";
            } else if (i17 == 1835557169) {
                strM52229a = "audio/mha1";
            } else if (i17 == 1835560241) {
                strM52229a = "audio/mhm1";
            } else if (i17 == 1634492771) {
                strM52229a = "audio/alac";
            } else if (i17 == 1634492791) {
                strM52229a = "audio/g711-alaw";
            } else if (i17 == 1970037111) {
                strM52229a = "audio/g711-mlaw";
            } else if (i17 == 1332770163) {
                strM52229a = "audio/opus";
            } else if (i17 == 1716281667) {
                strM52229a = "audio/flac";
            } else if (i17 == 1835823201) {
                strM52229a = "audio/true-hd";
            } else if (i17 == 1767992678) {
                strM52229a = "audio/iamf";
                i17 = 1767992678;
            } else {
                strM52229a = null;
            }
            strM52229a = "audio/raw";
        } else {
            iM52708c = i19;
            strM52229a = "audio/raw";
        }
        int iM52709d = iM52708c;
        List listM52736s = null;
        String string = null;
        C9185lb c9185lbM56912q = null;
        C9110jb c9110jbM56913r = null;
        while (iM55237F - i11 < i18) {
            rq2Var.m55238G(iM55237F);
            int iM55258b2 = rq2Var.m55258b();
            String str3 = string;
            String str4 = "childAtomSize must be positive";
            C8957f6.m49062a(iM55258b2 > 0, "childAtomSize must be positive");
            int iM55258b3 = rq2Var.m55258b();
            iRound = iRound;
            if (iM55258b3 == 1835557187) {
                rq2Var.m55238G(iM55237F + 8);
                rq2Var.m55241J(1);
                int iM55249R = rq2Var.m55249R();
                rq2Var.m55241J(1);
                String str5 = Objects.equals(strM52229a, str2) ? String.format("mhm1.%02X", Integer.valueOf(iM55249R)) : String.format("mha1.%02X", Integer.valueOf(iM55249R));
                int iM55250S3 = rq2Var.m55250S();
                byte[] bArr = new byte[iM55250S3];
                str3 = str5;
                rq2Var.m55243L(bArr, 0, iM55250S3);
                if (listM52736s == null) {
                    listM52736s = m94.m52736s(bArr);
                    iM52709d = iM52709d;
                    iM55258b2 = iM55258b2;
                    iM55258b = iM55258b;
                    str2 = str2;
                    iRound = iRound;
                    string = str3;
                } else {
                    listM52736s = m94.m52737t(bArr, (byte[]) listM52736s.get(0));
                    iM55258b2 = iM55258b2;
                    iM55258b = iM55258b;
                    string = str3;
                    iRound = iRound;
                }
            } else if (iM55258b3 == 1835557200) {
                rq2Var.m55238G(iM55237F + 8);
                int iM55249R2 = rq2Var.m55249R();
                if (iM55249R2 > 0) {
                    byte[] bArr2 = new byte[iM55249R2];
                    rq2Var.m55243L(bArr2, 0, iM55249R2);
                    if (listM52736s == null) {
                        listM52736s = m94.m52736s(bArr2);
                        iM52709d = iM52709d;
                        iM55258b2 = iM55258b2;
                        iM55258b = iM55258b;
                        str2 = str2;
                        string = str3;
                        iRound = iRound;
                    } else {
                        listM52736s = m94.m52737t((byte[]) listM52736s.get(0), bArr2);
                        iM55258b2 = iM55258b2;
                        iM55258b = iM55258b;
                        string = str3;
                        iRound = iRound;
                    }
                } else {
                    iM55258b2 = iM55258b2;
                    iM55258b = iM55258b;
                    str2 = str2;
                    iRound = iRound;
                    iM52709d = iM52709d;
                    string = str3;
                }
            } else {
                if (iM55258b3 == 1702061171) {
                    i15 = iM55237F;
                    i16 = -1;
                } else if (z10 && iM55258b3 == 2002876005) {
                    int iM55237F2 = rq2Var.m55237F();
                    C8957f6.m49062a(iM55237F2 >= iM55237F, null);
                    int i22 = iM55237F2;
                    while (true) {
                        if (i22 - iM55237F >= iM55258b2) {
                            i15 = -1;
                            i16 = -1;
                            break;
                        }
                        rq2Var.m55238G(i22);
                        int iM55258b4 = rq2Var.m55258b();
                        C8957f6.m49062a(iM55258b4 > 0, str4);
                        String str6 = str4;
                        if (rq2Var.m55258b() == 1702061171) {
                            i15 = i22;
                            i16 = -1;
                            break;
                        } else {
                            i22 += iM55258b4;
                            str4 = str6;
                        }
                    }
                } else if (iM55258b3 == 1651798644) {
                    c9110jbM56913r = m56913r(rq2Var, iM55237F);
                    iM55258b2 = iM55258b2;
                    iM55258b = iM55258b;
                    string = str3;
                    iRound = iRound;
                } else if (iM55258b3 == 1684103987) {
                    rq2Var.m55238G(iM55237F + 8);
                    c9372qb.f54891b = C8770a5.m46020a(rq2Var, Integer.toString(i13), str, zzqVarZzb);
                    iM55258b2 = iM55258b2;
                    iM55258b = iM55258b;
                    str2 = str2;
                    iRound = iRound;
                    iM52709d = iM52709d;
                    string = str3;
                } else {
                    if (iM55258b3 == 1684366131) {
                        int i23 = iM55258b2 - 8;
                        int i24 = iM55237F + 8;
                        byte[] bArr3 = new byte[i23];
                        rq2Var.m55238G(i24);
                        iM55258b2 = iM55258b2;
                        rq2Var.m55243L(bArr3, 0, i23);
                        rq2Var.m55238G(i24);
                        gt5 gt5VarM52485a = C8770a5.m46021b(rq2Var, Integer.toString(i13), str, zzqVarZzb).m52485a();
                        gt5VarM52485a.m50028x0(m94.m52736s(bArr3));
                        c9372qb.f54891b = gt5VarM52485a.m50013q();
                    } else {
                        iM55258b2 = iM55258b2;
                        if (iM55258b3 == 1684103988) {
                            rq2Var.m55238G(iM55237F + 8);
                            c9372qb.f54891b = C8882d5.m48055a(rq2Var, Integer.toString(i13), str, zzqVarZzb);
                        } else if (iM55258b3 != 1684892784) {
                            if (iM55258b3 == 1684305011 || iM55258b3 == 1969517683) {
                                iM55258b = iM55258b;
                                str2 = str2;
                                gt5 gt5Var = new gt5();
                                gt5Var.m49996h0(i13);
                                gt5Var.m50022u0(strM52229a);
                                gt5Var.m49995h(iM55264h);
                                iRound = iRound;
                                gt5Var.m49999j(iRound);
                                gt5Var.m50030y0(zzqVarZzb);
                                gt5Var.m50002k0(str);
                                c9372qb.f54891b = gt5Var.m50013q();
                            } else {
                                if (iM55258b3 == 1682927731) {
                                    int i25 = iM55258b2 - 8;
                                    byte[] bArr4 = f58394a;
                                    int length = bArr4.length;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, length + i25);
                                    rq2Var.m55238G(iM55237F + 8);
                                    rq2Var.m55243L(bArrCopyOf, length, i25);
                                    listM52736s = nc4.m53385a(bArrCopyOf);
                                } else if (iM55258b3 == 1684425825) {
                                    byte[] bArr5 = new byte[iM55258b2 - 8];
                                    bArr5[0] = 102;
                                    bArr5[1] = CommandCode.COMMAND_OPERATE_MASSIVE_DIAL;
                                    bArr5[i19] = CommandCode.COMMAND_RET_BIND;
                                    bArr5[3] = CommandCode.COMMAND_GET_NOTIFY_STATE;
                                    rq2Var.m55238G(iM55237F + 12);
                                    rq2Var.m55243L(bArr5, 4, iM55258b2 - 12);
                                    listM52736s = m94.m52736s(bArr5);
                                } else if (iM55258b3 == 1634492771) {
                                    int i26 = iM55258b2 - 12;
                                    byte[] bArr6 = new byte[i26];
                                    rq2Var.m55238G(iM55237F + 12);
                                    rq2Var.m55243L(bArr6, 0, i26);
                                    byte[] bArr7 = bs1.f44668a;
                                    rq2 rq2Var2 = new rq2(bArr6);
                                    rq2Var2.m55238G(5);
                                    int iM55249R3 = rq2Var2.m55249R();
                                    rq2Var2.m55238G(9);
                                    int iM55249R4 = rq2Var2.m55249R();
                                    rq2Var2.m55238G(20);
                                    int[] iArr = {rq2Var2.m55264h(), iM55249R4, iM55249R3};
                                    int i27 = iArr[0];
                                    int i28 = iArr[1];
                                    int iM52708c2 = m93.m52708c(iM55249R3, ByteOrder.LITTLE_ENDIAN);
                                    if (iM52708c2 == 0) {
                                        iM52708c2 = -1;
                                    }
                                    iRound = i27;
                                    iM55258b = iM55258b;
                                    str2 = str2;
                                    iM55264h = i28;
                                    listM52736s = m94.m52736s(bArr6);
                                    iM52709d = iM52708c2;
                                    string = str3;
                                } else {
                                    if (iM55258b3 == 1767990114) {
                                        rq2Var.m55238G(iM55237F + 9);
                                        int iM49195a = fd4.m49195a(rq2Var.m55272p());
                                        byte[] bArr8 = new byte[iM49195a];
                                        rq2Var.m55243L(bArr8, 0, iM49195a);
                                        byte[] bArr9 = bs1.f44668a;
                                        rq2 rq2Var3 = new rq2(bArr8);
                                        String str7 = null;
                                        String str8 = null;
                                        while (rq2Var3.m55234C() > 0 && (str8 == null || str7 == null)) {
                                            int iM55249R5 = rq2Var3.m55249R();
                                            int i29 = iM55249R5 >> 3;
                                            int i30 = iM55249R5 & 2;
                                            int i31 = iM55249R5 & 1;
                                            int iM49195a2 = fd4.m49195a(rq2Var3.m55272p());
                                            byte[] bArr10 = bArr8;
                                            if (i29 > 4 && i29 < 24 && i30 != 0) {
                                                rq2Var3.m55273q();
                                                rq2Var3.m55273q();
                                            }
                                            if (i31 != 0) {
                                                rq2Var3.m55241J(fd4.m49195a(rq2Var3.m55272p()));
                                            }
                                            int iM55237F3 = rq2Var3.m55237F() + iM49195a2;
                                            int i32 = iM55258b;
                                            if (i29 == 31) {
                                                rq2Var3.m55241J(4);
                                                Object[] objArr = {Integer.valueOf(rq2Var3.m55249R()), Integer.valueOf(rq2Var3.m55249R())};
                                                String str9 = m93.f52494a;
                                                str8 = String.format(Locale.US, "iamf.%03X.%03X", objArr);
                                            } else {
                                                if (i29 == 0) {
                                                    rq2Var3.m55273q();
                                                    String strM55267k = rq2Var3.m55267k(4, StandardCharsets.UTF_8);
                                                    if (strM55267k.equals("mp4a")) {
                                                        rq2Var3.m55273q();
                                                        rq2Var3.m55241J(i19);
                                                        gl2 gl2Var = new gl2();
                                                        gl2Var.m49757a(rq2Var3);
                                                        int iM49766j = gl2Var.m49766j(5);
                                                        if (iM49766j == 31) {
                                                            iM49766j = gl2Var.m49766j(6) + 32;
                                                        }
                                                        StringBuilder sb2 = new StringBuilder(strM55267k.length() + 4 + String.valueOf(iM49766j).length());
                                                        sb2.append(strM55267k);
                                                        sb2.append(".40.");
                                                        sb2.append(iM49766j);
                                                        strM55267k = sb2.toString();
                                                    }
                                                    str7 = strM55267k;
                                                }
                                                rq2Var3.m55238G(iM55237F3);
                                                str2 = str2;
                                                iM55258b = i32;
                                                bArr8 = bArr10;
                                                i19 = 2;
                                            }
                                            str2 = str2;
                                            rq2Var3.m55238G(iM55237F3);
                                            str2 = str2;
                                            iM55258b = i32;
                                            bArr8 = bArr10;
                                            i19 = 2;
                                        }
                                        byte[] bArr11 = bArr8;
                                        iM55258b = iM55258b;
                                        str2 = str2;
                                        if (str8 == null || str7 == null) {
                                            string = null;
                                        } else {
                                            StringBuilder sb3 = new StringBuilder(str8.length() + 1 + str7.length());
                                            sb3.append(str8);
                                            sb3.append(".");
                                            sb3.append(str7);
                                            string = sb3.toString();
                                        }
                                        listM52736s = m94.m52736s(bArr11);
                                        iM52709d = iM52709d;
                                    } else {
                                        iM55258b = iM55258b;
                                        str2 = str2;
                                        if (iM55258b3 == 1885564227) {
                                            rq2Var.m55238G(iM55237F + 12);
                                            ByteOrder byteOrder = (rq2Var.m55249R() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                            int iM55249R6 = rq2Var.m55249R();
                                            if (i17 == 1768973165) {
                                                iM52709d = m93.m52708c(iM55249R6, byteOrder);
                                            } else {
                                                iM52709d = i17 == 1718641517 ? m93.m52709d(iM55249R6, byteOrder) : iM52709d;
                                            }
                                            if (iM52709d == 0) {
                                                iM52709d = -1;
                                            }
                                            if (iM52709d != -1) {
                                                strM52229a = "audio/raw";
                                            }
                                            string = str3;
                                        } else {
                                            iRound = iRound;
                                        }
                                    }
                                    iRound = iRound;
                                }
                                iM55258b = iM55258b;
                                string = str3;
                                iRound = iRound;
                            }
                            iM52709d = iM52709d;
                            string = str3;
                        } else {
                            if (iM55258b <= 0) {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(iM55258b).length() + 49);
                                sb4.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                sb4.append(iM55258b);
                                throw C8896dj.m48237b(sb4.toString(), null);
                            }
                            iM52709d = iM52709d;
                            iRound = iM55258b;
                            iM55258b = iRound;
                            iM55264h = i19;
                            string = str3;
                        }
                    }
                    iM55258b = iM55258b;
                    str2 = str2;
                    iRound = iRound;
                    iM52709d = iM52709d;
                    string = str3;
                }
                if (i15 != i16) {
                    c9185lbM56912q = m56912q(rq2Var, i15);
                    strM52229a = c9185lbM56912q.m52229a();
                    byte[] bArrM52230b = c9185lbM56912q.m52230b();
                    if (bArrM52230b != null) {
                        if ("audio/vorbis".equals(strM52229a)) {
                            bd4 bd4Var = C9368q7.f54851a;
                            rq2 rq2Var4 = new rq2(bArrM52230b);
                            int i33 = 1;
                            rq2Var4.m55241J(1);
                            int i34 = 0;
                            while (rq2Var4.m55234C() > 0 && rq2Var4.m55244M() == 255) {
                                rq2Var4.m55241J(i33);
                                i34 += 255;
                                i33 = 1;
                            }
                            int iM55249R7 = i34 + rq2Var4.m55249R();
                            int i35 = 0;
                            while (rq2Var4.m55234C() > 0 && rq2Var4.m55244M() == 255) {
                                rq2Var4.m55241J(1);
                                i35 += 255;
                            }
                            int iM55249R8 = i35 + rq2Var4.m55249R();
                            byte[] bArr12 = new byte[iM55249R7];
                            int iM55237F4 = rq2Var4.m55237F();
                            System.arraycopy(bArrM52230b, iM55237F4, bArr12, 0, iM55249R7);
                            int i36 = iM55237F4 + iM55249R7 + iM55249R8;
                            int length2 = bArrM52230b.length - i36;
                            byte[] bArr13 = new byte[length2];
                            System.arraycopy(bArrM52230b, i36, bArr13, 0, length2);
                            listM52736s = m94.m52737t(bArr12, bArr13);
                        } else {
                            if ("audio/mp4a-latm".equals(strM52229a)) {
                                C9626x4 c9626x4M58121a = C9663y4.m58121a(bArrM52230b);
                                iRound = c9626x4M58121a.f59518a;
                                iM55264h = c9626x4M58121a.f59519b;
                                string = c9626x4M58121a.f59520c;
                            } else {
                                string = str3;
                            }
                            listM52736s = m94.m52736s(bArrM52230b);
                        }
                        iM52709d = iM52709d;
                    }
                    string = str3;
                    iM52709d = iM52709d;
                } else {
                    iM52709d = iM52709d;
                    string = str3;
                }
            }
            iM55237F += iM55258b2;
            iM52709d = iM52709d;
            str2 = str2;
            iM55258b = iM55258b;
            i19 = 2;
            i18 = i12;
        }
        String str10 = string;
        if (c9372qb.f54891b != null || strM52229a == null) {
            return;
        }
        gt5 gt5Var2 = new gt5();
        gt5Var2.m49996h0(i13);
        gt5Var2.m50022u0(strM52229a);
        gt5Var2.m50014q0(str10);
        gt5Var2.m49995h(iM55264h);
        gt5Var2.m49999j(iRound);
        gt5Var2.m50001k(iM52709d);
        gt5Var2.m50028x0(listM52736s);
        gt5Var2.m50030y0(zzqVarZzb);
        gt5Var2.m50002k0(str);
        if (c9185lbM56912q != null) {
            gt5Var2.m50010o0(fd4.m49196b(c9185lbM56912q.m52231c()));
            gt5Var2.m50012p0(fd4.m49196b(c9185lbM56912q.m52232d()));
        } else if (c9110jbM56913r != null) {
            gt5Var2.m50010o0(fd4.m49196b(c9110jbM56913r.m51214a()));
            gt5Var2.m50012p0(fd4.m49196b(c9110jbM56913r.m51215b()));
        }
        c9372qb.f54891b = gt5Var2.m50013q();
    }

    /* JADX INFO: renamed from: q */
    public static C9185lb m56912q(rq2 rq2Var, int i10) {
        rq2Var.m55238G(i10 + 12);
        rq2Var.m55241J(1);
        m56915t(rq2Var);
        rq2Var.m55241J(2);
        int iM55249R = rq2Var.m55249R();
        if ((iM55249R & 128) != 0) {
            rq2Var.m55241J(2);
        }
        if ((iM55249R & 64) != 0) {
            rq2Var.m55241J(rq2Var.m55249R());
        }
        if ((iM55249R & 32) != 0) {
            rq2Var.m55241J(2);
        }
        rq2Var.m55241J(1);
        m56915t(rq2Var);
        String strM58227e = C9676yh.m58227e(rq2Var.m55249R());
        if ("audio/mpeg".equals(strM58227e) || "audio/vnd.dts".equals(strM58227e) || "audio/vnd.dts.hd".equals(strM58227e)) {
            return new C9185lb(strM58227e, null, -1L, -1L);
        }
        rq2Var.m55241J(4);
        long jM55256Y = rq2Var.m55256Y();
        long jM55256Y2 = rq2Var.m55256Y();
        rq2Var.m55241J(1);
        int iM56915t = m56915t(rq2Var);
        long j10 = jM55256Y2;
        byte[] bArr = new byte[iM56915t];
        rq2Var.m55243L(bArr, 0, iM56915t);
        if (j10 <= 0) {
            j10 = -1;
        }
        return new C9185lb(strM58227e, bArr, j10, jM55256Y > 0 ? jM55256Y : -1L);
    }

    /* JADX INFO: renamed from: r */
    public static C9110jb m56913r(rq2 rq2Var, int i10) {
        rq2Var.m55238G(i10 + 8);
        rq2Var.m55241J(4);
        return new C9110jb(rq2Var.m55256Y(), rq2Var.m55256Y());
    }

    /* JADX INFO: renamed from: s */
    public static Pair m56914s(rq2 rq2Var, int i10, int i11) throws C8896dj {
        C9671yc c9671yc;
        Pair pairCreate;
        int i12;
        int i13;
        int iM55237F = rq2Var.m55237F();
        while (iM55237F - i10 < i11) {
            rq2Var.m55238G(iM55237F);
            int iM55258b = rq2Var.m55258b();
            C8957f6.m49062a(iM55258b > 0, "childAtomSize must be positive");
            if (rq2Var.m55258b() == 1936289382) {
                int i14 = iM55237F + 8;
                int i15 = 0;
                int i16 = -1;
                Integer numValueOf = null;
                String strM55267k = null;
                while (i14 - iM55237F < iM55258b) {
                    rq2Var.m55238G(i14);
                    int iM55258b2 = rq2Var.m55258b();
                    int iM55258b3 = rq2Var.m55258b();
                    if (iM55258b3 == 1718775137) {
                        numValueOf = Integer.valueOf(rq2Var.m55258b());
                    } else if (iM55258b3 == 1935894637) {
                        rq2Var.m55241J(4);
                        strM55267k = rq2Var.m55267k(4, StandardCharsets.UTF_8);
                    } else if (iM55258b3 == 1935894633) {
                        i16 = i14;
                        i15 = iM55258b2;
                    }
                    i14 += iM55258b2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strM55267k) || "cbc1".equals(strM55267k) || "cens".equals(strM55267k) || "cbcs".equals(strM55267k)) {
                    C8957f6.m49062a(numValueOf != null, "frma atom is mandatory");
                    C8957f6.m49062a(i16 != -1, "schi atom is mandatory");
                    int i17 = i16 + 8;
                    while (true) {
                        if (i17 - i16 >= i15) {
                            c9671yc = null;
                            break;
                        }
                        rq2Var.m55238G(i17);
                        int iM55258b4 = rq2Var.m55258b();
                        if (rq2Var.m55258b() == 1952804451) {
                            int iM55258b5 = rq2Var.m55258b() >> 24;
                            rq2Var.m55241J(1);
                            if ((iM55258b5 & 255) == 0) {
                                rq2Var.m55241J(1);
                                i13 = 0;
                                i12 = 0;
                            } else {
                                int iM55249R = rq2Var.m55249R();
                                i12 = iM55249R & 15;
                                i13 = (iM55249R & 240) >> 4;
                            }
                            boolean z10 = rq2Var.m55249R() == 1;
                            int iM55249R2 = rq2Var.m55249R();
                            byte[] bArr2 = new byte[16];
                            rq2Var.m55243L(bArr2, 0, 16);
                            if (z10 && iM55249R2 == 0) {
                                int iM55249R3 = rq2Var.m55249R();
                                byte[] bArr3 = new byte[iM55249R3];
                                rq2Var.m55243L(bArr3, 0, iM55249R3);
                                bArr = bArr3;
                            }
                            c9671yc = new C9671yc(z10, strM55267k, iM55249R2, bArr2, i13, i12, bArr);
                            break;
                        }
                        i17 += iM55258b4;
                    }
                    C8957f6.m49062a(c9671yc != null, "tenc atom is mandatory");
                    String str = m93.f52494a;
                    pairCreate = Pair.create(numValueOf, c9671yc);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iM55237F += iM55258b;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static int m56915t(rq2 rq2Var) {
        int iM55249R = rq2Var.m55249R();
        int i10 = iM55249R & 127;
        while ((iM55249R & 128) == 128) {
            iM55249R = rq2Var.m55249R();
            i10 = (i10 << 7) | (iM55249R & 127);
        }
        return i10;
    }
}
