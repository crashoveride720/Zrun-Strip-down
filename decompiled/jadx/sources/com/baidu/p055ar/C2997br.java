package com.baidu.p055ar;

import android.media.AudioRecord;
import com.baidu.p055ar.audio.AudioParams;
import com.baidu.p055ar.audio.VolumeListener;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.ar.br */
/* JADX INFO: loaded from: classes.dex */
class C2997br {
    private static final String TAG = "br";

    /* JADX INFO: renamed from: kR */
    private static volatile boolean f14332kR = false;

    /* JADX INFO: renamed from: kJ */
    private AudioRecord f14333kJ;

    /* JADX INFO: renamed from: kK */
    private AudioParams f14334kK;

    /* JADX INFO: renamed from: kO */
    private InterfaceC2995bp f14338kO;

    /* JADX INFO: renamed from: kP */
    private VolumeListener f14339kP;

    /* JADX INFO: renamed from: kL */
    private byte[] f14335kL = null;

    /* JADX INFO: renamed from: kM */
    private ArrayList<ByteBuffer> f14336kM = null;

    /* JADX INFO: renamed from: kN */
    private int f14337kN = 0;

    /* JADX INFO: renamed from: kQ */
    private boolean f14340kQ = false;

    /* JADX INFO: renamed from: a */
    private void m13198a(long j10, int i10) {
        ByteBuffer byteBuffer = this.f14336kM.get(this.f14337kN);
        if (i10 == -3) {
            C3264kf.m14458b(TAG, "Audio read error");
        } else if (this.f14338kO != null && byteBuffer != null && byteBuffer.capacity() >= i10) {
            if (this.f14334kK.getAmplifyVolume() != 1.0f) {
                C2998bs.m13210a(this.f14335kL, this.f14334kK.getAmplifyVolume());
            }
            try {
                byteBuffer.clear();
                byteBuffer.position(0);
                byteBuffer.put(this.f14335kL, 0, i10);
                byteBuffer.flip();
                this.f14338kO.onAudioFrameAvailable(byteBuffer, i10, j10);
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
        int i11 = this.f14337kN + 1;
        this.f14337kN = i11;
        this.f14337kN = i11 % this.f14334kK.getFrameBufferCount();
        if (this.f14339kP != null) {
            this.f14339kP.onRealtimeVolume((int) C2998bs.m13212c(this.f14335kL));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m13199c(long j10) {
        if (j10 >= 20) {
            m13202r(false);
        } else if (C2998bs.m13211b(this.f14335kL) == 0.0d) {
            return;
        } else {
            m13202r(true);
        }
        this.f14340kQ = true;
    }

    /* JADX INFO: renamed from: cf */
    private void m13200cf() {
        boolean z10 = true;
        if (this.f14333kJ.getState() == 1) {
            try {
                this.f14333kJ.startRecording();
                int recordingState = this.f14333kJ.getRecordingState();
                if (recordingState != 3) {
                    C3264kf.m14458b(TAG, "startAudioRecord state = " + recordingState);
                    z10 = false;
                }
            } catch (IllegalStateException e10) {
                C3264kf.m14458b(TAG, "startAudioRecord error!!!");
                e10.printStackTrace();
            }
        } else {
            z10 = false;
        }
        f14332kR = z10;
        if (z10) {
            return;
        }
        C3264kf.m14458b(TAG, "startAudioRecord error!!! mAudioRecord.getState() = " + this.f14333kJ.getState());
        m13202r(false);
    }

    /* JADX INFO: renamed from: cg */
    private void m13201cg() {
        if (this.f14334kK.getFrameSize() <= 0) {
            return;
        }
        if (this.f14336kM == null) {
            this.f14336kM = new ArrayList<>();
            for (int i10 = 0; i10 < this.f14334kK.getFrameBufferCount(); i10++) {
                this.f14336kM.add(ByteBuffer.allocate(this.f14334kK.getFrameSize()));
            }
        }
        this.f14337kN = 0;
        if (this.f14335kL == null) {
            this.f14335kL = new byte[this.f14334kK.getFrameSize()];
        }
        int i11 = 0;
        while (f14332kR) {
            long jNanoTime = System.nanoTime();
            AudioRecord audioRecord = this.f14333kJ;
            byte[] bArr = this.f14335kL;
            int i12 = audioRecord.read(bArr, 0, bArr.length);
            if (!this.f14340kQ || this.f14334kK == null) {
                m13199c(i11);
                i11++;
            } else {
                m13198a(jNanoTime, i12);
            }
        }
        this.f14336kM = null;
        this.f14335kL = null;
        try {
            this.f14333kJ.stop();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        InterfaceC2995bp interfaceC2995bp = this.f14338kO;
        if (interfaceC2995bp != null) {
            interfaceC2995bp.onAudioStop(true);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m13202r(boolean z10) {
        InterfaceC2995bp interfaceC2995bp = this.f14338kO;
        if (interfaceC2995bp != null) {
            interfaceC2995bp.onAudioStart(z10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13204b(AudioParams audioParams) {
        int minBufferSize = AudioRecord.getMinBufferSize(audioParams.getSampleRate(), audioParams.getChannelConfig(), audioParams.getAudioFormat());
        if (audioParams.getFrameSize() < minBufferSize) {
            audioParams.setAudioBufferSize(((minBufferSize / 1024) + 1) * 2048);
        }
        this.f14333kJ = new AudioRecord(audioParams.getAudioSource(), audioParams.getSampleRate(), audioParams.getChannelConfig(), audioParams.getAudioFormat(), audioParams.getAudioBufferSize());
        this.f14334kK = audioParams;
        this.f14340kQ = false;
        InterfaceC2995bp interfaceC2995bp = this.f14338kO;
        if (interfaceC2995bp != null) {
            interfaceC2995bp.onAudioSetup(true);
        }
    }

    /* JADX INFO: renamed from: bX */
    public AudioParams m13205bX() {
        return this.f14334kK;
    }

    /* JADX INFO: renamed from: cc */
    public void m13206cc() {
        m13200cf();
        m13201cg();
    }

    /* JADX INFO: renamed from: cd */
    public void m13207cd() {
        f14332kR = false;
    }

    /* JADX INFO: renamed from: ce */
    public void m13208ce() {
        if (f14332kR) {
            return;
        }
        this.f14333kJ.release();
        this.f14333kJ = null;
        InterfaceC2995bp interfaceC2995bp = this.f14338kO;
        if (interfaceC2995bp != null) {
            interfaceC2995bp.onAudioRelease();
        }
        this.f14338kO = null;
        this.f14339kP = null;
    }

    public void setVolumeListener(VolumeListener volumeListener) {
        this.f14339kP = volumeListener;
    }

    /* JADX INFO: renamed from: a */
    public void m13203a(InterfaceC2995bp interfaceC2995bp) {
        this.f14338kO = interfaceC2995bp;
    }
}
