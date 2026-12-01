package com.iflytek.sparkchain.media.player;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.auth.FeatureCodes;
import com.iflytek.sparkchain.core.media.player.PcmPlayer;
import com.iflytek.sparkchain.media.record.C10796a;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.iflytek.sparkchain.utils.FuncAdapter;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.iflytek.sparkchain.utils.log.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.iflytek.sparkchain.media.player.b */
/* JADX INFO: loaded from: classes4.dex */
public class C10791b {
    public static final int BUFFERING = 1;
    public static final int INIT = 0;
    private static final int MIN_SLEEP = 5;
    private static final int MSG_ERROR = 0;
    private static final int MSG_PAUSE = 1;
    private static final int MSG_PERCENT = 3;
    private static final int MSG_RESUME = 2;
    private static final int MSG_STOPED = 4;
    public static final int PAUSED = 3;
    public static final int PLAYING = 2;
    public static final int STOPED = 4;
    private static final String TAG = "PcmPlayer";
    private final int BYTES_OF_PER_SAMPLE;
    private final int FADE_PERIOD;
    private final int FADE_TIME;
    private final float MAX_VOL;
    private final float MIN_VOL;
    private final float PER;
    AudioManager.OnAudioFocusChangeListener afChangeListener;
    private AtomicBoolean isExist;
    private InterfaceC10792c listener;
    private boolean mAudioFocus;
    private Object mAudioLock;
    private AudioTrack mAudioTrack;
    private C10796a mBuffer;
    private int mBufferSize;
    private boolean mBufferingFadingEnable;
    private boolean mChangeListenerFlag;
    private Context mContext;
    private int mCurEndPos;
    private float mCurFadingPeriod;
    private float mCurVol;
    Condition mEndCondition;
    ReentrantLock mEndLock;
    private boolean mFading;
    private boolean mFadingEnable;
    private int mFadingSize;
    private int mPerPlaySize;
    private volatile int mPlaytate;
    private boolean mRequestFocus;
    private int mStreamType;
    private Object mSyncObj;
    private float mTargetVol;
    private d mThread;
    private Handler mUihandler;

