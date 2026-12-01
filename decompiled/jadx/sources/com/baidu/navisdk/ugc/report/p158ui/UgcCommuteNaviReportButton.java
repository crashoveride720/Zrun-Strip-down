package com.baidu.navisdk.ugc.report.p158ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.ugc.replenishdetails.C6554g;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: loaded from: classes2.dex */
public class UgcCommuteNaviReportButton extends UgcReportButton {

    /* JADX INFO: renamed from: f */
    private int f30964f;

    /* JADX INFO: renamed from: g */
    private C4751a.a f30965g;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.UgcCommuteNaviReportButton$a */
    public class C6570a implements C4751a.a {
        public C6570a() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d() && obj != null) {
                enumC7268i.m38122e("UgcModule_UgcReport", "UgcCommuteNaviReportButton, onEvent: " + obj.toString());
            }
            if (obj instanceof C6554g) {
                C6554g c6554g = (C6554g) obj;
                if (c6554g.f30805b == 2) {
                    if (c6554g.f30804a || UgcCommuteNaviReportButton.this.f30964f == c6554g.f30808e) {
                        UgcCommuteNaviReportButton ugcCommuteNaviReportButton = UgcCommuteNaviReportButton.this;
                        int i10 = ugcCommuteNaviReportButton.f30973d;
                        String str = "上报";
                        if (c6554g.f30804a) {
                            ugcCommuteNaviReportButton.f30964f = c6554g.f30808e;
                            int i11 = c6554g.f30806c;
                            if (i11 > 0) {
                                i10 = i11;
                            }
                            str = TextUtils.isEmpty(c6554g.f30807d) ? "上报" : c6554g.f30807d;
                            if (c6554g.f30808e == 1) {
                                C7411b.m39083r().m39087a("e.1.4", c6554g.f30805b + "", "6", null);
                            } else {
                                C7411b.m39083r().m39087a("e.1.2", c6554g.f30805b + "", "3", null);
                            }
                        } else {
                            ugcCommuteNaviReportButton.f30964f = 0;
                        }
                        UgcCommuteNaviReportButton.this.m32844a(!c6554g.f30804a, str, i10);
                    }
                }
            }
        }
    }

    public UgcCommuteNaviReportButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30964f = 0;
        this.f30965g = new C6570a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32844a(boolean z10, String str, int i10) {
        LinearLayout.LayoutParams layoutParams;
        int dimensionPixelSize;
        TextView textView = this.f30971b;
        if (textView != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
            TextView textView2 = this.f30971b;
            if (z10) {
                textView2.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.ugc_rg_control_panel_btn_text_size));
            } else {
                textView2.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp));
            }
            if (layoutParams2 != null) {
                this.f30971b.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.f30970a;
        if (imageView != null && (layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            if (z10) {
                dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_26dp);
                layoutParams.topMargin = ScreenUtil.getInstance().dip2px(-4);
            } else {
                dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_24dp);
                layoutParams.topMargin = ScreenUtil.getInstance().dip2px(-2);
            }
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            this.f30970a.setLayoutParams(layoutParams);
        }
        TextView textView3 = this.f30971b;
        if (z10) {
            if (textView3 != null) {
                textView3.setText(str);
            }
            ImageView imageView2 = this.f30970a;
            if (imageView2 != null) {
                imageView2.setImageDrawable(m32842a(i10));
                return;
            }
            return;
        }
        if (textView3 != null) {
            textView3.setText(str);
        }
        ImageView imageView3 = this.f30970a;
        if (imageView3 != null) {
            imageView3.setImageDrawable(m32842a(i10));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C4751a.m21395a().m21400a(this.f30965g, C6554g.class, new Class[0]);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "UgcCommuteNaviReportButton onAttachedToWindow: " + getPageName());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4751a.m21395a().m21399a(this.f30965g);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "UgcCommuteNaviReportButton onDetachedFromWindow: " + getPageName());
        }
    }

    public UgcCommuteNaviReportButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30964f = 0;
        this.f30965g = new C6570a();
    }

    /* JADX INFO: renamed from: a */
    private Drawable m32842a(int i10) {
        return JarUtils.getResources().getDrawable(i10);
    }
}
