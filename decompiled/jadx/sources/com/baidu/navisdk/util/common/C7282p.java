package com.baidu.navisdk.util.common;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.p */
/* JADX INFO: loaded from: classes3.dex */
public class C7282p {

    /* JADX INFO: renamed from: d */
    private static final String f34805d = "p";

    /* JADX INFO: renamed from: e */
    private static C7282p f34806e;

    /* JADX INFO: renamed from: a */
    private List<b> f34807a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private HandlerThread f34808b = null;

    /* JADX INFO: renamed from: c */
    private Handler f34809c = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.p$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                for (int size = C7282p.this.f34807a.size() - 1; size >= 0 && size < C7282p.this.f34807a.size() && C7282p.this.f34807a.get(size) != null; size--) {
                    b bVar = (b) C7282p.this.f34807a.get(size);
                    if (bVar.m38207b(message.what)) {
                        try {
                            bVar.mo20556a(message);
                        } catch (Exception e10) {
                            if (LogUtil.LOGGABLE) {
                                e10.printStackTrace();
                            }
                            LogUtil.printException(C7282p.f34805d, e10);
                        }
                    }
                }
            } catch (Exception e11) {
                if (LogUtil.LOGGABLE) {
                    e11.printStackTrace();
                }
                LogUtil.m37975f(C7282p.f34805d, "ex=" + e11.getMessage());
            }
        }
    }

    public C7282p(String str) {
        m38196a(str);
    }

    /* JADX INFO: renamed from: d */
    public static C7282p m38198d() {
        if (f34806e == null) {
            synchronized (C7282p.class) {
                try {
                    if (f34806e == null) {
                        f34806e = new C7282p("CommonHandlerThread");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f34806e;
    }

    /* JADX INFO: renamed from: a */
    public void m38201a(b bVar) {
        if (bVar == null || this.f34807a.contains(bVar)) {
            return;
        }
        bVar.mo20555a();
        this.f34807a.add(bVar);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f34805d, "registerCallback.cbname=" + bVar.mo22646b());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38204b(b bVar) {
        if (bVar == null || !this.f34807a.contains(bVar)) {
            return;
        }
        this.f34807a.remove(bVar);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f34805d, "unregisterCallback.cbname=" + bVar.mo22646b());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.p$b */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        private Set<Integer> f34811a = new HashSet();

        /* JADX INFO: renamed from: a */
        public abstract void mo20555a();

        /* JADX INFO: renamed from: a */
        public final void m38206a(int i10) {
            this.f34811a.add(Integer.valueOf(i10));
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo20556a(Message message);

        /* JADX INFO: renamed from: b */
        public final boolean m38207b(int i10) {
            return this.f34811a.contains(Integer.valueOf(i10));
        }

        /* JADX INFO: renamed from: b */
        public String mo22646b() {
            return "default";
        }
    }

    /* JADX INFO: renamed from: b */
    public Looper m38203b() {
        HandlerThread handlerThread = this.f34808b;
        if (handlerThread == null) {
            return null;
        }
        return handlerThread.getLooper();
    }

    /* JADX INFO: renamed from: b */
    public boolean m38205b(int i10) {
        return m38202a(i10, 0, 0, null, 0L);
    }

    /* JADX INFO: renamed from: a */
    public Handler m38199a() {
        return this.f34809c;
    }

    /* JADX INFO: renamed from: a */
    public void m38200a(int i10) {
        Handler handler = this.f34809c;
        if (handler == null || !handler.hasMessages(i10)) {
            return;
        }
        this.f34809c.removeMessages(i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m38202a(int i10, int i11, int i12, Object obj, long j10) {
        Handler handler = this.f34809c;
        if (handler == null) {
            LogUtil.m37974e(f34805d, "warning: sendMessage() handler is null.");
            return false;
        }
        Message messageObtainMessage = handler.obtainMessage(i10);
        messageObtainMessage.arg1 = i11;
        messageObtainMessage.arg2 = i12;
        if (obj != null) {
            messageObtainMessage.obj = obj;
        }
        Handler handler2 = this.f34809c;
        if (j10 <= 0) {
            handler2.sendMessage(messageObtainMessage);
            return true;
        }
        handler2.sendMessageDelayed(messageObtainMessage, j10);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m38196a(String str) {
        if (this.f34808b != null) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread(str);
        this.f34808b = handlerThread;
        handlerThread.start();
        this.f34809c = new a(this.f34808b.getLooper());
    }
}
