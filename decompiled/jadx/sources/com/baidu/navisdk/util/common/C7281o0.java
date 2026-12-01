package com.baidu.navisdk.util.common;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.o0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7281o0 {

    /* JADX INFO: renamed from: a */
    private long f34803a = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: b */
    private long f34804b;

    /* JADX INFO: renamed from: a */
    public long m38192a() {
        return this.f34804b - this.f34803a;
    }

    /* JADX INFO: renamed from: b */
    public void m38193b() {
        this.f34803a = SystemClock.elapsedRealtime();
        LogUtil.m37974e("Stopwatch", "stat test start time = " + this.f34803a);
    }

    /* JADX INFO: renamed from: c */
    public void m38194c() {
        this.f34804b = SystemClock.elapsedRealtime();
        LogUtil.m37974e("Stopwatch", "stat test stop time = " + this.f34804b);
    }

    public String toString() {
        return (SystemClock.elapsedRealtime() - this.f34803a) + " ms";
    }
}
