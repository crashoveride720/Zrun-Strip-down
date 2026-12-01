package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC8669c;
import p657ud.AbstractC19054c;

/* JADX INFO: loaded from: classes4.dex */
public final class yk3 extends AbstractC19054c {

    /* JADX INFO: renamed from: F */
    public final int f60326F;

    public yk3(Context context, Looper looper, AbstractC8669c.a aVar, AbstractC8669c.b bVar, int i10) {
        super(context, looper, 116, aVar, bVar, null);
        this.f60326F = i10;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: A */
    public final String mo45691A() {
        return "com.google.android.gms.gass.START";
    }

    /* JADX INFO: renamed from: e0 */
    public final bl3 m58269e0() throws DeadObjectException {
        return (bl3) super.m45742y();
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: i */
    public final int mo45726i() {
        return this.f60326F;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ IInterface mo45731n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        return iInterfaceQueryLocalInterface instanceof bl3 ? (bl3) iInterfaceQueryLocalInterface : new bl3(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: z */
    public final String mo45743z() {
        return "com.google.android.gms.gass.internal.IGassService";
    }
}
