package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class af1 extends vk1 implements ve1 {
    public af1(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.ve1
    /* JADX INFO: renamed from: O */
    public final void mo46216O(final xp1 xp1Var) {
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.xe1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                hf1 hf1Var = (hf1) obj;
                String message = xp1Var.getMessage();
                if (message == null) {
                    message = "Internal show error.";
                }
                hf1Var.mo47624h(w63.m57261d(12, message, null));
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ve1
    /* JADX INFO: renamed from: Z */
    public final void mo46217Z(final zze zzeVar) {
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.ze1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((hf1) obj).mo47624h(zzeVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ve1
    /* JADX INFO: renamed from: i */
    public final void mo46218i() {
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.ye1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((hf1) obj).mo47624h(w63.m57261d(11, null, null));
            }
        });
    }
}
