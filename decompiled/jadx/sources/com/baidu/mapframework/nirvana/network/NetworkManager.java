package com.baidu.mapframework.nirvana.network;

import com.baidu.mapframework.nirvana.ExceptionCallback;
import com.baidu.mapframework.nirvana.NirvanaExecutors;
import com.baidu.mapframework.nirvana.NirvanaFramework;
import com.baidu.mapframework.nirvana.Utils;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.monitor.RecordType;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkManager {

    /* JADX INFO: renamed from: a */
    private static final ExecutorService f20182a = NirvanaExecutors.newDefaultThreadPool("NetworkManager");

    public static void excuteRunnable(final Runnable runnable) {
        f20182a.execute(new Runnable() { // from class: com.baidu.mapframework.nirvana.network.NetworkManager.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } catch (Exception e10) {
                    Utils.loge("NetworkManager executeTask exception", e10);
                }
            }
        });
    }

    public static Future executeCallble(Module module, Callable callable, ScheduleConfig scheduleConfig) {
        try {
            return f20182a.submit(callable);
        } catch (Exception unused) {
            return new FutureTask(new Callable() { // from class: com.baidu.mapframework.nirvana.network.NetworkManager.2
                @Override // java.util.concurrent.Callable
                public Object call() throws Exception {
                    return null;
                }
            });
        }
    }

    public static void executeTask(Module module, final NetworkTask networkTask, ScheduleConfig scheduleConfig) {
        if (Utils.executeParamCheck(module, networkTask, scheduleConfig)) {
            NirvanaFramework.getMonitor().markSubmit(RecordType.NETWORK, networkTask, module, scheduleConfig);
            f20182a.execute(new Runnable() { // from class: com.baidu.mapframework.nirvana.network.NetworkManager.1
                @Override // java.lang.Runnable
                public void run() {
                    NirvanaFramework.getMonitor().markRunning(networkTask);
                    try {
                        networkTask.f20185c.run();
                    } catch (Exception e10) {
                        Utils.loge("NetworkManager executeTask exception", e10);
                        ExceptionCallback exceptionCallback = networkTask.getExceptionCallback();
                        if (exceptionCallback != null) {
                            exceptionCallback.onException(e10);
                        } else {
                            NirvanaFramework.onUncaughtException("NetworkManager", e10);
                        }
                    }
                    NirvanaFramework.getMonitor().markFinish(networkTask);
                }
            });
        }
    }

    public static ExecutorService getAppNetworkThreadPool() {
        return f20182a;
    }
}
