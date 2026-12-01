package mh;

import p614rp.C18246q0;

/* JADX INFO: renamed from: mh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C15991b {

    /* JADX INFO: renamed from: f */
    public static final C15991b f84676f = new C15991b(929, 3);

    /* JADX INFO: renamed from: a */
    public final int[] f84677a;

    /* JADX INFO: renamed from: b */
    public final int[] f84678b;

    /* JADX INFO: renamed from: c */
    public final C15992c f84679c;

    /* JADX INFO: renamed from: d */
    public final C15992c f84680d;

    /* JADX INFO: renamed from: e */
    public final int f84681e;

    public C15991b(int i10, int i11) {
        this.f84681e = i10;
        this.f84677a = new int[i10];
        this.f84678b = new int[i10];
        int i12 = 1;
        for (int i13 = 0; i13 < i10; i13++) {
            this.f84677a[i13] = i12;
            i12 = (i12 * i11) % i10;
        }
        for (int i14 = 0; i14 < i10 - 1; i14++) {
            this.f84678b[this.f84677a[i14]] = i14;
        }
        this.f84679c = new C15992c(this, new int[]{0});
        this.f84680d = new C15992c(this, new int[]{1});
    }

    /* JADX INFO: renamed from: a */
    public int m81632a(int i10, int i11) {
        return (i10 + i11) % this.f84681e;
    }

    /* JADX INFO: renamed from: b */
    public C15992c m81633b(int i10, int i11) {
        if (i10 < 0) {
            C18246q0.m88765a();
            return null;
        }
        if (i11 == 0) {
            return this.f84679c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new C15992c(this, iArr);
    }

    /* JADX INFO: renamed from: c */
    public int m81634c(int i10) {
        return this.f84677a[i10];
    }

    /* JADX INFO: renamed from: d */
    public C15992c m81635d() {
        return this.f84680d;
    }

    /* JADX INFO: renamed from: e */
    public int m81636e() {
        return this.f84681e;
    }

    /* JADX INFO: renamed from: f */
    public C15992c m81637f() {
        return this.f84679c;
    }

    /* JADX INFO: renamed from: g */
    public int m81638g(int i10) {
        if (i10 != 0) {
            return this.f84677a[(this.f84681e - this.f84678b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: renamed from: h */
    public int m81639h(int i10) {
        if (i10 != 0) {
            return this.f84678b[i10];
        }
        C18246q0.m88765a();
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public int m81640i(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f84677a;
        int[] iArr2 = this.f84678b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f84681e - 1)];
    }

    /* JADX INFO: renamed from: j */
    public int m81641j(int i10, int i11) {
        int i12 = this.f84681e;
        return ((i10 + i12) - i11) % i12;
    }
}
