package com.jieli.bluetooth_connect.tool.callback;

import android.os.Handler;
import android.os.Looper;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
abstract class BaseCbManager<T> {
    private final ArrayList<T> mListeners;
    private final Handler mUIHandler;

    public interface CallbackImpl<T> {
        void onCallback(T t10);
    }

    public class CallbackRunnable implements Runnable {
        private final CallbackImpl<T> mImpl;

        public CallbackRunnable(CallbackImpl<T> callbackImpl) {
            this.mImpl = callbackImpl;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mImpl == null || BaseCbManager.this.mListeners.isEmpty()) {
                return;
            }
            Iterator it = new ArrayList(BaseCbManager.this.mListeners).iterator();
            while (it.hasNext()) {
                this.mImpl.onCallback((T) it.next());
            }
        }
    }

    public BaseCbManager() {
        this(new Handler(Looper.getMainLooper()));
    }

    public boolean addListener(T t10) {
        if (t10 == null) {
            return false;
        }
        if (this.mListeners.contains(t10)) {
            return true;
        }
        return this.mListeners.add(t10);
    }

    public void callbackEvent(CallbackImpl<T> callbackImpl, boolean z10) {
        if (callbackImpl == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(callbackImpl);
        if (Thread.currentThread() != Looper.getMainLooper().getThread() && z10) {
            this.mUIHandler.post(callbackRunnable);
            return;
        }
        if (!z10 && BluetoothConstant.IS_LOG_BLE_SEND) {
            JL_Log.m61886d(getClass().getSimpleName(), "callbackEvent", "In child thread callback.");
        }
        callbackRunnable.run();
    }

    public void destroy() {
        this.mListeners.clear();
        this.mUIHandler.removeCallbacksAndMessages(null);
    }

    public boolean removeListener(T t10) {
        if (t10 == null || this.mListeners.isEmpty()) {
            return false;
        }
        return this.mListeners.remove(t10);
    }

    public BaseCbManager(Handler handler) {
        this.mListeners = new ArrayList<>();
        this.mUIHandler = handler;
    }

    public void callbackEvent(CallbackImpl<T> callbackImpl) {
        callbackEvent(callbackImpl, true);
    }
}
