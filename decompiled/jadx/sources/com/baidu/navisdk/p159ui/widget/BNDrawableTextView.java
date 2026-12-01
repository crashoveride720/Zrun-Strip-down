package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: loaded from: classes3.dex */
public class BNDrawableTextView extends TextView {
    private static final int BOTTOM = 4;
    private static final int LEFT = 1;
    private static final int RIGHT = 3;
    private static final int TOP = 2;

    public BNDrawableTextView(Context context) {
        super(context);
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet == null || context == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNDrawableTextView);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.BNDrawableTextView_nsdk_bn_text_drawable_src);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.BNDrawableTextView_nsdk_bn_text_drawable_width, 0);
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.BNDrawableTextView_nsdk_bn_text_drawable_height, 0);
        int i10 = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNDrawableTextView_nsdk_bn_text_drawable_location, 0);
        typedArrayObtainStyledAttributes.recycle();
        setDrawable(drawable, dimensionPixelOffset, dimensionPixelOffset2, i10);
    }

    private void setDrawable(Drawable drawable, int i10, int i11, int i12) {
        if (drawable != null) {
            if (i10 > 0 && i11 > 0) {
                drawable.setBounds(0, 0, i10, i11);
            }
            if (i12 == 1) {
                setCompoundDrawables(drawable, null, null, null);
                return;
            }
            if (i12 == 2) {
                setCompoundDrawables(null, drawable, null, null);
            } else if (i12 == 3) {
                setCompoundDrawables(null, null, drawable, null);
            } else {
                if (i12 != 4) {
                    return;
                }
                setCompoundDrawables(null, null, null, drawable);
            }
        }
    }

    public BNDrawableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public BNDrawableTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context, attributeSet);
    }
}
