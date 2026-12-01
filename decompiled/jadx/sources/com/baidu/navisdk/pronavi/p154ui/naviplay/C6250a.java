package com.baidu.navisdk.pronavi.p154ui.naviplay;

import android.content.Context;
import android.media.AudioManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.jieli.component.audio.AudioConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.naviplay.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6250a {
    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m30518a(C5978b c5978b) {
        if (c5978b == null) {
            return false;
        }
        try {
            Context contextMo20774a = c5978b.mo20774a();
            Object systemService = contextMo20774a != null ? contextMo20774a.getSystemService(AudioConfig.DIR_AUDIO) : null;
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager == null) {
                return false;
            }
            int streamVolume = audioManager.getStreamVolume(3);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNaviPlayMuteHelper", "isLowVolume current:" + streamVolume);
            }
            return streamVolume <= 0;
        } catch (Throwable th2) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (!enumC7268i2.m38120d()) {
                return false;
            }
            enumC7268i2.m38122e("RGNaviPlayMuteHelper", "isLowVolume Exception: " + th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.naviplay.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30517a() {
        C6828x.m34987a().m35278e(132).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m35916c(C7080b.m37807g(C4662R.string.nsdk_string_rg_tts_volume_too_low)).mo23955g();
    }

    /* JADX INFO: renamed from: a */
    public final void m30519a(int i10, C5978b c5978b) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNaviPlayMuteHelper", "handleNaviPlaySwitch: " + i10);
        }
        if (c5978b == null) {
            return;
        }
        if ((i10 == 0 || i10 == 3) && m30518a(c5978b)) {
            m30517a();
        }
    }
}
