package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kl */
/* JADX INFO: loaded from: classes4.dex */
public final class C9157kl implements InterfaceC8786al {

    /* JADX INFO: renamed from: a */
    public File f51470a = null;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f51471b;

    public C9157kl(Context context) {
        this.f51471b = context;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8786al
    /* JADX INFO: renamed from: k */
    public final File mo46322k() {
        if (this.f51470a == null) {
            this.f51470a = new File(this.f51471b.getCacheDir(), "volley");
        }
        return this.f51470a;
    }
}
