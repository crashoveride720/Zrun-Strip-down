package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class iz5 {

    /* JADX INFO: renamed from: b */
    public long f50166b;

    /* JADX INFO: renamed from: d */
    public int f50168d;

    /* JADX INFO: renamed from: e */
    public boolean f50169e;

    /* JADX INFO: renamed from: f */
    public boolean f50170f;

    /* JADX INFO: renamed from: g */
    public boolean f50171g;

    /* JADX INFO: renamed from: h */
    public boolean f50172h;

    /* JADX INFO: renamed from: a */
    public int f50165a = 1;

    /* JADX INFO: renamed from: c */
    public long f50167c = -9223372036854775807L;

    /* JADX INFO: renamed from: a */
    public final boolean m51013a() {
        return this.f50165a == 4;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m51014b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m51015c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m51016d() {
        return this.f50165a == 5;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m51017e(long j10) {
        return this.f50166b == j10;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m51018f(int i10) {
        return i10 > this.f50168d;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m51019g() {
        return this.f50167c != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    public final long m51020h() {
        return this.f50167c;
    }

    /* JADX INFO: renamed from: i */
    public final long m51021i() {
        return this.f50166b;
    }

    /* JADX INFO: renamed from: j */
    public final void m51022j() {
        this.f50172h = true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m51023k() {
        return this.f50171g;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m51024l() {
        return this.f50169e || m51019g();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m51025m() {
        return this.f50165a == 3;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m51026n() {
        return this.f50165a == 2 || m51025m();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m51027o(int i10) {
        int i11;
        if (m51019g() || i10 == 7) {
            return false;
        }
        return m51013a() || (i11 = this.f50165a) == 2 || i11 == 5;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m51028p(boolean z10, int i10) {
        int i11 = this.f50165a;
        if (i11 == 1 || i11 == 2) {
            return !z10 || i10 > 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final long m51029q(int i10) {
        if (!this.f50172h && this.f50170f) {
            this.f50170f = false;
        } else {
            if (!this.f50169e) {
                return -9223372036854775807L;
            }
            if (!m51013a() && i10 <= this.f50168d) {
                return -9223372036854775807L;
            }
            this.f50169e = false;
        }
        return this.f50166b;
    }

    /* JADX INFO: renamed from: r */
    public final void m51030r(boolean z10, int i10) {
        if (i10 == 0) {
            this.f50169e = false;
            this.f50170f = false;
            int i11 = this.f50165a;
            if (i11 == 2 || i11 == 3) {
                this.f50165a = 3;
            } else {
                this.f50165a = 1;
            }
        } else if (this.f50170f || !this.f50171g) {
            this.f50170f = z10;
        }
        this.f50171g = true;
    }

    /* JADX INFO: renamed from: s */
    public final void m51031s(boolean z10, long j10, long j11, int i10) {
        int i11;
        if (!z10 || !m51019g() || j11 == -9223372036854775807L || this.f50167c <= j11) {
            this.f50168d = i10;
            this.f50167c = -9223372036854775807L;
            i11 = 2;
        } else {
            this.f50167c = -9223372036854775807L;
            i11 = 4;
        }
        this.f50165a = i11;
    }

    /* JADX INFO: renamed from: t */
    public final void m51032t() {
        this.f50167c = -9223372036854775807L;
        this.f50165a = 4;
    }

    /* JADX INFO: renamed from: u */
    public final void m51033u(boolean z10, boolean z11) {
        if (z10 || this.f50165a != 3) {
            return;
        }
        this.f50165a = 1;
    }

    /* JADX INFO: renamed from: v */
    public final void m51034v() {
        this.f50165a = 6;
    }

    /* JADX INFO: renamed from: w */
    public final void m51035w(boolean z10, boolean z11, int i10) {
        if (z10) {
            this.f50168d = i10;
            this.f50165a = 2;
        } else {
            if (z11 && !m51024l()) {
                this.f50165a = 5;
                return;
            }
            this.f50169e = z11;
            this.f50166b = 0L;
            this.f50168d = 0;
            this.f50165a = 2;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m51036x() {
        this.f50167c = 0L;
        this.f50169e = true;
        this.f50166b = 0L;
        this.f50168d = 0;
        this.f50165a = 1;
    }

    /* JADX INFO: renamed from: y */
    public final void m51037y(long j10, boolean z10) {
        this.f50169e = false;
        this.f50166b = j10;
        if (m51019g()) {
            this.f50167c = j10;
            return;
        }
        if (z10) {
            return;
        }
        this.f50167c = j10;
        this.f50170f = false;
        int i10 = this.f50165a;
        int i11 = 3;
        if (i10 != 2 && i10 != 3) {
            i11 = 1;
        }
        this.f50165a = i11;
    }
}
