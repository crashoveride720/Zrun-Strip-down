package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzt;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p370he.C14272g1;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ih1 extends vk1 implements lf1, sg1 {

    /* JADX INFO: renamed from: b */
    public final z43 f49914b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f49915c;

    /* JADX INFO: renamed from: d */
    public final l53 f49916d;

    public ih1(Set set, z43 z43Var, l53 l53Var) {
        super(set);
        this.f49915c = new AtomicBoolean();
        this.f49914b = z43Var;
        this.f49916d = l53Var;
    }

    /* JADX INFO: renamed from: t1 */
    private final void m50737t1() {
        final zzt zztVar;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43981k9)).booleanValue() && (zztVar = this.f49914b.f60750e0) != null && zztVar.zza == 3 && this.f49915c.compareAndSet(false, true)) {
            m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.hh1
                @Override // com.google.android.gms.internal.ads.tk1
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46264a(Object obj) {
                    ((kh1) obj).mo47623g(zztVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        int i10 = this.f49914b.f60743b;
        if (i10 == 2 || i10 == 5 || i10 == 4 || i10 == 6 || i10 == 7) {
            m50737t1();
        }
    }

    @Override // com.google.android.gms.internal.ads.sg1
    /* JADX INFO: renamed from: K0 */
    public final void mo50738K0() {
        if (this.f49914b.f60743b == 1) {
            m50737t1();
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final void m50739R0(final zzt zztVar) {
        if (C14272g1.m74996a(this.f49916d) && this.f49914b.f60706B0 && this.f49915c.compareAndSet(false, true)) {
            m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.gh1
                @Override // com.google.android.gms.internal.ads.tk1
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46264a(Object obj) {
                    ((kh1) obj).mo47623g(zztVar);
                }
            });
        }
    }
}
