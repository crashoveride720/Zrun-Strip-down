package com.baidu.p055ar;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.ar.dz */
/* JADX INFO: loaded from: classes.dex */
public class C3089dz {

    /* JADX INFO: renamed from: pZ */
    private static volatile C3089dz f14740pZ;

    /* JADX INFO: renamed from: qb */
    private ScheduledExecutorService f14742qb;

    /* JADX INFO: renamed from: qc */
    private a f14743qc;

    /* JADX INFO: renamed from: qa */
    private boolean f14741qa = true;

    /* JADX INFO: renamed from: qd */
    private Runnable f14744qd = new Runnable() { // from class: com.baidu.ar.dz.1
        @Override // java.lang.Runnable
        public void run() {
            if (C3089dz.this.f14741qa || C3089dz.this.f14743qc == null) {
                return;
            }
            C3089dz.this.f14743qc.updateRender();
        }
    };

    /* JADX INFO: renamed from: com.baidu.ar.dz$a */
    public interface a {
        void updateRender();
    }

    private C3089dz() {
    }

    /* JADX INFO: renamed from: do */
    public static C3089dz m13611do() {
        if (f14740pZ == null) {
            synchronized (C3089dz.class) {
                try {
                    if (f14740pZ == null) {
                        f14740pZ = new C3089dz();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14740pZ;
    }

    /* JADX INFO: renamed from: dp */
    private void m13612dp() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f14742qb = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(this.f14744qd, 0L, 40L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: a */
    public void m13613a(a aVar) {
        this.f14743qc = aVar;
    }

    /* JADX INFO: renamed from: dq */
    public void m13614dq() {
        this.f14741qa = false;
        ScheduledExecutorService scheduledExecutorService = this.f14742qb;
        if (scheduledExecutorService == null || scheduledExecutorService.isTerminated()) {
            m13612dp();
        }
    }

    /* JADX INFO: renamed from: dr */
    public void m13615dr() {
        this.f14741qa = true;
    }

    public void release() {
        this.f14741qa = true;
        ScheduledExecutorService scheduledExecutorService = this.f14742qb;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
            this.f14742qb = null;
        }
    }
}
