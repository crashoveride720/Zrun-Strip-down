package com.baidu.navisdk.ugc.report.p158ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class UgcReportButton extends LinearLayout {

    /* JADX INFO: renamed from: a */
    protected ImageView f30970a;

    /* JADX INFO: renamed from: b */
    protected TextView f30971b;

    /* JADX INFO: renamed from: c */
    private int f30972c;

    /* JADX INFO: renamed from: d */
    protected int f30973d;

    /* JADX INFO: renamed from: e */
    protected int f30974e;

    public UgcReportButton(Context context) {
        super(context);
        this.f30972c = 0;
        m32849a(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m32849a(Context context, AttributeSet attributeSet) {
        setOrientation(1);
        setGravity(17);
        JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_report_btn, this);
        this.f30970a = (ImageView) findViewById(C4662R.id.bnav_rg_ic_ugc_report_iv_innavi);
        this.f30971b = (TextView) findViewById(C4662R.id.bnav_rg_ic_ugc_report_tv_innavi);
        if (attributeSet == null) {
            this.f30973d = C4662R.drawable.nsdk_rg_ic_ugc_report_in_route;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.UgcReportButton);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportButton_nsdk_iv_height) && typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportButton_nsdk_iv_width)) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.UgcReportButton_nsdk_iv_width, context.getResources().getDimensionPixelSize(C4662R.dimen.ugc_rg_control_panel_icon_size));
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.UgcReportButton_nsdk_iv_height, context.getResources().getDimensionPixelSize(C4662R.dimen.ugc_rg_control_panel_icon_size));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f30970a.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize2;
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportButton_nsdk_iv_text_padding)) {
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.UgcReportButton_nsdk_iv_text_padding, context.getResources().getDimensionPixelSize(C4662R.dimen.ugc_rg_control_button_text_margin_top));
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f30971b.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.topMargin = dimensionPixelSize3;
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportButton_nsdk_is_bold_report)) {
            boolean z10 = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.UgcReportButton_nsdk_is_bold_report, true);
            TextView textView = this.f30971b;
            if (z10) {
                textView.setTypeface(textView.getTypeface(), 1);
            } else {
                textView.setTypeface(null, 0);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportButton_nsdk_iv_text_size)) {
            this.f30971b.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.UgcReportButton_nsdk_iv_text_size, context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_9dp)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportButton_nsdk_iv_text_color)) {
            int color = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.UgcReportButton_nsdk_iv_text_color, Color.parseColor("#333333"));
            this.f30974e = color;
            this.f30971b.setTextColor(color);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportButton_nsdk_iv_icon_src)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.UgcReportButton_nsdk_iv_icon_src, C4662R.drawable.nsdk_rg_ic_ugc_report_in_route);
            this.f30973d = resourceId;
            if (resourceId > 0) {
                this.f30970a.setImageDrawable(C7080b.m37806f(resourceId));
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.UgcReportButton_nsdk_ugc_btn_page)) {
            this.f30972c = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.UgcReportButton_nsdk_ugc_btn_page, 0);
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "init page: " + this.f30972c);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public String getPageName() {
        int i10 = this.f30972c;
        if (i10 == 2) {
            return "proNavi";
        }
        if (i10 == 3) {
            return "lightNavi";
        }
        if (i10 != 5) {
            return i10 != 8 ? "unknownPage" : "commuteNavi";
        }
        return "routeResult";
    }

    public UgcReportButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30972c = 0;
        m32849a(context, attributeSet);
    }

    public UgcReportButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30972c = 0;
        m32849a(context, attributeSet);
    }
}
