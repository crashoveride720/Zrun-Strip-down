package com.baidu.mshield.p114x6.p119f.p120m;

import android.annotation.TargetApi;
import com.baidu.mshield.p114x6.p119f.C4223f;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.m.a */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(9)
public abstract class AbstractC4230a implements InterfaceRunnableC4233d<AbstractC4230a> {

    /* JADX INFO: renamed from: a */
    public int f20922a;

    public AbstractC4230a(int i10) {
        this.f20922a = i10;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC4230a abstractC4230a) {
        try {
            return abstractC4230a.f20922a - this.f20922a;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo18603a();

    @Override // java.lang.Runnable
    public void run() {
        mo18603a();
    }

    public AbstractC4230a() {
        this(5);
    }
}
