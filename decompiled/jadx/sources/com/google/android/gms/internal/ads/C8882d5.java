package com.google.android.gms.internal.ads;

import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.UIMsg;
import com.qix.library.command.CommandCode;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.d5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8882d5 {

    /* JADX INFO: renamed from: a */
    public static final int[] f45718a = {2002, 2000, ScreenUtil.DEFAULT_HEIGHT, 1601, FeatureCodes.ADVANCE_BEAUTY, 1001, 1000, 960, 800, 800, 480, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, 2048};

    /* JADX WARN: Code duplicated, block: B:147:0x020c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0212  */
    /* JADX WARN: Code duplicated, block: B:156:0x0226  */
    /* JADX WARN: Code duplicated, block: B:158:0x023a A[LOOP:2: B:157:0x0238->B:158:0x023a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x0249  */
    /* JADX WARN: Code duplicated, block: B:163:0x0252  */
    /* JADX WARN: Code duplicated, block: B:165:0x025c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0261  */
    /* JADX WARN: Code duplicated, block: B:170:0x026c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0272  */
    /* JADX WARN: Code duplicated, block: B:179:0x029e  */
    /* JADX WARN: Code duplicated, block: B:182:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:183:0x02af  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:185:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:187:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:188:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:189:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:190:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:191:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:192:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:195:0x02c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x02d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:205:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:208:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:209:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:210:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:214:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:217:0x02f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x02fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:221:0x0300  */
    /* JADX WARN: Code duplicated, block: B:223:0x0303  */
    /* JADX WARN: Code duplicated, block: B:225:0x0306  */
    /* JADX WARN: Code duplicated, block: B:227:0x032d  */
    /* JADX WARN: Code duplicated, block: B:228:0x032f  */
    /* JADX WARN: Code duplicated, block: B:229:0x0332  */
    /* JADX WARN: Code duplicated, block: B:230:0x0334  */
    /* JADX WARN: Code duplicated, block: B:231:0x0336  */
    /* JADX WARN: Code duplicated, block: B:233:0x033a  */
    /* JADX WARN: Code duplicated, block: B:235:0x037f  */
    /* JADX INFO: renamed from: a */
    public static lv5 m48055a(rq2 rq2Var, String str, String str2, zzq zzqVar) throws C8896dj {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z10;
        int i19;
        boolean zM49765i;
        int iM49766j;
        int iM49766j2;
        int iM49766j3;
        int i20;
        boolean z11;
        int i21;
        int i22;
        int i23;
        int i24;
        int iM49759c;
        int iM49766j4;
        int i25;
        gl2 gl2Var = new gl2();
        gl2Var.m49757a(rq2Var);
        int iM49759c2 = gl2Var.m49759c();
        int iM49766j5 = gl2Var.m49766j(3);
        if (iM49766j5 > 1) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM49766j5).length() + 30);
            sb2.append("Unsupported AC-4 DSI version: ");
            sb2.append(iM49766j5);
            throw C8896dj.m48238c(sb2.toString());
        }
        int iM49766j6 = gl2Var.m49766j(7);
        int i26 = true != gl2Var.m49765i() ? 44100 : 48000;
        gl2Var.m49764h(4);
        int iM49766j7 = gl2Var.m49766j(9);
        if (iM49766j6 > 1) {
            if (iM49766j5 == 0) {
                throw C8896dj.m48238c("Invalid AC-4 DSI version: 0");
            }
            if (gl2Var.m49765i()) {
                gl2Var.m49764h(16);
                if (gl2Var.m49765i()) {
                    gl2Var.m49764h(128);
                }
            }
        }
        if (iM49766j5 == 1) {
            if (!m48061g(gl2Var)) {
                throw C8896dj.m48238c("Invalid AC-4 DSI bitrate.");
            }
            gl2Var.m49769m();
        }
        C8808b5 c8808b5 = new C8808b5(null);
        int i27 = 0;
        while (true) {
            if (i27 < iM49766j7) {
                if (iM49766j5 == 0) {
                    zM49765i = gl2Var.m49765i();
                    iM49766j = gl2Var.m49766j(5);
                    iM49766j2 = gl2Var.m49766j(5);
                    iM49766j3 = 0;
                    i20 = 0;
                    z11 = false;
                } else {
                    int iM49766j8 = gl2Var.m49766j(8);
                    iM49766j3 = gl2Var.m49766j(8);
                    if (iM49766j3 == 255) {
                        iM49766j3 = gl2Var.m49766j(16) + 255;
                    }
                    if (iM49766j8 > 2) {
                        gl2Var.m49764h(iM49766j3 * 8);
                        i27++;
                    } else {
                        int iM49759c3 = (iM49759c2 - gl2Var.m49759c()) / 8;
                        iM49766j = gl2Var.m49766j(5);
                        iM49766j2 = iM49766j8;
                        z11 = iM49766j == 31;
                        i20 = iM49759c3;
                        zM49765i = false;
                    }
                }
                c8808b5.f44280f = iM49766j2;
                if (zM49765i || z11 || iM49766j != 6) {
                    c8808b5.f44281g = gl2Var.m49766j(3);
                    if (gl2Var.m49765i()) {
                        gl2Var.m49764h(5);
                    }
                    gl2Var.m49764h(2);
                    if (iM49766j5 == 1) {
                        if (iM49766j2 != 1) {
                            if (iM49766j2 == 2) {
                                iM49766j2 = 2;
                                gl2Var.m49764h(2);
                            }
                            if (iM49766j2 <= 0) {
                                i10 = 8;
                                i11 = 5;
                            } else {
                                if (!gl2Var.m49765i() && !m48061g(gl2Var)) {
                                    throw C8896dj.m48238c("Can't parse bitrate DSI.");
                                }
                                if (gl2Var.m49765i()) {
                                    gl2Var.m49769m();
                                    gl2Var.m49771o(gl2Var.m49766j(16));
                                    i11 = 5;
                                    iM49766j4 = gl2Var.m49766j(5);
                                    for (i25 = 0; i25 < iM49766j4; i25++) {
                                        gl2Var.m49764h(3);
                                        gl2Var.m49764h(8);
                                    }
                                    i10 = 8;
                                } else {
                                    i10 = 8;
                                    i11 = 5;
                                }
                            }
                            gl2Var.m49769m();
                            if (iM49766j5 == 1) {
                                iM49759c = ((i21 - gl2Var.m49759c()) / i10) - i20;
                                if (iM49766j3 < iM49759c) {
                                    throw C8896dj.m48238c("pres_bytes is smaller than presentation bytes read.");
                                }
                                gl2Var.m49771o(iM49766j3 - iM49759c);
                            }
                            if (c8808b5.f44275a) {
                                i13 = -1;
                                if (c8808b5.f44276b == -1) {
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(i27).length() + 45);
                                    sb3.append("Can't determine channel mode of presentation ");
                                    sb3.append(i27);
                                    throw C8896dj.m48238c(sb3.toString());
                                }
                            }
                            if (c8808b5.f44275a) {
                                i18 = c8808b5.f44276b;
                                z10 = c8808b5.f44278d;
                                i19 = c8808b5.f44279e;
                                switch (i18) {
                                    case 0:
                                        i13 = 1;
                                        break;
                                    case 1:
                                        i13 = 2;
                                        break;
                                    case 2:
                                        i13 = 3;
                                        break;
                                    case 3:
                                        i13 = i11;
                                        break;
                                    case 4:
                                        i13 = 6;
                                        break;
                                    case 5:
                                    case 7:
                                    case 9:
                                        i13 = i12;
                                        break;
                                    case 6:
                                    case 8:
                                    case 10:
                                        i13 = i10;
                                        break;
                                    case 11:
                                        i13 = 11;
                                        break;
                                    case 12:
                                        i13 = 12;
                                        break;
                                    case 13:
                                        i13 = 13;
                                        break;
                                    case 14:
                                        i13 = 14;
                                        break;
                                    case 15:
                                        i13 = 24;
                                        break;
                                }
                                if (i18 != 11 || i18 == 12 || i18 == 13 || i18 == 14) {
                                    if (!z10) {
                                        i13 -= 2;
                                    }
                                    i17 = i13;
                                    if (i19 == 0) {
                                        i17 -= 4;
                                    } else if (i19 == 1) {
                                        i17 -= 2;
                                    }
                                } else {
                                    i17 = i13;
                                }
                            } else {
                                i14 = c8808b5.f44277c;
                                i15 = c8808b5.f44281g;
                                if (i14 > 0) {
                                    i17 = i14 + 1;
                                    if (i15 == 4 && i17 == 17) {
                                        i17 = 21;
                                    }
                                } else {
                                    if (i15 != 0) {
                                        i16 = 2;
                                    } else if (i15 != 1) {
                                        i16 = 2;
                                        if (i15 != 2) {
                                            i17 = i10;
                                        } else if (i15 != 3) {
                                            i17 = 10;
                                        } else if (i15 != 4) {
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(i15).length() + 33);
                                            sb4.append("AC-4 level ");
                                            sb4.append(i15);
                                            sb4.append(" has not been defined.");
                                            t82.m56035c("Ac4Util", sb4.toString());
                                        } else {
                                            i17 = 12;
                                        }
                                    } else {
                                        i17 = 6;
                                    }
                                    i17 = i16;
                                }
                            }
                            if (i17 > 0) {
                                throw C8896dj.m48238c("Cannot determine channel count of presentation.");
                            }
                            Object[] objArr = {Integer.valueOf(iM49766j6), Integer.valueOf(c8808b5.f44280f), Integer.valueOf(c8808b5.f44281g)};
                            String str3 = m93.f52494a;
                            String str4 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                            gt5 gt5Var = new gt5();
                            gt5Var.m49949A(str);
                            gt5Var.m50022u0("audio/ac4");
                            gt5Var.m49995h(i17);
                            gt5Var.m49999j(i26);
                            gt5Var.m50030y0(zzqVar);
                            gt5Var.m50002k0(str2);
                            gt5Var.m50014q0(str4);
                            return gt5Var.m50013q();
                        }
                        gl2Var.m49764h(2);
                    }
                    gl2Var.m49764h(5);
                    gl2Var.m49764h(10);
                    if (iM49766j5 == 1) {
                        if (iM49766j2 > 0) {
                            c8808b5.f44275a = gl2Var.m49765i();
                        }
                        if (c8808b5.f44275a) {
                            if (iM49766j2 != 1) {
                                i22 = 2;
                                if (iM49766j2 == 2) {
                                    i24 = 2;
                                } else {
                                    i21 = iM49759c2;
                                    i24 = iM49766j2;
                                }
                                gl2Var.m49764h(24);
                                i23 = 1;
                            } else {
                                i24 = 1;
                            }
                            i21 = iM49759c2;
                            int iM49766j9 = gl2Var.m49766j(5);
                            if (iM49766j9 >= 0 && iM49766j9 <= 15) {
                                c8808b5.f44276b = iM49766j9;
                            }
                            if (iM49766j9 < 11 || iM49766j9 > 14) {
                                i22 = 2;
                            } else {
                                c8808b5.f44278d = gl2Var.m49765i();
                                i22 = 2;
                                c8808b5.f44279e = gl2Var.m49766j(2);
                            }
                            gl2Var.m49764h(24);
                            i23 = 1;
                        } else {
                            i21 = iM49759c2;
                            i22 = 2;
                            i23 = 1;
                            i24 = iM49766j2;
                        }
                        if (iM49766j2 == i23 || iM49766j2 == i22) {
                            if (gl2Var.m49765i() && gl2Var.m49765i()) {
                                gl2Var.m49764h(i22);
                            }
                            if (gl2Var.m49765i()) {
                                gl2Var.m49763g();
                                int i28 = 8;
                                int iM49766j10 = gl2Var.m49766j(8);
                                int i29 = 0;
                                while (i29 < iM49766j10) {
                                    gl2Var.m49764h(i28);
                                    i29++;
                                    i28 = 8;
                                }
                            }
                        }
                        iM49766j2 = i24;
                    } else {
                        i21 = iM49759c2;
                    }
                    if (!zM49765i && !z11) {
                        gl2Var.m49763g();
                        if (iM49766j == 0 || iM49766j == 1 || iM49766j == 2) {
                            if (iM49766j2 == 0) {
                                for (int i30 = 0; i30 < 2; i30++) {
                                    m48058d(gl2Var, c8808b5);
                                }
                                iM49766j2 = 0;
                            } else {
                                for (int i31 = 0; i31 < 2; i31++) {
                                    m48059e(gl2Var, c8808b5);
                                }
                            }
                        } else if (iM49766j == 3 || iM49766j == 4) {
                            if (iM49766j2 == 0) {
                                for (int i32 = 0; i32 < 3; i32++) {
                                    m48058d(gl2Var, c8808b5);
                                }
                                iM49766j2 = 0;
                            } else {
                                for (int i33 = 0; i33 < 3; i33++) {
                                    m48059e(gl2Var, c8808b5);
                                }
                            }
                        } else if (iM49766j != 5) {
                            int iM49766j11 = gl2Var.m49766j(7);
                            for (int i34 = 0; i34 < iM49766j11; i34++) {
                                gl2Var.m49764h(8);
                            }
                        } else if (iM49766j2 == 0) {
                            m48058d(gl2Var, c8808b5);
                            iM49766j2 = 0;
                        } else {
                            int iM49766j12 = gl2Var.m49766j(3);
                            for (int i35 = 0; i35 < iM49766j12 + 2; i35++) {
                                m48059e(gl2Var, c8808b5);
                            }
                        }
                    } else if (iM49766j2 == 0) {
                        m48058d(gl2Var, c8808b5);
                        iM49766j2 = 0;
                    } else {
                        m48059e(gl2Var, c8808b5);
                    }
                    gl2Var.m49763g();
                    if (!gl2Var.m49765i()) {
                        i12 = 7;
                    }
                    if (iM49766j2 <= 0) {
                        i10 = 8;
                        i11 = 5;
                    } else {
                        if (!gl2Var.m49765i()) {
                        }
                        if (gl2Var.m49765i()) {
                            gl2Var.m49769m();
                            gl2Var.m49771o(gl2Var.m49766j(16));
                            i11 = 5;
                            iM49766j4 = gl2Var.m49766j(5);
                            while (i25 < iM49766j4) {
                                gl2Var.m49764h(3);
                                gl2Var.m49764h(8);
                            }
                            i10 = 8;
                        } else {
                            i10 = 8;
                            i11 = 5;
                        }
                    }
                    gl2Var.m49769m();
                    if (iM49766j5 == 1) {
                        iM49759c = ((i21 - gl2Var.m49759c()) / i10) - i20;
                        if (iM49766j3 < iM49759c) {
                            throw C8896dj.m48238c("pres_bytes is smaller than presentation bytes read.");
                        }
                        gl2Var.m49771o(iM49766j3 - iM49759c);
                    }
                    if (c8808b5.f44275a) {
                        i13 = -1;
                        if (c8808b5.f44276b == -1) {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(i27).length() + 45);
                            sb5.append("Can't determine channel mode of presentation ");
                            sb5.append(i27);
                            throw C8896dj.m48238c(sb5.toString());
                        }
                    }
                    if (c8808b5.f44275a) {
                        i18 = c8808b5.f44276b;
                        z10 = c8808b5.f44278d;
                        i19 = c8808b5.f44279e;
                        switch (i18) {
                            case 0:
                                i13 = 1;
                                break;
                            case 1:
                                i13 = 2;
                                break;
                            case 2:
                                i13 = 3;
                                break;
                            case 3:
                                i13 = i11;
                                break;
                            case 4:
                                i13 = 6;
                                break;
                            case 5:
                            case 7:
                            case 9:
                                i13 = i12;
                                break;
                            case 6:
                            case 8:
                            case 10:
                                i13 = i10;
                                break;
                            case 11:
                                i13 = 11;
                                break;
                            case 12:
                                i13 = 12;
                                break;
                            case 13:
                                i13 = 13;
                                break;
                            case 14:
                                i13 = 14;
                                break;
                            case 15:
                                i13 = 24;
                                break;
                        }
                        if (i18 != 11) {
                            if (!z10) {
                                i13 -= 2;
                            }
                            i17 = i13;
                            if (i19 == 0) {
                                i17 -= 4;
                            } else if (i19 == 1) {
                                i17 -= 2;
                            }
                        } else {
                            if (!z10) {
                                i13 -= 2;
                            }
                            i17 = i13;
                            if (i19 == 0) {
                                i17 -= 4;
                            } else if (i19 == 1) {
                                i17 -= 2;
                            }
                        }
                    } else {
                        i14 = c8808b5.f44277c;
                        i15 = c8808b5.f44281g;
                        if (i14 > 0) {
                            i17 = i14 + 1;
                            if (i15 == 4) {
                                i17 = 21;
                            }
                        } else {
                            if (i15 != 0) {
                                i16 = 2;
                            } else if (i15 != 1) {
                                i16 = 2;
                                if (i15 != 2) {
                                    i17 = i10;
                                } else if (i15 != 3) {
                                    i17 = 10;
                                } else if (i15 != 4) {
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(i15).length() + 33);
                                    sb6.append("AC-4 level ");
                                    sb6.append(i15);
                                    sb6.append(" has not been defined.");
                                    t82.m56035c("Ac4Util", sb6.toString());
                                } else {
                                    i17 = 12;
                                }
                            } else {
                                i17 = 6;
                            }
                            i17 = i16;
                        }
                    }
                    if (i17 > 0) {
                        throw C8896dj.m48238c("Cannot determine channel count of presentation.");
                    }
                    Object[] objArr2 = {Integer.valueOf(iM49766j6), Integer.valueOf(c8808b5.f44280f), Integer.valueOf(c8808b5.f44281g)};
                    String str5 = m93.f52494a;
                    String str6 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr2);
                    gt5 gt5Var2 = new gt5();
                    gt5Var2.m49949A(str);
                    gt5Var2.m50022u0("audio/ac4");
                    gt5Var2.m49995h(i17);
                    gt5Var2.m49999j(i26);
                    gt5Var2.m50030y0(zzqVar);
                    gt5Var2.m50002k0(str2);
                    gt5Var2.m50014q0(str6);
                    return gt5Var2.m50013q();
                }
                i21 = iM49759c2;
                i12 = 7;
                int iM49766j13 = gl2Var.m49766j(7);
                for (int i36 = 0; i36 < iM49766j13; i36++) {
                    gl2Var.m49764h(15);
                }
                if (iM49766j2 <= 0) {
                    i10 = 8;
                    i11 = 5;
                } else {
                    if (!gl2Var.m49765i()) {
                    }
                    if (gl2Var.m49765i()) {
                        gl2Var.m49769m();
                        gl2Var.m49771o(gl2Var.m49766j(16));
                        i11 = 5;
                        iM49766j4 = gl2Var.m49766j(5);
                        while (i25 < iM49766j4) {
                            gl2Var.m49764h(3);
                            gl2Var.m49764h(8);
                        }
                        i10 = 8;
                    } else {
                        i10 = 8;
                        i11 = 5;
                    }
                }
                gl2Var.m49769m();
                if (iM49766j5 == 1) {
                    iM49759c = ((i21 - gl2Var.m49759c()) / i10) - i20;
                    if (iM49766j3 < iM49759c) {
                        throw C8896dj.m48238c("pres_bytes is smaller than presentation bytes read.");
                    }
                    gl2Var.m49771o(iM49766j3 - iM49759c);
                }
                if (c8808b5.f44275a) {
                    i13 = -1;
                    if (c8808b5.f44276b == -1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i27).length() + 45);
                        sb7.append("Can't determine channel mode of presentation ");
                        sb7.append(i27);
                        throw C8896dj.m48238c(sb7.toString());
                    }
                }
                if (c8808b5.f44275a) {
                    i18 = c8808b5.f44276b;
                    z10 = c8808b5.f44278d;
                    i19 = c8808b5.f44279e;
                    switch (i18) {
                        case 0:
                            i13 = 1;
                            break;
                        case 1:
                            i13 = 2;
                            break;
                        case 2:
                            i13 = 3;
                            break;
                        case 3:
                            i13 = i11;
                            break;
                        case 4:
                            i13 = 6;
                            break;
                        case 5:
                        case 7:
                        case 9:
                            i13 = i12;
                            break;
                        case 6:
                        case 8:
                        case 10:
                            i13 = i10;
                            break;
                        case 11:
                            i13 = 11;
                            break;
                        case 12:
                            i13 = 12;
                            break;
                        case 13:
                            i13 = 13;
                            break;
                        case 14:
                            i13 = 14;
                            break;
                        case 15:
                            i13 = 24;
                            break;
                    }
                    if (i18 != 11) {
                        if (!z10) {
                            i13 -= 2;
                        }
                        i17 = i13;
                        if (i19 == 0) {
                            i17 -= 4;
                        } else if (i19 == 1) {
                            i17 -= 2;
                        }
                    } else {
                        if (!z10) {
                            i13 -= 2;
                        }
                        i17 = i13;
                        if (i19 == 0) {
                            i17 -= 4;
                        } else if (i19 == 1) {
                            i17 -= 2;
                        }
                    }
                } else {
                    i14 = c8808b5.f44277c;
                    i15 = c8808b5.f44281g;
                    if (i14 > 0) {
                        i17 = i14 + 1;
                        if (i15 == 4) {
                            i17 = 21;
                        }
                    } else {
                        if (i15 != 0) {
                            i16 = 2;
                        } else if (i15 != 1) {
                            i16 = 2;
                            if (i15 != 2) {
                                i17 = i10;
                            } else if (i15 != 3) {
                                i17 = 10;
                            } else if (i15 != 4) {
                                StringBuilder sb8 = new StringBuilder(String.valueOf(i15).length() + 33);
                                sb8.append("AC-4 level ");
                                sb8.append(i15);
                                sb8.append(" has not been defined.");
                                t82.m56035c("Ac4Util", sb8.toString());
                            } else {
                                i17 = 12;
                            }
                        } else {
                            i17 = 6;
                        }
                        i17 = i16;
                    }
                }
                if (i17 > 0) {
                    throw C8896dj.m48238c("Cannot determine channel count of presentation.");
                }
                Object[] objArr3 = {Integer.valueOf(iM49766j6), Integer.valueOf(c8808b5.f44280f), Integer.valueOf(c8808b5.f44281g)};
                String str7 = m93.f52494a;
                String str8 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr3);
                gt5 gt5Var3 = new gt5();
                gt5Var3.m49949A(str);
                gt5Var3.m50022u0("audio/ac4");
                gt5Var3.m49995h(i17);
                gt5Var3.m49999j(i26);
                gt5Var3.m50030y0(zzqVar);
                gt5Var3.m50002k0(str2);
                gt5Var3.m50014q0(str8);
                return gt5Var3.m50013q();
            }
            i10 = 8;
            i11 = 5;
            i12 = 7;
            i13 = -1;
            if (c8808b5.f44275a) {
                i18 = c8808b5.f44276b;
                z10 = c8808b5.f44278d;
                i19 = c8808b5.f44279e;
                switch (i18) {
                    case 0:
                        i13 = 1;
                        break;
                    case 1:
                        i13 = 2;
                        break;
                    case 2:
                        i13 = 3;
                        break;
                    case 3:
                        i13 = i11;
                        break;
                    case 4:
                        i13 = 6;
                        break;
                    case 5:
                    case 7:
                    case 9:
                        i13 = i12;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        i13 = i10;
                        break;
                    case 11:
                        i13 = 11;
                        break;
                    case 12:
                        i13 = 12;
                        break;
                    case 13:
                        i13 = 13;
                        break;
                    case 14:
                        i13 = 14;
                        break;
                    case 15:
                        i13 = 24;
                        break;
                }
                if (i18 != 11) {
                    if (!z10) {
                        i13 -= 2;
                    }
                    i17 = i13;
                    if (i19 == 0) {
                        i17 -= 4;
                    } else if (i19 == 1) {
                        i17 -= 2;
                    }
                } else {
                    if (!z10) {
                        i13 -= 2;
                    }
                    i17 = i13;
                    if (i19 == 0) {
                        i17 -= 4;
                    } else if (i19 == 1) {
                        i17 -= 2;
                    }
                }
            } else {
                i14 = c8808b5.f44277c;
                i15 = c8808b5.f44281g;
                if (i14 > 0) {
                    i17 = i14 + 1;
                    if (i15 == 4) {
                        i17 = 21;
                    }
                } else {
                    if (i15 != 0) {
                        i16 = 2;
                    } else if (i15 != 1) {
                        i16 = 2;
                        if (i15 != 2) {
                            i17 = i10;
                        } else if (i15 != 3) {
                            i17 = 10;
                        } else if (i15 != 4) {
                            StringBuilder sb9 = new StringBuilder(String.valueOf(i15).length() + 33);
                            sb9.append("AC-4 level ");
                            sb9.append(i15);
                            sb9.append(" has not been defined.");
                            t82.m56035c("Ac4Util", sb9.toString());
                        } else {
                            i17 = 12;
                        }
                    } else {
                        i17 = 6;
                    }
                    i17 = i16;
                }
            }
            if (i17 > 0) {
                throw C8896dj.m48238c("Cannot determine channel count of presentation.");
            }
            Object[] objArr4 = {Integer.valueOf(iM49766j6), Integer.valueOf(c8808b5.f44280f), Integer.valueOf(c8808b5.f44281g)};
            String str9 = m93.f52494a;
            String str10 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr4);
            gt5 gt5Var4 = new gt5();
            gt5Var4.m49949A(str);
            gt5Var4.m50022u0("audio/ac4");
            gt5Var4.m49995h(i17);
            gt5Var4.m49999j(i26);
            gt5Var4.m50030y0(zzqVar);
            gt5Var4.m50002k0(str2);
            gt5Var4.m50014q0(str10);
            return gt5Var4.m50013q();
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX INFO: renamed from: b */
    public static C8844c5 m48056b(gl2 gl2Var) {
        int i10;
        int iM49766j;
        int iM49766j2 = gl2Var.m49766j(16);
        int iM49766j3 = gl2Var.m49766j(16);
        if (iM49766j3 == 65535) {
            iM49766j3 = gl2Var.m49766j(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i11 = iM49766j3 + i10;
        if (iM49766j2 == 44097) {
            i11 += 2;
        }
        int i12 = i11;
        int iM49766j4 = gl2Var.m49766j(2);
        int i13 = 0;
        if (iM49766j4 == 3) {
            int i14 = 0;
            while (true) {
                iM49766j = i14 + gl2Var.m49766j(2);
                if (!gl2Var.m49765i()) {
                    break;
                }
                i14 = (iM49766j + 1) << 2;
            }
            iM49766j4 = iM49766j + 3;
        }
        int i15 = iM49766j4;
        int iM49766j5 = gl2Var.m49766j(10);
        if (gl2Var.m49765i() && gl2Var.m49766j(3) > 0) {
            gl2Var.m49764h(2);
        }
        int i16 = 48000;
        if (true != gl2Var.m49765i()) {
            i16 = 44100;
        }
        int iM49766j6 = gl2Var.m49766j(4);
        if (i16 == 44100 && iM49766j6 == 13) {
            i13 = f45718a[13];
        } else if (i16 == 48000 && iM49766j6 < 14) {
            i13 = f45718a[iM49766j6];
            int i17 = iM49766j5 % 5;
            if (i17 == 1) {
                if (iM49766j6 != 3 || iM49766j6 == 8) {
                    i13++;
                }
            } else if (i17 != 2) {
                if (i17 != 3) {
                    if (i17 == 4 && (iM49766j6 == 3 || iM49766j6 == 8 || iM49766j6 == 11)) {
                        i13++;
                    }
                } else if (iM49766j6 != 3) {
                    i13++;
                } else {
                    i13++;
                }
            } else if (iM49766j6 == 8 || iM49766j6 == 11) {
                i13++;
            }
        }
        return new C8844c5(i15, 2, i16, i12, i13, null);
    }

    /* JADX INFO: renamed from: c */
    public static void m48057c(int i10, rq2 rq2Var) {
        rq2Var.m55279z(7);
        byte[] bArrM55239H = rq2Var.m55239H();
        bArrM55239H[0] = CommandCode.COMMAND_TEST_GET_FLASH_RECORD2;
        bArrM55239H[1] = CommandCode.COMMAND_SET_NOTIFY;
        bArrM55239H[2] = -1;
        bArrM55239H[3] = -1;
        bArrM55239H[4] = (byte) ((i10 >> 16) & 255);
        bArrM55239H[5] = (byte) ((i10 >> 8) & 255);
        bArrM55239H[6] = (byte) (i10 & 255);
    }

    /* JADX INFO: renamed from: d */
    public static void m48058d(gl2 gl2Var, C8808b5 c8808b5) throws C8896dj {
        int iM49766j = gl2Var.m49766j(5);
        gl2Var.m49764h(2);
        if (gl2Var.m49765i()) {
            gl2Var.m49764h(5);
        }
        if (iM49766j >= 7 && iM49766j <= 10) {
            gl2Var.m49763g();
        }
        if (gl2Var.m49765i()) {
            int iM49766j2 = gl2Var.m49766j(3);
            if (c8808b5.f44276b == -1 && iM49766j >= 0 && iM49766j <= 15 && (iM49766j2 == 0 || iM49766j2 == 1)) {
                c8808b5.f44276b = iM49766j;
            }
            if (gl2Var.m49765i()) {
                m48060f(gl2Var);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m48059e(gl2 gl2Var, C8808b5 c8808b5) throws C8896dj {
        gl2Var.m49764h(2);
        boolean zM49765i = gl2Var.m49765i();
        int iM49766j = gl2Var.m49766j(8);
        for (int i10 = 0; i10 < iM49766j; i10++) {
            gl2Var.m49764h(2);
            if (gl2Var.m49765i()) {
                gl2Var.m49764h(5);
            }
            if (zM49765i) {
                gl2Var.m49764h(24);
            } else {
                if (gl2Var.m49765i()) {
                    if (!gl2Var.m49765i()) {
                        gl2Var.m49764h(4);
                    }
                    c8808b5.f44277c = gl2Var.m49766j(6) + 1;
                }
                gl2Var.m49764h(4);
            }
        }
        if (gl2Var.m49765i()) {
            gl2Var.m49764h(3);
            if (gl2Var.m49765i()) {
                m48060f(gl2Var);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m48060f(gl2 gl2Var) throws C8896dj {
        int iM49766j = gl2Var.m49766j(6);
        if (iM49766j < 2 || iM49766j > 42) {
            throw C8896dj.m48238c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iM49766j)));
        }
        gl2Var.m49764h(iM49766j * 8);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m48061g(gl2 gl2Var) {
        if (gl2Var.m49759c() < 66) {
            return false;
        }
        gl2Var.m49764h(66);
        return true;
    }
}
