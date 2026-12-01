package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.Map;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class pj0 extends NativeAd.AbstractC8607b {

    /* JADX INFO: renamed from: b */
    public final t70 f54526b;

    /* JADX INFO: renamed from: c */
    public final Drawable f54527c;

    /* JADX INFO: renamed from: d */
    public final Uri f54528d;

    /* JADX INFO: renamed from: e */
    public final double f54529e;

    /* JADX INFO: renamed from: f */
    public final int f54530f;

    /* JADX INFO: renamed from: g */
    public final int f54531g;

    public pj0(t70 t70Var) {
        Drawable drawable;
        Uri uriMo48580p;
        double dZzc;
        int iMo48578j;
        this.f54526b = t70Var;
        Map mapMo48576G0 = null;
        try {
            InterfaceC19071a interfaceC19071aMo48579k = t70Var.mo48579k();
            drawable = interfaceC19071aMo48579k != null ? (Drawable) BinderC19072b.m92463z0(interfaceC19071aMo48579k) : null;
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
        this.f54527c = drawable;
        try {
            uriMo48580p = this.f54526b.mo48580p();
        } catch (RemoteException e11) {
            C0195o.m905d("", e11);
            uriMo48580p = null;
        }
        this.f54528d = uriMo48580p;
        try {
            dZzc = this.f54526b.zzc();
        } catch (RemoteException e12) {
            C0195o.m905d("", e12);
            dZzc = 1.0d;
        }
        this.f54529e = dZzc;
        int iMo48577i = -1;
        try {
            iMo48578j = this.f54526b.mo48578j();
        } catch (RemoteException e13) {
            C0195o.m905d("", e13);
            iMo48578j = -1;
        }
        this.f54530f = iMo48578j;
        try {
            iMo48577i = this.f54526b.mo48577i();
        } catch (RemoteException e14) {
            C0195o.m905d("", e14);
        }
        this.f54531g = iMo48577i;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43870e5)).booleanValue()) {
            try {
                mapMo48576G0 = this.f54526b.mo48576G0();
            } catch (RemoteException unused) {
            }
        }
        this.f42176a = mapMo48576G0;
    }
}
