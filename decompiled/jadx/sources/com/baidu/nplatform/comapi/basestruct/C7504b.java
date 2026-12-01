package com.baidu.nplatform.comapi.basestruct;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.basestruct.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7504b {

    /* JADX INFO: renamed from: a */
    public float f36056a = -1.0f;

    /* JADX INFO: renamed from: b */
    public float f36057b = -1.0f;

    /* JADX INFO: renamed from: c */
    public int f36058c = -1;

    /* JADX INFO: renamed from: d */
    public double f36059d = -1.0d;

    /* JADX INFO: renamed from: e */
    public double f36060e = -1.0d;

    /* JADX INFO: renamed from: f */
    public double f36061f = 0.0d;

    /* JADX INFO: renamed from: i */
    public long f36064i = 0;

    /* JADX INFO: renamed from: j */
    public long f36065j = 0;

    /* JADX INFO: renamed from: g */
    public b f36062g = new b();

    /* JADX INFO: renamed from: h */
    public a f36063h = new a();

    /* JADX INFO: renamed from: k */
    public boolean f36066k = false;

    /* JADX INFO: renamed from: l */
    public String f36067l = "";

    /* JADX INFO: renamed from: o */
    public float f36070o = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: p */
    public float f36071p = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: m */
    public boolean f36068m = false;

    /* JADX INFO: renamed from: n */
    public float f36069n = -1.0f;

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.basestruct.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f36072a = 0;

        /* JADX INFO: renamed from: b */
        public long f36073b = 0;

        /* JADX INFO: renamed from: c */
        public long f36074c = 0;

        /* JADX INFO: renamed from: d */
        public long f36075d = 0;

        /* JADX INFO: renamed from: e */
        public C7505c f36076e = new C7505c(0.0d, 0.0d);

        /* JADX INFO: renamed from: f */
        public C7505c f36077f = new C7505c(0.0d, 0.0d);

        /* JADX INFO: renamed from: g */
        public C7505c f36078g = new C7505c(0.0d, 0.0d);

        /* JADX INFO: renamed from: h */
        public C7505c f36079h = new C7505c(0.0d, 0.0d);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f36075d == aVar.f36075d && this.f36072a == aVar.f36072a && this.f36073b == aVar.f36073b && this.f36074c == aVar.f36074c;
        }

        public int hashCode() {
            long j10 = this.f36075d;
            long j11 = this.f36072a;
            int i10 = (((((int) (j10 ^ (j10 >>> 32))) + 31) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f36073b;
            int i11 = (i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
            long j13 = this.f36074c;
            return i11 + ((int) ((j13 >>> 32) ^ j13));
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.basestruct.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f36080a = 0;

        /* JADX INFO: renamed from: b */
        public int f36081b = 0;

        /* JADX INFO: renamed from: c */
        public int f36082c = 0;

        /* JADX INFO: renamed from: d */
        public int f36083d = 0;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f36083d == bVar.f36083d && this.f36080a == bVar.f36080a && this.f36081b == bVar.f36081b && this.f36082c == bVar.f36082c;
        }

        public int hashCode() {
            return ((((((this.f36083d + 31) * 31) + this.f36080a) * 31) + this.f36081b) * 31) + this.f36082c;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        C7504b c7504b = (C7504b) obj;
        if (this.f36059d != c7504b.f36059d || this.f36060e != c7504b.f36060e || this.f36066k != c7504b.f36066k) {
            return false;
        }
        a aVar = this.f36063h;
        a aVar2 = c7504b.f36063h;
        if (aVar == null) {
            if (aVar2 != null) {
                return false;
            }
        } else if (!aVar.equals(aVar2)) {
            return false;
        }
        if (Float.floatToIntBits(this.f36056a) != Float.floatToIntBits(c7504b.f36056a) || this.f36058c != c7504b.f36058c || this.f36057b != c7504b.f36057b || this.f36065j != c7504b.f36065j || this.f36064i != c7504b.f36064i || this.f36070o != c7504b.f36070o || this.f36071p != c7504b.f36071p) {
            return false;
        }
        b bVar = this.f36062g;
        b bVar2 = c7504b.f36062g;
        if (bVar == null) {
            if (bVar2 != null) {
                return false;
            }
        } else if (!bVar.equals(bVar2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        double d10 = (((((((this.f36059d + 31.0d) * 31.0d) + this.f36060e) * 31.0d) + this.f36061f) * 31.0d) + (this.f36066k ? 1.0d : 0.0d)) * 31.0d;
        a aVar = this.f36063h;
        double dHashCode = (((((((d10 + ((double) (aVar == null ? 0 : aVar.hashCode()))) * 31.0d) + ((double) Float.floatToIntBits(this.f36056a))) * 31.0d) + ((double) this.f36058c)) * 31.0d) + ((double) Float.floatToIntBits(this.f36057b))) * 31.0d;
        b bVar = this.f36062g;
        return (int) (dHashCode + ((double) (bVar != null ? bVar.hashCode() : 0)));
    }

    public String toString() {
        return "MapStatus{level=" + this.f36056a + ", rotation=" + this.f36057b + ", overlooking=" + this.f36058c + ", centerPtX=" + this.f36059d + ", centerPtY=" + this.f36060e + ", centerPtZ=" + this.f36061f + ", winRound=" + this.f36062g + ", geoRound=" + this.f36063h + ", xOffset=" + this.f36064i + ", yOffset=" + this.f36065j + ", screenXOffset=" + this.f36070o + ", screenYOffset=" + this.f36071p + ", bfpp=" + this.f36066k + ", panoId='" + this.f36067l + ", fOverLooking=" + this.f36069n + ", useFloatOverLooking=" + this.f36068m + '}';
    }
}
