package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.ContextWrapper;
import android.content.Intent;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.w0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10178w0 extends ContextWrapper {

    /* JADX INFO: renamed from: a */
    public Activity f62160a;

    public C10178w0(Application application) {
        super(application);
    }

    /* JADX INFO: renamed from: a */
    public final void m59425a(Activity activity) {
        this.f62160a = activity;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        Activity activity = this.f62160a;
        return activity != null ? activity.getSystemService(str) : super.getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        Activity activity = this.f62160a;
        if (activity != null) {
            activity.startActivity(intent);
        } else {
            intent.setFlags(268435456);
            super.startActivity(intent);
        }
    }
}
