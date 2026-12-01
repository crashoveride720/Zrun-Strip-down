package com.baidu.navisdk.context;

import android.content.Context;
import com.baidu.navisdk.context.support.imageloader.C4634a;
import com.baidu.navisdk.context.support.logger.C4636a;
import com.baidu.navisdk.context.support.taskscheduler.C4640a;
import com.baidu.navisdk.util.common.C7263f0;

/* JADX INFO: renamed from: com.baidu.navisdk.context.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4631c {

    /* JADX INFO: renamed from: b */
    private static volatile C4631c f22132b;

    /* JADX INFO: renamed from: a */
    private volatile AbstractC4628a f22133a;

    private C4631c() {
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4628a m20788a(Context context) {
        if (this.f22133a == null) {
            synchronized (C4631c.class) {
                try {
                    if (this.f22133a == null) {
                        this.f22133a = C4629b.m20777a(context, new C7263f0(context), new C4634a(context.getApplicationContext()), new C4640a(), new C4636a());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f22133a;
    }

    /* JADX INFO: renamed from: a */
    public static C4631c m20787a() {
        if (f22132b == null) {
            synchronized (C4631c.class) {
                try {
                    if (f22132b == null) {
                        f22132b = new C4631c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22132b;
    }
}
