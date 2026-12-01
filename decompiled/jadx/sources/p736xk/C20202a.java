package p736xk;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: xk.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C20202a {

    /* JADX INFO: renamed from: j */
    public static final a f99947j = new a(null);

    /* JADX INFO: renamed from: a */
    public final int f99948a;

    /* JADX INFO: renamed from: b */
    public final int f99949b;

    /* JADX INFO: renamed from: c */
    public final int f99950c;

    /* JADX INFO: renamed from: d */
    public final int f99951d;

    /* JADX INFO: renamed from: e */
    public final int f99952e;

    /* JADX INFO: renamed from: f */
    public final int f99953f;

    /* JADX INFO: renamed from: g */
    public final Integer f99954g;

    /* JADX INFO: renamed from: h */
    public final Integer f99955h;

    /* JADX INFO: renamed from: i */
    public final Float f99956i;

    public /* synthetic */ C20202a(int i10, int i11, int i12, int i13, int i14, int i15, Integer num, Integer num2, Float f10, int i16, C15509j c15509j) {
        this(i10, i11, (i16 & 4) != 0 ? 0 : i12, (i16 & 8) != 0 ? 0 : i13, (i16 & 16) != 0 ? i10 : i14, (i16 & 32) != 0 ? i11 : i15, (i16 & 64) != 0 ? null : num, (i16 & 128) != 0 ? null : num2, (i16 & 256) != 0 ? null : f10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C20202a m95527b(C20202a c20202a, int i10, int i11, int i12, int i13, int i14, int i15, Integer num, Integer num2, Float f10, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i10 = c20202a.f99948a;
        }
        if ((i16 & 2) != 0) {
            i11 = c20202a.f99949b;
        }
        if ((i16 & 4) != 0) {
            i12 = c20202a.f99950c;
        }
        if ((i16 & 8) != 0) {
            i13 = c20202a.f99951d;
        }
        if ((i16 & 16) != 0) {
            i14 = c20202a.f99952e;
        }
        if ((i16 & 32) != 0) {
            i15 = c20202a.f99953f;
        }
        if ((i16 & 64) != 0) {
            num = c20202a.f99954g;
        }
        if ((i16 & 128) != 0) {
            num2 = c20202a.f99955h;
        }
        if ((i16 & 256) != 0) {
            f10 = c20202a.f99956i;
        }
        Integer num3 = num2;
        Float f11 = f10;
        int i17 = i15;
        Integer num4 = num;
        int i18 = i14;
        int i19 = i12;
        return c20202a.m95528a(i10, i11, i19, i13, i18, i17, num4, num3, f11);
    }

    /* JADX INFO: renamed from: a */
    public final C20202a m95528a(int i10, int i11, int i12, int i13, int i14, int i15, Integer num, Integer num2, Float f10) {
        return new C20202a(i10, i11, i12, i13, i14, i15, num, num2, f10);
    }

    /* JADX INFO: renamed from: c */
    public final int m95529c() {
        return this.f99953f;
    }

    /* JADX INFO: renamed from: d */
    public final int m95530d() {
        return this.f99952e;
    }

    /* JADX INFO: renamed from: e */
    public final int m95531e() {
        return this.f99950c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20202a)) {
            return false;
        }
        C20202a c20202a = (C20202a) obj;
        return this.f99948a == c20202a.f99948a && this.f99949b == c20202a.f99949b && this.f99950c == c20202a.f99950c && this.f99951d == c20202a.f99951d && this.f99952e == c20202a.f99952e && this.f99953f == c20202a.f99953f && C15526s.m79938b(this.f99954g, c20202a.f99954g) && C15526s.m79938b(this.f99955h, c20202a.f99955h) && C15526s.m79938b(this.f99956i, c20202a.f99956i);
    }

    /* JADX INFO: renamed from: f */
    public final int m95532f() {
        return this.f99951d;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m95533g() {
        int i10;
        int i11 = this.f99950c;
        if (i11 >= 0 && (i10 = this.f99951d) >= 0) {
            int i12 = this.f99952e;
            if (i11 + i12 > this.f99948a) {
                return false;
            }
            int i13 = this.f99953f;
            if (i10 + i13 <= this.f99949b && i12 >= 100 && i13 >= 100) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final C20202a m95534h() {
        return m95527b(this, 0, 0, 0, 0, this.f99948a, this.f99949b, null, null, null, 451, null);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.f99948a) * 31) + Integer.hashCode(this.f99949b)) * 31) + Integer.hashCode(this.f99950c)) * 31) + Integer.hashCode(this.f99951d)) * 31) + Integer.hashCode(this.f99952e)) * 31) + Integer.hashCode(this.f99953f)) * 31;
        Integer num = this.f99954g;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f99955h;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f10 = this.f99956i;
        return iHashCode3 + (f10 != null ? f10.hashCode() : 0);
    }

    public String toString() {
        return "CropParam(originWidth=" + this.f99948a + ", originHeight=" + this.f99949b + ", cropX=" + this.f99950c + ", cropY=" + this.f99951d + ", cropWidth=" + this.f99952e + ", cropHeight=" + this.f99953f + ", outputWidth=" + this.f99954g + ", outputHeight=" + this.f99955h + ", aspectRatio=" + this.f99956i + ")";
    }

    /* JADX INFO: renamed from: xk.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public C20202a(int i10, int i11, int i12, int i13, int i14, int i15, Integer num, Integer num2, Float f10) {
        this.f99948a = i10;
        this.f99949b = i11;
        this.f99950c = i12;
        this.f99951d = i13;
        this.f99952e = i14;
        this.f99953f = i15;
        this.f99954g = num;
        this.f99955h = num2;
        this.f99956i = f10;
    }
}
