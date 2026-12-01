package com.baidu.navisdk.p159ui.routeguide.asr;

import com.baidu.navisdk.asr.C4337d;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.p123i.InterfaceC4348f;
import com.baidu.navisdk.asr.p123i.InterfaceC4351i;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4758f;
import com.baidu.navisdk.module.asr.EnumC4974d;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.asr.instruction.C6743b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7278n;
import java.util.HashSet;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6739b {

    /* JADX INFO: renamed from: a */
    private static boolean f31910a = false;

    /* JADX INFO: renamed from: b */
    private static C6740c f31911b;

    /* JADX INFO: renamed from: c */
    private static C4751a.a f31912c = new b();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.b$b */
    public class b implements C4751a.a {
        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if ((obj instanceof C4758f) && ((C4758f) obj).f22437a) {
                C6741d.m33915k().m33916a(1, true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33902a(C5978b c5978b) {
        if (f31911b == null) {
            f31911b = new C6740c();
        }
        f31911b.m33908a(c5978b);
        f31911b.m33909e();
        C4338e.m19198E().m19224a(f31911b);
        C4338e c4338eM19198E = C4338e.m19198E();
        EnumC4974d enumC4974d = EnumC4974d.INSTANCE;
        c4338eM19198E.m19225a(enumC4974d);
        enumC4974d.m22776a("0");
        C4338e.m19198E().m19226a(C6738a.m33898d());
        C4337d.m19191a(new a());
        if (C5369b.m25766i().mo21375h()) {
            C6743b.m33938a(c5978b, m33900a());
        } else {
            C6743b.m33937a(c5978b);
        }
        C6741d.m33915k().m33917a(C4338e.m19198E());
        if (BNSettingManager.getAsrCloseWakeUpPowerSave()) {
            C6741d.m33915k().m33916a(1, true);
        }
        C4751a.m21395a().m21400a(f31912c, C4758f.class, new Class[0]);
    }

    /* JADX INFO: renamed from: b */
    public static void m33904b() {
        C4338e.m19198E().m19225a((InterfaceC4351i) null);
        C4338e.m19198E().m19224a((InterfaceC4348f) null);
        C4338e.m19198E().m19218a();
        C6741d.m33915k().m33931g();
        C6740c c6740c = f31911b;
        if (c6740c != null) {
            c6740c.m33910f();
        }
        C4337d.m19194b();
        C4751a.m21395a().m21399a(f31912c);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.b$a */
    public class a implements C4337d.a {
        @Override // com.baidu.navisdk.asr.C4337d.a
        /* JADX INFO: renamed from: a */
        public boolean mo19197a() {
            return 2 == BNCommSettingManager.getInstance().getVoiceMode();
        }

        @Override // com.baidu.navisdk.asr.C4337d.a
        public void stopTTS() {
            TTSPlayerControl.stopVoiceTTSOutput();
        }

        @Override // com.baidu.navisdk.asr.C4337d.a
        /* JADX INFO: renamed from: a */
        public void mo19196a(String str) {
            TTSPlayerControl.playXDTTSText(str, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33903a(boolean z10) {
        f31910a = z10;
    }

    /* JADX INFO: renamed from: a */
    public static void m33901a(int i10) {
        if (i10 == 4102 && f31910a) {
            if (C7278n.m38183c(C4665a.m20958c().m20959a())) {
                BNCommSettingManager.getInstance().setPowerSaveMode(0);
            }
            f31910a = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static HashSet<String> m33900a() {
        return new HashSet<>();
    }
}
