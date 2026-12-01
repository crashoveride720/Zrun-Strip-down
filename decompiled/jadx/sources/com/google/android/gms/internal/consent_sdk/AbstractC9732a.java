package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9732a {

    /* JADX INFO: renamed from: a */
    public static AbstractC9732a f61632a;

    /* JADX INFO: renamed from: a */
    public static AbstractC9732a m58855a(Context context) {
        AbstractC9732a abstractC9732a;
        synchronized (AbstractC9732a.class) {
            try {
                if (f61632a == null) {
                    C9917j c9917j = new C9917j(null);
                    c9917j.m59131b((Application) context.getApplicationContext());
                    f61632a = c9917j.m59130a();
                }
                abstractC9732a = f61632a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC9732a;
    }

    /* JADX INFO: renamed from: b */
    public abstract C9783c8 mo58856b();

    /* JADX INFO: renamed from: c */
    public abstract C9998n0 mo58857c();

    /* JADX INFO: renamed from: d */
    public abstract C10039p1 mo58858d();
}
