package com.iflytek.sparkchain.media.record;

import android.annotation.SuppressLint;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.iflytek.sparkchain.media.RecorderHelper;
import com.iflytek.sparkchain.media.listener.DecibelListener;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class PcmRecorder extends Thread {
    public static final int MSG_RELEASE_RECORD = 2;
    public static final int MSG_START_RECORD = 0;
    public static final int MSG_STOP_RECORD = 1;
    public static final int RATE16K = 16000;
    public static final int READ_INTERVAL40MS = 40;
    private static final int RECORD_BUFFER_TIMES_FOR_FRAME = 4;
    private static final String TAG = "PcmRecorder";
    private startFinishListener finishListener;
    private int mAudioSource;
    public Handler mRecordHandle;
    private final short DEFAULT_BIT_SAMPLES = 16;
    private byte[] mDataBuffer = null;
    private AudioRecord mRecorder = null;
    private InterfaceC10797b mOutListener = null;
    private AtomicBoolean exit = new AtomicBoolean(false);
    private double checkDataSum = 0.0d;
    private double checkStandDev = 0.0d;
    private int mRate = 16000;
    private int mInterval = 40;
    private int mReadInterval = 40;
    private short mChannel = 1;
    private int audioFormat = 2;
    private int mBufferSize = 0;

    @Deprecated
    public static class Builder {
        private DecibelListener decibelListener;
        private int audioSource = 1;
        private int rate = 16000;
        private short channel = 1;
        private int audioFormat = 2;
        private int bufferSize = 0;

        public static Builder build() {
            return new Builder();
        }

        public int getAudioFormat() {
            return this.audioFormat;
        }

        public int getAudioSource() {
            return this.audioSource;
        }

        public int getBufferSize() {
            return this.bufferSize;
        }

        public short getChannel() {
            return this.channel;
        }

        public DecibelListener getDecibelListener() {
            return this.decibelListener;
        }

        public int getRate() {
            return this.rate;
        }

        public Builder setAudioFormat(int i10) {
            this.audioFormat = i10;
            return this;
        }

        public Builder setAudioSource(int i10) {
            this.audioSource = i10;
            return this;
        }

        public Builder setBufferSize(int i10) {
            this.bufferSize = i10;
            return this;
        }

        public Builder setChannel(short s10) {
            this.channel = s10;
            return this;
        }

        public Builder setDecibelListener(DecibelListener decibelListener) {
            this.decibelListener = decibelListener;
            return this;
        }

        public Builder setRate(int i10) {
            this.rate = i10;
            return this;
        }
    }

    public interface startFinishListener {
        void onFinish();
    }

    public PcmRecorder(RecorderHelper.Params params, InterfaceC10797b interfaceC10797b) {
        setListener(interfaceC10797b);
        init(params.getSource(), params.getRate(), params.getChannel(), params.getFormat(), params.getSize());
    }

    private int calculateVolume(byte[] bArr) {
        double dAbs = 0.0d;
        for (int i10 = 0; i10 < bArr.length; i10 += 2) {
            int i11 = (bArr[i10] & 255) + ((bArr[i10 + 1] & 255) << 8);
            if (i11 >= 32768) {
                i11 = 65535 - i11;
            }
            dAbs += (double) Math.abs(i11);
        }
        return (int) (Math.log10(((dAbs / ((double) bArr.length)) / 2.0d) + 1.0d) * 10.0d);
    }

    private double checkAudio(byte[] bArr, int i10) {
        double dPow = 0.0d;
        if (bArr == null || i10 <= 0) {
            return 0.0d;
        }
        double d10 = 0.0d;
        for (byte b10 : bArr) {
            d10 += (double) b10;
        }
        double length = d10 / ((double) bArr.length);
        for (byte b11 : bArr) {
            dPow += Math.pow(((double) b11) - length, 2.0d);
        }
        return Math.sqrt(dPow / ((double) (bArr.length - 1)));
    }

    private void init(int i10, int i11, short s10, int i12, int i13) {
        this.mAudioSource = i10;
        this.mRate = i11;
        this.mChannel = s10;
        this.audioFormat = i12;
        this.mBufferSize = i13;
        int i14 = this.mInterval;
        if (i14 < 40 || i14 > 100) {
            this.mInterval = 40;
        }
        this.mReadInterval = 10;
        setPriority(10);
        setFinishListener(new startFinishListener() { // from class: com.iflytek.sparkchain.media.record.PcmRecorder.1
            boolean isInit = false;

            @Override // com.iflytek.sparkchain.media.record.PcmRecorder.startFinishListener
            public void onFinish() {
                if (this.isInit) {
                    return;
                }
                PcmRecorder.this.startRecording();
                this.isInit = true;
            }
        });
        start();
        Log.i(TAG, "START RUN");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRetry() throws InterruptedException, SpeechError {
        if (this.exit.get()) {
            return;
        }
        try {
            initRecord(this.mChannel, this.mRate, this.mInterval, this.audioFormat, this.mBufferSize);
        } catch (Exception unused) {
            Thread.sleep(40L);
            throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
        }
    }

    private int readRecordData() throws SpeechError {
        InterfaceC10797b interfaceC10797b;
        String str;
        AudioRecord audioRecord = this.mRecorder;
        if (audioRecord == null) {
            str = "mRecorder is null";
        } else {
            if (this.mOutListener != null) {
                byte[] bArr = this.mDataBuffer;
                int i10 = audioRecord.read(bArr, 0, bArr.length);
                if (i10 > 0 && (interfaceC10797b = this.mOutListener) != null) {
                    interfaceC10797b.onBuffer(this.mDataBuffer, 0, i10);
                    this.mOutListener.onDecibel(calculateVolume(this.mDataBuffer));
                    return i10;
                }
                if (i10 >= 0) {
                    return i10;
                }
                Log.e(TAG, "Record read data error: " + i10);
                InterfaceC10797b interfaceC10797b2 = this.mOutListener;
                if (interfaceC10797b2 != null) {
                    interfaceC10797b2.onError(new SpeechError(ErrorCode.ERROR_AUDIO_RECORD));
                }
                throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
            }
            str = "mOutListener is null";
        }
        Log.e(TAG, str);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        synchronized (this) {
            try {
                try {
                    if (this.mRecorder != null) {
                        Log.d(TAG, "release record begin");
                        this.mRecorder.release();
                        this.mRecorder = null;
                        InterfaceC10797b interfaceC10797b = this.mOutListener;
                        if (interfaceC10797b != null) {
                            interfaceC10797b.onRelease();
                            this.mOutListener = null;
                        }
                        Log.d(TAG, "release record over");
                    }
                } catch (Exception e10) {
                    Log.e(TAG, "Exception：" + e10.toString());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRecord() throws InterruptedException, SpeechError {
        InterfaceC10797b interfaceC10797b = this.mOutListener;
        boolean z10 = true;
        if (interfaceC10797b != null) {
            interfaceC10797b.onStart(true);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.exit.get()) {
            int recordData = readRecordData();
            if (z10) {
                this.checkDataSum += (double) recordData;
                double d10 = this.checkStandDev;
                byte[] bArr = this.mDataBuffer;
                this.checkStandDev = d10 + checkAudio(bArr, bArr.length);
                Log.e(TAG, "checkAudio:checkStandDev=" + this.checkStandDev);
                if (System.currentTimeMillis() - jCurrentTimeMillis >= 1000) {
                    if (this.checkDataSum == 0.0d || this.checkStandDev == 0.0d) {
                        Log.e(TAG, "checkDataSum=" + this.checkDataSum + ",checkStandDev=" + this.checkStandDev);
                        Log.e(TAG, "cannot get record permission, get invalid audio data.");
                        throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
                    }
                    z10 = false;
                }
            }
            if (this.mDataBuffer.length > recordData) {
                Log.i(TAG, "current record read size is less than buffer size: " + recordData);
                Thread.sleep((long) this.mReadInterval);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRetry() throws InterruptedException, SpeechError {
        int i10 = 0;
        while (!this.exit.get()) {
            try {
                this.mRecorder.startRecording();
                if (this.mRecorder.getRecordingState() == 3) {
                    return;
                }
                Log.e(TAG, "recorder state is not recoding");
                throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
            } catch (Exception unused) {
                i10++;
                if (i10 >= 10) {
                    Log.e(TAG, "recoder start failed");
                    throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
                }
                Thread.sleep(40L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stop(boolean z10) {
        if (z10) {
            synchronized (this) {
                try {
                    try {
                        Log.d(TAG, "stopRecord...release");
                        AudioRecord audioRecord = this.mRecorder;
                        if (audioRecord != null) {
                            if (3 == audioRecord.getRecordingState() && 1 == this.mRecorder.getState()) {
                                Log.d(TAG, "stopRecord releaseRecording ing...");
                                this.mRecorder.release();
                                Log.d(TAG, "stopRecord releaseRecording end...");
                                this.mRecorder = null;
                            }
                            InterfaceC10797b interfaceC10797b = this.mOutListener;
                            if (interfaceC10797b != null) {
                                interfaceC10797b.onRelease();
                                this.mOutListener = null;
                            }
                        }
                    } catch (Exception e10) {
                        Log.e(TAG, "Exception: " + e10.toString());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        Log.d(TAG, "stop record");
    }

    public void finalize() throws Throwable {
        Log.d(TAG, "[finalize] release recoder");
        releaseRecord();
        super.finalize();
    }

    public void initRecord(short s10, int i10, int i11, int i12, int i13) throws SpeechError {
        if (this.mRecorder != null) {
            Log.d(TAG, "[initRecord] recoder release first");
            release();
        }
        int i14 = (i11 * i10) / 1000;
        int i15 = ((i14 * 64) * s10) / 8;
        int i16 = s10 == 1 ? 2 : 3;
        int minBufferSize = AudioRecord.getMinBufferSize(i10, i16, i12);
        AudioRecord audioRecord = new AudioRecord(this.mAudioSource, i10, i16, i12, i15 < minBufferSize ? minBufferSize : i15);
        this.mRecorder = audioRecord;
        if (i13 == 0) {
            i13 = ((i14 * s10) * 16) / 8;
        }
        this.mDataBuffer = new byte[i13];
        if (audioRecord.getState() != 1) {
            Log.d(TAG, "create AudioRecord errormRecorder state" + this.mRecorder.getState());
            InterfaceC10797b interfaceC10797b = this.mOutListener;
            if (interfaceC10797b != null) {
                interfaceC10797b.onError(new SpeechError(ErrorCode.ERROR_AUDIO_RECORD));
            }
            throw new SpeechError(ErrorCode.ERROR_AUDIO_RECORD);
        }
    }

    public void releaseRecord() {
        if (this.mRecordHandle == null) {
            Log.e(TAG, "mRecordHandle is NULL");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        this.mRecordHandle.sendMessage(messageObtain);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    @SuppressLint({"HandlerLeak"})
    public void run() {
        Log.i("PcmRecord", "run....");
        try {
            initRetry();
            startRetry();
            Looper.prepare();
            this.mRecordHandle = new Handler() { // from class: com.iflytek.sparkchain.media.record.PcmRecorder.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    try {
                        int i10 = message.what;
                        if (i10 == 0) {
                            Log.i("mRecordHandle: ", "msg.what: " + message.what);
                            PcmRecorder.this.exit.set(false);
                            if (PcmRecorder.this.mRecorder == null) {
                                PcmRecorder.this.initRetry();
                                PcmRecorder.this.startRetry();
                            }
                            PcmRecorder.this.startRecord();
                            return;
                        }
                        if (i10 == 1) {
                            Log.i("mRecordHandle: ", "msg.what: " + message.what);
                            PcmRecorder.this.stop(((Boolean) message.obj).booleanValue());
                            return;
                        }
                        if (i10 != 2) {
                            return;
                        }
                        Log.i("mRecordHandle: ", "msg.what: " + message.what);
                        PcmRecorder.this.release();
                    } catch (Exception e10) {
                        Log.e(PcmRecorder.TAG, "Exception：" + e10.getMessage());
                        if (PcmRecorder.this.mOutListener != null) {
                            PcmRecorder.this.mOutListener.onError(new SpeechError(ErrorCode.ERROR_AUDIO_RECORD));
                        }
                    }
                }
            };
            this.finishListener.onFinish();
            Looper.loop();
        } catch (Exception e10) {
            Log.e("PcmRecord", "Exception：" + e10.getMessage());
            InterfaceC10797b interfaceC10797b = this.mOutListener;
            if (interfaceC10797b != null) {
                interfaceC10797b.onError(new SpeechError(ErrorCode.ERROR_AUDIO_RECORD));
            }
        }
    }

    public void setFinishListener(startFinishListener startfinishlistener) {
        this.finishListener = startfinishlistener;
    }

    public void setListener(final com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener pcmRecordListener) {
        this.mOutListener = new InterfaceC10797b() { // from class: com.iflytek.sparkchain.media.record.PcmRecorder.2
            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onBuffer(byte[] bArr, int i10, int i11) {
                pcmRecordListener.onRecordBuffer(bArr, i10, i11);
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onDecibel(int i10) {
                pcmRecordListener.onDecibel(i10);
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onError(SpeechError speechError) {
                pcmRecordListener.onError((com.iflytek.sparkchain.core.media.speech.SpeechError) speechError);
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onRelease() {
                pcmRecordListener.onRecordReleased();
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onStart(boolean z10) {
                pcmRecordListener.onRecordStarted(z10);
            }
        };
    }

    public void startRecording() {
        if (this.mRecordHandle == null) {
            Log.e(TAG, "mRecordHandle is NULL");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        this.mRecordHandle.sendMessage(messageObtain);
    }

    public void stopRecord(boolean z10) {
        if (this.mRecordHandle == null) {
            Log.e(TAG, "mRecordHandle is NULL");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = Boolean.valueOf(z10);
        Log.i("mRecordHandle: ", "stopRecord " + messageObtain.what);
        this.exit.set(true);
        this.mRecordHandle.sendMessage(messageObtain);
    }

    public void setListener(InterfaceC10797b interfaceC10797b) {
        this.mOutListener = interfaceC10797b;
    }

    public PcmRecorder(Builder builder, com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener pcmRecordListener) {
        setListener(pcmRecordListener);
        init(builder.audioSource, builder.rate, builder.channel, builder.audioFormat, builder.bufferSize);
    }
}
