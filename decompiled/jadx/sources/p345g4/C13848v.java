package p345g4;

import java.io.IOException;
import p472m3.InterfaceC15891q;
import p631t2.C18615i0;

/* JADX INFO: renamed from: g4.v */
/* JADX INFO: loaded from: classes.dex */
public final class C13848v {

    /* JADX INFO: renamed from: a */
    public C13829c f77002a;

    /* JADX INFO: renamed from: b */
    public long f77003b;

    /* JADX INFO: renamed from: c */
    public long f77004c;

    /* JADX INFO: renamed from: d */
    public long f77005d;

    /* JADX INFO: renamed from: e */
    public int f77006e;

    /* JADX INFO: renamed from: f */
    public int f77007f;

    /* JADX INFO: renamed from: l */
    public boolean f77013l;

    /* JADX INFO: renamed from: n */
    public C13847u f77015n;

    /* JADX INFO: renamed from: p */
    public boolean f77017p;

    /* JADX INFO: renamed from: q */
    public long f77018q;

    /* JADX INFO: renamed from: r */
    public boolean f77019r;

    /* JADX INFO: renamed from: g */
    public long[] f77008g = new long[0];

    /* JADX INFO: renamed from: h */
    public int[] f77009h = new int[0];

    /* JADX INFO: renamed from: i */
    public int[] f77010i = new int[0];

    /* JADX INFO: renamed from: j */
    public long[] f77011j = new long[0];

    /* JADX INFO: renamed from: k */
    public boolean[] f77012k = new boolean[0];

    /* JADX INFO: renamed from: m */
    public boolean[] f77014m = new boolean[0];

    /* JADX INFO: renamed from: o */
    public final C18615i0 f77016o = new C18615i0();

    /* JADX INFO: renamed from: a */
    public void m73535a(InterfaceC15891q interfaceC15891q) throws IOException {
        interfaceC15891q.readFully(this.f77016o.m90119f(), 0, this.f77016o.m90121j());
        this.f77016o.m90112a0(0);
        this.f77017p = false;
    }

    /* JADX INFO: renamed from: b */
    public void m73536b(C18615i0 c18615i0) {
        c18615i0.m90128q(this.f77016o.m90119f(), 0, this.f77016o.m90121j());
        this.f77016o.m90112a0(0);
        this.f77017p = false;
    }

    /* JADX INFO: renamed from: c */
    public long m73537c(int i10) {
        return this.f77011j[i10];
    }

    /* JADX INFO: renamed from: d */
    public void m73538d(int i10) {
        this.f77016o.m90107W(i10);
        this.f77013l = true;
        this.f77017p = true;
    }

    /* JADX INFO: renamed from: e */
    public void m73539e(int i10, int i11) {
        this.f77006e = i10;
        this.f77007f = i11;
        if (this.f77009h.length < i10) {
            this.f77008g = new long[i10];
            this.f77009h = new int[i10];
        }
        if (this.f77010i.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.f77010i = new int[i12];
            this.f77011j = new long[i12];
            this.f77012k = new boolean[i12];
            this.f77014m = new boolean[i12];
        }
    }

    /* JADX INFO: renamed from: f */
    public void m73540f() {
        this.f77006e = 0;
        this.f77018q = 0L;
        this.f77019r = false;
        this.f77013l = false;
        this.f77017p = false;
        this.f77015n = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m73541g(int i10) {
        return this.f77013l && this.f77014m[i10];
    }
}
