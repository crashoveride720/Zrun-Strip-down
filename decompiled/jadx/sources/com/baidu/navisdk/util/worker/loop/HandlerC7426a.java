package com.baidu.navisdk.util.worker.loop;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.crash.C4644c;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.loop.a */
/* JADX INFO: loaded from: classes3.dex */
public class HandlerC7426a extends Handler {
    private String mName;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.worker.loop.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Message f35603a;

        public a(Message message) {
            this.f35603a = message;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7428c.m39138a().mo18726a(this.f35603a);
            try {
                HandlerC7426a.this.onMessage(this.f35603a);
            } catch (Throwable th2) {
                C4644c.f22156c.m20819a().m20817a(Thread.currentThread(), th2);
            }
            C7428c.m39138a().mo18729c(this.f35603a);
            this.f35603a.recycle();
        }
    }

    public HandlerC7426a(String str) {
        super(Looper.getMainLooper());
        this.mName = null;
        if (TextUtils.isEmpty(str)) {
            this.mName = "CarNavi-DefaultMainLooper";
        } else {
            this.mName = str;
        }
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.copyFrom(message);
        C7428c.m39138a().mo18727a(new a(messageObtain));
    }

    public void onMessage(Message message) {
    }

    @Override // android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j10) {
        C7428c.m39138a().mo18728b(message);
        return super.sendMessageAtTime(message, j10);
    }

    public HandlerC7426a() {
        super(Looper.getMainLooper());
        this.mName = "CarNavi-DefaultMainLooper";
    }
}
