package p731xf;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.baidu.p055ar.C3050d0;

/* JADX INFO: renamed from: xf.b */
/* JADX INFO: loaded from: classes4.dex */
public class C20155b {
    /* JADX INFO: renamed from: a */
    public static TypedValue m95355a(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m95356b(Context context, int i10, boolean z10) {
        TypedValue typedValueM95355a = m95355a(context, i10);
        if (typedValueM95355a == null || typedValueM95355a.type != 18) {
            return z10;
        }
        return typedValueM95355a.data != 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m95357c(Context context, int i10, int i11) {
        TypedValue typedValueM95355a = m95355a(context, i10);
        return (typedValueM95355a == null || typedValueM95355a.type != 16) ? i11 : typedValueM95355a.data;
    }

    /* JADX INFO: renamed from: d */
    public static int m95358d(Context context, int i10, String str) {
        return m95359e(context, i10, str).data;
    }

    /* JADX INFO: renamed from: e */
    public static TypedValue m95359e(Context context, int i10, String str) {
        TypedValue typedValueM95355a = m95355a(context, i10);
        if (typedValueM95355a != null) {
            return typedValueM95355a;
        }
        C3050d0.m13405a("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{str, context.getResources().getResourceName(i10)});
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static TypedValue m95360f(View view, int i10) {
        return m95359e(view.getContext(), i10, view.getClass().getCanonicalName());
    }
}
