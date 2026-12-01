package com.iflytek.sparkchain.utils;

import android.content.Context;
import android.media.AudioManager;
import android.view.View;
import com.iflytek.sparkchain.utils.log.LogUtil;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: loaded from: classes4.dex */
public class FuncAdapterSdk10 {
    private static int avoidValue;

    public static void CloseHardWareAccelerate(View view) {
        view.setLayerType(1, null);
    }

    public static boolean Lock(Context context, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        try {
            LogUtil.m61786d("start request music_stream focus");
            ((AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO)).requestAudioFocus(onAudioFocusChangeListener, 3, 2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean UnLock(Context context, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        try {
            LogUtil.m61786d("start abandon audio focus");
            ((AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO)).abandonAudioFocus(onAudioFocusChangeListener);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void avoidSystemError(int i10) {
        LogUtil.m61786d("avoidSystemError");
        avoidValue = i10;
    }
}
