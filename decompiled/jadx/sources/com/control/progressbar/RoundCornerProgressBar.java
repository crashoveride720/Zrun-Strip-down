package com.control.progressbar;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.control.mndialoglibrary.R$layout;

/* JADX INFO: loaded from: classes3.dex */
public class RoundCornerProgressBar extends BaseRoundCornerProgressBar {
    public RoundCornerProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.control.progressbar.BaseRoundCornerProgressBar
    /* JADX INFO: renamed from: i */
    public void mo43771i(LinearLayout linearLayout, float f10, float f11, float f12, int i10, int i11, int i12, boolean z10) {
        GradientDrawable gradientDrawableM43765c = m43765c(i12);
        float f13 = i10 - (i11 / 2);
        gradientDrawableM43765c.setCornerRadii(new float[]{f13, f13, f13, f13, f13, f13, f13, f13});
        linearLayout.setBackground(gradientDrawableM43765c);
        int i13 = (int) ((f12 - (i11 * 2)) / (f10 / f11));
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.width = i13;
        linearLayout.setLayoutParams(layoutParams);
    }

    @Override // com.control.progressbar.BaseRoundCornerProgressBar
    /* JADX INFO: renamed from: l */
    public int mo43774l() {
        return R$layout.layout_round_corner_progress_bar;
    }

    @Override // com.control.progressbar.BaseRoundCornerProgressBar
    /* JADX INFO: renamed from: m */
    public void mo43775m(Context context, AttributeSet attributeSet) {
    }

    @Override // com.control.progressbar.BaseRoundCornerProgressBar
    /* JADX INFO: renamed from: n */
    public void mo43776n() {
    }

    @Override // com.control.progressbar.BaseRoundCornerProgressBar
    /* JADX INFO: renamed from: o */
    public void mo43777o() {
    }
}
