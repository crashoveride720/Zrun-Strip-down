package p484n0;

/* JADX INFO: renamed from: n0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C16373c {

    /* JADX INFO: renamed from: a */
    public final C16371a f85609a;

    /* JADX INFO: renamed from: b */
    public final C16374d f85610b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16372b f85611c;

    /* JADX INFO: renamed from: d */
    public final int f85612d;

    public C16373c(C16371a c16371a, C16374d c16374d, InterfaceC16372b interfaceC16372b, int i10) {
        this.f85609a = c16371a;
        this.f85610b = c16374d;
        this.f85611c = interfaceC16372b;
        this.f85612d = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m82467a() {
        return this.f85612d;
    }

    /* JADX INFO: renamed from: b */
    public C16371a m82468b() {
        return this.f85609a;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC16372b m82469c() {
        return this.f85611c;
    }

    /* JADX INFO: renamed from: d */
    public C16374d m82470d() {
        return this.f85610b;
    }

    /* JADX INFO: renamed from: n0.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C16371a f85613a;

        /* JADX INFO: renamed from: b */
        public C16374d f85614b;

        /* JADX INFO: renamed from: c */
        public InterfaceC16372b f85615c;

        /* JADX INFO: renamed from: d */
        public int f85616d;

        public a(C16373c c16373c) {
            this.f85613a = C16371a.f85605c;
            this.f85614b = null;
            this.f85615c = null;
            this.f85616d = 0;
            this.f85613a = c16373c.m82468b();
            this.f85614b = c16373c.m82470d();
            this.f85615c = c16373c.m82469c();
            this.f85616d = c16373c.m82467a();
        }

        /* JADX INFO: renamed from: b */
        public static a m82471b(C16373c c16373c) {
            return new a(c16373c);
        }

        /* JADX INFO: renamed from: a */
        public C16373c m82472a() {
            return new C16373c(this.f85613a, this.f85614b, this.f85615c, this.f85616d);
        }

        /* JADX INFO: renamed from: c */
        public a m82473c(int i10) {
            this.f85616d = i10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m82474d(C16371a c16371a) {
            this.f85613a = c16371a;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m82475e(InterfaceC16372b interfaceC16372b) {
            this.f85615c = interfaceC16372b;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m82476f(C16374d c16374d) {
            this.f85614b = c16374d;
            return this;
        }

        public a() {
            this.f85613a = C16371a.f85605c;
            this.f85614b = null;
            this.f85615c = null;
            this.f85616d = 0;
        }
    }
}
