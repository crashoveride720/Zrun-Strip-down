package com.baidu.mshield.utility;

import android.content.Context;
import android.os.Message;
import com.baidu.mshield.p095rp.p096b.C4153a;
import com.baidu.mshield.p095rp.p098d.C4155a;
import com.baidu.mshield.p095rp.p101f.C4158a;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.baidu.mshield.utility.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4163b {

    /* JADX INFO: renamed from: a */
    public static Lock f20748a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public static C4163b f20749b = null;

    /* JADX INFO: renamed from: c */
    public C4158a f20750c;

    public C4163b(Context context) {
        this.f20750c = new C4158a(context);
    }

    /* JADX INFO: renamed from: a */
    public static C4163b m18196a(Context context) {
        C4163b c4163b = f20749b;
        if (c4163b != null) {
            return c4163b;
        }
        try {
            f20748a.lock();
            if (f20749b == null) {
                f20749b = new C4163b(context);
            }
            return f20749b;
        } finally {
            f20748a.unlock();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18202b() {
        this.f20750c.m18087e();
    }

    /* JADX INFO: renamed from: c */
    public void m18203c() {
        Message message = new Message();
        message.what = 6;
        this.f20750c.m18078a(message);
    }

    /* JADX INFO: renamed from: d */
    public void m18204d() {
        Message message = new Message();
        message.what = 2;
        this.f20750c.m18078a(message);
    }

    /* JADX INFO: renamed from: e */
    public void m18205e() {
        Message message = new Message();
        message.what = 8;
        this.f20750c.m18078a(message);
    }

    /* JADX INFO: renamed from: a */
    public void m18201a(boolean z10) {
        this.f20750c.m18081a(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m18199a(C4155a c4155a) {
        Message message = new Message();
        message.what = 1;
        message.obj = c4155a;
        this.f20750c.m18078a(message);
    }

    /* JADX INFO: renamed from: a */
    public void m18198a(C4153a c4153a) {
        Message message = new Message();
        message.what = 3;
        message.obj = c4153a;
        this.f20750c.m18078a(message);
    }

    /* JADX INFO: renamed from: a */
    public void m18200a(String str) {
        Message message = new Message();
        message.what = 11;
        message.obj = str;
        this.f20750c.m18078a(message);
    }

    /* JADX INFO: renamed from: a */
    public void m18197a() {
        Message message = new Message();
        message.what = 9;
        this.f20750c.m18078a(message);
    }
}
