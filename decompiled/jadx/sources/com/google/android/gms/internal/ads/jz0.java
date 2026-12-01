package com.google.android.gms.internal.ads;

import ae.C0186f;
import android.content.Context;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class jz0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f51038a;

    public jz0(bi5 bi5Var) {
        this.f51038a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static jz0 m51547a(bi5 bi5Var) {
        return new jz0(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        Context contextM56801a = ((uy0) this.f51038a).m56801a();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44057od)).booleanValue()) {
            return C0186f.m860q(contextM56801a);
        }
        return null;
    }
}
