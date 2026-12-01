package com.baidu.navisdk.framework.lifecycle;

import android.os.Looper;
import androidx.lifecycle.C1014a0;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4750d<T> extends C1014a0<T> {
    public C4750d() {
    }

    @Override // androidx.lifecycle.C1014a0, androidx.lifecycle.AbstractC1063x
    public void setValue(T t10) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.setValue(t10);
        } else {
            postValue(t10);
        }
    }

    public C4750d(T t10) {
        super(t10);
    }
}
