package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: loaded from: classes4.dex */
public final class k01 implements l13 {

    /* JADX INFO: renamed from: a */
    public final b01 f51074a;

    /* JADX INFO: renamed from: b */
    public Context f51075b;

    /* JADX INFO: renamed from: c */
    public String f51076c;

    /* JADX INFO: renamed from: d */
    public zzr f51077d;

    public /* synthetic */ k01(b01 b01Var, byte[] bArr) {
        this.f51074a = b01Var;
    }

    @Override // com.google.android.gms.internal.ads.l13
    /* JADX INFO: renamed from: F */
    public final /* bridge */ /* synthetic */ l13 mo51573F(String str) {
        str.getClass();
        this.f51076c = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.l13
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ l13 mo51574a(zzr zzrVar) {
        zzrVar.getClass();
        this.f51077d = zzrVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.l13
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ l13 mo51575b(Context context) {
        context.getClass();
        this.f51075b = context;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.l13
    /* JADX INFO: renamed from: k */
    public final m13 mo51576k() {
        ai5.m46274c(this.f51075b, Context.class);
        ai5.m46274c(this.f51076c, String.class);
        ai5.m46274c(this.f51077d, zzr.class);
        return new l01(this.f51074a, this.f51075b, this.f51076c, this.f51077d);
    }
}
