package com.baidu.mapapi.http.wrapper;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncResponse<T> {
    private static final ExecutorService threadPool = ThreadPoolUtils.getThreadPool();
    private Callback<T> callback;
    private T data;

    /* JADX INFO: renamed from: e */
    private Throwable f18068e;
    private volatile boolean finish = false;
    private boolean success = false;
    private boolean hasCallback = false;

    public interface Callback<T> {
        void onFailed(Throwable th2);

        void onSuccess(T t10);
    }

    public void onFailed(Throwable th2) {
        synchronized (this) {
            this.f18068e = th2;
            this.finish = true;
        }
        threadPool.submit(new Runnable() { // from class: com.baidu.mapapi.http.wrapper.AsyncResponse.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    try {
                        if (this.callback != null && !this.hasCallback) {
                            this.callback.onFailed(this.f18068e);
                            this.hasCallback = true;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        });
    }

    public void onSuccess(T t10) {
        synchronized (this) {
            this.data = t10;
            this.finish = true;
            this.success = true;
        }
        threadPool.submit(new Runnable() { // from class: com.baidu.mapapi.http.wrapper.AsyncResponse.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    try {
                        if (this.callback != null && !this.hasCallback) {
                            this.callback.onSuccess(this.data);
                            this.hasCallback = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }

    public void setCallback(Callback<T> callback) {
        this.callback = callback;
        threadPool.submit(new Runnable() { // from class: com.baidu.mapapi.http.wrapper.AsyncResponse.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    try {
                        if (this.finish && !this.hasCallback) {
                            boolean z10 = this.success;
                            AsyncResponse asyncResponse = this;
                            if (z10) {
                                asyncResponse.callback.onSuccess(this.data);
                            } else {
                                asyncResponse.callback.onFailed(this.f18068e);
                            }
                            this.hasCallback = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }
}
