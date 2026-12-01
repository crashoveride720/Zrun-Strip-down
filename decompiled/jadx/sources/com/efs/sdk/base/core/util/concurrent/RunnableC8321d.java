package com.efs.sdk.base.core.util.concurrent;

import com.efs.sdk.base.core.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.efs.sdk.base.core.util.concurrent.d */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC8321d<T> implements Runnable {

    /* JADX INFO: renamed from: a */
    private List<InterfaceC8319b<T>> f40249a = new ArrayList(5);

    /* JADX INFO: renamed from: b */
    private InterfaceC8320c<T> f40250b;

    public RunnableC8321d(InterfaceC8320c<T> interfaceC8320c) {
        this.f40250b = interfaceC8320c;
    }

    /* JADX INFO: renamed from: a */
    public final T m44068a() {
        T tMo44058a = null;
        try {
            Iterator<InterfaceC8319b<T>> it = this.f40249a.iterator();
            while (it.hasNext()) {
                it.next();
            }
            tMo44058a = this.f40250b.mo44058a();
            Iterator<InterfaceC8319b<T>> it2 = this.f40249a.iterator();
            while (it2.hasNext()) {
                it2.next().mo43918a(this.f40250b, tMo44058a);
            }
            Iterator<InterfaceC8319b<T>> it3 = this.f40249a.iterator();
            while (it3.hasNext()) {
                it3.next().result(tMo44058a);
            }
            return tMo44058a;
        } catch (Throwable th2) {
            Log.m44039w("efs.util.concurrent", th2);
            Iterator<InterfaceC8319b<T>> it4 = this.f40249a.iterator();
            while (it4.hasNext()) {
                it4.next();
            }
            return tMo44058a;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        m44068a();
    }

    /* JADX INFO: renamed from: a */
    public final void m44069a(List<InterfaceC8319b<T>> list) {
        this.f40249a.addAll(list);
    }
}
