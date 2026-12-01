package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import android.media.AudioManager;
import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4757e;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.util.common.C7254b;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.listener.C7354a;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.g */
/* JADX INFO: loaded from: classes3.dex */
public class C6963g implements C4751a.a {

    /* JADX INFO: renamed from: d */
    private int f33938d;

    /* JADX INFO: renamed from: j */
    private AudioManager f33944j;

    /* JADX INFO: renamed from: k */
    private C6964h f33945k;

    /* JADX INFO: renamed from: a */
    private int f33935a = 0;

    /* JADX INFO: renamed from: b */
    private long f33936b = 0;

    /* JADX INFO: renamed from: c */
    private int f33937c = 600000;

    /* JADX INFO: renamed from: e */
    private boolean f33939e = false;

    /* JADX INFO: renamed from: f */
    private boolean f33940f = false;

    /* JADX INFO: renamed from: g */
    private boolean f33941g = false;

    /* JADX INFO: renamed from: h */
    private boolean f33942h = false;

    /* JADX INFO: renamed from: i */
    private boolean f33943i = true;

    /* JADX INFO: renamed from: l */
    private boolean f33946l = false;

    /* JADX INFO: renamed from: m */
    private AbstractC7421f<String, String> f33947m = new a("BNDiySpeakMusic", null);

    /* JADX INFO: renamed from: n */
    private HandlerC7426a f33948n = new b();

