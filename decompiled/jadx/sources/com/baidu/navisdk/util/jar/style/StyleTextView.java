package com.baidu.navisdk.util.jar.style;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.baidu.navisdk.p159ui.util.C7080b;

/* JADX INFO: loaded from: classes3.dex */
public class StyleTextView extends StyleCommonView {
    private static final String TAG = "StyleTextView";
    public StyleAttr[] mComponentDrawableAttr;
    public StyleAttr mTextColorAttr;

    public StyleTextView(View view) {
        super(view);
        this.mComponentDrawableAttr = null;
    }

    private void updateCompoundDrawable(TextView textView) {
        StyleAttr styleAttr = this.mComponentDrawableAttr[0];
        Drawable drawableM37806f = styleAttr != null ? C7080b.m37806f(styleAttr.mId) : null;
        StyleAttr styleAttr2 = this.mComponentDrawableAttr[1];
        Drawable drawableM37806f2 = styleAttr2 != null ? C7080b.m37806f(styleAttr2.mId) : null;
        StyleAttr styleAttr3 = this.mComponentDrawableAttr[2];
        Drawable drawableM37806f3 = styleAttr3 != null ? C7080b.m37806f(styleAttr3.mId) : null;
        StyleAttr styleAttr4 = this.mComponentDrawableAttr[3];
        textView.setCompoundDrawablesWithIntrinsicBounds(drawableM37806f, drawableM37806f2, drawableM37806f3, styleAttr4 != null ? C7080b.m37806f(styleAttr4.mId) : null);
    }

    private void updateTextColor(TextView textView) {
        try {
            ColorStateList colorStateListM37801c = C7080b.m37801c(this.mTextColorAttr.mId);
            if (colorStateListM37801c != null) {
                textView.setTextColor(colorStateListM37801c);
            } else {
                textView.setTextColor(C7080b.m37796b(this.mTextColorAttr.mId));
            }
        } catch (Exception unused) {
            textView.setTextColor(C7080b.m37796b(this.mTextColorAttr.mId));
        }
    }

    @Override // com.baidu.navisdk.util.jar.style.StyleCommonView
    public void updateStyle() {
        super.updateStyle();
        View view = this.mView.get();
        if (view == null) {
            return;
        }
        if (this.mTextColorAttr != null) {
            updateTextColor((TextView) view);
        }
        if (this.mComponentDrawableAttr != null) {
            updateCompoundDrawable((TextView) view);
        }
    }
}
