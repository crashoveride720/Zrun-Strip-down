package p621s5;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: s5.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C18371d0 {

    /* JADX INFO: renamed from: a */
    public static boolean f93800a = true;

    /* JADX INFO: renamed from: b */
    public static Field f93801b;

    /* JADX INFO: renamed from: c */
    public static boolean f93802c;

    /* JADX INFO: renamed from: s5.d0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static float m89198a(View view) {
            return view.getTransitionAlpha();
        }

        /* JADX INFO: renamed from: b */
        public static void m89199b(View view, float f10) {
            view.setTransitionAlpha(f10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89190a(View view) {
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public float mo89191b(View view) {
        if (f93800a) {
            try {
                return a.m89198a(view);
            } catch (NoSuchMethodError unused) {
                f93800a = false;
            }
        }
        return view.getAlpha();
    }

    /* JADX INFO: renamed from: c */
    public void m89192c(View view) {
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* JADX INFO: renamed from: d */
    public void mo89193d(View view, int i10, int i11, int i12, int i13) {
        throw null;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: e */
    public void mo89194e(View view, float f10) {
        if (f93800a) {
            try {
                a.m89199b(view, f10);
                return;
            } catch (NoSuchMethodError unused) {
                f93800a = false;
            }
        }
        view.setAlpha(f10);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    /* JADX INFO: renamed from: f */
    public void mo89195f(View view, int i10) {
        if (!f93802c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f93801b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f93802c = true;
        }
        Field field = f93801b;
        if (field != null) {
            try {
                f93801b.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo89196g(View view, Matrix matrix) {
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public void mo89197h(View view, Matrix matrix) {
        throw null;
    }
}
