package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.AbstractC8669c;
import p515od.C16751d0;
import p657ud.AbstractC19054c;
import p680vd.C19327a0;
import se.C18463b;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cz */
/* JADX INFO: loaded from: classes4.dex */
public final class C8874cz extends AbstractC19054c {
    public C8874cz(Context context, Looper looper, AbstractC8669c.a aVar, AbstractC8669c.b bVar) {
        super(km0.m51863a(context), looper, 123, aVar, bVar, null);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: A */
    public final String mo45691A() {
        return "com.google.android.gms.ads.service.CACHE";
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m47987e0() {
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue() && C18463b.m89616b(m45727j(), C16751d0.f87000a);
    }

    /* JADX INFO: renamed from: f0 */
    public final C8948ez m47988f0() throws DeadObjectException {
        return (C8948ez) super.m45742y();
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ IInterface mo45731n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
        return iInterfaceQueryLocalInterface instanceof C8948ez ? (C8948ez) iInterfaceQueryLocalInterface : new C8948ez(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: q */
    public final Feature[] mo45734q() {
        return C16751d0.f87001b;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: z */
    public final String mo45743z() {
        return "com.google.android.gms.ads.internal.cache.ICacheService";
    }
}
