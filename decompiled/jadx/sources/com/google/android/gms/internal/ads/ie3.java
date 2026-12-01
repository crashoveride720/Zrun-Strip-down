package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.C8690k;
import java.util.Random;
import p680vd.C19327a0;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class ie3 {

    /* JADX INFO: renamed from: a */
    public final long f49859a;

    /* JADX INFO: renamed from: b */
    public final long f49860b;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18466e f49864f;

    /* JADX INFO: renamed from: g */
    public final pe3 f49865g;

    /* JADX INFO: renamed from: h */
    public long f49866h;

    /* JADX INFO: renamed from: d */
    public long f49862d = 5;

    /* JADX INFO: renamed from: e */
    public long f49863e = 0;

    /* JADX INFO: renamed from: i */
    public final Random f49867i = new Random();

    /* JADX INFO: renamed from: c */
    public long f49861c = 0;

    public ie3(long j10, double d10, long j11, double d11, InterfaceC18466e interfaceC18466e, pe3 pe3Var) {
        this.f49859a = j10;
        this.f49860b = j11;
        this.f49865g = pe3Var;
        this.f49864f = interfaceC18466e;
        m50699a();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m50699a() {
        this.f49866h = this.f49859a;
        this.f49861c = 0L;
        this.f49863e = 0L;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m50700b() {
        long j10;
        long j11;
        double d10 = this.f49866h;
        double d11 = 0.2d * d10;
        j10 = (long) (d10 + d11);
        j11 = (long) (d10 - d11);
        return j11 + ((long) (this.f49867i.nextDouble() * ((j10 - j11) + 1)));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m50701c() {
        long jM50700b = m50700b();
        InterfaceC18466e interfaceC18466e = this.f49864f;
        this.f49863e = interfaceC18466e.mo89628b() + jM50700b;
        double d10 = this.f49866h;
        long j10 = this.f49860b;
        this.f49866h = Math.min((long) (d10 + d10), j10);
        this.f49861c++;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43554M)).booleanValue()) {
            this.f49865g.m54244t(interfaceC18466e.mo89628b(), this.f49861c, this.f49866h, this.f49862d, j10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m50702d() {
        return this.f49864f.mo89628b() < this.f49863e;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m50703e() {
        s30 s30Var = b40.f43571N;
        if (((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue() < 0) {
            return false;
        }
        return this.f49861c > Math.max(this.f49862d, (long) ((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue()) && this.f49866h >= this.f49860b;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m50704f(int i10) {
        C8690k.m45789a(i10 > 0);
        this.f49862d = i10;
    }
}
