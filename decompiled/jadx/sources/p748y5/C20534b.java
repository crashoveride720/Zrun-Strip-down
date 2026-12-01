package p748y5;

/* JADX INFO: renamed from: y5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C20534b {

    /* JADX INFO: renamed from: i */
    public static final C20534b f101150i = new a().m96922a();

    /* JADX INFO: renamed from: a */
    public EnumC20543k f101151a;

    /* JADX INFO: renamed from: b */
    public boolean f101152b;

    /* JADX INFO: renamed from: c */
    public boolean f101153c;

    /* JADX INFO: renamed from: d */
    public boolean f101154d;

    /* JADX INFO: renamed from: e */
    public boolean f101155e;

    /* JADX INFO: renamed from: f */
    public long f101156f;

    /* JADX INFO: renamed from: g */
    public long f101157g;

    /* JADX INFO: renamed from: h */
    public C20535c f101158h;

    /* JADX INFO: renamed from: y5.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f101159a = false;

        /* JADX INFO: renamed from: b */
        public boolean f101160b = false;

        /* JADX INFO: renamed from: c */
        public EnumC20543k f101161c = EnumC20543k.NOT_REQUIRED;

        /* JADX INFO: renamed from: d */
        public boolean f101162d = false;

        /* JADX INFO: renamed from: e */
        public boolean f101163e = false;

        /* JADX INFO: renamed from: f */
        public long f101164f = -1;

        /* JADX INFO: renamed from: g */
        public long f101165g = -1;

        /* JADX INFO: renamed from: h */
        public C20535c f101166h = new C20535c();

        /* JADX INFO: renamed from: a */
        public C20534b m96922a() {
            return new C20534b(this);
        }

        /* JADX INFO: renamed from: b */
        public a m96923b(EnumC20543k enumC20543k) {
            this.f101161c = enumC20543k;
            return this;
        }
    }

    public C20534b(a aVar) {
        this.f101151a = EnumC20543k.NOT_REQUIRED;
        this.f101156f = -1L;
        this.f101157g = -1L;
        this.f101158h = new C20535c();
        this.f101152b = aVar.f101159a;
        this.f101153c = aVar.f101160b;
        this.f101151a = aVar.f101161c;
        this.f101154d = aVar.f101162d;
        this.f101155e = aVar.f101163e;
        this.f101158h = aVar.f101166h;
        this.f101156f = aVar.f101164f;
        this.f101157g = aVar.f101165g;
    }

    /* JADX INFO: renamed from: a */
    public C20535c m96905a() {
        return this.f101158h;
    }

    /* JADX INFO: renamed from: b */
    public EnumC20543k m96906b() {
        return this.f101151a;
    }

    /* JADX INFO: renamed from: c */
    public long m96907c() {
        return this.f101156f;
    }

    /* JADX INFO: renamed from: d */
    public long m96908d() {
        return this.f101157g;
    }

    /* JADX INFO: renamed from: e */
    public boolean m96909e() {
        return this.f101158h.m96926c() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20534b.class != obj.getClass()) {
            return false;
        }
        C20534b c20534b = (C20534b) obj;
        if (this.f101152b == c20534b.f101152b && this.f101153c == c20534b.f101153c && this.f101154d == c20534b.f101154d && this.f101155e == c20534b.f101155e && this.f101156f == c20534b.f101156f && this.f101157g == c20534b.f101157g && this.f101151a == c20534b.f101151a) {
            return this.f101158h.equals(c20534b.f101158h);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m96910f() {
        return this.f101154d;
    }

    /* JADX INFO: renamed from: g */
    public boolean m96911g() {
        return this.f101152b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m96912h() {
        return this.f101153c;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f101151a.hashCode() * 31) + (this.f101152b ? 1 : 0)) * 31) + (this.f101153c ? 1 : 0)) * 31) + (this.f101154d ? 1 : 0)) * 31) + (this.f101155e ? 1 : 0)) * 31;
        long j10 = this.f101156f;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f101157g;
        return ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f101158h.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m96913i() {
        return this.f101155e;
    }

    /* JADX INFO: renamed from: j */
    public void m96914j(C20535c c20535c) {
        this.f101158h = c20535c;
    }

    /* JADX INFO: renamed from: k */
    public void m96915k(EnumC20543k enumC20543k) {
        this.f101151a = enumC20543k;
    }

    /* JADX INFO: renamed from: l */
    public void m96916l(boolean z10) {
        this.f101154d = z10;
    }

    /* JADX INFO: renamed from: m */
    public void m96917m(boolean z10) {
        this.f101152b = z10;
    }

    /* JADX INFO: renamed from: n */
    public void m96918n(boolean z10) {
        this.f101153c = z10;
    }

    /* JADX INFO: renamed from: o */
    public void m96919o(boolean z10) {
        this.f101155e = z10;
    }

    /* JADX INFO: renamed from: p */
    public void m96920p(long j10) {
        this.f101156f = j10;
    }

    /* JADX INFO: renamed from: q */
    public void m96921q(long j10) {
        this.f101157g = j10;
    }

    public C20534b() {
        this.f101151a = EnumC20543k.NOT_REQUIRED;
        this.f101156f = -1L;
        this.f101157g = -1L;
        this.f101158h = new C20535c();
    }

    public C20534b(C20534b c20534b) {
        this.f101151a = EnumC20543k.NOT_REQUIRED;
        this.f101156f = -1L;
        this.f101157g = -1L;
        this.f101158h = new C20535c();
        this.f101152b = c20534b.f101152b;
        this.f101153c = c20534b.f101153c;
        this.f101151a = c20534b.f101151a;
        this.f101154d = c20534b.f101154d;
        this.f101155e = c20534b.f101155e;
        this.f101158h = c20534b.f101158h;
    }
}
