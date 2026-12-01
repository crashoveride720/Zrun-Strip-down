package com.baidu.location.p071c;

/* JADX INFO: renamed from: com.baidu.location.c.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3674a {

    /* JADX INFO: renamed from: a */
    public int f17394a;

    /* JADX INFO: renamed from: b */
    public long f17395b;

    /* JADX INFO: renamed from: c */
    public int f17396c;

    /* JADX INFO: renamed from: d */
    public int f17397d;

    /* JADX INFO: renamed from: e */
    public int f17398e;

    /* JADX INFO: renamed from: f */
    public int f17399f;

    /* JADX INFO: renamed from: g */
    public long f17400g;

    /* JADX INFO: renamed from: h */
    public int f17401h;

    /* JADX INFO: renamed from: i */
    public char f17402i;

    /* JADX INFO: renamed from: j */
    public int f17403j;

    /* JADX INFO: renamed from: k */
    public boolean f17404k;

    /* JADX INFO: renamed from: l */
    public int f17405l;

    /* JADX INFO: renamed from: m */
    public int f17406m;

    /* JADX INFO: renamed from: n */
    public String f17407n;

    /* JADX INFO: renamed from: o */
    public String f17408o;

    /* JADX INFO: renamed from: p */
    public String f17409p;

    /* JADX INFO: renamed from: q */
    public boolean f17410q;

    public C3674a() {
        this.f17394a = -1;
        this.f17395b = -1L;
        this.f17396c = -1;
        this.f17397d = -1;
        this.f17398e = Integer.MAX_VALUE;
        this.f17399f = Integer.MAX_VALUE;
        this.f17400g = 0L;
        this.f17401h = -1;
        this.f17402i = '0';
        this.f17403j = Integer.MAX_VALUE;
        this.f17404k = false;
        this.f17405l = 0;
        this.f17406m = 0;
        this.f17407n = null;
        this.f17408o = null;
        this.f17409p = null;
        this.f17410q = false;
        this.f17400g = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public boolean m16114a(C3674a c3674a) {
        if (this.f17394a != c3674a.f17394a || this.f17395b != c3674a.f17395b || this.f17397d != c3674a.f17397d || this.f17396c != c3674a.f17396c) {
            return false;
        }
        String str = this.f17408o;
        if (str == null || !str.equals(c3674a.f17408o)) {
            return this.f17408o == null && c3674a.f17408o == null;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m16115b() {
        return this.f17394a > -1 && this.f17395b > 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m16116c() {
        return this.f17394a == -1 && this.f17395b == -1 && this.f17397d == -1 && this.f17396c == -1;
    }

    /* JADX INFO: renamed from: d */
    public boolean m16117d() {
        return this.f17394a > -1 && this.f17395b > -1 && this.f17397d == -1 && this.f17396c == -1;
    }

    /* JADX INFO: renamed from: e */
    public boolean m16118e() {
        return this.f17394a > -1 && this.f17395b > -1 && this.f17397d > -1 && this.f17396c > -1;
    }

    /* JADX INFO: renamed from: a */
    public boolean m16113a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f17400g;
        return jCurrentTimeMillis - j10 > 0 && jCurrentTimeMillis - j10 < 3000;
    }

    public C3674a(int i10, long j10, int i11, int i12, int i13, char c10, int i14) {
        this.f17398e = Integer.MAX_VALUE;
        this.f17399f = Integer.MAX_VALUE;
        this.f17400g = 0L;
        this.f17403j = Integer.MAX_VALUE;
        this.f17404k = false;
        this.f17405l = 0;
        this.f17406m = 0;
        this.f17407n = null;
        this.f17408o = null;
        this.f17409p = null;
        this.f17410q = false;
        this.f17394a = i10;
        this.f17395b = j10;
        this.f17396c = i11;
        this.f17397d = i12;
        this.f17401h = i13;
        this.f17402i = c10;
        this.f17400g = System.currentTimeMillis();
        this.f17403j = i14;
    }

    public C3674a(C3674a c3674a) {
        this(c3674a.f17394a, c3674a.f17395b, c3674a.f17396c, c3674a.f17397d, c3674a.f17401h, c3674a.f17402i, c3674a.f17403j);
        this.f17400g = c3674a.f17400g;
        this.f17407n = c3674a.f17407n;
        this.f17405l = c3674a.f17405l;
        this.f17409p = c3674a.f17409p;
        this.f17406m = c3674a.f17406m;
        this.f17408o = c3674a.f17408o;
    }
}
