package com.baidu.navisdk.p159ui.routeguide.tts;

import android.content.Context;
import android.media.AudioManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.listener.BNVolumeChangeObserver;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.tts.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7037a implements InterfaceC7039c {

    /* JADX INFO: renamed from: a */
    private int f34297a;

    /* JADX INFO: renamed from: b */
    private boolean f34298b;

    /* JADX INFO: renamed from: c */
    private BNVolumeChangeObserver f34299c;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.tts.a$a */
    public class a implements BNVolumeChangeObserver.InterfaceC7348a {
        public a() {
        }

        @Override // com.baidu.navisdk.util.listener.BNVolumeChangeObserver.InterfaceC7348a
        /* JADX INFO: renamed from: a */
        public void mo37534a(int i10, int i11) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTTSVolumeController", "onVolumeChange currentVolume: " + i10 + ",preVolume: " + i11);
            }
            if (!C7037a.this.f34298b || i10 >= i11) {
                return;
            }
            C7037a.this.m37527a(C7037a.this.m37524a(TTSPlayerControl.getCurrentVolume()));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.tts.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final InterfaceC7039c f34301a = new C7037a(null);
    }

    private C7037a() {
        this.f34297a = 9;
        this.f34298b = false;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC7039c m37529b() {
        return b.f34301a;
    }

    /* JADX INFO: renamed from: c */
    private void m37530c() {
        BNVolumeChangeObserver bNVolumeChangeObserver = this.f34299c;
        if (bNVolumeChangeObserver != null) {
            bNVolumeChangeObserver.m38593a();
            this.f34299c = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.tts.InterfaceC7039c
    /* JADX INFO: renamed from: a */
    public void mo37533a(Context context, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTTSVolumeController", "initTTSVolume last tts volume: " + this.f34297a + ", isSupportOperateTTSVolume:" + z10 + ", context:" + context);
        }
        this.f34298b = z10;
        int currentVolume = TTSPlayerControl.getCurrentVolume();
        if (z10) {
            AudioManager audioManager = context != null ? (AudioManager) context.getApplicationContext().getSystemService(AudioConfig.DIR_AUDIO) : null;
            if (audioManager != null) {
                int streamVolume = audioManager.getStreamVolume(3);
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNTTSVolumeController", "initTTSVolume current volume: " + streamVolume + ",maxVolume: " + streamMaxVolume);
                    enumC7268i.m38122e("BNTTSVolumeController", "initTTSVolume current TTS volume: " + currentVolume + ",setTTSVolume: " + this.f34297a);
                }
                if (streamVolume == streamMaxVolume) {
                    int i10 = this.f34297a;
                    if (currentVolume != i10) {
                        TTSPlayerControl.setTTSVolume(i10);
                    }
                } else {
                    this.f34297a = 9;
                    VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
                    if (currentVolume != 9 && voiceInterfaceImplProxyM21165o != null && currentVolume != voiceInterfaceImplProxyM21165o.getTTSVolParam()) {
                        TTSPlayerControl.setTTSVolume(9);
                    }
                }
            } else {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNTTSVolumeController", "initTTSVolume audio == null");
                }
                TTSPlayerControl.setTTSVolume(9);
            }
            m37530c();
            BNVolumeChangeObserver bNVolumeChangeObserver = new BNVolumeChangeObserver();
            this.f34299c = bNVolumeChangeObserver;
            bNVolumeChangeObserver.m38594a(context, new a());
        } else {
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o2 = C4678c.m21147p().m21165o();
            if (currentVolume != 9 && voiceInterfaceImplProxyM21165o2 != null && currentVolume != voiceInterfaceImplProxyM21165o2.getTTSVolParam()) {
                TTSPlayerControl.setTTSVolume(9);
            }
        }
        if (C6378a.f29433a.m31110k()) {
            TTSPlayerControl.setTTSVolume(currentVolume);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTTSVolumeController", "initTTSVolume last tts volume to: " + TTSPlayerControl.getCurrentVolume());
        }
    }

    public /* synthetic */ C7037a(a aVar) {
        this();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.tts.InterfaceC7039c
    /* JADX INFO: renamed from: a */
    public void mo37532a(Context context, int i10, int i11, boolean z10, int i12, int i13) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTTSVolumeController", "plusMinusTTSVolume(), lastSysVolume = " + i10 + ", currSysVolume = " + i11 + ", maxSysVolume = " + i12 + ", currTTSVolume = " + i13 + ", isUpVolume = " + z10);
        }
        EnumC7038b enumC7038bM37524a = m37524a(i13);
        if (enumC7038bM37524a == null) {
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTTSVolumeController", "plusMinusTTSVolume currRegulation: " + enumC7038bM37524a);
        }
        if (!z10) {
            m37527a(enumC7038bM37524a);
        } else if (i10 == i12) {
            EnumC7038b enumC7038bM37540d = enumC7038bM37524a.m37540d();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTTSVolumeController", "plusMinusTTSVolume plusVolume: " + enumC7038bM37540d);
            }
            if (enumC7038bM37540d != null) {
                TTSPlayerControl.setTTSVolume(enumC7038bM37540d.m37536a());
                TipTool.onCreateToastDialog(context.getApplicationContext(), enumC7038bM37540d.m37538b());
                this.f34297a = enumC7038bM37540d.m37536a();
            } else {
                TipTool.onCreateToastDialog(context.getApplicationContext(), enumC7038bM37524a.m37538b());
            }
        } else if (i11 == i12) {
            TipTool.onCreateToastDialog(context.getApplicationContext(), context.getString(C4662R.string.tts_volume_plus_tips));
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTTSVolumeController", "plusMinusTTSVolume current tts volume: " + TTSPlayerControl.getCurrentVolume());
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.tts.InterfaceC7039c
    /* JADX INFO: renamed from: a */
    public void mo37531a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTTSVolumeController", "resetTTSVolume2DefaultIfNeed isSupportTTSVolumeIncrease: " + this.f34298b);
        }
        m37530c();
        if (this.f34298b) {
            int currentVolume = TTSPlayerControl.getCurrentVolume();
            int iM37536a = EnumC7038b.DEFAULT_VOLUME.m37536a();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTTSVolumeController", "resetTTSVolume2Default currTTSVolume: " + currentVolume + ", defaultVolume:" + iM37536a);
            }
            if (currentVolume != iM37536a) {
                TTSPlayerControl.setTTSVolume(iM37536a);
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNTTSVolumeController", "resetTTSVolume2DefaultIfNeed current tts volume: " + TTSPlayerControl.getCurrentVolume());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public EnumC7038b m37524a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTTSVolumeController", "getCurrent: " + i10);
        }
        for (EnumC7038b enumC7038b : EnumC7038b.values()) {
            if (enumC7038b.m37536a() == i10) {
                return enumC7038b;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m37527a(EnumC7038b enumC7038b) {
        if (enumC7038b == null) {
            return;
        }
        EnumC7038b enumC7038bM37539c = enumC7038b.m37539c();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTTSVolumeController", "handlerMinusTTSVolume minVolume: " + enumC7038bM37539c);
        }
        if (enumC7038bM37539c == null || enumC7038bM37539c.m37536a() == TTSPlayerControl.getCurrentVolume()) {
            return;
        }
        TTSPlayerControl.setTTSVolume(enumC7038bM37539c.m37536a());
        this.f34297a = enumC7038bM37539c.m37536a();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTTSVolumeController", "handlerMinusTTSVolume: " + TTSPlayerControl.getCurrentVolume());
        }
    }
}
