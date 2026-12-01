package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public final class yf3 {

    /* JADX INFO: renamed from: a */
    public boolean f60214a;

    /* JADX INFO: renamed from: a */
    public final boolean m58212a() {
        return this.f60214a;
    }

    /* JADX INFO: renamed from: b */
    public final void m58213b(Context context) {
        si3.m55719b(context, "Application Context cannot be null");
        if (this.f60214a) {
            return;
        }
        this.f60214a = true;
        th3.m56143b().m56144c(context);
        kh3.m51806j().m53476d(context);
        li3.m52297a(context);
        oi3.m53891a(context);
        ri3.m55126a(context);
        qh3.m54701a().m54703c(context);
        jh3.m51359b().m51362d(context);
        wh3.m57405a().m57406b(context);
        Executors.newSingleThreadExecutor().execute(new xf3(this, context));
    }
}
