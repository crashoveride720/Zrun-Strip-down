package com.baidu.mapframework.nirvana.looper;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.mapframework.nirvana.ExceptionCallback;
import com.baidu.mapframework.nirvana.NirvanaFramework;
import com.baidu.mapframework.nirvana.Utils;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.monitor.RecordType;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MainLooperHandler extends Handler {

    /* JADX INFO: renamed from: a */
    private final Module f20158a;

    /* JADX INFO: renamed from: b */
    private final ScheduleConfig f20159b;

    /* JADX INFO: renamed from: c */
    private ExceptionCallback f20160c;

    public MainLooperHandler(Module module, ScheduleConfig scheduleConfig) {
        super(Looper.getMainLooper());
        this.f20158a = module;
        this.f20159b = scheduleConfig;
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }

    public ExceptionCallback getExceptionCallback() {
        return this.f20160c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        final Message messageObtain = Message.obtain();
        messageObtain.copyFrom(message);
        NirvanaFramework.getLooperBuffer().run(new Runnable() { // from class: com.baidu.mapframework.nirvana.looper.MainLooperHandler.1
            @Override // java.lang.Runnable
            public void run() {
                NirvanaFramework.getMonitor().markRunning(messageObtain);
                try {
                    MainLooperHandler.this.onMessage(messageObtain);
                } catch (Exception e10) {
                    Utils.loge("MainLooperHandler handleMessage exception", e10);
                    if (MainLooperHandler.this.f20160c != null) {
                        MainLooperHandler.this.f20160c.onException(e10);
                    }
                }
                NirvanaFramework.getMonitor().markFinish(messageObtain);
                messageObtain.recycle();
            }
        });
    }

    public abstract void onMessage(Message message);

    @Override // android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j10) {
        NirvanaFramework.getMonitor().markSubmit(RecordType.LOOPER, message, this.f20158a, this.f20159b);
        return super.sendMessageAtTime(message, j10);
    }

    public void setExceptionCallback(ExceptionCallback exceptionCallback) {
        this.f20160c = exceptionCallback;
    }
}
