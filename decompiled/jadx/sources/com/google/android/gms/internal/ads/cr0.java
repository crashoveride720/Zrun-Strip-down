package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cr0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaPlayer f45464a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ lr0 f45465b;

    public cr0(lr0 lr0Var, MediaPlayer mediaPlayer) {
        this.f45464a = mediaPlayer;
        Objects.requireNonNull(lr0Var);
        this.f45465b = lr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lr0 lr0Var = this.f45465b;
        lr0Var.m52428H(this.f45464a);
        if (lr0Var.m52429I() != null) {
            lr0Var.m52429I().mo53083p();
        }
    }
}
