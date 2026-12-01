package com.baidu.p055ar;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.hv */
/* JADX INFO: loaded from: classes.dex */
public class C3197hv {
    private static final String TAG = "hv";

    /* JADX INFO: renamed from: wT */
    private InterfaceC3198hw f15155wT;

    /* JADX INFO: renamed from: xA */
    private MediaMuxer f15156xA;

    /* JADX INFO: renamed from: xB */
    private volatile boolean f15157xB = false;

    /* JADX INFO: renamed from: a */
    public boolean m14071a(String str, int i10, InterfaceC3198hw interfaceC3198hw) {
        if (!C3200hy.m14080bv(str)) {
            C3200hy.m14079bu(str);
        }
        try {
            this.f15156xA = new MediaMuxer(str, i10);
            this.f15155wT = interfaceC3198hw;
            this.f15157xB = false;
            return true;
        } catch (Exception e10) {
            C3264kf.m14458b(TAG, "initMovieMuxer init error!!!");
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: fI */
    public boolean m14072fI() {
        return this.f15157xB;
    }

    /* JADX INFO: renamed from: fJ */
    public synchronized void m14073fJ() {
        boolean z10;
        try {
            this.f15156xA.start();
            z10 = true;
            this.f15157xB = true;
        } catch (Exception unused) {
            C3264kf.m14458b(TAG, "startMuxer error!!!");
            z10 = false;
        }
        InterfaceC3198hw interfaceC3198hw = this.f15155wT;
        if (interfaceC3198hw != null) {
            interfaceC3198hw.mo14076L(z10);
        }
    }

    /* JADX INFO: renamed from: fK */
    public synchronized void m14074fK() {
        boolean z10 = false;
        try {
            this.f15156xA.stop();
            this.f15157xB = false;
            z10 = true;
        } catch (Exception unused) {
            C3264kf.m14458b(TAG, "stopMuxer error!!!");
        }
        InterfaceC3198hw interfaceC3198hw = this.f15155wT;
        if (interfaceC3198hw != null) {
            interfaceC3198hw.mo14077M(z10);
        }
    }

    /* JADX INFO: renamed from: fL */
    public void m14075fL() {
        if (this.f15157xB) {
            return;
        }
        this.f15156xA.release();
        this.f15156xA = null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m14070a(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (i10 == -1) {
            return false;
        }
        try {
            this.f15156xA.writeSampleData(i10, byteBuffer, bufferInfo);
            return true;
        } catch (Exception unused) {
            C3264kf.m14458b(TAG, "startMuxer error!!!");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m14069a(MediaFormat mediaFormat) {
        try {
            int iAddTrack = this.f15156xA.addTrack(mediaFormat);
            if (iAddTrack >= 0) {
                return iAddTrack;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        C3264kf.m14458b(TAG, "addMuxerTrack error!!!");
        return -1;
    }
}
