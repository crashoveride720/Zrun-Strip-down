package com.baidu.navcore.http;

import com.baidu.mapframework.nirvana.concurrent.ConcurrentCallable;
import com.baidu.mapframework.nirvana.concurrent.ConcurrentManager;
import com.baidu.mapframework.nirvana.concurrent.ConcurrentTask;
import com.baidu.mapframework.nirvana.concurrent.QueueToken;
import com.baidu.mapframework.nirvana.looper.LooperManager;
import com.baidu.mapframework.nirvana.looper.LooperTask;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.schedule.DataTaskType;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;
import com.baidu.mapframework.nirvana.schedule.ScheduleTag;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7419d;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7420e;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.baidu.navcore.http.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4245f extends AbstractC7419d {

    /* JADX INFO: renamed from: c */
    private Module f20966c;

    /* JADX INFO: renamed from: d */
    private QueueToken f20967d;

    /* JADX INFO: renamed from: e */
    private Map<Integer, WeakReference<LooperTask>> f20968e;

    /* JADX INFO: renamed from: com.baidu.navcore.http.f$a */
    public class a extends ConcurrentTask {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC7421f f20969d;

        public a(C4245f c4245f, AbstractC7421f abstractC7421f) {
            this.f20969d = abstractC7421f;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC7421f abstractC7421f = this.f20969d;
            if (abstractC7421f != null) {
                try {
                    abstractC7421f.call();
                } catch (Exception e10) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "quenetask:" + this.f20969d.getTaskName() + " - execute ex. ex=" + e10.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navcore.http.f$b */
    public class b extends LooperTask {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ AbstractC7421f f20970f;

        public b(C4245f c4245f, AbstractC7421f abstractC7421f) {
            this.f20970f = abstractC7421f;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC7421f abstractC7421f = this.f20970f;
            if (abstractC7421f != null) {
                try {
                    abstractC7421f.call();
                } catch (Exception e10) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "mianthreadtask:" + this.f20970f.getTaskName() + " - execute ex. ex=" + e10.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navcore.http.f$c */
    public static class c<K, T> extends ConcurrentCallable<T> {

        /* JADX INFO: renamed from: d */
        private AbstractCallableC7422g<K, T> f20971d;

        public c(AbstractCallableC7422g<K, T> abstractCallableC7422g) {
            this.f20971d = abstractCallableC7422g;
        }

        @Override // java.util.concurrent.Callable
        public T call() {
            AbstractCallableC7422g<K, T> abstractCallableC7422g = this.f20971d;
            if (abstractCallableC7422g == null) {
                return null;
            }
            try {
                return abstractCallableC7422g.call();
            } catch (Exception e10) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "concurrenttask:" + this.f20971d.getTaskName() + " - execute ex. ex=" + e10.getMessage());
                return null;
            }
        }
    }

    public C4245f() {
        Module module = Module.NAV_MODULE;
        this.f20966c = module;
        this.f20967d = ConcurrentManager.obtainTaskQueue(module);
        this.f20968e = new ConcurrentHashMap();
    }

    @Override // com.baidu.navisdk.util.worker.AbstractC7419d, com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> boolean mo18733a(AbstractCallableC7422g<K, T> abstractCallableC7422g, boolean z10) {
        boolean zMo18733a = super.mo18733a(abstractCallableC7422g, z10);
        if (abstractCallableC7422g != null) {
            LogUtil.m37974e(AbstractCallableC7422g.TAG, "cancelTask() taskid=" + abstractCallableC7422g.hashCode());
            if (this.f20968e.containsKey(Integer.valueOf(abstractCallableC7422g.hashCode()))) {
                WeakReference<LooperTask> weakReference = this.f20968e.get(Integer.valueOf(abstractCallableC7422g.hashCode()));
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().cancel();
                    this.f20968e.remove(Integer.valueOf(abstractCallableC7422g.hashCode()));
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "cancelTask() cancel ok in base.");
                }
            } else {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "cancelTask() not found in base queue.");
            }
        }
        LogUtil.m37974e(AbstractCallableC7422g.TAG, "cancelTask() superRet=" + zMo18733a);
        return zMo18733a;
    }

    @Override // com.baidu.navisdk.util.worker.AbstractC7419d, com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: b */
    public <K, T> void mo18734b(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e) {
        a aVar = new a(this, abstractC7421f);
        aVar.setQueueToken(this.f20967d);
        ConcurrentManager.executeTask(this.f20966c, aVar, m18730a(c7420e));
    }

    @Override // com.baidu.navisdk.util.worker.AbstractC7419d, com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> void mo18732a(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e) {
        if (abstractC7421f == null) {
            return;
        }
        b bVar = new b(this, abstractC7421f);
        this.f20968e.put(Integer.valueOf(abstractC7421f.hashCode()), new WeakReference<>(bVar));
        LooperManager.executeTask(this.f20966c, bVar, m18730a(c7420e));
    }

    @Override // com.baidu.navisdk.util.worker.AbstractC7419d, com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> Future<?> mo18731a(AbstractCallableC7422g<K, T> abstractCallableC7422g, C7420e c7420e) {
        if (!m39128b(abstractCallableC7422g)) {
            return null;
        }
        FutureTask futureTaskSubmitTask = ConcurrentManager.submitTask(this.f20966c, new c(abstractCallableC7422g), m18730a(c7420e));
        if (futureTaskSubmitTask != null) {
            this.f35596a.put(abstractCallableC7422g, futureTaskSubmitTask);
        }
        return futureTaskSubmitTask;
    }

    /* JADX INFO: renamed from: a */
    private ScheduleConfig m18730a(C7420e c7420e) {
        DataTaskType dataTaskTypeForUpdateData;
        ScheduleTag scheduleTag;
        if (c7420e == null) {
            return new ScheduleConfig(DataTaskType.forUpdateData(), ScheduleTag.NULL);
        }
        switch (c7420e.f35601a) {
            case 200:
                dataTaskTypeForUpdateData = DataTaskType.forUpdateData();
                break;
            case 201:
                dataTaskTypeForUpdateData = DataTaskType.forDownload();
                break;
            case 202:
                dataTaskTypeForUpdateData = DataTaskType.forStatictics();
                break;
            default:
                dataTaskTypeForUpdateData = DataTaskType.forUpdateData();
                break;
        }
        if (c7420e.f35602b != 1) {
            scheduleTag = ScheduleTag.NULL;
        } else {
            scheduleTag = ScheduleTag.SETUP;
        }
        if (dataTaskTypeForUpdateData != null && scheduleTag != null) {
            return new ScheduleConfig(dataTaskTypeForUpdateData, scheduleTag);
        }
        return new ScheduleConfig(DataTaskType.forUpdateData(), ScheduleTag.NULL);
    }
}
