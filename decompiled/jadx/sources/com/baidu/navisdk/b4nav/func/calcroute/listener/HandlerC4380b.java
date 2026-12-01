package com.baidu.navisdk.b4nav.func.calcroute.listener;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.C4582f;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.calcroute.listener.b */
/* JADX INFO: loaded from: classes2.dex */
public class HandlerC4380b extends AbstractHandlerC7427b {

    /* JADX INFO: renamed from: a */
    private InterfaceC4379a f21420a;

    /* JADX INFO: renamed from: a */
    public void m19524a(InterfaceC4379a interfaceC4379a) {
        this.f21420a = interfaceC4379a;
    }

    @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
    public void careAbout() {
        observe(4401);
        observe(4098);
        observe(4415);
        observe(4447);
        observe(4536);
    }

    @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
    public void onMessage(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ResultMsgHandler", "onMessage --> what = " + message.what + ", arg1 = " + message.arg1 + ", arg2 = " + message.arg2 + ", object = " + message.obj);
        }
        int i10 = message.what;
        if (i10 == 4098) {
            LogUtil.m37974e("ResultMsgHandler", "NavDrivingCar===MSG_NAVI_STATUS_CHANGE nMsgType=" + message.arg1);
            if (BNSettingManager.isShowJavaLog()) {
                SDKDebugFileUtil.get(SDKDebugFileUtil.RoutePlan_FILENAME).add("NavDrivingCar===MSG_NAVI_STATUS_CHANGE nMsgType=" + message.arg1);
            }
            int i11 = message.arg1;
            if (i11 == 6) {
                InterfaceC4379a interfaceC4379a = this.f21420a;
                if (interfaceC4379a != null) {
                    interfaceC4379a.m19521a(3040);
                    return;
                }
                return;
            }
            if (i11 == 2) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("ResultMsgHandler", "NavDrivingCar===MSG_NAVI_STATUS_CHANGE & SUB_NAVI_STATUS_YAWING");
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "驾车页开始偏航...");
                }
                InterfaceC4379a interfaceC4379a2 = this.f21420a;
                if (interfaceC4379a2 != null) {
                    interfaceC4379a2.m19521a(ARPMessageType.MSG_TYPE_MUSIC_RESET_RES);
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 4401) {
            if (i10 == 4415) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("ResultMsgHandler", "NavDrivingCar===MSG_NAVI_RC_Change msg.arg1=" + message.arg1);
                }
                InterfaceC4379a interfaceC4379a3 = this.f21420a;
                if (interfaceC4379a3 != null) {
                    interfaceC4379a3.m19523a(ARPMessageType.MSG_TYPE_MUSIC_RESET, Boolean.valueOf(message.arg1 == 1));
                    return;
                }
                return;
            }
            if (i10 == 4447) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("ResultMsgHandler", "NavDrivingCar===Message_Type_RcPredication msg.arg1=" + message.arg1);
                }
                InterfaceC4379a interfaceC4379a4 = this.f21420a;
                if (interfaceC4379a4 != null) {
                    interfaceC4379a4.m19523a(1051, Boolean.valueOf(message.arg1 == 1));
                    return;
                }
                return;
            }
            if (i10 != 4536) {
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("ResultMsgHandler", "NavDrivingCar===MSG_NAVI_TYPE_RC_ACTIVE_UPDATE msg.arg1=" + message.arg1);
            }
            InterfaceC4379a interfaceC4379a5 = this.f21420a;
            if (interfaceC4379a5 != null) {
                interfaceC4379a5.m19523a(1054, Boolean.valueOf(message.arg1 == 1));
                return;
            }
            return;
        }
        if (message.arg2 == 2) {
            Bundle bundle = new Bundle();
            int iM20338a = BNRoutePlaner.getInstance().m20338a(new ArrayList<>(), bundle);
            LogUtil.m37974e("ResultMsgHandler", "onMessage() subResult=" + iM20338a);
            if (bundle.containsKey("enToastType")) {
                LogUtil.m37974e("ResultMsgHandler", "onMessage() enToastType=" + bundle.containsKey("enToastType"));
                C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
                if (c4927f != null && bundle.containsKey("enToastType")) {
                    c4927f.m22512h(bundle.getInt("enToastType"));
                }
                if (c4927f != null && bundle.containsKey("bAvoidRouteType")) {
                    c4927f.m22498c(bundle.getBoolean("bAvoidRouteType"));
                }
            }
            if (bundle.containsKey("enPlanNetMode")) {
                LogUtil.m37974e("ResultMsgHandler", "onMessage() enPlanNetMode=" + bundle.getInt("enPlanNetMode"));
                BNRoutePlaner.getInstance().m20370r(bundle.getInt("enPlanNetMode"));
            }
            if (iM20338a == 1) {
                BNRoutePlaner.getInstance().m20501g(2);
                BNRoutePlaner.getInstance().m20505i(1);
            } else if (iM20338a == 2) {
                BNRoutePlaner.getInstance().m20505i(2);
                BNRoutePlaner.getInstance().m20501g(3);
            }
            C4582f.m20417c(null, 67);
            BNRoutePlaner.getInstance().m20486a(BNRoutePlaner.getInstance().m20500g(), 67, 0);
        }
    }
}
