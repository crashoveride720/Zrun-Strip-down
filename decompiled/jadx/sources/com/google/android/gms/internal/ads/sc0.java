package com.google.android.gms.internal.ads;

import java.util.Objects;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class sc0 implements pe4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zzbsg f56363a;

    public sc0(wc0 wc0Var, zzbsg zzbsgVar) {
        this.f56363a = zzbsgVar;
        Objects.requireNonNull(wc0Var);
    }

    @Override // com.google.android.gms.internal.ads.pe4
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) throws Exception {
        qq0 qq0Var = new qq0();
        ((qc0) obj).m54659R1(this.f56363a, new rc0(this, qq0Var));
        return qq0Var;
    }
}
