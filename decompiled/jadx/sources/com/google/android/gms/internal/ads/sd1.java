package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class sd1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f56380a;

    /* JADX INFO: renamed from: b */
    public final bi5 f56381b;

    /* JADX INFO: renamed from: c */
    public final bi5 f56382c;

    /* JADX INFO: renamed from: d */
    public final bi5 f56383d;

    /* JADX INFO: renamed from: e */
    public final bi5 f56384e;

    /* JADX INFO: renamed from: f */
    public final bi5 f56385f;

    public sd1(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6) {
        this.f56380a = bi5Var;
        this.f56381b = bi5Var2;
        this.f56382c = bi5Var3;
        this.f56383d = bi5Var4;
        this.f56384e = bi5Var5;
        this.f56385f = bi5Var6;
    }

    /* JADX INFO: renamed from: a */
    public static sd1 m55620a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5, bi5 bi5Var6) {
        return new sd1(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5, bi5Var6);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new rd1(((aa1) this.f56380a).m46125a(), ((x91) this.f56381b).m57774a(), (InterfaceC18466e) this.f56382c.mo45900p(), (j22) this.f56383d.mo45900p(), (ScheduledExecutorService) this.f56384e.mo45900p(), (nd3) this.f56385f.mo45900p());
    }
}
