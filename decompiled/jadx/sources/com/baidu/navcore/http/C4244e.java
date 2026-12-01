package com.baidu.navcore.http;

import android.os.Message;
import com.baidu.mapframework.nirvana.NirvanaFramework;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.monitor.RecordType;
import com.baidu.mapframework.nirvana.schedule.DataTaskType;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;
import com.baidu.mapframework.nirvana.schedule.ScheduleTag;
import com.baidu.navisdk.util.worker.loop.InterfaceC7430e;

/* JADX INFO: renamed from: com.baidu.navcore.http.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4244e implements InterfaceC7430e {

    /* JADX INFO: renamed from: a */
    private Module f20964a = Module.NAV_MODULE;

    /* JADX INFO: renamed from: b */
    private ScheduleConfig f20965b = new ScheduleConfig(DataTaskType.forUpdateData(), ScheduleTag.NULL);

    @Override // com.baidu.navisdk.util.worker.loop.InterfaceC7430e
    /* JADX INFO: renamed from: a */
    public void mo18727a(Runnable runnable) {
        NirvanaFramework.getLooperBuffer().run(runnable);
    }

    @Override // com.baidu.navisdk.util.worker.loop.InterfaceC7430e
    /* JADX INFO: renamed from: b */
    public void mo18728b(Message message) {
        NirvanaFramework.getMonitor().markSubmit(RecordType.LOOPER, message, this.f20964a, this.f20965b);
    }

    @Override // com.baidu.navisdk.util.worker.loop.InterfaceC7430e
    /* JADX INFO: renamed from: c */
    public void mo18729c(Message message) {
        NirvanaFramework.getMonitor().markFinish(message);
    }

    @Override // com.baidu.navisdk.util.worker.loop.InterfaceC7430e
    /* JADX INFO: renamed from: a */
    public void mo18726a(Message message) {
        NirvanaFramework.getMonitor().markRunning(message);
    }
}
