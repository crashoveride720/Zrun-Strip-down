package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class yx0 extends MutableContextWrapper {

    /* JADX INFO: renamed from: a */
    public Activity f60593a;

    /* JADX INFO: renamed from: b */
    public Context f60594b;

    /* JADX INFO: renamed from: c */
    public Context f60595c;

    public yx0(Context context) {
        super(context);
        setBaseContext(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m58425a(Intent intent, int i10) {
        if (this.f60593a == null) {
            intent.setFlags(268435456);
            this.f60594b.startActivity(intent);
            return;
        }
        String strValueOf = String.valueOf(intent.getData());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 63);
        sb2.append("Starting activity for result with intent: ");
        sb2.append(strValueOf);
        sb2.append(" and requestCode: 236");
        C21183m1.m98902k(sb2.toString());
        this.f60593a.startActivityForResult(intent, 236);
    }

    /* JADX INFO: renamed from: b */
    public final Activity m58426b() {
        return this.f60593a;
    }

    /* JADX INFO: renamed from: c */
    public final Context m58427c() {
        return this.f60595c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return this.f60595c.getSystemService(str);
    }

    @Override // android.content.MutableContextWrapper
    public final void setBaseContext(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f60594b = applicationContext;
        this.f60593a = context instanceof Activity ? (Activity) context : null;
        this.f60595c = context;
        super.setBaseContext(applicationContext);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        Activity activity = this.f60593a;
        if (activity != null) {
            activity.startActivity(intent);
        } else {
            intent.setFlags(268435456);
            this.f60594b.startActivity(intent);
        }
    }
}
