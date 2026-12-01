package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C8758e implements DynamiteModule.InterfaceC8753b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC8753b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC8753b.b mo45876a(Context context, String str, DynamiteModule.InterfaceC8753b.a aVar) throws DynamiteModule.C8752a {
        DynamiteModule.InterfaceC8753b.b bVar = new DynamiteModule.InterfaceC8753b.b();
        int iMo45877a = aVar.mo45877a(context, str, false);
        bVar.f42426b = iMo45877a;
        bVar.f42427c = iMo45877a != 0 ? 1 : 0;
        return bVar;
    }
}
