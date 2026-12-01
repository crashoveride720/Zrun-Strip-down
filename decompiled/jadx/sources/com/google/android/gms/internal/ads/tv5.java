package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class tv5 extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ vv5 f57426a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv5(vv5 vv5Var, Looper looper) {
        super(looper);
        Objects.requireNonNull(vv5Var);
        this.f57426a = vv5Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f57426a.m57179d(message);
    }
}
