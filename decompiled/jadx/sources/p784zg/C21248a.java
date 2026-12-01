package p784zg;

import com.android.mltcode.paycertification.utils.Constant;
import p614rp.C18246q0;

/* JADX INFO: renamed from: zg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C21248a {

    /* JADX INFO: renamed from: h */
    public static final C21248a f102986h = new C21248a(Constant.RESULT_CODE_4201, 4096, 1);

    /* JADX INFO: renamed from: i */
    public static final C21248a f102987i = new C21248a(1033, 1024, 1);

    /* JADX INFO: renamed from: j */
    public static final C21248a f102988j;

    /* JADX INFO: renamed from: k */
    public static final C21248a f102989k;

    /* JADX INFO: renamed from: l */
    public static final C21248a f102990l;

    /* JADX INFO: renamed from: m */
    public static final C21248a f102991m;

    /* JADX INFO: renamed from: n */
    public static final C21248a f102992n;

    /* JADX INFO: renamed from: o */
    public static final C21248a f102993o;

    /* JADX INFO: renamed from: a */
    public final int[] f102994a;

    /* JADX INFO: renamed from: b */
    public final int[] f102995b;

    /* JADX INFO: renamed from: c */
    public final C21249b f102996c;

    /* JADX INFO: renamed from: d */
    public final C21249b f102997d;

    /* JADX INFO: renamed from: e */
    public final int f102998e;

    /* JADX INFO: renamed from: f */
    public final int f102999f;

    /* JADX INFO: renamed from: g */
    public final int f103000g;

    static {
        C21248a c21248a = new C21248a(67, 64, 1);
        f102988j = c21248a;
        f102989k = new C21248a(19, 16, 1);
        f102990l = new C21248a(285, 256, 0);
        C21248a c21248a2 = new C21248a(301, 256, 1);
        f102991m = c21248a2;
        f102992n = c21248a2;
        f102993o = c21248a;
    }

    public C21248a(int i10, int i11, int i12) {
        this.f102999f = i10;
        this.f102998e = i11;
        this.f103000g = i12;
        this.f102994a = new int[i11];
        this.f102995b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f102994a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f102995b[this.f102994a[i15]] = i15;
        }
        this.f102996c = new C21249b(this, new int[]{0});
        this.f102997d = new C21249b(this, new int[]{1});
    }

    /* JADX INFO: renamed from: a */
    public static int m99067a(int i10, int i11) {
        return i10 ^ i11;
    }

    /* JADX INFO: renamed from: b */
    public C21249b m99068b(int i10, int i11) {
        if (i10 < 0) {
            C18246q0.m88765a();
            return null;
        }
        if (i11 == 0) {
            return this.f102996c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new C21249b(this, iArr);
    }

    /* JADX INFO: renamed from: c */
    public int m99069c(int i10) {
        return this.f102994a[i10];
    }

    /* JADX INFO: renamed from: d */
    public int m99070d() {
        return this.f103000g;
    }

    /* JADX INFO: renamed from: e */
    public C21249b m99071e() {
        return this.f102997d;
    }

    /* JADX INFO: renamed from: f */
    public int m99072f() {
        return this.f102998e;
    }

    /* JADX INFO: renamed from: g */
    public C21249b m99073g() {
        return this.f102996c;
    }

    /* JADX INFO: renamed from: h */
    public int m99074h(int i10) {
        if (i10 != 0) {
            return this.f102994a[(this.f102998e - this.f102995b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: renamed from: i */
    public int m99075i(int i10) {
        if (i10 != 0) {
            return this.f102995b[i10];
        }
        C18246q0.m88765a();
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public int m99076j(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f102994a;
        int[] iArr2 = this.f102995b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f102998e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f102999f) + ',' + this.f102998e + ')';
    }
}
