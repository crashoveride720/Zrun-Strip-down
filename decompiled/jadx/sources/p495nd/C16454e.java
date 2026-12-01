package p495nd;

import com.zijun.voicelib.llm.LlmConfig;
import p456ld.C15678a;

/* JADX INFO: renamed from: nd.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C16454e {

    /* JADX INFO: renamed from: a */
    public final a f85867a;

    /* JADX INFO: renamed from: b */
    public final a f85868b;

    /* JADX INFO: renamed from: c */
    public final int f85869c;

    /* JADX INFO: renamed from: d */
    public final boolean f85870d;

    /* JADX INFO: renamed from: nd.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final b[] f85871a;

        public a(b... bVarArr) {
            this.f85871a = bVarArr;
        }

        /* JADX INFO: renamed from: a */
        public b m82728a(int i10) {
            return this.f85871a[i10];
        }

        /* JADX INFO: renamed from: b */
        public int m82729b() {
            return this.f85871a.length;
        }
    }

    /* JADX INFO: renamed from: nd.e$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f85872a;

        /* JADX INFO: renamed from: b */
        public final int f85873b;

        /* JADX INFO: renamed from: c */
        public final float[] f85874c;

        /* JADX INFO: renamed from: d */
        public final float[] f85875d;

        public b(int i10, float[] fArr, float[] fArr2, int i11) {
            this.f85872a = i10;
            C15678a.m80389a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f85874c = fArr;
            this.f85875d = fArr2;
            this.f85873b = i11;
        }

        /* JADX INFO: renamed from: a */
        public int m82730a() {
            return this.f85874c.length / 3;
        }
    }

    public C16454e(a aVar, a aVar2, int i10) {
        this.f85867a = aVar;
        this.f85868b = aVar2;
        this.f85869c = i10;
        this.f85870d = aVar == aVar2;
    }

    /* JADX INFO: renamed from: a */
    public static C16454e m82726a(float f10, int i10, int i11, float f11, float f12, int i12) {
        int i13;
        int i14 = i10;
        C15678a.m80389a(f10 > LlmConfig.TEMPERATURE_MIN);
        C15678a.m80389a(i14 >= 1);
        C15678a.m80389a(i11 >= 1);
        C15678a.m80389a(f11 > LlmConfig.TEMPERATURE_MIN && f11 <= 180.0f);
        C15678a.m80389a(f12 > LlmConfig.TEMPERATURE_MIN && f12 <= 360.0f);
        float radians = (float) Math.toRadians(f11);
        float radians2 = (float) Math.toRadians(f12);
        float f13 = radians / i14;
        float f14 = radians2 / i11;
        int i15 = i11 + 1;
        int i16 = ((i15 * 2) + 2) * i14;
        float[] fArr = new float[i16 * 3];
        float[] fArr2 = new float[i16 * 2];
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < i14) {
            float f15 = radians / 2.0f;
            float f16 = (i17 * f13) - f15;
            int i20 = i17 + 1;
            float f17 = (i20 * f13) - f15;
            int i21 = 0;
            while (i21 < i15) {
                float f18 = radians;
                float f19 = radians2;
                int i22 = 0;
                int i23 = 2;
                while (i22 < i23) {
                    float f20 = f13;
                    float f21 = i21 * f14;
                    float f22 = f14;
                    float f23 = f16;
                    double d10 = f10;
                    double d11 = (f21 + 3.1415927f) - (f19 / 2.0f);
                    double d12 = i22 == 0 ? f16 : f17;
                    fArr[i18] = -((float) (Math.cos(d12) * Math.sin(d11) * d10));
                    fArr[i18 + 1] = (float) (d10 * Math.sin(d12));
                    int i24 = i18 + 3;
                    fArr[i18 + 2] = (float) (d10 * Math.cos(d11) * Math.cos(d12));
                    fArr2[i19] = f21 / f19;
                    int i25 = i19 + 2;
                    fArr2[i19 + 1] = ((i17 + i22) * f20) / f18;
                    if ((i21 == 0 && i22 == 0) || (i21 == i11 && i22 == 1)) {
                        System.arraycopy(fArr, i18, fArr, i24, 3);
                        i18 += 6;
                        i13 = 2;
                        System.arraycopy(fArr2, i19, fArr2, i25, 2);
                        i19 += 4;
                    } else {
                        i13 = 2;
                        i18 = i24;
                        i19 = i25;
                    }
                    i22++;
                    i23 = i13;
                    f13 = f20;
                    f14 = f22;
                    f16 = f23;
                }
                i21++;
                radians2 = f19;
                radians = f18;
                f13 = f13;
            }
            i14 = i10;
            i17 = i20;
        }
        return new C16454e(new a(new b(0, fArr, fArr2, 1)), i12);
    }

    /* JADX INFO: renamed from: b */
    public static C16454e m82727b(int i10) {
        return m82726a(50.0f, 36, 72, 180.0f, 360.0f, i10);
    }

    public C16454e(a aVar, int i10) {
        this(aVar, aVar, i10);
    }
}
