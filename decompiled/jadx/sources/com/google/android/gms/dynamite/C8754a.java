package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8754a implements DynamiteModule.InterfaceC8753b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC8753b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC8753b.b mo45876a(Context context, String str, DynamiteModule.InterfaceC8753b.a aVar) {
        DynamiteModule.InterfaceC8753b.b bVar = new DynamiteModule.InterfaceC8753b.b();
        int iMo45878b = aVar.mo45878b(context, str);
        bVar.f42425a = iMo45878b;
        bVar.f42427c = iMo45878b != 0 ? -1 : 0;
        return bVar;
    }
}
