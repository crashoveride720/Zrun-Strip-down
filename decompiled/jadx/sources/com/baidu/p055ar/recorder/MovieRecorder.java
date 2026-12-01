package com.baidu.p055ar.recorder;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.baidu.p055ar.C3191hp;
import com.baidu.p055ar.C3192hq;
import com.baidu.p055ar.C3193hr;
import com.baidu.p055ar.C3197hv;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.InterfaceC3190ho;
import com.baidu.p055ar.InterfaceC3196hu;
import com.baidu.p055ar.InterfaceC3198hw;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.record.EncoderParams;
import com.baidu.p055ar.record.MovieRecorderCallback;
import com.baidu.platform.comapi.map.NodeType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class MovieRecorder implements InterfaceC3190ho {
    public static final int ERROR_CODE_ON_START = 4001;
    public static final int ERROR_CODE_ON_STOP = 4002;
    private static final String TAG = "MovieRecorder";

    /* JADX INFO: renamed from: wK */
    private static volatile int f16026wK = 0;

    /* JADX INFO: renamed from: wU */
    private static volatile boolean f16027wU = false;

    /* JADX INFO: renamed from: xb */
    private static volatile MovieRecorder f16028xb;
    private Context mContext;

    /* JADX INFO: renamed from: wB */
    private EncoderParams f16029wB;

    /* JADX INFO: renamed from: wC */
    private MovieRecorderCallback f16030wC;

    /* JADX INFO: renamed from: wN */
    private HandlerThread f16033wN;

    /* JADX INFO: renamed from: wQ */
    private HandlerC3464a f16036wQ;

    /* JADX INFO: renamed from: wR */
    private C3191hp f16037wR;

    /* JADX INFO: renamed from: wS */
    private C3197hv f16038wS;

    /* JADX INFO: renamed from: wT */
    private InterfaceC3198hw f16039wT;

    /* JADX INFO: renamed from: wV */
    private C3192hq f16040wV;

    /* JADX INFO: renamed from: wW */
    private InterfaceC3196hu f16041wW;

    /* JADX INFO: renamed from: wY */
    private C3193hr f16043wY;

    /* JADX INFO: renamed from: wZ */
    private InterfaceC3196hu f16044wZ;

    /* JADX INFO: renamed from: wL */
    private int f16031wL = 0;

    /* JADX INFO: renamed from: wM */
    private boolean f16032wM = false;

    /* JADX INFO: renamed from: wO */
    private volatile boolean f16034wO = false;

    /* JADX INFO: renamed from: wP */
    private boolean f16035wP = false;

    /* JADX INFO: renamed from: wX */
    private volatile boolean f16042wX = false;

    /* JADX INFO: renamed from: xa */
    private volatile boolean f16045xa = false;

    /* JADX INFO: renamed from: com.baidu.ar.recorder.MovieRecorder$a */
    public class HandlerC3464a extends Handler {
        public HandlerC3464a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case NodeType.E_PARTICLE /* 7000 */:
                    if (MovieRecorder.this.f16030wC != null) {
                        MovieRecorder.this.f16030wC.onRecorderInit((Surface) message.obj);
                    }
                    break;
                case ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE /* 7001 */:
                    if (MovieRecorder.this.f16030wC != null) {
                        MovieRecorder.this.f16030wC.onRecorderStart(((Boolean) message.obj).booleanValue());
                    }
                    MovieRecorder.this.f16034wO = false;
                    break;
                case 7002:
                    if (MovieRecorder.this.f16030wC != null) {
                        MovieRecorder.this.f16030wC.onRecorderProcess(((Integer) message.obj).intValue());
                    }
                    break;
                case 7003:
                    if (MovieRecorder.this.f16030wC != null) {
                        MovieRecorder.this.f16030wC.onRecorderComplete(((Boolean) message.obj).booleanValue(), MovieRecorder.this.f16029wB != null ? MovieRecorder.this.f16029wB.getOutputFile() : null);
                    }
                    break;
                case 7004:
                    if (MovieRecorder.this.f16030wC != null) {
                        MovieRecorder.this.f16030wC.onRecorderError(((Integer) message.obj).intValue());
                    }
                    break;
                case 7005:
                    MovieRecorder.this.m15113fk();
                    break;
                case 7006:
                    MovieRecorder.this.f16034wO = false;
                    MovieRecorder.this.stopRecorder();
                    break;
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: G */
    private static void m15089G(boolean z10) {
        f16027wU = z10;
    }

    /* JADX INFO: renamed from: K */
    private static void m15091K(int i10) {
        f16026wK = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m15098a(int i10, boolean z10) {
        String str = TAG;
        C3264kf.m14466u(str, "checkMovieRecordStartState condition = " + i10 + " && state = " + z10);
        m15103b(i10, z10);
        StringBuilder sb2 = new StringBuilder("checkMovieRecordStartState sMovieRecordState = ");
        sb2.append(f16026wK);
        C3264kf.m14466u(str, sb2.toString());
        if (m15121fs()) {
            boolean zM15122ft = m15122ft();
            HandlerC3464a handlerC3464a = this.f16036wQ;
            handlerC3464a.sendMessage(handlerC3464a.obtainMessage(ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE, Boolean.valueOf(zM15122ft)));
        }
    }

    /* JADX INFO: renamed from: b */
    private void m15103b(int i10, boolean z10) {
        if (z10) {
            f16026wK = i10 | f16026wK;
        }
        this.f16031wL++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public synchronized void m15107c(int i10, boolean z10) {
        String str = TAG;
        C3264kf.m14466u(str, "checkMovieRecordStopState condition = " + i10 + " && state = " + z10);
        m15110d(i10, z10);
        StringBuilder sb2 = new StringBuilder("checkMovieRecordStopState sMovieRecordState = ");
        sb2.append(f16026wK);
        C3264kf.m14466u(str, sb2.toString());
        if (m15123fu() && this.f16036wQ != null) {
            boolean zM15124fv = m15124fv();
            HandlerC3464a handlerC3464a = this.f16036wQ;
            handlerC3464a.sendMessage(handlerC3464a.obtainMessage(7003, Boolean.valueOf(zM15124fv)));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m15110d(int i10, boolean z10) {
        if (z10) {
            f16026wK = i10 ^ f16026wK;
        }
        this.f16031wL--;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fk */
    public void m15113fk() {
        m15115fm();
        m15116fn();
        if (m15117fo()) {
            m15118fp();
            m15119fq();
        } else if (this.f16035wP) {
            m15114fl();
        } else {
            m15120fr();
        }
    }

    /* JADX INFO: renamed from: fl */
    private void m15114fl() {
        HandlerC3464a handlerC3464a = this.f16036wQ;
        if (handlerC3464a != null) {
            handlerC3464a.sendMessageDelayed(handlerC3464a.obtainMessage(ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE, Boolean.FALSE), 500L);
        }
    }

    /* JADX INFO: renamed from: fm */
    private void m15115fm() {
        this.f16038wS = new C3197hv();
        if (this.f16029wB.isAudioIncluded()) {
            this.f16040wV = new C3192hq();
        } else {
            f16027wU = true;
        }
        this.f16043wY = new C3193hr();
        this.f16031wL = 0;
        if (!this.f16032wM && this.f16033wN == null) {
            HandlerThread handlerThread = new HandlerThread(TAG);
            this.f16033wN = handlerThread;
            handlerThread.start();
        }
        HandlerC3464a handlerC3464a = this.f16036wQ;
        if (handlerC3464a == null) {
            this.f16036wQ = this.f16033wN != null ? new HandlerC3464a(this.f16033wN.getLooper()) : new HandlerC3464a(this.mContext.getMainLooper());
        } else {
            handlerC3464a.removeCallbacksAndMessages(null);
        }
        this.f16037wR = new C3191hp(this.f16029wB.getOutputTotalMs());
    }

    /* JADX INFO: renamed from: fn */
    private void m15116fn() {
        this.f16044wZ = new InterfaceC3196hu() { // from class: com.baidu.ar.recorder.MovieRecorder.1
            @Override // com.baidu.p055ar.InterfaceC3196hu
            /* JADX INFO: renamed from: I */
            public void mo14065I(boolean z10) {
                MovieRecorder.this.f16045xa = z10;
                MovieRecorder.this.m15098a(2, z10);
            }

            @Override // com.baidu.p055ar.InterfaceC3196hu
            /* JADX INFO: renamed from: J */
            public void mo14066J(boolean z10) {
            }

            @Override // com.baidu.p055ar.InterfaceC3196hu
            /* JADX INFO: renamed from: K */
            public void mo14067K(boolean z10) {
                if (MovieRecorder.this.f16043wY != null) {
                    MovieRecorder.this.f16043wY.m14053fx();
                    MovieRecorder.this.f16043wY = null;
                }
                MovieRecorder.this.f16044wZ = null;
                MovieRecorder.this.m15107c(2, z10);
            }

            @Override // com.baidu.p055ar.InterfaceC3196hu
            /* JADX INFO: renamed from: a */
            public void mo14068a(boolean z10, Object obj) {
                if (z10) {
                    if (MovieRecorder.this.f16036wQ != null) {
                        MovieRecorder.this.f16036wQ.sendMessage(MovieRecorder.this.f16036wQ.obtainMessage(NodeType.E_PARTICLE, obj));
                    }
                    if (MovieRecorder.this.f16043wY != null) {
                        MovieRecorder.this.f16043wY.startRecording();
                    }
                }
            }
        };
        this.f16041wW = new InterfaceC3196hu() { // from class: com.baidu.ar.recorder.MovieRecorder.2
            @Override // com.baidu.p055ar.InterfaceC3196hu
            /* JADX INFO: renamed from: I */
            public void mo14065I(boolean z10) {
                MovieRecorder.this.f16042wX = z10;
                MovieRecorder.this.m15098a(4, z10);
            }

            @Override // com.baidu.p055ar.InterfaceC3196hu
            /* JADX INFO: renamed from: J */
            public void mo14066J(boolean z10) {
                boolean unused = MovieRecorder.f16027wU = z10;
            }

            @Override // com.baidu.p055ar.InterfaceC3196hu
            /* JADX INFO: renamed from: K */
            public void mo14067K(boolean z10) {
                MovieRecorder.this.f16040wV.m14038fx();
                MovieRecorder.this.f16040wV = null;
                MovieRecorder.this.f16041wW = null;
                MovieRecorder.this.m15107c(4, z10);
            }

            @Override // com.baidu.p055ar.InterfaceC3196hu
            /* JADX INFO: renamed from: a */
            public void mo14068a(boolean z10, Object obj) {
                if (z10) {
                    MovieRecorder.this.f16040wV.startRecording();
                }
            }
        };
        this.f16039wT = new InterfaceC3198hw() { // from class: com.baidu.ar.recorder.MovieRecorder.3
            @Override // com.baidu.p055ar.InterfaceC3198hw
            /* JADX INFO: renamed from: L */
            public void mo14076L(boolean z10) {
                MovieRecorder.this.m15098a(1, z10);
            }

            @Override // com.baidu.p055ar.InterfaceC3198hw
            /* JADX INFO: renamed from: M */
            public void mo14077M(boolean z10) {
                MovieRecorder.this.f16038wS.m14075fL();
                MovieRecorder.this.f16038wS = null;
                MovieRecorder.this.f16039wT = null;
                MovieRecorder.this.m15107c(1, z10);
            }
        };
    }

    /* JADX INFO: renamed from: fo */
    private boolean m15117fo() {
        boolean z10;
        C3192hq c3192hq = this.f16040wV;
        if (c3192hq == null || !c3192hq.isRunning()) {
            z10 = true;
        } else {
            C3264kf.m14458b(TAG, "prepareMovieRecorder mAudioRecorder.isRunning !!!");
            this.f16040wV.stopRecording();
            this.f16040wV.m14038fx();
            z10 = false;
        }
        C3193hr c3193hr = this.f16043wY;
        if (c3193hr != null && c3193hr.isRunning()) {
            C3264kf.m14458b(TAG, "prepareMovieRecorder mVideoRecorder.isRunning !!!");
            this.f16043wY.stopRecording();
            this.f16043wY.m14053fx();
            z10 = false;
        }
        EncoderParams encoderParams = this.f16029wB;
        if (encoderParams == null || this.f16038wS.m14071a(encoderParams.getOutputFile(), this.f16029wB.getOutputFormat(), this.f16039wT)) {
            return z10;
        }
        C3264kf.m14458b(TAG, "prepareMovieRecorder movieMuxerInit error!!!");
        return false;
    }

    /* JADX INFO: renamed from: fp */
    private void m15118fp() {
        C3192hq c3192hq = this.f16040wV;
        if (c3192hq != null) {
            c3192hq.m14037a(this.f16029wB, this.f16038wS, this.f16041wW);
        }
    }

    /* JADX INFO: renamed from: fq */
    private void m15119fq() {
        this.f16043wY.m14052a(this.f16029wB, this.f16038wS, this.f16044wZ);
    }

    /* JADX INFO: renamed from: fr */
    private void m15120fr() {
        C3264kf.m14466u(TAG, "restartRecorder mRestartTried = " + this.f16035wP);
        HandlerC3464a handlerC3464a = this.f16036wQ;
        if (handlerC3464a != null) {
            this.f16035wP = true;
            handlerC3464a.sendMessageDelayed(handlerC3464a.obtainMessage(7005), 500L);
        }
    }

    /* JADX INFO: renamed from: fs */
    private boolean m15121fs() {
        EncoderParams encoderParams = this.f16029wB;
        if (encoderParams == null) {
            return false;
        }
        boolean zIsAudioIncluded = encoderParams.isAudioIncluded();
        int i10 = this.f16031wL;
        if (zIsAudioIncluded) {
            if (i10 == 3) {
                return true;
            }
        } else if (i10 == 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ft */
    private synchronized boolean m15122ft() {
        int i10;
        C3264kf.m14466u(TAG, "isMovieRecordStarted sMovieRecordState = " + f16026wK);
        int i11 = f16026wK;
        i10 = i11 ^ 3;
        EncoderParams encoderParams = this.f16029wB;
        if (encoderParams != null && encoderParams.isAudioIncluded()) {
            i10 = i11 ^ 7;
        }
        return i10 == 0;
    }

    /* JADX INFO: renamed from: fu */
    private boolean m15123fu() {
        return this.f16031wL == 0;
    }

    /* JADX INFO: renamed from: fv */
    private synchronized boolean m15124fv() {
        return f16026wK == 0;
    }

    /* JADX INFO: renamed from: g */
    private void m15125g(long j10) {
        HandlerC3464a handlerC3464a;
        boolean zM14020fw = this.f16037wR.m14020fw();
        C3191hp c3191hp = this.f16037wR;
        if (!zM14020fw) {
            c3191hp.m14021h(j10);
            return;
        }
        int iM14022i = c3191hp.m14022i(j10);
        if (iM14022i <= 0 || (handlerC3464a = this.f16036wQ) == null) {
            return;
        }
        handlerC3464a.sendMessage(handlerC3464a.obtainMessage(7002, Integer.valueOf(iM14022i)));
    }

    public static MovieRecorder getInstance() {
        if (f16028xb == null) {
            synchronized (MovieRecorder.class) {
                try {
                    if (f16028xb == null) {
                        f16028xb = new MovieRecorder();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f16028xb;
    }

    private static void releaseInstance() {
        f16028xb = null;
    }

    @Override // com.baidu.p055ar.InterfaceC3190ho
    public void onAudioFrameAvailable(ByteBuffer byteBuffer, int i10, long j10) {
        C3192hq c3192hq;
        if (this.f16042wX && (c3192hq = this.f16040wV) != null && c3192hq.isRunning()) {
            this.f16040wV.m14036a(byteBuffer, i10, j10);
        }
    }

    public void onDestroy() {
        this.f16037wR = null;
        this.mContext = null;
        this.f16029wB = null;
        this.f16030wC = null;
        m15091K(0);
        releaseInstance();
        HandlerC3464a handlerC3464a = this.f16036wQ;
        if (handlerC3464a != null) {
            handlerC3464a.removeCallbacksAndMessages(null);
            this.f16036wQ = null;
        }
        HandlerThread handlerThread = this.f16033wN;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f16033wN = null;
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3190ho
    public void onVideoFrameAvailable(long j10) {
        C3193hr c3193hr = this.f16043wY;
        if (c3193hr != null && c3193hr.isRunning() && this.f16045xa && f16027wU) {
            this.f16043wY.m14054j(j10);
            m15125g(j10 / 1000000);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3190ho
    public void startRecorder(Context context, EncoderParams encoderParams, MovieRecorderCallback movieRecorderCallback) {
        C3264kf.m14466u(TAG, "startRecorder mStarting = " + this.f16034wO);
        if (this.f16034wO) {
            m15114fl();
            return;
        }
        this.f16034wO = true;
        this.mContext = context;
        this.f16029wB = encoderParams;
        this.f16030wC = movieRecorderCallback;
        m15113fk();
    }

    @Override // com.baidu.p055ar.InterfaceC3190ho
    public void stopRecorder() {
        HandlerC3464a handlerC3464a;
        String str = TAG;
        C3264kf.m14466u(str, "stopRecorder mStarting = " + this.f16034wO);
        if (this.f16034wO) {
            if (!m15122ft() && (handlerC3464a = this.f16036wQ) != null) {
                handlerC3464a.sendMessage(handlerC3464a.obtainMessage(7004, 4002));
            }
            C3264kf.m14459c(str, "stopRecorder() MovieRecorder is starting, we will try to stop 500ms later!!!");
            HandlerC3464a handlerC3464a2 = this.f16036wQ;
            if (handlerC3464a2 != null) {
                handlerC3464a2.sendMessageDelayed(handlerC3464a2.obtainMessage(7006), 500L);
                return;
            }
            return;
        }
        this.f16042wX = false;
        this.f16045xa = false;
        C3192hq c3192hq = this.f16040wV;
        if (c3192hq != null && c3192hq.isRunning()) {
            this.f16040wV.stopRecording();
        }
        C3193hr c3193hr = this.f16043wY;
        if (c3193hr != null && c3193hr.isRunning()) {
            this.f16043wY.stopRecording();
        }
        m15089G(false);
    }
}
