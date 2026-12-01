package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class sx2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final String f56682a;

    /* JADX INFO: renamed from: b */
    public final int f56683b;

    public /* synthetic */ sx2(String str, int i10, byte[] bArr) {
        this.f56682a = str;
        this.f56683b = i10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43949ic)).booleanValue()) {
            String str = this.f56682a;
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("topics", str);
            }
            int i10 = this.f56683b;
            if (i10 != -1) {
                bundle.putInt("atps", i10);
            }
        }
    }
}
