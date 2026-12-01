package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import com.google.android.gms.common.C8657e;
import java.io.IOException;
import java.util.Objects;
import sd.C18458a;

/* JADX INFO: loaded from: classes4.dex */
public final class np0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f53451a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ qq0 f53452b;

    public np0(op0 op0Var, Context context, qq0 qq0Var) {
        this.f53451a = context;
        this.f53452b = qq0Var;
        Objects.requireNonNull(op0Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f53452b.m54791c(C18458a.m89603a(this.f53451a));
        } catch (C8657e | IOException | IllegalStateException e10) {
            this.f53452b.m54792d(e10);
            C0195o.m905d("Exception while getting advertising Id info", e10);
        }
    }
}
