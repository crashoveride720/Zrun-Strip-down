package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes4.dex */
public final class h23 implements x54 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ k23 f49070a;

    public h23(k23 k23Var) {
        Objects.requireNonNull(k23Var);
        this.f49070a = k23Var;
    }

    @Override // com.google.android.gms.internal.ads.x54
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        zzcch zzcchVar = (zzcch) obj;
        i23 i23Var = new i23(zzcchVar, new v73(zzcchVar.zzj), null);
        k23 k23Var = this.f49070a;
        k23Var.m51594d(i23Var);
        return k23Var.m51593c();
    }
}
