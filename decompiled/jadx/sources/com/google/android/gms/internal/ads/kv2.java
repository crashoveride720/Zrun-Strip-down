package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class kv2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f51690a;

    /* JADX INFO: renamed from: b */
    public final Integer f51691b;

    /* JADX INFO: renamed from: c */
    public final String f51692c;

    /* JADX INFO: renamed from: d */
    public final String f51693d;

    /* JADX INFO: renamed from: e */
    public final String f51694e;

    /* JADX INFO: renamed from: f */
    public final String f51695f;

    public kv2(String str, Integer num, String str2, String str3, String str4, String str5) {
        this.f51690a = str;
        this.f51691b = num;
        this.f51692c = str2;
        this.f51693d = str3;
        this.f51694e = str4;
        this.f51695f = str5;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        i63.m50619e(bundle, "pn", this.f51690a);
        i63.m50622h(bundle, "vc", this.f51691b);
        i63.m50619e(bundle, "vnm", this.f51692c);
        i63.m50619e(bundle, "dl", this.f51693d);
        i63.m50619e(bundle, "ins_pn", this.f51694e);
        i63.m50619e(bundle, "ini_pn", this.f51695f);
    }
}
