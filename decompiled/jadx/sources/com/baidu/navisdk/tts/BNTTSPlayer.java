package com.baidu.navisdk.tts;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechError;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.client.SpeechSynthesizerListener;
import com.baidu.tts.client.TtsMode;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class BNTTSPlayer {
    private static final int DEFAULT_SPEED = 5;
    public static final int INIT_STATE_INITING = 1;
    public static final int INIT_STATE_NO = 0;
    public static final int INIT_STATE_OK = 2;
    private static final String K_TTS_DATA_FILE = "bd_etts_ch_speech.dat";
    private static final String K_TTS_TEXT_DATA_FILE = "bd_etts_ch_text_default.dat";
    private static final int MSG_RESET_TTS_FOR_TIMEOUT = 1;
    public static final int PLAYER_STATE_IDLE = 1;
    public static final int PLAYER_STATE_NOT_INIT = 0;
    public static final int PLAYER_STATE_PAUSE = 3;
    public static final int PLAYER_STATE_PLAYING = 2;
    private static final String TAG = "tts";
    private boolean isLogEnable;
    private Context mContext;
    private OnTTSStateChangedListener mOnTTSStateChangedListener;
    private SpeechSynthesizer ttsPlayer;
    private final Object mPlayStateLock = new Object();
    private int mInitState = 0;
    private String mSDCardAPPBasePath = null;
    private String mNormalVoicePath = null;
    private boolean mIsTTSPlaying = false;
    private boolean mIsPausing = false;
    private boolean isTimeOutEnable = false;
    private int mCurrentVolume = 7;
    private final Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.baidu.navisdk.tts.BNTTSPlayer.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (1 == message.what) {
                BNTTSPlayer.this.resetTTSForTimeout();
            }
        }
    };
    private final SpeechSynthesizerListener mSpeechSynthesizerListener = new SpeechSynthesizerListener() { // from class: com.baidu.navisdk.tts.BNTTSPlayer.2
        @Override // com.baidu.tts.client.SpeechSynthesizerListener
        public void onError(String str, SpeechError speechError) {
            BNTTSPlayer.this.loge("BdTTSPlayer", "onError() arg = " + speechError.toString());
            if (BNTTSPlayer.this.mOnTTSStateChangedListener != null) {
                BNTTSPlayer.this.mOnTTSStateChangedListener.onPlayError(speechError.code, speechError.description);
            }
        }

        @Override // com.baidu.tts.client.SpeechSynthesizerListener
        public void onLipDataArrived(String str, byte[] bArr) {
        }

        @Override // com.baidu.tts.client.SpeechSynthesizerListener
        public void onSpeechFinish(String str) {
            BNTTSPlayer.this.loge("BdTTSPlayer", "onPlayFinish() arg = " + str);
            synchronized (BNTTSPlayer.this.mPlayStateLock) {
                try {
                    BNTTSPlayer.this.mIsTTSPlaying = false;
                    if (BNTTSPlayer.this.mHandler.hasMessages(1)) {
                        BNTTSPlayer.this.mHandler.removeMessages(1);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (BNTTSPlayer.this.mOnTTSStateChangedListener != null) {
                BNTTSPlayer.this.mOnTTSStateChangedListener.onPlayEnd(str);
            }
        }

        @Override // com.baidu.tts.client.SpeechSynthesizerListener
        public void onSpeechProgressChanged(String str, int i10) {
        }

        @Override // com.baidu.tts.client.SpeechSynthesizerListener
        public void onSpeechStart(String str) {
            BNTTSPlayer.this.loge("BdTTSPlayer", "onPlayStart() arg = " + str);
            if (BNTTSPlayer.this.mOnTTSStateChangedListener != null) {
                BNTTSPlayer.this.mOnTTSStateChangedListener.onPlayStart();
            }
            synchronized (BNTTSPlayer.this.mPlayStateLock) {
                BNTTSPlayer.this.mIsTTSPlaying = true;
            }
        }

        @Override // com.baidu.tts.client.SpeechSynthesizerListener
        public void onSynthesizeDataArrived(String str, byte[] bArr, int i10, int i11) {
        }

        @Override // com.baidu.tts.client.SpeechSynthesizerListener
        public void onSynthesizeFinish(String str) {
        }

        @Override // com.baidu.tts.client.SpeechSynthesizerListener
        public void onSynthesizeStart(String str) {
        }
    };

    public static final class Holder {
        private static final BNTTSPlayer INSTANCE = new BNTTSPlayer();

        private Holder() {
        }
    }

    private void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    private boolean copyAssetsFile(String str, String str2, String str3) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenAssetRes = openAssetRes(str);
            if (inputStreamOpenAssetRes == null) {
                close(inputStreamOpenAssetRes);
                close(null);
                return false;
            }
            try {
                File file = new File(str2 + File.separator + str3);
                long length = file.length();
                int iAvailable = inputStreamOpenAssetRes.available();
                if (file.exists() && length == iAvailable) {
                    close(inputStreamOpenAssetRes);
                    close(null);
                    return true;
                }
                File file2 = new File(str2);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                File file3 = new File(str2 + WatchConstant.FAT_FS_ROOT + str3);
                loge(TAG, "copyAssetsFile path = " + str2 + WatchConstant.FAT_FS_ROOT + str3);
                if (file3.exists()) {
                    file3.delete();
                    loge(TAG, "copyAssetsFile file exists -> delete");
                }
                fileOutputStream = new FileOutputStream(file3);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i10 = inputStreamOpenAssetRes.read(bArr);
                        if (i10 <= 0) {
                            close(inputStreamOpenAssetRes);
                            close(fileOutputStream);
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i10);
                    }
                } catch (Exception e10) {
                    e = e10;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpenAssetRes;
                    close(inputStream);
                    close(fileOutputStream);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
            inputStream = inputStreamOpenAssetRes;
            try {
                loge(TAG, e.toString());
                close(inputStream);
                close(fileOutputStream);
                return false;
            } catch (Throwable th4) {
                th = th4;
                close(inputStream);
                close(fileOutputStream);
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    private boolean copyRes() throws Throwable {
        if (this.mContext == null) {
            return false;
        }
        boolean zCopyAssetsFile = copyAssetsFile(K_TTS_DATA_FILE, this.mNormalVoicePath, K_TTS_DATA_FILE);
        loge("BdTTSPlayer", "initPlayer() copy, ret=" + zCopyAssetsFile + ", path=" + this.mNormalVoicePath + "/bd_etts_ch_speech.dat");
        boolean zCopyAssetsFile2 = zCopyAssetsFile & copyAssetsFile(K_TTS_TEXT_DATA_FILE, this.mNormalVoicePath, K_TTS_TEXT_DATA_FILE);
        loge("BdTTSPlayer", "initPlayer() copy text, ret=" + zCopyAssetsFile2 + ", path=" + this.mNormalVoicePath + "/bd_etts_ch_text_default.dat");
        return zCopyAssetsFile2;
    }

    public static BNTTSPlayer getInstance() {
        return Holder.INSTANCE;
    }

    private synchronized boolean initPlayerInner(String str, String str2, String str3, ITTSInitListener iTTSInitListener) {
        String str4;
        if (this.mContext != null && (str4 = this.mSDCardAPPBasePath) != null && str4.length() != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                if (this.ttsPlayer == null) {
                    loge("BdTTSPlayer", "initPlayer() start");
                    if (this.isLogEnable) {
                        LoggerProxy.printable(true);
                    }
                    SpeechSynthesizer speechSynthesizer = SpeechSynthesizer.getInstance();
                    this.ttsPlayer = speechSynthesizer;
                    speechSynthesizer.setContext(this.mContext);
                    this.ttsPlayer.setSpeechSynthesizerListener(this.mSpeechSynthesizerListener);
                    this.ttsPlayer.setParam(SpeechSynthesizer.PARAM_SPEED, String.valueOf(5));
                    setCurrentVolume(7);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.mNormalVoicePath);
                    String str5 = File.separator;
                    sb2.append(str5);
                    sb2.append(K_TTS_TEXT_DATA_FILE);
                    String string = sb2.toString();
                    SpeechSynthesizer speechSynthesizer2 = this.ttsPlayer;
                    String str6 = SpeechSynthesizer.PARAM_TTS_TEXT_MODEL_FILE;
                    speechSynthesizer2.setParam(str6, string);
                    SpeechSynthesizer speechSynthesizer3 = this.ttsPlayer;
                    String str7 = SpeechSynthesizer.PARAM_TTS_SPEECH_MODEL_FILE;
                    speechSynthesizer3.setParam(str7, this.mNormalVoicePath + str5 + K_TTS_DATA_FILE);
                    this.ttsPlayer.setParam(SpeechSynthesizer.PARAM_AUTH_SN, str3);
                    this.ttsPlayer.setParam(SpeechSynthesizer.PARAM_PRODUCT_ID, "90014");
                    this.ttsPlayer.setAppId("90014");
                    this.ttsPlayer.setApiKey(str, str2);
                    SpeechSynthesizer speechSynthesizer4 = this.ttsPlayer;
                    TtsMode ttsMode = TtsMode.OFFLINE;
                    speechSynthesizer4.auth(ttsMode);
                    int iInitTts = this.ttsPlayer.initTts(ttsMode);
                    loge(TAG, "initResult:" + iInitTts);
                    if (iInitTts != 0) {
                        if (copyRes()) {
                            this.ttsPlayer.setParam(str7, this.mNormalVoicePath + str5 + K_TTS_DATA_FILE);
                            this.ttsPlayer.setParam(str6, this.mNormalVoicePath + str5 + K_TTS_TEXT_DATA_FILE);
                            iInitTts = this.ttsPlayer.initTts(ttsMode);
                            loge(TAG, "initPlayerInner initTts-initTTSResult = " + iInitTts + ", init ttsPlayer init again");
                        }
                        if (iInitTts != 0) {
                            this.ttsPlayer = null;
                            this.mInitState = 0;
                            if (iTTSInitListener != null) {
                                iTTSInitListener.onFail(iInitTts);
                            }
                            return false;
                        }
                    }
                    this.ttsPlayer.setParam(SpeechSynthesizer.PARAM_OPEN_XML, "1");
                    this.ttsPlayer.setParam(SpeechSynthesizer.PARAM_CUSTOM_SYNTH, "1");
                    loge("BdTTSPlayer", "initPlayer() end, initTime=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "/ms");
                }
                this.mInitState = 2;
                if (iTTSInitListener != null) {
                    iTTSInitListener.onSuccess();
                }
                return 1;
            } catch (Throwable unused) {
                this.ttsPlayer = null;
                this.mInitState = 0;
                if (iTTSInitListener != null) {
                    iTTSInitListener.onFail(100);
                }
                return false;
            }
        }
        this.mInitState = 0;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loge(String str, String str2) {
        if (this.isLogEnable) {
            Log.e(TAG, str + ": " + str2);
        }
    }

    private void makeSureDirs() {
        File file = new File(this.mSDCardAPPBasePath + File.separator + TAG);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(this.mNormalVoicePath);
        if (file2.exists()) {
            return;
        }
        file2.mkdir();
    }

    private int playTTSText(String str, String str2, boolean z10) {
        if (this.ttsPlayer != null && this.mInitState == 2) {
            try {
                if (BNTTSUtils.isCalling(this.mContext)) {
                    loge(TAG, " BdTTSPlayer playTTSText isCalling");
                    return 0;
                }
                if (z10 && getTTSState() == 2) {
                    this.ttsPlayer.stop();
                }
                doSpeak(str, str2);
                return 0;
            } catch (Exception e10) {
                loge("", e10.toString());
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetTTSForTimeout() {
        if (this.ttsPlayer == null || this.mInitState != 2) {
            return;
        }
        loge("BdTTSPlayer", "resetTTSForTimeout() ");
        stopTTS();
    }

    public void doSpeak(String str, String str2) {
        if (this.ttsPlayer == null) {
            return;
        }
        synchronized (this.mPlayStateLock) {
            this.mIsTTSPlaying = true;
        }
        try {
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            SpeechSynthesizer speechSynthesizer = this.ttsPlayer;
            if (zIsEmpty) {
                speechSynthesizer.speak(str);
            } else {
                speechSynthesizer.speak(str, str2);
            }
        } catch (Throwable th2) {
            loge("BdTTSPlayer", "doSpeak Exception:" + th2.getMessage());
            synchronized (this.mPlayStateLock) {
                this.mIsTTSPlaying = false;
            }
        }
    }

    public int getCurrentVolume() {
        return this.mCurrentVolume;
    }

    public int getInitState() {
        return this.mInitState;
    }

    public int getTTSState() {
        int i10;
        if (this.ttsPlayer == null) {
            return 0;
        }
        synchronized (this.mPlayStateLock) {
            try {
                i10 = 1;
                if (this.isTimeOutEnable) {
                    if (!this.mIsTTSPlaying || this.mIsPausing) {
                        if (this.mHandler.hasMessages(1)) {
                            this.mHandler.removeMessages(1);
                        }
                    } else if (!this.mHandler.hasMessages(1)) {
                        this.mHandler.sendEmptyMessageDelayed(1, 20000L);
                    }
                }
                if (this.mIsPausing) {
                    i10 = 3;
                } else if (this.mIsTTSPlaying) {
                    i10 = 2;
                }
                loge("BdTTSPlayer", "TTSState: " + i10 + ", mIsTTSPlaying: " + this.mIsTTSPlaying + ", mIsPausing: " + this.mIsPausing + ", isTimeOutEnable: " + this.isTimeOutEnable);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    public void initPlayer(Context context, String str, String str2, String str3, ITTSInitListener iTTSInitListener) {
        if (context == null || this.mInitState != 0) {
            return;
        }
        this.mInitState = 1;
        try {
            System.loadLibrary("bd_tts_log");
            System.loadLibrary("BDSpeechDecoder_V1");
            System.loadLibrary("bd_etts");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.mContext = context.getApplicationContext();
        this.mSDCardAPPBasePath = context.getExternalFilesDir(null).getPath() + File.separator + TAG;
        this.mNormalVoicePath = context.getDir(TAG, 0).getPath();
        makeSureDirs();
        if (copyRes()) {
            initPlayerInner(str, str2, str3, iTTSInitListener);
        } else {
            this.mInitState = 0;
        }
    }

    public InputStream openAssetRes(String str) {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        try {
            return context.getAssets().open(str);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int pauseTTS() {
        loge("BdTTSPlayer", "pauseTTS");
        if (this.ttsPlayer == null) {
            return -1;
        }
        synchronized (this.mPlayStateLock) {
            this.mIsPausing = true;
        }
        return this.ttsPlayer.pause();
    }

    public int resumeTTS() {
        loge("BdTTSPlayer", "resumeTTS");
        if (this.ttsPlayer == null) {
            return -1;
        }
        synchronized (this.mPlayStateLock) {
            this.mIsPausing = false;
        }
        return this.ttsPlayer.resume();
    }

    public void setCurrentVolume(int i10) {
        this.mCurrentVolume = i10;
        SpeechSynthesizer speechSynthesizer = this.ttsPlayer;
        if (speechSynthesizer != null) {
            speechSynthesizer.setParam(SpeechSynthesizer.PARAM_VOLUME, String.valueOf(i10));
        }
    }

    public void setEnableTimeOut(boolean z10) {
        this.isTimeOutEnable = z10;
        if (z10 || !this.mHandler.hasMessages(1)) {
            return;
        }
        this.mHandler.removeMessages(1);
    }

    public void setOnTTSStateChangedListener(OnTTSStateChangedListener onTTSStateChangedListener) {
        this.mOnTTSStateChangedListener = onTTSStateChangedListener;
    }

    public void setTTSLogEnable(boolean z10) {
        this.isLogEnable = z10;
    }

    public void stopTTS() {
        loge("BdTTSPlayer", "stopTTS");
        try {
            if (this.ttsPlayer != null) {
                synchronized (this.mPlayStateLock) {
                    this.mIsTTSPlaying = false;
                    this.mIsPausing = false;
                }
                Context context = this.mContext;
                if (context != null) {
                    BNTTSUtils.releaseAudioFocus(context);
                }
                this.ttsPlayer.stop();
            }
        } catch (Throwable unused) {
        }
    }

    private int playTTSText(String str, boolean z10) {
        return playTTSText(str, null, z10);
    }
}
