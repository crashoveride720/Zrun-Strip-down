package p720x4;

import com.jieli.jl_rcsp.constant.Command;

/* JADX INFO: renamed from: x4.g3 */
/* JADX INFO: loaded from: classes.dex */
public final class C19971g3 {

    /* JADX INFO: renamed from: l */
    public static final C19971g3 f99046l = new b().m94776a();

    /* JADX INFO: renamed from: a */
    public final int f99047a;

    /* JADX INFO: renamed from: b */
    public final int f99048b;

    /* JADX INFO: renamed from: c */
    public final int f99049c;

    /* JADX INFO: renamed from: d */
    public final int f99050d;

    /* JADX INFO: renamed from: e */
    public final float f99051e;

    /* JADX INFO: renamed from: f */
    public final int f99052f;

    /* JADX INFO: renamed from: g */
    public final int f99053g;

    /* JADX INFO: renamed from: h */
    public final long f99054h;

    /* JADX INFO: renamed from: i */
    public final int f99055i;

    /* JADX INFO: renamed from: j */
    public final int f99056j;

    /* JADX INFO: renamed from: k */
    public final int f99057k;

    public C19971g3(int i10, int i11, int i12, int i13, float f10, int i14, int i15, long j10, int i16, int i17, int i18) {
        this.f99047a = i10;
        this.f99048b = i11;
        this.f99049c = i12;
        this.f99050d = i13;
        this.f99051e = f10;
        this.f99052f = i14;
        this.f99053g = i15;
        this.f99054h = j10;
        this.f99055i = i16;
        this.f99056j = i17;
        this.f99057k = i18;
    }

    /* JADX INFO: renamed from: a */
    public b m94775a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19971g3)) {
            return false;
        }
        C19971g3 c19971g3 = (C19971g3) obj;
        return this.f99047a == c19971g3.f99047a && this.f99048b == c19971g3.f99048b && this.f99049c == c19971g3.f99049c && this.f99050d == c19971g3.f99050d && this.f99051e == c19971g3.f99051e && this.f99052f == c19971g3.f99052f && this.f99053g == c19971g3.f99053g && this.f99054h == c19971g3.f99054h && this.f99055i == c19971g3.f99055i && this.f99056j == c19971g3.f99056j && this.f99057k == c19971g3.f99057k;
    }

    public int hashCode() {
        int iFloatToIntBits = (((((((((((((Command.CMD_GET_DEVICE_CONFIG_INFO + this.f99047a) * 31) + this.f99048b) * 31) + this.f99049c) * 31) + this.f99050d) * 31) + Float.floatToIntBits(this.f99051e)) * 31) + this.f99052f) * 31) + this.f99053g) * 31;
        long j10 = this.f99054h;
        return ((((((iFloatToIntBits + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f99055i) * 31) + this.f99056j) * 31) + this.f99057k;
    }

    public String toString() {
        return "VideoEncoderSettings{bitrate=" + this.f99047a + ", bitrateMode=" + this.f99048b + ", profile=" + this.f99049c + ", level=" + this.f99050d + ", iFrameIntervalSeconds=" + this.f99051e + ", operatingRate=" + this.f99052f + ", priority=" + this.f99053g + ", repeatPreviousFrameIntervalUs=" + this.f99054h + ", maxBFrames=" + this.f99055i + ", numNonBidirectionalTemporalLayers=" + this.f99056j + ", numBidirectionalTemporalLayers=" + this.f99057k + '}';
    }

    /* JADX INFO: renamed from: x4.g3$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f99058a;

        /* JADX INFO: renamed from: b */
        public int f99059b;

        /* JADX INFO: renamed from: c */
        public int f99060c;

        /* JADX INFO: renamed from: d */
        public int f99061d;

        /* JADX INFO: renamed from: e */
        public float f99062e;

        /* JADX INFO: renamed from: f */
        public int f99063f;

        /* JADX INFO: renamed from: g */
        public int f99064g;

        /* JADX INFO: renamed from: h */
        public long f99065h;

        /* JADX INFO: renamed from: i */
        public int f99066i;

        /* JADX INFO: renamed from: j */
        public int f99067j;

        /* JADX INFO: renamed from: k */
        public int f99068k;

        public b(C19971g3 c19971g3) {
            this.f99058a = c19971g3.f99047a;
            this.f99059b = c19971g3.f99048b;
            this.f99060c = c19971g3.f99049c;
            this.f99061d = c19971g3.f99050d;
            this.f99062e = c19971g3.f99051e;
            this.f99063f = c19971g3.f99052f;
            this.f99064g = c19971g3.f99053g;
            this.f99065h = c19971g3.f99054h;
            this.f99066i = c19971g3.f99055i;
            this.f99067j = c19971g3.f99056j;
            this.f99068k = c19971g3.f99057k;
        }

        /* JADX INFO: renamed from: a */
        public C19971g3 m94776a() {
            return new C19971g3(this.f99058a, this.f99059b, this.f99060c, this.f99061d, this.f99062e, this.f99063f, this.f99064g, this.f99065h, this.f99066i, this.f99067j, this.f99068k);
        }

        /* JADX INFO: renamed from: b */
        public b m94777b(int i10) {
            this.f99058a = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m94778c(int i10, int i11) {
            this.f99060c = i10;
            this.f99061d = i11;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m94779d(int i10) {
            this.f99066i = i10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m94780e(int i10, int i11) {
            this.f99067j = i10;
            this.f99068k = i11;
            return this;
        }

        public b() {
            this.f99058a = -1;
            this.f99059b = 1;
            this.f99060c = -1;
            this.f99061d = -1;
            this.f99062e = 1.0f;
            this.f99063f = -1;
            this.f99064g = -1;
            this.f99065h = -1L;
            this.f99066i = -1;
            this.f99067j = -1;
            this.f99068k = -1;
        }
    }
}