    /* JADX INFO: renamed from: com.iflytek.sparkchain.media.player.b$a */
    public class a implements AudioManager.OnAudioFocusChangeListener {
        public a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
            if (i10 == -2 || i10 == -3 || i10 == -1) {
                LogUtil.m61787d(C10791b.TAG, "pause start");
                if (C10791b.this.pause()) {
                    LogUtil.m61787d(C10791b.TAG, "pause success");
                    C10791b.this.mChangeListenerFlag = true;
                    C10791b.this.onPause();
                    return;
                }
                return;
            }
            if (i10 == 1) {
                LogUtil.m61787d(C10791b.TAG, "resume start");
                if (C10791b.this.mChangeListenerFlag) {
                    C10791b.this.mChangeListenerFlag = false;
                    if (C10791b.this.resume()) {
                        LogUtil.m61787d(C10791b.TAG, "resume success");
                        C10791b.this.onResume();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.media.player.b$b */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                C10791b.this.onError((SpeechError) message.obj);
                return;
            }
            if (i10 == 1) {
                C10791b.this.onPause();
                return;
            }
            if (i10 == 2) {
                C10791b.this.onResume();
            } else if (i10 == 3) {
                C10791b.this.onPercent(message.arg1, message.arg2);
            } else {
                if (i10 != 4) {
                    return;
                }
                C10791b.this.onStop();
            }
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.media.player.b$c */
    public class c implements InterfaceC10792c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PcmPlayer.PcmPlayerListener f64180a;

        public c(PcmPlayer.PcmPlayerListener pcmPlayerListener) {
            this.f64180a = pcmPlayerListener;
        }

        @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
        public void onError(SpeechError speechError) {
            this.f64180a.onError((com.iflytek.sparkchain.core.media.speech.SpeechError) speechError);
        }

        @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
        public void onPause() {
            this.f64180a.onPaused();
        }

        @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
        public void onPercent(int i10, int i11, int i12) {
            this.f64180a.onPercent(i10, i11, i12);
        }

        @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
        public void onResume() {
            this.f64180a.onResume();
        }

        @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
        public void onStop() {
            this.f64180a.onStoped();
        }
    }

    public C10791b(Context context, int i10, boolean z10, boolean z11, boolean z12) {
        this.mAudioTrack = null;
        this.mBuffer = null;
        this.mContext = null;
        this.mThread = null;
        this.listener = null;
        this.mPlaytate = 0;
        this.mAudioFocus = true;
        this.mStreamType = 3;
        this.mRequestFocus = false;
        this.mChangeListenerFlag = false;
        this.mAudioLock = new Object();
        this.mSyncObj = this;
        this.BYTES_OF_PER_SAMPLE = 2;
        this.FADE_TIME = 500;
        this.FADE_PERIOD = 50;
        this.mPerPlaySize = FeatureCodes.ADVANCE_BEAUTY;
        this.MAX_VOL = 1.0f;
        this.MIN_VOL = LlmConfig.TEMPERATURE_MIN;
        this.PER = 0.1f;
        this.mFadingSize = 16000;
        this.mCurVol = LlmConfig.TEMPERATURE_MIN;
        this.mTargetVol = 1.0f;
        this.mCurFadingPeriod = 0.1f;
        this.mFading = false;
        this.isExist = new AtomicBoolean(true);
        this.mBufferingFadingEnable = false;
        this.mFadingEnable = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mEndLock = reentrantLock;
        this.mEndCondition = reentrantLock.newCondition();
        this.afChangeListener = new a();
        this.mCurEndPos = 0;
        this.mUihandler = new b(Looper.getMainLooper());
        this.mContext = context;
        this.mStreamType = i10;
        this.mRequestFocus = z10;
        this.mFadingEnable = z11;
        this.mBufferingFadingEnable = z12;
    }

    private void createAudio() throws Exception {
        LogUtil.m61787d(TAG, "createAudio start");
        int rate = this.mBuffer.getRate();
        this.mBufferSize = AudioTrack.getMinBufferSize(rate, 2, 2);
        int i10 = rate / 1000;
        this.mPerPlaySize = i10 * 100;
        this.mFadingSize = i10 * 1000;
        if (this.mAudioTrack != null) {
            release();
        }
        LogUtil.m61787d(TAG, "createAudio || mStreamType = " + this.mStreamType + ", buffer size: " + this.mBufferSize);
        this.mAudioTrack = new AudioTrack(this.mStreamType, rate, 2, 2, this.mBufferSize * 2, 1);
        this.mBuffer.setAudioTrackBuffSize(this.mBufferSize * 2);
        int i11 = this.mBufferSize;
        if (i11 == -2 || i11 == -1) {
            throw new Exception();
        }
        LogUtil.m61787d(TAG, "createAudio end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(SpeechError speechError) {
        InterfaceC10792c interfaceC10792c = this.listener;
        if (interfaceC10792c != null) {
            interfaceC10792c.onError(speechError);
            this.listener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPause() {
        InterfaceC10792c interfaceC10792c = this.listener;
        if (interfaceC10792c != null) {
            interfaceC10792c.onPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPercent(int i10, int i11) {
        if (this.listener == null || this.mPlaytate == 4) {
            return;
        }
        this.listener.onPercent(i10, i11, this.mCurEndPos);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onResume() {
        InterfaceC10792c interfaceC10792c = this.listener;
        if (interfaceC10792c != null) {
            interfaceC10792c.onResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStop() {
        InterfaceC10792c interfaceC10792c = this.listener;
        if (interfaceC10792c != null) {
            interfaceC10792c.onStop();
            this.listener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepAudioPlayer() throws Exception {
        d dVar = this.mThread;
        if (this.mAudioTrack == null || !(dVar == null || dVar.m61763a() == this.mStreamType)) {
            LogUtil.m61787d(TAG, "prepAudioPlayer || audiotrack is null or stream type is change.");
            createAudio();
            if (dVar != null) {
                dVar.m61764a(this.mStreamType);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setState(int i10, int i11) {
        boolean z10;
        synchronized (this.mSyncObj) {
            try {
                if (i10 == this.mPlaytate) {
                    this.mPlaytate = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public void fading() {
        if (!this.mFadingEnable) {
            this.mFading = false;
            return;
        }
        synchronized (this.mSyncObj) {
            try {
                if (Math.abs(this.mTargetVol - this.mCurVol) < 0.1f) {
                    this.mCurVol = this.mTargetVol;
                    this.mFading = false;
                    LogUtil.m61786d("fading finish");
                } else {
                    this.mCurVol += this.mCurFadingPeriod;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AudioTrack audioTrack = this.mAudioTrack;
        float f10 = this.mCurVol;
        audioTrack.setStereoVolume(f10, f10);
    }

    public int getState() {
        return this.mPlaytate;
    }

    public boolean pause() {
        if (this.mPlaytate == 4 || this.mPlaytate == 3) {
            return false;
        }
        LogUtil.m61786d("pause start fade out");
        startFadeOut();
        this.mPlaytate = 3;
        return true;
    }

    public boolean play(C10796a c10796a) {
        boolean z10;
        LogUtil.m61787d(TAG, "play mPlaytate= " + this.mPlaytate + ",mAudioFocus= " + this.mAudioFocus);
        synchronized (this.mSyncObj) {
            try {
                z10 = false;
                if (this.mPlaytate == 4 || this.mPlaytate == 0 || this.mPlaytate == 3 || this.mThread == null) {
                    if (this.mThread == null) {
                        this.mThread = new d(this, null);
                        this.mPlaytate = 0;
                    }
                    this.mBuffer = c10796a;
                    this.isExist.set(false);
                    this.mThread.start();
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public boolean rePlay(C10796a c10796a) {
        setState(0);
        return play(c10796a);
    }

    public boolean reSetStatus() {
        setState(0);
        return true;
    }

    public void release() {
        synchronized (this.mAudioLock) {
            try {
                AudioTrack audioTrack = this.mAudioTrack;
                if (audioTrack != null) {
                    if (audioTrack.getPlayState() == 3) {
                        this.mAudioTrack.stop();
                    }
                    this.mAudioTrack.release();
                    this.mAudioTrack = null;
                }
                LogUtil.m61787d(TAG, "mAudioTrack released");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean resume() {
        boolean state = setState(3, 2);
        FuncAdapter.Lock(this.mContext, Boolean.valueOf(this.mRequestFocus), this.afChangeListener);
        if (state) {
            LogUtil.m61786d("resume start fade in");
            Message.obtain(this.mUihandler, 2).sendToTarget();
            startFadeIn();
        }
        return state;
    }

    public void setAudioFocus(boolean z10) {
        LogUtil.m61787d(TAG, "setAudioFocus " + z10);
        this.mAudioFocus = z10;
    }

    public void setListener(PcmPlayer.PcmPlayerListener pcmPlayerListener) {
        setListener(new c(pcmPlayerListener));
    }

    public void setSilence() {
        LogUtil.m61786d("fading set silence");
        synchronized (this.mSyncObj) {
            try {
                if (Math.abs(LlmConfig.TEMPERATURE_MIN - this.mTargetVol) < 0.1f) {
                    this.mCurVol = LlmConfig.TEMPERATURE_MIN;
                    this.mFading = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AudioTrack audioTrack = this.mAudioTrack;
        float f10 = this.mCurVol;
        audioTrack.setStereoVolume(f10, f10);
    }

    public void setStreamType(int i10) {
        LogUtil.m61787d(TAG, "setmStreamType || streamType = " + i10);
        this.mStreamType = i10;
    }

    public void startFadeIn() {
        if (this.mFadingEnable) {
            synchronized (this.mSyncObj) {
                LogUtil.m61786d("start fade in");
                this.mFading = true;
                this.mTargetVol = 1.0f;
                this.mCurFadingPeriod = 0.1f;
            }
        }
    }

    public void startFadeOut() {
        if (this.mFadingEnable) {
            synchronized (this.mSyncObj) {
                LogUtil.m61786d("start fade out");
                this.mFading = true;
                this.mTargetVol = LlmConfig.TEMPERATURE_MIN;
                this.mCurFadingPeriod = -0.1f;
            }
        }
    }

    public boolean stop() {
        if (4 != this.mPlaytate) {
            LogUtil.m61786d("stop start fade out");
            startFadeOut();
        }
        synchronized (this.mSyncObj) {
            this.mPlaytate = 4;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.media.player.b$d */
    public class d extends Thread {

        /* JADX INFO: renamed from: a */
        private int f64182a;

        /* JADX INFO: renamed from: com.iflytek.sparkchain.media.player.b$d$a */
        public class a implements AudioTrack.OnPlaybackPositionUpdateListener {
            public a() {
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onMarkerReached(AudioTrack audioTrack) {
                LogUtil.m61792i("PcmPlayer onMarkerReached");
                C10791b.this.mEndLock.lock();
                try {
                    C10791b.this.mEndCondition.signalAll();
                } catch (Exception unused) {
                } finally {
                    C10791b.this.mEndLock.unlock();
                }
            }

            @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
            public void onPeriodicNotification(AudioTrack audioTrack) {
            }
        }

        private d() {
            this.f64182a = C10791b.this.mStreamType;
        }

        /* JADX INFO: renamed from: a */
        public int m61763a() {
            return this.f64182a;
        }

        /* JADX WARN: Code duplicated, block: B:144:0x0387  */
        /* JADX WARN: Undo finally extract visitor
        java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
        	at jadx.core.utils.Pair.hashCode(Pair.java:35)
        	at java.base/java.util.HashMap.hash(HashMap.java:338)
        	at java.base/java.util.HashMap.getNode(HashMap.java:568)
        	at java.base/java.util.HashMap.containsKey(HashMap.java:594)
        	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
         */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    LogUtil.m61787d(C10791b.TAG, "start player");
                    LogUtil.m61787d(C10791b.TAG, "mAudioFocus= " + C10791b.this.mAudioFocus);
                    boolean z10 = C10791b.this.mAudioFocus;
                    C10791b c10791b = C10791b.this;
                    if (z10) {
                        FuncAdapter.Lock(c10791b.mContext, Boolean.valueOf(C10791b.this.mRequestFocus), C10791b.this.afChangeListener);
                    } else {
                        FuncAdapter.Lock(c10791b.mContext, Boolean.valueOf(C10791b.this.mRequestFocus), null);
                    }
                    C10791b.this.mBuffer.beginRead();
                    synchronized (C10791b.this.mSyncObj) {
                        try {
                            if (C10791b.this.mPlaytate != 4 && C10791b.this.mPlaytate != 3) {
                                C10791b.this.mPlaytate = 2;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    C10791b.this.startFadeIn();
                    while (!C10791b.this.isExist.get()) {
                        C10791b.this.prepAudioPlayer();
                        if (C10791b.this.mPlaytate == 2 || C10791b.this.mPlaytate == 1 || C10791b.this.mFading) {
                            boolean zPlayAble = C10791b.this.mBuffer.playAble();
                            C10791b c10791b2 = C10791b.this;
                            if (zPlayAble) {
                                if (c10791b2.setState(1, 2)) {
                                    Message.obtain(C10791b.this.mUihandler, 2).sendToTarget();
                                    LogUtil.m61786d("BUFFERING to PLAYING  fading ");
                                    C10791b.this.startFadeIn();
                                }
                                int playPercent = C10791b.this.mBuffer.getPlayPercent();
                                C10796a.a palyAudioInfo = C10791b.this.mBuffer.getPalyAudioInfo();
                                if (palyAudioInfo != null) {
                                    C10791b.this.mCurEndPos = palyAudioInfo.f64185a;
                                    Message.obtain(C10791b.this.mUihandler, 3, playPercent, palyAudioInfo.f64188d).sendToTarget();
                                }
                                if (C10791b.this.mAudioTrack.getPlayState() != 3) {
                                    C10791b.this.mAudioTrack.play();
                                }
                                if (C10791b.this.mBufferingFadingEnable) {
                                    if (!C10791b.this.mBuffer.isBufferingFinished() && !C10791b.this.mBuffer.hasMoreBuffer(C10791b.this.mFadingSize) && Math.abs(C10791b.this.mTargetVol - LlmConfig.TEMPERATURE_MIN) >= 0.1f) {
                                        LogUtil.m61786d("no more size  fading ");
                                        C10791b.this.startFadeOut();
                                    } else if (2 == C10791b.this.mPlaytate && ((C10791b.this.mBuffer.isBufferingFinished() || C10791b.this.mBuffer.hasMoreBuffer(C10791b.this.mFadingSize)) && Math.abs(C10791b.this.mTargetVol - 1.0f) >= 0.1f)) {
                                        LogUtil.m61786d("has buffer  fading ");
                                        C10791b.this.startFadeIn();
                                    }
                                }
                                if (C10791b.this.mFading) {
                                    C10791b.this.fading();
                                }
                                C10791b.this.mBuffer.writeTrack(C10791b.this.mAudioTrack, C10791b.this.mPerPlaySize);
                            } else {
                                if (c10791b2.mBuffer.isOver()) {
                                    LogUtil.m61786d("play stoped");
                                    int playbackHeadPosition = C10791b.this.mAudioTrack.getPlaybackHeadPosition();
                                    int totalSize = (int) (C10791b.this.mBuffer.getTotalSize() / 2);
                                    if (totalSize > playbackHeadPosition && C10791b.this.mEndLock.tryLock()) {
                                        C10791b.this.mAudioTrack.setNotificationMarkerPosition(totalSize);
                                        LogUtil.m61792i("PcmPlayer setNotificationMarkerPosition");
                                        C10791b.this.mAudioTrack.setPlaybackPositionUpdateListener(new a());
                                        try {
                                            try {
                                                C10791b.this.mEndCondition.await(1000L, TimeUnit.MILLISECONDS);
                                            } catch (InterruptedException e10) {
                                                LogUtil.m61792i("pcmplayer interrupted");
                                                e10.printStackTrace();
                                            }
                                            C10791b.this.mEndLock.unlock();
                                        } catch (Throwable th3) {
                                            C10791b.this.mEndLock.unlock();
                                            throw th3;
                                        }
                                    }
                                    synchronized (C10791b.this.mSyncObj) {
                                        try {
                                            LogUtil.m61792i("pcmplayer isover stop:" + C10791b.this.mPlaytate);
                                            if (C10791b.this.mPlaytate != 4) {
                                                C10791b.this.mPlaytate = 4;
                                                Message.obtain(C10791b.this.mUihandler, 4).sendToTarget();
                                            }
                                            C10791b.this.mFading = false;
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                    break;
                                }
                                boolean z11 = C10791b.this.mFading;
                                C10791b c10791b3 = C10791b.this;
                                if (z11) {
                                    c10791b3.mFading = false;
                                } else {
                                    if (c10791b3.setState(2, 1)) {
                                        LogUtil.m61786d("play onpaused!");
                                        Message.obtain(C10791b.this.mUihandler, 1).sendToTarget();
                                    }
                                    Thread.sleep(5L);
                                }
                            }
                        } else {
                            int i10 = C10791b.this.mPlaytate;
                            C10791b c10791b4 = C10791b.this;
                            if (i10 == 3) {
                                if (2 != c10791b4.mAudioTrack.getPlayState()) {
                                    C10791b.this.mAudioTrack.pause();
                                    LogUtil.m61786d("pause done");
                                    Message.obtain(C10791b.this.mUihandler, 1).sendToTarget();
                                    if (C10791b.this.mFading) {
                                        C10791b.this.setSilence();
                                    }
                                }
                                Thread.sleep(5L);
                            } else if (4 == c10791b4.mPlaytate) {
                                C10791b.this.setSilence();
                                break;
                            }
                        }
                        C10791b.this.mThread = null;
                        LogUtil.m61787d(C10791b.TAG, "player stopped");
                    }
                    if (C10791b.this.mAudioTrack != null) {
                        C10791b.this.mAudioTrack.stop();
                    }
                    synchronized (C10791b.this.mSyncObj) {
                        try {
                            C10791b.this.mPlaytate = 4;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    if (C10791b.this.mAudioTrack != null) {
                        C10791b.this.mAudioTrack.release();
                        C10791b.this.mAudioTrack = null;
                    }
                    if (C10791b.this.mAudioFocus) {
                        FuncAdapter.UnLock(C10791b.this.mContext, Boolean.valueOf(C10791b.this.mRequestFocus), C10791b.this.afChangeListener);
                    } else {
                        FuncAdapter.UnLock(C10791b.this.mContext, Boolean.valueOf(C10791b.this.mRequestFocus), null);
                    }
                } catch (Throwable th6) {
                    synchronized (C10791b.this.mSyncObj) {
                        try {
                            C10791b.this.mPlaytate = 4;
                            if (C10791b.this.mAudioTrack != null) {
                                C10791b.this.mAudioTrack.release();
                                C10791b.this.mAudioTrack = null;
                            }
                            boolean z12 = C10791b.this.mAudioFocus;
                            C10791b c10791b5 = C10791b.this;
                            if (z12) {
                                FuncAdapter.UnLock(c10791b5.mContext, Boolean.valueOf(C10791b.this.mRequestFocus), C10791b.this.afChangeListener);
                            } else {
                                FuncAdapter.UnLock(c10791b5.mContext, Boolean.valueOf(C10791b.this.mRequestFocus), null);
                            }
                            C10791b.this.mThread = null;
                            LogUtil.m61787d(C10791b.TAG, "player stopped");
                            throw th6;
                        } catch (Throwable th7) {
                            throw th7;
                        }
                    }
                }
            } catch (Exception e11) {
                LogUtil.m61789e(e11);
                Message.obtain(C10791b.this.mUihandler, 0, new SpeechError(ErrorCode.ERROR_PLAY_MEDIA)).sendToTarget();
                synchronized (C10791b.this.mSyncObj) {
                    try {
                        C10791b.this.mPlaytate = 4;
                        if (C10791b.this.mAudioTrack != null) {
                            C10791b.this.mAudioTrack.release();
                            C10791b.this.mAudioTrack = null;
                        }
                        if (C10791b.this.mAudioFocus) {
                            FuncAdapter.UnLock(C10791b.this.mContext, Boolean.valueOf(C10791b.this.mRequestFocus), C10791b.this.afChangeListener);
                        }
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            }
            C10791b.this.mThread = null;
            LogUtil.m61787d(C10791b.TAG, "player stopped");
        }

        /* JADX INFO: renamed from: a */
        public void m61764a(int i10) {
            this.f64182a = i10;
        }

        public /* synthetic */ d(C10791b c10791b, a aVar) {
            this();
        }
    }

    public void setListener(InterfaceC10792c interfaceC10792c) {
        this.listener = interfaceC10792c;
    }

    public void setState(int i10) {
        this.mPlaytate = i10;
    }

    public C10791b(Context context) {
        this.mAudioTrack = null;
        this.mBuffer = null;
        this.mContext = null;
        this.mThread = null;
        this.listener = null;
        this.mPlaytate = 0;
        this.mAudioFocus = true;
        this.mStreamType = 3;
        this.mRequestFocus = false;
        this.mChangeListenerFlag = false;
        this.mAudioLock = new Object();
        this.mSyncObj = this;
        this.BYTES_OF_PER_SAMPLE = 2;
        this.FADE_TIME = 500;
        this.FADE_PERIOD = 50;
        this.mPerPlaySize = FeatureCodes.ADVANCE_BEAUTY;
        this.MAX_VOL = 1.0f;
        this.MIN_VOL = LlmConfig.TEMPERATURE_MIN;
        this.PER = 0.1f;
        this.mFadingSize = 16000;
        this.mCurVol = LlmConfig.TEMPERATURE_MIN;
        this.mTargetVol = 1.0f;
        this.mCurFadingPeriod = 0.1f;
        this.mFading = false;
        this.isExist = new AtomicBoolean(true);
        this.mBufferingFadingEnable = false;
        this.mFadingEnable = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mEndLock = reentrantLock;
        this.mEndCondition = reentrantLock.newCondition();
        this.afChangeListener = new a();
        this.mCurEndPos = 0;
        this.mUihandler = new b(Looper.getMainLooper());
        this.mContext = context;
    }
}
