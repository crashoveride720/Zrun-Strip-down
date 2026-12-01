package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import ye.HandlerC20663f;

/* JADX INFO: renamed from: com.google.android.gms.common.l */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"HandlerLeak"})
public final class HandlerC8724l extends HandlerC20663f {

    /* JADX INFO: renamed from: a */
    public final Context f42386a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8646c f42387b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC8724l(C8646c c8646c, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f42387b = c8646c;
        this.f42386a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            StringBuilder sb2 = new StringBuilder(50);
            sb2.append("Don't know how to handle this message: ");
            sb2.append(i10);
            Log.w("GoogleApiAvailability", sb2.toString());
            return;
        }
        int iMo45648g = this.f42387b.mo45648g(this.f42386a);
        if (this.f42387b.mo45650j(iMo45648g)) {
            this.f42387b.m45654o(this.f42386a, iMo45648g);
        }
    }
}
