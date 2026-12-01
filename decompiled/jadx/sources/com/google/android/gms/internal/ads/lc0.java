package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC8669c;
import com.jieli.jl_rcsp.constant.Command;
import p657ud.AbstractC19054c;

/* JADX INFO: loaded from: classes4.dex */
public final class lc0 extends AbstractC19054c {
    public lc0(Context context, Looper looper, AbstractC8669c.a aVar, AbstractC8669c.b bVar) {
        super(km0.m51863a(context), looper, Command.CMD_SPORTS_INFO_STATUS_SYNC, aVar, bVar, null);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: A */
    public final String mo45691A() {
        return "com.google.android.gms.ads.service.HTTP";
    }

    /* JADX INFO: renamed from: e0 */
    public final qc0 m52260e0() throws DeadObjectException {
        return (qc0) super.m45742y();
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ IInterface mo45731n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
        return iInterfaceQueryLocalInterface instanceof qc0 ? (qc0) iInterfaceQueryLocalInterface : new qc0(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: z */
    public final String mo45743z() {
        return "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService";
    }
}
