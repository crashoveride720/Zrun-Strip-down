package com.baidu.navisdk.pronavi.logic.service.settings;

import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.pronavi.data.model.C5479t;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSettingsService<C extends C5758a> extends RGBaseLogicService<C> implements InterfaceC5873a {

    /* JADX INFO: renamed from: q */
    private final C5479t f27998q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSettingsService(C c10) {
        super(c10);
        c10.getClass();
        this.f27998q = (C5479t) c10.m25951b(C5479t.class);
    }

    @Override // com.baidu.navisdk.pronavi.logic.service.settings.InterfaceC5873a
    /* JADX INFO: renamed from: a */
    public void mo28581a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateSettingMapMode: " + i10);
        }
        if (i10 == 1) {
            BNCommSettingManager.getInstance().setMapMode(1);
        } else if (i10 == 2) {
            BNCommSettingManager.getInstance().setMapMode(2);
        }
        this.f27998q.m26642a(i10);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSettingsService";
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 528385) {
            this.f27998q.m26646d().setValue(Integer.valueOf(c4323a.m19135c("paramA")));
            return null;
        }
        if (iM19143f != 528386) {
            return super.mo19154a(c4323a);
        }
        this.f27998q.m26643a(c4323a.m19134b("paramA"));
        return null;
    }
}
