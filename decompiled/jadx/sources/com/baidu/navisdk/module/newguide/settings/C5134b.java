package com.baidu.navisdk.module.newguide.settings;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.subviews.ViewOnClickListenerC5178a;
import com.baidu.navisdk.module.newguide.widgets.RGOutScrollView;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.iflytek.sparkchain.utils.constants.ErrorCode;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5134b extends AbstractC5133a {
    public C5134b(Context context, C5978b c5978b, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, LifecycleOwner lifecycleOwner) {
        super(context, c5978b, viewGroup, interfaceC7030a, lifecycleOwner);
    }

    @Override // com.baidu.navisdk.module.newguide.settings.AbstractC5133a
    /* JADX INFO: renamed from: Y */
    public RGOutScrollView mo23848Y() {
        ViewStub viewStub = (ViewStub) this.f34375b.findViewById(C4662R.id.bnav_rg_setting_scrollview_stub);
        if (viewStub != null) {
            try {
                viewStub.inflate();
            } catch (Exception e10) {
                if (EnumC7268i.PRO_NAV.m38120d()) {
                    EnumC7268i.PRO_NAV.m38122e("BottomBar", "obtainScrollView Exception: " + e10);
                }
                if (EnumC7268i.PRO_NAV.m38114b()) {
                    LogUtil.printException("loadTopView", e10);
                }
            }
        }
        return (RGOutScrollView) this.f34375b.findViewById(C4662R.id.bnav_rg_setting_scrollview);
    }

    @Override // com.baidu.navisdk.module.newguide.settings.AbstractC5133a
    /* JADX INFO: renamed from: Z */
    public FrameLayout mo23849Z() {
        return (FrameLayout) C7080b.m37783a(this.f34374a, C4662R.layout.nsdk_layout_rg_bottom_bar_setting_page, null, false);
    }

    @Override // com.baidu.navisdk.module.newguide.settings.AbstractC5133a
    /* JADX INFO: renamed from: a */
    public ViewOnClickListenerC5178a mo23850a(C5978b c5978b) {
        C4330h c4330hM19126a = c5978b.m20786j().m19141e("RGBottomBarStatusComponent").m19123a(ErrorCode.MSP_ERROR_NOT_SUPPORT).m19132b("root_view_group", this.f34375b).m19126a();
        if (c4330hM19126a == null) {
            return null;
        }
        return (ViewOnClickListenerC5178a) c4330hM19126a.m19161a("resultA", (Object) null);
    }
}
