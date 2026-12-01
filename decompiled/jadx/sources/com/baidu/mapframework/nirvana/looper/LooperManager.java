package com.baidu.mapframework.nirvana.looper;

import android.os.Handler;
import android.os.Looper;
import com.baidu.mapframework.nirvana.ExceptionCallback;
import com.baidu.mapframework.nirvana.NirvanaFramework;
import com.baidu.mapframework.nirvana.Utils;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.monitor.RecordType;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;

/* JADX INFO: loaded from: classes2.dex */
public class LooperManager {

    /* JADX INFO: renamed from: a */
    private static final Handler f20150a;

    /* JADX INFO: renamed from: b */
    private static final IdleRunner f20151b;

    static {
        Handler handler = new Handler(Looper.getMainLooper());
        f20150a = handler;
        f20151b = new IdleRunner(handler);
    }

    /* JADX INFO: renamed from: a */
    private static Runnable m17417a(final BaseLooperTask baseLooperTask, final ScheduleConfig scheduleConfig) {
        return new Runnable() { // from class: com.baidu.mapframework.nirvana.looper.LooperManager.3
            @Override // java.lang.Runnable
            public void run() {
                NirvanaFramework.getLooperBuffer().run(new Runnable() { // from class: com.baidu.mapframework.nirvana.looper.LooperManager.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NirvanaFramework.getMonitor().markRunning(baseLooperTask);
                        try {
                            if (!baseLooperTask.isCancel() && scheduleConfig.isLifecycleActive()) {
                                baseLooperTask.run();
                            }
                        } catch (Exception e10) {
                            ExceptionCallback exceptionCallback = baseLooperTask.getExceptionCallback();
                            if (exceptionCallback != null) {
                                exceptionCallback.onException(e10);
                            } else {
                                NirvanaFramework.onUncaughtException("LooperManager", e10);
                            }
                        }
                        NirvanaFramework.getMonitor().markFinish(baseLooperTask);
                    }
                });
            }
        };
    }

    public static DiscreteQueueToken createDiscreteQueue(Module module) {
        return new DiscreteQueueToken(new DiscreteRunner(f20150a));
    }

    public static void destroyDiscreteQueue(DiscreteQueueToken discreteQueueToken) {
        discreteQueueToken.m17401a().m17402a();
    }

    public static void executeTask(Module module, LooperTask looperTask, ScheduleConfig scheduleConfig) {
        if (Utils.executeParamCheck(module, looperTask, scheduleConfig)) {
            NirvanaFramework.getMonitor().markSubmit(RecordType.LOOPER, looperTask, module, scheduleConfig);
            final Runnable runnableM17417a = m17417a(looperTask, scheduleConfig);
            looperTask.m17400a(new Runnable() { // from class: com.baidu.mapframework.nirvana.looper.LooperManager.1
                @Override // java.lang.Runnable
                public void run() {
                    LooperManager.f20150a.removeCallbacks(runnableM17417a);
                }
            });
            f20150a.postDelayed(runnableM17417a, looperTask.getDelay());
        }
    }

    public static void executeTaskDiscreted(Module module, DiscreteQueueToken discreteQueueToken, DiscreteLooperTask discreteLooperTask, ScheduleConfig scheduleConfig) {
        if (!Utils.executeParamCheck(module, discreteLooperTask, scheduleConfig) || discreteQueueToken == null) {
            return;
        }
        discreteLooperTask.appendDescription("executeTaskDiscreted");
        discreteLooperTask.appendDescription("DiscreteQueueToken " + discreteQueueToken.hashCode());
        NirvanaFramework.getMonitor().markSubmit(RecordType.LOOPER, discreteLooperTask, module, scheduleConfig);
        discreteQueueToken.m17401a().m17403a(m17417a(discreteLooperTask, scheduleConfig));
    }

    public static void executeTaskWhenIdle(Module module, DiscreteLooperTask discreteLooperTask, ScheduleConfig scheduleConfig) {
        if (Utils.executeParamCheck(module, discreteLooperTask, scheduleConfig)) {
            discreteLooperTask.appendDescription("executeTaskWhenIdle");
            NirvanaFramework.getMonitor().markSubmit(RecordType.LOOPER, discreteLooperTask, module, scheduleConfig);
            f20151b.m17406a(m17417a(discreteLooperTask, scheduleConfig));
        }
    }

    public static void executeTask(Module module, LooperTask looperTask, int i10, ScheduleConfig scheduleConfig) {
        if (Utils.executeParamCheck(module, looperTask, scheduleConfig)) {
            NirvanaFramework.getMonitor().markSubmit(RecordType.LOOPER, looperTask, module, scheduleConfig);
            final Runnable runnableM17417a = m17417a(looperTask, scheduleConfig);
            looperTask.m17400a(new Runnable() { // from class: com.baidu.mapframework.nirvana.looper.LooperManager.2
                @Override // java.lang.Runnable
                public void run() {
                    LooperManager.f20150a.removeCallbacks(runnableM17417a);
                }
            });
            f20150a.postDelayed(runnableM17417a, i10);
        }
    }
}
