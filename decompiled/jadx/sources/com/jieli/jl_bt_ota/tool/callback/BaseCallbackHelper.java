package com.jieli.jl_bt_ota.tool.callback;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseCallbackHelper<T> {
    protected final ArrayList<T> callbacks = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    private final Handler f64669a = new Handler(Looper.getMainLooper());

    public static class CallbackRunnable<T> implements Runnable {

        /* JADX INFO: renamed from: a */
        private final ArrayList<T> f64670a;

        /* JADX INFO: renamed from: b */
        private final ICallbackHandler<T> f64671b;

        public CallbackRunnable(ArrayList<T> arrayList, ICallbackHandler<T> iCallbackHandler) {
            this.f64670a = arrayList;
            this.f64671b = iCallbackHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<T> arrayList = this.f64670a;
            if (arrayList == null || arrayList.isEmpty() || this.f64671b == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList(this.f64670a);
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                this.f64671b.onHandle((T) obj);
            }
        }
    }

    public interface ICallbackHandler<T> {
        void onHandle(T t10);
    }

    public boolean addCallback(T t10) {
        if (t10 == null) {
            return false;
        }
        boolean zContains = this.callbacks.contains(t10);
        return !zContains ? this.callbacks.add(t10) : zContains;
    }

    public void callbackEvent(ICallbackHandler<T> iCallbackHandler) {
        if (iCallbackHandler == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(this.callbacks, iCallbackHandler);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            callbackRunnable.run();
        } else {
            this.f64669a.post(callbackRunnable);
        }
    }

    public void release() {
        this.callbacks.clear();
        this.f64669a.removeCallbacksAndMessages(null);
    }

    public boolean removeCallback(T t10) {
        if (t10 == null || this.callbacks.isEmpty()) {
            return false;
        }
        return this.callbacks.remove(t10);
    }
}
