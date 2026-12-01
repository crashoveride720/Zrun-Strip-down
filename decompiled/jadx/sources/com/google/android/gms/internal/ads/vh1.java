package com.google.android.gms.internal.ads;

import com.umeng.ccg.C11902a;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p680vd.C19327a0;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class vh1 extends vk1 {

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f58483b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18466e f58484c;

    /* JADX INFO: renamed from: d */
    public final j22 f58485d;

    /* JADX INFO: renamed from: e */
    public long f58486e;

    /* JADX INFO: renamed from: f */
    public long f58487f;

    /* JADX INFO: renamed from: g */
    public long f58488g;

    /* JADX INFO: renamed from: h */
    public long f58489h;

    /* JADX INFO: renamed from: i */
    public boolean f58490i;

    /* JADX INFO: renamed from: j */
    public ScheduledFuture f58491j;

    /* JADX INFO: renamed from: k */
    public ScheduledFuture f58492k;

    public vh1(ScheduledExecutorService scheduledExecutorService, InterfaceC18466e interfaceC18466e, j22 j22Var) {
        super(Collections.EMPTY_SET);
        this.f58486e = -1L;
        this.f58487f = -1L;
        this.f58488g = -1L;
        this.f58489h = -1L;
        this.f58490i = false;
        this.f58483b = scheduledExecutorService;
        this.f58484c = interfaceC18466e;
        this.f58485d = j22Var;
    }

    /* JADX INFO: renamed from: R0 */
    public final synchronized void m56971R0() {
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        try {
            if (this.f58490i) {
                if (this.f58488g > 0 && (scheduledFuture2 = this.f58491j) != null && scheduledFuture2.isCancelled()) {
                    m56975v1(this.f58488g);
                }
                if (this.f58489h > 0 && (scheduledFuture = this.f58492k) != null && scheduledFuture.isCancelled()) {
                    m56976w1(this.f58489h);
                }
                this.f58490i = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m56972k() {
        try {
            if (this.f58490i) {
                return;
            }
            ScheduledFuture scheduledFuture = this.f58491j;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                this.f58488g = -1L;
            } else {
                this.f58491j.cancel(false);
                this.f58488g = this.f58486e - this.f58484c.mo89627a();
            }
            ScheduledFuture scheduledFuture2 = this.f58492k;
            if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
                this.f58489h = -1L;
            } else {
                this.f58492k.cancel(false);
                this.f58489h = this.f58487f - this.f58484c.mo89627a();
            }
            this.f58490i = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final synchronized void m56973t1(int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
        sb2.append("In scheduleRefresh: ");
        sb2.append(i10);
        C21183m1.m98902k(sb2.toString());
        if (i10 > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i10);
            if (this.f58490i) {
                long j10 = this.f58488g;
                if (j10 <= 0 || millis >= j10) {
                    millis = j10;
                }
                this.f58488g = millis;
                return;
            }
            long jMo89627a = this.f58484c.mo89627a();
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f44077pf)).booleanValue();
            long j11 = this.f58486e;
            if (zBooleanValue) {
                if (jMo89627a >= j11 || j11 - jMo89627a > millis) {
                    m56975v1(millis);
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43570Mf)).booleanValue()) {
                        i22 i22VarM51083a = this.f58485d.m51083a();
                        i22VarM51083a.m50570c(C11902a.f67838w, "rtnc");
                        i22VarM51083a.m50573f();
                    }
                }
            } else if (jMo89627a > j11 || j11 - jMo89627a > millis) {
                m56975v1(millis);
            }
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final synchronized void m56974u1(int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 28);
        sb2.append("In scheduleShowRefreshedAd: ");
        sb2.append(i10);
        C21183m1.m98902k(sb2.toString());
        if (i10 > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i10);
            if (this.f58490i) {
                long j10 = this.f58489h;
                if (j10 <= 0 || millis >= j10) {
                    millis = j10;
                }
                this.f58489h = millis;
                return;
            }
            long jMo89627a = this.f58484c.mo89627a();
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f44077pf)).booleanValue();
            long j11 = this.f58487f;
            if (zBooleanValue) {
                if (jMo89627a == j11) {
                    C21183m1.m98902k("In scheduleShowRefreshedAd: currentTimeMs = scheduledShowTimeMs");
                }
                long j12 = this.f58487f;
                if (jMo89627a >= j12 || j12 - jMo89627a > millis) {
                    m56976w1(millis);
                }
            } else if (jMo89627a > j11 || j11 - jMo89627a > millis) {
                m56976w1(millis);
            }
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final synchronized void m56975v1(long j10) {
        try {
            ScheduledFuture scheduledFuture = this.f58491j;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.f58491j.cancel(false);
            }
            this.f58486e = this.f58484c.mo89627a() + j10;
            this.f58491j = this.f58483b.schedule(new th1(this, null), j10, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final synchronized void m56976w1(long j10) {
        try {
            ScheduledFuture scheduledFuture = this.f58492k;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.f58492k.cancel(false);
            }
            this.f58487f = this.f58484c.mo89627a() + j10;
            this.f58492k = this.f58483b.schedule(new uh1(this, null), j10, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void zzc() {
        this.f58490i = false;
        m56975v1(0L);
    }
}
