package com.baidu.navisdk.p159ui.routeguide.asr;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.asr.p123i.InterfaceC4348f;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.business.C5003a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.hjq.permissions.Permission;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6740c implements InterfaceC4348f {

    /* JADX INFO: renamed from: a */
    private final TTSPlayerControl.InterfaceC4617f f31913a = new a(this);

    /* JADX INFO: renamed from: g */
    private void m33905g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("XDVoice", "disposeStateBeforeEnterVoice curState = " + RouteGuideFSM.getInstance().getTopState());
        }
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.EnlargeRoadmap)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            return;
        }
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.BrowseMap)) {
            BNMapController.getInstance().recoveryHighLightRoute();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        } else if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.NearbySearch)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_NEARBY_SEARCH);
        } else if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m33906h() {
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.VOICE_STATE_ENTRY, new Bundle());
    }

    /* JADX INFO: renamed from: i */
    private void m33907i() {
        if (!RGFSMTable.FsmState.Voice.equals(RouteGuideFSM.getInstance().getTopState())) {
            RouteGuideFSM.getInstance().runRemoveState(RGFSMTable.FsmState.Voice);
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.VOICE_STATE_EXIT);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    /* JADX INFO: renamed from: a */
    public void mo19302a(boolean z10, boolean z11) {
        if (z10) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoiceRGAsrProcessor", "setVoiceInteractionNum()");
            }
            JNIGuidanceControl.getInstance().setVoiceInteractionNum();
        }
        C5003a.m22871f().m22872a();
        if (C6741d.m33915k().m33927c()) {
            m33906h();
        } else {
            C6851a.m35113X1().m35170I1();
        }
        C5231f.m24805o().mo24790i();
        C6851a.m35113X1().m35284e1();
        C6851a.m35113X1().m35173J1();
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    /* JADX INFO: renamed from: b */
    public void mo19304b(String str) {
        BNSettingManager.setXDInstructionCount(str, BNSettingManager.getXDInstructionCount(str) + 1);
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    /* JADX INFO: renamed from: c */
    public void mo19306c() {
        C6741d.m33915k().m33918a(C6741d.c.AID);
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    /* JADX INFO: renamed from: d */
    public void mo19307d() {
        if (C6741d.m33915k().m33927c()) {
            m33905g();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m33909e() {
        TTSPlayerControl.addTTSPlayStateListener(this.f31913a);
    }

    /* JADX INFO: renamed from: f */
    public void m33910f() {
        TTSPlayerControl.removeTTSPlayStateListener(this.f31913a);
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    public void onStop() {
        TTSPlayerControl.stopVoiceTTSOutput();
        if (C6741d.m33915k().m33927c()) {
            C6784b.m34169g0().m34249z();
            C6823s.m34780f0().m34934p();
            if (!C6823s.m34780f0().m34932n(133)) {
                C6823s.m34780f0().m34856a(false);
            }
            m33907i();
        } else {
            C6851a.m35113X1().m35331o0();
        }
        C5231f.m24805o().mo24785d();
        C6851a.m35113X1().m35284e1();
        C6741d.m33915k().m33918a(C6741d.c.NORMAL);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.c$a */
    public class a extends TTSPlayerControl.C4618g {

        /* JADX INFO: renamed from: a */
        private boolean f31914a = false;

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.c$a$a, reason: collision with other inner class name */
        public class RunnableC21531a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f31915a;

            public RunnableC21531a(String str) {
                this.f31915a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                EnumC7268i enumC7268i = EnumC7268i.ASR;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("XDVoiceRGAsrProcessor", "onPlayStart() speechId = " + this.f31915a);
                }
                if (TextUtils.isEmpty(this.f31915a) || !this.f31915a.startsWith("ASRDisable-")) {
                    return;
                }
                a.this.f31914a = true;
                C6741d.m33915k().m33923b(4, false);
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.c$a$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f31917a;

            public b(String str) {
                this.f31917a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                EnumC7268i.ASR.m38122e("XDVoiceRGAsrProcessor", "onPlayEnd() isDisableByTTS = " + a.this.f31914a + " speechid =" + this.f31917a);
                if (a.this.f31914a) {
                    a.this.f31914a = false;
                    C6741d.m33915k().m33923b(4, true);
                }
            }
        }

        public a(C6740c c6740c) {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
            C4342i.m19271a(new RunnableC21531a(str));
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            C4342i.m19271a(new b(str));
        }
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    /* JADX INFO: renamed from: b */
    public boolean mo19305b() {
        return true;
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    /* JADX INFO: renamed from: a */
    public void mo19301a(String str) {
    }

    /* JADX INFO: renamed from: a */
    public void m33908a(C5978b c5978b) {
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    /* JADX INFO: renamed from: a */
    public void mo19299a(int i10) {
        C7411b.m39083r().m39087a("3.c.z", null, null, "1");
        if (!BNCommSettingManager.getInstance().isXDAwakened() && i10 == 0) {
            BNCommSettingManager.getInstance().setXDAwakened();
        }
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_up"));
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    /* JADX INFO: renamed from: a */
    public void mo19300a(C4675a c4675a) {
        if (c4675a == null) {
            return;
        }
        String str = c4675a.f22325d;
        c4675a.f22324c = str;
        if (TextUtils.isEmpty(str) || !c4675a.f22325d.contains(JarUtils.getResources().getString(C4662R.string.nav_voice_disable_keyword))) {
            return;
        }
        c4675a.f22330i = "ASRDisable-";
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4348f
    /* JADX INFO: renamed from: a */
    public boolean mo19303a() {
        if (C5044f.m23195c().f24119c.f24321v != 0) {
            return false;
        }
        try {
            if (C4665a.m20958c().m20959a() != null) {
                if (C4665a.m20958c().m20959a().getPackageManager().checkPermission(Permission.RECORD_AUDIO, C7261e0.m38058g()) == 0) {
                    return true;
                }
            }
        } catch (Exception e10) {
            EnumC7268i.ASR.m38122e("XDVoiceRGAsrProcessor", "isAsrCanWork Exception !!!! - " + e10);
        }
        return false;
    }
}
