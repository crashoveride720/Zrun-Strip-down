package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.net.Uri;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class vv0 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f58768a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f58769b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Uri f58770c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ew0 f58771d;

    public vv0(ew0 ew0Var, List list, String str, Uri uri) {
        this.f58768a = list;
        this.f58769b = str;
        this.f58770c = uri;
        Objects.requireNonNull(ew0Var);
        this.f58771d = ew0Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        String strValueOf = String.valueOf(this.f58770c);
        int i10 = C21183m1.f102850b;
        C0195o.m907f("Failed to parse gmsg params for: ".concat(strValueOf));
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        List list = this.f58768a;
        String str = this.f58769b;
        this.f58771d.m48900M((Map) obj, list, str);
    }
}
