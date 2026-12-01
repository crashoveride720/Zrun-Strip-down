package com.baidu.navisdk.ugc.utils;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6615f {

    /* JADX INFO: renamed from: a */
    public static final C6615f f31298a = new C6615f();

    private C6615f() {
    }

    /* JADX INFO: renamed from: a */
    public final String m33266a() {
        int iMo21370c = C5369b.m25766i().mo21370c();
        if (iMo21370c == 1) {
            return C5369b.m25766i().mo21367a() == 1 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : String.valueOf(iMo21370c);
        }
        return iMo21370c == 3 ? String.valueOf(iMo21370c) : "1";
    }

    /* JADX INFO: renamed from: b */
    public final boolean m33268b(Context context) {
        context.getClass();
        Object systemService = context.getSystemService(AudioConfig.DIR_AUDIO);
        return systemService != null && ((AudioManager) systemService).requestAudioFocus(new AudioManager.OnAudioFocusChangeListener() { // from class: com.baidu.navisdk.ugc.utils.p
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i10) {
                C6615f.m33264b(i10);
            }
        }, 3, 2) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m33264b(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33267a(Context context) {
        context.getClass();
        Object systemService = context.getSystemService(AudioConfig.DIR_AUDIO);
        if (systemService == null) {
            return false;
        }
        ((AudioManager) systemService).abandonAudioFocusRequest(new AudioFocusRequest.Builder(4).build());
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static final void m33263a(int i10) {
    }
}
