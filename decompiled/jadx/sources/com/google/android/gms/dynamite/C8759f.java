package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C8759f implements DynamiteModule.InterfaceC8753b {
    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r4
      0x001b: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC8753b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC8753b.b mo45876a(Context context, String str, DynamiteModule.InterfaceC8753b.a aVar) throws DynamiteModule.C8752a {
        DynamiteModule.InterfaceC8753b.b bVar = new DynamiteModule.InterfaceC8753b.b();
        bVar.f42425a = aVar.mo45878b(context, str);
        int i10 = 1;
        int iMo45877a = aVar.mo45877a(context, str, true);
        bVar.f42426b = iMo45877a;
        int i11 = bVar.f42425a;
        if (i11 == 0) {
            i11 = 0;
            if (iMo45877a == 0) {
                i10 = 0;
            } else if (i11 >= iMo45877a) {
                i10 = -1;
            }
        } else if (i11 >= iMo45877a) {
            i10 = -1;
        }
        bVar.f42427c = i10;
        return bVar;
    }
}
