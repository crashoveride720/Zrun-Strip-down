package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.tts.c5 */
/* JADX INFO: loaded from: classes3.dex */
public class C7999c5 extends AbstractC7992b5 {
    public C7999c5(C8006d5 c8006d5) {
        super(c8006d5);
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public TtsError create() {
        return null;
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        Map map;
        Map map2;
        C8006d5 c8006d5 = this.f38551a;
        ((C8014f) c8006d5.f38694d.f38825a).destroy();
        C8042j c8042jM42957a = C8042j.m42957a();
        C8059l3<C8073o, C8073o.a> c8059l3 = c8042jM42957a.f38901a;
        if (c8059l3 != null && (map2 = c8059l3.f38998a) != null) {
            map2.clear();
        }
        C8059l3<C8061m, C8061m.a> c8059l4 = c8042jM42957a.f38902b;
        if (c8059l4 != null && (map = c8059l4.f38998a) != null) {
            map.clear();
        }
        C8011e3.m42903e().destroy();
        c8006d5.f38691a = new C8145z4();
        C8006d5 c8006d6 = this.f38551a;
        c8006d6.f38695e = c8006d6.f38696f;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int freeCustomResource(C8113u4 c8113u4) {
        return ((C8014f) this.f38551a.f38694d.f38825a).f38782a.freeCustomResource(c8113u4);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadCustomResource(C8113u4 c8113u4) {
        return ((C8014f) this.f38551a.f38694d.f38825a).f38782a.loadCustomResource(c8113u4);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadEnglishModel(C8119v4 c8119v4) {
        return ((C8014f) this.f38551a.f38694d.f38825a).f38782a.loadEnglishModel(c8119v4);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadModel(C8125w4 c8125w4) {
        return ((C8014f) this.f38551a.f38694d.f38825a).f38782a.loadModel(c8125w4);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadSuitedModel(HashMap<String, String> map) {
        return ((C8014f) this.f38551a.f38694d.f38825a).f38782a.loadSuitedModel(map);
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void pause() {
        ((C8014f) this.f38551a.f38694d.f38825a).pause();
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void resume() {
        ((C8014f) this.f38551a.f38694d.f38825a).resume();
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setAudioAttributes(int i10, int i11) {
        C8006d5 c8006d5 = this.f38551a;
        c8006d5.getClass();
        try {
            return ((C8014f) c8006d5.f38694d.f38825a).f38783b.setAudioAttributes(i10, i11);
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setAudioSampleRate(int i10) {
        C8006d5 c8006d5 = this.f38551a;
        c8006d5.getClass();
        try {
            return ((C8014f) c8006d5.f38694d.f38825a).f38783b.setAudioSampleRate(i10);
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setAudioStreamType(int i10) {
        C8006d5 c8006d5 = this.f38551a;
        c8006d5.getClass();
        try {
            return ((C8014f) c8006d5.f38694d.f38825a).f38783b.setAudioStreamType(i10);
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setStereoVolume(float f10, float f11) {
        return ((C8014f) this.f38551a.f38694d.f38825a).f38783b.setStereoVolume(f10, f11);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void speak(C8139y4 c8139y4) {
        C8014f c8014f = (C8014f) this.f38551a.f38694d.f38825a;
        c8014f.f38783b.mo42961a();
        c8014f.f38782a.synthesize(c8139y4);
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void start() {
        ((C8014f) this.f38551a.f38694d.f38825a).start();
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void stop() {
        ((C8014f) this.f38551a.f38694d.f38825a).stop();
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void synthesize(C8139y4 c8139y4) {
        ((C8014f) this.f38551a.f38694d.f38825a).f38782a.synthesize(c8139y4);
    }
}
