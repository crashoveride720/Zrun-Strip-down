package com.google.android.gms.internal.ads;

import java.io.IOException;
import okhttp3.internal.p524ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.i6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9070i6 {
    /* JADX INFO: renamed from: a */
    public static boolean m50611a(rq2 rq2Var, C9292o6 c9292o6, int i10, C9032h6 c9032h6) {
        int iM55237F = rq2Var.m55237F();
        long jM55256Y = rq2Var.m55256Y();
        long j10 = jM55256Y >>> 16;
        if (j10 != i10) {
            return false;
        }
        boolean z10 = (j10 & 1) == 1;
        long j11 = jM55256Y >> 12;
        long j12 = jM55256Y >> 8;
        long j13 = jM55256Y >> 4;
        long j14 = jM55256Y >> 1;
        long j15 = jM55256Y & 1;
        int i11 = (int) (j13 & 15);
        if (i11 <= 7) {
            if (i11 != c9292o6.f53684g - 1) {
                return false;
            }
        } else if (i11 > 10 || c9292o6.f53684g != 2) {
            return false;
        }
        int i12 = (int) (j14 & 7);
        if ((i12 != 0 && i12 != c9292o6.f53686i) || j15 == 1 || !m50614d(rq2Var, c9292o6, z10, c9032h6)) {
            return false;
        }
        long j16 = c9032h6.f49110a;
        int iM50613c = m50613c(rq2Var, (int) (j11 & 15));
        long j17 = c9292o6.f53687j;
        boolean z11 = j17 == 0 || j16 + ((long) iM50613c) >= j17;
        if (iM50613c == -1) {
            return false;
        }
        if ((!z11 && iM50613c < c9292o6.f53678a) || iM50613c > c9292o6.f53679b) {
            return false;
        }
        int i13 = c9292o6.f53682e;
        int i14 = (int) (j12 & 15);
        if (i14 != 0) {
            if (i14 <= 11) {
                if (i14 != c9292o6.f53683f) {
                    return false;
                }
            } else if (i14 == 12) {
                if (rq2Var.m55249R() * 1000 != i13) {
                    return false;
                }
            } else {
                if (i14 > 14) {
                    return false;
                }
                int iM55250S = rq2Var.m55250S();
                if (i14 == 14) {
                    iM55250S *= 10;
                }
                if (iM55250S != i13) {
                    return false;
                }
            }
        }
        if (rq2Var.m55249R() != m93.m52719n(rq2Var.m55239H(), iM55237F, rq2Var.m55237F() - 1, 0)) {
            return false;
        }
        if (rq2Var.m55234C() != 0) {
            int iM55244M = rq2Var.m55244M();
            if ((iM55244M & 128) != 0) {
                return false;
            }
            int i15 = (iM55244M & WebSocketProtocol.PAYLOAD_SHORT) >> 1;
            if ((i15 >= 2 && i15 <= 7) || (i15 >= 13 && i15 <= 31)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i15).length() + 57);
                sb2.append("Ignoring frame where first subframe has a reserved type: ");
                sb2.append(i15);
                t82.m56034b("FlacFrameReader", sb2.toString());
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static long m50612b(InterfaceC8845c6 interfaceC8845c6, C9292o6 c9292o6) throws IOException {
        interfaceC8845c6.mo47642K0();
        interfaceC8845c6.mo47646S0(1);
        byte[] bArr = new byte[1];
        interfaceC8845c6.mo47651Y0(bArr, 0, 1);
        int i10 = bArr[0] & 1;
        boolean z10 = 1 == i10;
        interfaceC8845c6.mo47646S0(2);
        int i11 = 1 != i10 ? 6 : 7;
        rq2 rq2Var = new rq2(i11);
        rq2Var.m55236E(C8957f6.m49063b(interfaceC8845c6, rq2Var.m55239H(), 0, i11));
        interfaceC8845c6.mo47642K0();
        C9032h6 c9032h6 = new C9032h6();
        if (m50614d(rq2Var, c9292o6, z10, c9032h6)) {
            return c9032h6.f49110a;
        }
        throw C8896dj.m48237b(null, null);
    }

    /* JADX INFO: renamed from: c */
    public static int m50613c(rq2 rq2Var, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return rq2Var.m55249R() + 1;
            case 7:
                return rq2Var.m55250S() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m50614d(rq2 rq2Var, C9292o6 c9292o6, boolean z10, C9032h6 c9032h6) {
        try {
            long jM55271o = rq2Var.m55271o();
            if (!z10) {
                jM55271o *= (long) c9292o6.f53679b;
            }
            long j10 = c9292o6.f53687j;
            if (j10 != 0 && jM55271o > j10) {
                return false;
            }
            c9032h6.f49110a = jM55271o;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
