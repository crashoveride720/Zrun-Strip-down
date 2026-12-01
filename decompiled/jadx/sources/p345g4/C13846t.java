package p345g4;

import androidx.media3.common.C1072a;

/* JADX INFO: renamed from: g4.t */
/* JADX INFO: loaded from: classes.dex */
public final class C13846t {

    /* JADX INFO: renamed from: a */
    public final int f76985a;

    /* JADX INFO: renamed from: b */
    public final int f76986b;

    /* JADX INFO: renamed from: c */
    public final long f76987c;

    /* JADX INFO: renamed from: d */
    public final long f76988d;

    /* JADX INFO: renamed from: e */
    public final long f76989e;

    /* JADX INFO: renamed from: f */
    public final long f76990f;

    /* JADX INFO: renamed from: g */
    public final C1072a f76991g;

    /* JADX INFO: renamed from: h */
    public final int f76992h;

    /* JADX INFO: renamed from: i */
    public final long[] f76993i;

    /* JADX INFO: renamed from: j */
    public final long[] f76994j;

    /* JADX INFO: renamed from: k */
    public final int f76995k;

    /* JADX INFO: renamed from: l */
    public final C13847u[] f76996l;

    public C13846t(int i10, int i11, long j10, long j11, long j12, long j13, C1072a c1072a, int i12, C13847u[] c13847uArr, int i13, long[] jArr, long[] jArr2) {
        this.f76985a = i10;
        this.f76986b = i11;
        this.f76987c = j10;
        this.f76988d = j11;
        this.f76989e = j12;
        this.f76990f = j13;
        this.f76991g = c1072a;
        this.f76992h = i12;
        this.f76996l = c13847uArr;
        this.f76995k = i13;
        this.f76993i = jArr;
        this.f76994j = jArr2;
    }

    /* JADX INFO: renamed from: a */
    public C13846t m73532a(C1072a c1072a) {
        return new C13846t(this.f76985a, this.f76986b, this.f76987c, this.f76988d, this.f76989e, this.f76990f, c1072a, this.f76992h, this.f76996l, this.f76995k, this.f76993i, this.f76994j);
    }

    /* JADX INFO: renamed from: b */
    public C13847u m73533b(int i10) {
        C13847u[] c13847uArr = this.f76996l;
        if (c13847uArr == null) {
            return null;
        }
        return c13847uArr[i10];
    }
}
