package com.baidu.p055ar.audio;

import com.baidu.p055ar.C2996bq;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.InterfaceC2995bp;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class EasyAudio implements IEasyAudio, VolumeListener, InterfaceC2995bp {
    private static final String TAG = "EasyAudio";

    /* JADX INFO: renamed from: kX */
    private static volatile EasyAudio f14116kX;

    /* JADX INFO: renamed from: kS */
    private C2996bq f14117kS;

    /* JADX INFO: renamed from: kT */
    private ArrayList<EasyAudioCallback> f14118kT;

    /* JADX INFO: renamed from: kU */
    private ArrayList<VolumeListener> f14119kU;

    /* JADX INFO: renamed from: kV */
    private final Lock f14120kV = new ReentrantLock(true);

    /* JADX INFO: renamed from: kW */
    private final Lock f14121kW = new ReentrantLock(true);

    private EasyAudio() {
    }

    /* JADX INFO: renamed from: ch */
    private synchronized void m13025ch() {
        C2996bq c2996bq = this.f14117kS;
        if (c2996bq != null) {
            c2996bq.m13195bV();
            this.f14117kS.m13196bW();
            this.f14117kS = null;
        }
    }

    /* JADX INFO: renamed from: ci */
    private synchronized void m13026ci() {
        try {
            this.f14120kV.lock();
            try {
                ArrayList<EasyAudioCallback> arrayList = this.f14118kT;
                if (arrayList != null) {
                    arrayList.clear();
                    this.f14118kT = null;
                }
                this.f14120kV.unlock();
                ArrayList<VolumeListener> arrayList2 = this.f14119kU;
                if (arrayList2 != null) {
                    arrayList2.clear();
                    this.f14119kU = null;
                }
                releaseInstance();
            } catch (Throwable th2) {
                this.f14120kV.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static EasyAudio getInstance() {
        if (f14116kX == null) {
            synchronized (EasyAudio.class) {
                try {
                    if (f14116kX == null) {
                        f14116kX = new EasyAudio();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14116kX;
    }

    private static void releaseInstance() {
        f14116kX = null;
    }

    @Override // com.baidu.p055ar.InterfaceC2995bp
    public void onAudioFrameAvailable(ByteBuffer byteBuffer, int i10, long j10) {
        this.f14120kV.lock();
        try {
            ArrayList<EasyAudioCallback> arrayList = this.f14118kT;
            if (arrayList != null) {
                Iterator<EasyAudioCallback> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onAudioFrameAvailable(byteBuffer, i10, j10);
                }
            }
        } finally {
            this.f14120kV.unlock();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC2995bp
    public void onAudioRelease() {
        m13026ci();
    }

    @Override // com.baidu.p055ar.InterfaceC2995bp
    public void onAudioSetup(boolean z10) {
        if (z10) {
            C2996bq c2996bq = this.f14117kS;
            if (c2996bq != null) {
                c2996bq.startAudio();
                return;
            }
            return;
        }
        ArrayList<EasyAudioCallback> arrayList = this.f14118kT;
        if (arrayList == null || arrayList.get(0) == null) {
            return;
        }
        this.f14118kT.get(0).onAudioStart(false, null);
        release();
    }

    @Override // com.baidu.p055ar.InterfaceC2995bp
    public void onAudioStart(boolean z10) {
        ArrayList<EasyAudioCallback> arrayList = this.f14118kT;
        if (arrayList != null && arrayList.get(0) != null && this.f14117kS != null) {
            this.f14118kT.get(0).onAudioStart(z10, this.f14117kS.m13197bX());
        }
        if (z10) {
            return;
        }
        release();
    }

    @Override // com.baidu.p055ar.InterfaceC2995bp
    public void onAudioStop(boolean z10) {
        ArrayList<EasyAudioCallback> arrayList = this.f14118kT;
        if (arrayList == null || arrayList.get(0) == null) {
            return;
        }
        this.f14118kT.get(0).onAudioStop(z10);
    }

    @Override // com.baidu.p055ar.audio.VolumeListener
    public void onRealtimeVolume(int i10) {
        this.f14121kW.lock();
        try {
            ArrayList<VolumeListener> arrayList = this.f14119kU;
            if (arrayList != null) {
                Iterator<VolumeListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onRealtimeVolume(i10);
                }
            }
        } finally {
            this.f14121kW.unlock();
        }
    }

    @Override // com.baidu.p055ar.audio.IEasyAudio
    public void release() {
        m13025ch();
        m13026ci();
    }

    @Override // com.baidu.p055ar.audio.IEasyAudio
    public void removeVolumeListener(VolumeListener volumeListener) {
        if (volumeListener == null) {
            C3264kf.m14458b(TAG, "VolumeListener can not be null!!!");
            return;
        }
        this.f14121kW.lock();
        try {
            ArrayList<VolumeListener> arrayList = this.f14119kU;
            if (arrayList != null && arrayList.size() > 0 && this.f14119kU.contains(volumeListener)) {
                this.f14119kU.remove(volumeListener);
            }
        } finally {
            this.f14121kW.unlock();
        }
    }

    @Override // com.baidu.p055ar.audio.IEasyAudio
    public void setVolumeListener(VolumeListener volumeListener) {
        if (volumeListener == null) {
            C3264kf.m14458b(TAG, "VolumeListener can not be null!!!");
            return;
        }
        if (this.f14119kU == null) {
            this.f14119kU = new ArrayList<>();
        }
        if (this.f14119kU.contains(volumeListener)) {
            C3264kf.m14458b(TAG, "setVolumeListener volumeListener has been added!!!");
            return;
        }
        if (this.f14117kS == null) {
            this.f14117kS = C2996bq.m13186bT();
        }
        this.f14121kW.lock();
        try {
            if (this.f14119kU.size() == 0) {
                this.f14117kS.setVolumeListener(this);
            }
            this.f14119kU.add(volumeListener);
        } finally {
            this.f14121kW.unlock();
        }
    }

    @Override // com.baidu.p055ar.audio.IEasyAudio
    public void startAudio(AudioParams audioParams, EasyAudioCallback easyAudioCallback) {
        if (audioParams == null || easyAudioCallback == null) {
            C3264kf.m14458b(TAG, "AudioParams && EasyAudioCallback can not be null!!!");
            return;
        }
        if (this.f14117kS == null) {
            this.f14117kS = C2996bq.m13186bT();
        }
        if (this.f14118kT == null) {
            this.f14118kT = new ArrayList<>();
        }
        if (this.f14118kT.contains(easyAudioCallback)) {
            C3264kf.m14458b(TAG, "EasyAudio has been started!!!");
            return;
        }
        if (this.f14117kS.isRunning()) {
            easyAudioCallback.onAudioStart(true, this.f14117kS.m13197bX());
        } else {
            this.f14118kT.clear();
            this.f14117kS.m13194a(audioParams, this);
        }
        this.f14120kV.lock();
        try {
            ArrayList<EasyAudioCallback> arrayList = this.f14118kT;
            if (arrayList != null) {
                arrayList.add(easyAudioCallback);
            }
        } finally {
            this.f14120kV.unlock();
        }
    }

    @Override // com.baidu.p055ar.audio.IEasyAudio
    public void stopAudio(EasyAudioCallback easyAudioCallback) {
        if (easyAudioCallback == null) {
            C3264kf.m14458b(TAG, "EasyAudioCallback can not be null!!!");
            return;
        }
        ArrayList<EasyAudioCallback> arrayList = this.f14118kT;
        if (arrayList == null || !arrayList.contains(easyAudioCallback)) {
            C3264kf.m14458b(TAG, "Please confirm EasyAudio has been started!!!");
            return;
        }
        if (this.f14118kT.size() <= 1) {
            m13025ch();
            return;
        }
        this.f14120kV.lock();
        try {
            boolean zRemove = this.f14118kT.remove(easyAudioCallback);
            this.f14120kV.unlock();
            easyAudioCallback.onAudioStop(zRemove);
        } catch (Throwable th2) {
            this.f14120kV.unlock();
            throw th2;
        }
    }
}
