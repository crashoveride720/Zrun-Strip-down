package bh;

import com.jieli.jl_rcsp.constant.Command;
import com.umeng.commonsdk.statistics.UMErrorCode;
import p580qg.C17673h;

/* JADX INFO: renamed from: bh.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C1605e {

    /* JADX INFO: renamed from: h */
    public static final C1605e[] f7292h = m8316a();

    /* JADX INFO: renamed from: a */
    public final int f7293a;

    /* JADX INFO: renamed from: b */
    public final int f7294b;

    /* JADX INFO: renamed from: c */
    public final int f7295c;

    /* JADX INFO: renamed from: d */
    public final int f7296d;

    /* JADX INFO: renamed from: e */
    public final int f7297e;

    /* JADX INFO: renamed from: f */
    public final c f7298f;

    /* JADX INFO: renamed from: g */
    public final int f7299g;

    /* JADX INFO: renamed from: bh.e$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f7300a;

        /* JADX INFO: renamed from: b */
        public final int f7301b;

        public b(int i10, int i11) {
            this.f7300a = i10;
            this.f7301b = i11;
        }

        /* JADX INFO: renamed from: a */
        public int m8325a() {
            return this.f7300a;
        }

        /* JADX INFO: renamed from: b */
        public int m8326b() {
            return this.f7301b;
        }
    }

    public C1605e(int i10, int i11, int i12, int i13, int i14, c cVar) {
        this.f7293a = i10;
        this.f7294b = i11;
        this.f7295c = i12;
        this.f7296d = i13;
        this.f7297e = i14;
        this.f7298f = cVar;
        int iM8328b = cVar.m8328b();
        int iM8325a = 0;
        for (b bVar : cVar.m8327a()) {
            iM8325a += bVar.m8325a() * (bVar.m8326b() + iM8328b);
        }
        this.f7299g = iM8325a;
    }

    /* JADX INFO: renamed from: a */
    public static C1605e[] m8316a() {
        int i10 = 1;
        int i11 = 5;
        C1605e c1605e = new C1605e(1, 10, 10, 8, 8, new c(i11, new b(i10, 3)));
        C1605e c1605e2 = new C1605e(2, 12, 12, 10, 10, new c(7, new b(i10, i11)));
        C1605e c1605e3 = new C1605e(3, 14, 14, 12, 12, new c(10, new b(i10, 8)));
        int i12 = 12;
        C1605e c1605e4 = new C1605e(4, 16, 16, 14, 14, new c(i12, new b(i10, i12)));
        int i13 = 18;
        C1605e c1605e5 = new C1605e(5, 18, 18, 16, 16, new c(14, new b(i10, i13)));
        C1605e c1605e6 = new C1605e(6, 20, 20, 18, 18, new c(i13, new b(i10, 22)));
        C1605e c1605e7 = new C1605e(7, 22, 22, 20, 20, new c(20, new b(i10, 30)));
        int i14 = 36;
        C1605e c1605e8 = new C1605e(8, 24, 24, 22, 22, new c(24, new b(i10, i14)));
        C1605e c1605e9 = new C1605e(9, 26, 26, 24, 24, new c(28, new b(i10, 44)));
        C1605e c1605e10 = new C1605e(10, 32, 32, 14, 14, new c(i14, new b(i10, 62)));
        int i15 = 42;
        C1605e c1605e11 = new C1605e(11, 36, 36, 16, 16, new c(i15, new b(i10, 86)));
        int i16 = 114;
        int i17 = 48;
        C1605e c1605e12 = new C1605e(12, 40, 40, 18, 18, new c(i17, new b(i10, i16)));
        int i18 = 144;
        int i19 = 56;
        C1605e c1605e13 = new C1605e(13, 44, 44, 20, 20, new c(i19, new b(i10, i18)));
        C1605e c1605e14 = new C1605e(14, 48, 48, 22, 22, new c(68, new b(i10, 174)));
        int i20 = 2;
        C1605e c1605e15 = new C1605e(15, 52, 52, 24, 24, new c(i15, new b(i20, 102)));
        C1605e c1605e16 = new C1605e(16, 64, 64, 14, 14, new c(i19, new b(i20, 140)));
        int i21 = 4;
        C1605e c1605e17 = new C1605e(17, 72, 72, 16, 16, new c(i14, new b(i21, 92)));
        C1605e c1605e18 = new C1605e(18, 80, 80, 18, 18, new c(i17, new b(i21, i16)));
        C1605e c1605e19 = new C1605e(19, 88, 88, 20, 20, new c(i19, new b(i21, i18)));
        C1605e c1605e20 = new C1605e(20, 96, 96, 22, 22, new c(68, new b(i21, 174)));
        C1605e c1605e21 = new C1605e(21, 104, 104, 24, 24, new c(i19, new b(6, 136)));
        C1605e c1605e22 = new C1605e(22, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 18, 18, new c(68, new b(6, 175)));
        C1605e c1605e23 = new C1605e(23, 132, 132, 20, 20, new c(62, new b(8, Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP)));
        C1605e c1605e24 = new C1605e(24, 144, 144, 22, 22, new c(62, new b(8, 156), new b(i20, 155)));
        int i22 = 1;
        C1605e c1605e25 = new C1605e(25, 8, 18, 6, 16, new c(7, new b(i22, 5)));
        C1605e c1605e26 = new C1605e(26, 8, 32, 6, 14, new c(11, new b(i22, 10)));
        int i23 = 1;
        return new C1605e[]{c1605e, c1605e2, c1605e3, c1605e4, c1605e5, c1605e6, c1605e7, c1605e8, c1605e9, c1605e10, c1605e11, c1605e12, c1605e13, c1605e14, c1605e15, c1605e16, c1605e17, c1605e18, c1605e19, c1605e20, c1605e21, c1605e22, c1605e23, c1605e24, c1605e25, c1605e26, new C1605e(27, 12, 26, 10, 24, new c(14, new b(i23, 16))), new C1605e(28, 12, 36, 10, 16, new c(18, new b(i23, 22))), new C1605e(29, 16, 36, 14, 16, new c(24, new b(1, 32))), new C1605e(30, 16, 48, 14, 22, new c(28, new b(1, 49)))};
    }

    /* JADX INFO: renamed from: h */
    public static C1605e m8317h(int i10, int i11) throws C17673h {
        if ((i10 & 1) != 0 || (i11 & 1) != 0) {
            throw C17673h.m86239a();
        }
        for (C1605e c1605e : f7292h) {
            if (c1605e.f7294b == i10 && c1605e.f7295c == i11) {
                return c1605e;
            }
        }
        throw C17673h.m86239a();
    }

    /* JADX INFO: renamed from: b */
    public int m8318b() {
        return this.f7297e;
    }

    /* JADX INFO: renamed from: c */
    public int m8319c() {
        return this.f7296d;
    }

    /* JADX INFO: renamed from: d */
    public c m8320d() {
        return this.f7298f;
    }

    /* JADX INFO: renamed from: e */
    public int m8321e() {
        return this.f7295c;
    }

    /* JADX INFO: renamed from: f */
    public int m8322f() {
        return this.f7294b;
    }

    /* JADX INFO: renamed from: g */
    public int m8323g() {
        return this.f7299g;
    }

    /* JADX INFO: renamed from: i */
    public int m8324i() {
        return this.f7293a;
    }

    public String toString() {
        return String.valueOf(this.f7293a);
    }

    /* JADX INFO: renamed from: bh.e$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f7302a;

        /* JADX INFO: renamed from: b */
        public final b[] f7303b;

        public c(int i10, b bVar) {
            this.f7302a = i10;
            this.f7303b = new b[]{bVar};
        }

        /* JADX INFO: renamed from: a */
        public b[] m8327a() {
            return this.f7303b;
        }

        /* JADX INFO: renamed from: b */
        public int m8328b() {
            return this.f7302a;
        }

        public c(int i10, b bVar, b bVar2) {
            this.f7302a = i10;
            this.f7303b = new b[]{bVar, bVar2};
        }
    }
}
