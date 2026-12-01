package com.baidu.navisdk.pronavi.jmode.p144ui.notification;

import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.pronavi.car.p136ui.notification.RGNotificationComponent;

/* JADX INFO: loaded from: classes2.dex */
public final class RGJNotificationComponent extends RGNotificationComponent {
    @Override // com.baidu.navisdk.pronavi.car.p136ui.notification.RGNotificationComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            return C4330h.m19157a().m19164b("resultA", C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_container_j));
        }
        if (iM19143f != 2) {
            return super.mo19154a(c4323a);
        }
        return C4330h.m19157a().m19164b("resultA", C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_panel_j));
    }
}
