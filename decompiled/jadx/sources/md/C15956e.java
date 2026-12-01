package md;

import java.util.Arrays;

/* JADX INFO: renamed from: md.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C15956e {

    /* JADX INFO: renamed from: c */
    public boolean f84504c;

    /* JADX INFO: renamed from: d */
    public boolean f84505d;

    /* JADX INFO: renamed from: f */
    public int f84507f;

    /* JADX INFO: renamed from: a */
    public a f84502a = new a();

    /* JADX INFO: renamed from: b */
    public a f84503b = new a();

    /* JADX INFO: renamed from: e */
    public long f84506e = -9223372036854775807L;

    /* JADX INFO: renamed from: md.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f84508a;

        /* JADX INFO: renamed from: b */
        public long f84509b;

        /* JADX INFO: renamed from: c */
        public long f84510c;

        /* JADX INFO: renamed from: d */
        public long f84511d;

        /* JADX INFO: renamed from: e */
        public long f84512e;

        /* JADX INFO: renamed from: f */
        public long f84513f;

        /* JADX INFO: renamed from: g */
        public final boolean[] f84514g = new boolean[15];

        /* JADX INFO: renamed from: h */
        public int f84515h;

        /* JADX INFO: renamed from: c */
        public static int m81477c(long j10) {
            return (int) (j10 % 15);
        }

        /* JADX INFO: renamed from: a */
        public long m81478a() {
            long j10 = this.f84512e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f84513f / j10;
        }

        /* JADX INFO: renamed from: b */
        public long m81479b() {
            return this.f84513f;
        }

        /* JADX INFO: renamed from: d */
        public boolean m81480d() {
            long j10 = this.f84511d;
            if (j10 == 0) {
                return false;
            }
            return this.f84514g[m81477c(j10 - 1)];
        }

        /* JADX INFO: renamed from: e */
        public boolean m81481e() {
            return this.f84511d > 15 && this.f84515h == 0;
        }

        /* JADX INFO: renamed from: f */
        public void m81482f(long j10) {
            long j11 = this.f84511d;
            if (j11 == 0) {
                this.f84508a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f84508a;
                this.f84509b = j12;
                this.f84513f = j12;
                this.f84512e = 1L;
            } else {
                long j13 = j10 - this.f84510c;
                int iM81477c = m81477c(j11);
                if (Math.abs(j13 - this.f84509b) <= 1000000) {
                    this.f84512e++;
                    this.f84513f += j13;
                    boolean[] zArr = this.f84514g;
                    if (zArr[iM81477c]) {
                        zArr[iM81477c] = false;
                        this.f84515h--;
                    }
                } else {
                    boolean[] zArr2 = this.f84514g;
                    if (!zArr2[iM81477c]) {
                        zArr2[iM81477c] = true;
                        this.f84515h++;
                    }
                }
            }
            this.f84511d++;
            this.f84510c = j10;
        }

        /* JADX INFO: renamed from: g */
        public void m81483g() {
            this.f84511d = 0L;
            this.f84512e = 0L;
            this.f84513f = 0L;
            this.f84515h = 0;
            Arrays.fill(this.f84514g, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m81470a() {
        if (m81474e()) {
            return this.f84502a.m81478a();
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public float m81471b() {
        if (m81474e()) {
            return (float) (1.0E9d / this.f84502a.m81478a());
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: c */
    public int m81472c() {
        return this.f84507f;
    }

    /* JADX INFO: renamed from: d */
    public long m81473d() {
        if (m81474e()) {
            return this.f84502a.m81479b();
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: e */
    public boolean m81474e() {
        return this.f84502a.m81481e();
    }

    /* JADX INFO: renamed from: f */
    public void m81475f(long j10) {
        this.f84502a.m81482f(j10);
        if (this.f84502a.m81481e() && !this.f84505d) {
            this.f84504c = false;
        } else if (this.f84506e != -9223372036854775807L) {
            if (!this.f84504c || this.f84503b.m81480d()) {
                this.f84503b.m81483g();
                this.f84503b.m81482f(this.f84506e);
            }
            this.f84504c = true;
            this.f84503b.m81482f(j10);
        }
        if (this.f84504c && this.f84503b.m81481e()) {
            a aVar = this.f84502a;
            this.f84502a = this.f84503b;
            this.f84503b = aVar;
            this.f84504c = false;
            this.f84505d = false;
        }
        this.f84506e = j10;
        this.f84507f = this.f84502a.m81481e() ? 0 : this.f84507f + 1;
    }

    /* JADX INFO: renamed from: g */
    public void m81476g() {
        this.f84502a.m81483g();
        this.f84503b.m81483g();
        this.f84504c = false;
        this.f84506e = -9223372036854775807L;
        this.f84507f = 0;
    }
}
