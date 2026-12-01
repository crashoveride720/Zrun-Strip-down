package com.umeng.commonsdk.internal;

import android.content.Context;

/* JADX INFO: renamed from: com.umeng.commonsdk.internal.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11935b {

    /* JADX INFO: renamed from: b */
    private static C11935b f68125b;

    /* JADX INFO: renamed from: a */
    private Context f68126a;

    /* JADX INFO: renamed from: c */
    private C11936c f68127c;

    private C11935b(Context context) {
        this.f68126a = context;
        this.f68127c = new C11936c(context);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C11935b m65413a(Context context) {
        try {
            if (f68125b == null) {
                f68125b = new C11935b(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f68125b;
    }

    /* JADX INFO: renamed from: a */
    public C11936c m65414a() {
        return this.f68127c;
    }
}
