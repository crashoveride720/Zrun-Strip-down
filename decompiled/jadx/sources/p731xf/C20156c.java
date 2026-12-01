package p731xf;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.appcompat.widget.C0646w0;
import com.google.android.material.R$styleable;
import p355h.C14083a;

/* JADX INFO: renamed from: xf.c */
/* JADX INFO: loaded from: classes4.dex */
public class C20156c {
    /* JADX INFO: renamed from: a */
    public static ColorStateList m95361a(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        ColorStateList colorStateListM74068a;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListM74068a = C14083a.m74068a(context, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListM74068a;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m95362b(Context context, C0646w0 c0646w0, int i10) {
        int iM2789n;
        ColorStateList colorStateListM74068a;
        return (!c0646w0.m2794s(i10) || (iM2789n = c0646w0.m2789n(i10, 0)) == 0 || (colorStateListM74068a = C14083a.m74068a(context, iM2789n)) == null) ? c0646w0.m2778c(i10) : colorStateListM74068a;
    }

    /* JADX INFO: renamed from: c */
    public static int m95363c(TypedValue typedValue) {
        return typedValue.getComplexUnit();
    }

    /* JADX INFO: renamed from: d */
    public static int m95364d(Context context, TypedArray typedArray, int i10, int i11) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i10, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i10, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i11);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: e */
    public static Drawable m95365e(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        Drawable drawableM74069b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (drawableM74069b = C14083a.m74069b(context, resourceId)) == null) ? typedArray.getDrawable(i10) : drawableM74069b;
    }

    /* JADX INFO: renamed from: f */
    public static float m95366f(Context context) {
        return context.getResources().getConfiguration().fontScale;
    }

    /* JADX INFO: renamed from: g */
    public static int m95367g(TypedArray typedArray, int i10, int i11) {
        return typedArray.hasValue(i10) ? i10 : i11;
    }

    /* JADX INFO: renamed from: h */
    public static C20157d m95368h(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return new C20157d(context, resourceId);
    }

    /* JADX INFO: renamed from: i */
    public static int m95369i(Context context, int i10, int i11) {
        if (i10 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, R$styleable.TextAppearance);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(R$styleable.TextAppearance_android_textSize, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                int iM95363c = m95363c(typedValue);
                int i12 = typedValue.data;
                return iM95363c == 2 ? Math.round(TypedValue.complexToFloat(i12) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i12, context.getResources().getDisplayMetrics());
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m95370j(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m95371k(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
