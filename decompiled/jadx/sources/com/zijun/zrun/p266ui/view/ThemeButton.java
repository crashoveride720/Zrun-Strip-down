package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.zijun.zrun.R;
import kotlin.jvm.internal.C15509j;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes5.dex */
public final class ThemeButton extends AppCompatButton {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        setBackground(C14715a.m76423d(context, R.drawable.button_gradient_bg));
        setBackgroundTintList(null);
        setTextSize(16.0f);
        setTextColor(context.getColor(R.color.font_color_1));
        setTypeface(Typeface.DEFAULT_BOLD);
        setGravity(17);
    }

    public /* synthetic */ ThemeButton(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
