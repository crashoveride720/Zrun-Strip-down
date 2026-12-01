package com.baidu.navisdk.speed.service;

import android.os.Message;
import com.baidu.navisdk.base.service.BNModuleBaseService;
import com.baidu.navisdk.pageframe.logic.C5397a;
import com.baidu.navisdk.speed.model.C6456b;
import com.baidu.navisdk.speed.model.C6457c;
import com.baidu.navisdk.util.common.EnumC7268i;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public class BNBaseIntervalSpeedService<C extends C5397a> extends BNModuleBaseService<C> {

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f29824m;

    /* JADX INFO: renamed from: v */
    private final C6456b m31486v() {
        return (C6456b) this.f29824m.getValue();
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService
    /* JADX INFO: renamed from: c */
    public void mo19738c(Message message) {
        message.getClass();
        super.mo19738c(message);
        int i10 = message.what;
        if (i10 == 4172) {
            int i11 = message.arg1;
            if (i11 == 0) {
                if (message.arg2 == 1) {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg: CHECK_OTHER_ROUTE_SWITCH_SUCCESS");
                    }
                    m31486v().m31474b();
                    return;
                }
                return;
            }
            if (i11 == 6 || i11 == 11) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(this.f22318g, "handleRouteGuideMsg: CHECK_OTHER_ROUTE_FORCE_SWITCH_SUCESS or CHECK_OTHER_ROUTE_STATUS_offline_to_online_suc");
                }
                m31486v().m31474b();
                return;
            }
            return;
        }
        if (i10 == 4432) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_Type_DrivingRouteChange");
            }
            m31486v().m31474b();
            return;
        }
        switch (i10) {
            case 4383:
                EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
                if (enumC7268i4.m38120d()) {
                    enumC7268i4.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_TYPE_INTERVAL_CAMERA_OUT_MAP_SHOW");
                }
                m31486v().m31473a(message.arg1, message.arg2, ((C6457c) m21129l().m25951b(C6457c.class)).m31481c());
                break;
            case 4384:
                EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
                if (enumC7268i5.m38120d()) {
                    enumC7268i5.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_TYPE_INTERVAL_CAMERA_OUT_MAP_UPDATE");
                }
                m31486v().m31472a(message.arg1, message.arg2);
                break;
            case 4385:
                EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
                if (enumC7268i6.m38120d()) {
                    enumC7268i6.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_TYPE_INTERVAL_CAMERA_OUT_MAP_HIDE");
                }
                m31486v().m31475c();
                break;
        }
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService, com.baidu.navisdk.base.service.ModuleService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    @Override // com.baidu.navisdk.base.service.ModuleService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m31486v().m25962a();
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService, com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNIntervalSpeedService";
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService
    /* JADX INFO: renamed from: t */
    public int[] mo19739t() {
        return new int[]{4172, 4432, 4383, 4384, 4385};
    }
}
