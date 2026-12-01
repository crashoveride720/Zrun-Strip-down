package com.baidu.mapframework.nirvana.concurrent;

import com.baidu.mapframework.nirvana.ExceptionCallback;
import com.baidu.mapframework.nirvana.NirvanaExecutors;
import com.baidu.mapframework.nirvana.NirvanaFramework;
import com.baidu.mapframework.nirvana.Utils;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.monitor.RecordType;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;
import com.baidu.mapframework.nirvana.schedule.UITaskType;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class ConcurrentManager {

    /* JADX INFO: renamed from: a */
    private static final ExecutorService f20120a = NirvanaExecutors.defaultThreadPool();

    /* JADX INFO: renamed from: b */
    private static final ExecutorService f20121b = NirvanaExecutors.newCachedThreadPool("ConcurrentManager.UI.worker");

    /* JADX INFO: renamed from: c */
    private static final ScheduledThreadPoolExecutor f20122c = NirvanaExecutors.newScheduledThreadPool("ConcurrentManager.SCHEDULE.worker", 1);

    /* JADX INFO: renamed from: a */
    private static boolean m17396a(ScheduleConfig scheduleConfig) {
        try {
            return scheduleConfig.getType() instanceof UITaskType;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void executeTask(Module module, ConcurrentTask concurrentTask, ScheduleConfig scheduleConfig) {
        if (Utils.executeParamCheck(module, concurrentTask, scheduleConfig)) {
            NirvanaFramework.getMonitor().markSubmit(RecordType.CONCURRENT, concurrentTask, module, scheduleConfig);
            Runnable runnableM17395a = m17395a(concurrentTask, concurrentTask.getExceptionCallback(), scheduleConfig);
            if (concurrentTask.m17398a() != null) {
                concurrentTask.m17398a().m17399a().m17397a(runnableM17395a);
            } else if (m17396a(scheduleConfig)) {
                f20121b.execute(runnableM17395a);
            } else {
                f20120a.execute(runnableM17395a);
            }
        }
    }

    public static QueueToken obtainSingleTaskQueue(Module module) {
        return new QueueToken(new ConcurrentQueueRunner(NirvanaExecutors.newFixedThreadPool(module.name(), 1)));
    }

    public static QueueToken obtainTaskQueue(Module module) {
        return new QueueToken(new ConcurrentQueueRunner(f20120a));
    }

    public static void scheduleTask(Module module, ScheduleTask scheduleTask, ScheduleConfig scheduleConfig) {
        if (Utils.executeParamCheck(module, scheduleTask, scheduleConfig)) {
            NirvanaFramework.getMonitor().markSubmit(RecordType.CONCURRENT, scheduleTask, module, scheduleConfig);
            f20122c.schedule(m17395a(scheduleTask, scheduleTask.getExceptionCallback(), scheduleConfig), scheduleTask.getDelay(), TimeUnit.MILLISECONDS);
        }
    }

    public static <T> FutureTask submitTask(Module module, ConcurrentCallable<T> concurrentCallable, ScheduleConfig scheduleConfig) {
        if (!Utils.executeParamCheck(module, concurrentCallable, scheduleConfig)) {
            return new FutureTask(new Callable<T>() { // from class: com.baidu.mapframework.nirvana.concurrent.ConcurrentManager.1
                @Override // java.util.concurrent.Callable
                public T call() throws Exception {
                    return null;
                }
            });
        }
        FutureTask futureTask = new FutureTask(concurrentCallable);
        NirvanaFramework.getMonitor().markSubmit(RecordType.CONCURRENT, futureTask, module, scheduleConfig);
        Runnable runnableM17395a = m17395a(futureTask, concurrentCallable.getExceptionCallback(), scheduleConfig);
        if (concurrentCallable.m17394a() != null) {
            concurrentCallable.m17394a().m17399a().m17397a(runnableM17395a);
            return futureTask;
        }
        if (m17396a(scheduleConfig)) {
            f20121b.execute(runnableM17395a);
            return futureTask;
        }
        f20120a.execute(runnableM17395a);
        return futureTask;
    }

    /* JADX INFO: renamed from: a */
    private static Runnable m17395a(final Runnable runnable, final ExceptionCallback exceptionCallback, final ScheduleConfig scheduleConfig) {
        return new Runnable() { // from class: com.baidu.mapframework.nirvana.concurrent.ConcurrentManager.2
            @Override // java.lang.Runnable
            public void run() {
                NirvanaFramework.getMonitor().markRunning(runnable);
                try {
                    if (scheduleConfig.isLifecycleActive()) {
                        runnable.run();
                    }
                } catch (Exception e10) {
                    ExceptionCallback exceptionCallback2 = exceptionCallback;
                    if (exceptionCallback2 != null) {
                        exceptionCallback2.onException(e10);
                    } else {
                        NirvanaFramework.onUncaughtException("ConcurrentManager", e10);
                    }
                }
                NirvanaFramework.getMonitor().markFinish(runnable);
            }
        };
    }
}
