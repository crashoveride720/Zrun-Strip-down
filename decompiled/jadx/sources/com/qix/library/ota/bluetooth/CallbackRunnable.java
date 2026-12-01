package com.qix.library.ota.bluetooth;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class CallbackRunnable<T> implements Runnable {
    private final List<T> callbacks;
    private final CallbackImpl<T> impl;

    public CallbackRunnable(List<T> list, CallbackImpl<T> callbackImpl) {
        list.getClass();
        this.callbacks = list;
        this.impl = callbackImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.callbacks.isEmpty() || this.impl == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.callbacks);
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            this.impl.onCallback(it.next());
        }
    }
}
