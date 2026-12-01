package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab;

import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.mab.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6080b extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    private String f28484b = "RGMABBaseBtnLogic";

    /* JADX INFO: renamed from: c */
    private int f28485c = -1;

    /* JADX INFO: renamed from: a */
    public abstract int mo29574a(int i10);

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        int i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28484b, "getVisibility:  " + this.f28485c);
        }
        if (!BNSettingManager.isMainAuxiliaryOrBridgeEnable()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28484b, "getVisibility: isMainAuxiliaryOrBridgeEnable");
            }
            return false;
        }
        if (C6929b0.m36405D().m36456y()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28484b, "getVisibility: isYawing");
            }
            return false;
        }
        if ((c5978b != null && c5978b.m26184I()) || (i10 = this.f28485c) == 0 || i10 == -1) {
            return false;
        }
        if (c5978b != null && c5978b.mo28629Y()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28484b, "isShowChargeStationList visibility gone: ");
            }
            return false;
        }
        if (c5978b != null && c5978b.m29113d0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28484b, "isShowParkRecList visibility gone: ");
            }
            return false;
        }
        if (c5978b == null || !c5978b.m29103Z()) {
            return mo29577b(this.f28485c);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28484b, "isShowDestRecParkPointView visibility gone: ");
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo29576a(InterfaceC7030a interfaceC7030a, C5978b c5978b);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo29577b(int i10);

    /* JADX INFO: renamed from: c */
    public final void m29580c(int i10) {
        this.f28485c = i10;
    }

    /* JADX INFO: renamed from: d */
    public void m29581d(int i10) {
        this.f28485c = mo29574a(i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28484b, "update: " + i10 + ",mCurrentType: " + this.f28485c);
        }
        mo29579j();
        String strMo29578i = mo29578i();
        if (TextUtils.isEmpty(strMo29578i)) {
            return;
        }
        C7411b.m39083r().m39090c(strMo29578i);
    }

    /* JADX INFO: renamed from: g */
    public final int m29582g() {
        return this.f28485c;
    }

    /* JADX INFO: renamed from: h */
    public final String m29583h() {
        return this.f28484b;
    }

    /* JADX INFO: renamed from: i */
    public abstract String mo29578i();

    /* JADX INFO: renamed from: j */
    public abstract void mo29579j();

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        c5978b.getClass();
        view.getClass();
        InterfaceC7030a interfaceC7030aM26210z = c5978b.m26210z();
        interfaceC7030aM26210z.getClass();
        if (C7086h.m37839a()) {
            LogUtil.m37974e(this.f28484b, "mRLBridgeSwitch isFastDoubleClick");
            return false;
        }
        if (C6828x.m34987a().m35151C0()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(this.f28484b, "mRLBridgeSwitch isInterceptReCalRouteForVdrGuide");
            }
            return false;
        }
        return mo29576a(interfaceC7030aM26210z, c5978b);
    }
}
