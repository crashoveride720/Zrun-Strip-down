package com.baidu.navisdk.debug;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.navisdk.debug.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4659e {

    /* JADX INFO: renamed from: d */
    private static final String f22250d = "e";

    /* JADX INFO: renamed from: a */
    private HandlerThread f22251a = null;

    /* JADX INFO: renamed from: b */
    private Handler f22252b = null;

    /* JADX INFO: renamed from: c */
    private List<b> f22253c = new ArrayList();

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.e$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                for (int size = C4659e.this.f22253c.size() - 1; size >= 0 && size < C4659e.this.f22253c.size() && C4659e.this.f22253c.get(size) != null; size--) {
                    b bVar = (b) C4659e.this.f22253c.get(size);
                    if (bVar.m20946b(message.what)) {
                        bVar.mo20851a(message);
                    }
                }
            } catch (Exception e10) {
                LogUtil.m37975f(C4659e.f22250d, "ex=" + e10.getMessage());
            }
        }
    }

    public C4659e(String str) {
        m20938a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m20941a(b bVar) {
        if (bVar == null || this.f22253c.contains(bVar)) {
            return;
        }
        bVar.mo20850a();
        this.f22253c.add(bVar);
        if (LogUtil.LOGGABLE) {
            Log.e(f22250d, "registerCallback.cbname=" + bVar.m20945b());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m20943b(b bVar) {
        if (bVar == null || !this.f22253c.contains(bVar)) {
            return;
        }
        this.f22253c.remove(bVar);
        if (LogUtil.LOGGABLE) {
            Log.e(f22250d, "unregisterCallback.cbname=" + bVar.m20945b());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.e$b */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        private Set<Integer> f22255a = new HashSet();

        /* JADX INFO: renamed from: a */
        public abstract void mo20850a();

        /* JADX INFO: renamed from: a */
        public final void m20944a(int i10) {
            this.f22255a.add(Integer.valueOf(i10));
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo20851a(Message message);

        /* JADX INFO: renamed from: b */
        public final boolean m20946b(int i10) {
            return this.f22255a.contains(Integer.valueOf(i10));
        }

        /* JADX INFO: renamed from: b */
        public String m20945b() {
            return "default";
        }
    }

    /* JADX INFO: renamed from: a */
    public Handler m20940a() {
        return this.f22252b;
    }

    /* JADX INFO: renamed from: a */
    public boolean m20942a(int i10, int i11, int i12, Object obj, long j10) {
        Handler handler = this.f22252b;
        if (handler == null) {
            LogUtil.m37974e(f22250d, "warning: sendMessage() handler is null.");
            return false;
        }
        Message messageObtainMessage = handler.obtainMessage(i10);
        messageObtainMessage.arg1 = i11;
        messageObtainMessage.arg2 = i12;
        if (obj != null) {
            messageObtainMessage.obj = obj;
        }
        Handler handler2 = this.f22252b;
        if (j10 <= 0) {
            handler2.sendMessage(messageObtainMessage);
            return true;
        }
        handler2.sendMessageDelayed(messageObtainMessage, j10);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m20938a(String str) {
        if (this.f22251a != null) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread(str);
        this.f22251a = handlerThread;
        handlerThread.start();
        this.f22252b = new a(this.f22251a.getLooper());
    }
}
