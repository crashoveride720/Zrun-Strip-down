package com.baidu.tts;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.ConfigTool;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.baidu.tts.t0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8103t0 extends AbstractC8097s0 {

    /* JADX INFO: renamed from: b */
    public volatile AudioTrack f39237b;

    /* JADX INFO: renamed from: c */
    public a f39238c;

    /* JADX INFO: renamed from: d */
    public C8025g3 f39239d = new C8025g3();

    /* JADX INFO: renamed from: e */
    public final Lock f39240e;

    /* JADX INFO: renamed from: f */
    public final Condition f39241f;

    /* JADX INFO: renamed from: g */
    public boolean f39242g;

    /* JADX INFO: renamed from: h */
    public int f39243h;

    /* JADX INFO: renamed from: i */
    public C8109u0 f39244i;

    /* JADX INFO: renamed from: j */
    public long f39245j;

    /* JADX INFO: renamed from: k */
    public int f39246k;

    /* JADX INFO: renamed from: l */
    public int f39247l;

    /* JADX INFO: renamed from: com.baidu.tts.t0$a */
    public static class a extends C8101s4 {

        /* JADX INFO: renamed from: c */
        public int f39248c = EnumC8111u2.HZ16K.m43045a();

        /* JADX INFO: renamed from: d */
        public int f39249d = 4;

        /* JADX INFO: renamed from: e */
        public int f39250e = 2;

        /* JADX INFO: renamed from: f */
        public int f39251f = 1;

        /* JADX INFO: renamed from: g */
        public float f39252g = 1.0f;

        /* JADX INFO: renamed from: h */
        public float f39253h = 1.0f;

        /* JADX INFO: renamed from: i */
        public int f39254i = 1;

        /* JADX INFO: renamed from: j */
        public int f39255j = 2;
    }

    public C8103t0() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f39240e = reentrantLock;
        this.f39241f = reentrantLock.newCondition();
        this.f39242g = false;
        this.f39245j = 0L;
        this.f39246k = 40;
        this.f39247l = 0;
    }

    @Override // com.baidu.tts.AbstractC8097s0
    /* JADX INFO: renamed from: a */
    public int mo43026a(int i10) {
        try {
            if (this.f39237b == null) {
                return -2;
            }
            LoggerProxy.m42870d("AudioTrackPlayer", "sampleRate:" + i10 + " mAudioTrack sampleRate:" + this.f39237b.getSampleRate());
            if (i10 == this.f39237b.getSampleRate()) {
                return 0;
            }
            this.f39247l = i10;
            a aVar = this.f39238c;
            int i11 = aVar.f39234a;
            int i12 = aVar.f39249d;
            int i13 = aVar.f39250e;
            int i14 = aVar.f39251f;
            int i15 = aVar.f39254i;
            int i16 = aVar.f39255j;
            int iM43030a = m43030a(i10, i12, i13);
            if (this.f39237b.getState() == 1) {
                this.f39237b.release();
            }
            int i17 = ConfigTool.sPlayStreamType;
            if (i17 == 2 || i17 != 1) {
                this.f39237b = new AudioTrack(new AudioAttributes.Builder().setUsage(i15).setContentType(i16).build(), new AudioFormat.Builder().setSampleRate(i10).setEncoding(i13).setChannelMask(i12).build(), iM43030a, i14, 0);
            } else {
                this.f39237b = new AudioTrack(i11, i10, i12, i13, iM43030a, i14);
            }
            a aVar2 = this.f39238c;
            this.f39237b.setStereoVolume(aVar2.f39252g, aVar2.f39253h);
            this.f39237b.play();
            return 0;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m43032b() {
        try {
            this.f39240e.lock();
            this.f39241f.signalAll();
        } catch (Exception e10) {
            e10.printStackTrace();
        } finally {
            this.f39240e.unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX INFO: renamed from: a */
    public final int m43030a(int i10, int i11, int i12) {
        int iBitCount;
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12) * 2;
        if (i11 == 12) {
            iBitCount = 2;
        } else if (i11 == 1 || i11 == 2) {
            iBitCount = 1;
        } else if (i11 == 3) {
            iBitCount = 2;
        } else if (i11 != 4) {
            iBitCount = Integer.bitCount(i11);
        } else {
            iBitCount = 1;
        }
        return (minBufferSize % (iBitCount * (i12 == 3 ? 1 : 2)) != 0 || minBufferSize < 1) ? BmLocated.HALF_LEFT_TOP : minBufferSize;
    }

    @Override // com.baidu.tts.AbstractC8097s0
    /* JADX INFO: renamed from: a */
    public void mo43027a() {
        LoggerProxy.m42870d("AudioTrackPlayer", "stop");
        try {
            this.f39245j = 0L;
            if (this.f39242g) {
                this.f39242g = false;
                m43032b();
            }
            if (this.f39237b != null) {
                this.f39237b.pause();
                this.f39237b.flush();
                this.f39237b.stop();
            }
            C8109u0 c8109u0 = this.f39244i;
            if (c8109u0 != null) {
                c8109u0.m43044a();
                this.f39244i = null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43031a(C8133x4 c8133x4) {
        C8025g3 c8025g3 = this.f39239d;
        a aVar = this.f39238c;
        c8025g3.f38840b = (aVar.f39248c * 2) / aVar.f39235b;
        c8025g3.f38839a = 0;
        c8025g3.f38841c = 0;
        c8025g3.f38842d = 0;
        c8025g3.f38843e = 0;
        c8025g3.f38844f = 0;
        this.f39243h = 0;
        InterfaceC8029h0 interfaceC8029h0 = this.f39219a;
        if (interfaceC8029h0 != null) {
            interfaceC8029h0.onPlayStart(c8133x4);
        }
    }
}
