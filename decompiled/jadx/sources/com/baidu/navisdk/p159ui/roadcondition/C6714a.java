package com.baidu.navisdk.p159ui.roadcondition;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.roadcondition.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6714a {

    /* JADX INFO: renamed from: a */
    public View f31717a;

    /* JADX INFO: renamed from: b */
    public TextView f31718b;

    /* JADX INFO: renamed from: c */
    public ImageView f31719c;

    /* JADX INFO: renamed from: d */
    private boolean f31720d = false;

    /* JADX INFO: renamed from: a */
    private void m33756a(C6715b c6715b, boolean z10) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int dimensionPixelSize4;
        int dimensionPixelSize5;
        if (z10) {
            dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_16dp);
            dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_icon_big_width);
            dimensionPixelSize3 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_big_height);
            dimensionPixelSize4 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_big_left_margin_end);
            dimensionPixelSize5 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_big_text_padding_end);
        } else {
            dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_12dp);
            dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_icon_normal_width);
            dimensionPixelSize3 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_normal_height);
            dimensionPixelSize4 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_left_margin_end);
            dimensionPixelSize5 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_text_padding_end);
        }
        this.f31718b.setTextSize(0, dimensionPixelSize);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f31718b.getLayoutParams();
        marginLayoutParams.rightMargin = dimensionPixelSize4;
        marginLayoutParams.height = dimensionPixelSize3;
        TextView textView = this.f31718b;
        textView.setPadding(textView.getPaddingLeft(), this.f31718b.getPaddingTop(), dimensionPixelSize5, this.f31718b.getPaddingBottom());
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f31719c.getLayoutParams();
        marginLayoutParams2.width = dimensionPixelSize2;
        marginLayoutParams2.height = dimensionPixelSize2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f31717a.getLayoutParams();
        if (layoutParams != null) {
            if (z10) {
                layoutParams.bottomMargin = c6715b.f31725e;
                layoutParams.rightMargin = c6715b.f31726f;
            } else {
                layoutParams.bottomMargin = c6715b.f31723c;
                layoutParams.rightMargin = c6715b.f31724d;
            }
        }
        this.f31717a.requestLayout();
    }

    /* JADX INFO: renamed from: c */
    private int m33757c(C6715b c6715b) {
        C5248d c5248d;
        if (c6715b != null && (c5248d = c6715b.f31722b) != null && c5248d.f25606n && !TextUtils.isEmpty(C5044f.f1.f24208c)) {
            try {
                return Color.parseColor(C5044f.f1.f24208c);
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
                if (enumC7268i.m38114b()) {
                    enumC7268i.m38108a("BNRoadConditionLabelVie", e10);
                }
            }
        }
        if (!TextUtils.isEmpty(C5044f.f1.f24207b)) {
            try {
                return Color.parseColor(C5044f.f1.f24207b);
            } catch (Exception e11) {
                EnumC7268i enumC7268i2 = EnumC7268i.COMMON_UI;
                if (enumC7268i2.m38114b()) {
                    enumC7268i2.m38108a("BNRoadConditionLabelVie", e11);
                }
            }
        }
        return Color.parseColor("#333333");
    }

    /* JADX INFO: renamed from: b */
    public void m33761b(C6715b c6715b) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoadConditionLabelVie", "switchToNormalLabel: " + this.f31720d);
        }
        if (this.f31720d) {
            this.f31720d = false;
            m33756a(c6715b, false);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m33762b() {
        return (this.f31717a == null || this.f31718b == null || this.f31719c == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public void m33763c() {
        View view = this.f31717a;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f31717a);
                this.f31717a.setOnClickListener(null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33758a() {
        m33763c();
    }

    /* JADX INFO: renamed from: a */
    public void m33759a(C6715b c6715b) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoadConditionLabelVie", "switchToBigLabel: " + this.f31720d);
        }
        if (this.f31720d) {
            return;
        }
        this.f31720d = true;
        m33756a(c6715b, true);
    }

    /* JADX INFO: renamed from: a */
    public boolean m33760a(C6715b c6715b, ViewGroup viewGroup) {
        if (m33762b() && viewGroup != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f31717a.getLayoutParams();
            if (layoutParams == null) {
                EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("BNRoadConditionLabelVie", "update lp == null");
                }
                return false;
            }
            if (c6715b.f31727g) {
                layoutParams.bottomMargin = c6715b.f31725e;
                layoutParams.rightMargin = c6715b.f31726f;
                m33759a(c6715b);
            } else {
                layoutParams.bottomMargin = c6715b.f31723c;
                layoutParams.rightMargin = c6715b.f31724d;
                m33761b(c6715b);
            }
            layoutParams.gravity = 85;
            this.f31717a.setTag(Integer.valueOf(c6715b.f31722b.f25598f));
            boolean zIsEmpty = TextUtils.isEmpty(c6715b.f31722b.f25607o);
            TextView textView = this.f31718b;
            if (zIsEmpty) {
                textView.setVisibility(8);
            } else {
                textView.setText(c6715b.f31722b.f25607o);
                this.f31718b.setVisibility(0);
            }
            this.f31718b.setTextColor(m33757c(c6715b));
            this.f31719c.setImageResource(c6715b.f31722b.f25608p);
            if (this.f31717a.getParent() instanceof ViewGroup) {
                return true;
            }
            viewGroup.addView(this.f31717a);
            return true;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.COMMON_UI;
        if (enumC7268i2.m38117c()) {
            enumC7268i2.m38116c("BNRoadConditionLabelVie", "update layout is null");
        }
        return false;
    }
}
