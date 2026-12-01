package com.baidu.navisdk.laneline.service;

import android.os.Message;
import com.baidu.navisdk.base.service.BNModuleBaseService;
import com.baidu.navisdk.laneline.model.C4825a;
import com.baidu.navisdk.laneline.repository.C4826a;
import com.baidu.navisdk.laneline.test.C4827a;
import com.baidu.navisdk.pageframe.logic.C5397a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class BNBaseLaneLineService<C extends C5397a> extends BNModuleBaseService<C> {

    /* JADX INFO: renamed from: m */
    private final C4825a f22783m;

    /* JADX INFO: renamed from: n */
    private final C4826a f22784n;

    /* JADX INFO: renamed from: v */
    private final void m21734v() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleSimulateHide");
        }
        this.f22783m.m21730a(false);
        throw null;
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService
    /* JADX INFO: renamed from: c */
    public void mo19738c(Message message) {
        message.getClass();
        super.mo19738c(message);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("handleRouteGuideMsg: onMessage ");
            sb2.append(message.what - 4096);
            sb2.append(", ");
            sb2.append(message.arg1);
            sb2.append(", ");
            sb2.append(message.arg2);
            enumC7268i.m38122e(str, sb2.toString());
        }
        if (enumC7268i.m38120d() && C4827a.f22785a.m21736a()) {
            this.f22784n.m21732b();
            throw null;
        }
        int i10 = message.what;
        if (i10 == 4100) {
            if (enumC7268i.m38120d() && C4827a.f22785a.m21736a()) {
                this.f22784n.m21732b();
                throw null;
            }
            return;
        }
        if (i10 == 4172) {
            int i11 = message.arg1;
            if (i11 == 0) {
                if (message.arg2 != 1) {
                    return;
                }
                m21734v();
                throw null;
            }
            if (i11 == 6 || i11 == 11) {
                m21734v();
                throw null;
            }
            return;
        }
        if (i10 == 4432) {
            m21734v();
            throw null;
        }
        if (i10 == 4388) {
            if (LogUtil.LOGGABLE && C4827a.f22785a.m21736a()) {
                LogUtil.m37974e(this.f22318g, "RGLaneLineController.DEBUG_LANE = true, return !");
                return;
            } else {
                this.f22784n.m21733c();
                throw null;
            }
        }
        if (i10 != 4389) {
            return;
        }
        if (LogUtil.LOGGABLE && C4827a.f22785a.m21736a()) {
            LogUtil.m37974e(this.f22318g, "RGLaneLineController.DEBUG_LANE = true, return !");
        } else {
            LogUtil.m37974e(this.f22318g, "MSG_NAVI_TYPE_LANE_INFO_HIDE");
            m21734v();
            throw null;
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
        this.f22784n.m21731a();
        throw null;
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService, com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNBaseLaneLineService";
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService
    /* JADX INFO: renamed from: t */
    public int[] mo19739t() {
        return new int[]{4388, 4389, 4172, 4432, 4100};
    }
}
