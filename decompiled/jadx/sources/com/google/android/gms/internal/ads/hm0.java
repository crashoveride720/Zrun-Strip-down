package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.WeakHashMap;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public final class hm0 {

    /* JADX INFO: renamed from: a */
    public final WeakHashMap f49345a = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final Future m50388a(Context context) {
        return kq0.f51517a.submit(new fm0(this, context));
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WeakHashMap m50389b() {
        return this.f49345a;
    }
}
