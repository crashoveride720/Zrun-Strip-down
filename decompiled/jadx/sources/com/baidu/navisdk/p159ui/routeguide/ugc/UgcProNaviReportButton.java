package com.baidu.navisdk.p159ui.routeguide.ugc;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.ugc.replenishdetails.C6554g;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.ugc.report.p158ui.UgcReportButton;
import com.baidu.navisdk.ugc.utils.C6614e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e;

/* JADX INFO: loaded from: classes3.dex */
public class UgcProNaviReportButton extends UgcReportButton {

    /* JADX INFO: renamed from: f */
    private boolean f34310f;

    /* JADX INFO: renamed from: g */
    private boolean f34311g;

    /* JADX INFO: renamed from: h */
    private int f34312h;

    /* JADX INFO: renamed from: i */
    private C4751a.a f34313i;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.UgcProNaviReportButton$a */
    public class C7040a implements C4751a.a {
        public C7040a() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d() && obj != null) {
                enumC7268i.m38122e("UgcModule_UgcReport", "onEvent: " + obj.toString());
            }
            if (obj instanceof C6554g) {
                C6554g c6554g = (C6554g) obj;
                if (c6554g.f30805b == 2) {
                    if (c6554g.f30804a || UgcProNaviReportButton.this.f34312h == c6554g.f30808e) {
                        int i10 = ((UgcReportButton) UgcProNaviReportButton.this).f30973d;
                        boolean z10 = c6554g.f30804a;
                        UgcProNaviReportButton ugcProNaviReportButton = UgcProNaviReportButton.this;
                        String str = "上报";
                        if (z10) {
                            ugcProNaviReportButton.f34312h = c6554g.f30808e;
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
                            ugcProNaviReportButton.f34312h = 0;
                        }
                        UgcProNaviReportButton.this.m37545a(!c6554g.f30804a, str, i10);
                    }
                }
            }
        }
    }

    public UgcProNaviReportButton(Context context) {
        super(context);
        this.f34312h = 0;
        this.f34313i = new C7040a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m37545a(boolean z10, String str, int i10) {
        LinearLayout.LayoutParams layoutParams;
        TextView textView = this.f30971b;
        if (textView != null) {
            textView.setTextSize(0, m37550c(z10));
        }
        ImageView imageView = this.f30970a;
        if (imageView != null && (layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            int iM37548b = m37548b(z10);
            layoutParams.width = iM37548b;
            layoutParams.height = iM37548b;
            layoutParams.topMargin = m37543a(z10);
            this.f30970a.setLayoutParams(layoutParams);
        }
        TextView textView2 = this.f30971b;
        if (!z10) {
            if (textView2 != null) {
                textView2.setText(str);
            }
            ImageView imageView2 = this.f30970a;
            if (imageView2 != null) {
                imageView2.setImageDrawable(C7080b.m37806f(i10));
                return;
            }
            return;
        }
        if (textView2 != null) {
            textView2.setText(str);
        }
        if (this.f30970a != null) {
            boolean zIsEmpty = TextUtils.isEmpty(C6561c.m32726d(4102));
            ImageView imageView3 = this.f30970a;
            if (zIsEmpty) {
                imageView3.setImageDrawable(C7080b.m37806f(i10));
            } else {
                C6614e.m33258a(4102, imageView3, new C7041b());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private int m37548b(boolean z10) {
        if (C6828x.m34987a().m35163G0()) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_img_width);
        }
        return z10 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_26dp) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_24dp);
    }

    /* JADX INFO: renamed from: c */
    private int m37550c(boolean z10) {
        if (C6828x.m34987a().m35163G0()) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_text_size_new);
        }
        return z10 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_text_size) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C4751a.m21395a().m21400a(this.f34313i, C6554g.class, new Class[0]);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "UgcProNaviReportButton onAttachedToWindow: " + getPageName());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4751a.m21395a().m21399a(this.f34313i);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "UgcProNaviReportButton onDetachedFromWindow: " + getPageName());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.UgcProNaviReportButton$b */
    public class C7041b implements InterfaceC7447e {
        public C7041b() {
        }

        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e
        /* JADX INFO: renamed from: a */
        public void mo29460a(String str, View view, Bitmap bitmap, int i10) {
            UgcProNaviReportButton.this.f34310f = true;
            UgcProNaviReportButton.this.f34311g = false;
        }

        @Override // com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e
        /* JADX INFO: renamed from: a */
        public void mo29459a(String str, View view) {
            UgcProNaviReportButton.this.f34311g = true;
        }
    }

    public UgcProNaviReportButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34312h = 0;
        this.f34313i = new C7040a();
    }

    public UgcProNaviReportButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34312h = 0;
        this.f34313i = new C7040a();
    }

    /* JADX INFO: renamed from: a */
    private int m37543a(boolean z10) {
        if (C6828x.m34987a().m35163G0()) {
            return 0;
        }
        if (z10) {
            return ScreenUtil.getInstance().dip2px(-4);
        }
        return ScreenUtil.getInstance().dip2px(-2);
    }
}
