package com.baidu.tts.aop.tts;

import android.content.Context;
import com.baidu.tts.C8113u4;
import com.baidu.tts.C8119v4;
import com.baidu.tts.C8125w4;
import com.baidu.tts.C8139y4;
import com.baidu.tts.C8145z4;
import com.baidu.tts.EnumC8088q2;
import com.baidu.tts.EnumC8123w2;
import com.baidu.tts.InterfaceC8039i3;
import com.baidu.tts.aop.ttslistener.TtsListener;
import com.baidu.tts.auth.AuthInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public interface ITts extends InterfaceC8039i3 {
    AuthInfo auth(EnumC8123w2 enumC8123w2);

    @Override // com.baidu.tts.InterfaceC8039i3
    /* synthetic */ TtsError create();

    @Override // com.baidu.tts.InterfaceC8039i3
    /* synthetic */ void destroy();

    int freeCustomResource(C8113u4 c8113u4);

    EnumC8123w2 getMode();

    TtsListener getTtsListener();

    C8145z4 getTtsParams();

    int loadCustomResource(C8113u4 c8113u4);

    int loadEnglishModel(C8119v4 c8119v4);

    int loadModel(C8125w4 c8125w4);

    int loadSuitedModel(HashMap<String, String> map);

    @Override // com.baidu.tts.InterfaceC8039i3
    /* synthetic */ void pause();

    @Override // com.baidu.tts.InterfaceC8039i3
    /* synthetic */ void resume();

    int setAudioAttributes(int i10, int i11);

    int setAudioSampleRate(int i10);

    int setAudioStreamType(int i10);

    void setContext(Context context);

    void setMode(EnumC8123w2 enumC8123w2);

    int setParam(EnumC8088q2 enumC8088q2, String str);

    int setStereoVolume(float f10, float f11);

    void setTtsListener(TtsListener ttsListener);

    void speak(C8139y4 c8139y4);

    @Override // com.baidu.tts.InterfaceC8039i3
    /* synthetic */ void start();

    @Override // com.baidu.tts.InterfaceC8039i3
    /* synthetic */ void stop();

    void synthesize(C8139y4 c8139y4);
}
