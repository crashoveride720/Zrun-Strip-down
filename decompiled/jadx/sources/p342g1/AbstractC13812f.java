package p342g1;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0721a;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p039c1.AbstractC2085b;
import p039c1.AbstractC2098o;
import p039c1.C2087d;

/* JADX INFO: renamed from: g1.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13812f extends AbstractC2098o {

    /* JADX INFO: renamed from: g1.f$a */
    public static class a extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setAlpha(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$b */
    public static class b extends AbstractC13812f {

        /* JADX INFO: renamed from: l */
        public String f76775l;

        /* JADX INFO: renamed from: m */
        public SparseArray<C0721a> f76776m;

        /* JADX INFO: renamed from: n */
        public SparseArray<float[]> f76777n = new SparseArray<>();

        /* JADX INFO: renamed from: o */
        public float[] f76778o;

        public b(String str, SparseArray<C0721a> sparseArray) {
            this.f76775l = str.split(SystemInfoUtil.COMMA)[1];
            this.f76776m = sparseArray;
        }

        @Override // p039c1.AbstractC2098o
        /* JADX INFO: renamed from: b */
        public void mo9024b(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("Wrong call for custom attribute");
        }

        @Override // p039c1.AbstractC2098o
        /* JADX INFO: renamed from: e */
        public void mo9027e(int i10) {
            int size = this.f76776m.size();
            int iM3546h = this.f76776m.valueAt(0).m3546h();
            double[] dArr = new double[size];
            int i11 = iM3546h + 2;
            this.f76778o = new float[i11];
            this.f9680g = new float[iM3546h];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i11);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = this.f76776m.keyAt(i12);
                C0721a c0721aValueAt = this.f76776m.valueAt(i12);
                float[] fArrValueAt = this.f76777n.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                c0721aValueAt.m3544f(this.f76778o);
                int i13 = 0;
                while (true) {
                    float[] fArr = this.f76778o;
                    if (i13 < fArr.length) {
                        dArr2[i12][i13] = fArr[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iM3546h] = fArrValueAt[0];
                dArr3[iM3546h + 1] = fArrValueAt[1];
            }
            this.f9674a = AbstractC2085b.m8974a(i10, dArr, dArr2);
        }

        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            this.f9674a.mo8960e(f10, this.f76778o);
            float[] fArr = this.f76778o;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.f9682i;
            if (Float.isNaN(this.f9683j)) {
                float fM8981a = c2087d.m8981a(view, this.f76775l, 0);
                this.f9683j = fM8981a;
                if (Float.isNaN(fM8981a)) {
                    this.f9683j = LlmConfig.TEMPERATURE_MIN;
                }
            }
            float f13 = (float) ((((double) this.f9683j) + ((j11 * 1.0E-9d) * ((double) f11))) % 1.0d);
            this.f9683j = f13;
            this.f9682i = j10;
            float fM9023a = m9023a(f13);
            this.f9681h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f9680g;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f9681h;
                float f14 = this.f76778o[i10];
                this.f9681h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * fM9023a) + f12;
                i10++;
            }
            C13807a.m73272b(this.f76776m.valueAt(0), view, this.f9680g);
            if (f11 != LlmConfig.TEMPERATURE_MIN) {
                this.f9681h = true;
            }
            return this.f9681h;
        }

        /* JADX INFO: renamed from: j */
        public void m73290j(int i10, C0721a c0721a, float f10, int i11, float f11) {
            this.f76776m.append(i10, c0721a);
            this.f76777n.append(i10, new float[]{f10, f11});
            this.f9675b = Math.max(this.f9675b, i11);
        }
    }

    /* JADX INFO: renamed from: g1.f$c */
    public static class c extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setElevation(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$d */
    public static class d extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            return this.f9681h;
        }

        /* JADX INFO: renamed from: j */
        public boolean m73291j(View view, C2087d c2087d, float f10, long j10, double d10, double d11) {
            view.setRotation(m73288f(f10, j10, view, c2087d) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$e */
    public static class e extends AbstractC13812f {

        /* JADX INFO: renamed from: l */
        public boolean f76779l = false;

        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            e eVar;
            Method method;
            if (view instanceof MotionLayout) {
                eVar = this;
                ((MotionLayout) view).setProgress(m73288f(f10, j10, view, c2087d));
            } else {
                eVar = this;
                if (eVar.f76779l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    eVar.f76779l = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(eVar.m73288f(f10, j10, view, c2087d)));
                    } catch (IllegalAccessException e10) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e10);
                    } catch (InvocationTargetException e11) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e11);
                    }
                }
            }
            return eVar.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$f */
    public static class f extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setRotation(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$g */
    public static class g extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setRotationX(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$h */
    public static class h extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setRotationY(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$i */
    public static class i extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setScaleX(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$j */
    public static class j extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setScaleY(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$k */
    public static class k extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setTranslationX(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$l */
    public static class l extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setTranslationY(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g1.f$m */
    public static class m extends AbstractC13812f {
        @Override // p342g1.AbstractC13812f
        /* JADX INFO: renamed from: i */
        public boolean mo73289i(View view, float f10, long j10, C2087d c2087d) {
            view.setTranslationZ(m73288f(f10, j10, view, c2087d));
            return this.f9681h;
        }
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC13812f m73286g(String str, SparseArray<C0721a> sparseArray) {
        return new b(str, sparseArray);
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC13812f m73287h(String str, long j10) {
        AbstractC13812f gVar;
        str.getClass();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new k();
                break;
            case "translationY":
                gVar = new l();
                break;
            case "translationZ":
                gVar = new m();
                break;
            case "progress":
                gVar = new e();
                break;
            case "scaleX":
                gVar = new i();
                break;
            case "scaleY":
                gVar = new j();
                break;
            case "rotation":
                gVar = new f();
                break;
            case "elevation":
                gVar = new c();
                break;
            case "transitionPathRotate":
                gVar = new d();
                break;
            case "alpha":
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.m9025c(j10);
        return gVar;
    }

    /* JADX INFO: renamed from: f */
    public float m73288f(float f10, long j10, View view, C2087d c2087d) {
        this.f9674a.mo8960e(f10, this.f9680g);
        float[] fArr = this.f9680g;
        float f11 = fArr[1];
        if (f11 == LlmConfig.TEMPERATURE_MIN) {
            this.f9681h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f9683j)) {
            float fM8981a = c2087d.m8981a(view, this.f9679f, 0);
            this.f9683j = fM8981a;
            if (Float.isNaN(fM8981a)) {
                this.f9683j = LlmConfig.TEMPERATURE_MIN;
            }
        }
        float f12 = (float) ((((double) this.f9683j) + (((j10 - this.f9682i) * 1.0E-9d) * ((double) f11))) % 1.0d);
        this.f9683j = f12;
        c2087d.m8982b(view, this.f9679f, 0, f12);
        this.f9682i = j10;
        float f13 = this.f9680g[0];
        float fM9023a = (m9023a(this.f9683j) * f13) + this.f9680g[2];
        this.f9681h = (f13 == LlmConfig.TEMPERATURE_MIN && f11 == LlmConfig.TEMPERATURE_MIN) ? false : true;
        return fM9023a;
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo73289i(View view, float f10, long j10, C2087d c2087d);
}
