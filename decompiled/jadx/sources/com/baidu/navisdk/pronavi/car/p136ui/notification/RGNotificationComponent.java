package com.baidu.navisdk.pronavi.car.p136ui.notification;

import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;

/* JADX INFO: loaded from: classes2.dex */
public class RGNotificationComponent extends RGUiComponent<C5978b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNotificationComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            return C4330h.m19157a().m19164b("resultA", C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_container_j));
        }
        if (iM19143f == 2) {
            return C4330h.m19157a().m19164b("resultA", C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_panel_j));
        }
        if (iM19143f == 3) {
            return C4330h.m19157a().m19164b("resultA", C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_container));
        }
        if (iM19143f != 4) {
            return super.mo19154a(c4323a);
        }
        return C4330h.m19157a().m19164b("resultA", C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_panel));
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGBottomNotification";
    }
}
