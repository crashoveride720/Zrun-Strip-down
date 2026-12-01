package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import android.content.Context;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6895j;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.umeng.commonsdk.statistics.UMErrorCode;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.h */
/* JADX INFO: loaded from: classes3.dex */
public class C6964h {

    /* JADX INFO: renamed from: a */
    private C6920u f33953a;

    /* JADX INFO: renamed from: b */
    private C6920u f33954b;

    /* JADX INFO: renamed from: c */
    private C6895j f33955c;

    /* JADX INFO: renamed from: d */
    private C6895j f33956d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.h$a */
    public class a implements AbstractC6919t.d {
        public a(C6964h c6964h) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
        public void onDismiss() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showChangeShortModeGuide onDismiss() ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.h$b */
    public class b extends C6920u.l {
        public b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showChangeShortModeGuide onAutoHideWithoutClick() ");
            }
            C4338e.m19198E().m19241d();
            C6964h.this.m36974c();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().m39087a("3.i.1", "", "0", null);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showChangeShortModeGuide onCancelBtnClick() ");
            }
            C4338e.m19198E().m19241d();
            C6964h.this.m36974c();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C7411b.m39083r().m39087a("3.i.1", "", null, "0");
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showChangeShortModeGuide onConfirmBtnClick() ");
            }
            C4338e.m19198E().m19265z();
            C4338e.m19198E().m19241d();
            C6961e c6961e = C6961e.f33903f;
            c6961e.m36931b(true);
            c6961e.m36930b(1);
            C6964h.this.m36978e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.h$d */
    public class d implements AbstractC6919t.d {
        public d(C6964h c6964h) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
        public void onDismiss() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "onDismiss() ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.h$e */
    public class e implements AbstractC6919t.d {
        public e(C6964h c6964h) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
        public void onDismiss() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showAutoSwitchGuide onDismiss() ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.h$f */
    public class f extends C6920u.l {
        public f() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showAutoSwitchGuide onAutoHideWithoutClick() ");
            }
            C4338e.m19198E().m19241d();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().m39087a("3.i.2", "", "0", null);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showAutoSwitchGuide onCancelBtnClick() ");
            }
            C4338e.m19198E().m19241d();
            C6964h.this.m36972b();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C7411b.m39083r().m39087a("3.i.2", "", null, "0");
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showAutoSwitchGuide onConfirmBtnClick() ");
            }
            C4338e.m19198E().m19241d();
            C6964h.this.m36976d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m36972b() {
        BNCommSettingManager.getInstance().setDiySpeakAutoChangeAidCancelCount(BNCommSettingManager.getInstance().getDiySpeakAutoChangAidCancelCount() + 1);
        if (BNCommSettingManager.getInstance().getDiySpeakAutoChangAidCancelCount() == 2) {
            TTSPlayerControl.playXDTTSText(C7080b.m37807g(C4662R.string.nsdk_string_diy_speak_music_later_setting), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m36974c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNDiySpeakMusicNotification", "cancelChangeShortModeGuide() ");
        }
        BNCommSettingManager.getInstance().setDiySpeakMusicAidCount(2);
        C6895j c6895j = this.f33955c;
        if (c6895j == null || !c6895j.mo23778f()) {
            C6895j c6895jM35925k = C6828x.m34987a().m35278e(UMErrorCode.E_UM_BE_EMPTY_URL_PATH).m35916c(C7080b.m37807g(C4662R.string.nsdk_string_diy_speak_music_continue_now_mode)).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m35925k(100);
            this.f33955c = c6895jM35925k;
            c6895jM35925k.m35908a(new d(this));
            this.f33955c.mo23955g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m36976d() {
        BNCommSettingManager.getInstance().setDiySpeakMusicAidCount(2);
        BNCommSettingManager.getInstance().setDiySpeakAutoChangeInMusic(true);
        C6895j c6895jM35925k = C6828x.m34987a().m35278e(UMErrorCode.E_UM_BE_EMPTY_URL_PATH).m35916c(C7080b.m37807g(C4662R.string.nsdk_string_diy_speak_music_save_setting)).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_success)).m35925k(100);
        this.f33956d = c6895jM35925k;
        c6895jM35925k.mo23955g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m36978e() {
        if (!C6823s.m34780f0().m34878b(UMErrorCode.E_UM_BE_EMPTY_URL_PATH)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showAutoSwitchGuide allowOperableNotificationShow false");
                return;
            }
            return;
        }
        C6920u c6920uM36274a = C6828x.m34987a().m35285f(UMErrorCode.E_UM_BE_EMPTY_URL_PATH).m36311o(100).m36290e(-1).m36303k(2).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_quiet_mode_close)).m36277a(C7080b.m37807g(C4662R.string.nsdk_string_diy_speak_music_auto_switch_short_mode)).m36282b((CharSequence) C7080b.m37807g(C4662R.string.nsdk_string_diy_speak_music_auto_switch_short_mode_subtitle)).m36287c("需要").m36283b("取消").m36314p(true).m36276a(new f()).m36274a(new e(this));
        this.f33954b = c6920uM36274a;
        c6920uM36274a.mo23955g();
        String strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_diy_speak_music_auto_switch_short_mode_voice);
        if (!C4355a.m19359a(C4665a.m20958c().m20959a()).m19367e("diy_music_2")) {
            TTSPlayerControl.playXDTTSText(strM37807g, 1);
        } else {
            C4338e.m19198E().m19222a(new C4343a(strM37807g, new g(), false));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36979a() {
        if (!C6823s.m34780f0().m34878b(UMErrorCode.E_UM_BE_NOT_MAINPROCESS)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNDiySpeakMusicNotification", "showChangeShortModeGuide allowOperableNotificationShow false");
                return;
            }
            return;
        }
        C6920u c6920uM36274a = C6828x.m34987a().m35285f(UMErrorCode.E_UM_BE_NOT_MAINPROCESS).m36311o(100).m36290e(-1).m36303k(2).m36314p(true).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_quiet_mode_close)).m36277a(C7080b.m37807g(C4662R.string.nsdk_string_diy_speak_music_notifi_short_mode)).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_ok)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_diy_speak_notify_cancel)).m36276a(new b()).m36274a(new a(this));
        this.f33953a = c6920uM36274a;
        c6920uM36274a.mo23955g();
        String strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_diy_speak_music_notifi_short_mode_voice);
        TTSPlayerControl.stopVoiceTTSOutput();
        TTSPlayerControl.playFastRouteVoice();
        TTSPlayerControl.resumeVoiceTTSOutput();
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (!C4355a.m19359a(contextM20959a).m19367e("diy_music")) {
            TTSPlayerControl.playXDTTSText(strM37807g, 1);
            return;
        }
        C4355a.m19359a(contextM20959a).m19362a("diy_music");
        C4338e.m19198E().m19222a(new C4343a(strM37807g, new c(), false));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.h$g */
    public class g extends AbstractC4346d {
        public g() {
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
        /* JADX INFO: renamed from: a */
        public void mo19280a(String str, boolean z10) {
            super.mo19280a(str, z10);
            C4338e.m19198E().m19241d();
            C6823s.m34780f0().m34941u();
            if (z10) {
                C7411b.m39083r().m39087a("3.i.2", "", null, "1");
                C6964h.this.m36976d();
            } else {
                C7411b.m39083r().m39087a("3.i.2", "", "1", null);
                C6964h.this.m36972b();
            }
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return interfaceC4353k.mo19328a("diy_music_auto_switch_guide");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.h$c */
    public class c extends AbstractC4346d {
        public c() {
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
        /* JADX INFO: renamed from: a */
        public void mo19280a(String str, boolean z10) {
            super.mo19280a(str, z10);
            C6823s.m34780f0().m34941u();
            C4338e.m19198E().m19265z();
            C4338e.m19198E().m19241d();
            if (!z10) {
                C7411b.m39083r().m39087a("3.i.1", "", "1", null);
                C6964h.this.m36974c();
                return;
            }
            C7411b.m39083r().m39087a("3.i.1", "", null, "1");
            C6961e c6961e = C6961e.f33903f;
            c6961e.m36931b(true);
            c6961e.m36930b(1);
            C6964h.this.m36978e();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            C6823s.m34780f0().m34941u();
            C6964h.this.m36974c();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return interfaceC4353k.mo19328a("diy_set_mid_when_music_play");
        }
    }
}
