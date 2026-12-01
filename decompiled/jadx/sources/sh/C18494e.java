package sh;

import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.commonsdk.statistics.UMErrorCode;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p490n6.C16412h0;
import p580qg.C17688w;
import p581qh.C17698j;
import p581qh.EnumC17694f;
import p732xg.C20164a;

/* JADX INFO: renamed from: sh.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C18494e {

    /* JADX INFO: renamed from: a */
    public static final int[][] f94200a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b */
    public static final int[][] f94201b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c */
    public static final int[][] f94202c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, -1}, new int[]{6, 30, 54, 78, 102, WebSocketProtocol.PAYLOAD_SHORT, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, WebSocketProtocol.PAYLOAD_SHORT, BNExpandConstraintLayout.MIN_DISTANCE}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, Command.CMD_SPORTS_INFO_STATUS_SYNC}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* JADX INFO: renamed from: d */
    public static final int[][] f94203d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX INFO: renamed from: a */
    public static void m89729a(C20164a c20164a, EnumC17694f enumC17694f, C17698j c17698j, int i10, C18491b c18491b) throws C17688w {
        m89731c(c18491b);
        m89732d(c17698j, c18491b);
        m89740l(enumC17694f, i10, c18491b);
        m89747s(c17698j, c18491b);
        m89734f(c20164a, i10, c18491b);
    }

    /* JADX INFO: renamed from: b */
    public static int m89730b(int i10, int i11) {
        if (i11 == 0) {
            C16412h0.m82600a("0 polynomial");
            return 0;
        }
        int iM89742n = m89742n(i11);
        int iM89742n2 = i10 << (iM89742n - 1);
        while (m89742n(iM89742n2) >= iM89742n) {
            iM89742n2 ^= i11 << (m89742n(iM89742n2) - iM89742n);
        }
        return iM89742n2;
    }

    /* JADX INFO: renamed from: c */
    public static void m89731c(C18491b c18491b) {
        c18491b.m89692a((byte) -1);
    }

    /* JADX INFO: renamed from: d */
    public static void m89732d(C17698j c17698j, C18491b c18491b) throws C17688w {
        m89738j(c18491b);
        m89733e(c18491b);
        m89746r(c17698j, c18491b);
        m89739k(c18491b);
    }

    /* JADX INFO: renamed from: e */
    public static void m89733e(C18491b c18491b) throws C17688w {
        if (c18491b.m89693b(8, c18491b.m89695d() - 8) == 0) {
            throw new C17688w();
        }
        c18491b.m89697f(8, c18491b.m89695d() - 8, 1);
    }

    /* JADX INFO: renamed from: f */
    public static void m89734f(C20164a c20164a, int i10, C18491b c18491b) throws C17688w {
        boolean zM95401h;
        int iM89696e = c18491b.m89696e() - 1;
        int iM89695d = c18491b.m89695d() - 1;
        int i11 = 0;
        int i12 = -1;
        while (iM89696e > 0) {
            if (iM89696e == 6) {
                iM89696e--;
            }
            while (iM89695d >= 0 && iM89695d < c18491b.m89695d()) {
                for (int i13 = 0; i13 < 2; i13++) {
                    int i14 = iM89696e - i13;
                    if (m89743o(c18491b.m89693b(i14, iM89695d))) {
                        if (i11 < c20164a.m95405l()) {
                            zM95401h = c20164a.m95401h(i11);
                            i11++;
                        } else {
                            zM95401h = false;
                        }
                        if (i10 != -1 && C18493d.m89726f(i10, i14, iM89695d)) {
                            zM95401h = !zM95401h;
                        }
                        c18491b.m89698g(i14, iM89695d, zM95401h);
                    }
                }
                iM89695d += i12;
            }
            i12 = -i12;
            iM89695d += i12;
            iM89696e -= 2;
        }
        if (i11 == c20164a.m95405l()) {
            return;
        }
        throw new C17688w("Not all bits consumed: " + i11 + '/' + c20164a.m95405l());
    }

    /* JADX INFO: renamed from: g */
    public static void m89735g(int i10, int i11, C18491b c18491b) throws C17688w {
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = i10 + i12;
            if (!m89743o(c18491b.m89693b(i13, i11))) {
                throw new C17688w();
            }
            c18491b.m89697f(i13, i11, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m89736h(int i10, int i11, C18491b c18491b) {
        for (int i12 = 0; i12 < 5; i12++) {
            int[] iArr = f94201b[i12];
            for (int i13 = 0; i13 < 5; i13++) {
                c18491b.m89697f(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m89737i(int i10, int i11, C18491b c18491b) {
        for (int i12 = 0; i12 < 7; i12++) {
            int[] iArr = f94200a[i12];
            for (int i13 = 0; i13 < 7; i13++) {
                c18491b.m89697f(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m89738j(C18491b c18491b) throws C17688w {
        int length = f94200a[0].length;
        m89737i(0, 0, c18491b);
        m89737i(c18491b.m89696e() - length, 0, c18491b);
        m89737i(0, c18491b.m89696e() - length, c18491b);
        m89735g(0, 7, c18491b);
        m89735g(c18491b.m89696e() - 8, 7, c18491b);
        m89735g(0, c18491b.m89696e() - 8, c18491b);
        m89741m(7, 0, c18491b);
        m89741m(c18491b.m89695d() - 8, 0, c18491b);
        m89741m(7, c18491b.m89695d() - 7, c18491b);
    }

    /* JADX INFO: renamed from: k */
    public static void m89739k(C18491b c18491b) {
        int i10 = 8;
        while (i10 < c18491b.m89696e() - 8) {
            int i11 = i10 + 1;
            int i12 = i11 % 2;
            if (m89743o(c18491b.m89693b(i10, 6))) {
                c18491b.m89697f(i10, 6, i12);
            }
            if (m89743o(c18491b.m89693b(6, i10))) {
                c18491b.m89697f(6, i10, i12);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m89740l(EnumC17694f enumC17694f, int i10, C18491b c18491b) throws C17688w {
        int iM89695d;
        C20164a c20164a = new C20164a();
        m89744p(enumC17694f, i10, c20164a);
        for (int i11 = 0; i11 < c20164a.m95405l(); i11++) {
            boolean zM95401h = c20164a.m95401h((c20164a.m95405l() - 1) - i11);
            int[] iArr = f94203d[i11];
            c18491b.m89698g(iArr[0], iArr[1], zM95401h);
            int iM89696e = 8;
            if (i11 < 8) {
                iM89695d = 8;
                iM89696e = (c18491b.m89696e() - i11) - 1;
            } else {
                iM89695d = (c18491b.m89695d() - 7) + (i11 - 8);
            }
            c18491b.m89698g(iM89696e, iM89695d, zM95401h);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m89741m(int i10, int i11, C18491b c18491b) throws C17688w {
        for (int i12 = 0; i12 < 7; i12++) {
            int i13 = i11 + i12;
            if (!m89743o(c18491b.m89693b(i10, i13))) {
                throw new C17688w();
            }
            c18491b.m89697f(i10, i13, 0);
        }
    }

    /* JADX INFO: renamed from: n */
    public static int m89742n(int i10) {
        return 32 - Integer.numberOfLeadingZeros(i10);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m89743o(int i10) {
        return i10 == -1;
    }

    /* JADX INFO: renamed from: p */
    public static void m89744p(EnumC17694f enumC17694f, int i10, C20164a c20164a) throws C17688w {
        if (!C18495f.m89748b(i10)) {
            throw new C17688w("Invalid mask pattern");
        }
        int iM86291b = (enumC17694f.m86291b() << 3) | i10;
        c20164a.m95397c(iM86291b, 5);
        c20164a.m95397c(m89730b(iM86291b, 1335), 10);
        C20164a c20164a2 = new C20164a();
        c20164a2.m95397c(21522, 15);
        c20164a.m95412t(c20164a2);
        if (c20164a.m95405l() == 15) {
            return;
        }
        throw new C17688w("should not happen but we got: " + c20164a.m95405l());
    }

    /* JADX INFO: renamed from: q */
    public static void m89745q(C17698j c17698j, C20164a c20164a) throws C17688w {
        c20164a.m95397c(c17698j.m86310j(), 6);
        c20164a.m95397c(m89730b(c17698j.m86310j(), 7973), 12);
        if (c20164a.m95405l() == 18) {
            return;
        }
        throw new C17688w("should not happen but we got: " + c20164a.m95405l());
    }

    /* JADX INFO: renamed from: r */
    public static void m89746r(C17698j c17698j, C18491b c18491b) {
        if (c17698j.m86310j() < 2) {
            return;
        }
        int[] iArr = f94202c[c17698j.m86310j() - 1];
        for (int i10 : iArr) {
            if (i10 >= 0) {
                for (int i11 : iArr) {
                    if (i11 >= 0 && m89743o(c18491b.m89693b(i11, i10))) {
                        m89736h(i11 - 2, i10 - 2, c18491b);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m89747s(C17698j c17698j, C18491b c18491b) throws C17688w {
        if (c17698j.m86310j() < 7) {
            return;
        }
        C20164a c20164a = new C20164a();
        m89745q(c17698j, c20164a);
        int i10 = 17;
        for (int i11 = 0; i11 < 6; i11++) {
            for (int i12 = 0; i12 < 3; i12++) {
                boolean zM95401h = c20164a.m95401h(i10);
                i10--;
                c18491b.m89698g(i11, (c18491b.m89695d() - 11) + i12, zM95401h);
                c18491b.m89698g((c18491b.m89695d() - 11) + i12, i11, zM95401h);
            }
        }
    }
}
