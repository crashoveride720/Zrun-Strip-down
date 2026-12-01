package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import java.util.Map;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class e70 extends s70 {

    /* JADX INFO: renamed from: a */
    public final Drawable f46798a;

    /* JADX INFO: renamed from: b */
    public final Uri f46799b;

    /* JADX INFO: renamed from: c */
    public final double f46800c;

    /* JADX INFO: renamed from: d */
    public final int f46801d;

    /* JADX INFO: renamed from: e */
    public final int f46802e;

    /* JADX INFO: renamed from: f */
    public final Map f46803f;

    public e70(Drawable drawable, Uri uri, double d10, int i10, int i11, Map map) {
        this.f46798a = drawable;
        this.f46799b = uri;
        this.f46800c = d10;
        this.f46801d = i10;
        this.f46802e = i11;
        this.f46803f = map;
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: G0 */
    public final Map mo48576G0() {
        return this.f46803f;
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: i */
    public final int mo48577i() {
        return this.f46802e;
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: j */
    public final int mo48578j() {
        return this.f46801d;
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo48579k() throws RemoteException {
        return BinderC19072b.m92462n1(this.f46798a);
    }

    @Override // com.google.android.gms.internal.ads.t70
    /* JADX INFO: renamed from: p */
    public final Uri mo48580p() throws RemoteException {
        return this.f46799b;
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final double zzc() {
        return this.f46800c;
    }
}
