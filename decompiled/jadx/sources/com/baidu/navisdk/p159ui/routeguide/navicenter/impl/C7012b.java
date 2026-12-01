package com.baidu.navisdk.p159ui.routeguide.navicenter.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4719g;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.module.international.C5101a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7012b extends AbstractC7015e {

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.b$a */
    public class a extends Handler {
        public a(C7012b c7012b, Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1003 && message.arg1 == 0) {
                C4918x c4918xM22471b = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22471b();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BaseProNaviImpl", "queryMyLocation：poi = " + c4918xM22471b);
                }
                if (c4918xM22471b == null || TextUtils.isEmpty(c4918xM22471b.f23487g)) {
                    return;
                }
                String str = "当前位于" + c4918xM22471b.f23487g;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                TTSPlayerControl.playTTS(str, 1);
            }
        }
    }

    public C7012b(BNavigatorLogic bNavigatorLogic) {
        super(bNavigatorLogic);
        new a(this, Looper.getMainLooper());
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.impl.AbstractC7015e, com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public boolean mo21283a(String str, ArrayList<String> arrayList) {
        RGRoutePlanFunc rGRoutePlanFunc;
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a()) || C7283p0.m38228d(str) || C5101a.m23461a(mo21276a())) {
            return false;
        }
        int iM37348a = C6784b.m34169g0().m34229f().m37348a();
        if (!C6784b.m34169g0().m34229f().m37349a(iM37348a)) {
            return super.mo21283a(str, arrayList);
        }
        C7411b.m39083r().m39087a("3.5.a", Integer.toString(iM37348a), "1", null);
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28226C();
        }
        C6823s.m34780f0().m34862a(false, false, false);
        return false;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.impl.AbstractC7015e, com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: c */
    public boolean mo21290c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseProNaviImpl", "refreshRoute ->");
        }
        if (!C6784b.m34170h0()) {
            LogUtil.m37974e("BaseProNaviImpl", "refreshRoute -> isNaviBegin=false, return !");
            return false;
        }
        C7411b.m39083r().m39089b("3.h");
        if (C5415a.m26041k().m26058h()) {
            C6822r.m34746h().m34760f();
        }
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.BrowseMap)) {
            C6784b.m34169g0().m34244u().m37277n();
        }
        if (!C7257c0.m38017d(C6784b.m34169g0().m34226e())) {
            TipTool.onCreateToastDialog(C6784b.m34169g0().m34226e(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_avoid_traffic_network_failture));
            LogUtil.m37974e("BaseProNaviImpl", "refreshRoute -> isNetworkAvailable = false");
            return false;
        }
        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410302", "410302");
        C6851a.m35113X1().m35152C1();
        boolean zMo21290c = super.mo21290c();
        C6741d.m33915k().m33924b(false);
        return zMo21290c;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.impl.AbstractC7015e, com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: h */
    public boolean mo21298h() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseProNaviImpl", "offlineToOnline ->");
        }
        if (!C6784b.m34170h0()) {
            LogUtil.m37974e("BaseProNaviImpl", "offlineToOnline -> isNaviBegin=false, return !");
            return false;
        }
        C7411b.m39083r().m39089b("3.h");
        if (C5415a.m26041k().m26058h()) {
            C6822r.m34746h().m34760f();
        }
        C6784b.m34169g0().m34244u().m37279p();
        C6828x.m34987a().m35364x1();
        boolean zMo21298h = super.mo21298h();
        C6741d.m33915k().m33924b(false);
        return zMo21298h;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public boolean mo21280a(int i10) {
        return mo37266c(i10, true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.impl.AbstractC7015e, com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public void mo21277a(int i10, InterfaceC4719g interfaceC4719g) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseProNaviImpl", "changePrefer(preferType, callback) -> preferType = " + i10);
        }
        if (!C6784b.m34170h0()) {
            LogUtil.m37974e("BaseProNaviImpl", "changePrefer -> isNaviBegin=false, return !");
        } else {
            super.mo21277a(i10, interfaceC4719g);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.impl.AbstractC7015e, com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i
    /* JADX INFO: renamed from: a */
    public boolean mo21284a(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseProNaviImpl", "setRoadConditionEnable -> enable = " + z10);
        }
        if (!C6784b.m34170h0()) {
            LogUtil.m37974e("BaseProNaviImpl", "setRoadConditionEnable -> isNaviBegin=false, return !");
            return false;
        }
        return super.mo21284a(z10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.impl.AbstractC7015e
    /* JADX INFO: renamed from: c */
    public boolean mo37266c(int i10, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseProNaviImpl", "setVoiceMode -> " + i10);
        }
        if (!C6784b.m34170h0()) {
            LogUtil.m37974e("BaseProNaviImpl", "setVoiceModeNovice -> isNaviBegin=false, return !");
            return false;
        }
        return super.mo37266c(i10, z10);
    }
}
