package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ob1 {

    /* JADX INFO: renamed from: a */
    public final Object f53767a = new Object();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f53768b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f53769c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public final ConcurrentHashMap f53770d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final void m53782a(String str) {
        synchronized (this.f53767a) {
            try {
                ConcurrentHashMap concurrentHashMap = this.f53768b;
                Integer num = (Integer) concurrentHashMap.get(str);
                concurrentHashMap.put(str, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m53783b(String str) {
        Integer num = (Integer) this.f53768b.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: c */
    public final long m53784c(String str) {
        Long l10 = (Long) this.f53770d.get(str);
        if (l10 == null) {
            return -1L;
        }
        return l10.longValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m53785d(String str, long j10) {
        this.f53769c.put(str, Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: e */
    public final void m53786e(String str, String str2, long j10) {
        ConcurrentHashMap concurrentHashMap = this.f53769c;
        Long l10 = (Long) concurrentHashMap.get(str2);
        if (l10 == null) {
            return;
        }
        concurrentHashMap.remove(str2);
        this.f53770d.put(str, Long.valueOf(j10 - l10.longValue()));
    }
}
