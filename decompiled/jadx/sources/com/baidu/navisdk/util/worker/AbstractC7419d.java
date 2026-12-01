package com.baidu.navisdk.util.worker;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7419d implements InterfaceC7423h {

    /* JADX INFO: renamed from: a */
    protected Map<AbstractCallableC7422g<?, ?>, Future<?>> f35596a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private Handler f35597b = new a(C7282p.m38198d().m38203b());

    /* JADX INFO: renamed from: com.baidu.navisdk.util.worker.d$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            Object obj2;
            Object obj3;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "handleMessage() what=hashcode=" + message.what);
            }
            int i10 = message.arg1;
            if (i10 == 1 && (obj3 = message.obj) != null && (obj3 instanceof b)) {
                b bVar = (b) obj3;
                AbstractC7419d.this.mo18731a((AbstractCallableC7422g) bVar.f35599a, bVar.f35600b);
                return;
            }
            if (i10 == 2 && (obj2 = message.obj) != null && (obj2 instanceof b)) {
                b bVar2 = (b) obj2;
                AbstractC7419d.this.mo18732a((AbstractC7421f) bVar2.f35599a, bVar2.f35600b);
            } else if (i10 == 3 && (obj = message.obj) != null && (obj instanceof b)) {
                b bVar3 = (b) obj;
                AbstractC7419d.this.mo18734b((AbstractC7421f) bVar3.f35599a, bVar3.f35600b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.worker.d$b */
    public static class b<K, T> {

        /* JADX INFO: renamed from: a */
        public AbstractCallableC7422g<K, T> f35599a;

        /* JADX INFO: renamed from: b */
        public C7420e f35600b;

        public b(AbstractCallableC7422g<K, T> abstractCallableC7422g, C7420e c7420e) {
            this.f35599a = abstractCallableC7422g;
            this.f35600b = c7420e;
        }
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public abstract <K, T> Future<?> mo18731a(AbstractCallableC7422g<K, T> abstractCallableC7422g, C7420e c7420e);

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public abstract <K, T> void mo18732a(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e);

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> boolean mo18733a(AbstractCallableC7422g<K, T> abstractCallableC7422g, boolean z10) {
        boolean z11 = false;
        if (abstractCallableC7422g == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "cancelTask() return for the task is null.");
            }
            return false;
        }
        boolean z12 = LogUtil.LOGGABLE;
        if (z12 && z12) {
            LogUtil.m37974e(AbstractCallableC7422g.TAG, "cancelTask() task.hashcode=" + abstractCallableC7422g.hashCode());
        }
        boolean z13 = true;
        try {
            abstractCallableC7422g.isCancelled = true;
            if (this.f35597b.hasMessages(abstractCallableC7422g.hashCode())) {
                this.f35597b.removeMessages(abstractCallableC7422g.hashCode());
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "cancelTask() find in messages queue. task.hashcode=" + abstractCallableC7422g.hashCode() + " taskName:" + abstractCallableC7422g.getTaskName());
                }
            } else {
                z13 = false;
            }
            if (this.f35596a.containsKey(abstractCallableC7422g)) {
                boolean zCancel = this.f35596a.remove(abstractCallableC7422g).cancel(z10);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "cancelTask() find in taskFutures. task.hashcode=" + abstractCallableC7422g.hashCode() + " taskName:" + abstractCallableC7422g.getTaskName());
                }
                z11 = zCancel;
            } else {
                z11 = z13;
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(AbstractCallableC7422g.TAG, "cancelTask() taskName=" + abstractCallableC7422g.getTaskName() + ", isCancelOK=" + z11);
        }
        return z11;
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: b */
    public <K, T> void mo39125b(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e, long j10) {
        if (abstractC7421f == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "submitNormalTaskDelay() task is null !!!");
                return;
            }
            return;
        }
        b bVar = new b(abstractC7421f, c7420e);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(AbstractCallableC7422g.TAG, "submitNormalTaskDelay() what=hashcode=" + abstractC7421f.hashCode());
        }
        Message messageObtainMessage = this.f35597b.obtainMessage(abstractC7421f.hashCode());
        messageObtainMessage.arg1 = 1;
        messageObtainMessage.obj = bVar;
        this.f35597b.sendMessageDelayed(messageObtainMessage, j10);
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: c */
    public <K, T> void mo39127c(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e, long j10) {
        if (abstractC7421f == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "submitQueneTaskDelay() task is null !!!");
                return;
            }
            return;
        }
        b bVar = new b(abstractC7421f, c7420e);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(AbstractCallableC7422g.TAG, "submitQueneTaskDelay() what=hashcode=" + abstractC7421f.hashCode() + " taskName:" + abstractC7421f.getTaskName());
        }
        Message messageObtainMessage = this.f35597b.obtainMessage(abstractC7421f.hashCode());
        messageObtainMessage.arg1 = 3;
        messageObtainMessage.obj = bVar;
        this.f35597b.sendMessageDelayed(messageObtainMessage, j10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m39128b(AbstractCallableC7422g<?, ?> abstractCallableC7422g) {
        if (abstractCallableC7422g == null) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            LogUtil.m37974e(AbstractCallableC7422g.TAG, "checkTask() task is null.");
            return false;
        }
        if (!LogUtil.LOGGABLE) {
            return true;
        }
        LogUtil.m37974e(AbstractCallableC7422g.TAG, "checkTask() taskname=" + abstractCallableC7422g.getTaskName());
        return true;
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: b */
    public <K, T> void mo18734b(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e) {
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: c */
    public <K, T> void mo39126c(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e) {
        mo18731a((AbstractCallableC7422g) abstractC7421f, c7420e);
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> void mo39123a(AbstractC7417b<K, T> abstractC7417b, C7420e c7420e) {
        mo18731a((AbstractCallableC7422g) abstractC7417b, c7420e);
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> void mo39124a(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e, long j10) {
        if (abstractC7421f == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "submitMainThreadTaskDelay() task is null !!!");
                return;
            }
            return;
        }
        b bVar = new b(abstractC7421f, c7420e);
        Message messageObtainMessage = this.f35597b.obtainMessage(abstractC7421f.hashCode());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(AbstractCallableC7422g.TAG, "submitMainThreadTaskDelay() what=hashcode=" + abstractC7421f.hashCode() + " taskName" + abstractC7421f.getTaskName());
        }
        messageObtainMessage.arg1 = 2;
        messageObtainMessage.obj = bVar;
        this.f35597b.sendMessageDelayed(messageObtainMessage, j10);
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    @Deprecated
    /* JADX INFO: renamed from: a */
    public <K, T> Future<?> mo39122a(AbstractCallableC7422g<K, T> abstractCallableC7422g) {
        if (abstractCallableC7422g == null || !this.f35596a.containsKey(abstractCallableC7422g)) {
            return null;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.printCallStack();
        }
        return this.f35596a.remove(abstractCallableC7422g);
    }
}
