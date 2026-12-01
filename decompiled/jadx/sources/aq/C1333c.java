package aq;

/* JADX INFO: renamed from: aq.c */
/* JADX INFO: loaded from: classes6.dex */
public class C1333c {

    /* JADX INFO: renamed from: a */
    public String f6236a;

    /* JADX INFO: renamed from: b */
    public long f6237b = Long.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    public EnumC1331a f6238c;

    public C1333c(C1333c c1333c) {
        this.f6236a = c1333c.f6236a;
        this.f6238c = c1333c.f6238c;
        m7162e(c1333c.f6237b);
    }

    /* JADX INFO: renamed from: a */
    public String m7158a() {
        return this.f6236a;
    }

    /* JADX INFO: renamed from: b */
    public EnumC1331a m7159b() {
        return this.f6238c;
    }

    /* JADX INFO: renamed from: c */
    public long m7160c() {
        return this.f6237b;
    }

    /* JADX INFO: renamed from: d */
    public void m7161d(String str) {
        this.f6236a = str;
    }

    /* JADX INFO: renamed from: e */
    public void m7162e(long j10) {
        if (j10 > 0) {
            this.f6237b = j10;
        } else {
            C1332b.m7157a("validTime > 0 required but it was ", j10);
        }
    }

    public C1333c(EnumC1331a enumC1331a) {
        this.f6238c = enumC1331a;
    }
}
