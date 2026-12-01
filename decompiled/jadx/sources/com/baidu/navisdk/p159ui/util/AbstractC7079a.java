package com.baidu.navisdk.p159ui.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7079a {
    private static final int MSG = 1;
    private static final String TAG = "BNCountDownTimer";
    private boolean isFinished;
    private boolean isStarted;
    private boolean isTick;
    private boolean mCancelled;
    private final long mCountdownInterval;
    private Handler mHandler;
    private final long mMillisInFuture;
    private long mMillisLeft;
    private boolean mPaused;
    private long mStopTimeInFuture;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.util.a$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j10;
            synchronized (AbstractC7079a.this) {
                try {
                    if (AbstractC7079a.this.isTicking()) {
                        long jElapsedRealtime = AbstractC7079a.this.mStopTimeInFuture - SystemClock.elapsedRealtime();
                        long j11 = 0;
                        if (jElapsedRealtime <= 0) {
                            AbstractC7079a.this.isFinished = true;
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e(AbstractC7079a.TAG, "start --> is already finished!!! mMillisLeft = " + AbstractC7079a.this.mMillisLeft);
                            }
                            AbstractC7079a.this.onFinish();
                        } else {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            if (AbstractC7079a.this.isTick || LogUtil.LOGGABLE) {
                                AbstractC7079a.this.onTick(jElapsedRealtime);
                            }
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            if (jElapsedRealtime < AbstractC7079a.this.mCountdownInterval) {
                                j10 = jElapsedRealtime - jElapsedRealtime3;
                                if (j10 < 0) {
                                }
                                AbstractC7079a abstractC7079a = AbstractC7079a.this;
                                abstractC7079a.mMillisLeft = abstractC7079a.mStopTimeInFuture - SystemClock.elapsedRealtime();
                                sendMessageDelayed(obtainMessage(1), j11);
                            } else {
                                j10 = AbstractC7079a.this.mCountdownInterval - jElapsedRealtime3;
                                while (j10 < 0) {
                                    j10 += AbstractC7079a.this.mCountdownInterval;
                                }
                            }
                            j11 = j10;
                            AbstractC7079a abstractC7079a2 = AbstractC7079a.this;
                            abstractC7079a2.mMillisLeft = abstractC7079a2.mStopTimeInFuture - SystemClock.elapsedRealtime();
                            sendMessageDelayed(obtainMessage(1), j11);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public AbstractC7079a(long j10) {
        this.mCancelled = false;
        this.mPaused = false;
        this.isStarted = false;
        this.isFinished = false;
        this.mHandler = new a(Looper.getMainLooper());
        this.mMillisInFuture = j10;
        this.mCountdownInterval = 1000L;
        this.mMillisLeft = j10;
        this.isTick = false;
    }

    public final synchronized void cancel() {
        try {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "cancel!!!");
            }
            this.mCancelled = true;
            this.mPaused = false;
            this.isFinished = false;
            this.isStarted = false;
            this.mHandler.removeMessages(1);
            this.mMillisLeft = this.mMillisInFuture;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean isTicking() {
        return (!this.isStarted || this.isFinished || this.mCancelled || this.mPaused) ? false : true;
    }

    public abstract void onFinish();

    public void onPause() {
    }

    public void onTick(long j10) {
    }

    public final synchronized AbstractC7079a pause() {
        try {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "onPause!!!");
            }
            if (!isTicking()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(TAG, "onPause --> is not ticking!!!");
                }
                return this;
            }
            this.mPaused = true;
            this.isStarted = false;
            this.mHandler.removeMessages(1);
            this.mMillisLeft = this.mStopTimeInFuture - SystemClock.elapsedRealtime();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "onPause --> mMillisLeft = " + this.mMillisLeft);
            }
            onPause();
            return this;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized AbstractC7079a start() {
        try {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "start --> mMillisInFuture = " + this.mMillisInFuture + ", mCountdownInterval = " + this.mCountdownInterval + ", mMillisLeft = " + this.mMillisLeft);
            }
            if (isTicking()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(TAG, "start --> is already start!!!");
                }
                return this;
            }
            this.mCancelled = false;
            this.mPaused = false;
            this.isStarted = true;
            this.isFinished = false;
            if (this.mMillisLeft <= 0) {
                this.isStarted = false;
                this.isFinished = true;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(TAG, "start --> is already finished!!! mMillisLeft = " + this.mMillisLeft);
                }
                onFinish();
                return this;
            }
            this.mStopTimeInFuture = SystemClock.elapsedRealtime() + this.mMillisLeft;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "start --> mMillisLeft = " + this.mMillisLeft + ", mStopTimeInFuture = " + this.mStopTimeInFuture);
            }
            Handler handler = this.mHandler;
            handler.sendMessage(handler.obtainMessage(1));
            return this;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public AbstractC7079a(long j10, long j11) {
        this.mCancelled = false;
        this.mPaused = false;
        this.isStarted = false;
        this.isFinished = false;
        this.mHandler = new a(Looper.getMainLooper());
        this.mMillisInFuture = j10;
        this.mCountdownInterval = j11;
        this.mMillisLeft = j10;
        this.isTick = true;
    }
}
