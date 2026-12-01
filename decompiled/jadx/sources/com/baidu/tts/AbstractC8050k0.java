package com.baidu.tts;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;

/* JADX INFO: renamed from: com.baidu.tts.k0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8050k0 implements InterfaceC8056l0 {

    /* JADX INFO: renamed from: a */
    public C8080p0 f38934a;

    public AbstractC8050k0(C8080p0 c8080p0) {
        this.f38934a = c8080p0;
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42962a(InterfaceC8029h0 interfaceC8029h0) {
        this.f38934a.f38907c = interfaceC8029h0;
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public abstract void mo42963a(C8133x4 c8133x4);

    @Override // com.baidu.tts.InterfaceC8039i3
    public TtsError create() {
        return null;
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void destroy() {
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void pause() {
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void resume() {
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    public int setAudioAttributes(int i10, int i11) {
        C8103t0 c8103t0 = (C8103t0) this.f38934a.f39071f;
        c8103t0.getClass();
        LoggerProxy.m42870d("AudioTrackPlayer", " setAudioAttributes   mUsage:" + i10 + " mContentType:" + i11);
        if (c8103t0.f39237b == null) {
            return -2;
        }
        synchronized (C8103t0.class) {
            try {
                try {
                    C8103t0.a aVar = c8103t0.f39238c;
                    if (i10 != aVar.f39254i || i11 != aVar.f39255j) {
                        int i12 = aVar.f39248c;
                        c8103t0.f39247l = i12;
                        int i13 = aVar.f39249d;
                        int i14 = aVar.f39250e;
                        int i15 = aVar.f39251f;
                        int iM43030a = c8103t0.m43030a(i12, i13, i14);
                        if (c8103t0.f39237b.getState() == 1) {
                            c8103t0.f39237b.release();
                        }
                        c8103t0.f39237b = new AudioTrack(new AudioAttributes.Builder().setUsage(i10).setContentType(i11).build(), new AudioFormat.Builder().setSampleRate(i12).setEncoding(i14).setChannelMask(i13).build(), iM43030a, i15, 0);
                        C8103t0.a aVar2 = c8103t0.f39238c;
                        aVar2.f39254i = i10;
                        aVar2.f39255j = i11;
                        c8103t0.f39237b.setStereoVolume(aVar2.f39252g, aVar2.f39253h);
                        c8103t0.f39237b.play();
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return -2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return 0;
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    public int setAudioSampleRate(int i10) {
        return this.f38934a.f39071f.mo43026a(i10);
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    public int setAudioStreamType(int i10) {
        C8103t0 c8103t0 = (C8103t0) this.f38934a.f39071f;
        c8103t0.getClass();
        LoggerProxy.m42870d("AudioTrackPlayer", "setAudioStreamType:" + i10);
        if (c8103t0.f39237b == null) {
            return -2;
        }
        synchronized (C8103t0.class) {
            try {
                try {
                    C8103t0.a aVar = c8103t0.f39238c;
                    if (i10 != aVar.f39234a) {
                        int i11 = aVar.f39248c;
                        c8103t0.f39247l = i11;
                        int i12 = aVar.f39249d;
                        int i13 = aVar.f39250e;
                        int i14 = aVar.f39251f;
                        int iM43030a = c8103t0.m43030a(i11, i12, i13);
                        if (c8103t0.f39237b != null && c8103t0.f39237b.getState() == 1) {
                            c8103t0.f39237b.release();
                        }
                        c8103t0.f39237b = new AudioTrack(i10, i11, i12, i13, iM43030a, i14);
                        C8103t0.a aVar2 = c8103t0.f39238c;
                        aVar2.f39234a = i10;
                        c8103t0.f39237b.setStereoVolume(aVar2.f39252g, aVar2.f39253h);
                        c8103t0.f39237b.play();
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return 0;
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    public int setStereoVolume(float f10, float f11) {
        C8103t0 c8103t0 = (C8103t0) this.f38934a.f39071f;
        int stereoVolume = c8103t0.f39237b.setStereoVolume(f10, f11);
        C8103t0.a aVar = c8103t0.f39238c;
        aVar.f39252g = f10;
        aVar.f39253h = f11;
        return stereoVolume;
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void start() {
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void stop() {
    }

    @Override // com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42961a() {
    }
}
