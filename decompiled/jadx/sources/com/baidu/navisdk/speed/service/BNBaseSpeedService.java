package com.baidu.navisdk.speed.service;

import android.os.Message;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.base.service.BNModuleBaseService;
import com.baidu.navisdk.pageframe.logic.C5397a;
import com.baidu.navisdk.speed.constant.InterfaceC6448a;
import com.baidu.navisdk.speed.model.C6457c;
import com.baidu.navisdk.util.common.EnumC7268i;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class BNBaseSpeedService<C extends C5397a> extends BNModuleBaseService<C> {

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f29825m;

    /* JADX INFO: renamed from: v */
    private final C6457c m31487v() {
        return (C6457c) this.f29825m.getValue();
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() != InterfaceC6448a.a.f29790a.m31449a()) {
            return super.mo19154a(c4323a);
        }
        C6457c c6457cM31487v = m31487v();
        Object objM19127a = c4323a.m19127a("paramA");
        objM19127a.getClass();
        c6457cM31487v.m31477a(((Number) objM19127a).doubleValue());
        return null;
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService
    /* JADX INFO: renamed from: c */
    public void mo19738c(Message message) {
        message.getClass();
        super.mo19738c(message);
        int i10 = message.what;
        if (i10 == 4405) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_TYPE_SpeedLimit_Update");
            }
            m31487v().m31478a(message.arg1);
            return;
        }
        if (i10 != 4429) {
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_Type_SpeedValue_Hide");
        }
        m31487v().m31479a(message.arg1 == 0);
    }

    @Override // com.baidu.navisdk.base.service.ModuleService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m31487v().m31480b();
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService, com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNSpeedService";
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService
    /* JADX INFO: renamed from: t */
    public int[] mo19739t() {
        return new int[]{4405, 4429};
    }
}
