package com.baidu.navisdk.yellowbannerui;

import android.os.Bundle;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7465a implements InterfaceC7477b {

    /* JADX INFO: renamed from: a */
    private final String f35746a = m39315m();

    /* JADX INFO: renamed from: m */
    private String m39315m() {
        return mo18822l() + "-YBannerViewChange";
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: a */
    public void mo39317a(RoutePlanNode routePlanNode, Bundle bundle) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "changeDest() --> routePlanNode = " + routePlanNode + ", extraData = " + bundle);
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: b */
    public void mo18821b(int i10, C7495d c7495d) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "onYBannerCloseViewClick() --> tipsType = " + i10 + ", model = " + c7495d);
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: c */
    public void mo39325c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "refreshRoute()");
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: d */
    public boolean mo39326d() {
        return false;
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: e */
    public boolean mo39327e() {
        return false;
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: f */
    public boolean mo39328f() {
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e(this.f35746a, "isVehicleLimitBtnExplored()");
        return false;
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: g */
    public void mo39329g() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "gotoPlateAddNativePanel()");
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: h */
    public void mo39330h() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "changePrefer()");
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: i */
    public void mo39331i() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "jumpToEtaTab()");
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    public boolean isLongDistance() {
        return false;
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: j */
    public boolean mo39332j() {
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e(this.f35746a, "isJumpToPlateAddNativePanel()");
        return false;
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: k */
    public void mo39333k() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "jumpToFavoritePage()");
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract String mo18822l();

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: a */
    public boolean mo39321a() {
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e(this.f35746a, "isViewAllStatus()");
        return false;
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: b */
    public void mo39322b() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "jumpToRcPredictionPage()");
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: a */
    public void mo39320a(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "recordGoToCarPlateSettingPageState() --> state = " + z10);
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: b */
    public void mo39323b(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "gotoPassportPage()");
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: a */
    public void mo39319a(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "permitReCalRoute(), permitInfoIds = " + str);
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: b */
    public void mo39324b(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "onYellowBannerShow " + z10);
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: a */
    public void mo39316a(Bundle bundle) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "jumpRoadOrShowUgcPanel(), bundle = " + bundle);
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: a */
    public void mo18820a(int i10, C7495d c7495d) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "onYBannerShow() --> tipsType = " + i10 + ", model = " + c7495d);
        }
    }

    @Override // com.baidu.navisdk.yellowbannerui.interfaces.InterfaceC7477b
    /* JADX INFO: renamed from: a */
    public void mo39318a(C7495d c7495d) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f35746a, "jumpRouteFullViewPage()");
        }
    }
}
