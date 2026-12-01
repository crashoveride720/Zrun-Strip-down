package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C8760g implements DynamiteModule.InterfaceC8753b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC8753b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC8753b.b mo45876a(Context context, String str, DynamiteModule.InterfaceC8753b.a aVar) throws DynamiteModule.C8752a {
        int iMo45877a;
        DynamiteModule.InterfaceC8753b.b bVar = new DynamiteModule.InterfaceC8753b.b();
        int iMo45878b = aVar.mo45878b(context, str);
        bVar.f42425a = iMo45878b;
        int i10 = 1;
        int i11 = 0;
        if (iMo45878b != 0) {
            iMo45877a = aVar.mo45877a(context, str, false);
            bVar.f42426b = iMo45877a;
        } else {
            iMo45877a = aVar.mo45877a(context, str, true);
            bVar.f42426b = iMo45877a;
        }
        int i12 = bVar.f42425a;
        if (i12 == 0) {
            if (iMo45877a == 0) {
                i10 = 0;
            }
            bVar.f42427c = i10;
            return bVar;
        }
        i11 = i12;
        if (i11 >= iMo45877a) {
            i10 = -1;
        }
        bVar.f42427c = i10;
        return bVar;
    }
}
