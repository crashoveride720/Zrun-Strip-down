package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class fk3 {

    /* JADX INFO: renamed from: a */
    public final Context f47639a;

    /* JADX INFO: renamed from: b */
    public final Looper f47640b;

    public fk3(Context context, Looper looper) {
        this.f47639a = context;
        this.f47640b = looper;
    }

    /* JADX INFO: renamed from: a */
    public final void m49334a(String str) {
        qk3 qk3VarM55735f0 = sk3.m55735f0();
        Context context = this.f47639a;
        qk3VarM55735f0.m54723A(context.getPackageName());
        qk3VarM55735f0.m54725C(2);
        ok3 ok3VarM54294f0 = pk3.m54294f0();
        ok3VarM54294f0.m53911B(str);
        ok3VarM54294f0.m53910A(nk3.BLOCKED_REASON_BACKGROUND);
        qk3VarM55735f0.m54724B(ok3VarM54294f0);
        new gk3(context, this.f47640b, (sk3) qk3VarM55735f0.m48133v()).m49753a();
    }
}
