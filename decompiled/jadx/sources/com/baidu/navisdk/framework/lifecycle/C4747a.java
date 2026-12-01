package com.baidu.navisdk.framework.lifecycle;

import android.os.Looper;
import androidx.lifecycle.C1014a0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4747a<T> extends C1014a0<T> {

    /* JADX INFO: renamed from: a */
    private final ArrayList<a<T>> f22394a;

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.lifecycle.a$a */
    public interface a<T> {
        void onChanged(T t10);
    }

    public C4747a() {
        this.f22394a = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m21381a(a<T> aVar) {
        aVar.getClass();
        this.f22394a.add(aVar);
    }

    @Override // androidx.lifecycle.C1014a0, androidx.lifecycle.AbstractC1063x
    public void setValue(T t10) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.setValue(t10);
        } else {
            postValue(t10);
        }
        if (this.f22394a.size() > 0) {
            Iterator<a<T>> it = this.f22394a.iterator();
            while (it.hasNext()) {
                it.next().onChanged(t10);
            }
        }
    }

    public C4747a(T t10) {
        super(t10);
        this.f22394a = new ArrayList<>();
    }
}
