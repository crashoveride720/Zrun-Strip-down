package com.google.android.gms.internal.ads;

import android.content.Context;
import p027b5.AbstractC1518a;
import p275d5.C12996a;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class cf2 {

    /* JADX INFO: renamed from: a */
    public final Context f45285a;

    public cf2(Context context) {
        this.f45285a = context;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m47773a(boolean z10) {
        try {
            C12996a c12996aM70128a = new C12996a.a().m70129b("com.google.android.gms.ads").m70130c(z10).m70128a();
            AbstractC1518a abstractC1518aM7981a = AbstractC1518a.m7981a(this.f45285a);
            return abstractC1518aM7981a != null ? abstractC1518aM7981a.mo7982b(c12996aM70128a) : jf4.m51320c(new IllegalStateException());
        } catch (Exception e10) {
            return jf4.m51320c(e10);
        }
    }
}
