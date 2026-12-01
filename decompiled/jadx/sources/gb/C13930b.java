package gb;

import android.animation.TimeInterpolator;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: gb.b */
/* JADX INFO: loaded from: classes3.dex */
public class C13930b {

    /* JADX INFO: renamed from: a */
    public static final c0 f77245a = new k();

    /* JADX INFO: renamed from: b */
    public static final c0 f77246b = new u();

    /* JADX INFO: renamed from: c */
    public static final c0 f77247c = new v();

    /* JADX INFO: renamed from: d */
    public static final c0 f77248d = new w();

    /* JADX INFO: renamed from: e */
    public static final c0 f77249e = new x();

    /* JADX INFO: renamed from: f */
    public static final c0 f77250f = new y();

    /* JADX INFO: renamed from: g */
    public static final c0 f77251g = new z();

    /* JADX INFO: renamed from: h */
    public static final c0 f77252h = new a0();

    /* JADX INFO: renamed from: i */
    public static final c0 f77253i = new b0();

    /* JADX INFO: renamed from: j */
    public static final c0 f77254j = new a();

    /* JADX INFO: renamed from: k */
    public static final c0 f77255k = new b();

    /* JADX INFO: renamed from: l */
    public static final c0 f77256l = new c();

    /* JADX INFO: renamed from: m */
    public static final c0 f77257m = new d();

    /* JADX INFO: renamed from: n */
    public static final c0 f77258n = new e();

    /* JADX INFO: renamed from: o */
    public static final c0 f77259o = new f();

    /* JADX INFO: renamed from: p */
    public static final c0 f77260p = new g();

    /* JADX INFO: renamed from: q */
    public static final c0 f77261q = new h();

    /* JADX INFO: renamed from: r */
    public static final c0 f77262r = new i();

    /* JADX INFO: renamed from: s */
    public static final c0 f77263s = new j();

    /* JADX INFO: renamed from: t */
    public static final c0 f77264t = new l();

    /* JADX INFO: renamed from: u */
    public static final c0 f77265u = new m();

    /* JADX INFO: renamed from: v */
    public static final c0 f77266v = new n();

    /* JADX INFO: renamed from: w */
    public static final c0 f77267w = new o();

    /* JADX INFO: renamed from: x */
    public static final c0 f77268x = new p();

    /* JADX INFO: renamed from: y */
    public static final c0 f77269y = new q();

    /* JADX INFO: renamed from: z */
    public static final c0 f77270z = new r();

    /* JADX INFO: renamed from: A */
    public static final c0 f77243A = new s();

    /* JADX INFO: renamed from: B */
    public static final c0 f77244B = new t();

