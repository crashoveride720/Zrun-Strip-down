package p621s5;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: renamed from: s5.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C18365a0 {

    /* JADX INFO: renamed from: a */
    public static final C18371d0 f93759a;

    /* JADX INFO: renamed from: b */
    public static final Property<View, Float> f93760b;

    /* JADX INFO: renamed from: c */
    public static final Property<View, Rect> f93761c;

    /* JADX INFO: renamed from: s5.a0$a */
    public class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C18365a0.m89151b(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            C18365a0.m89154e(view, f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: s5.a0$b */
    public class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f93759a = new C18389m0();
        } else {
            f93759a = new C18387l0();
        }
        f93760b = new a(Float.class, "translationAlpha");
        f93761c = new b(Rect.class, "clipBounds");
    }

    /* JADX INFO: renamed from: a */
    public static void m89150a(View view) {
        f93759a.m89190a(view);
    }

    /* JADX INFO: renamed from: b */
    public static float m89151b(View view) {
        return f93759a.mo89191b(view);
    }

    /* JADX INFO: renamed from: c */
    public static void m89152c(View view) {
        f93759a.m89192c(view);
    }

    /* JADX INFO: renamed from: d */
    public static void m89153d(View view, int i10, int i11, int i12, int i13) {
        f93759a.mo89193d(view, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: e */
    public static void m89154e(View view, float f10) {
        f93759a.mo89194e(view, f10);
    }

    /* JADX INFO: renamed from: f */
    public static void m89155f(View view, int i10) {
        f93759a.mo89195f(view, i10);
    }

    /* JADX INFO: renamed from: g */
    public static void m89156g(View view, Matrix matrix) {
        f93759a.mo89196g(view, matrix);
    }

    /* JADX INFO: renamed from: h */
    public static void m89157h(View view, Matrix matrix) {
        f93759a.mo89197h(view, matrix);
    }
}
