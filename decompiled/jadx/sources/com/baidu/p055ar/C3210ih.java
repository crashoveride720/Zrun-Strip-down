package com.baidu.p055ar;

import android.content.Context;

/* JADX INFO: renamed from: com.baidu.ar.ih */
/* JADX INFO: loaded from: classes.dex */
public class C3210ih {

    /* JADX INFO: renamed from: yD */
    private static C3210ih f15218yD;

    /* JADX INFO: renamed from: yE */
    private C3209ig f15219yE;

    /* JADX INFO: renamed from: yF */
    private boolean f15220yF = false;

    private C3210ih(Context context) {
        this.f15219yE = new C3209ig(context);
    }

    /* JADX INFO: renamed from: j */
    public static synchronized C3210ih m14132j(Context context) {
        try {
            if (f15218yD == null) {
                f15218yD = new C3210ih(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15218yD;
    }

    /* JADX INFO: renamed from: Q */
    public void m14133Q(boolean z10) {
        C3209ig c3209ig = this.f15219yE;
        if (c3209ig != null) {
            c3209ig.m14126Q(z10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m14134b(C3209ig.a aVar) {
        C3209ig c3209ig = this.f15219yE;
        if (c3209ig != null) {
            c3209ig.m14127a(aVar);
            if (this.f15220yF) {
                return;
            }
            try {
                this.f15219yE.start();
                this.f15220yF = true;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public void destroy() {
        try {
            stop();
        } catch (Throwable unused) {
        }
        if (this.f15219yE != null) {
            this.f15219yE = null;
        }
        if (f15218yD != null) {
            f15218yD = null;
        }
        this.f15220yF = false;
    }

    public void stop() {
        C3209ig c3209ig = this.f15219yE;
        if (c3209ig != null) {
            c3209ig.stop();
            this.f15220yF = false;
        }
    }
}
