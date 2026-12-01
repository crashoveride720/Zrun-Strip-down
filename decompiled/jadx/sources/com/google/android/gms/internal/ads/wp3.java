package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class wp3 implements jp3 {

    /* JADX INFO: renamed from: a */
    public ExecutorService f59231a;

    /* JADX INFO: renamed from: b */
    public Context f59232b;

    /* JADX INFO: renamed from: c */
    public np3 f59233c;

    public /* synthetic */ wp3(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final wp3 m57527a(ExecutorService executorService) {
        executorService.getClass();
        this.f59231a = executorService;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final wp3 m57528b(Context context) {
        context.getClass();
        this.f59232b = context;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final wp3 m57529c(np3 np3Var) {
        np3Var.getClass();
        this.f59233c = np3Var;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.jp3
    /* JADX INFO: renamed from: k */
    public final kp3 mo51449k() {
        ai5.m46274c(this.f59231a, ExecutorService.class);
        ai5.m46274c(this.f59232b, Context.class);
        ai5.m46274c(this.f59233c, np3.class);
        return new vp3(new dw3(), new fw3(), new hw3(), new jw3(), this.f59231a, this.f59232b, this.f59233c);
    }
}
