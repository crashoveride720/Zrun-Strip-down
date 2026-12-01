package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ij0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ jj0 f49934a;

    public ij0(jj0 jj0Var) {
        Objects.requireNonNull(jj0Var);
        this.f49934a = jj0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f49934a.m52843b("User canceled the download.");
    }
}
