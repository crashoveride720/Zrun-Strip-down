package androidx.appcompat.widget;

/* JADX INFO: renamed from: androidx.appcompat.widget.o0 */
/* JADX INFO: loaded from: classes.dex */
public class C0630o0 {

    /* JADX INFO: renamed from: a */
    public int f2671a = 0;

    /* JADX INFO: renamed from: b */
    public int f2672b = 0;

    /* JADX INFO: renamed from: c */
    public int f2673c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    public int f2674d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e */
    public int f2675e = 0;

    /* JADX INFO: renamed from: f */
    public int f2676f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f2677g = false;

    /* JADX INFO: renamed from: h */
    public boolean f2678h = false;

    /* JADX INFO: renamed from: a */
    public int m2707a() {
        return this.f2677g ? this.f2671a : this.f2672b;
    }

    /* JADX INFO: renamed from: b */
    public int m2708b() {
        return this.f2671a;
    }

    /* JADX INFO: renamed from: c */
    public int m2709c() {
        return this.f2672b;
    }

    /* JADX INFO: renamed from: d */
    public int m2710d() {
        return this.f2677g ? this.f2672b : this.f2671a;
    }

    /* JADX INFO: renamed from: e */
    public void m2711e(int i10, int i11) {
        this.f2678h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f2675e = i10;
            this.f2671a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f2676f = i11;
            this.f2672b = i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2712f(boolean z10) {
        if (z10 == this.f2677g) {
            return;
        }
        this.f2677g = z10;
        if (!this.f2678h) {
            this.f2671a = this.f2675e;
            this.f2672b = this.f2676f;
            return;
        }
        if (z10) {
            int i10 = this.f2674d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f2675e;
            }
            this.f2671a = i10;
            int i11 = this.f2673c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f2676f;
            }
            this.f2672b = i11;
            return;
        }
        int i12 = this.f2673c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f2675e;
        }
        this.f2671a = i12;
        int i13 = this.f2674d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f2676f;
        }
        this.f2672b = i13;
    }

    /* JADX INFO: renamed from: g */
    public void m2713g(int i10, int i11) {
        this.f2673c = i10;
        this.f2674d = i11;
        this.f2678h = true;
        if (this.f2677g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f2671a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f2672b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f2671a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f2672b = i11;
        }
    }
}
