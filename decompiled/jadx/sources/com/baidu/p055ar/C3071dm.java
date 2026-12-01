package com.baidu.p055ar;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: renamed from: com.baidu.ar.dm */
/* JADX INFO: loaded from: classes.dex */
public class C3071dm implements InterfaceC3072dn {
    private Handler mHandler;

    /* JADX INFO: renamed from: pu */
    private AudioTrack f14673pu = new AudioTrack(3, 16000, 4, 2, AudioTrack.getMinBufferSize(16000, 4, 2), 1);

    /* JADX INFO: renamed from: pv */
    private HandlerThread f14674pv;

    public C3071dm() {
        HandlerThread handlerThread = new HandlerThread("AudioTrackPlayer");
        this.f14674pv = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.f14674pv.getLooper()) { // from class: com.baidu.ar.dm.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i10 = message.what;
                if (i10 == 2) {
                    if (C3071dm.this.f14673pu != null) {
                        C3071dm.this.f14673pu.play();
                    }
                } else if (i10 == 7 && (message.obj instanceof byte[]) && C3071dm.this.f14673pu != null) {
                    if (C3071dm.this.f14673pu.getPlayState() != 3) {
                        C3071dm.this.f14673pu.play();
                    }
                    byte[] bArr = (byte[]) message.obj;
                    C3071dm.this.f14673pu.write(bArr, 0, bArr.length);
                }
            }
        };
    }

    @Override // com.baidu.p055ar.InterfaceC3072dn
    /* JADX INFO: renamed from: f */
    public void mo13507f(byte[] bArr) {
        Message.obtain(this.mHandler, 7, bArr).sendToTarget();
    }

    @Override // com.baidu.p055ar.InterfaceC3072dn
    public boolean isPlaying() {
        AudioTrack audioTrack = this.f14673pu;
        return audioTrack != null && audioTrack.getPlayState() == 3;
    }

    @Override // com.baidu.p055ar.InterfaceC3072dn
    public void pause() {
        AudioTrack audioTrack = this.f14673pu;
        if (audioTrack == null || audioTrack.getState() != 1) {
            return;
        }
        this.f14673pu.pause();
    }

    @Override // com.baidu.p055ar.InterfaceC3072dn
    public void release() {
        AudioTrack audioTrack = this.f14673pu;
        if (audioTrack != null) {
            audioTrack.release();
        }
        this.mHandler.removeCallbacksAndMessages(null);
        this.f14674pv.quitSafely();
    }

    @Override // com.baidu.p055ar.InterfaceC3072dn
    public void resume() {
        AudioTrack audioTrack = this.f14673pu;
        if (audioTrack == null || audioTrack.getState() != 1) {
            return;
        }
        this.f14673pu.play();
    }

    @Override // com.baidu.p055ar.InterfaceC3072dn
    public void start() {
        Message.obtain(this.mHandler, 2).sendToTarget();
    }

    @Override // com.baidu.p055ar.InterfaceC3072dn
    public void stop() {
        AudioTrack audioTrack = this.f14673pu;
        if (audioTrack != null) {
            audioTrack.stop();
        }
    }
}
