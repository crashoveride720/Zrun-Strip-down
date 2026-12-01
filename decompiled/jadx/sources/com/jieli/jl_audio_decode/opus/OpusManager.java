package com.jieli.jl_audio_decode.opus;

import android.util.Log;
import com.jieli.jl_audio_decode.callback.OnDecodeStreamCallback;
import com.jieli.jl_audio_decode.callback.OnEncodeStreamCallback;
import com.jieli.jl_audio_decode.callback.OnStateCallback;
import com.jieli.jl_audio_decode.callback.OnThreadFinishListener;
import com.jieli.jl_audio_decode.constant.DecodeConstant;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.jieli.jl_audio_decode.exceptions.OpusException;
import com.jieli.jl_audio_decode.opus.OpusManager;
import com.jieli.jl_audio_decode.opus.model.OggConfigure;
import com.jieli.jl_audio_decode.opus.model.OpusOption;
import com.jieli.jl_audio_decode.tool.AddStreamDataThread;
import com.jieli.jl_audio_decode.tool.BaseManager;
import com.jieli.jl_audio_decode.tool.DecodeFileThread;
import com.jieli.jl_audio_decode.tool.EncodeFileThread;
import java.util.Locale;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class OpusManager extends BaseManager {
    private static final String TAG = "OpusManager";
    public static boolean isLog;
    private AddStreamDataThread mAddStreamDataThread;
    private DecodeFileThread mDecodeFileThread;
    private volatile OnStateCallback mDecodeStateCb;
    private volatile OnDecodeStreamCallback mDecodeStreamCb;
    private EncodeFileThread mEncodeFileThread;
    private volatile OnStateCallback mEncodeStateCb;
    private volatile OnEncodeStreamCallback mEncodeStreamCb;
    private AddStreamDataThread mEncodeStreamDataThread;
    private volatile long managerAddr = initNativeID();

    static {
        try {
            System.loadLibrary(DecodeConstant.JL_OPUS_LIB);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        isLog = false;
    }

    public OpusManager() throws OpusException {
        if (this.managerAddr == 0) {
            throw new OpusException("Can not load jl_opus lib");
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m61905a(OpusManager opusManager, long j10) {
        AddStreamDataThread addStreamDataThread = opusManager.mAddStreamDataThread;
        if (addStreamDataThread == null || addStreamDataThread.getId() != j10) {
            return;
        }
        opusManager.mAddStreamDataThread = null;
        opusManager.setDecodeStreamCb(null);
    }

    private void addEncodeStreamData(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.mEncodeStreamDataThread == null) {
            AddStreamDataThread addStreamDataThread = new AddStreamDataThread(this, 0, this.mEncodeStreamCb, new OnThreadFinishListener() { // from class: vh.d
                @Override // com.jieli.jl_audio_decode.callback.OnThreadFinishListener
                public final void onThreadFinish(long j10) {
                    OpusManager.m61906b(this.f97980a, j10);
                }
            });
            this.mEncodeStreamDataThread = addStreamDataThread;
            addStreamDataThread.start();
        }
        this.mEncodeStreamDataThread.addStreamData(bArr);
    }

    private void addStreamData(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.mAddStreamDataThread == null) {
            AddStreamDataThread addStreamDataThread = new AddStreamDataThread(this, 2, this.mDecodeStreamCb, new OnThreadFinishListener() { // from class: vh.b
                @Override // com.jieli.jl_audio_decode.callback.OnThreadFinishListener
                public final void onThreadFinish(long j10) {
                    OpusManager.m61905a(this.f97978a, j10);
                }
            });
            this.mAddStreamDataThread = addStreamDataThread;
            addStreamDataThread.start();
        }
        this.mAddStreamDataThread.addStreamData(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m61906b(OpusManager opusManager, long j10) {
        AddStreamDataThread addStreamDataThread = opusManager.mEncodeStreamDataThread;
        if (addStreamDataThread == null || addStreamDataThread.getId() != j10) {
            return;
        }
        opusManager.mEncodeStreamDataThread = null;
        opusManager.setEncodeStreamCb(null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m61907c(OpusManager opusManager, String str, String str2, OggConfigure oggConfigure, OnStateCallback onStateCallback) {
        int iTranscodingOggFile = opusManager.transcodingOggFile(opusManager.managerAddr, str, str2, oggConfigure);
        if (iTranscodingOggFile == 0 || onStateCallback == null) {
            return;
        }
        onStateCallback.onError(iTranscodingOggFile, ErrorCode.getErrorMsg(iTranscodingOggFile));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m61908d(OpusManager opusManager, long j10) {
        DecodeFileThread decodeFileThread = opusManager.mDecodeFileThread;
        if (decodeFileThread == null || decodeFileThread.getId() != j10) {
            return;
        }
        opusManager.mDecodeFileThread = null;
        opusManager.setDecodeStateCb(null);
    }

    private native int decodeAudioFile(String str, String str2, long j10, OpusOption opusOption);

    private native void decodeAudioStream(int i10, long j10, OpusOption opusOption);

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m61909e(OpusManager opusManager, long j10) {
        EncodeFileThread encodeFileThread = opusManager.mEncodeFileThread;
        if (encodeFileThread == null || encodeFileThread.getId() != j10) {
            return;
        }
        opusManager.mEncodeFileThread = null;
        opusManager.setEncodeStateCb(null);
    }

    private native int encodeOpusFile(String str, String str2, long j10, OpusOption opusOption);

    private native void encodeOpusStream(int i10, long j10, OpusOption opusOption);

    private native int getAudioStreamState(long j10);

    private native int getEncodeStreamState(long j10);

    private native int getTranscodingStreamState(long j10);

    private native long initNativeID();

    private void logContent(String str, String str2) {
        if (!isLog || str2 == null) {
            return;
        }
        Log.d(TAG, String.format(Locale.ENGLISH, "[%s]\t%s", str, str2));
    }

    private native int nativeDestroy(long j10);

    private native boolean saveAudioStream(byte[] bArr, long j10);

    private native boolean savePcmStream(byte[] bArr, long j10);

    private void setDecodeStateCb(OnStateCallback onStateCallback) {
        this.mDecodeStateCb = onStateCallback;
    }

    private void setDecodeStreamCb(OnDecodeStreamCallback onDecodeStreamCallback) {
        this.mDecodeStreamCb = onDecodeStreamCallback;
    }

    private void setEncodeStateCb(OnStateCallback onStateCallback) {
        this.mEncodeStateCb = onStateCallback;
    }

    private void setEncodeStreamCb(OnEncodeStreamCallback onEncodeStreamCallback) {
        this.mEncodeStreamCb = onEncodeStreamCallback;
    }

    private void startDecodeFileThread(String str, String str2, OpusOption opusOption) {
        if (this.mDecodeFileThread == null) {
            DecodeFileThread decodeFileThread = new DecodeFileThread(this, str, str2, opusOption, this.mDecodeStateCb, new OnThreadFinishListener() { // from class: vh.c
                @Override // com.jieli.jl_audio_decode.callback.OnThreadFinishListener
                public final void onThreadFinish(long j10) {
                    OpusManager.m61908d(this.f97979a, j10);
                }
            });
            this.mDecodeFileThread = decodeFileThread;
            decodeFileThread.start();
        }
    }

    private void startEncodeFileThread(String str, String str2, OpusOption opusOption) {
        if (this.mEncodeFileThread == null) {
            EncodeFileThread encodeFileThread = new EncodeFileThread(this, str, str2, opusOption, this.mEncodeStateCb, new OnThreadFinishListener() { // from class: vh.e
                @Override // com.jieli.jl_audio_decode.callback.OnThreadFinishListener
                public final void onThreadFinish(long j10) {
                    OpusManager.m61909e(this.f97981a, j10);
                }
            });
            this.mEncodeFileThread = encodeFileThread;
            encodeFileThread.start();
        }
    }

    private void stopAddDataThread() {
        AddStreamDataThread addStreamDataThread = this.mAddStreamDataThread;
        if (addStreamDataThread != null) {
            addStreamDataThread.stopThread();
        }
    }

    private void stopAddEncodeDataThread() {
        AddStreamDataThread addStreamDataThread = this.mEncodeStreamDataThread;
        if (addStreamDataThread != null) {
            addStreamDataThread.stopThread();
        }
    }

    private void stopDecodeFileThread() {
        DecodeFileThread decodeFileThread = this.mDecodeFileThread;
        if (decodeFileThread != null) {
            decodeFileThread.interrupt();
        }
    }

    private void stopEncodeFileThread() {
        EncodeFileThread encodeFileThread = this.mEncodeFileThread;
        if (encodeFileThread != null) {
            encodeFileThread.interrupt();
        }
    }

    private native int transcodingOggFile(long j10, String str, String str2, OggConfigure oggConfigure);

    private native void transcodingOggStream(long j10, int i10, OggConfigure oggConfigure);

    private native boolean writeOpusStream(long j10, byte[] bArr);

    public void decodeFile(String str, String str2, OpusOption opusOption, OnStateCallback onStateCallback) {
        if (this.mDecodeFileThread == null) {
            setDecodeStateCb(onStateCallback);
            startDecodeFileThread(str, str2, opusOption);
        } else if (onStateCallback != null) {
            onStateCallback.onError(-1003, "In process, please wait.");
        }
    }

    public void encodeFile(String str, String str2, OpusOption opusOption, OnStateCallback onStateCallback) {
        if (this.mEncodeFileThread == null) {
            setEncodeStateCb(onStateCallback);
            startEncodeFileThread(str, str2, opusOption);
        } else if (onStateCallback != null) {
            onStateCallback.onError(-1003, "In process, please wait.");
        }
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public boolean isDecodeStream() {
        return getAudioStreamState(this.managerAddr) == 1;
    }

    public boolean isEncodeStream() {
        return getEncodeStreamState(this.managerAddr) == 1;
    }

    public boolean isTranscoding() {
        return getTranscodingStreamState(this.managerAddr) == 1;
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public boolean nativeAddAudioStream(int i10, byte[] bArr) {
        logContent("nativeAddAudioStream", String.format(Locale.ENGLISH, "dataType : %d, data size : %d", Integer.valueOf(i10), Integer.valueOf(bArr == null ? 0 : bArr.length)));
        long j10 = this.managerAddr;
        return i10 == 0 ? savePcmStream(bArr, j10) : saveAudioStream(bArr, j10);
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public int nativeDecodeFile(String str, String str2, OpusOption opusOption) {
        if (opusOption == null) {
            opusOption = new OpusOption();
        }
        return decodeAudioFile(str, str2, this.managerAddr, opusOption);
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public void nativeDecodeStream(int i10) {
        nativeDecodeStream(i10, new OpusOption());
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public int nativeEncodeFile(String str, String str2, OpusOption opusOption) {
        return encodeOpusFile(str, str2, this.managerAddr, opusOption);
    }

    public void onDecodeStreamReceive(int i10, byte[] bArr) {
        if (this.mDecodeStreamCb == null) {
            return;
        }
        this.mDecodeStreamCb.onDecodeStream(bArr);
    }

    public void onEncodeStreamReceive(int i10, byte[] bArr) {
        if (this.mEncodeStreamCb == null) {
            return;
        }
        this.mEncodeStreamCb.onEncodeStream(bArr);
    }

    public void onStateCallback(int i10, int i11, int i12, String str) {
        switch (i10) {
            case 1:
            case 5:
                if (this.mDecodeStateCb != null) {
                    if (i11 == 0) {
                        this.mDecodeStateCb.onComplete(str);
                        break;
                    } else if (i11 == 1) {
                        this.mDecodeStateCb.onStart();
                        break;
                    } else if (i11 == 2) {
                        this.mDecodeStateCb.onError(i12, str);
                        break;
                    }
                }
                break;
            case 2:
                if (this.mEncodeStateCb != null) {
                    if (i11 == 0) {
                        this.mEncodeStateCb.onComplete(str);
                        break;
                    } else if (i11 == 1) {
                        this.mEncodeStateCb.onStart();
                        break;
                    } else if (i11 == 2) {
                        this.mEncodeStateCb.onError(i12, str);
                        break;
                    }
                }
                break;
            case 3:
            case 6:
                if (this.mDecodeStreamCb != null) {
                    if (i11 == 0) {
                        this.mDecodeStreamCb.onComplete(str);
                        break;
                    } else if (i11 == 1) {
                        this.mDecodeStreamCb.onStart();
                        break;
                    } else if (i11 == 2) {
                        this.mDecodeStreamCb.onError(i12, str);
                        break;
                    }
                }
                break;
            case 4:
                if (this.mEncodeStreamCb != null) {
                    if (i11 == 0) {
                        this.mEncodeStreamCb.onComplete(str);
                        break;
                    } else if (i11 == 1) {
                        this.mEncodeStreamCb.onStart();
                        break;
                    } else if (i11 == 2) {
                        this.mEncodeStreamCb.onError(i12, str);
                        break;
                    }
                }
                break;
        }
    }

    public void release() {
        if (isDecodeStream()) {
            stopDecodeStream();
        }
        if (isEncodeStream()) {
            stopEncodeStream();
        }
        stopDecodeFileThread();
        stopEncodeFileThread();
        stopAddDataThread();
        stopAddEncodeDataThread();
        setDecodeStateCb(null);
        setDecodeStateCb(null);
        setDecodeStateCb(null);
        setEncodeStreamCb(null);
        if (nativeDestroy(this.managerAddr) == 0) {
            this.managerAddr = 0L;
        }
    }

    public void startDecodeStream(OpusOption opusOption, OnDecodeStreamCallback onDecodeStreamCallback) {
        if (!isDecodeStream()) {
            setDecodeStreamCb(onDecodeStreamCallback);
            nativeDecodeStream(1, opusOption);
        } else if (onDecodeStreamCallback != null) {
            onDecodeStreamCallback.onError(-1003, "Decoding Stream is working, please don't open again.");
        }
    }

    public void startEncodeStream(OpusOption opusOption, OnEncodeStreamCallback onEncodeStreamCallback) {
        if (!isEncodeStream()) {
            setEncodeStreamCb(onEncodeStreamCallback);
            encodeOpusStream(1, this.managerAddr, opusOption);
        } else if (onEncodeStreamCallback != null) {
            onEncodeStreamCallback.onError(-1003, "Encoding Stream is working, please don't open again.");
        }
    }

    public void startTranscodingStream(OggConfigure oggConfigure, OnDecodeStreamCallback onDecodeStreamCallback) {
        if (!isTranscoding()) {
            setDecodeStreamCb(onDecodeStreamCallback);
            transcodingOggStream(this.managerAddr, 1, oggConfigure);
        } else if (onDecodeStreamCallback != null) {
            onDecodeStreamCallback.onError(-1003, ErrorCode.getErrorMsg(-1003));
        }
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public void stopDecodeStream() {
        if (isDecodeStream()) {
            nativeDecodeStream(0, new OpusOption());
        }
    }

    public void stopEncodeStream() {
        if (isEncodeStream()) {
            encodeOpusStream(0, this.managerAddr, new OpusOption());
        }
    }

    public void stopTranscodingStream() {
        if (isTranscoding()) {
            transcodingOggStream(this.managerAddr, 0, null);
        }
    }

    public void transcodingOggFile(final String str, final String str2, final OggConfigure oggConfigure, final OnStateCallback onStateCallback) {
        if (!isTranscoding()) {
            setDecodeStateCb(onStateCallback);
            Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: vh.a
                @Override // java.lang.Runnable
                public final void run() {
                    OpusManager.m61907c(this.f97973a, str, str2, oggConfigure, onStateCallback);
                }
            });
        } else if (onStateCallback != null) {
            onStateCallback.onError(-1003, ErrorCode.getErrorMsg(-1003));
        }
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public void writeAudioStream(byte[] bArr) {
        if (isDecodeStream()) {
            addStreamData(bArr);
        }
    }

    public void writeEncodeStream(byte[] bArr) {
        if (isEncodeStream()) {
            addEncodeStreamData(bArr);
        }
    }

    public void writeTransCodingStream(byte[] bArr) {
        if (isTranscoding()) {
            writeOpusStream(this.managerAddr, bArr);
        }
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public void nativeDecodeStream(int i10, OpusOption opusOption) {
        decodeAudioStream(i10, this.managerAddr, opusOption);
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public int nativeEncodeFile(String str, String str2) {
        return nativeEncodeFile(str, str2, new OpusOption());
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    @Deprecated
    public int nativeDecodeFile(String str, String str2) {
        return nativeDecodeFile(str, str2, new OpusOption());
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public void decodeFile(String str, String str2, OnStateCallback onStateCallback) {
        decodeFile(str, str2, new OpusOption(), onStateCallback);
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public void encodeFile(String str, String str2, OnStateCallback onStateCallback) {
        encodeFile(str, str2, new OpusOption(), onStateCallback);
    }

    @Override // com.jieli.jl_audio_decode.tool.BaseManager
    public void startDecodeStream(OnDecodeStreamCallback onDecodeStreamCallback) {
        startDecodeStream(new OpusOption(), onDecodeStreamCallback);
    }

    public void startEncodeStream(OnEncodeStreamCallback onEncodeStreamCallback) {
        startEncodeStream(new OpusOption(), onEncodeStreamCallback);
    }

    public void startTranscodingStream(OnDecodeStreamCallback onDecodeStreamCallback) {
        startTranscodingStream(new OggConfigure(), onDecodeStreamCallback);
    }

    public void transcodingOggFile(String str, String str2, OnStateCallback onStateCallback) {
        transcodingOggFile(str, str2, new OggConfigure(), onStateCallback);
    }
}
