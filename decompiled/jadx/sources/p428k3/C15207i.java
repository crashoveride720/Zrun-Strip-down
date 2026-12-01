package p428k3;

import java.util.Arrays;

/* JADX INFO: renamed from: k3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C15207i {

    /* JADX INFO: renamed from: c */
    public boolean f82061c;

    /* JADX INFO: renamed from: d */
    public boolean f82062d;

    /* JADX INFO: renamed from: f */
    public int f82064f;

    /* JADX INFO: renamed from: a */
    public a f82059a = new a();

    /* JADX INFO: renamed from: b */
    public a f82060b = new a();

    /* JADX INFO: renamed from: e */
    public long f82063e = -9223372036854775807L;

    /* JADX INFO: renamed from: k3.i$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f82065a;

        /* JADX INFO: renamed from: b */
        public long f82066b;

        /* JADX INFO: renamed from: c */
        public long f82067c;

        /* JADX INFO: renamed from: d */
        public long f82068d;

        /* JADX INFO: renamed from: e */
        public long f82069e;

        /* JADX INFO: renamed from: f */
        public long f82070f;

        /* JADX INFO: renamed from: g */
        public final boolean[] f82071g = new boolean[15];

        /* JADX INFO: renamed from: h */
        public int f82072h;

        /* JADX INFO: renamed from: c */
        public static int m78504c(long j10) {
            return (int) (j10 % 15);
        }

        /* JADX INFO: renamed from: a */
        public long m78505a() {
            long j10 = this.f82069e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f82070f / j10;
        }

        /* JADX INFO: renamed from: b */
        public long m78506b() {
            return this.f82070f;
        }

        /* JADX INFO: renamed from: d */
        public boolean m78507d() {
            long j10 = this.f82068d;
            if (j10 == 0) {
                return false;
            }
            return this.f82071g[m78504c(j10 - 1)];
        }

        /* JADX INFO: renamed from: e */
        public boolean m78508e() {
            return this.f82068d > 15 && this.f82072h == 0;
        }

        /* JADX INFO: renamed from: f */
        public void m78509f(long j10) {
            long j11 = this.f82068d;
            if (j11 == 0) {
                this.f82065a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f82065a;
                this.f82066b = j12;
                this.f82070f = j12;
                this.f82069e = 1L;
            } else {
                long j13 = j10 - this.f82067c;
                int iM78504c = m78504c(j11);
                if (Math.abs(j13 - this.f82066b) <= 1000000) {
                    this.f82069e++;
                    this.f82070f += j13;
                    boolean[] zArr = this.f82071g;
                    if (zArr[iM78504c]) {
                        zArr[iM78504c] = false;
                        this.f82072h--;
                    }
                } else {
                    boolean[] zArr2 = this.f82071g;
                    if (!zArr2[iM78504c]) {
                        zArr2[iM78504c] = true;
                        this.f82072h++;
                    }
                }
            }
            this.f82068d++;
            this.f82067c = j10;
        }

        /* JADX INFO: renamed from: g */
        public void m78510g() {
            this.f82068d = 0L;
            this.f82069e = 0L;
            this.f82070f = 0L;
            this.f82072h = 0;
            Arrays.fill(this.f82071g, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m78497a() {
        if (m78501e()) {
            return this.f82059a.m78505a();
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public float m78498b() {
        if (m78501e()) {
            return (float) (1.0E9d / this.f82059a.m78505a());
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: c */
    public int m78499c() {
        return this.f82064f;
    }

    /* JADX INFO: renamed from: d */
    public long m78500d() {
        if (m78501e()) {
            return this.f82059a.m78506b();
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: e */
    public boolean m78501e() {
        return this.f82059a.m78508e();
    }

    /* JADX INFO: renamed from: f */
    public void m78502f(long j10) {
        this.f82059a.m78509f(j10);
        if (this.f82059a.m78508e() && !this.f82062d) {
            this.f82061c = false;
        } else if (this.f82063e != -9223372036854775807L) {
            if (!this.f82061c || this.f82060b.m78507d()) {
                this.f82060b.m78510g();
                this.f82060b.m78509f(this.f82063e);
            }
            this.f82061c = true;
            this.f82060b.m78509f(j10);
        }
        if (this.f82061c && this.f82060b.m78508e()) {
            a aVar = this.f82059a;
            this.f82059a = this.f82060b;
            this.f82060b = aVar;
            this.f82061c = false;
            this.f82062d = false;
        }
        this.f82063e = j10;
        this.f82064f = this.f82059a.m78508e() ? 0 : this.f82064f + 1;
    }

    /* JADX INFO: renamed from: g */
    public void m78503g() {
        this.f82059a.m78510g();
        this.f82060b.m78510g();
        this.f82061c = false;
        this.f82063e = -9223372036854775807L;
        this.f82064f = 0;
    }
}
