package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ik2 implements bg1 {

    /* JADX INFO: renamed from: a */
    public boolean f49953a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ hf2 f49954b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ qq0 f49955c;

    public ik2(lk2 lk2Var, hf2 hf2Var, qq0 qq0Var) {
        this.f49954b = hf2Var;
        this.f49955c = qq0Var;
        Objects.requireNonNull(lk2Var);
        this.f49953a = false;
    }

    @Override // com.google.android.gms.internal.ads.bg1
    /* JADX INFO: renamed from: a */
    public final synchronized void mo46954a(int i10, String str) {
        try {
            if (this.f49953a) {
                return;
            }
            this.f49953a = true;
            if (str == null) {
                str = lk2.m52335e(this.f49954b.f49242a, i10);
            }
            m50749c(new zze(i10, str, "undefined", null, null));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.bg1
    /* JADX INFO: renamed from: b */
    public final synchronized void mo46955b(int i10) {
        if (this.f49953a) {
            return;
        }
        this.f49953a = true;
        m50749c(new zze(i10, lk2.m52335e(this.f49954b.f49242a, i10), "undefined", null, null));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m50749c(zze zzeVar) {
        int i10 = 1;
        if (true == ((Boolean) C19327a0.m93451c().m58502d(b40.f43561M6)).booleanValue()) {
            i10 = 3;
        }
        this.f49955c.m54792d(new if2(i10, zzeVar));
    }

    @Override // com.google.android.gms.internal.ads.bg1
    /* JADX INFO: renamed from: h0 */
    public final synchronized void mo46956h0(zze zzeVar) {
        if (this.f49953a) {
            return;
        }
        this.f49953a = true;
        m50749c(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.bg1
    /* JADX INFO: renamed from: k */
    public final synchronized void mo46957k() {
        this.f49955c.m54791c(null);
    }
}
