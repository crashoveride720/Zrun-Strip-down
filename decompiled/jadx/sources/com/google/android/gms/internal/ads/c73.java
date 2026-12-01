package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zze;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class c73 implements ue1 {

    /* JADX INFO: renamed from: a */
    public final HashSet f45173a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final Context f45174b;

    /* JADX INFO: renamed from: c */
    public final bq0 f45175c;

    public c73(Context context, bq0 bq0Var) {
        this.f45174b = context;
        this.f45175c = bq0Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m47668a(HashSet hashSet) {
        HashSet hashSet2 = this.f45173a;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m47669b() {
        return this.f45175c.m47212m(this.f45174b, this);
    }

    @Override // com.google.android.gms.internal.ads.ue1
    /* JADX INFO: renamed from: q */
    public final synchronized void mo47630q(zze zzeVar) {
        if (zzeVar.zza != 3) {
            this.f45175c.m47201b(this.f45173a);
        }
    }
}
