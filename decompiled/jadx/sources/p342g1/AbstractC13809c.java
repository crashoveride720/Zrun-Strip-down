package p342g1;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0721a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p039c1.AbstractC2088e;

/* JADX INFO: renamed from: g1.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13809c extends AbstractC2088e {

    /* JADX INFO: renamed from: g1.c$a */
    public static class a extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setAlpha(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.c$b */
    public static class b extends AbstractC13809c {

        /* JADX INFO: renamed from: h */
        public float[] f76763h = new float[1];

        /* JADX INFO: renamed from: i */
        public C0721a f76764i;

        @Override // p039c1.AbstractC2088e
        /* JADX INFO: renamed from: b */
        public void mo8984b(Object obj) {
            this.f76764i = (C0721a) obj;
        }

        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            this.f76763h[0] = m8983a(f10);
            C13807a.m73272b(this.f76764i, view, this.f76763h);
        }
    }

    /* JADX INFO: renamed from: g1.c$c */
    public static class c extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setElevation(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.c$d */
    public static class d extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
        }

        /* JADX INFO: renamed from: j */
        public void m73278j(View view, float f10, double d10, double d11) {
            view.setRotation(m8983a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }
    }

    /* JADX INFO: renamed from: g1.c$e */
    public static class e extends AbstractC13809c {

        /* JADX INFO: renamed from: h */
        public boolean f76765h = false;

        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m8983a(f10));
                return;
            }
            if (this.f76765h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f76765h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m8983a(f10)));
                } catch (IllegalAccessException e10) {
                    Log.e("ViewOscillator", "unable to setProgress", e10);
                } catch (InvocationTargetException e11) {
                    Log.e("ViewOscillator", "unable to setProgress", e11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g1.c$f */
    public static class f extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setRotation(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.c$g */
    public static class g extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setRotationX(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.c$h */
    public static class h extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setRotationY(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.c$i */
    public static class i extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setScaleX(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.c$j */
    public static class j extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setScaleY(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.c$k */
    public static class k extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setTranslationX(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.c$l */
    public static class l extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setTranslationY(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: g1.c$m */
    public static class m extends AbstractC13809c {
        @Override // p342g1.AbstractC13809c
        /* JADX INFO: renamed from: i */
        public void mo73277i(View view, float f10) {
            view.setTranslationZ(m8983a(f10));
        }
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC13809c m73276h(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
        switch (str) {
            case "rotationX":
                return new g();
            case "rotationY":
                return new h();
            case "translationX":
                return new k();
            case "translationY":
                return new l();
            case "translationZ":
                return new m();
            case "progress":
                return new e();
            case "scaleX":
                return new i();
            case "scaleY":
                return new j();
            case "waveVariesBy":
                return new a();
            case "rotation":
                return new f();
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

    /* JADX INFO: renamed from: i */
    public abstract void mo73277i(View view, float f10);
}
