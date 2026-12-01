package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.jieli.jl_rcsp.constant.WatchConstant;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fc */
/* JADX INFO: loaded from: classes4.dex */
public final class C8963fc {
    /* JADX INFO: renamed from: a */
    public static void m49169a(int i10, C9524ue c9524ue, gt5 gt5Var, C9524ue c9524ue2, C9524ue... c9524ueArr) {
        if (c9524ue2 == null) {
            c9524ue2 = new C9524ue(-9223372036854775807L, new InterfaceC9486td[0]);
        }
        if (c9524ue != null) {
            m94 m94VarM56545d = c9524ue.m56545d(xk3.class);
            int size = m94VarM56545d.size();
            for (int i11 = 0; i11 < size; i11++) {
                xk3 xk3Var = (xk3) m94VarM56545d.get(i11);
                if (!xk3Var.f59785a.equals(MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS) || i10 == 2) {
                    c9524ue2 = c9524ue2.m56548g(xk3Var);
                }
            }
        }
        for (C9524ue c9524ue3 : c9524ueArr) {
            c9524ue2 = c9524ue2.m56547f(c9524ue3);
        }
        if (c9524ue2.m56542a() > 0) {
            gt5Var.m50016r0(c9524ue2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m49170b(int i10, C9516u6 c9516u6, gt5 gt5Var) {
        if (i10 == 1 && c9516u6.m56424b()) {
            gt5Var.m50003l(c9516u6.f57785a);
            gt5Var.m50005m(c9516u6.f57786b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02b1 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:7:0x0020, B:9:0x0028, B:20:0x0065, B:22:0x0070, B:24:0x007c, B:27:0x0088, B:30:0x0095, B:33:0x00a2, B:36:0x00af, B:39:0x00bd, B:41:0x00c9, B:49:0x00e4, B:50:0x0102, B:51:0x0114, B:54:0x0120, B:57:0x012d, B:60:0x013a, B:63:0x0147, B:66:0x0154, B:69:0x0161, B:72:0x016e, B:75:0x017b, B:78:0x0188, B:81:0x0195, B:85:0x01a6, B:87:0x01ac, B:89:0x01c0, B:90:0x01c7, B:92:0x01ce, B:97:0x01d9, B:102:0x01e5, B:146:0x02b1, B:103:0x01fa, B:105:0x0201, B:107:0x020d, B:108:0x021f, B:121:0x0249, B:124:0x0256, B:127:0x0263, B:130:0x0270, B:133:0x027c, B:136:0x0288, B:139:0x0292, B:142:0x029e, B:145:0x02aa, B:147:0x02ce, B:148:0x02d5), top: B:153:0x0020 }] */
    /* JADX INFO: renamed from: c */
    public static InterfaceC9486td m49171c(rq2 rq2Var, boolean z10) {
        String str;
        InterfaceC9486td c9183l9;
        int iM55237F = rq2Var.m55237F();
        int iM55258b = rq2Var.m55258b();
        InterfaceC9486td interfaceC9486tdM49172d = null;
        if (iM55258b < 8) {
            t82.m56035c("MetadataUtil", "Skipped empty metadata entry");
            return null;
        }
        int i10 = iM55237F + iM55258b;
        int iM55258b2 = rq2Var.m55258b();
        int i11 = iM55258b2 >> 24;
        try {
            if (i10 - rq2Var.m55237F() < 8) {
                String strM54343a = po3.m54343a(iM55258b2);
                StringBuilder sb2 = new StringBuilder(strM54343a.length() + 30);
                sb2.append("Skipped empty metadata entry: ");
                sb2.append(strM54343a);
                t82.m56035c("MetadataUtil", sb2.toString());
            } else {
                int i12 = i11 & 255;
                if (i12 == 169 || i12 == 253) {
                    int i13 = iM55258b2 & 16777215;
                    if (i13 == 6516084) {
                        int iM55258b3 = rq2Var.m55258b();
                        if (rq2Var.m55258b() == 1684108385) {
                            rq2Var.m55241J(8);
                            String strM55268l = rq2Var.m55268l(iM55258b3 - 16);
                            interfaceC9486tdM49172d = new C9370q9("und", strM55268l, strM55268l);
                        } else {
                            t82.m56035c("MetadataUtil", "Failed to parse comment attribute: ".concat(po3.m54343a(iM55258b2)));
                        }
                    } else if (i13 == 7233901 || i13 == 7631467) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "TIT2", rq2Var);
                    } else if (i13 == 6516589 || i13 == 7828084) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "TCOM", rq2Var);
                    } else if (i13 == 6578553) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "TDRC", rq2Var);
                    } else if (i13 == 4280916) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "TPE1", rq2Var);
                    } else if (i13 == 7630703) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "TSSE", rq2Var);
                    } else if (i13 == 6384738) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "TALB", rq2Var);
                    } else if (i13 == 7108978) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "USLT", rq2Var);
                    } else if (i13 == 6776174) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "TCON", rq2Var);
                    } else if (i13 == 6779504) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "TIT1", rq2Var);
                    } else if (i13 == 7173742) {
                        interfaceC9486tdM49172d = m49172d(iM55258b2, "MVNM", rq2Var);
                    } else if (i13 == 7173737) {
                        interfaceC9486tdM49172d = m49173e(iM55258b2, "MVIN", rq2Var, true, false);
                    } else {
                        String strM54343a2 = po3.m54343a(iM55258b2);
                        StringBuilder sb3 = new StringBuilder(strM54343a2.length() + 32);
                        sb3.append("Skipped unknown metadata entry: ");
                        sb3.append(strM54343a2);
                        t82.m56033a("MetadataUtil", sb3.toString());
                    }
                } else if (iM55258b2 == 1735291493) {
                    String strM57771a = C9631x9.m57771a(m49174f(rq2Var) - 1);
                    if (strM57771a != null) {
                        c9183l9 = new C8813ba("TCON", null, m94.m52736s(strM57771a));
                        interfaceC9486tdM49172d = c9183l9;
                    } else {
                        t82.m56035c("MetadataUtil", "Failed to parse standard genre code");
                    }
                } else if (iM55258b2 == 1684632427) {
                    interfaceC9486tdM49172d = m49175g(1684632427, "TPOS", rq2Var);
                } else if (iM55258b2 == 1953655662) {
                    interfaceC9486tdM49172d = m49175g(1953655662, "TRCK", rq2Var);
                } else if (iM55258b2 == 1953329263) {
                    interfaceC9486tdM49172d = m49173e(1953329263, "TBPM", rq2Var, true, false);
                } else if (iM55258b2 == 1668311404) {
                    interfaceC9486tdM49172d = m49173e(1668311404, "TCMP", rq2Var, true, true);
                } else if (iM55258b2 == 1668249202) {
                    int iM55258b4 = rq2Var.m55258b();
                    if (rq2Var.m55258b() == 1684108385) {
                        int iM55258b5 = rq2Var.m55258b();
                        byte[] bArr = C9558vb.f58394a;
                        int i14 = iM55258b5 & 16777215;
                        if (i14 == 13) {
                            str = "image/jpeg";
                        } else if (i14 == 14) {
                            str = "image/png";
                            i14 = 14;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(i14).length() + 30);
                            sb4.append("Unrecognized cover art flags: ");
                            sb4.append(i14);
                            t82.m56035c("MetadataUtil", sb4.toString());
                        } else {
                            rq2Var.m55241J(4);
                            int i15 = iM55258b4 - 16;
                            byte[] bArr2 = new byte[i15];
                            rq2Var.m55243L(bArr2, 0, i15);
                            c9183l9 = new C9183l9(str, null, 3, bArr2);
                            interfaceC9486tdM49172d = c9183l9;
                        }
                    } else {
                        t82.m56035c("MetadataUtil", "Failed to parse cover art attribute");
                    }
                } else if (iM55258b2 == 1631670868) {
                    interfaceC9486tdM49172d = m49172d(1631670868, "TPE2", rq2Var);
                } else if (iM55258b2 == 1936682605) {
                    interfaceC9486tdM49172d = m49172d(1936682605, "TSOT", rq2Var);
                } else if (iM55258b2 == 1936679276) {
                    interfaceC9486tdM49172d = m49172d(1936679276, "TSOA", rq2Var);
                } else if (iM55258b2 == 1936679282) {
                    interfaceC9486tdM49172d = m49172d(1936679282, "TSOP", rq2Var);
                } else if (iM55258b2 == 1936679265) {
                    interfaceC9486tdM49172d = m49172d(1936679265, "TSO2", rq2Var);
                } else if (iM55258b2 == 1936679791) {
                    interfaceC9486tdM49172d = m49172d(1936679791, "TSOC", rq2Var);
                } else if (iM55258b2 == 1920233063) {
                    interfaceC9486tdM49172d = m49173e(1920233063, "ITUNESADVISORY", rq2Var, false, false);
                } else if (iM55258b2 == 1885823344) {
                    interfaceC9486tdM49172d = m49173e(1885823344, "ITUNESGAPLESS", rq2Var, false, true);
                } else if (iM55258b2 == 1936683886) {
                    interfaceC9486tdM49172d = m49172d(1936683886, "TVSHOWSORT", rq2Var);
                } else if (iM55258b2 == 1953919848) {
                    interfaceC9486tdM49172d = m49172d(1953919848, "TVSHOW", rq2Var);
                } else if (iM55258b2 == 757935405) {
                    String strM55268l2 = null;
                    String strM55268l3 = null;
                    int i16 = -1;
                    int i17 = -1;
                    while (rq2Var.m55237F() < i10) {
                        int iM55237F2 = rq2Var.m55237F();
                        int iM55258b6 = rq2Var.m55258b();
                        int iM55258b7 = rq2Var.m55258b();
                        rq2Var.m55241J(4);
                        if (iM55258b7 == 1835360622) {
                            strM55268l2 = rq2Var.m55268l(iM55258b6 - 12);
                        } else {
                            int i18 = iM55258b6 - 12;
                            if (iM55258b7 == 1851878757) {
                                strM55268l3 = rq2Var.m55268l(i18);
                            } else {
                                if (iM55258b7 == 1684108385) {
                                    i17 = iM55258b6;
                                }
                                if (iM55258b7 == 1684108385) {
                                    i16 = iM55237F2;
                                }
                                rq2Var.m55241J(i18);
                            }
                        }
                    }
                    if (strM55268l2 != null && strM55268l3 != null && i16 != -1) {
                        rq2Var.m55238G(i16);
                        rq2Var.m55241J(16);
                        interfaceC9486tdM49172d = new C9668y9(strM55268l2, strM55268l3, rq2Var.m55268l(i17 - 16));
                    }
                } else {
                    String strM54343a3 = po3.m54343a(iM55258b2);
                    StringBuilder sb5 = new StringBuilder(strM54343a3.length() + 32);
                    sb5.append("Skipped unknown metadata entry: ");
                    sb5.append(strM54343a3);
                    t82.m56033a("MetadataUtil", sb5.toString());
                }
            }
            rq2Var.m55238G(i10);
            return interfaceC9486tdM49172d;
        } catch (Throwable th2) {
            rq2Var.m55238G(i10);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C8813ba m49172d(int i10, String str, rq2 rq2Var) {
        int iM55258b = rq2Var.m55258b();
        if (rq2Var.m55258b() == 1684108385) {
            rq2Var.m55241J(8);
            return new C8813ba(str, null, m94.m52736s(rq2Var.m55268l(iM55258b - 16)));
        }
        t82.m56035c("MetadataUtil", "Failed to parse text attribute: ".concat(po3.m54343a(i10)));
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static C9594w9 m49173e(int i10, String str, rq2 rq2Var, boolean z10, boolean z11) {
        int iM49174f = m49174f(rq2Var);
        if (z11) {
            iM49174f = Math.min(1, iM49174f);
        }
        if (iM49174f >= 0) {
            return z10 ? new C8813ba(str, null, m94.m52736s(Integer.toString(iM49174f))) : new C9370q9("und", str, Integer.toString(iM49174f));
        }
        t82.m56035c("MetadataUtil", "Failed to parse uint8 attribute: ".concat(po3.m54343a(i10)));
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static int m49174f(rq2 rq2Var) {
        int iM55258b = rq2Var.m55258b();
        if (rq2Var.m55258b() == 1684108385) {
            rq2Var.m55241J(8);
            int i10 = iM55258b - 16;
            if (i10 == 1) {
                return rq2Var.m55249R();
            }
            if (i10 == 2) {
                return rq2Var.m55250S();
            }
            if (i10 == 3) {
                return rq2Var.m55254W();
            }
            if (i10 == 4 && (rq2Var.m55244M() & 128) == 0) {
                return rq2Var.m55264h();
            }
        }
        t82.m56035c("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public static C8813ba m49175g(int i10, String str, rq2 rq2Var) {
        int iM55258b = rq2Var.m55258b();
        if (rq2Var.m55258b() == 1684108385 && iM55258b >= 22) {
            rq2Var.m55241J(10);
            int iM55250S = rq2Var.m55250S();
            if (iM55250S > 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(iM55250S).length());
                sb2.append(iM55250S);
                String string = sb2.toString();
                int iM55250S2 = rq2Var.m55250S();
                if (iM55250S2 > 0) {
                    StringBuilder sb3 = new StringBuilder(string.length() + 1 + String.valueOf(iM55250S2).length());
                    sb3.append(string);
                    sb3.append(WatchConstant.FAT_FS_ROOT);
                    sb3.append(iM55250S2);
                    string = sb3.toString();
                }
                return new C8813ba(str, null, m94.m52736s(string));
            }
        }
        t82.m56035c("MetadataUtil", "Failed to parse index/count attribute: ".concat(po3.m54343a(i10)));
        return null;
    }
}
