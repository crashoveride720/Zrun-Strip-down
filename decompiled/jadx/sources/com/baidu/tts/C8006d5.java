package com.baidu.tts;

import android.content.Context;
import com.baidu.tts.aop.tts.ITts;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.aop.ttslistener.TtsListener;
import com.baidu.tts.auth.AuthInfo;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.tts.d5 */
/* JADX INFO: loaded from: classes3.dex */
public class C8006d5 implements ITts {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ boolean f38690h = true;

    /* JADX INFO: renamed from: a */
    public C8145z4 f38691a = new C8145z4();

    /* JADX INFO: renamed from: b */
    public TtsListener f38692b;

    /* JADX INFO: renamed from: c */
    public EnumC8123w2 f38693c;

    /* JADX INFO: renamed from: d */
    public C8021g f38694d;

    /* JADX INFO: renamed from: e */
    public volatile AbstractC7992b5 f38695e;

    /* JADX INFO: renamed from: f */
    public C8013e5 f38696f;

    /* JADX INFO: renamed from: g */
    public C7999c5 f38697g;

    public C8006d5() {
        C8013e5 c8013e5 = new C8013e5(this);
        this.f38696f = c8013e5;
        this.f38697g = new C7999c5(this);
        this.f38695e = c8013e5;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public AuthInfo auth(EnumC8123w2 enumC8123w2) {
        return this.f38695e.auth(enumC8123w2);
    }

    /* JADX INFO: renamed from: b */
    public int m42886b() {
        if (this.f38692b == null) {
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
            C18248r0.m88772a("tts has not been initialized,invoke in a wrong state");
            return 0;
        }
        TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39412x0);
        C8133x4 c8133x4 = new C8133x4();
        c8133x4.f39444j = ttsErrorM42860a;
        TtsListener ttsListener = this.f38692b;
        if (ttsListener == null) {
            return -1;
        }
        ttsListener.onError(c8133x4);
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public TtsError m42887c() {
        C8095r4 c8095r4;
        if (this.f38693c == null) {
            this.f38693c = EnumC8123w2.ONLINE;
        }
        if (this.f38691a == null) {
            this.f38691a = new C8145z4();
        }
        C8011e3.m42903e().getClass();
        EnumC8082p2 enumC8082p2 = EnumC8082p2.OFFLINE;
        int iOrdinal = this.f38693c.ordinal();
        if (iOrdinal == 0) {
            enumC8082p2 = EnumC8082p2.ONLINE;
            c8095r4 = new C8095r4();
            c8095r4.f39214a = this.f38691a.f39499a.f39214a;
        } else if (iOrdinal == 1) {
            c8095r4 = new C8095r4();
            c8095r4.f39215b = this.f38691a.f39499a.f39215b;
        } else if (iOrdinal != 2) {
            c8095r4 = null;
        } else {
            enumC8082p2 = EnumC8082p2.MIX;
            c8095r4 = this.f38691a.f39499a;
        }
        if (c8095r4 == null) {
            return C7997c3.m42859a().m42860a(EnumC8131x2.f39412x0);
        }
        C7994c0 c7994c0 = new C7994c0(enumC8082p2);
        C8108u c8108u = new C8108u();
        c8108u.f39093e.f39218a.f39091c = c7994c0;
        c8108u.f39093e.f39218a.f39091c.mo42834a(c8095r4);
        C8080p0 c8080p0 = new C8080p0();
        C8090q4 c8090q4 = this.f38691a.f39500b;
        C8080p0 c8080p1 = c8080p0.f38908d.f38934a;
        c8080p1.getClass();
        C8103t0.a aVar = c8090q4.f39203a;
        C8103t0 c8103t0 = (C8103t0) c8080p1.f39071f;
        c8103t0.getClass();
        c8103t0.f39238c = aVar;
        C8021g c8021g = new C8021g();
        this.f38694d = c8021g;
        c8021g.f38825a = new C8014f(c8108u, c8080p0);
        TtsListener ttsListener = this.f38692b;
        if (ttsListener != null) {
            c8021g.m42924a(ttsListener);
        }
        return ((C8014f) this.f38694d.f38825a).create();
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public TtsError create() {
        return this.f38695e.create();
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        this.f38695e.destroy();
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int freeCustomResource(C8113u4 c8113u4) {
        return this.f38695e.freeCustomResource(null);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public EnumC8123w2 getMode() {
        return this.f38695e.f38551a.f38693c;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public TtsListener getTtsListener() {
        return this.f38695e.f38551a.f38692b;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public C8145z4 getTtsParams() {
        return this.f38695e.f38551a.f38691a;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadCustomResource(C8113u4 c8113u4) {
        return this.f38695e.loadCustomResource(c8113u4);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadEnglishModel(C8119v4 c8119v4) {
        return this.f38695e.loadEnglishModel(c8119v4);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadModel(C8125w4 c8125w4) {
        return this.f38695e.loadModel(c8125w4);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int loadSuitedModel(HashMap<String, String> map) {
        return this.f38695e.loadSuitedModel(map);
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void pause() {
        this.f38695e.pause();
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void resume() {
        this.f38695e.resume();
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setAudioAttributes(int i10, int i11) {
        return this.f38695e.setAudioAttributes(i10, i11);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setAudioSampleRate(int i10) {
        return this.f38695e.setAudioSampleRate(i10);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setAudioStreamType(int i10) {
        return this.f38695e.setAudioStreamType(i10);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void setContext(Context context) {
        this.f38695e.f38551a.getClass();
        C8011e3 c8011e3M42903e = C8011e3.m42903e();
        c8011e3M42903e.getClass();
        c8011e3M42903e.f38759b = new WeakReference<>(context);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void setMode(EnumC8123w2 enumC8123w2) {
        this.f38695e.f38551a.f38693c = enumC8123w2;
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setParam(EnumC8088q2 enumC8088q2, String str) {
        return this.f38695e.setParam(enumC8088q2, str);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public int setStereoVolume(float f10, float f11) {
        return this.f38695e.setStereoVolume(f10, f11);
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void setTtsListener(TtsListener ttsListener) {
        C8006d5 c8006d5 = this.f38695e.f38551a;
        c8006d5.getClass();
        if (ttsListener == null || ttsListener == c8006d5.f38692b) {
            return;
        }
        c8006d5.f38692b = ttsListener;
        C8021g c8021g = c8006d5.f38694d;
        if (c8021g != null) {
            c8021g.m42924a(ttsListener);
        }
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void speak(C8139y4 c8139y4) {
        this.f38695e.speak(c8139y4);
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void start() {
        this.f38695e.start();
    }

    @Override // com.baidu.tts.aop.tts.ITts, com.baidu.tts.InterfaceC8039i3
    public void stop() {
        this.f38695e.stop();
    }

    @Override // com.baidu.tts.aop.tts.ITts
    public void synthesize(C8139y4 c8139y4) {
        this.f38695e.synthesize(c8139y4);
    }
}
