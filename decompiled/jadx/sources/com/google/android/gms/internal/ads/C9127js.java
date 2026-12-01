package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.js */
/* JADX INFO: loaded from: classes4.dex */
public final class C9127js {

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n f50952a;

    public C9127js(final Context context, Executor executor) {
        this.f50952a = jf4.m51321d(new Callable(this) { // from class: com.google.android.gms.internal.ads.is
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Context context2 = context;
                try {
                    return ck3.m47819a(context2, context2.getPackageName(), Integer.toString(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode));
                } catch (Throwable unused) {
                    return null;
                }
            }
        }, executor);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m51467a() {
        return this.f50952a;
    }
}
