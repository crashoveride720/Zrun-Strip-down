package com.baidu.navisdk.pronavi.p154ui.floatguide;

import android.os.Bundle;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6923x;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGFloatViewComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C6923x f28662s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGFloatViewComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m29996K() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("hideRGFloatView : ");
            sb2.append(this.f28662s == null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        C6923x c6923x = this.f28662s;
        if (c6923x == null || !c6923x.m36354b()) {
            return;
        }
        C6923x c6923x2 = this.f28662s;
        c6923x2.getClass();
        c6923x2.m36353a();
    }

    /* JADX INFO: renamed from: L */
    private final void m29997L() {
        if (((C5978b) this.f22320i).m26181F() || C7050b.m37593d() == 0 || !C6784b.m34170h0() || ((C5978b) this.f22320i).m26194c(RGFSMTable.FsmState.ArriveDest) || C6813d.m34556K().m34634m()) {
            return;
        }
        if (!EnumC4802b.FUNC_FLOAT_SETTING.m21675b() && C4820j.m21710e()) {
            LogUtil.m37974e(this.f22318g, "FUNC_FLOAT_SETTING = false!");
            return;
        }
        if (C5255k.f25694d) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showRGFloatViewIfNeeded: hasClosedFoatView");
                return;
            }
            return;
        }
        if (C6784b.m34169g0().m34174D()) {
            if (!C4666b.m21057f("android.settings.action.MANAGE_OVERLAY_PERMISSION") && C4820j.m21710e()) {
                C7411b.m39083r().m39089b("3.x.6");
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(this.f22318g, "showRGFloatView success has no permission");
                    return;
                }
                return;
            }
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(this.f22318g, "showRGFloatView success has permission");
            }
            if (BNCommSettingManager.getInstance().getPrefFloatSwitch() || !C4820j.m21710e()) {
                if (this.f28662s == null) {
                    this.f28662s = new C6923x();
                }
                C6923x c6923x = this.f28662s;
                if (c6923x != null) {
                    c6923x.m36355c();
                }
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: A */
    public void mo28917A() {
        super.mo28917A();
        if (C6784b.m34170h0()) {
            m29997L();
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: B */
    public void mo28918B() {
        super.mo28918B();
        m29996K();
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        if (C15526s.m79938b(str2, RGFSMTable.FsmState.ArriveDest) ? true : C15526s.m79938b(str2, RGFSMTable.FsmState.IndoorPark)) {
            m29996K();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        try {
            m29996K();
            this.f28662s = null;
        } catch (Exception e10) {
            LogUtil.m37974e(this.f22318g, "reset hideRGFloatView e:" + e10.getMessage());
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        m29996K();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGFloatViewComponent";
    }
}
