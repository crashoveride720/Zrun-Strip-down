package dj;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.zijun.voicelib.llm.LlmConfig;
import p402j1.C14715a;

/* JADX INFO: renamed from: dj.c */
/* JADX INFO: loaded from: classes2.dex */
public class C13117c {
    /* JADX INFO: renamed from: a */
    public static boolean m70490a(Context context, int i10) {
        boolean z10 = false;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().resourceId, new int[]{i10});
            z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            return z10;
        } catch (Exception e10) {
            e10.printStackTrace();
            return z10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m70491b(Context context, int i10) {
        int color = 0;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().resourceId, new int[]{i10});
            color = typedArrayObtainStyledAttributes.getColor(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            return color;
        } catch (Exception e10) {
            e10.printStackTrace();
            return color;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ColorStateList m70492c(Context context, int i10) {
        ColorStateList colorStateList = null;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().resourceId, new int[]{i10});
            colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
            typedArrayObtainStyledAttributes.recycle();
            return colorStateList;
        } catch (Exception e10) {
            e10.printStackTrace();
            return colorStateList;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Drawable m70493d(Context context, int i10, int i11) {
        Drawable drawable = null;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().resourceId, new int[]{i10});
            drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return drawable == null ? C14715a.m76423d(context, i11) : drawable;
    }

    /* JADX INFO: renamed from: e */
    public static float m70494e(Context context, int i10) {
        float dimensionPixelSize = LlmConfig.TEMPERATURE_MIN;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().resourceId, new int[]{i10});
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            return dimensionPixelSize;
        } catch (Exception e10) {
            e10.printStackTrace();
            return dimensionPixelSize;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m70495f(Context context, int i10) {
        int dimensionPixelSize = 0;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().resourceId, new int[]{i10});
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            return dimensionPixelSize;
        } catch (Exception e10) {
            e10.printStackTrace();
            return dimensionPixelSize;
        }
    }
}
