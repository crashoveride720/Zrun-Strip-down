package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cg */
/* JADX INFO: loaded from: classes3.dex */
public class C11822cg extends C11829cn {

    /* JADX INFO: renamed from: a */
    public static final int f67225a = 0;

    /* JADX INFO: renamed from: b */
    public static final int f67226b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f67227c = 2;

    /* JADX INFO: renamed from: d */
    public static final int f67228d = 3;

    /* JADX INFO: renamed from: e */
    public static final int f67229e = 4;

    /* JADX INFO: renamed from: f */
    public static final int f67230f = 5;

    /* JADX INFO: renamed from: g */
    public static final int f67231g = 6;

    /* JADX INFO: renamed from: h */
    public static final int f67232h = 7;

    /* JADX INFO: renamed from: j */
    private static final C11855dl f67233j = new C11855dl("TApplicationException");

    /* JADX INFO: renamed from: k */
    private static final C11845db f67234k = new C11845db("message", (byte) 11, 1);

    /* JADX INFO: renamed from: l */
    private static final C11845db f67235l = new C11845db("type", (byte) 8, 2);

    /* JADX INFO: renamed from: m */
    private static final long f67236m = 1;

    /* JADX INFO: renamed from: i */
    protected int f67237i;

    public C11822cg() {
        this.f67237i = 0;
    }

    /* JADX INFO: renamed from: a */
    public static C11822cg m64862a(AbstractC11850dg abstractC11850dg) throws C11829cn {
        abstractC11850dg.mo64969j();
        String strMo64985z = null;
        int iMo64982w = 0;
        while (true) {
            C11845db c11845dbMo64971l = abstractC11850dg.mo64971l();
            byte b10 = c11845dbMo64971l.f67320b;
            if (b10 == 0) {
                abstractC11850dg.mo64970k();
                return new C11822cg(iMo64982w, strMo64985z);
            }
            short s10 = c11845dbMo64971l.f67321c;
            if (s10 != 1) {
                if (s10 != 2) {
                    C11853dj.m65023a(abstractC11850dg, b10);
                } else if (b10 == 8) {
                    iMo64982w = abstractC11850dg.mo64982w();
                } else {
                    C11853dj.m65023a(abstractC11850dg, b10);
                }
            } else if (b10 == 11) {
                strMo64985z = abstractC11850dg.mo64985z();
            } else {
                C11853dj.m65023a(abstractC11850dg, b10);
            }
            abstractC11850dg.mo64972m();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m64864b(AbstractC11850dg abstractC11850dg) throws C11829cn {
        abstractC11850dg.mo64953a(f67233j);
        if (getMessage() != null) {
            abstractC11850dg.mo64948a(f67234k);
            abstractC11850dg.mo64954a(getMessage());
            abstractC11850dg.mo64960c();
        }
        abstractC11850dg.mo64948a(f67235l);
        abstractC11850dg.mo64946a(this.f67237i);
        abstractC11850dg.mo64960c();
        abstractC11850dg.mo64962d();
        abstractC11850dg.mo64959b();
    }

    public C11822cg(int i10) {
        this.f67237i = i10;
    }

    public C11822cg(int i10, String str) {
        super(str);
        this.f67237i = i10;
    }

    public C11822cg(String str) {
        super(str);
        this.f67237i = 0;
    }

    /* JADX INFO: renamed from: a */
    public int m64863a() {
        return this.f67237i;
    }
}
