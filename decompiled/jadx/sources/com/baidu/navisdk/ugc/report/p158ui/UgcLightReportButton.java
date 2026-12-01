package com.baidu.navisdk.ugc.report.p158ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.ugc.replenishdetails.C6554g;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: loaded from: classes2.dex */
public class UgcLightReportButton extends UgcReportButton {

    /* JADX INFO: renamed from: f */
    private int f30967f;

    /* JADX INFO: renamed from: g */
    private C4751a.a f30968g;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.UgcLightReportButton$a */
    public class C6571a implements C4751a.a {
        public C6571a() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d() && obj != null) {
                enumC7268i.m38122e("UgcModule_UgcReport", "onEvent: " + obj.toString());
            }
            if (obj instanceof C6554g) {
                C6554g c6554g = (C6554g) obj;
                if (c6554g.f30805b == 3) {
                    if (c6554g.f30804a || UgcLightReportButton.this.f30967f == c6554g.f30808e) {
                        UgcLightReportButton ugcLightReportButton = UgcLightReportButton.this;
                        int i10 = ugcLightReportButton.f30973d;
                        String str = "上报";
                        if (c6554g.f30804a) {
                            ugcLightReportButton.f30967f = c6554g.f30808e;
                            str = TextUtils.isEmpty(c6554g.f30807d) ? "上报" : c6554g.f30807d;
                            int i11 = c6554g.f30806c;
                            if (i11 > 0) {
                                i10 = i11;
                            }
                            if (c6554g.f30808e == 1) {
                                C7411b.m39083r().m39087a("e.1.4", c6554g.f30805b + "", "6", null);
                            } else {
                                C7411b.m39083r().m39087a("e.1.2", c6554g.f30805b + "", "3", null);
                            }
                        } else {
                            ugcLightReportButton.f30967f = 0;
                        }
                        UgcLightReportButton.this.m32848a(!c6554g.f30804a, str, i10);
                    }
                }
            }
        }
    }

    public UgcLightReportButton(Context context) {
        super(context);
        this.f30967f = 0;
        this.f30968g = new C6571a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m32848a(boolean z10, String str, int i10) {
        TextView textView = this.f30971b;
        if (textView != null) {
            textView.setText(str);
            this.f30971b.setTextSize(0, z10 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_13dp) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp));
        }
        ImageView imageView = this.f30970a;
        if (imageView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
            if (layoutParams != null) {
                int dimensionPixelSize = z10 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_24dp);
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize;
                this.f30970a.setLayoutParams(layoutParams);
            }
            this.f30970a.setImageResource(i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C4751a.m21395a().m21400a(this.f30968g, C6554g.class, new Class[0]);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_UgcReport", "UgcLightReportButton onAttachedToWindow: " + getPageName());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4751a.m21395a().m21399a(this.f30968g);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "UgcLightReportButton onDetachedFromWindow: " + getPageName());
        }
    }

    public UgcLightReportButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30967f = 0;
        this.f30968g = new C6571a();
    }

    public UgcLightReportButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30967f = 0;
        this.f30968g = new C6571a();
    }
}
