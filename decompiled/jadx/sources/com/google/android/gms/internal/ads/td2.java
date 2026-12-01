package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import p756yd.BinderC20655x;

/* JADX INFO: loaded from: classes4.dex */
public final class td2 extends TimerTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlertDialog f56956a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Timer f56957b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC20655x f56958c;

    public td2(ce2 ce2Var, AlertDialog alertDialog, Timer timer, BinderC20655x binderC20655x) {
        this.f56956a = alertDialog;
        this.f56957b = timer;
        this.f56958c = binderC20655x;
        Objects.requireNonNull(ce2Var);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f56956a.dismiss();
        this.f56957b.cancel();
        BinderC20655x binderC20655x = this.f56958c;
        if (binderC20655x != null) {
            binderC20655x.m97248k();
        }
    }
}
