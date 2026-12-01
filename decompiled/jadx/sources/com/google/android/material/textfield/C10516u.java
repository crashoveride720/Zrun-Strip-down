package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.C0762c1;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Arrays;
import p470m1.C15846a;

/* JADX INFO: renamed from: com.google.android.material.textfield.u */
/* JADX INFO: loaded from: classes4.dex */
public class C10516u {
    /* JADX INFO: renamed from: a */
    public static void m61426a(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = C15846a.m81062r(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                C15846a.m81059o(drawable, colorStateList);
            } else {
                C15846a.m81059o(drawable, ColorStateList.valueOf(colorStateList.getColorForState(m61428c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                C15846a.m81060p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: b */
    public static ImageView.ScaleType m61427b(int i10) {
        if (i10 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i10 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i10 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i10 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i10 != 5) {
            return i10 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    /* JADX INFO: renamed from: c */
    public static int[] m61428c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton) {
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: d */
    public static void m61429d(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(m61428c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = C15846a.m81062r(drawable).mutate();
        C15846a.m81059o(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: e */
    public static void m61430e(CheckableImageButton checkableImageButton) {
    }

    /* JADX INFO: renamed from: f */
    public static void m61431f(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zM3979P = C0762c1.m3979P(checkableImageButton);
        boolean z10 = onLongClickListener != null;
        boolean z11 = zM3979P || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zM3979P);
        checkableImageButton.setPressable(zM3979P);
        checkableImageButton.setLongClickable(z10);
        C0762c1.m4037x0(checkableImageButton, z11 ? 1 : 2);
    }

    /* JADX INFO: renamed from: g */
    public static void m61432g(CheckableImageButton checkableImageButton, int i10) {
        checkableImageButton.setMinimumWidth(i10);
        checkableImageButton.setMinimumHeight(i10);
    }

    /* JADX INFO: renamed from: h */
    public static void m61433h(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m61431f(checkableImageButton, onLongClickListener);
    }

    /* JADX INFO: renamed from: i */
    public static void m61434i(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m61431f(checkableImageButton, onLongClickListener);
    }

    /* JADX INFO: renamed from: j */
    public static void m61435j(CheckableImageButton checkableImageButton, ImageView.ScaleType scaleType) {
        checkableImageButton.setScaleType(scaleType);
    }
}
