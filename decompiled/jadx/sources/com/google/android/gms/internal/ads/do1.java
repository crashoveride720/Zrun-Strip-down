package com.google.android.gms.internal.ads;

import java.util.Set;
import p515od.C16768u;

/* JADX INFO: loaded from: classes4.dex */
public final class do1 extends vk1 {

    /* JADX INFO: renamed from: b */
    public boolean f46086b;

    public do1(Set set) {
        super(set);
    }

    /* JADX INFO: renamed from: R0 */
    public final void m48299R0() {
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.yn1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((C16768u.a) obj).mo58824a();
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public final void m48300k() {
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.co1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((C16768u.a) obj).mo58825c();
            }
        });
    }

    /* JADX INFO: renamed from: t1 */
    public final synchronized void m48301t1() {
        try {
            if (!this.f46086b) {
                m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.bo1
                    @Override // com.google.android.gms.internal.ads.tk1
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46264a(Object obj) {
                        ((C16768u.a) obj).mo58826e();
                    }
                });
                this.f46086b = true;
            }
            m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.ao1
                @Override // com.google.android.gms.internal.ads.tk1
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46264a(Object obj) {
                    ((C16768u.a) obj).m83939d();
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void zzc() {
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.zn1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((C16768u.a) obj).mo58826e();
            }
        });
        this.f46086b = true;
    }
}
