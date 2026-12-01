package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.view.View;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6071g extends AbstractC6065a {
    static {
        new a(null);
    }

    /* JADX INFO: renamed from: c */
    private final boolean m29559c(C5978b c5978b) {
        InterfaceC4704l interfaceC4704lM26208x = c5978b != null ? c5978b.m26208x() : null;
        return interfaceC4704lM26208x != null && interfaceC4704lM26208x.mo19965Y();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        if (m29559c(c5978b)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRefreshBtnLogic", "visibility: isHideControlPanelBtn");
            }
            return false;
        }
        if (!BNSettingManager.isRefreshButtonVisible()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGRefreshBtnLogic", "visibility: not isRefreshButtonVisible");
            }
            return false;
        }
        if (!EnumC4802b.FUNC_REFRESH.m21675b()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGRefreshBtnLogic", "visibility: not isEnable");
            }
            return false;
        }
        if (BNRoutePlaner.getInstance().m20332B()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGRefreshBtnLogic", "visibility: isCurDriveRouteOnline");
            }
            return false;
        }
        if (C6784b.m34169g0().m34183M()) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("RGRefreshBtnLogic", "visibility: isTrajectoryRestoreGuide");
            }
            return false;
        }
        if (c5978b != null && c5978b.m26184I()) {
            return false;
        }
        if (C5256l.m25012f().m25016c() && JNIGuidanceControl.getInstance().getViaCnt() == 0) {
            EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
            if (enumC7268i6.m38120d()) {
                enumC7268i6.m38122e("RGRefreshBtnLogic", "visibility: " + JNIGuidanceControl.getInstance().getViaCnt());
            }
            return true;
        }
        EnumC7268i enumC7268i7 = EnumC7268i.PRO_NAV;
        if (enumC7268i7.m38120d()) {
            enumC7268i7.m38122e("RGRefreshBtnLogic", "visibility gone:" + BNRouteGuider.getInstance().isCurDriveRouteOnline() + ", " + C5256l.m25012f().m25016c());
        }
        return false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.g$a */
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
        if (c5978b.m26208x() != null) {
            InterfaceC4704l interfaceC4704lM26208x = c5978b.m26208x();
            interfaceC4704lM26208x.getClass();
            interfaceC4704lM26208x.mo19956L();
        }
        if (c5978b.m26183H()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRefreshBtnLogic", "刷新路线: isIndoorPark");
            }
            C6092b c6092b = (C6092b) c5978b.mo25969c(C6092b.class);
            if (c6092b != null) {
                c6092b.m29730a(true);
            }
            C7411b.m39083r().mo21702a("3.5.l", "1");
            return false;
        }
        if (C6828x.m34987a().m35151C0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGRefreshBtnLogic", "刷新路线 isInterceptRecalRouteForVdrGuide: ");
            }
            return false;
        }
        if (C7084f.m37826a("rgOnClickRefresh")) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGRefreshBtnLogic", "RGRefreshBtnLogic.onClick() -> fast click, return!!!");
            }
            return false;
        }
        C7411b.m39083r().m39089b("3.5.l");
        m29535b(c5978b);
        InterfaceC7030a interfaceC7030aM26210z = c5978b.m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37346p();
        }
        C6828x.m34987a().m35261c();
        return true;
    }
}
