package com.baidu.navisdk.module.newguide.settings.shortcut.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.bumptech.glide.ComponentCallbacks2C8200b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGShortcutFunCellView extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    protected ImageView f24929a;

    /* JADX INFO: renamed from: b */
    protected TextView f24930b;

    /* JADX INFO: renamed from: c */
    protected ImageView f24931c;

    /* JADX INFO: renamed from: d */
    protected ImageView f24932d;

    /* JADX INFO: renamed from: e */
    protected ImageView f24933e;

    /* JADX INFO: renamed from: f */
    protected TextView f24934f;

    public RGShortcutFunCellView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m24068a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public void m24069a(String str, String str2) {
        if (this.f24934f != null && !TextUtils.isEmpty(str2)) {
            this.f24934f.setText(str2);
        }
        if (this.f24933e == null || str == null || str2 == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.f24933e.setImageResource(C4662R.drawable.bn_rg_shortcut_corner_default);
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        ImageView imageView = this.f24933e;
        if (zIsEmpty) {
            try {
                ComponentCallbacks2C8200b.m43549u(imageView.getContext()).m43646o(str).m43606D0(this.f24933e);
                return;
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("RGShortcutFunCellView", e10.getMessage());
                    enumC7268i.m38108a("RGShortcutFunCellView", e10);
                    return;
                }
                return;
            }
        }
        try {
            ComponentCallbacks2C8200b.m43549u(imageView.getContext()).m43646o(str).m71621k(C4662R.drawable.bn_rg_shortcut_corner_default).m43606D0(this.f24933e);
        } catch (Exception e11) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("RGShortcutFunCellView", e11.getMessage());
                enumC7268i2.m38108a("RGShortcutFunCellView", e11);
            }
        }
    }

    public ImageView getBubbleView() {
        return this.f24932d;
    }

    public abstract int getLayoutId();

    public void setTextColor(int i10) {
        TextView textView = this.f24930b;
        if (textView != null) {
            C7080b.m37791a(textView, i10);
        }
    }

    public void setTextContent(CharSequence charSequence) {
        TextView textView = this.f24930b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setTextSize(float f10) {
        TextView textView = this.f24930b;
        if (textView != null) {
            textView.setTextSize(f10);
        }
    }

    public void setTipView(int i10) {
        ImageView imageView = this.f24931c;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setImageResource(i10);
                return;
            }
            try {
                C7080b.m37789a(imageView, i10);
            } catch (Exception e10) {
                if (EnumC7268i.PRO_NAV.m38114b()) {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    enumC7268i.m38116c("RGShortcutFunCellView", e10.getMessage());
                    enumC7268i.m38108a("RGShortcutFunCellView", e10);
                }
            }
        }
    }

    public void setTipVisibility(int i10) {
        ImageView imageView = this.f24931c;
        if (imageView != null) {
            imageView.setVisibility(i10);
        }
    }

    public RGShortcutFunCellView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RGShortcutFunCellView(Context context) {
        this(context, null);
    }

    public void setTextContent(int i10) {
        TextView textView = this.f24930b;
        if (textView != null) {
            textView.setText(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24067a(int i10) {
        ImageView imageView = this.f24929a;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setImageResource(i10);
                return;
            }
            try {
                C7080b.m37789a(imageView, i10);
            } catch (Exception e10) {
                this.f24929a.setImageResource(i10);
                if (EnumC7268i.PRO_NAV.m38117c()) {
                    EnumC7268i.PRO_NAV.m38108a("StyleTextView can not cast to StyleImageView", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24068a(Context context, AttributeSet attributeSet) {
        int layoutId = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.RGShortcutFunCellView);
            layoutId = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.RGShortcutFunCellView_nsdk_layout_id) ? typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.RGShortcutFunCellView_nsdk_layout_id, -1) : 0;
            typedArrayObtainStyledAttributes.recycle();
        }
        if (layoutId <= 0) {
            layoutId = getLayoutId();
        }
        C7080b.m37782a(context, layoutId, this);
        this.f24929a = (ImageView) findViewById(C4662R.id.bnav_v_img_text_img);
        this.f24930b = (TextView) findViewById(C4662R.id.bnav_v_img_text_text);
        this.f24931c = (ImageView) findViewById(C4662R.id.bnav_v_img_text_tip);
        this.f24932d = (ImageView) findViewById(C4662R.id.bnav_v_img_text_bubble);
        this.f24933e = (ImageView) findViewById(C4662R.id.bnav_v_img_text_corner_img);
        this.f24934f = (TextView) findViewById(C4662R.id.bnav_v_img_text_corner_text);
    }
}
