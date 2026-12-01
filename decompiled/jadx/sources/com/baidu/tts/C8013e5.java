package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.tts.e5 */
/* JADX INFO: loaded from: classes3.dex */
public class C8013e5 extends AbstractC7992b5 {
    public C8013e5(C8006d5 c8006d5) {
        super(c8006d5);
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public TtsError create() {
        TtsError ttsErrorM42887c = this.f38551a.m42887c();
        if (ttsErrorM42887c == null) {
            C8006d5 c8006d5 = this.f38551a;
            c8006d5.f38695e = c8006d5.f38697g;
            return ttsErrorM42887c;
        }
        EnumC8131x2 errorEnum = ttsErrorM42887c.getErrorEnum();
        if (errorEnum != null) {
            if (EnumC8131x2.a.MIX_ERROR.equals(errorEnum.f39417a)) {
                C8006d5 c8006d6 = this.f38551a;
                c8006d6.f38695e = c8006d6.f38697g;
            }
        }
        return ttsErrorM42887c;
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int freeCustomResource(C8113u4 c8113u4) {
        this.f38551a.m42886b();
        return -1;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadCustomResource(C8113u4 c8113u4) {
        this.f38551a.m42886b();
        return -1;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadEnglishModel(C8119v4 c8119v4) {
        this.f38551a.m42886b();
        return -1;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadModel(C8125w4 c8125w4) {
        this.f38551a.m42886b();
        return -1;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadSuitedModel(HashMap<String, String> map) {
        this.f38551a.m42886b();
        return -1;
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void pause() {
        this.f38551a.m42886b();
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void resume() {
        this.f38551a.m42886b();
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setAudioAttributes(int i10, int i11) {
        C8103t0.a aVar = this.f38551a.getTtsParams().f39500b.f39203a;
        aVar.f39254i = i10;
        aVar.f39255j = i11;
        return 0;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setAudioSampleRate(int i10) {
        this.f38551a.getTtsParams().f39500b.f39203a.f39248c = i10;
        return 0;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setAudioStreamType(int i10) {
        this.f38551a.getTtsParams().f39500b.f39203a.f39234a = i10;
        return 0;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setStereoVolume(float f10, float f11) {
        C8103t0.a aVar = this.f38551a.getTtsParams().f39500b.f39203a;
        aVar.f39252g = f10;
        aVar.f39253h = f11;
        return 0;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void speak(C8139y4 c8139y4) {
        this.f38551a.m42886b();
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void start() {
        this.f38551a.m42886b();
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void stop() {
        this.f38551a.m42886b();
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void synthesize(C8139y4 c8139y4) {
        this.f38551a.m42886b();
    }
}
