package p342g1;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0721a;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p039c1.AbstractC2085b;
import p039c1.AbstractC2093j;

/* JADX INFO: renamed from: g1.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13810d extends AbstractC2093j {

    /* JADX INFO: renamed from: g1.d$a */
    public static class a extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setAlpha(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$b */
    public static class b extends AbstractC13810d {

        /* JADX INFO: renamed from: f */
        public String f76766f;

        /* JADX INFO: renamed from: g */
        public SparseArray<C0721a> f76767g;

        /* JADX INFO: renamed from: h */
        public float[] f76768h;

        public b(String str, SparseArray<C0721a> sparseArray) {
            this.f76766f = str.split(SystemInfoUtil.COMMA)[1];
            this.f76767g = sparseArray;
        }

        @Override // p039c1.AbstractC2093j
        /* JADX INFO: renamed from: b */
        public void mo9008b(int i10, float f10) {
            throw new RuntimeException("call of custom attribute setPoint");
        }

        @Override // p039c1.AbstractC2093j
        /* JADX INFO: renamed from: d */
        public void mo9010d(int i10) {
            int size = this.f76767g.size();
            int iM3546h = this.f76767g.valueAt(0).m3546h();
            double[] dArr = new double[size];
            this.f76768h = new float[iM3546h];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iM3546h);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = this.f76767g.keyAt(i11);
                C0721a c0721aValueAt = this.f76767g.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                c0721aValueAt.m3544f(this.f76768h);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.f76768h;
                    if (i12 < fArr.length) {
                        dArr2[i11][i12] = fArr[i12];
                        i12++;
                    }
                }
            }
            this.f9640a = AbstractC2085b.m8974a(i10, dArr, dArr2);
        }

        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            this.f9640a.mo8960e(f10, this.f76768h);
            C13807a.m73272b(this.f76767g.valueAt(0), view, this.f76768h);
        }

        /* JADX INFO: renamed from: h */
        public void m73282h(int i10, C0721a c0721a) {
            this.f76767g.append(i10, c0721a);
        }
    }

    /* JADX INFO: renamed from: g1.d$c */
    public static class c extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setElevation(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$d */
    public static class d extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
        }

        /* JADX INFO: renamed from: h */
        public void m73283h(View view, float f10, double d10, double d11) {
            view.setRotation(m9007a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }
    }

    /* JADX INFO: renamed from: g1.d$e */
    public static class e extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setPivotX(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$f */
    public static class f extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setPivotY(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$g */
    public static class g extends AbstractC13810d {

        /* JADX INFO: renamed from: f */
        public boolean f76769f = false;

        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m9007a(f10));
                return;
            }
            if (this.f76769f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f76769f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m9007a(f10)));
                } catch (IllegalAccessException e10) {
                    Log.e("ViewSpline", "unable to setProgress", e10);
                } catch (InvocationTargetException e11) {
                    Log.e("ViewSpline", "unable to setProgress", e11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g1.d$h */
    public static class h extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setRotation(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$i */
    public static class i extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setRotationX(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$j */
    public static class j extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setRotationY(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$k */
    public static class k extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setScaleX(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$l */
    public static class l extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setScaleY(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$m */
    public static class m extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setTranslationX(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$n */
    public static class n extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setTranslationY(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.d$o */
    public static class o extends AbstractC13810d {
        @Override // p342g1.AbstractC13810d
        /* JADX INFO: renamed from: g */
        public void mo73281g(View view, float f10) {
            view.setTranslationZ(m9007a(f10));
        }
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC13810d m73279e(String str, SparseArray<C0721a> sparseArray) {
        return new b(str, sparseArray);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC13810d m73280f(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return new i();
            case "rotationY":
                return new j();
            case "translationX":
                return new m();
            case "translationY":
                return new n();
            case "translationZ":
                return new o();
            case "progress":
                return new g();
            case "scaleX":
                return new k();
            case "scaleY":
                return new l();
            case "waveVariesBy":
                return new a();
            case "transformPivotX":
                return new e();
            case "transformPivotY":
                return new f();
            case "rotation":
                return new h();
            case "elevation":
                return new c();
            case "transitionPathRotate":
                return new d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo73281g(View view, float f10);
}
