package com.baidu.tts.client.model;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public class BasicHandler<T> {

    /* JADX INFO: renamed from: a */
    public FutureTask<T> f38583a;

    public BasicHandler(FutureTask<T> futureTask) {
        this.f38583a = futureTask;
    }

    public boolean cancel() {
        return this.f38583a.cancel(true);
    }

    public T get() {
        try {
            LoggerProxy.m42870d("BasicHandler", "before get");
            return this.f38583a.get(6000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            LoggerProxy.m42870d("BasicHandler", e10.toString());
            return null;
        } catch (ExecutionException e11) {
            LoggerProxy.m42870d("BasicHandler", e11.getCause().toString());
            return null;
        } catch (TimeoutException e12) {
            LoggerProxy.m42870d("BasicHandler", e12.toString());
            return null;
        }
    }

    public void start() {
        Thread thread = new Thread(this.f38583a);
        thread.setName("bdtts-BasicHandler");
        thread.start();
    }
}
