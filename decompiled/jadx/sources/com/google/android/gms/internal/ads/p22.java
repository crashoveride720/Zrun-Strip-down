package com.google.android.gms.internal.ads;

import ae.C0201u;
import android.content.Context;
import ie.C14613a;
import ie.C14615c;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class p22 extends t22 {

    /* JADX INFO: renamed from: j */
    public final C14613a f54178j;

    public p22(Executor executor, C0201u c0201u, C14613a c14613a, C14615c c14615c, Context context) {
        super(executor, c0201u, c14615c, context);
        this.f54178j = c14613a;
        c14613a.m76124a(this.f56754a);
    }

    /* JADX INFO: renamed from: h */
    public final Map m54080h() {
        return new HashMap(this.f56754a);
    }
}
