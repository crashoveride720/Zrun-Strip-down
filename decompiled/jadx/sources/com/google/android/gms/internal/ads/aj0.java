package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.Objects;
import p657ud.C19070s;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class aj0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ dj0 f42785a;

    public aj0(dj0 dj0Var) {
        Objects.requireNonNull(dj0Var);
        this.f42785a = dj0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        dj0 dj0Var = this.f42785a;
        Intent intentM48240i = dj0Var.m48240i();
        C19070s.m92441g();
        C21148d2.m98847y(dj0Var.m48241j(), intentM48240i);
    }
}
