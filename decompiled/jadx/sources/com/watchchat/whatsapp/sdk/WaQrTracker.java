package com.watchchat.whatsapp.sdk;

import com.watchchat.whatsapp.sdk.internal.obfuscated.C12112m0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class WaQrTracker {

    /* JADX INFO: renamed from: a */
    public final HashMap f68871a = new HashMap();

    /* JADX INFO: renamed from: b */
    public boolean f68872b;

    public synchronized void clear(String str) {
        this.f68871a.remove(str);
    }

    public synchronized void clearAll() {
        this.f68871a.clear();
    }

    public synchronized String current(String str, long j10) {
        if (!this.f68872b) {
            return null;
        }
        C12112m0 c12112m0 = (C12112m0) this.f68871a.get(str);
        if (c12112m0 == null) {
            return null;
        }
        if (j10 >= c12112m0.f69123b) {
            this.f68871a.remove(str);
            return null;
        }
        return c12112m0.f69122a;
    }

    public synchronized boolean put(String str, String str2, long j10, long j11) {
        if (str != null) {
            if (!str.isEmpty() && str2 != null && !str2.isEmpty() && j10 > j11) {
                this.f68871a.put(str, new C12112m0(str2, j10));
                return true;
            }
        }
        return false;
    }

    public synchronized long remainingSeconds(String str, long j10) {
        long jMax = 0;
        if (!this.f68872b) {
            return 0L;
        }
        C12112m0 c12112m0 = (C12112m0) this.f68871a.get(str);
        if (c12112m0 != null) {
            jMax = Math.max(0L, ((c12112m0.f69123b - j10) + 999) / 1000);
        }
        return jMax;
    }

    public synchronized void setForeground(boolean z10) {
        this.f68872b = z10;
    }
}
