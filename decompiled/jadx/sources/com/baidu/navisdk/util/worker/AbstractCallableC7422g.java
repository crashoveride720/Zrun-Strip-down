package com.baidu.navisdk.util.worker;

import android.os.Looper;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.g */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractCallableC7422g<K, T> implements Callable<T> {
    public static final String TAG = "BNWorkerCenter";
    protected K inData;
    protected K[] inDatas;
    volatile boolean isCancelled;
    private String taskName;

    public AbstractCallableC7422g(String str, K k10) {
        this.taskName = "CarNavi-poly";
        this.inData = null;
        this.inDatas = null;
        this.isCancelled = false;
        if (str != null) {
            this.taskName = "CarNavi-".concat(str);
        }
        this.inData = k10;
    }

    @Override // java.util.concurrent.Callable
    public final T call() throws Exception {
        return executeWrapper();
    }

    public abstract T execute();

    public final T executeWrapper() {
        long jCurrentTimeMillis;
        EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("start task execute. task=");
            sb2.append(getTaskName());
            sb2.append(",isMainThread:");
            sb2.append(Looper.getMainLooper() == Looper.myLooper());
            sb2.append(",thread id:");
            sb2.append(Thread.currentThread().getId());
            enumC7268i.m38121e(sb2.toString());
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        T tExecute = null;
        try {
            if (isCancelled()) {
                C7418c.m39119a().mo39122a(this);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38121e("not execute for the task has been cancelled. task=" + getTaskName());
                }
            } else {
                tExecute = execute();
                Future<?> futureMo39122a = C7418c.m39119a().mo39122a(this);
                if (futureMo39122a == null || !(isCancelled() || futureMo39122a.isCancelled())) {
                    if (futureMo39122a != null) {
                        notifyResult(tExecute);
                    } else if (Looper.getMainLooper() == Looper.myLooper()) {
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38121e("task is main thread task=" + getTaskName());
                        }
                    } else if (enumC7268i.m38120d()) {
                        enumC7268i.m38121e("task not found. task=" + getTaskName());
                    }
                } else if (enumC7268i.m38120d()) {
                    enumC7268i.m38121e("task has been cancelled. task=" + getTaskName());
                }
            }
        } catch (Exception e10) {
            C7418c.m39119a().mo39122a(this);
            EnumC7268i enumC7268i2 = EnumC7268i.WORKER_CENTER;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38108a("task execute exception. ex=", e10);
            }
        }
        EnumC7268i enumC7268i3 = EnumC7268i.WORKER_CENTER;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38121e("end task execute. task=" + getTaskName() + ", executeTime=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        return tExecute;
    }

    public K getInData() {
        return this.inData;
    }

    public K[] getInDatas() {
        return this.inDatas;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public boolean isCancelled() {
        return this.isCancelled;
    }

    public abstract void notifyResult(T t10);

    public AbstractCallableC7422g(String str, K[] kArr) {
        this.taskName = "CarNavi-poly";
        this.inData = null;
        this.inDatas = null;
        this.isCancelled = false;
        if (str != null) {
            this.taskName = "CarNavi-".concat(str);
        }
        this.inDatas = kArr;
    }
}
