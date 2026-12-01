package p460lh;

import com.zijun.voicelib.llm.LlmConfig;
import p580qg.C17678m;
import p580qg.C17685t;
import p732xg.C20165b;

/* JADX INFO: renamed from: lh.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C15729c {

    /* JADX INFO: renamed from: a */
    public final C20165b f83938a;

    /* JADX INFO: renamed from: b */
    public final C17685t f83939b;

    /* JADX INFO: renamed from: c */
    public final C17685t f83940c;

    /* JADX INFO: renamed from: d */
    public final C17685t f83941d;

    /* JADX INFO: renamed from: e */
    public final C17685t f83942e;

    /* JADX INFO: renamed from: f */
    public final int f83943f;

    /* JADX INFO: renamed from: g */
    public final int f83944g;

    /* JADX INFO: renamed from: h */
    public final int f83945h;

    /* JADX INFO: renamed from: i */
    public final int f83946i;

    public C15729c(C20165b c20165b, C17685t c17685t, C17685t c17685t2, C17685t c17685t3, C17685t c17685t4) throws C17678m {
        boolean z10 = c17685t == null || c17685t2 == null;
        boolean z11 = c17685t3 == null || c17685t4 == null;
        if (z10 && z11) {
            throw C17678m.m86252a();
        }
        if (z10) {
            c17685t = new C17685t(LlmConfig.TEMPERATURE_MIN, c17685t3.m86266d());
            c17685t2 = new C17685t(LlmConfig.TEMPERATURE_MIN, c17685t4.m86266d());
        } else if (z11) {
            c17685t3 = new C17685t(c20165b.m95423l() - 1, c17685t.m86266d());
            c17685t4 = new C17685t(c20165b.m95423l() - 1, c17685t2.m86266d());
        }
        this.f83938a = c20165b;
        this.f83939b = c17685t;
        this.f83940c = c17685t2;
        this.f83941d = c17685t3;
        this.f83942e = c17685t4;
        this.f83943f = (int) Math.min(c17685t.m86265c(), c17685t2.m86265c());
        this.f83944g = (int) Math.max(c17685t3.m86265c(), c17685t4.m86265c());
        this.f83945h = (int) Math.min(c17685t.m86266d(), c17685t3.m86266d());
        this.f83946i = (int) Math.max(c17685t2.m86266d(), c17685t4.m86266d());
    }

    /* JADX INFO: renamed from: j */
    public static C15729c m80790j(C15729c c15729c, C15729c c15729c2) throws C17678m {
        if (c15729c == null) {
            return c15729c2;
        }
        return c15729c2 == null ? c15729c : new C15729c(c15729c.f83938a, c15729c.f83939b, c15729c.f83940c, c15729c2.f83941d, c15729c2.f83942e);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX INFO: renamed from: a */
    public C15729c m80791a(int i10, int i11, boolean z10) throws C17678m {
        C17685t c17685t;
        C17685t c17685t2;
        C17685t c17685t3;
        C17685t c17685t4;
        C17685t c17685t5;
        int iM86266d;
        C17685t c17685t6;
        C17685t c17685t7 = this.f83939b;
        C17685t c17685t8 = this.f83940c;
        C17685t c17685t9 = this.f83941d;
        C17685t c17685t10 = this.f83942e;
        if (i10 > 0) {
            C17685t c17685t11 = z10 ? c17685t7 : c17685t9;
            int iM86266d2 = ((int) c17685t11.m86266d()) - i10;
            if (iM86266d2 < 0) {
                iM86266d2 = 0;
            }
            C17685t c17685t12 = new C17685t(c17685t11.m86265c(), iM86266d2);
            if (z10) {
                c17685t = c17685t12;
            } else {
                c17685t2 = c17685t12;
                c17685t = c17685t7;
            }
            if (i11 > 0) {
                if (z10) {
                    c17685t5 = this.f83940c;
                } else {
                    c17685t5 = this.f83942e;
                }
                iM86266d = ((int) c17685t5.m86266d()) + i11;
                if (iM86266d >= this.f83938a.m95420i()) {
                    iM86266d = this.f83938a.m95420i() - 1;
                }
                c17685t6 = new C17685t(c17685t5.m86265c(), iM86266d);
                if (z10) {
                    c17685t3 = c17685t6;
                } else {
                    c17685t4 = c17685t6;
                    c17685t3 = c17685t8;
                }
                return new C15729c(this.f83938a, c17685t, c17685t3, c17685t2, c17685t4);
            }
            c17685t3 = c17685t8;
            c17685t4 = c17685t10;
            return new C15729c(this.f83938a, c17685t, c17685t3, c17685t2, c17685t4);
        }
        c17685t = c17685t7;
        c17685t2 = c17685t9;
        if (i11 > 0) {
            if (z10) {
                c17685t5 = this.f83940c;
            } else {
                c17685t5 = this.f83942e;
            }
            iM86266d = ((int) c17685t5.m86266d()) + i11;
            if (iM86266d >= this.f83938a.m95420i()) {
                iM86266d = this.f83938a.m95420i() - 1;
            }
            c17685t6 = new C17685t(c17685t5.m86265c(), iM86266d);
            if (z10) {
                c17685t3 = c17685t6;
            } else {
                c17685t4 = c17685t6;
                c17685t3 = c17685t8;
            }
            return new C15729c(this.f83938a, c17685t, c17685t3, c17685t2, c17685t4);
        }
        c17685t3 = c17685t8;
        c17685t4 = c17685t10;
        return new C15729c(this.f83938a, c17685t, c17685t3, c17685t2, c17685t4);
    }

    /* JADX INFO: renamed from: b */
    public C17685t m80792b() {
        return this.f83940c;
    }

    /* JADX INFO: renamed from: c */
    public C17685t m80793c() {
        return this.f83942e;
    }

    /* JADX INFO: renamed from: d */
    public int m80794d() {
        return this.f83944g;
    }

    /* JADX INFO: renamed from: e */
    public int m80795e() {
        return this.f83946i;
    }

    /* JADX INFO: renamed from: f */
    public int m80796f() {
        return this.f83943f;
    }

    /* JADX INFO: renamed from: g */
    public int m80797g() {
        return this.f83945h;
    }

    /* JADX INFO: renamed from: h */
    public C17685t m80798h() {
        return this.f83939b;
    }

    /* JADX INFO: renamed from: i */
    public C17685t m80799i() {
        return this.f83941d;
    }

    public C15729c(C15729c c15729c) {
        this.f83938a = c15729c.f83938a;
        this.f83939b = c15729c.f83939b;
        this.f83940c = c15729c.f83940c;
        this.f83941d = c15729c.f83941d;
        this.f83942e = c15729c.f83942e;
        this.f83943f = c15729c.f83943f;
        this.f83944g = c15729c.f83944g;
        this.f83945h = c15729c.f83945h;
        this.f83946i = c15729c.f83946i;
    }
}
