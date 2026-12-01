package com.jieli.jl_rcsp.tool.callback;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseCallbackManager<T> {

    /* JADX INFO: renamed from: a */
    public final ArrayList<T> f65398a;

    /* JADX INFO: renamed from: b */
    public final Handler f65399b;

    public interface CallbackImpl<T> {
        void onPost(T t10);
    }

    public class CallbackRunnable implements Runnable {

        /* JADX INFO: renamed from: a */
        public final CallbackImpl<T> f65400a;

        public CallbackRunnable(CallbackImpl<T> callbackImpl) {
            this.f65400a = callbackImpl;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseCallbackManager.this.f65398a.isEmpty() || this.f65400a == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(BaseCallbackManager.this.f65398a);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                this.f65400a.onPost((T) obj);
            }
        }
    }

    public BaseCallbackManager(Handler handler) {
        this.f65398a = new ArrayList<>();
        this.f65399b = handler == null ? new Handler(Looper.getMainLooper()) : handler;
    }

    public void callbackEvent(CallbackImpl<T> callbackImpl) {
        if (callbackImpl == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(callbackImpl);
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            this.f65399b.post(callbackRunnable);
        } else {
            callbackRunnable.run();
        }
    }

    public void registerCallback(T t10) {
        if (t10 == null || this.f65398a.contains(t10)) {
            return;
        }
        this.f65398a.add(t10);
    }

    public void release() {
        this.f65398a.clear();
        this.f65399b.removeCallbacksAndMessages(null);
    }

    public void unregisterCallback(T t10) {
        if (t10 == null || this.f65398a.isEmpty()) {
            return;
        }
        this.f65398a.remove(t10);
    }

    public BaseCallbackManager() {
        this(new Handler(Looper.getMainLooper()));
    }
}
