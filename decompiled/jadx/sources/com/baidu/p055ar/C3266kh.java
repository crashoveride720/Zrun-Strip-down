package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.baidu.ar.kh */
/* JADX INFO: loaded from: classes.dex */
public class C3266kh {

    /* JADX INFO: renamed from: Di */
    private HandlerThread f15557Di;

    /* JADX INFO: renamed from: Dj */
    private a f15558Dj;
    private String mTag;

    /* JADX INFO: renamed from: com.baidu.ar.kh$a */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public void m14469a(Runnable runnable) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = runnable;
            sendMessage(messageObtain);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Runnable runnable = (Runnable) message.obj;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public C3266kh(String str) {
        this.mTag = str;
    }

    public void execute(Runnable runnable) {
        a aVar = this.f15558Dj;
        if (aVar != null) {
            aVar.m14469a(runnable);
        }
    }

    public void start() {
        HandlerThread handlerThread = new HandlerThread(this.mTag);
        this.f15557Di = handlerThread;
        handlerThread.start();
        this.f15558Dj = new a(this.f15557Di.getLooper());
    }
}
