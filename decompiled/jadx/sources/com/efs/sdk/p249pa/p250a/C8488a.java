package com.efs.sdk.p249pa.p250a;

import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.efs.sdk.p249pa.PAANRListener;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.efs.sdk.pa.a.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8488a {

    /* JADX INFO: renamed from: a */
    volatile boolean f41343a;

    /* JADX INFO: renamed from: b */
    final Handler f41344b;

    /* JADX INFO: renamed from: c */
    final Thread f41345c;

    /* JADX INFO: renamed from: d */
    long f41346d;

    /* JADX INFO: renamed from: e */
    long f41347e;

    /* JADX INFO: renamed from: f */
    boolean f41348f;

    /* JADX INFO: renamed from: g */
    Handler f41349g;

    /* JADX INFO: renamed from: h */
    PAANRListener f41350h;

    /* JADX INFO: renamed from: i */
    long f41351i;

    /* JADX INFO: renamed from: j */
    long f41352j;

    /* JADX INFO: renamed from: k */
    final long f41353k;

    /* JADX INFO: renamed from: l */
    boolean f41354l;

    /* JADX INFO: renamed from: m */
    final Runnable f41355m;

    /* JADX INFO: renamed from: n */
    final Runnable f41356n;

    /* JADX INFO: renamed from: o */
    private HandlerThread f41357o;

    /* JADX INFO: renamed from: p */
    private Application f41358p;

    public C8488a(Application application, long j10, boolean z10) {
        this.f41343a = true;
        this.f41347e = 4L;
        this.f41348f = true;
        this.f41351i = 0L;
        this.f41355m = new Runnable() { // from class: com.efs.sdk.pa.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                PAANRListener pAANRListener;
                if (C8488a.this.f41348f) {
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                C8488a c8488a = C8488a.this;
                long j11 = jUptimeMillis - c8488a.f41352j;
                if (j11 > c8488a.f41353k && (pAANRListener = c8488a.f41350h) != null) {
                    pAANRListener.unexcept(Long.valueOf(j11));
                }
                boolean z11 = C8488a.this.f41343a;
                C8488a c8488a2 = C8488a.this;
                if (z11) {
                    c8488a2.f41351i = 0L;
                    c8488a2.f41343a = false;
                    C8488a c8488a3 = C8488a.this;
                    c8488a3.f41344b.postAtFrontOfQueue(c8488a3.f41356n);
                } else {
                    c8488a2.f41351i++;
                    if (!c8488a2.f41343a) {
                        C8488a c8488a4 = C8488a.this;
                        long j12 = c8488a4.f41351i;
                        long j13 = c8488a4.f41347e;
                        if (j12 >= j13 && j12 == j13) {
                            StringBuilder sb2 = new StringBuilder();
                            if (c8488a4.f41354l) {
                                sb2.append(C8488a.m44789a(c8488a4.f41345c));
                            } else if (C8488a.m44790a(sb2)) {
                            }
                            if (c8488a4.f41350h != null && sb2.length() > 0) {
                                c8488a4.f41350h.anrStack(sb2.toString());
                            }
                        }
                    }
                }
                C8488a.this.f41352j = SystemClock.uptimeMillis();
                C8488a c8488a5 = C8488a.this;
                c8488a5.f41349g.postDelayed(c8488a5.f41355m, c8488a5.f41346d);
            }
        };
        this.f41356n = new Runnable() { // from class: com.efs.sdk.pa.a.a.2
            @Override // java.lang.Runnable
            public final void run() {
                C8488a.this.f41343a = true;
            }
        };
        this.f41353k = j10;
        this.f41358p = application;
        this.f41354l = z10;
        long j11 = ((long) (j10 * 0.8f)) / this.f41347e;
        this.f41346d = j11;
        if (j11 < 100) {
            this.f41346d = 100L;
            this.f41347e = j10 / 100;
        }
        Log.i("Matrix.AnrTracer", "anrTrace, final mAnrBeatTime:" + this.f41346d + ", mAnrBeatRate:" + this.f41346d);
        this.f41345c = Looper.getMainLooper().getThread();
        this.f41344b = new Handler(Looper.getMainLooper());
        HandlerThread handlerThread = new HandlerThread("ANR HANDLER THREAD");
        this.f41357o = handlerThread;
        handlerThread.start();
        this.f41349g = new Handler(this.f41357o.getLooper());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44790a(StringBuilder sb2) {
        Set<Map.Entry<Thread, StackTraceElement[]>> setEntrySet = Thread.getAllStackTraces().entrySet();
        if (setEntrySet.size() == 0) {
            return false;
        }
        boolean z10 = false;
        for (Map.Entry<Thread, StackTraceElement[]> entry : setEntrySet) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (key.getId() == Looper.getMainLooper().getThread().getId()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(key.getName());
                sb3.append(" ");
                sb3.append(key.getPriority());
                sb3.append(" ");
                sb3.append(key.getState());
                sb3.append("\n");
                for (StackTraceElement stackTraceElement : value) {
                    String string = stackTraceElement.toString();
                    sb3.append("  at  ");
                    sb3.append(string);
                    sb3.append('\n');
                }
                sb3.append("\n");
                sb2.insert(0, (CharSequence) sb3);
                z10 = true;
            } else {
                sb2.append(key.getName());
                sb2.append(" ");
                sb2.append(key.getPriority());
                sb2.append(" ");
                sb2.append(key.getState());
                sb2.append("\n");
                for (StackTraceElement stackTraceElement2 : value) {
                    String string2 = stackTraceElement2.toString();
                    sb2.append("  at  ");
                    sb2.append(string2);
                    sb2.append('\n');
                }
                sb2.append("\n");
            }
        }
        if (!z10) {
            sb2.insert(0, m44789a(Looper.getMainLooper().getThread()));
        }
        return true;
    }

    public C8488a(Application application, long j10) {
        this(application, j10, true);
    }

    /* JADX INFO: renamed from: a */
    public static String m44789a(Thread thread) {
        StringBuilder sb2 = new StringBuilder();
        StackTraceElement[] stackTrace = thread.getStackTrace();
        sb2.append(thread.getName());
        sb2.append(" ");
        sb2.append(thread.getPriority());
        sb2.append(" ");
        sb2.append(thread.getState());
        sb2.append("\n");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String string = stackTraceElement.toString();
            sb2.append("  at  ");
            sb2.append(string);
            sb2.append('\n');
        }
        sb2.append("\n");
        return sb2.toString();
    }
}
