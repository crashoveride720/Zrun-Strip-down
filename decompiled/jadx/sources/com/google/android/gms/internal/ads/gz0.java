package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import p641te.C18881c;

/* JADX INFO: loaded from: classes4.dex */
public final class gz0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f48888a;

    /* JADX INFO: renamed from: b */
    public final bi5 f48889b;

    public gz0(bi5 bi5Var, bi5 bi5Var2) {
        this.f48888a = bi5Var;
        this.f48889b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static gz0 m50111a(bi5 bi5Var, bi5 bi5Var2) {
        return new gz0(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        try {
            return C18881c.m91789a(((uy0) this.f48888a).m56801a()).m91787f(((ApplicationInfo) this.f48889b.mo45900p()).packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
