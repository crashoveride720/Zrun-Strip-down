package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;

/* JADX INFO: renamed from: com.baidu.tts.j0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8043j0 extends AbstractC8032h3 implements InterfaceC8056l0 {

    /* JADX INFO: renamed from: c */
    public InterfaceC8029h0 f38907c;

    /* JADX INFO: renamed from: d */
    public volatile AbstractC8050k0 f38908d;

    @Override // com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42962a(InterfaceC8029h0 interfaceC8029h0) {
        this.f38908d.f38934a.f38907c = interfaceC8029h0;
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: e */
    public TtsError mo42933e() {
        return this.f38908d.create();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: f */
    public void mo42934f() {
        this.f38908d.destroy();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: g */
    public void mo42935g() {
        this.f38908d.pause();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: h */
    public void mo42936h() {
        this.f38908d.resume();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: i */
    public void mo42937i() {
        this.f38908d.start();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: j */
    public void mo42938j() {
        this.f38908d.stop();
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    public int setAudioAttributes(int i10, int i11) {
        return this.f38908d.setAudioAttributes(i10, i11);
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    public int setAudioSampleRate(int i10) {
        return this.f38908d.f38934a.f39071f.mo43026a(i10);
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    public int setAudioStreamType(int i10) {
        return this.f38908d.setAudioStreamType(i10);
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    public int setStereoVolume(float f10, float f11) {
        C8103t0 c8103t0 = (C8103t0) this.f38908d.f38934a.f39071f;
        int stereoVolume = c8103t0.f39237b.setStereoVolume(f10, f11);
        C8103t0.a aVar = c8103t0.f39238c;
        aVar.f39252g = f10;
        aVar.f39253h = f11;
        return stereoVolume;
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42961a() {
        this.f38908d.mo42961a();
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42963a(C8133x4 c8133x4) {
        this.f38908d.mo42963a(c8133x4);
    }
}
