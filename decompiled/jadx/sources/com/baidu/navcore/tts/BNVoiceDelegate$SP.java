package com.baidu.navcore.tts;

import android.content.Context;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BNVoiceDelegate$SP {
    public static final String TAG = "BNVoiceDelegate-SP";
    private static BNVoiceDelegate$SP mInstance;
    private static C7269i0 mPreferenceHelper;

    private BNVoiceDelegate$SP() {
    }

    public static BNVoiceDelegate$SP getInstance() {
        if (mInstance == null) {
            synchronized (BNVoiceDelegate$SP.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new BNVoiceDelegate$SP();
                        if (mPreferenceHelper == null) {
                            init(C4665a.m20958c().m20959a());
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (mPreferenceHelper == null && LogUtil.LOGGABLE) {
            EnumC7268i.VOICE_PAGE.m38108a("BNVoiceSettngManager，PrefreHelper还没初始化就调用了", new Throwable());
        }
        return mInstance;
    }

    public static String getTTSVocoderParam() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "0" : c7269i0.m38134a(SettingParams.Key.NAVI_TTS_VOCODER, "0");
    }

    public static void init(Context context) {
        if (context == null) {
            EnumC7268i enumC7268i = EnumC7268i.VOICE_PAGE;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(TAG, "init context = null");
                return;
            }
            return;
        }
        if (mPreferenceHelper == null) {
            synchronized (BNVoiceDelegate$SP.class) {
                try {
                    if (mPreferenceHelper == null) {
                        mPreferenceHelper = C7269i0.m38129a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public boolean getAutoSwitchJinShaTTS() {
        C7269i0 c7269i0;
        if (!C4820j.m21710e() || (c7269i0 = mPreferenceHelper) == null) {
            return true;
        }
        return c7269i0.m38137a("NAVI_VOICE_JINSHA_AUTO_SWITCH", true);
    }

    public boolean getHasDownloadJinShaTTS() {
        C7269i0 c7269i0;
        if (C4820j.m21710e() && (c7269i0 = mPreferenceHelper) != null) {
            return c7269i0.m38137a("NAVI_VOICE_JINSHA_HAS_DOWNLOAD", false);
        }
        return false;
    }

    public int getTTSSpeedParam() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 5;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_TTS_SPEED, 5);
    }

    public int getVoicePersonality() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("NAVI_VOICE_PERSONNALITY", 0);
    }

    public void setAutoSwitchJinShaTTS(boolean z10) {
        C7269i0 c7269i0;
        if (!C4820j.m21710e() || (c7269i0 = mPreferenceHelper) == null) {
            return;
        }
        c7269i0.m38144b("NAVI_VOICE_JINSHA_AUTO_SWITCH", z10);
    }

    public void setVoicePersonality(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b("NAVI_VOICE_PERSONNALITY", i10);
    }

    public void setVoiceTaskId(String str) {
        if (mPreferenceHelper == null) {
            return;
        }
        int voicePersonality = getVoicePersonality();
        if (str == null || voicePersonality == 0) {
            return;
        }
        mPreferenceHelper.m38143b("NAVI_VOICE_TASK_ID", str);
    }
}
