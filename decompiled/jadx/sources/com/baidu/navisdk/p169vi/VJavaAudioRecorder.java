package com.baidu.navisdk.p169vi;

import android.media.AudioRecord;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes3.dex */
public class VJavaAudioRecorder {
    private static final int AUDIO_FORMAT = 2;
    private static final int AUDIO_SOURCE = 1;
    protected static final int BUFFER_SIZE_IN_BYTES = Math.max(AudioRecord.getMinBufferSize(16000, 2, 2), 2048);
    private static final int CHANNEL_CONFIG = 2;
    private static final int SAMPLE_RATE = 16000;
    private static final String TAG = "VJavaAudioRecorder";
    private int mJniData;
    AudioRecord mRecord;
    private C7436b mRecordThread;
    private InterfaceC7435a mRecorderListener;
    private boolean isInit = false;
    private boolean isThreadStart = false;
    private boolean isStart = false;
    private boolean isStop = true;
    private Object mMutex = new Object();
    private short[] mBuffer = new short[2048];

    /* JADX INFO: renamed from: com.baidu.navisdk.vi.VJavaAudioRecorder$a */
    public interface InterfaceC7435a {
        /* JADX INFO: renamed from: a */
        void m39149a();

        /* JADX INFO: renamed from: a */
        void m39150a(short[] sArr, int i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.vi.VJavaAudioRecorder$b */
    public class C7436b extends Thread {
        public C7436b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (VJavaAudioRecorder.this.isInit) {
                VJavaAudioRecorder vJavaAudioRecorder = VJavaAudioRecorder.this;
                if (vJavaAudioRecorder.mRecord != null) {
                    if (vJavaAudioRecorder.isStop) {
                        synchronized (VJavaAudioRecorder.this.mMutex) {
                            try {
                                LogUtil.m37974e(VJavaAudioRecorder.TAG, "java record thread read stop");
                                VJavaAudioRecorder.this.mMutex.wait();
                                LogUtil.m37974e(VJavaAudioRecorder.TAG, "java record thread read start");
                            } catch (InterruptedException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                    if (!VJavaAudioRecorder.this.isInit) {
                        break;
                    }
                    VJavaAudioRecorder vJavaAudioRecorder2 = VJavaAudioRecorder.this;
                    if (vJavaAudioRecorder2.mRecord == null) {
                        break;
                    }
                    boolean z10 = vJavaAudioRecorder2.isStop;
                    VJavaAudioRecorder vJavaAudioRecorder3 = VJavaAudioRecorder.this;
                    if (z10) {
                        vJavaAudioRecorder3.mRecord.stop();
                    } else {
                        int i10 = vJavaAudioRecorder3.mRecord.read(vJavaAudioRecorder3.mBuffer, 0, VJavaAudioRecorder.this.mBuffer.length);
                        if (!VJavaAudioRecorder.this.isStop) {
                            if (i10 > 0) {
                                LogUtil.m37974e(VJavaAudioRecorder.TAG, "java record thread read len:" + i10);
                                VJavaAudioRecorder vJavaAudioRecorder4 = VJavaAudioRecorder.this;
                                vJavaAudioRecorder4.onRecordReadData(vJavaAudioRecorder4.mBuffer, i10);
                            } else {
                                LogUtil.m37974e(VJavaAudioRecorder.TAG, "java record thread read error len = " + i10);
                                VJavaAudioRecorder.this.onRecordReadError();
                            }
                        }
                    }
                } else {
                    break;
                }
            }
            LogUtil.m37974e(VJavaAudioRecorder.TAG, "java record thread end");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRecordReadData(short[] sArr, int i10) {
        if (this.isStop) {
            LogUtil.m37974e(TAG, "onRecordReadData, has stopped");
            return;
        }
        InterfaceC7435a interfaceC7435a = this.mRecorderListener;
        if (interfaceC7435a != null) {
            interfaceC7435a.m39150a(sArr, i10);
        } else {
            onReadData(sArr, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRecordReadError() {
        try {
            InterfaceC7435a interfaceC7435a = this.mRecorderListener;
            if (interfaceC7435a != null) {
                interfaceC7435a.m39149a();
            } else {
                onReadError();
            }
        } catch (Throwable unused) {
        }
    }

    public int getAudioSessionId() {
        AudioRecord audioRecord = this.mRecord;
        if (audioRecord == null || audioRecord.getRecordingState() != 3) {
            return 0;
        }
        return this.mRecord.getAudioSessionId();
    }

    public boolean init() {
        try {
            LogUtil.m37974e("VoiceRecordView", "  MyClickListener isLongClick isInit " + this.isInit);
            if (this.isInit) {
                return true;
            }
            int i10 = 6;
            while (true) {
                int i11 = i10 - 1;
                if (i10 < 0) {
                    LogUtil.m37974e(TAG, "fail to onCreateView audio record!");
                    return false;
                }
                AudioRecord audioRecord = new AudioRecord(1, 16000, 2, 2, BUFFER_SIZE_IN_BYTES);
                this.mRecord = audioRecord;
                if (audioRecord.getState() == 1) {
                    LogUtil.m37974e(TAG, "success to onCreateView audio record!");
                    this.isInit = true;
                    C7436b c7436b = new C7436b();
                    this.mRecordThread = c7436b;
                    c7436b.start();
                    return true;
                }
                i10 = i11;
            }
        } catch (Exception unused) {
            LogUtil.m37974e(TAG, "fail to onCreateView audio record for exception!");
            return false;
        }
    }

    public boolean isCanRecord() {
        return this.isInit;
    }

    public native void onReadData(short[] sArr, int i10);

    public native void onReadError();

    public void release() {
        if (!this.isInit || this.mRecord == null) {
            return;
        }
        this.isInit = false;
        this.mRecordThread = null;
        LogUtil.m37974e(TAG, "release recod");
        this.mRecord.release();
        this.mRecord = null;
        synchronized (this.mMutex) {
            this.mMutex.notify();
        }
    }

    public void setRecorderListener(InterfaceC7435a interfaceC7435a) {
        this.mRecorderListener = interfaceC7435a;
    }

    public boolean start() {
        if (!this.isInit || this.mRecord == null) {
            return false;
        }
        if (this.isStart) {
            return true;
        }
        LogUtil.m37974e(TAG, "start recod");
        this.isStart = true;
        this.isStop = false;
        try {
            this.mRecord.startRecording();
        } catch (Exception unused) {
        }
        synchronized (this.mMutex) {
            this.mMutex.notify();
        }
        return true;
    }

    public boolean stop() {
        if (!this.isInit || this.mRecord == null) {
            return false;
        }
        if (this.isStop) {
            return true;
        }
        LogUtil.m37974e(TAG, "stop recod");
        this.isStart = false;
        this.isStop = true;
        return true;
    }
}
