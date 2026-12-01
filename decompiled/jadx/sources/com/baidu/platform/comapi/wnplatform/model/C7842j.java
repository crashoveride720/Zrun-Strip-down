package com.baidu.platform.comapi.wnplatform.model;

import android.os.Bundle;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.model.j */
/* JADX INFO: loaded from: classes3.dex */
public class C7842j {

    /* JADX INFO: renamed from: a */
    private static C7842j f38206a;

    /* JADX INFO: renamed from: b */
    private a f38207b;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.model.j$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m42234a(int i10, int i11, int i12, Bundle bundle);
    }

    /* JADX INFO: renamed from: a */
    public static C7842j m42232a() {
        if (f38206a == null) {
            synchronized (C7842j.class) {
                try {
                    if (f38206a == null) {
                        f38206a = new C7842j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38206a;
    }

    /* JADX INFO: renamed from: a */
    public void m42233a(int i10, int i11, int i12, Bundle bundle) {
        a aVar = this.f38207b;
        if (aVar != null) {
            aVar.m42234a(i10, i11, i12, bundle);
        }
    }
}
