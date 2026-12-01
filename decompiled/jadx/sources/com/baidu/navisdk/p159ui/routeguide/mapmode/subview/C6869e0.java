package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6869e0 {

    /* JADX INFO: renamed from: a */
    private View f32803a;

    /* JADX INFO: renamed from: b */
    private TextView f32804b;

    /* JADX INFO: renamed from: c */
    private boolean f32805c = false;

    /* JADX INFO: renamed from: b */
    private boolean m35618b(ViewGroup viewGroup, int i10) {
        if (viewGroup == null) {
            return false;
        }
        if (this.f32803a == null) {
            try {
                this.f32803a = ((ViewStub) viewGroup.findViewById(i10)).inflate();
            } catch (Exception e10) {
                e10.printStackTrace();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("VdrModeGuideView", "loadGuideView exception: " + e10.toString());
                }
            }
            View view = this.f32803a;
            if (view != null) {
                this.f32804b = (TextView) view.findViewById(C4662R.id.bnav_rg_vdr_go_where_multi_tv);
            }
        }
        return this.f32803a != null;
    }

    /* JADX INFO: renamed from: a */
    public void m35620a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("updateGuideView: ");
            sb2.append(str);
            sb2.append(", mGuideRootView isVisible:");
            View view = this.f32803a;
            sb2.append(view != null && view.getVisibility() == 0);
            enumC7268i.m38122e("VdrModeGuideView", sb2.toString());
        }
        this.f32805c = true;
        View view2 = this.f32803a;
        if (view2 != null && view2.getVisibility() != 0) {
            this.f32803a.setVisibility(0);
        }
        if (this.f32804b == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f32804b.setText(str);
    }

    /* JADX INFO: renamed from: c */
    public boolean m35624c() {
        return this.f32805c;
    }

    /* JADX INFO: renamed from: b */
    public View m35623b() {
        return this.f32803a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m35622a(ViewGroup viewGroup, int i10) {
        View view;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("VdrModeGuideView", "intoVdrLowPrecisionGuideView: ");
        }
        boolean zM35618b = m35618b(viewGroup, i10);
        if (zM35618b && (view = this.f32803a) != null && view.getVisibility() != 0) {
            this.f32803a.setVisibility(0);
        }
        this.f32805c = zM35618b;
        return zM35618b;
    }

    /* JADX INFO: renamed from: a */
    public void m35619a() {
        View view = this.f32803a;
        if (view != null && view.getVisibility() != 8) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("VdrModeGuideView", "exitVdrLowPrecisionGuideView: ");
            }
            this.f32803a.setVisibility(8);
        }
        this.f32805c = false;
    }

    /* JADX INFO: renamed from: a */
    public void m35621a(boolean z10) {
        View view = this.f32803a;
        if (view != null) {
            int i10 = z10 ? 0 : 8;
            if (view.getVisibility() != i10) {
                this.f32803a.setVisibility(i10);
            }
        }
    }
}
