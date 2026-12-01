package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8756c implements DynamiteModule.InterfaceC8753b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC8753b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC8753b.b mo45876a(Context context, String str, DynamiteModule.InterfaceC8753b.a aVar) throws DynamiteModule.C8752a {
        DynamiteModule.InterfaceC8753b.b bVar = new DynamiteModule.InterfaceC8753b.b();
        int iMo45877a = aVar.mo45877a(context, str, true);
        bVar.f42426b = iMo45877a;
        if (iMo45877a != 0) {
            bVar.f42427c = 1;
            return bVar;
        }
        int iMo45878b = aVar.mo45878b(context, str);
        bVar.f42425a = iMo45878b;
        if (iMo45878b != 0) {
            bVar.f42427c = -1;
        }
        return bVar;
    }
}
