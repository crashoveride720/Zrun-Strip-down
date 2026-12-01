package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4686b;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.e */
/* JADX INFO: loaded from: classes3.dex */
public class C6961e implements InterfaceC4686b {

    /* JADX INFO: renamed from: f */
    public static final C6961e f33903f = new C6961e();

    /* JADX INFO: renamed from: c */
    private volatile C6963g f33906c;

    /* JADX INFO: renamed from: a */
    private boolean f33904a = false;

    /* JADX INFO: renamed from: d */
    private boolean f33907d = false;

    /* JADX INFO: renamed from: e */
    private int f33908e = 0;

    /* JADX INFO: renamed from: b */
    C6962f f33905b = new C6962f();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.e$a */
    public class a extends C6920u.l {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "onAutoHideWithoutClick");
            }
            C6961e.this.f33904a = true;
            C7411b.m39083r().m39087a("z.2.2", "1", "3", null);
            C6741d.m33915k().m33933i();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "onCancelBtnClick");
            }
            C6961e.this.f33904a = true;
            C7411b.m39083r().m39087a("z.2.2", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            C6741d.m33915k().m33933i();
            BNSettingManager.setDiySwitchGuideShowTimes(2);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "onConfirmBtnClick");
            }
            C6961e.this.f33904a = true;
            C7411b.m39083r().m39087a("z.2.2", "1", "1", null);
            C6741d.m33915k().m33933i();
            BNSettingManager.setDiyVoiceMode(0);
            C6961e.this.m36930b(0);
            C6961e.this.m36931b(true);
            BNSettingManager.setDiySwitchGuideShowTimes(2);
            TTSPlayerControl.playXDTTSText("已为您切换到标准模式播报", 1);
        }
    }

    private C6961e() {
    }

    /* JADX INFO: renamed from: g */
    private String m36925g() {
        int voiceMode;
        int iMo21175b;
        int i10;
        int i11;
        if (!m36934e() || C5232a.f25532j == 2 || !EnumC4802b.FUNC_DIY_NONLOCAL_GUIDE_TIPS.m21675b() || BNSettingManager.getDiySwitchGuideShowTimes() >= 2 || 2 == (voiceMode = BNCommSettingManager.getInstance().getVoiceMode()) || 3 == voiceMode || ((iMo21175b = mo21175b()) != 6 && iMo21175b != 1)) {
            return null;
        }
        if (!C6823s.m34780f0().m34878b(119)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "diy allowCommonNotificationShow false");
            }
            return null;
        }
        if (BNRoutePlaner.getInstance().m20332B()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "diy guide is offline");
            }
            return null;
        }
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        RoutePlanNode routePlanNodeM22508g = c4927f.m22508g();
        RoutePlanNode routePlanNodeM22523o = c4927f.m22523o();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeak", "diy guide,endNode:" + routePlanNodeM22508g);
            LogUtil.m37974e("DiySpeak", "diy guide,startNode:" + routePlanNodeM22523o);
        }
        if (routePlanNodeM22523o != null && (i11 = routePlanNodeM22523o.mDistrictID) > 0 && C4666b.m21056f(i11)) {
            return "当前不在常驻地，需要切换到标准模式播报吗？";
        }
        if ((routePlanNodeM22508g != null && (i10 = routePlanNodeM22508g.mDistrictID) > 0 && C4666b.m21056f(i10)) || C7270j.m38146a() > 100000) {
            return "行驶陌生路段，需要切换到标准模式播报吗？";
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeak", "diy guide is offline");
        }
        return null;
    }

    @Override // com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4686b
    /* JADX INFO: renamed from: a */
    public void mo21174a(JSONArray jSONArray) {
        C5044f.r rVar = C5044f.m23195c().f24125f;
        if (rVar != null) {
            if (!rVar.f24376a) {
                BNCommSettingManager.getInstance().setDiyVoiceModeOpen(false);
                int diyVoiceMode = BNCommSettingManager.getInstance().getDiyVoiceMode();
                BNSettingManager.setDiyVoiceMode(diyVoiceMode == 1 ? diyVoiceMode : 0);
            }
            if (rVar.f24377b) {
                BNCommSettingManager.getInstance().setDiyVoiceModeOpen(true);
            }
        }
        if (jSONArray != null) {
            try {
                this.f33905b.m36944a(jSONArray);
            } catch (JSONException e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("parseCloudConfig", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m36930b(int i10) {
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e("diyspeak", "setVoiceMode :" + i10);
        }
        m36924c(i10);
        if (i10 == 3) {
            i10 = 0;
        }
        BNRouteGuider.getInstance().setVoiceMode(i10);
    }

    /* JADX INFO: renamed from: c */
    public C6963g m36932c() {
        if (this.f33906c == null) {
            synchronized (C6961e.class) {
                try {
                    if (this.f33906c == null) {
                        this.f33906c = new C6963g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f33906c;
    }

    /* JADX INFO: renamed from: d */
    public int m36933d() {
        return this.f33908e;
    }

    /* JADX INFO: renamed from: e */
    public boolean m36934e() {
        return BNCommSettingManager.getInstance().getDiyVoiceModeOpen();
    }

    /* JADX INFO: renamed from: f */
    public void m36935f() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeak", "showDiySwitchToStandardModeGuide start");
        }
        String strM36925g = m36925g();
        if (TextUtils.isEmpty(strM36925g)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "showDiySwitchToStandardModeGuide tips null");
                return;
            }
            return;
        }
        if (!C6823s.m34780f0().m34878b(119)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "showDiySwitchToStandardModeGuide allowOperableNotificationShow false");
                return;
            }
            return;
        }
        this.f33904a = false;
        boolean zMo23955g = C6828x.m34987a().m35285f(119).m36311o(100).m36290e(30000).m36303k(2).m36277a(strM36925g).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_route_recommend)).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_ok)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_cancle)).m36314p(true).m36276a(new a()).mo23955g();
        if (!zMo23955g) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "diy guide show ret:" + zMo23955g);
                return;
            }
            return;
        }
        C7411b.m39083r().m39089b("z.2.1");
        BNSettingManager.setDiySwitchGuideShowTimes(BNSettingManager.getDiySwitchGuideShowTimes() + 1);
        TTSPlayerControl.stopVoiceTTSOutput();
        TTSPlayerControl.playFastRouteVoice();
        TTSPlayerControl.resumeVoiceTTSOutput();
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if ((2 == voiceMode || 3 == voiceMode) && !C6954y.m36851z().m36886w()) {
            return;
        }
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (!C4355a.m19359a(contextM20959a).m19367e("diy_node_strange")) {
            TTSPlayerControl.playXDTTSText(strM36925g, 1);
            return;
        }
        C4355a.m19359a(contextM20959a).m19362a("diy_node_strange");
        C4338e.m19198E().m19222a(new C4343a(strM36925g, new b(), false));
    }

    /* JADX INFO: renamed from: c */
    private void m36924c(int i10) {
        if (i10 == 3) {
            i10 = mo21175b();
        }
        if (i10 == 6 || i10 == 7 || i10 == 1 || i10 == 0) {
            this.f33908e = i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m36931b(boolean z10) {
        this.f33907d = z10;
    }

    @Override // com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4686b
    /* JADX INFO: renamed from: b */
    public int mo21175b() {
        return m36927a(false);
    }

    /* JADX INFO: renamed from: a */
    public int m36927a(boolean z10) {
        if (z10 && this.f33907d) {
            return m36926a(m36933d());
        }
        return m36926a(BNCommSettingManager.getInstance().getDiyVoiceMode());
    }

    /* JADX INFO: renamed from: a */
    public int m36926a(int i10) {
        if (m36934e()) {
            return i10;
        }
        return i10 == 1 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public C6962f m36928a() {
        return this.f33905b;
    }

    /* JADX INFO: renamed from: a */
    public void m36929a(int i10, long j10) {
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e("diyspeak", "setVoiceMode custom diyModeValue :" + j10 + ", " + i10);
        }
        m36924c(i10);
        BNRouteGuider.getInstance().setVoiceMode(i10, j10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.e$b */
    public class b extends AbstractC4346d {
        public b() {
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
        /* JADX INFO: renamed from: a */
        public void mo19280a(String str, boolean z10) {
            super.mo19280a(str, z10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeak", "intention :" + str + ", result : " + z10);
            }
            C6961e.this.f33904a = true;
            BNSettingManager.setDiySwitchGuideShowTimes(2);
            C6823s.m34780f0().m34941u();
            C6741d.m33915k().m33933i();
            if (!z10) {
                C7411b.m39083r().m39087a("z.2.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
                return;
            }
            C7411b.m39083r().m39087a("z.2.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "1", null);
            BNSettingManager.setDiyVoiceMode(0);
            C6961e.this.m36930b(0);
            C6961e.this.m36931b(true);
            TTSPlayerControl.playXDTTSText("已为您切换到标准模式播报", 1);
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            LogUtil.m37974e("DiySpeak", "showDiySwitchToStandardModeGuide stop");
            if (C6961e.this.f33904a) {
                return;
            }
            C7411b.m39083r().m39087a("z.2.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "3", null);
            C6823s.m34780f0().m34941u();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return interfaceC4353k.mo19328a("diy_player_mid");
        }
    }
}
