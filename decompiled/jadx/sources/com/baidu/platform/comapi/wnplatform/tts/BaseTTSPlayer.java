package com.baidu.platform.comapi.wnplatform.tts;

import android.content.Context;
import android.media.AudioManager;
import com.baidu.mapapi.tts.WNTTSManager;
import com.baidu.mapapi.tts.WNTTsInitConfig;
import com.baidu.navisdk.tts.BNTTS;
import com.baidu.navisdk.tts.BNTTSPlayer;
import com.baidu.navisdk.tts.ITTSInitListener;
import com.baidu.navisdk.tts.OnTTSStateChangedListener;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comjni.jninative.tts.WNaviTTSPlayer;
import com.jieli.component.audio.AudioConfig;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseTTSPlayer extends AbstractC7698a {

    /* JADX INFO: renamed from: a */
    public static boolean f38315a = false;

    /* JADX INFO: renamed from: b */
    public static Context f38316b = null;

    /* JADX INFO: renamed from: c */
    private static boolean f38317c = false;

    /* JADX INFO: renamed from: d */
    public static AudioManager.OnAudioFocusChangeListener f38318d = new AudioManager.OnAudioFocusChangeListener() { // from class: com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer.3
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
            if (i10 == -2 || i10 == -1) {
                BaseTTSPlayer.m42407b();
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public static int m42403a(String str, boolean z10) {
        try {
            if (WorkModeConfig.m41893b().m41903g()) {
                return 0;
            }
            m42408c();
            BNTTSPlayer bNTTSPlayer = BNTTSPlayer.getInstance();
            if (bNTTSPlayer != null) {
                Method declaredMethod = BNTTSPlayer.class.getDeclaredMethod("playTTSText", String.class, Boolean.TYPE);
                declaredMethod.setAccessible(true);
                return ((Integer) declaredMethod.invoke(bNTTSPlayer, str, Boolean.valueOf(z10))).intValue();
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m42407b() {
        Context context = f38316b;
        if (context == null || !f38317c) {
            return false;
        }
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
            if (audioManager == null) {
                return true;
            }
            audioManager.abandonAudioFocus(f38318d);
            f38317c = false;
            return true;
        } catch (Exception e10) {
            e10.getMessage();
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m42408c() {
        Context context = f38316b;
        if (context == null) {
            return false;
        }
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
            if (audioManager != null && audioManager.requestAudioFocus(f38318d, 3, 3) == 1) {
                f38317c = true;
                return true;
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo40227a(InterfaceC7874b interfaceC7874b);

    /* JADX INFO: renamed from: a */
    public static void m42406a(WNTTsInitConfig wNTTsInitConfig, WNTTSManager.IWNOuterTTSPlayerCallback iWNOuterTTSPlayerCallback) {
        if (iWNOuterTTSPlayerCallback != null) {
            f38315a = true;
            WNaviTTSPlayer.addOutTTSPlayerListener(iWNOuterTTSPlayerCallback);
        } else {
            if (wNTTsInitConfig == null) {
                return;
            }
            try {
                f38315a = false;
                BNTTS.init(wNTTsInitConfig.context, wNTTsInitConfig.appKey, wNTTsInitConfig.secretKey, wNTTsInitConfig.authsn, new ITTSInitListener() { // from class: com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer.1
                    @Override // com.baidu.navisdk.tts.ITTSInitListener
                    public void onFail(int i10) {
                    }

                    @Override // com.baidu.navisdk.tts.ITTSInitListener
                    public void onSuccess() {
                    }
                });
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42404a(final WNTTSManager.IOnTTSPlayStateChangedListener iOnTTSPlayStateChangedListener) {
        if (iOnTTSPlayStateChangedListener == null) {
            return;
        }
        try {
            if (f38315a) {
                return;
            }
            BNTTS.setOnTTSStateChangedListener(new OnTTSStateChangedListener() { // from class: com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer.2
                @Override // com.baidu.navisdk.tts.OnTTSStateChangedListener
                public void onPlayEnd(String str) {
                    iOnTTSPlayStateChangedListener.onPlayEnd(str);
                    BaseTTSPlayer.m42407b();
                }

                @Override // com.baidu.navisdk.tts.OnTTSStateChangedListener
                public void onPlayError(int i10, String str) {
                    iOnTTSPlayStateChangedListener.onPlayError(i10, str);
                }

                @Override // com.baidu.navisdk.tts.OnTTSStateChangedListener
                public void onPlayStart() {
                    iOnTTSPlayStateChangedListener.onPlayStart();
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42405a(WNTTSManager.IWNOuterTTSPlayerCallback iWNOuterTTSPlayerCallback) {
        WNaviTTSPlayer.removeOutTTSPlayerListener(iWNOuterTTSPlayerCallback);
    }
}
