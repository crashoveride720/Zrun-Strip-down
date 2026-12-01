package com.jieli.jl_rcsp.tool;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p057b.C3582i;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.NotificationMsg;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd;
import com.jieli.jl_rcsp.model.device.MessageInfo;
import com.jieli.jl_rcsp.task.SimpleTaskListener;
import com.jieli.jl_rcsp.task.smallfile.AddFileTask;
import com.jieli.jl_rcsp.task.smallfile.DeleteFileTask;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class SyncMessageTask extends Thread {

    /* JADX INFO: renamed from: i */
    public static final String f65298i = "SyncMessageTask";

    /* JADX INFO: renamed from: a */
    public final RcspOpImpl f65299a;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue<SyncTask> f65300b;

    /* JADX INFO: renamed from: c */
    public final ThreadStateListener f65301c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f65302d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f65303e;

    /* JADX INFO: renamed from: f */
    public boolean f65304f;

    /* JADX INFO: renamed from: g */
    public boolean f65305g;

    /* JADX INFO: renamed from: h */
    public final Map<String, Short> f65306h;

    public static class SyncTask {

        /* JADX INFO: renamed from: a */
        public final int f65321a;

        /* JADX INFO: renamed from: b */
        public final NotificationMsg f65322b;

        /* JADX INFO: renamed from: c */
        public final OnWatchOpCallback<Boolean> f65323c;

        public SyncTask(int i10, NotificationMsg notificationMsg, OnWatchOpCallback<Boolean> onWatchOpCallback) {
            this.f65321a = i10;
            this.f65322b = notificationMsg;
            this.f65323c = onWatchOpCallback;
        }

        public OnWatchOpCallback<Boolean> getCallback() {
            return this.f65323c;
        }

        public NotificationMsg getMessage() {
            return this.f65322b;
        }

        public int getTaskOp() {
            return this.f65321a;
        }

        public String toString() {
            return "SyncTask{taskOp=" + this.f65321a + ", message=" + this.f65322b + ", callback=" + this.f65323c + '}';
        }
    }

    public SyncMessageTask(RcspOpImpl rcspOpImpl, ThreadStateListener threadStateListener) {
        super(f65298i);
        this.f65300b = new LinkedBlockingQueue<>();
        this.f65306h = new HashMap();
        if (rcspOpImpl == null) {
            C3582i.m15514a("RcspOpImpl can not be null.");
            throw null;
        }
        this.f65299a = rcspOpImpl;
        this.f65301c = threadStateListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m62748a(NotificationMsg notificationMsg, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (notificationMsg == null) {
            return;
        }
        if (this.f65299a.getDeviceInfo() == null) {
            this.f65300b.clear();
            return;
        }
        JL_Log.m62990i(f65298i, "pushMessageInfo", "" + notificationMsg);
        byte[] bArrBeanToData = new MessageInfo(notificationMsg.getAppName(), notificationMsg.getFlag(), notificationMsg.getTitle(), notificationMsg.getContent(), notificationMsg.getTime()).beanToData();
        if (bArrBeanToData.length <= 240) {
            m62747a(0, bArrBeanToData, onWatchOpCallback);
            return;
        }
        int length = bArrBeanToData.length / 240;
        if (bArrBeanToData.length % 240 != 0) {
            length++;
        }
        int length2 = 0;
        for (final int i10 = length - 1; i10 >= 0; i10--) {
            int length3 = bArrBeanToData.length - length2;
            if (length3 <= 0) {
                return;
            }
            byte[] bArr = length3 > 240 ? new byte[240] : new byte[length3];
            System.arraycopy(bArrBeanToData, length2, bArr, 0, bArr.length);
            length2 += bArr.length;
            m62747a(i10, bArr, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.1
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                    if (onWatchOpCallback2 != null) {
                        onWatchOpCallback2.onFailed(baseError);
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    OnWatchOpCallback onWatchOpCallback2;
                    if (i10 != 0 || (onWatchOpCallback2 = onWatchOpCallback) == null) {
                        return;
                    }
                    onWatchOpCallback2.onSuccess(Boolean.TRUE);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62751b(final NotificationMsg notificationMsg, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (notificationMsg == null) {
            return;
        }
        if (this.f65299a.getDeviceInfo() == null) {
            this.f65300b.clear();
            return;
        }
        this.f65305g = true;
        final AddFileTask addFileTask = new AddFileTask(this.f65299a, new AddFileTask.Param((byte) 6, new MessageInfo(notificationMsg.getAppName(), notificationMsg.getFlag(), notificationMsg.getTitle(), notificationMsg.getContent(), notificationMsg.getTime()).beanToData()));
        addFileTask.setListener(new SimpleTaskListener() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.4
            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onCancel(int i10) {
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(new BaseError(4098, "User cancel. reason : " + i10));
                }
            }

            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onError(int i10, String str) {
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(new BaseError(i10, str));
                }
            }

            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onFinish() {
                SyncMessageTask syncMessageTask = SyncMessageTask.this;
                syncMessageTask.m62749a(syncMessageTask.m62746a(notificationMsg.getAppName(), notificationMsg.getTime()), addFileTask.getFile().f65266id);
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onSuccess(Boolean.TRUE);
                }
            }
        });
        addFileTask.start();
        if (this.f65305g) {
            m62750b();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m62754c(NotificationMsg notificationMsg, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (this.f65299a.getDeviceInfo() == null) {
            this.f65300b.clear();
            return;
        }
        this.f65305g = true;
        RcspOpImpl rcspOpImpl = this.f65299a;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildRemoveMessageCmd(new PushInfoDataToDeviceCmd.RemoveMsg(notificationMsg.getAppName(), notificationMsg.getTime())), new BooleanRcspActionCallback("removeMessage", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.3
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                JL_Log.m62987e(SyncMessageTask.f65298i, "removeMessage", "onFailed ---> " + baseError);
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onSuccess(Boolean.TRUE);
                }
            }
        }));
        if (this.f65305g) {
            m62750b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m62755d(NotificationMsg notificationMsg, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        if (notificationMsg == null) {
            return;
        }
        if (this.f65299a.getDeviceInfo() == null) {
            this.f65300b.clear();
            return;
        }
        final String strM62746a = m62746a(notificationMsg.getAppName(), notificationMsg.getTime());
        Short shM62745a = m62745a(strM62746a);
        JL_Log.m62984d(f65298i, "removeMessageBySFT", "key = " + strM62746a + ", id = " + shM62745a);
        if (shM62745a == null) {
            return;
        }
        this.f65305g = true;
        DeleteFileTask deleteFileTask = new DeleteFileTask(this.f65299a, new DeleteFileTask.Param((byte) 6, shM62745a.shortValue()));
        deleteFileTask.setListener(new SimpleTaskListener() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.5
            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onCancel(int i10) {
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(new BaseError(4098, "Cancel operation. reason : " + i10));
                }
            }

            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onError(int i10, String str) {
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(new BaseError(i10, str));
                }
            }

            @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
            public void onFinish() {
                SyncMessageTask.this.m62752b(strM62746a);
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onSuccess(Boolean.TRUE);
                }
            }
        });
        deleteFileTask.start();
        if (this.f65305g) {
            m62750b();
        }
    }

    public void exit() {
        this.f65302d = false;
        m62753c();
    }

    public boolean isRunning() {
        return this.f65302d;
    }

    public void putNotification(SyncTask syncTask) {
        if (this.f65299a.isRcspInit()) {
            try {
                this.f65300b.put(syncTask);
                if (this.f65303e) {
                    this.f65303e = false;
                    m62753c();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f65302d = true;
        ThreadStateListener threadStateListener = this.f65301c;
        if (threadStateListener != null) {
            threadStateListener.onStart(getId());
        }
        synchronized (this.f65300b) {
            while (this.f65302d) {
                try {
                    this.f65303e = this.f65300b.isEmpty();
                    if (this.f65303e) {
                        m62750b();
                    } else {
                        SyncTask syncTaskPoll = this.f65300b.poll();
                        if (!this.f65299a.isRcspInit()) {
                            this.f65300b.clear();
                            this.f65302d = false;
                            return;
                        } else if (syncTaskPoll != null) {
                            boolean zIsContactsTransferBySmallFile = this.f65299a.getDeviceInfo().isContactsTransferBySmallFile();
                            if (syncTaskPoll.getTaskOp() == 0) {
                                if (zIsContactsTransferBySmallFile) {
                                    m62751b(syncTaskPoll.getMessage(), syncTaskPoll.getCallback());
                                } else {
                                    m62748a(syncTaskPoll.getMessage(), syncTaskPoll.getCallback());
                                }
                            } else if (zIsContactsTransferBySmallFile) {
                                m62755d(syncTaskPoll.getMessage(), syncTaskPoll.getCallback());
                            } else {
                                m62754c(syncTaskPoll.getMessage(), syncTaskPoll.getCallback());
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f65300b.clear();
            this.f65306h.clear();
            this.f65302d = false;
            this.f65303e = false;
            this.f65305g = false;
            ThreadStateListener threadStateListener2 = this.f65301c;
            if (threadStateListener2 != null) {
                threadStateListener2.onFinish(getId());
            }
            String str = f65298i;
            JL_Log.m62994w(str, str, "thread end");
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        super.start();
    }

    /* JADX INFO: renamed from: c */
    public final void m62753c() {
        synchronized (this.f65300b) {
            try {
                if (this.f65304f) {
                    this.f65300b.notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62750b() {
        synchronized (this.f65300b) {
            try {
                if (!this.f65304f) {
                    this.f65304f = true;
                    this.f65300b.wait();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.f65304f = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62752b(String str) {
        if (str != null) {
            this.f65306h.remove(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62747a(int i10, byte[] bArr, final OnWatchOpCallback<Boolean> onWatchOpCallback) {
        PushInfoDataToDeviceCmd.MessageData messageData = new PushInfoDataToDeviceCmd.MessageData(i10, bArr);
        this.f65305g = true;
        RcspOpImpl rcspOpImpl = this.f65299a;
        rcspOpImpl.sendRcspCommand(rcspOpImpl.getTargetDevice(), CommandBuilder.buildPushMessageInfoCmd(messageData), new BooleanRcspActionCallback("pushMessageInfo", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.tool.SyncMessageTask.2
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                JL_Log.m62987e(SyncMessageTask.f65298i, "pushMessageInfo", "onFailed ---> " + baseError);
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                JL_Log.m62984d(SyncMessageTask.f65298i, "pushMessageInfo", "" + bool);
                SyncMessageTask.this.f65305g = false;
                SyncMessageTask.this.m62753c();
                OnWatchOpCallback onWatchOpCallback2 = onWatchOpCallback;
                if (onWatchOpCallback2 != null) {
                    onWatchOpCallback2.onSuccess(Boolean.TRUE);
                }
            }
        }));
        if (this.f65305g) {
            m62750b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m62746a(String str, long j10) {
        return str + JNISearchConst.LAYER_ID_DIVIDER + j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m62749a(String str, short s10) {
        if (str != null) {
            this.f65306h.put(str, Short.valueOf(s10));
        }
    }

    /* JADX INFO: renamed from: a */
    public final Short m62745a(String str) {
        if (str == null) {
            return null;
        }
        return this.f65306h.get(str);
    }
}
