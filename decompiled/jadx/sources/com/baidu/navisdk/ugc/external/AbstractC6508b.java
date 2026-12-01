package com.baidu.navisdk.ugc.external;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6508b {

    /* JADX INFO: renamed from: a */
    private final long f30553a;

    /* JADX INFO: renamed from: b */
    private final long f30554b;

    /* JADX INFO: renamed from: c */
    private long f30555c;

    /* JADX INFO: renamed from: e */
    private boolean f30557e;

    /* JADX INFO: renamed from: d */
    private boolean f30556d = false;

    /* JADX INFO: renamed from: f */
    private Handler f30558f = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.b$a */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j10;
            synchronized (AbstractC6508b.this) {
                try {
                    if (AbstractC6508b.this.f30556d) {
                        return;
                    }
                    long jElapsedRealtime = AbstractC6508b.this.f30555c - SystemClock.elapsedRealtime();
                    long j11 = 0;
                    if (jElapsedRealtime <= 0) {
                        AbstractC6508b.this.mo32288c();
                        AbstractC6508b.this.f30557e = true;
                    } else {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        AbstractC6508b.this.mo32286a(jElapsedRealtime);
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime < AbstractC6508b.this.f30554b) {
                            j10 = jElapsedRealtime - jElapsedRealtime3;
                            if (j10 < 0) {
                            }
                            sendMessageDelayed(obtainMessage(1), j11);
                        } else {
                            j10 = AbstractC6508b.this.f30554b - jElapsedRealtime3;
                            while (j10 < 0) {
                                j10 += AbstractC6508b.this.f30554b;
                            }
                        }
                        j11 = j10;
                        sendMessageDelayed(obtainMessage(1), j11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public AbstractC6508b(long j10, long j11) {
        this.f30553a = j10;
        this.f30554b = j11;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m32285a() {
        this.f30556d = true;
        this.f30558f.removeMessages(1);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo32286a(long j10);

    /* JADX INFO: renamed from: c */
    public abstract void mo32288c();

    /* JADX INFO: renamed from: d */
    public final synchronized AbstractC6508b m32289d() {
        this.f30556d = false;
        if (this.f30553a <= 0) {
            mo32288c();
            return this;
        }
        this.f30555c = SystemClock.elapsedRealtime() + this.f30553a;
        Handler handler = this.f30558f;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    /* JADX INFO: renamed from: b */
    public boolean m32287b() {
        return this.f30556d;
    }
}
