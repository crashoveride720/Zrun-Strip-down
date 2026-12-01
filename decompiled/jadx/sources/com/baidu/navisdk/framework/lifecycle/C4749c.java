package com.baidu.navisdk.framework.lifecycle;

import android.os.Looper;
import androidx.lifecycle.C1065y;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4749c<T> extends C1065y<T> {

    /* JADX INFO: renamed from: a */
    private final ArrayList<a<T>> f22402a = new ArrayList<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.c$a */
    public interface a<T> {
        void onChanged(T t10);
    }

    /* JADX INFO: renamed from: a */
    public final void m21394a(a<T> aVar) {
        aVar.getClass();
        this.f22402a.add(aVar);
    }

    @Override // androidx.lifecycle.C1014a0, androidx.lifecycle.AbstractC1063x
    public void setValue(T t10) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.setValue(t10);
        } else {
            postValue(t10);
        }
        if (this.f22402a.size() > 0) {
            Iterator<a<T>> it = this.f22402a.iterator();
            while (it.hasNext()) {
                it.next().onChanged(t10);
            }
        }
    }
}
