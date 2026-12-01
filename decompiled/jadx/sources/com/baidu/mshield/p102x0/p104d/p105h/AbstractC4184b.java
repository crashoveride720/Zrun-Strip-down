package com.baidu.mshield.p102x0.p104d.p105h;

import android.annotation.TargetApi;
import com.baidu.mshield.p102x0.p104d.C4179d;

/* JADX INFO: renamed from: com.baidu.mshield.x0.d.h.b */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(9)
public abstract class AbstractC4184b implements InterfaceRunnableC4183a<AbstractC4184b> {

    /* JADX INFO: renamed from: a */
    public int f20791a;

    public AbstractC4184b(int i10) {
        this.f20791a = i10;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC4184b abstractC4184b) {
        try {
            return abstractC4184b.f20791a - this.f20791a;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo18238a();

    @Override // java.lang.Runnable
    public void run() {
        mo18238a();
    }

    public AbstractC4184b() {
        this(5);
    }
}
