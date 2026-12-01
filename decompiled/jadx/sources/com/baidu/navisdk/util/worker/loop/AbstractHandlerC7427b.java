package com.baidu.navisdk.util.worker.loop;

import android.os.Looper;
import android.os.Message;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.crash.C4644c;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.loop.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractHandlerC7427b extends AbstractHandlerC4544d {

    /* JADX INFO: renamed from: com.baidu.navisdk.util.worker.loop.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Message f35605a;

        public a(Message message) {
            this.f35605a = message;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7428c.m39138a().mo18726a(this.f35605a);
            try {
                AbstractHandlerC7427b.this.onMessage(this.f35605a);
            } catch (Throwable th2) {
                C4644c.f22156c.m20819a().m20817a(Thread.currentThread(), th2);
            }
            C7428c.m39138a().mo18729c(this.f35605a);
            this.f35605a.recycle();
        }
    }

    public AbstractHandlerC7427b() {
        super(Looper.getMainLooper());
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.copyFrom(message);
        C7428c.m39138a().mo18727a(new a(messageObtain));
    }

    public abstract void onMessage(Message message);

    @Override // android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j10) {
        C7428c.m39138a().mo18728b(message);
        return super.sendMessageAtTime(message, j10);
    }

    public AbstractHandlerC7427b(String str) {
        super(Looper.getMainLooper());
    }
}
