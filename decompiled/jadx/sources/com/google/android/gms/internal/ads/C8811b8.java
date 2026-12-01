package com.google.android.gms.internal.ads;

import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.b8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8811b8 implements InterfaceC9517u7 {

    /* JADX INFO: renamed from: a */
    public final m94 f44353a;

    /* JADX INFO: renamed from: b */
    public final int f44354b;

    public C8811b8(int i10, m94 m94Var) {
        this.f44354b = i10;
        this.f44353a = m94Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: a */
    public static C8811b8 m46863a(int i10, rq2 rq2Var) {
        String str;
        InterfaceC9517u7 c8847c8;
        String str2;
        i94 i94Var = new i94();
        int iM55235D = rq2Var.m55235D();
        int iM58551b = -2;
        while (rq2Var.m55234C() > 8) {
            int iM55259c = rq2Var.m55259c();
            int iM55237F = rq2Var.m55237F() + rq2Var.m55259c();
            rq2Var.m55236E(iM55237F);
            if (iM55259c != 1414744396) {
                C8847c8 c8847c9 = null;
                switch (iM55259c) {
                    case 1718776947:
                        if (iM58551b != 2) {
                            if (iM58551b == 1) {
                                int iM55251T = rq2Var.m55251T();
                                if (iM55251T == 1) {
                                    str = "audio/raw";
                                } else if (iM55251T == 85) {
                                    str = "audio/mpeg";
                                } else if (iM55251T == 255) {
                                    str = "audio/mp4a-latm";
                                } else if (iM55251T != 8192) {
                                    str = iM55251T != 8193 ? null : "audio/vnd.dts";
                                } else {
                                    str = "audio/ac3";
                                }
                                if (str != null) {
                                    int iM55251T2 = rq2Var.m55251T();
                                    int iM55259c2 = rq2Var.m55259c();
                                    rq2Var.m55241J(6);
                                    int iM52708c = m93.m52708c(rq2Var.m55251T(), ByteOrder.LITTLE_ENDIAN);
                                    int iM55251T3 = rq2Var.m55234C() > 0 ? rq2Var.m55251T() : 0;
                                    gt5 gt5Var = new gt5();
                                    gt5Var.m50022u0(str);
                                    gt5Var.m49995h(iM55251T2);
                                    gt5Var.m49999j(iM55259c2);
                                    if (str.equals("audio/raw") && iM52708c != 0) {
                                        gt5Var.m50001k(iM52708c);
                                    }
                                    if (str.equals("audio/mp4a-latm") && iM55251T3 > 0) {
                                        byte[] bArr = new byte[iM55251T3];
                                        rq2Var.m55243L(bArr, 0, iM55251T3);
                                        gt5Var.m50028x0(m94.m52736s(bArr));
                                    }
                                    c8847c8 = new C8847c8(gt5Var.m50013q());
                                } else {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM55251T).length() + 43);
                                    sb2.append("Ignoring track with unsupported format tag ");
                                    sb2.append(iM55251T);
                                    t82.m56035c("StreamFormatChunk", sb2.toString());
                                }
                            } else {
                                t82.m56035c("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(m93.m52725t(iM58551b)));
                            }
                            break;
                        } else {
                            rq2Var.m55241J(4);
                            int iM55259c3 = rq2Var.m55259c();
                            int iM55259c4 = rq2Var.m55259c();
                            rq2Var.m55241J(4);
                            int iM55259c5 = rq2Var.m55259c();
                            switch (iM55259c5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 == null) {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(iM55259c5).length() + 44);
                                sb3.append("Ignoring track with unsupported compression ");
                                sb3.append(iM55259c5);
                                t82.m56035c("StreamFormatChunk", sb3.toString());
                            } else {
                                gt5 gt5Var2 = new gt5();
                                gt5Var2.m49952B0(iM55259c3);
                                gt5Var2.m49954C0(iM55259c4);
                                gt5Var2.m50022u0(str2);
                                c8847c9 = new C8847c8(gt5Var2.m50013q());
                            }
                        }
                        c8847c8 = c8847c9;
                        break;
                    case 1751742049:
                        c8847c8 = C9666y7.m58153a(rq2Var);
                        break;
                    case 1752331379:
                        c8847c8 = C9703z7.m58550a(rq2Var);
                        break;
                    case 1852994675:
                        c8847c8 = C8885d8.m48105a(rq2Var);
                        break;
                    default:
                        c8847c8 = c8847c9;
                        break;
                }
            } else {
                c8847c8 = m46863a(rq2Var.m55259c(), rq2Var);
            }
            if (c8847c8 != null) {
                if (c8847c8.mo46865k() == 1752331379) {
                    iM58551b = ((C9703z7) c8847c8).m58551b();
                }
                i94Var.m50653g(c8847c8);
            }
            rq2Var.m55238G(iM55237F);
            rq2Var.m55236E(iM55235D);
        }
        return new C8811b8(i10, i94Var.m50656j());
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC9517u7 m46864b(Class cls) {
        m94 m94Var = this.f44353a;
        int size = m94Var.size();
        int i10 = 0;
        while (i10 < size) {
            InterfaceC9517u7 interfaceC9517u7 = (InterfaceC9517u7) m94Var.get(i10);
            i10++;
            if (interfaceC9517u7.getClass() == cls) {
                return interfaceC9517u7;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9517u7
    /* JADX INFO: renamed from: k */
    public final int mo46865k() {
        return this.f44354b;
    }
}
