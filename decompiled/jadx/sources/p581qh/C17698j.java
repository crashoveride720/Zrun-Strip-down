package p581qh;

import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.commonsdk.statistics.UMErrorCode;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p580qg.C17673h;
import p614rp.C18246q0;
import p732xg.C20165b;

/* JADX INFO: renamed from: qh.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C17698j {

    /* JADX INFO: renamed from: e */
    public static final int[] f90401e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* JADX INFO: renamed from: f */
    public static final C17698j[] f90402f = m86301b();

    /* JADX INFO: renamed from: a */
    public final int f90403a;

    /* JADX INFO: renamed from: b */
    public final int[] f90404b;

    /* JADX INFO: renamed from: c */
    public final b[] f90405c;

    /* JADX INFO: renamed from: d */
    public final int f90406d;

    /* JADX INFO: renamed from: qh.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f90407a;

        /* JADX INFO: renamed from: b */
        public final int f90408b;

        public a(int i10, int i11) {
            this.f90407a = i10;
            this.f90408b = i11;
        }

        /* JADX INFO: renamed from: a */
        public int m86311a() {
            return this.f90407a;
        }

        /* JADX INFO: renamed from: b */
        public int m86312b() {
            return this.f90408b;
        }
    }

    /* JADX INFO: renamed from: qh.j$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f90409a;

        /* JADX INFO: renamed from: b */
        public final a[] f90410b;

        public b(int i10, a... aVarArr) {
            this.f90409a = i10;
            this.f90410b = aVarArr;
        }

        /* JADX INFO: renamed from: a */
        public a[] m86313a() {
            return this.f90410b;
        }

        /* JADX INFO: renamed from: b */
        public int m86314b() {
            return this.f90409a;
        }

        /* JADX INFO: renamed from: c */
        public int m86315c() {
            int iM86311a = 0;
            for (a aVar : this.f90410b) {
                iM86311a += aVar.m86311a();
            }
            return iM86311a;
        }

        /* JADX INFO: renamed from: d */
        public int m86316d() {
            return this.f90409a * m86315c();
        }
    }

    public C17698j(int i10, int[] iArr, b... bVarArr) {
        this.f90403a = i10;
        this.f90404b = iArr;
        this.f90405c = bVarArr;
        int iM86314b = bVarArr[0].m86314b();
        int iM86311a = 0;
        for (a aVar : bVarArr[0].m86313a()) {
            iM86311a += aVar.m86311a() * (aVar.m86312b() + iM86314b);
        }
        this.f90406d = iM86311a;
    }

    /* JADX INFO: renamed from: b */
    public static C17698j[] m86301b() {
        return new C17698j[]{new C17698j(1, new int[0], new b(7, new a(1, 19)), new b(10, new a(1, 16)), new b(13, new a(1, 13)), new b(17, new a(1, 9))), new C17698j(2, new int[]{6, 18}, new b(10, new a(1, 34)), new b(16, new a(1, 28)), new b(22, new a(1, 22)), new b(28, new a(1, 16))), new C17698j(3, new int[]{6, 22}, new b(15, new a(1, 55)), new b(26, new a(1, 44)), new b(18, new a(2, 17)), new b(22, new a(2, 13))), new C17698j(4, new int[]{6, 26}, new b(20, new a(1, 80)), new b(18, new a(2, 32)), new b(26, new a(2, 24)), new b(16, new a(4, 9))), new C17698j(5, new int[]{6, 30}, new b(26, new a(1, 108)), new b(24, new a(2, 43)), new b(18, new a(2, 15), new a(2, 16)), new b(22, new a(2, 11), new a(2, 12))), new C17698j(6, new int[]{6, 34}, new b(18, new a(2, 68)), new b(16, new a(4, 27)), new b(24, new a(4, 19)), new b(28, new a(4, 15))), new C17698j(7, new int[]{6, 22, 38}, new b(20, new a(2, 78)), new b(18, new a(4, 31)), new b(18, new a(2, 14), new a(4, 15)), new b(26, new a(4, 13), new a(1, 14))), new C17698j(8, new int[]{6, 24, 42}, new b(24, new a(2, 97)), new b(22, new a(2, 38), new a(2, 39)), new b(22, new a(4, 18), new a(2, 19)), new b(26, new a(4, 14), new a(2, 15))), new C17698j(9, new int[]{6, 26, 46}, new b(30, new a(2, 116)), new b(22, new a(3, 36), new a(2, 37)), new b(20, new a(4, 16), new a(4, 17)), new b(24, new a(4, 12), new a(4, 13))), new C17698j(10, new int[]{6, 28, 50}, new b(18, new a(2, 68), new a(2, 69)), new b(26, new a(4, 43), new a(1, 44)), new b(24, new a(6, 19), new a(2, 20)), new b(28, new a(6, 15), new a(2, 16))), new C17698j(11, new int[]{6, 30, 54}, new b(20, new a(4, 81)), new b(30, new a(1, 50), new a(4, 51)), new b(28, new a(4, 22), new a(4, 23)), new b(24, new a(3, 12), new a(8, 13))), new C17698j(12, new int[]{6, 32, 58}, new b(24, new a(2, 92), new a(2, 93)), new b(22, new a(6, 36), new a(2, 37)), new b(26, new a(4, 20), new a(6, 21)), new b(28, new a(7, 14), new a(4, 15))), new C17698j(13, new int[]{6, 34, 62}, new b(26, new a(4, 107)), new b(22, new a(8, 37), new a(1, 38)), new b(24, new a(8, 20), new a(4, 21)), new b(22, new a(12, 11), new a(4, 12))), new C17698j(14, new int[]{6, 26, 46, 66}, new b(30, new a(3, 115), new a(1, 116)), new b(24, new a(4, 40), new a(5, 41)), new b(20, new a(11, 16), new a(5, 17)), new b(24, new a(11, 12), new a(5, 13))), new C17698j(15, new int[]{6, 26, 48, 70}, new b(22, new a(5, 87), new a(1, 88)), new b(24, new a(5, 41), new a(5, 42)), new b(30, new a(5, 24), new a(7, 25)), new b(24, new a(11, 12), new a(7, 13))), new C17698j(16, new int[]{6, 26, 50, 74}, new b(24, new a(5, 98), new a(1, 99)), new b(28, new a(7, 45), new a(3, 46)), new b(24, new a(15, 19), new a(2, 20)), new b(30, new a(3, 15), new a(13, 16))), new C17698j(17, new int[]{6, 30, 54, 78}, new b(28, new a(1, 107), new a(5, 108)), new b(28, new a(10, 46), new a(1, 47)), new b(28, new a(1, 22), new a(15, 23)), new b(28, new a(2, 14), new a(17, 15))), new C17698j(18, new int[]{6, 30, 56, 82}, new b(30, new a(5, UMErrorCode.E_UM_BE_NOT_MAINPROCESS), new a(1, UMErrorCode.E_UM_BE_EMPTY_URL_PATH)), new b(26, new a(9, 43), new a(4, 44)), new b(28, new a(17, 22), new a(1, 23)), new b(28, new a(2, 14), new a(19, 15))), new C17698j(19, new int[]{6, 30, 58, 86}, new b(28, new a(3, 113), new a(4, 114)), new b(26, new a(3, 44), new a(11, 45)), new b(26, new a(17, 21), new a(4, 22)), new b(26, new a(9, 13), new a(16, 14))), new C17698j(20, new int[]{6, 34, 62, 90}, new b(28, new a(3, 107), new a(5, 108)), new b(26, new a(3, 41), new a(13, 42)), new b(30, new a(15, 24), new a(5, 25)), new b(28, new a(15, 15), new a(10, 16))), new C17698j(21, new int[]{6, 28, 50, 72, 94}, new b(28, new a(4, 116), new a(4, 117)), new b(26, new a(17, 42)), new b(28, new a(17, 22), new a(6, 23)), new b(30, new a(19, 16), new a(6, 17))), new C17698j(22, new int[]{6, 26, 50, 74, 98}, new b(28, new a(2, 111), new a(7, 112)), new b(28, new a(17, 46)), new b(30, new a(7, 24), new a(16, 25)), new b(24, new a(34, 13))), new C17698j(23, new int[]{6, 30, 54, 78, 102}, new b(30, new a(4, UMErrorCode.E_UM_BE_EMPTY_URL_PATH), new a(5, UMErrorCode.E_UM_BE_ERROR_WORK_MODE)), new b(28, new a(4, 47), new a(14, 48)), new b(30, new a(11, 24), new a(14, 25)), new b(30, new a(16, 15), new a(14, 16))), new C17698j(24, new int[]{6, 28, 54, 80, 106}, new b(30, new a(6, 117), new a(4, 118)), new b(28, new a(6, 45), new a(14, 46)), new b(30, new a(11, 24), new a(16, 25)), new b(30, new a(30, 16), new a(2, 17))), new C17698j(25, new int[]{6, 32, 58, 84, 110}, new b(26, new a(8, 106), new a(4, 107)), new b(28, new a(8, 47), new a(13, 48)), new b(30, new a(7, 24), new a(22, 25)), new b(30, new a(22, 15), new a(13, 16))), new C17698j(26, new int[]{6, 30, 58, 86, 114}, new b(28, new a(10, 114), new a(2, 115)), new b(28, new a(19, 46), new a(4, 47)), new b(28, new a(28, 22), new a(6, 23)), new b(30, new a(33, 16), new a(4, 17))), new C17698j(27, new int[]{6, 34, 62, 90, 118}, new b(30, new a(8, UMErrorCode.E_UM_BE_ERROR_WORK_MODE), new a(4, 123)), new b(28, new a(22, 45), new a(3, 46)), new b(30, new a(8, 23), new a(26, 24)), new b(30, new a(12, 15), new a(28, 16))), new C17698j(28, new int[]{6, 26, 50, 74, 98, UMErrorCode.E_UM_BE_ERROR_WORK_MODE}, new b(30, new a(3, 117), new a(10, 118)), new b(28, new a(3, 45), new a(23, 46)), new b(30, new a(4, 24), new a(31, 25)), new b(30, new a(11, 15), new a(31, 16))), new C17698j(29, new int[]{6, 30, 54, 78, 102, WebSocketProtocol.PAYLOAD_SHORT}, new b(30, new a(7, 116), new a(7, 117)), new b(28, new a(21, 45), new a(7, 46)), new b(30, new a(1, 23), new a(37, 24)), new b(30, new a(19, 15), new a(26, 16))), new C17698j(30, new int[]{6, 26, 52, 78, 104, 130}, new b(30, new a(5, 115), new a(10, 116)), new b(28, new a(19, 47), new a(10, 48)), new b(30, new a(15, 24), new a(25, 25)), new b(30, new a(23, 15), new a(25, 16))), new C17698j(31, new int[]{6, 30, 56, 82, 108, 134}, new b(30, new a(13, 115), new a(3, 116)), new b(28, new a(2, 46), new a(29, 47)), new b(30, new a(42, 24), new a(1, 25)), new b(30, new a(23, 15), new a(28, 16))), new C17698j(32, new int[]{6, 34, 60, 86, 112, 138}, new b(30, new a(17, 115)), new b(28, new a(10, 46), new a(23, 47)), new b(30, new a(10, 24), new a(35, 25)), new b(30, new a(19, 15), new a(35, 16))), new C17698j(33, new int[]{6, 30, 58, 86, 114, 142}, new b(30, new a(17, 115), new a(1, 116)), new b(28, new a(14, 46), new a(21, 47)), new b(30, new a(29, 24), new a(19, 25)), new b(30, new a(11, 15), new a(46, 16))), new C17698j(34, new int[]{6, 34, 62, 90, 118, 146}, new b(30, new a(13, 115), new a(6, 116)), new b(28, new a(14, 46), new a(23, 47)), new b(30, new a(44, 24), new a(7, 25)), new b(30, new a(59, 16), new a(1, 17))), new C17698j(35, new int[]{6, 30, 54, 78, 102, WebSocketProtocol.PAYLOAD_SHORT, BNExpandConstraintLayout.MIN_DISTANCE}, new b(30, new a(12, UMErrorCode.E_UM_BE_EMPTY_URL_PATH), new a(7, UMErrorCode.E_UM_BE_ERROR_WORK_MODE)), new b(28, new a(12, 47), new a(26, 48)), new b(30, new a(39, 24), new a(14, 25)), new b(30, new a(22, 15), new a(41, 16))), new C17698j(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new b(30, new a(6, UMErrorCode.E_UM_BE_EMPTY_URL_PATH), new a(14, UMErrorCode.E_UM_BE_ERROR_WORK_MODE)), new b(28, new a(6, 47), new a(34, 48)), new b(30, new a(46, 24), new a(10, 25)), new b(30, new a(2, 15), new a(64, 16))), new C17698j(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new b(30, new a(17, UMErrorCode.E_UM_BE_ERROR_WORK_MODE), new a(4, 123)), new b(28, new a(29, 46), new a(14, 47)), new b(30, new a(49, 24), new a(10, 25)), new b(30, new a(24, 15), new a(46, 16))), new C17698j(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new b(30, new a(4, UMErrorCode.E_UM_BE_ERROR_WORK_MODE), new a(18, 123)), new b(28, new a(13, 46), new a(32, 47)), new b(30, new a(48, 24), new a(14, 25)), new b(30, new a(42, 15), new a(32, 16))), new C17698j(39, new int[]{6, 26, 54, 82, 110, 138, Command.CMD_SPORTS_INFO_STATUS_SYNC}, new b(30, new a(20, 117), new a(4, 118)), new b(28, new a(40, 47), new a(7, 48)), new b(30, new a(43, 24), new a(22, 25)), new b(30, new a(10, 15), new a(67, 16))), new C17698j(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new b(30, new a(19, 118), new a(6, 119)), new b(28, new a(18, 47), new a(31, 48)), new b(30, new a(34, 24), new a(34, 25)), new b(30, new a(20, 15), new a(61, 16)))};
    }

    /* JADX INFO: renamed from: c */
    public static C17698j m86302c(int i10) {
        int i11 = Integer.MAX_VALUE;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = f90401e;
            if (i12 >= iArr.length) {
                if (i11 <= 3) {
                    return m86304i(i13);
                }
                return null;
            }
            int i14 = iArr[i12];
            if (i14 == i10) {
                return m86304i(i12 + 7);
            }
            int iM86294e = C17695g.m86294e(i10, i14);
            if (iM86294e < i11) {
                i13 = i12 + 7;
                i11 = iM86294e;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: g */
    public static C17698j m86303g(int i10) throws C17673h {
        if (i10 % 4 != 1) {
            throw C17673h.m86239a();
        }
        try {
            return m86304i((i10 - 17) / 4);
        } catch (IllegalArgumentException unused) {
            throw C17673h.m86239a();
        }
    }

    /* JADX INFO: renamed from: i */
    public static C17698j m86304i(int i10) {
        if (i10 > 0 && i10 <= 40) {
            return f90402f[i10 - 1];
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C20165b m86305a() {
        int iM86307e = m86307e();
        C20165b c20165b = new C20165b(iM86307e);
        c20165b.m95426o(0, 0, 9, 9);
        int i10 = iM86307e - 8;
        c20165b.m95426o(i10, 0, 8, 9);
        c20165b.m95426o(0, i10, 9, 8);
        int length = this.f90404b.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = this.f90404b[i11] - 2;
            for (int i13 = 0; i13 < length; i13++) {
                if ((i11 != 0 || (i13 != 0 && i13 != length - 1)) && (i11 != length - 1 || i13 != 0)) {
                    c20165b.m95426o(this.f90404b[i13] - 2, i12, 5, 5);
                }
            }
        }
        int i14 = iM86307e - 17;
        c20165b.m95426o(6, 9, 1, i14);
        c20165b.m95426o(9, 6, i14, 1);
        if (this.f90403a > 6) {
            int i15 = iM86307e - 11;
            c20165b.m95426o(i15, 0, 3, 6);
            c20165b.m95426o(0, i15, 6, 3);
        }
        return c20165b;
    }

    /* JADX INFO: renamed from: d */
    public int[] m86306d() {
        return this.f90404b;
    }

    /* JADX INFO: renamed from: e */
    public int m86307e() {
        return (this.f90403a * 4) + 17;
    }

    /* JADX INFO: renamed from: f */
    public b m86308f(EnumC17694f enumC17694f) {
        return this.f90405c[enumC17694f.ordinal()];
    }

    /* JADX INFO: renamed from: h */
    public int m86309h() {
        return this.f90406d;
    }

    /* JADX INFO: renamed from: j */
    public int m86310j() {
        return this.f90403a;
    }

    public String toString() {
        return String.valueOf(this.f90403a);
    }
}