    /* JADX INFO: renamed from: gb.b$a */
    public static class a implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float fPow;
            float f11;
            float f12 = f10 * 2.0f;
            if (f12 < 1.0f) {
                fPow = (float) Math.pow(f12, 4.0d);
                f11 = 0.5f;
            } else {
                fPow = ((float) Math.pow(f12 - 2.0f, 4.0d)) - 2.0f;
                f11 = -0.5f;
            }
            return fPow * f11;
        }
    }

    /* JADX INFO: renamed from: gb.b$a0 */
    public static class a0 implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) Math.pow(f10, 4.0d);
        }
    }

    /* JADX INFO: renamed from: gb.b$b */
    public static class b implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (-((float) Math.cos(((double) f10) * 1.5707963267948966d))) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: gb.b$b0 */
    public static class b0 implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return -(((float) Math.pow(f10 - 1.0f, 4.0d)) - 1.0f);
        }
    }

    /* JADX INFO: renamed from: gb.b$c */
    public static class c implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) Math.sin(((double) f10) * 1.5707963267948966d);
        }
    }

    /* JADX INFO: renamed from: gb.b$c0 */
    public interface c0 extends TimeInterpolator {
        @Override // android.animation.TimeInterpolator
        float getInterpolation(float f10);
    }

    /* JADX INFO: renamed from: gb.b$d */
    public static class d implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (((float) Math.cos(((double) f10) * 3.141592653589793d)) - 1.0f) * (-0.5f);
        }
    }

    /* JADX INFO: renamed from: gb.b$e */
    public static class e implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return f10 == LlmConfig.TEMPERATURE_MIN ? LlmConfig.TEMPERATURE_MIN : (float) Math.pow(2.0d, (f10 - 1.0f) * 10.0f);
        }
    }

    /* JADX INFO: renamed from: gb.b$f */
    public static class f implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            if (f10 == 1.0f) {
                return 1.0f;
            }
            return -((float) Math.pow(2.0d, (f10 + 1.0f) * (-10.0f)));
        }
    }

    /* JADX INFO: renamed from: gb.b$g */
    public static class g implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            if (f10 == LlmConfig.TEMPERATURE_MIN) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            if (f10 == 1.0f) {
                return 1.0f;
            }
            float f11 = f10 * 2.0f;
            return (f11 < 1.0f ? (float) Math.pow(2.0d, (f11 - 1.0f) * 10.0f) : (-((float) Math.pow(2.0d, (f11 - 1.0f) * (-10.0f)))) + 2.0f) * 0.5f;
        }
    }

    /* JADX INFO: renamed from: gb.b$h */
    public static class h implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return -(((float) Math.sqrt(1.0f - (f10 * f10))) - 1.0f);
        }
    }

    /* JADX INFO: renamed from: gb.b$i */
    public static class i implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (float) Math.sqrt(1.0f - (f11 * f11));
        }
    }

    /* JADX INFO: renamed from: gb.b$j */
    public static class j implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float fSqrt;
            float f11;
            float f12 = f10 * 2.0f;
            if (f12 < 1.0f) {
                fSqrt = ((float) Math.sqrt(1.0f - (f12 * f12))) - 1.0f;
                f11 = -0.5f;
            } else {
                float f13 = f12 - 2.0f;
                fSqrt = ((float) Math.sqrt(1.0f - (f13 * f13))) + 1.0f;
                f11 = 0.5f;
            }
            return fSqrt * f11;
        }
    }

    /* JADX INFO: renamed from: gb.b$k */
    public static class k implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return f10;
        }
    }

    /* JADX INFO: renamed from: gb.b$l */
    public static class l implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            if (f10 == LlmConfig.TEMPERATURE_MIN) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            if (f10 == 1.0f) {
                return 1.0f;
            }
            float f11 = f10 - 1.0f;
            return -(((float) Math.pow(2.0d, 10.0f * f11)) * ((float) Math.sin(((f11 - (0.047746483f * ((float) Math.asin(1.0d)))) * 6.2831855f) / 0.3f)));
        }
    }

    /* JADX INFO: renamed from: gb.b$m */
    public static class m implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            if (f10 == LlmConfig.TEMPERATURE_MIN) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            if (f10 == 1.0f) {
                return 1.0f;
            }
            return (((float) Math.pow(2.0d, (-10.0f) * f10)) * ((float) Math.sin(((f10 - (0.047746483f * ((float) Math.asin(1.0d)))) * 6.2831855f) / 0.3f))) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: gb.b$n */
    public static class n implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            if (f10 == LlmConfig.TEMPERATURE_MIN) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            float f11 = f10 * 2.0f;
            if (f11 == 2.0f) {
                return 1.0f;
            }
            float fAsin = ((float) Math.asin(1.0d)) * 0.07161972f;
            if (f11 < 1.0f) {
                float f12 = f11 - 1.0f;
                return ((float) Math.pow(2.0d, 10.0f * f12)) * ((float) Math.sin(((f12 * 1.0f) - fAsin) * 6.2831855f * 2.2222223f)) * (-0.5f);
            }
            float f13 = f11 - 1.0f;
            return (((float) Math.pow(2.0d, (-10.0f) * f13)) * 0.5f * ((float) Math.sin(((f13 * 1.0f) - fAsin) * 6.2831855f * 2.2222223f))) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: gb.b$o */
    public static class o implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return f10 * f10 * ((f10 * 2.70158f) - 1.70158f);
        }
    }

    /* JADX INFO: renamed from: gb.b$p */
    public static class p implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * ((f11 * 2.70158f) + 1.70158f)) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: gb.b$q */
    public static class q implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 * 2.0f;
            if (f11 < 1.0f) {
                return f11 * f11 * ((3.5949094f * f11) - 2.5949094f) * 0.5f;
            }
            float f12 = f11 - 2.0f;
            return ((f12 * f12 * ((3.5949094f * f12) + 2.5949094f)) + 2.0f) * 0.5f;
        }
    }

    /* JADX INFO: renamed from: gb.b$r */
    public static class r implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return 1.0f - C13930b.f77243A.getInterpolation(1.0f - f10);
        }
    }

    /* JADX INFO: renamed from: gb.b$s */
    public static class s implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            if (f10 < 0.36363637f) {
                return 7.5625f * f10 * f10;
            }
            if (f10 < 0.72727275f) {
                float f11 = f10 - 0.54545456f;
                return (7.5625f * f11 * f11) + 0.75f;
            }
            if (f10 < 0.90909094f) {
                float f12 = f10 - 0.8181818f;
                return (7.5625f * f12 * f12) + 0.9375f;
            }
            float f13 = f10 - 0.95454544f;
            return (7.5625f * f13 * f13) + 0.984375f;
        }
    }

    /* JADX INFO: renamed from: gb.b$t */
    public static class t implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return f10 < 0.5f ? C13930b.f77270z.getInterpolation(f10 * 2.0f) * 0.5f : (C13930b.f77243A.getInterpolation((f10 * 2.0f) - 1.0f) * 0.5f) + 0.5f;
        }
    }

    /* JADX INFO: renamed from: gb.b$u */
    public static class u implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return f10 * f10;
        }
    }

    /* JADX INFO: renamed from: gb.b$v */
    public static class v implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (-f10) * (f10 - 2.0f);
        }
    }

    /* JADX INFO: renamed from: gb.b$w */
    public static class w implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 * 2.0f;
            if (f11 < 1.0f) {
                return 0.5f * f11 * f11;
            }
            float f12 = f11 - 1.0f;
            return ((f12 * (f12 - 2.0f)) - 1.0f) * (-0.5f);
        }
    }

    /* JADX INFO: renamed from: gb.b$x */
    public static class x implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) Math.pow(f10, 3.0d);
        }
    }

    /* JADX INFO: renamed from: gb.b$y */
    public static class y implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return ((float) Math.pow(f10 - 1.0f, 3.0d)) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: gb.b$z */
    public static class z implements c0 {
        @Override // gb.C13930b.c0, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 * 2.0f;
            return (f11 < 1.0f ? (float) Math.pow(f11, 3.0d) : ((float) Math.pow(f11 - 2.0f, 3.0d)) + 2.0f) * 0.5f;
        }
    }
}
