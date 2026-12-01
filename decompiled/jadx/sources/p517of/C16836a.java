package p517of;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import p402j1.C14715a;
import p447l1.C15608c;
import p731xf.C20155b;

/* JADX INFO: renamed from: of.a */
/* JADX INFO: loaded from: classes4.dex */
public class C16836a {
    /* JADX INFO: renamed from: a */
    public static int m84138a(int i10, int i11) {
        return C15608c.m80130k(i10, (Color.alpha(i10) * i11) / 255);
    }

    /* JADX INFO: renamed from: b */
    public static int m84139b(Context context, int i10, int i11) {
        Integer numM84143f = m84143f(context, i10);
        return numM84143f != null ? numM84143f.intValue() : i11;
    }

    /* JADX INFO: renamed from: c */
    public static int m84140c(Context context, int i10, String str) {
        return m84149l(context, C20155b.m95359e(context, i10, str));
    }

    /* JADX INFO: renamed from: d */
    public static int m84141d(View view, int i10) {
        return m84149l(view.getContext(), C20155b.m95360f(view, i10));
    }

    /* JADX INFO: renamed from: e */
    public static int m84142e(View view, int i10, int i11) {
        return m84139b(view.getContext(), i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public static Integer m84143f(Context context, int i10) {
        TypedValue typedValueM95355a = C20155b.m95355a(context, i10);
        if (typedValueM95355a != null) {
            return Integer.valueOf(m84149l(context, typedValueM95355a));
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m84144g(Context context, int i10) {
        TypedValue typedValueM95355a = C20155b.m95355a(context, i10);
        if (typedValueM95355a == null) {
            return null;
        }
        int i11 = typedValueM95355a.resourceId;
        if (i11 != 0) {
            return C14715a.m76422c(context, i11);
        }
        int i12 = typedValueM95355a.data;
        if (i12 != 0) {
            return ColorStateList.valueOf(i12);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m84145h(int i10) {
        return i10 != 0 && C15608c.m80123d(i10) > 0.5d;
    }

    /* JADX INFO: renamed from: i */
    public static int m84146i(int i10, int i11) {
        return C15608c.m80126g(i11, i10);
    }

    /* JADX INFO: renamed from: j */
    public static int m84147j(int i10, int i11, float f10) {
        return m84146i(i10, C15608c.m80130k(i11, Math.round(Color.alpha(i11) * f10)));
    }

    /* JADX INFO: renamed from: k */
    public static int m84148k(View view, int i10, int i11, float f10) {
        return m84147j(m84141d(view, i10), m84141d(view, i11), f10);
    }

    /* JADX INFO: renamed from: l */
    public static int m84149l(Context context, TypedValue typedValue) {
        int i10 = typedValue.resourceId;
        return i10 != 0 ? C14715a.m76421b(context, i10) : typedValue.data;
    }
}
