package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.view.View;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6069e extends AbstractC6065a {
    static {
        new a(null);
    }

    /* JADX INFO: renamed from: c */
    private final boolean m29557c(C5978b c5978b) {
        InterfaceC4704l interfaceC4704lM26208x = c5978b != null ? c5978b.m26208x() : null;
        return interfaceC4704lM26208x != null && interfaceC4704lM26208x.mo19965Y();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        if (m29557c(c5978b)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGOfflineToOnBtnLogic", "visibility: isHideControlPanelBtn");
            }
            return false;
        }
        if (!BNSettingManager.isRefreshButtonVisible()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGOfflineToOnBtnLogic", "visibility: not isRefreshButtonVisible");
            }
            return false;
        }
        if (BNRouteGuider.getInstance().isCurDriveRouteOnline()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGOfflineToOnBtnLogic", "visibility: isCurDriveRouteOnline");
            }
            return false;
        }
        if ((c5978b != null && c5978b.m26184I()) || !BNRoutePlaner.getInstance().m20332B()) {
            return false;
        }
        C7411b.m39083r().m39087a("3.6.3.3", "1", null, null);
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGOfflineToOnBtnLogic", "visibility: isOfflineRoutePlan");
        }
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: f */
    public void mo29539f() {
        C6083a c6083aM29532a = m29532a();
        if (c6083aM29532a == null) {
            return;
        }
        c6083aM29532a.m29590a(!C6823s.m34780f0().m34930m(110));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: c */
    public boolean mo29536c() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        c5978b.getClass();
        view.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGOfflineToOnBtnLogic", "onClicked: ");
        }
        if (C7084f.m37826a("rgOnClickOffline")) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGOfflineToOnBtnLogic", "RGOfflineToOnBtnLogic.onClick() -> fast click, return!!!");
            }
            return false;
        }
        m29535b(c5978b);
        InterfaceC7030a interfaceC7030aM26210z = c5978b.m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37337g();
        }
        if (BNCommSettingManager.getInstance().getPrefRoutPlanMode() == 2) {
            BNCommSettingManager.getInstance().setRPNetMode(false);
        }
        C7411b.m39083r().m39087a("3.6.3.3", null, "1", null);
        C6828x.m34987a().m35227a(0L);
        return true;
    }
}
