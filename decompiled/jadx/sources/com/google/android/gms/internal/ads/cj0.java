package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cj0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ dj0 f45364a;

    public cj0(dj0 dj0Var) {
        Objects.requireNonNull(dj0Var);
        this.f45364a = dj0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f45364a.m52843b("Operation denied by user.");
    }
}
