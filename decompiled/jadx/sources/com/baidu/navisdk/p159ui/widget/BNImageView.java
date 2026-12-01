package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Size;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes3.dex */
public class BNImageView extends AppCompatImageView {
    private static final String TAG = "BNImageView";
    private int paddingH;
    private int paddingV;

    public BNImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNImageView);
        try {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImageView_android_layout_width, 0);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImageView_android_layout_height, 0);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImageView_nsdk_src_width, 0);
            int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImageView_nsdk_src_height, 0);
            EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "init: " + dimensionPixelSize + SystemInfoUtil.COMMA + dimensionPixelSize2);
            }
            changeSize(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c(TAG, "init: " + e10);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void changeSize(Size size, Size size2) {
        int i10;
        int i11;
        ViewGroup.LayoutParams layoutParams;
        int i12 = 0;
        if (size == null || (layoutParams = getLayoutParams()) == null) {
            i10 = 0;
            i11 = 0;
        } else {
            if (layoutParams.width != size.getWidth() || layoutParams.height != size.getHeight()) {
                layoutParams.width = size.getWidth();
                layoutParams.height = size.getHeight();
                i12 = 1;
            }
            int i13 = layoutParams.width;
            i11 = layoutParams.height;
            int i14 = i12;
            i12 = i13;
            i10 = i14;
        }
        if (((size2 == null || !changeSize(i12, i11, size2.getWidth(), size2.getHeight())) ? i10 : 1) != 0) {
            requestLayout();
        }
    }

    public void setPadding() {
        int i10 = this.paddingH;
        int i11 = this.paddingV;
        setPadding(i10, i11, i10, i11);
    }

    public BNImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNImageView(Context context) {
        this(context, null);
    }

    private boolean changeSize(int i10, int i11, int i12, int i13) {
        int i14 = (i10 - i12) / 2;
        this.paddingH = i14;
        int i15 = (i11 - i13) / 2;
        this.paddingV = i15;
        if (i14 < 0 || i15 < 0) {
            return false;
        }
        setPadding(i14, i15, i14, i15);
        return true;
    }
}
