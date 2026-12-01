package com.zijun.voicelib.init;

import android.content.Context;
import bo.InterfaceC2014e;
import com.zijun.voicelib.common.VoiceConfig;
import p035bp.InterfaceC2041k0;

/* JADX INFO: loaded from: classes5.dex */
public interface IVoiceSdkInitializer {
    InterfaceC2041k0<InitState> getInitStateFlow();

    Object initialize(Context context, VoiceConfig voiceConfig, InterfaceC2014e<? super Boolean> interfaceC2014e);

    boolean isInitialized();

    void release();
}
