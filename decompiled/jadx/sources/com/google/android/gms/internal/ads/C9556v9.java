package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.v9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9556v9 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC9444s9 f58378a = new InterfaceC9444s9() { // from class: com.google.android.gms.internal.ads.t9
    };

    /* JADX INFO: renamed from: a */
    public static boolean m56867a(int i10) {
        return i10 >= 2 && i10 <= 4;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x011d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0117 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final C9524ue m56868b(byte[] bArr, int i10, InterfaceC9444s9 interfaceC9444s9, C8960f9 c8960f9) {
        C9519u9 c9519u9;
        int i11;
        boolean zM56440b;
        int iM56441c;
        C9594w9 c9594w9M56870d;
        ArrayList arrayList = new ArrayList();
        rq2 rq2Var = new rq2(bArr, i10);
        boolean z10 = false;
        if (rq2Var.m55234C() < 10) {
            t82.m56035c("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iM55254W = rq2Var.m55254W();
            if (iM55254W != 4801587) {
                t82.m56035c("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iM55254W))));
            } else {
                int iM55249R = rq2Var.m55249R();
                if (m56867a(iM55249R)) {
                    rq2Var.m55241J(1);
                    int iM55249R2 = rq2Var.m55249R();
                    int iM55263g = rq2Var.m55263g();
                    if (iM55249R == 2) {
                        if ((iM55249R2 & 64) != 0) {
                            t82.m56035c("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                        }
                        if (c9519u9 == null) {
                            return null;
                        }
                        int iM55237F = rq2Var.m55237F();
                        i11 = c9519u9.m56439a() == 2 ? 6 : 10;
                        zM56440b = c9519u9.m56440b();
                        iM56441c = c9519u9.m56441c();
                        if (zM56440b) {
                            iM56441c = m56872f(rq2Var, c9519u9.m56441c());
                        }
                        rq2Var.m55236E(iM55237F + iM56441c);
                        if (!m56869c(rq2Var, c9519u9.m56439a(), i11, false)) {
                            if (c9519u9.m56439a() == 4 || !m56869c(rq2Var, 4, i11, true)) {
                                int iM56439a = c9519u9.m56439a();
                                StringBuilder sb2 = new StringBuilder(String.valueOf(iM56439a).length() + 45);
                                sb2.append("Failed to validate ID3 tag with majorVersion=");
                                sb2.append(iM56439a);
                                t82.m56035c("Id3Decoder", sb2.toString());
                                return null;
                            }
                            z10 = true;
                        }
                        while (rq2Var.m55234C() >= i11) {
                            c9594w9M56870d = m56870d(c9519u9.m56439a(), rq2Var, z10, i11, interfaceC9444s9);
                            if (c9594w9M56870d != null) {
                                arrayList.add(c9594w9M56870d);
                            }
                        }
                        return new C9524ue(arrayList);
                    }
                    if (iM55249R == 3) {
                        if ((iM55249R2 & 64) != 0) {
                            int iM55258b = rq2Var.m55258b();
                            rq2Var.m55241J(iM55258b);
                            iM55263g -= iM55258b + 4;
                        }
                    } else if (iM55249R == 4) {
                        if ((iM55249R2 & 64) != 0) {
                            int iM55263g2 = rq2Var.m55263g();
                            rq2Var.m55241J(iM55263g2 - 4);
                            iM55263g -= iM55263g2;
                        }
                        if ((iM55249R2 & 16) != 0) {
                            iM55263g -= 10;
                        }
                        iM55249R = 4;
                    }
                    c9519u9 = new C9519u9(iM55249R, iM55249R < 4 && (iM55249R2 & 128) != 0, iM55263g);
                    if (c9519u9 == null) {
                        return null;
                    }
                    int iM55237F2 = rq2Var.m55237F();
                    if (c9519u9.m56439a() == 2) {
                    }
                    zM56440b = c9519u9.m56440b();
                    iM56441c = c9519u9.m56441c();
                    if (zM56440b) {
                        iM56441c = m56872f(rq2Var, c9519u9.m56441c());
                    }
                    rq2Var.m55236E(iM55237F2 + iM56441c);
                    if (!m56869c(rq2Var, c9519u9.m56439a(), i11, false)) {
                        if (c9519u9.m56439a() == 4) {
                        }
                        int iM56439a2 = c9519u9.m56439a();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(iM56439a2).length() + 45);
                        sb3.append("Failed to validate ID3 tag with majorVersion=");
                        sb3.append(iM56439a2);
                        t82.m56035c("Id3Decoder", sb3.toString());
                        return null;
                    }
                    while (rq2Var.m55234C() >= i11) {
                        c9594w9M56870d = m56870d(c9519u9.m56439a(), rq2Var, z10, i11, interfaceC9444s9);
                        if (c9594w9M56870d != null) {
                            arrayList.add(c9594w9M56870d);
                        }
                    }
                    return new C9524ue(arrayList);
                }
                StringBuilder sb4 = new StringBuilder(String.valueOf(iM55249R).length() + 46);
                sb4.append("Skipped ID3 tag with unsupported majorVersion=");
                sb4.append(iM55249R);
                t82.m56035c("Id3Decoder", sb4.toString());
            }
        }
        c9519u9 = null;
        if (c9519u9 == null) {
            return null;
        }
        int iM55237F3 = rq2Var.m55237F();
        if (c9519u9.m56439a() == 2) {
        }
        zM56440b = c9519u9.m56440b();
        iM56441c = c9519u9.m56441c();
        if (zM56440b) {
            iM56441c = m56872f(rq2Var, c9519u9.m56441c());
        }
        rq2Var.m55236E(iM55237F3 + iM56441c);
        if (!m56869c(rq2Var, c9519u9.m56439a(), i11, false)) {
            if (c9519u9.m56439a() == 4) {
            }
            int iM56439a3 = c9519u9.m56439a();
            StringBuilder sb5 = new StringBuilder(String.valueOf(iM56439a3).length() + 45);
            sb5.append("Failed to validate ID3 tag with majorVersion=");
            sb5.append(iM56439a3);
            t82.m56035c("Id3Decoder", sb5.toString());
            return null;
        }
        while (rq2Var.m55234C() >= i11) {
            c9594w9M56870d = m56870d(c9519u9.m56439a(), rq2Var, z10, i11, interfaceC9444s9);
            if (c9594w9M56870d != null) {
                arrayList.add(c9594w9M56870d);
            }
        }
        return new C9524ue(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX INFO: renamed from: c */
    public static boolean m56869c(rq2 rq2Var, int i10, int i11, boolean z10) {
        boolean z11;
        int iM55254W;
        long jM55254W;
        int iM55250S;
        int i12;
        int iM55237F = rq2Var.m55237F();
        while (true) {
            try {
                z11 = true;
                z11 = true;
                int i13 = 1;
                int i14 = 1;
                if (rq2Var.m55234C() >= i11) {
                    if (i10 >= 3) {
                        iM55254W = rq2Var.m55258b();
                        jM55254W = rq2Var.m55256Y();
                        iM55250S = rq2Var.m55250S();
                    } else {
                        iM55254W = rq2Var.m55254W();
                        jM55254W = rq2Var.m55254W();
                        iM55250S = 0;
                    }
                    if (iM55254W != 0 || jM55254W != 0 || iM55250S != 0) {
                        if (i10 != 4 || z10) {
                            if (i10 == 4) {
                                if ((iM55250S & 64) != 0) {
                                    i13 = 0;
                                }
                                int i15 = i13;
                                i14 = iM55250S & 1;
                                i12 = i15;
                            } else if (i10 == 3) {
                                if ((iM55250S & 32) != 0) {
                                    i12 = 1;
                                } else {
                                    i12 = 0;
                                }
                                if ((iM55250S & 128) != 0) {
                                    i14 = 0;
                                }
                            } else {
                                i12 = 0;
                                i14 = 0;
                            }
                            if (i14 != 0) {
                                i12 += 4;
                            }
                            if (jM55254W >= i12 && rq2Var.m55234C() >= jM55254W) {
                                rq2Var.m55241J((int) jM55254W);
                            }
                        } else if ((8421504 & jM55254W) == 0) {
                            long j10 = ((jM55254W >> 16) & 255) << 14;
                            jM55254W = ((jM55254W >> 24) << 21) | j10 | (jM55254W & 255) | (((jM55254W >> 8) & 255) << 7);
                            if (i10 == 4) {
                                if ((iM55250S & 64) != 0) {
                                    i13 = 0;
                                }
                                int i16 = i13;
                                i14 = iM55250S & 1;
                                i12 = i16;
                            } else if (i10 == 3) {
                                if ((iM55250S & 32) != 0) {
                                    i12 = 1;
                                } else {
                                    i12 = 0;
                                }
                                if ((iM55250S & 128) != 0) {
                                    i14 = 0;
                                }
                            } else {
                                i12 = 0;
                                i14 = 0;
                            }
                            if (i14 != 0) {
                                i12 += 4;
                            }
                            if (jM55254W >= i12) {
                                rq2Var.m55241J((int) jM55254W);
                            }
                        }
                        z11 = false;
                        break;
                    }
                    break;
                }
                break;
            } catch (Throwable th2) {
                rq2Var.m55238G(iM55237F);
                throw th2;
            }
        }
        rq2Var.m55238G(iM55237F);
        return z11;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0278  */
    /* JADX WARN: Code duplicated, block: B:148:0x027c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0283  */
    /* JADX WARN: Code duplicated, block: B:153:0x0287  */
    /* JADX WARN: Code duplicated, block: B:155:0x028d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x02a7 A[Catch: all -> 0x013e, Exception -> 0x0262, OutOfMemoryError -> 0x0267, TRY_LEAVE, TryCatch #7 {all -> 0x013e, blocks: (B:82:0x0110, B:92:0x014c, B:95:0x0153, B:107:0x0185, B:110:0x01b7, B:118:0x01e3, B:132:0x0218, B:134:0x022f, B:158:0x0293, B:160:0x02a7, B:162:0x02ae, B:174:0x02ef, B:170:0x02cf, B:172:0x02e9, B:187:0x032b, B:194:0x036e, B:197:0x0397, B:200:0x03a6, B:203:0x03b7, B:204:0x03bf, B:206:0x03c5, B:208:0x03cc, B:210:0x03d1, B:218:0x03f7, B:222:0x0422, B:224:0x042d, B:225:0x0462, B:226:0x046f, B:228:0x0475, B:230:0x047c, B:231:0x0480, B:235:0x0496, B:243:0x04a9, B:245:0x04d3, B:246:0x04e2, B:247:0x04ed), top: B:260:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:170:0x02cf A[Catch: all -> 0x013e, Exception -> 0x02c9, OutOfMemoryError -> 0x02cc, TryCatch #7 {all -> 0x013e, blocks: (B:82:0x0110, B:92:0x014c, B:95:0x0153, B:107:0x0185, B:110:0x01b7, B:118:0x01e3, B:132:0x0218, B:134:0x022f, B:158:0x0293, B:160:0x02a7, B:162:0x02ae, B:174:0x02ef, B:170:0x02cf, B:172:0x02e9, B:187:0x032b, B:194:0x036e, B:197:0x0397, B:200:0x03a6, B:203:0x03b7, B:204:0x03bf, B:206:0x03c5, B:208:0x03cc, B:210:0x03d1, B:218:0x03f7, B:222:0x0422, B:224:0x042d, B:225:0x0462, B:226:0x046f, B:228:0x0475, B:230:0x047c, B:231:0x0480, B:235:0x0496, B:243:0x04a9, B:245:0x04d3, B:246:0x04e2, B:247:0x04ed), top: B:260:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:172:0x02e9 A[Catch: all -> 0x013e, Exception -> 0x02c9, OutOfMemoryError -> 0x02cc, TryCatch #7 {all -> 0x013e, blocks: (B:82:0x0110, B:92:0x014c, B:95:0x0153, B:107:0x0185, B:110:0x01b7, B:118:0x01e3, B:132:0x0218, B:134:0x022f, B:158:0x0293, B:160:0x02a7, B:162:0x02ae, B:174:0x02ef, B:170:0x02cf, B:172:0x02e9, B:187:0x032b, B:194:0x036e, B:197:0x0397, B:200:0x03a6, B:203:0x03b7, B:204:0x03bf, B:206:0x03c5, B:208:0x03cc, B:210:0x03d1, B:218:0x03f7, B:222:0x0422, B:224:0x042d, B:225:0x0462, B:226:0x046f, B:228:0x0475, B:230:0x047c, B:231:0x0480, B:235:0x0496, B:243:0x04a9, B:245:0x04d3, B:246:0x04e2, B:247:0x04ed), top: B:260:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:173:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:178:0x031b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0362 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x0364  */
    /* JADX WARN: Code duplicated, block: B:212:0x03eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:236:0x049b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:237:0x049d  */
    /* JADX WARN: Code duplicated, block: B:254:0x050e  */
    /* JADX INFO: renamed from: d */
    public static C9594w9 m56870d(int i10, rq2 rq2Var, boolean z10, int i11, InterfaceC9444s9 interfaceC9444s9) {
        int iM55264h;
        int i12;
        int i13;
        boolean z11;
        boolean z12;
        C9594w9 c9594w9;
        int i14;
        C9594w9 c9220m9;
        C9594w9 c9705z9;
        C9594w9 c9370q9;
        byte[] bArr;
        int iM56876j;
        String strM53735a;
        String strConcat;
        int iM55249R = rq2Var.m55249R();
        int iM55249R2 = rq2Var.m55249R();
        int iM55249R3 = rq2Var.m55249R();
        int i15 = 0;
        int iM55249R4 = i10 >= 3 ? rq2Var.m55249R() : 0;
        if (i10 == 4) {
            iM55264h = rq2Var.m55264h();
            if (!z10) {
                iM55264h = ((iM55264h >> 24) << 21) | (iM55264h & 255) | (((iM55264h >> 8) & 255) << 7) | (((iM55264h >> 16) & 255) << 14);
            }
        } else {
            iM55264h = i10 == 3 ? rq2Var.m55264h() : rq2Var.m55254W();
        }
        int iM55250S = i10 >= 3 ? rq2Var.m55250S() : 0;
        if (iM55249R == 0 && iM55249R2 == 0 && iM55249R3 == 0 && iM55249R4 == 0 && iM55264h == 0 && iM55250S == 0) {
            rq2Var.m55238G(rq2Var.m55235D());
            return null;
        }
        int iM55237F = rq2Var.m55237F() + iM55264h;
        String str = "Id3Decoder";
        if (iM55237F > rq2Var.m55235D()) {
            t82.m56035c("Id3Decoder", "Frame size exceeds remaining tag data");
            rq2Var.m55238G(rq2Var.m55235D());
            return null;
        }
        if (interfaceC9444s9 != null) {
            rq2Var.m55238G(iM55237F);
            return null;
        }
        if (i10 == 3) {
            int i16 = iM55250S & 64;
            i12 = (iM55250S & 128) != 0 ? 1 : 0;
            iM55249R = 0;
            z12 = i16 != 0;
            z11 = (iM55250S & 32) != 0;
            i13 = i12;
        } else if (i10 == 4) {
            boolean z13 = (iM55250S & 64) != 0;
            int i17 = (iM55250S & 8) != 0 ? 1 : 0;
            z12 = (iM55250S & 4) != 0;
            iM55249R = (iM55250S & 2) != 0 ? 1 : 0;
            i13 = iM55250S & 1;
            int i18 = i17;
            z11 = z13;
            i12 = i18;
        } else {
            i12 = 0;
            i13 = 0;
            z11 = false;
            z12 = false;
            iM55249R = 0;
        }
        if (i12 != 0 || z12) {
            t82.m56035c("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            rq2Var.m55238G(iM55237F);
            return null;
        }
        if (z11) {
            rq2Var.m55241J(1);
            iM55264h--;
        }
        if (i13 != 0) {
            rq2Var.m55241J(4);
            iM55264h -= 4;
        }
        if (iM55249R != 0) {
            iM55264h = m56872f(rq2Var, iM55264h);
        }
        try {
            try {
                if (iM55249R == 84 && iM55249R2 == 88 && iM55249R3 == 88 && (i10 == 2 || iM55249R4 == 88)) {
                    if (iM55264h <= 0) {
                        iM55249R = iM55249R;
                        str = "Id3Decoder";
                        c9370q9 = null;
                    } else {
                        int iM55249R5 = rq2Var.m55249R();
                        int i19 = iM55264h - 1;
                        byte[] bArr2 = new byte[i19];
                        rq2Var.m55243L(bArr2, 0, i19);
                        int iM56875i = m56875i(bArr2, 0, iM55249R5);
                        c9370q9 = new C8813ba("TXXX", new String(bArr2, 0, iM56875i, m56873g(iM55249R5)), m56871e(bArr2, iM55249R5, iM56875i + m56877k(iM55249R5)));
                        str = "Id3Decoder";
                    }
                } else if (iM55249R == 84) {
                    String strM56874h = m56874h(i10, 84, iM55249R2, iM55249R3, iM55249R4);
                    if (iM55264h <= 0) {
                        iM55249R = iM55249R;
                        str = "Id3Decoder";
                        c9370q9 = null;
                    } else {
                        int iM55249R6 = rq2Var.m55249R();
                        int i20 = iM55264h - 1;
                        byte[] bArr3 = new byte[i20];
                        rq2Var.m55243L(bArr3, 0, i20);
                        c9370q9 = new C8813ba(strM56874h, null, m56871e(bArr3, iM55249R6, 0));
                        str = "Id3Decoder";
                    }
                } else {
                    if (iM55249R == 87) {
                        if (iM55249R2 != 88 || iM55249R3 != 88 || (i10 != 2 && iM55249R4 != 88)) {
                            i14 = 87;
                        }
                        if (iM55264h <= 0) {
                            iM55249R = iM55249R;
                            str = "Id3Decoder";
                            c9370q9 = null;
                        } else {
                            int iM55249R7 = rq2Var.m55249R();
                            int i21 = iM55264h - 1;
                            byte[] bArr4 = new byte[i21];
                            rq2Var.m55243L(bArr4, 0, i21);
                            int iM56875i2 = m56875i(bArr4, 0, iM55249R7);
                            String str2 = new String(bArr4, 0, iM56875i2, m56873g(iM55249R7));
                            int iM56877k = iM56875i2 + m56877k(iM55249R7);
                            c9370q9 = new C8849ca("WXXX", str2, m56879m(bArr4, iM56877k, m56876j(bArr4, iM56877k), StandardCharsets.ISO_8859_1));
                            str = "Id3Decoder";
                        }
                    } else {
                        i14 = iM55249R;
                    }
                    if (i14 == 87) {
                        String strM56874h2 = m56874h(i10, 87, iM55249R2, iM55249R3, iM55249R4);
                        byte[] bArr5 = new byte[iM55264h];
                        rq2Var.m55243L(bArr5, 0, iM55264h);
                        c9370q9 = new C8849ca(strM56874h2, null, new String(bArr5, 0, m56876j(bArr5, 0), StandardCharsets.ISO_8859_1));
                    } else {
                        if (i14 == 80) {
                            if (iM55249R2 == 82 && iM55249R3 == 73 && iM55249R4 == 86) {
                                byte[] bArr6 = new byte[iM55264h];
                                rq2Var.m55243L(bArr6, 0, iM55264h);
                                int iM56876j2 = m56876j(bArr6, 0);
                                c9370q9 = new C8775aa(new String(bArr6, 0, iM56876j2, StandardCharsets.ISO_8859_1), m56878l(bArr6, iM56876j2 + 1, iM55264h));
                            } else {
                                i14 = 80;
                            }
                        }
                        try {
                            if (i14 != 71) {
                                try {
                                    if (i10 != 2) {
                                        if (i14 != 65 && iM55249R2 == 80 && iM55249R3 == 73 && iM55249R4 == 67) {
                                            int iM55249R8 = rq2Var.m55249R();
                                            Charset charsetM56873g = m56873g(iM55249R8);
                                            int i22 = iM55264h - 1;
                                            bArr = new byte[i22];
                                            rq2Var.m55243L(bArr, 0, i22);
                                            if (i10 == 2) {
                                                iM55249R = iM55249R;
                                                strConcat = "image/".concat(String.valueOf(o54.m53735a(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                                if ("image/jpg".equals(strConcat)) {
                                                    strConcat = "image/jpeg";
                                                }
                                                iM56876j = 2;
                                            } else {
                                                iM55249R = iM55249R;
                                                iM56876j = m56876j(bArr, 0);
                                                strM53735a = o54.m53735a(new String(bArr, 0, iM56876j, StandardCharsets.ISO_8859_1));
                                                if (strM53735a.indexOf(47) == -1) {
                                                    strConcat = "image/".concat(strM53735a);
                                                } else {
                                                    strConcat = strM53735a;
                                                }
                                            }
                                            int i23 = bArr[iM56876j + 1] & 255;
                                            int i24 = iM56876j + 2;
                                            int iM56875i3 = m56875i(bArr, i24, iM55249R8);
                                            c9220m9 = new C9183l9(strConcat, new String(bArr, i24, iM56875i3 - i24, charsetM56873g), i23, m56878l(bArr, iM56875i3 + m56877k(iM55249R8), i22));
                                        } else {
                                            iM55249R = iM55249R;
                                            if (i14 == 67) {
                                                if (i14 != 67) {
                                                    if (i14 != 67) {
                                                        if (i14 != 77) {
                                                        }
                                                        String strM56874h3 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                        byte[] bArr7 = new byte[iM55264h];
                                                        rq2Var.m55243L(bArr7, 0, iM55264h);
                                                        c9220m9 = new C9220m9(strM56874h3, bArr7);
                                                    } else {
                                                        if (i14 != 77) {
                                                        }
                                                        String strM56874h4 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                        byte[] bArr8 = new byte[iM55264h];
                                                        rq2Var.m55243L(bArr8, 0, iM55264h);
                                                        c9220m9 = new C9220m9(strM56874h4, bArr8);
                                                    }
                                                } else if (i14 != 67) {
                                                    if (i14 != 77) {
                                                    }
                                                    String strM56874h5 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                    byte[] bArr9 = new byte[iM55264h];
                                                    rq2Var.m55243L(bArr9, 0, iM55264h);
                                                    c9220m9 = new C9220m9(strM56874h5, bArr9);
                                                } else {
                                                    if (i14 != 77) {
                                                    }
                                                    String strM56874h6 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                    byte[] bArr10 = new byte[iM55264h];
                                                    rq2Var.m55243L(bArr10, 0, iM55264h);
                                                    c9220m9 = new C9220m9(strM56874h6, bArr10);
                                                }
                                                c9370q9 = c9705z9;
                                            } else {
                                                if (i14 != 67) {
                                                    if (i14 != 67) {
                                                        if (i14 != 77) {
                                                        }
                                                        String strM56874h7 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                        byte[] bArr11 = new byte[iM55264h];
                                                        rq2Var.m55243L(bArr11, 0, iM55264h);
                                                        c9220m9 = new C9220m9(strM56874h7, bArr11);
                                                    } else {
                                                        if (i14 != 77) {
                                                        }
                                                        String strM56874h8 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                        byte[] bArr12 = new byte[iM55264h];
                                                        rq2Var.m55243L(bArr12, 0, iM55264h);
                                                        c9220m9 = new C9220m9(strM56874h8, bArr12);
                                                    }
                                                } else if (i14 != 67) {
                                                    if (i14 != 77) {
                                                    }
                                                    String strM56874h9 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                    byte[] bArr13 = new byte[iM55264h];
                                                    rq2Var.m55243L(bArr13, 0, iM55264h);
                                                    c9220m9 = new C9220m9(strM56874h9, bArr13);
                                                } else {
                                                    if (i14 != 77) {
                                                    }
                                                    String strM56874h10 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                    byte[] bArr14 = new byte[iM55264h];
                                                    rq2Var.m55243L(bArr14, 0, iM55264h);
                                                    c9220m9 = new C9220m9(strM56874h10, bArr14);
                                                }
                                                c9370q9 = c9705z9;
                                            }
                                        }
                                        c9370q9 = c9220m9;
                                    } else if (i14 != 80 && iM55249R2 == 73 && iM55249R3 == 67) {
                                        int iM55249R9 = rq2Var.m55249R();
                                        Charset charsetM56873g2 = m56873g(iM55249R9);
                                        int i25 = iM55264h - 1;
                                        bArr = new byte[i25];
                                        rq2Var.m55243L(bArr, 0, i25);
                                        if (i10 == 2) {
                                            iM55249R = iM55249R;
                                            strConcat = "image/".concat(String.valueOf(o54.m53735a(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                            if ("image/jpg".equals(strConcat)) {
                                                strConcat = "image/jpeg";
                                            }
                                            iM56876j = 2;
                                        } else {
                                            iM55249R = iM55249R;
                                            iM56876j = m56876j(bArr, 0);
                                            strM53735a = o54.m53735a(new String(bArr, 0, iM56876j, StandardCharsets.ISO_8859_1));
                                            if (strM53735a.indexOf(47) == -1) {
                                                strConcat = "image/".concat(strM53735a);
                                            } else {
                                                strConcat = strM53735a;
                                            }
                                        }
                                        int i26 = bArr[iM56876j + 1] & 255;
                                        int i27 = iM56876j + 2;
                                        int iM56875i4 = m56875i(bArr, i27, iM55249R9);
                                        c9220m9 = new C9183l9(strConcat, new String(bArr, i27, iM56875i4 - i27, charsetM56873g2), i26, m56878l(bArr, iM56875i4 + m56877k(iM55249R9), i25));
                                        c9370q9 = c9220m9;
                                    } else {
                                        iM55249R = iM55249R;
                                        if (i14 == 67 || iM55249R2 != 79 || iM55249R3 != 77 || (iM55249R4 != 77 && i10 != 2)) {
                                            if (i14 != 67 && iM55249R2 == 72 && iM55249R3 == 65 && iM55249R4 == 80) {
                                                int iM55237F2 = rq2Var.m55237F();
                                                int iM56876j3 = m56876j(rq2Var.m55239H(), iM55237F2);
                                                String str3 = new String(rq2Var.m55239H(), iM55237F2, iM56876j3 - iM55237F2, StandardCharsets.ISO_8859_1);
                                                rq2Var.m55238G(iM56876j3 + 1);
                                                int iM55258b = rq2Var.m55258b();
                                                int iM55258b2 = rq2Var.m55258b();
                                                if (iM55258b > iM55258b2) {
                                                    c9370q9 = null;
                                                } else {
                                                    long jM55256Y = rq2Var.m55256Y();
                                                    if (jM55256Y == 4294967295L) {
                                                        jM55256Y = -1;
                                                    }
                                                    long j10 = jM55256Y;
                                                    long jM55256Y2 = rq2Var.m55256Y();
                                                    if (jM55256Y2 == 4294967295L) {
                                                        jM55256Y2 = -1;
                                                    }
                                                    long j11 = jM55256Y2;
                                                    ArrayList arrayList = new ArrayList();
                                                    int i28 = iM55237F2 + iM55264h;
                                                    while (rq2Var.m55237F() < i28) {
                                                        C9594w9 c9594w9M56870d = m56870d(i10, rq2Var, z10, i11, null);
                                                        if (c9594w9M56870d != null) {
                                                            arrayList.add(c9594w9M56870d);
                                                        }
                                                        i15 = 0;
                                                    }
                                                    c9705z9 = new C9258n9(str3, iM55258b, iM55258b2, j10, j11, (C9594w9[]) arrayList.toArray(new C9594w9[i15]));
                                                }
                                            } else if (i14 != 67 && iM55249R2 == 84 && iM55249R3 == 79 && iM55249R4 == 67) {
                                                int iM55237F3 = rq2Var.m55237F();
                                                int iM56876j4 = m56876j(rq2Var.m55239H(), iM55237F3);
                                                String str4 = new String(rq2Var.m55239H(), iM55237F3, iM56876j4 - iM55237F3, StandardCharsets.ISO_8859_1);
                                                rq2Var.m55238G(iM56876j4 + 1);
                                                int iM55249R10 = rq2Var.m55249R();
                                                boolean z14 = (iM55249R10 & 2) != 0;
                                                int i29 = iM55249R10 & 1;
                                                int iM55249R11 = rq2Var.m55249R();
                                                String[] strArr = new String[iM55249R11];
                                                int i30 = 0;
                                                while (i30 < iM55249R11) {
                                                    int iM55237F4 = rq2Var.m55237F();
                                                    int i31 = iM55237F3;
                                                    int iM56876j5 = m56876j(rq2Var.m55239H(), iM55237F4);
                                                    String[] strArr2 = strArr;
                                                    strArr2[i30] = new String(rq2Var.m55239H(), iM55237F4, iM56876j5 - iM55237F4, StandardCharsets.ISO_8859_1);
                                                    rq2Var.m55238G(iM56876j5 + 1);
                                                    i30++;
                                                    iM55237F3 = i31;
                                                    iM55249R11 = iM55249R11;
                                                    str4 = str4;
                                                    strArr = strArr2;
                                                }
                                                int i32 = iM55237F3;
                                                String str5 = str4;
                                                String[] strArr3 = strArr;
                                                ArrayList arrayList2 = new ArrayList();
                                                int i33 = i32 + iM55264h;
                                                while (rq2Var.m55237F() < i33) {
                                                    C9594w9 c9594w9M56870d2 = m56870d(i10, rq2Var, z10, i11, null);
                                                    if (c9594w9M56870d2 != null) {
                                                        arrayList2.add(c9594w9M56870d2);
                                                    }
                                                }
                                                c9705z9 = new C9295o9(str5, z14, 1 == i29, strArr3, (C9594w9[]) arrayList2.toArray(new C9594w9[0]));
                                            } else if (i14 != 77 && iM55249R2 == 76 && iM55249R3 == 76 && iM55249R4 == 84) {
                                                int iM55250S2 = rq2Var.m55250S();
                                                int iM55254W = rq2Var.m55254W();
                                                int iM55254W2 = rq2Var.m55254W();
                                                int iM55249R12 = rq2Var.m55249R();
                                                int iM55249R13 = rq2Var.m55249R();
                                                gl2 gl2Var = new gl2();
                                                gl2Var.m49757a(rq2Var);
                                                int i34 = ((iM55264h - 10) * 8) / (iM55249R12 + iM55249R13);
                                                int[] iArr = new int[i34];
                                                int[] iArr2 = new int[i34];
                                                for (int i35 = 0; i35 < i34; i35++) {
                                                    int iM49766j = gl2Var.m49766j(iM55249R12);
                                                    int iM49766j2 = gl2Var.m49766j(iM55249R13);
                                                    iArr[i35] = iM49766j;
                                                    iArr2[i35] = iM49766j2;
                                                }
                                                c9705z9 = new C9705z9(iM55250S2, iM55254W, iM55254W2, iArr, iArr2);
                                            } else {
                                                String strM56874h11 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr15 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr15, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h11, bArr15);
                                                c9370q9 = c9220m9;
                                            }
                                            c9370q9 = c9705z9;
                                        } else if (iM55264h < 4) {
                                            c9370q9 = null;
                                        } else {
                                            int iM55249R14 = rq2Var.m55249R();
                                            Charset charsetM56873g3 = m56873g(iM55249R14);
                                            byte[] bArr16 = new byte[3];
                                            rq2Var.m55243L(bArr16, 0, 3);
                                            String str6 = new String(bArr16, 0, 3);
                                            int i36 = iM55264h - 4;
                                            byte[] bArr17 = new byte[i36];
                                            rq2Var.m55243L(bArr17, 0, i36);
                                            int iM56875i5 = m56875i(bArr17, 0, iM55249R14);
                                            String str7 = new String(bArr17, 0, iM56875i5, charsetM56873g3);
                                            int iM56877k2 = iM56875i5 + m56877k(iM55249R14);
                                            c9370q9 = new C9370q9(str6, str7, m56879m(bArr17, iM56877k2, m56875i(bArr17, iM56877k2, iM55249R14), charsetM56873g3));
                                        }
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    rq2Var.m55238G(iM55237F);
                                    c9594w9 = null;
                                } catch (OutOfMemoryError e11) {
                                    e = e11;
                                    rq2Var.m55238G(iM55237F);
                                    c9594w9 = null;
                                }
                                if (c9594w9 == null) {
                                    String strM56874h12 = m56874h(i10, iM55249R, iM55249R2, iM55249R3, iM55249R4);
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(strM56874h12).length() + 39 + String.valueOf(iM55264h).length());
                                    sb2.append("Failed to decode frame: id=");
                                    sb2.append(strM56874h12);
                                    sb2.append(", frameSize=");
                                    sb2.append(iM55264h);
                                    t82.m56036d(str, sb2.toString(), e);
                                }
                                return c9594w9;
                            }
                            if (iM55249R2 != 69 || iM55249R3 != 79) {
                                i14 = 71;
                                if (i10 != 2) {
                                    if (i14 != 80) {
                                    }
                                    iM55249R = iM55249R;
                                    if (i14 == 67) {
                                        if (i14 != 67) {
                                            if (i14 != 67) {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h13 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr18 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr18, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h13, bArr18);
                                                c9370q9 = c9220m9;
                                            } else {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h14 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr19 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr19, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h14, bArr19);
                                                c9370q9 = c9220m9;
                                            }
                                        } else if (i14 != 67) {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h15 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr110 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr110, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h15, bArr110);
                                            c9370q9 = c9220m9;
                                        } else {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h16 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr111 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr111, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h16, bArr111);
                                            c9370q9 = c9220m9;
                                        }
                                        c9370q9 = c9705z9;
                                    } else {
                                        if (i14 != 67) {
                                            if (i14 != 67) {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h17 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr112 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr112, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h17, bArr112);
                                                c9370q9 = c9220m9;
                                            } else {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h18 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr113 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr113, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h18, bArr113);
                                                c9370q9 = c9220m9;
                                            }
                                        } else if (i14 != 67) {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h19 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr114 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr114, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h19, bArr114);
                                            c9370q9 = c9220m9;
                                        } else {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h110 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr115 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr115, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h110, bArr115);
                                            c9370q9 = c9220m9;
                                        }
                                        c9370q9 = c9705z9;
                                    }
                                } else {
                                    if (i14 != 65) {
                                    }
                                    iM55249R = iM55249R;
                                    if (i14 == 67) {
                                        if (i14 != 67) {
                                            if (i14 != 67) {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h111 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr116 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr116, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h111, bArr116);
                                                c9370q9 = c9220m9;
                                            } else {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h112 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr117 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr117, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h112, bArr117);
                                                c9370q9 = c9220m9;
                                            }
                                        } else if (i14 != 67) {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h113 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr118 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr118, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h113, bArr118);
                                            c9370q9 = c9220m9;
                                        } else {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h114 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr119 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr119, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h114, bArr119);
                                            c9370q9 = c9220m9;
                                        }
                                        c9370q9 = c9705z9;
                                    } else {
                                        if (i14 != 67) {
                                            if (i14 != 67) {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h115 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr1110 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr1110, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h115, bArr1110);
                                                c9370q9 = c9220m9;
                                            } else {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h116 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr1111 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr1111, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h116, bArr1111);
                                                c9370q9 = c9220m9;
                                            }
                                        } else if (i14 != 67) {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h117 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr1112 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr1112, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h117, bArr1112);
                                            c9370q9 = c9220m9;
                                        } else {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h118 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr1113 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr1113, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h118, bArr1113);
                                            c9370q9 = c9220m9;
                                        }
                                        c9370q9 = c9705z9;
                                    }
                                }
                                if (c9594w9 == null) {
                                    String strM56874h119 = m56874h(i10, iM55249R, iM55249R2, iM55249R3, iM55249R4);
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(strM56874h119).length() + 39 + String.valueOf(iM55264h).length());
                                    sb3.append("Failed to decode frame: id=");
                                    sb3.append(strM56874h119);
                                    sb3.append(", frameSize=");
                                    sb3.append(iM55264h);
                                    t82.m56036d(str, sb3.toString(), e);
                                }
                                return c9594w9;
                            }
                            if (iM55249R4 != 66 && i10 != 2) {
                                i14 = 71;
                                if (i10 != 2) {
                                    if (i14 != 80) {
                                    }
                                    iM55249R = iM55249R;
                                    if (i14 == 67) {
                                        if (i14 != 67) {
                                            if (i14 != 67) {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h1110 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr1114 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr1114, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h1110, bArr1114);
                                                c9370q9 = c9220m9;
                                            } else {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h1111 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr1115 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr1115, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h1111, bArr1115);
                                                c9370q9 = c9220m9;
                                            }
                                        } else if (i14 != 67) {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h1112 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr1116 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr1116, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h1112, bArr1116);
                                            c9370q9 = c9220m9;
                                        } else {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h1113 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr1117 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr1117, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h1113, bArr1117);
                                            c9370q9 = c9220m9;
                                        }
                                        c9370q9 = c9705z9;
                                    } else {
                                        if (i14 != 67) {
                                            if (i14 != 67) {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h1114 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr1118 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr1118, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h1114, bArr1118);
                                                c9370q9 = c9220m9;
                                            } else {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h1115 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr1119 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr1119, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h1115, bArr1119);
                                                c9370q9 = c9220m9;
                                            }
                                        } else if (i14 != 67) {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h1116 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr11110 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr11110, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h1116, bArr11110);
                                            c9370q9 = c9220m9;
                                        } else {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h1117 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr11111 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr11111, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h1117, bArr11111);
                                            c9370q9 = c9220m9;
                                        }
                                        c9370q9 = c9705z9;
                                    }
                                } else {
                                    if (i14 != 65) {
                                    }
                                    iM55249R = iM55249R;
                                    if (i14 == 67) {
                                        if (i14 != 67) {
                                            if (i14 != 67) {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h1118 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr11112 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr11112, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h1118, bArr11112);
                                                c9370q9 = c9220m9;
                                            } else {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h1119 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr11113 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr11113, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h1119, bArr11113);
                                                c9370q9 = c9220m9;
                                            }
                                        } else if (i14 != 67) {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h11110 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr11114 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr11114, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h11110, bArr11114);
                                            c9370q9 = c9220m9;
                                        } else {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h11111 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr11115 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr11115, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h11111, bArr11115);
                                            c9370q9 = c9220m9;
                                        }
                                        c9370q9 = c9705z9;
                                    } else {
                                        if (i14 != 67) {
                                            if (i14 != 67) {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h11112 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr11116 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr11116, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h11112, bArr11116);
                                                c9370q9 = c9220m9;
                                            } else {
                                                if (i14 != 77) {
                                                }
                                                String strM56874h11113 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                                byte[] bArr11117 = new byte[iM55264h];
                                                rq2Var.m55243L(bArr11117, 0, iM55264h);
                                                c9220m9 = new C9220m9(strM56874h11113, bArr11117);
                                                c9370q9 = c9220m9;
                                            }
                                        } else if (i14 != 67) {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h11114 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr11118 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr11118, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h11114, bArr11118);
                                            c9370q9 = c9220m9;
                                        } else {
                                            if (i14 != 77) {
                                            }
                                            String strM56874h11115 = m56874h(i10, i14, iM55249R2, iM55249R3, iM55249R4);
                                            byte[] bArr11119 = new byte[iM55264h];
                                            rq2Var.m55243L(bArr11119, 0, iM55264h);
                                            c9220m9 = new C9220m9(strM56874h11115, bArr11119);
                                            c9370q9 = c9220m9;
                                        }
                                        c9370q9 = c9705z9;
                                    }
                                }
                                if (c9594w9 == null) {
                                    String strM56874h1120 = m56874h(i10, iM55249R, iM55249R2, iM55249R3, iM55249R4);
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(strM56874h1120).length() + 39 + String.valueOf(iM55264h).length());
                                    sb4.append("Failed to decode frame: id=");
                                    sb4.append(strM56874h1120);
                                    sb4.append(", frameSize=");
                                    sb4.append(iM55264h);
                                    t82.m56036d(str, sb4.toString(), e);
                                }
                                return c9594w9;
                            }
                            try {
                                int iM55249R15 = rq2Var.m55249R();
                                Charset charsetM56873g4 = m56873g(iM55249R15);
                                int i37 = iM55264h - 1;
                                byte[] bArr20 = new byte[i37];
                                rq2Var.m55243L(bArr20, 0, i37);
                                int iM56876j6 = m56876j(bArr20, 0);
                                str = "Id3Decoder";
                                String strM58230h = C9676yh.m58230h(new String(bArr20, 0, iM56876j6, StandardCharsets.ISO_8859_1));
                                int i38 = iM56876j6 + 1;
                                int iM56875i6 = m56875i(bArr20, i38, iM55249R15);
                                String strM56879m = m56879m(bArr20, i38, iM56875i6, charsetM56873g4);
                                int iM56877k3 = iM56875i6 + m56877k(iM55249R15);
                                int iM56875i7 = m56875i(bArr20, iM56877k3, iM55249R15);
                                iM55249R = iM55249R;
                                c9370q9 = new C9407r9(strM58230h, strM56879m, m56879m(bArr20, iM56877k3, iM56875i7, charsetM56873g4), m56878l(bArr20, iM56875i7 + m56877k(iM55249R15), i37));
                            } catch (Exception e12) {
                                e = e12;
                                str = "Id3Decoder";
                                iM55249R = iM55249R;
                                rq2Var.m55238G(iM55237F);
                                c9594w9 = null;
                            } catch (OutOfMemoryError e13) {
                                e = e13;
                                str = "Id3Decoder";
                                iM55249R = iM55249R;
                                rq2Var.m55238G(iM55237F);
                                c9594w9 = null;
                            }
                        } catch (Exception e14) {
                            e = e14;
                        } catch (OutOfMemoryError e15) {
                            e = e15;
                        }
                    }
                    str = "Id3Decoder";
                }
                rq2Var.m55238G(iM55237F);
                c9594w9 = c9370q9;
                e = null;
            } catch (Throwable th2) {
                rq2Var.m55238G(iM55237F);
                throw th2;
            }
        } catch (Exception e16) {
            e = e16;
            iM55249R = iM55249R;
            str = "Id3Decoder";
            rq2Var.m55238G(iM55237F);
            c9594w9 = null;
            if (c9594w9 == null) {
                String strM56874h1121 = m56874h(i10, iM55249R, iM55249R2, iM55249R3, iM55249R4);
                StringBuilder sb5 = new StringBuilder(String.valueOf(strM56874h1121).length() + 39 + String.valueOf(iM55264h).length());
                sb5.append("Failed to decode frame: id=");
                sb5.append(strM56874h1121);
                sb5.append(", frameSize=");
                sb5.append(iM55264h);
                t82.m56036d(str, sb5.toString(), e);
            }
            return c9594w9;
        } catch (OutOfMemoryError e17) {
            e = e17;
            iM55249R = iM55249R;
            str = "Id3Decoder";
            rq2Var.m55238G(iM55237F);
            c9594w9 = null;
            if (c9594w9 == null) {
                String strM56874h1122 = m56874h(i10, iM55249R, iM55249R2, iM55249R3, iM55249R4);
                StringBuilder sb6 = new StringBuilder(String.valueOf(strM56874h1122).length() + 39 + String.valueOf(iM55264h).length());
                sb6.append("Failed to decode frame: id=");
                sb6.append(strM56874h1122);
                sb6.append(", frameSize=");
                sb6.append(iM55264h);
                t82.m56036d(str, sb6.toString(), e);
            }
            return c9594w9;
        }
        if (c9594w9 == null) {
            String strM56874h1123 = m56874h(i10, iM55249R, iM55249R2, iM55249R3, iM55249R4);
            StringBuilder sb7 = new StringBuilder(String.valueOf(strM56874h1123).length() + 39 + String.valueOf(iM55264h).length());
            sb7.append("Failed to decode frame: id=");
            sb7.append(strM56874h1123);
            sb7.append(", frameSize=");
            sb7.append(iM55264h);
            t82.m56036d(str, sb7.toString(), e);
        }
        return c9594w9;
    }

    /* JADX INFO: renamed from: e */
    public static m94 m56871e(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return m94.m52736s("");
        }
        dc4 dc4Var = m94.f52503b;
        i94 i94Var = new i94();
        int iM56875i = m56875i(bArr, i11, i10);
        while (i11 < iM56875i) {
            i94Var.m50653g(new String(bArr, i11, iM56875i - i11, m56873g(i10)));
            i11 = m56877k(i10) + iM56875i;
            iM56875i = m56875i(bArr, i11, i10);
        }
        m94 m94VarM50656j = i94Var.m50656j();
        return m94VarM50656j.isEmpty() ? m94.m52736s("") : m94VarM50656j;
    }

    /* JADX INFO: renamed from: f */
    public static int m56872f(rq2 rq2Var, int i10) {
        byte[] bArrM55239H = rq2Var.m55239H();
        int iM55237F = rq2Var.m55237F();
        int i11 = iM55237F;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iM55237F + i10) {
                return i10;
            }
            if ((bArrM55239H[i11] & 255) == 255 && bArrM55239H[i12] == 0) {
                System.arraycopy(bArrM55239H, i11 + 2, bArrM55239H, i12, (i10 - (i11 - iM55237F)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: g */
    public static Charset m56873g(int i10) {
        if (i10 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i10 != 2) {
            return i10 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    /* JADX INFO: renamed from: h */
    public static String m56874h(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    /* JADX INFO: renamed from: i */
    public static int m56875i(byte[] bArr, int i10, int i11) {
        int iM56876j = m56876j(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iM56876j;
        }
        while (true) {
            int length = bArr.length;
            if (iM56876j >= length - 1) {
                return length;
            }
            int i12 = iM56876j + 1;
            if ((iM56876j - i10) % 2 == 0 && bArr[i12] == 0) {
                return iM56876j;
            }
            iM56876j = m56876j(bArr, i12);
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m56876j(byte[] bArr, int i10) {
        while (true) {
            int length = bArr.length;
            if (i10 >= length) {
                return length;
            }
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m56877k(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: l */
    public static byte[] m56878l(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? m93.f52495b : Arrays.copyOfRange(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: m */
    public static String m56879m(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }
}
