package com.iflytek.sparkchain.core.asr;

import android.media.AudioRecord;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class AudioRecorder {
    private static AudioRecorder mInstance;
    private final String TAG;
    private int audioFormat;
    private int bufferSize;
    private AudioDataCallback callback;
    private int channels;
    private AtomicBoolean isStart;
    private AudioRecord mRecorder;
    private String path;
    Runnable recordRunnable;
    private Thread recordThread;
    private int sampleRateInHz;

    public interface AudioDataCallback {
        void onAudioData(byte[] bArr, int i10);

        void onAudioVolume(double d10, int i10);
    }

    public AudioRecorder(int i10, int i11, int i12) {
        this.TAG = "AudioRecorder";
        this.sampleRateInHz = 16000;
        this.audioFormat = 2;
        this.channels = 16;
        this.isStart = new AtomicBoolean();
        this.path = "/sdcard/iflytek/audio.wav";
        this.recordRunnable = new Runnable() { // from class: com.iflytek.sparkchain.core.asr.AudioRecorder.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        if (AudioRecorder.this.mRecorder != null) {
                            Process.setThreadPriority(-19);
                            byte[] bArr = new byte[AudioRecorder.this.bufferSize];
                            int state = AudioRecorder.this.mRecorder.getState();
                            AudioRecorder audioRecorder = AudioRecorder.this;
                            if (state != 1) {
                                audioRecorder.stopRecord();
                                if (AudioRecorder.this.mRecorder != null) {
                                    AudioRecorder.this.mRecorder.stop();
                                    AudioRecorder.this.mRecorder.release();
                                    AudioRecorder.this.mRecorder = null;
                                    return;
                                }
                                return;
                            }
                            audioRecorder.mRecorder.startRecording();
                            while (AudioRecorder.this.isStart.get()) {
                                synchronized (this) {
                                    try {
                                        if (AudioRecorder.this.mRecorder != null) {
                                            int i13 = AudioRecorder.this.mRecorder.read(bArr, 0, AudioRecorder.this.bufferSize);
                                            if (i13 != -3 && i13 != -2) {
                                                if (i13 != 0 && i13 != -1 && AudioRecorder.this.isStart.get()) {
                                                    int i14 = i13 / 2;
                                                    double d10 = 0.0d;
                                                    for (int i15 = 0; i15 < i13; i15 += 2) {
                                                        double d11 = (short) ((bArr[i15] & 255) | ((bArr[i15 + 1] & 255) << 8));
                                                        d10 += d11 * d11;
                                                    }
                                                    double dSqrt = Math.sqrt(d10 / ((double) i14));
                                                    double dLog10 = dSqrt > 1.0E-10d ? Math.log10(dSqrt / 32767.0d) * 20.0d : -120.0d;
                                                    AudioRecorder.this.callback.onAudioVolume(dLog10, dLog10 > -60.0d ? (int) Math.min(9.0d, Math.max(0.0d, ((60.0d + dLog10) * 9.0d) / 40.0d)) : 0);
                                                    AudioRecorder.this.callback.onAudioData(bArr, i13);
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                        if (AudioRecorder.this.mRecorder == null) {
                            return;
                        }
                    } catch (Exception e10) {
                        Log.w("AudioRecorder", "录音异常:" + e10.toString());
                        e10.printStackTrace();
                        if (AudioRecorder.this.mRecorder == null) {
                            return;
                        }
                    }
                    AudioRecorder.this.mRecorder.stop();
                    AudioRecorder.this.mRecorder.release();
                    AudioRecorder.this.mRecorder = null;
                } catch (Throwable th3) {
                    if (AudioRecorder.this.mRecorder != null) {
                        AudioRecorder.this.mRecorder.stop();
                        AudioRecorder.this.mRecorder.release();
                        AudioRecorder.this.mRecorder = null;
                    }
                    throw th3;
                }
            }
        };
        this.sampleRateInHz = i10;
        this.audioFormat = i11;
        this.channels = i12;
        this.bufferSize = AudioRecord.getMinBufferSize(i10, i12, i11);
        this.mRecorder = new AudioRecord(1, i10, i12, i11, this.bufferSize);
    }

    public static AudioRecorder getInstance() {
        if (mInstance == null) {
            synchronized (AudioRecorder.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new AudioRecorder();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mInstance;
    }

    private void startThread() {
        destroyThread();
        this.isStart.set(true);
        StringBuilder sb2 = new StringBuilder("recordThread：");
        sb2.append(this.recordThread == null);
        Log.i("AudioRecorder", sb2.toString());
        if (this.recordThread == null) {
            Thread thread = new Thread(this.recordRunnable);
            this.recordThread = thread;
            thread.start();
        }
    }

    public void destroyThread() {
        synchronized (this) {
            try {
                try {
                    try {
                        this.isStart.set(false);
                        Thread thread = this.recordThread;
                        if (thread != null) {
                            try {
                                if (thread.isAlive()) {
                                    try {
                                        this.recordThread.interrupt();
                                        this.recordThread.join();
                                    } catch (Exception e10) {
                                        e10.printStackTrace();
                                    }
                                    this.recordThread = null;
                                }
                            } catch (Throwable th2) {
                                this.recordThread = null;
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                this.recordThread = null;
            } catch (Throwable th4) {
                this.recordThread = null;
                throw th4;
            }
        }
    }

    public void registerCallBack(AudioDataCallback audioDataCallback) {
        this.callback = audioDataCallback;
    }

    public void startRecord() {
        try {
            startThread();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void stopRecord() {
        destroyThread();
        synchronized (this) {
            try {
                try {
                    try {
                        if (this.callback != null) {
                            this.callback = null;
                        }
                        AudioRecord audioRecord = this.mRecorder;
                        if (audioRecord != null) {
                            if (audioRecord.getState() == 1) {
                                this.mRecorder.stop();
                            }
                            AudioRecord audioRecord2 = this.mRecorder;
                            if (audioRecord2 != null) {
                                audioRecord2.release();
                            }
                            this.mRecorder = null;
                        }
                        if (mInstance != null) {
                            mInstance = null;
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    mInstance = null;
                } catch (Throwable th2) {
                    mInstance = null;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void writeDataToFile(String str, byte[] bArr, boolean z10) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileChannel channel = new FileOutputStream(str, z10).getChannel();
            channel.write(ByteBuffer.wrap(bArr));
            channel.force(true);
            channel.close();
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
        } catch (IOException e11) {
            Log.e("AudioRecorder", "writeFile:" + e11.toString());
        }
    }

    public AudioRecorder() {
        this(16000, 2, 16);
    }
}