    /* JADX INFO: renamed from: o */
    private TTSPlayerControl.InterfaceC4617f f33949o = new c();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.g$a */
    public class a extends AbstractC7421f {
        public a(String str, Object obj) {
            super(str, obj);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public Object execute() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "execute() ");
            }
            boolean zM36961g = C6963g.this.m36961g();
            C6963g c6963g = C6963g.this;
            if (zM36961g) {
                c6963g.m36966k();
            } else {
                if (c6963g.f33944j == null) {
                    return null;
                }
                boolean zIsMusicActive = C6963g.this.f33944j.isMusicActive();
                boolean zM35187O0 = C6828x.m34987a().m35187O0();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "execute() mPreMusicActive · = " + C6963g.this.f33943i + " isNowMusicActive = " + zIsMusicActive + " recordTime = " + C6963g.this.f33935a + " isVdrGuide = " + zM35187O0);
                }
                if ((C6963g.this.f33943i || zIsMusicActive) && !zM35187O0) {
                    C6963g.m36950b(C6963g.this, 5000);
                } else {
                    C6963g.this.f33935a = 0;
                }
                boolean zM36967a = C6963g.this.m36967a();
                C6963g c6963g2 = C6963g.this;
                if (zM36967a) {
                    c6963g2.m36965j();
                    C6963g.this.m36970d();
                    return null;
                }
                c6963g2.f33943i = zIsMusicActive;
                C6963g.this.m36966k();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.g$b */
    public class b extends HandlerC7426a {
        public b() {
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "handlePhoneMsg() message is " + message);
            }
            if (message.what == 5556) {
                int i10 = message.arg1;
                if (i10 == 1 || i10 == 3) {
                    C6963g.this.f33942h = true;
                    C6963g.this.m36962h();
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    C6963g.this.f33942h = false;
                    C6963g.this.m36964i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.g$c */
    public class c extends TTSPlayerControl.C4618g {
        public c() {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "onPlayStart() ");
            }
            C6963g.this.f33941g = true;
            C6963g.this.m36962h();
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "onPlayEnd() ");
            }
            C6963g.this.f33941g = false;
            C6963g.this.m36964i();
        }
    }

    public C6963g() {
        try {
            this.f33945k = new C6964h();
            AudioManager audioManager = (AudioManager) C4665a.m20958c().m20959a().getSystemService(AudioConfig.DIR_AUDIO);
            this.f33944j = audioManager;
            if (audioManager == null && LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "BNDiySpeakMusicMonitor() audioManager is null");
            }
        } catch (Exception e10) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "constructor error is " + e10.getMessage());
            LogUtil.printCallStack();
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m36957e() {
        int i10;
        int i11;
        if (!C4820j.m21710e()) {
            return false;
        }
        C6961e c6961e = C6961e.f33903f;
        if (c6961e.m36927a(true) == 1 || c6961e.m36927a(true) == 6) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "canStart() mode is " + c6961e.m36927a(true));
            }
            return false;
        }
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        RoutePlanNode routePlanNodeM22508g = c4927f.m22508g();
        RoutePlanNode routePlanNodeM22523o = c4927f.m22523o();
        boolean z10 = routePlanNodeM22523o != null && (i11 = routePlanNodeM22523o.mDistrictID) > 0 && C4666b.m21056f(i11);
        boolean z11 = (routePlanNodeM22508g != null && (i10 = routePlanNodeM22508g.mDistrictID) > 0 && C4666b.m21056f(i10)) || C7270j.m38146a() > 100000;
        if (!z11 && !z10) {
            if (C5232a.f25532j != 2) {
                return true;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "canStart() isDemoGPS");
            }
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "canStart() isEndNodeStrange = " + z11 + " isStartNodeStrange = " + z10);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private void m36958f() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f33947m, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public boolean m36961g() {
        if (C4338e.m19198E().m19259t()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "hasInterruptEvent() xd is waking");
            }
            return true;
        }
        if (C7254b.m37981b().m37982a() != 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "hasInterruptEvent() phone is not idle");
            }
            return true;
        }
        if (!TTSPlayerControl.getTTSPlayStatus()) {
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "hasInterruptEvent() tts is playing");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m36962h() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "onInterruptEventStart() mHasEventInterrupted = " + this.f33939e + " isInXD = " + this.f33940f + " isInTTS = " + this.f33941g + " isInPhoning = " + this.f33942h + " mPreMusicActive = " + this.f33943i + " mRecordedTimeTag = " + this.f33936b);
        }
        if (this.f33940f || this.f33941g || this.f33942h) {
            if (!this.f33939e) {
                if (this.f33943i) {
                    this.f33935a = (int) (((long) this.f33935a) + (System.currentTimeMillis() - this.f33936b));
                }
                m36958f();
            }
            this.f33939e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m36964i() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "onInterruptEventStop() hasEventInterrpted = " + this.f33939e + " isInXD = " + this.f33940f + " isInTTS = " + this.f33941g + " isInPhoning = " + this.f33942h);
        }
        if (this.f33940f || this.f33941g || this.f33942h) {
            return;
        }
        if (this.f33939e) {
            this.f33939e = false;
            m36966k();
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "onInterruptEventStop() in special");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m36965j() {
        int iM38148b = C7270j.m38148b();
        Bundle bundleM36437h = C6929b0.m36405D().m36437h();
        if (bundleM36437h != null && bundleM36437h.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime)) {
            iM38148b = bundleM36437h.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "showNotificationOrChangeMode() remainTime = " + iM38148b + " type is " + this.f33938d);
        }
        C6961e c6961e = C6961e.f33903f;
        if (c6961e.mo21175b() == 1 || c6961e.mo21175b() == 6) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "showNotificationOrChangeMode() mode is " + c6961e.mo21175b());
                return;
            }
            return;
        }
        int i10 = this.f33938d;
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            c6961e.m36931b(true);
            c6961e.m36930b(1);
            return;
        }
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if (voiceMode == 2 || voiceMode == 3) {
            return;
        }
        if (!C6741d.m33915k().m33929e()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "showNotificationOrChangeMode() wakeUpEnable = false, return ");
            }
        } else {
            if (iM38148b < 600) {
                return;
            }
            BNCommSettingManager.getInstance().setDiySpeakMusicAidCount(BNCommSettingManager.getInstance().getDiySpeakMusicAidCount() + 1);
            this.f33945k.m36979a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m36966k() {
        this.f33936b = System.currentTimeMillis();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "startTask() mRecordedTimeTag = " + this.f33936b);
        }
        C7418c.m39119a().mo39124a(this.f33947m, new C7420e(12, 0), 5000L);
    }

    /* JADX INFO: renamed from: a */
    public boolean m36967a() {
        boolean zM34174D = C6784b.m34169g0().m34174D();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "isFinishMonitor() mRecordTime = " + this.f33935a + " mEndTime = " + this.f33937c + " isBackground = " + zM34174D);
        }
        return this.f33935a >= this.f33937c && !zM34174D;
    }

    /* JADX INFO: renamed from: b */
    public void m36968b() {
        this.f33935a = 0;
        this.f33936b = 0L;
        this.f33939e = false;
        if (BNCommSettingManager.getInstance().isDiySpeakAutoChangeInMusic()) {
            this.f33938d = 2;
            this.f33937c = 300000;
        } else if (BNCommSettingManager.getInstance().getDiySpeakMusicAidCount() < 2) {
            this.f33938d = 1;
            this.f33937c = 600000;
        } else {
            this.f33938d = 0;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "resetValue() typs = " + this.f33938d);
        }
        if (LogUtil.LOGGABLE) {
            this.f33937c /= 10;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m36969c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "start() isStarted = " + this.f33946l);
        }
        if (m36957e()) {
            if (this.f33946l) {
                m36970d();
            }
            this.f33946l = true;
            m36968b();
            m36966k();
            TTSPlayerControl.addTTSPlayStateListener(this.f33949o);
            C7354a.m38622a(this.f33948n);
            C4751a.m21395a().m21400a(this, C4757e.class, new Class[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m36970d() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "stop() ");
        }
        this.f33946l = false;
        m36958f();
        C7354a.m38626b(this.f33948n);
        TTSPlayerControl.removeTTSPlayStateListener(this.f33949o);
        C4751a.m21395a().m21399a((C4751a.a) this);
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        if (obj instanceof C4757e) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DiySpeakBNDiySpeakMusicMonitor", "xd onEvent() " + ((C4757e) obj).f22418b);
            }
            C4757e.a aVar = ((C4757e) obj).f22418b;
            if (aVar == C4757e.a.START) {
                this.f33940f = true;
                m36962h();
            } else if (aVar == C4757e.a.FINISH || aVar == C4757e.a.CANCEL) {
                this.f33940f = false;
                m36964i();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m36950b(C6963g c6963g, int i10) {
        int i11 = c6963g.f33935a + i10;
        c6963g.f33935a = i11;
        return i11;
    }
}
