package com.baidu.navcore.http.handler;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navcore.http.handler.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4246a {

    /* JADX INFO: renamed from: d */
    private static final String f20972d = "a";

    /* JADX INFO: renamed from: a */
    private Handler f20973a;

    /* JADX INFO: renamed from: b */
    private Looper f20974b;

    /* JADX INFO: renamed from: c */
    private boolean f20975c;

    /* JADX INFO: renamed from: com.baidu.navcore.http.handler.a$a */
    public static class a extends Handler {

        /* JADX INFO: renamed from: a */
        private final AbstractC4246a f20976a;

        public a(AbstractC4246a abstractC4246a, Looper looper) {
            super(looper);
            this.f20976a = abstractC4246a;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f20976a.m18736a(message);
        }
    }

    public AbstractC4246a() {
        if (this.f20974b == null) {
            this.f20974b = Looper.myLooper();
        }
        m18737a(false);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo18699a(int i10, byte[] bArr);

    /* JADX INFO: renamed from: a */
    public abstract void mo18700a(int i10, byte[] bArr, Throwable th2);

    /* JADX INFO: renamed from: a */
    public void m18736a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f20972d, "handleMessage --> message = " + message);
        }
        try {
            int i10 = message.what;
            if (i10 == 0) {
                Object[] objArr = (Object[]) message.obj;
                if (objArr != null && objArr.length >= 2) {
                    mo18699a(((Integer) objArr[0]).intValue(), (byte[]) objArr[1]);
                    return;
                } else {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(f20972d, "handleMessage --> SUCCESS_MESSAGE didn't got enough params");
                        return;
                    }
                    return;
                }
            }
            if (i10 != 1) {
                return;
            }
            Object[] objArr2 = (Object[]) message.obj;
            if (objArr2 != null && objArr2.length >= 3) {
                mo18700a(((Integer) objArr2[0]).intValue(), (byte[]) objArr2[1], (Throwable) objArr2[2]);
            } else if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(f20972d, "handleMessage --> FAILURE_MESSAGE didn't got enough params");
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18740b(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f20972d, "sendMessage --> mUseSynchronousMode = " + this.f20975c + ", mHandler = " + this.f20973a + ", msg = " + message);
        }
        if (this.f20975c || this.f20973a == null) {
            m18736a(message);
            return;
        }
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        Handler handler = this.f20973a;
        if (handler != null) {
            handler.sendMessage(message);
        } else if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f20972d, "sendMessage --> handler should not be null!");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18739b(int i10, byte[] bArr, Throwable th2) {
        m18740b(m18735a(1, new Object[]{Integer.valueOf(i10), bArr, th2}));
    }

    /* JADX INFO: renamed from: b */
    public final void m18738b(int i10, byte[] bArr) {
        m18740b(m18735a(0, new Object[]{Integer.valueOf(i10), bArr}));
    }

    /* JADX INFO: renamed from: a */
    public void m18737a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f20972d, "handleMessage --> sync = " + z10 + ", mLooper = " + this.f20974b + ", mHandler = " + this.f20973a);
        }
        if (!z10 && this.f20974b == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("Current thread has not called Looper.prepare().");
            }
            z10 = true;
        }
        if (!z10 && this.f20973a == null) {
            this.f20973a = new a(this, this.f20974b);
        } else if (z10 && this.f20973a != null) {
            this.f20973a = null;
        }
        this.f20975c = z10;
    }

    /* JADX INFO: renamed from: a */
    public Message m18735a(int i10, Object obj) {
        return Message.obtain(this.f20973a, i10, obj);
    }
}
