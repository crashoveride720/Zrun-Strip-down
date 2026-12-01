package com.baidu.navisdk.pronavi.jmode.logic.service;

import android.os.Bundle;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5741c;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGJEnlargeMapService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f27509q;

    /* JADX INFO: renamed from: y */
    private final C5741c m27827y() {
        return (C5741c) this.f27509q.getValue();
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        switch (c4323a.m19143f()) {
            case 7340033:
                m27827y().m27992c();
                break;
            case 7340034:
                m27827y().m27990a((Bundle) c4323a.m19127a("paramA"), true);
                break;
            case 7340035:
                if (RouteGuideFSM.getInstance().isTopState(RGFSMTable.FsmState.EnlargeRoadmap)) {
                    m27827y().m27990a((Bundle) c4323a.m19127a("paramA"), false);
                }
                break;
        }
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGJEnlargeMapService";
    }
}
