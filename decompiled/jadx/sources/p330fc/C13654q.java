package p330fc;

import java.io.IOException;
import p456ld.C15681b0;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: fc.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C13654q {

    /* JADX INFO: renamed from: a */
    public C13640c f76347a;

    /* JADX INFO: renamed from: b */
    public long f76348b;

    /* JADX INFO: renamed from: c */
    public long f76349c;

    /* JADX INFO: renamed from: d */
    public long f76350d;

    /* JADX INFO: renamed from: e */
    public int f76351e;

    /* JADX INFO: renamed from: f */
    public int f76352f;

    /* JADX INFO: renamed from: l */
    public boolean f76358l;

    /* JADX INFO: renamed from: n */
    public C13653p f76360n;

    /* JADX INFO: renamed from: p */
    public boolean f76362p;

    /* JADX INFO: renamed from: q */
    public long f76363q;

    /* JADX INFO: renamed from: r */
    public boolean f76364r;

    /* JADX INFO: renamed from: g */
    public long[] f76353g = new long[0];

    /* JADX INFO: renamed from: h */
    public int[] f76354h = new int[0];

    /* JADX INFO: renamed from: i */
    public int[] f76355i = new int[0];

    /* JADX INFO: renamed from: j */
    public long[] f76356j = new long[0];

    /* JADX INFO: renamed from: k */
    public boolean[] f76357k = new boolean[0];

    /* JADX INFO: renamed from: m */
    public boolean[] f76359m = new boolean[0];

    /* JADX INFO: renamed from: o */
    public final C15681b0 f76361o = new C15681b0();

    /* JADX INFO: renamed from: a */
    public void m72866a(C15681b0 c15681b0) {
        c15681b0.m80445j(this.f76361o.m80439d(), 0, this.f76361o.m80441f());
        this.f76361o.m80434P(0);
        this.f76362p = false;
    }

    /* JADX INFO: renamed from: b */
    public void m72867b(InterfaceC20590i interfaceC20590i) throws IOException {
        interfaceC20590i.readFully(this.f76361o.m80439d(), 0, this.f76361o.m80441f());
        this.f76361o.m80434P(0);
        this.f76362p = false;
    }

    /* JADX INFO: renamed from: c */
    public long m72868c(int i10) {
        return this.f76356j[i10];
    }

    /* JADX INFO: renamed from: d */
    public void m72869d(int i10) {
        this.f76361o.m80430L(i10);
        this.f76358l = true;
        this.f76362p = true;
    }

    /* JADX INFO: renamed from: e */
    public void m72870e(int i10, int i11) {
        this.f76351e = i10;
        this.f76352f = i11;
        if (this.f76354h.length < i10) {
            this.f76353g = new long[i10];
            this.f76354h = new int[i10];
        }
        if (this.f76355i.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.f76355i = new int[i12];
            this.f76356j = new long[i12];
            this.f76357k = new boolean[i12];
            this.f76359m = new boolean[i12];
        }
    }

    /* JADX INFO: renamed from: f */
    public void m72871f() {
        this.f76351e = 0;
        this.f76363q = 0L;
        this.f76364r = false;
        this.f76358l = false;
        this.f76362p = false;
        this.f76360n = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m72872g(int i10) {
        return this.f76358l && this.f76359m[i10];
    }
}
