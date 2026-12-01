package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.r2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9400r2 {

    /* JADX INFO: renamed from: c */
    public boolean f55305c;

    /* JADX INFO: renamed from: e */
    public int f55307e;

    /* JADX INFO: renamed from: h */
    public long f55310h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC9325p2 f55311i;

    /* JADX INFO: renamed from: a */
    public C9363q2 f55303a = new C9363q2();

    /* JADX INFO: renamed from: b */
    public C9363q2 f55304b = new C9363q2();

    /* JADX INFO: renamed from: d */
    public long f55306d = -9223372036854775807L;

    /* JADX INFO: renamed from: f */
    public float f55308f = -1.0f;

    /* JADX INFO: renamed from: g */
    public float f55309g = -1.0f;

    public C9400r2(InterfaceC9325p2 interfaceC9325p2) {
        this.f55311i = interfaceC9325p2;
    }

    /* JADX INFO: renamed from: a */
    public final void m54924a(float f10) {
        this.f55308f = f10;
        this.f55303a.m54525a();
        this.f55304b.m54525a();
        this.f55305c = false;
        this.f55306d = -9223372036854775807L;
        this.f55307e = 0;
        m54928e();
    }

    /* JADX INFO: renamed from: b */
    public final void m54925b(long j10) {
        if (j10 == this.f55306d) {
            return;
        }
        this.f55310h++;
        this.f55303a.m54530f(j10);
        if (this.f55303a.m54526b()) {
            this.f55305c = false;
        } else if (this.f55306d != -9223372036854775807L) {
            if (!this.f55305c || this.f55304b.m54527c()) {
                this.f55304b.m54525a();
                this.f55304b.m54530f(this.f55306d);
            }
            this.f55305c = true;
            this.f55304b.m54530f(j10);
        }
        if (this.f55305c && this.f55304b.m54526b()) {
            C9363q2 c9363q2 = this.f55303a;
            this.f55303a = this.f55304b;
            this.f55304b = c9363q2;
            this.f55305c = false;
        }
        this.f55306d = j10;
        this.f55307e = this.f55303a.m54526b() ? 0 : this.f55307e + 1;
        m54928e();
    }

    /* JADX INFO: renamed from: c */
    public final long m54926c() {
        if (this.f55303a.m54526b()) {
            return this.f55303a.m54529e();
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: d */
    public final long m54927d() {
        return this.f55310h;
    }

    /* JADX INFO: renamed from: e */
    public final void m54928e() {
        boolean zM54526b = this.f55303a.m54526b();
        float fM54529e = zM54526b ? (float) (1.0E9d / this.f55303a.m54529e()) : this.f55308f;
        float f10 = this.f55309g;
        if (fM54529e == f10) {
            return;
        }
        if (fM54529e != -1.0f && f10 != -1.0f) {
            float f11 = 1.0f;
            if (zM54526b && this.f55303a.m54528d() >= 5000000000L) {
                f11 = 0.1f;
            }
            if (Math.abs(fM54529e - this.f55309g) < f11) {
                return;
            }
        } else if (fM54529e == -1.0f && this.f55307e < 30) {
            return;
        }
        this.f55309g = fM54529e;
        this.f55311i.mo51081a(fM54529e);
    }
}
