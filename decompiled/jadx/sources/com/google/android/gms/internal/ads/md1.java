package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.hsdp.InterfaceC8604b;
import java.util.Objects;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class md1 extends InterfaceC8604b.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f52562a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f52563b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ od1 f52564c;

    public md1(od1 od1Var, String str, long j10) {
        this.f52562a = str;
        this.f52563b = j10;
        Objects.requireNonNull(od1Var);
        this.f52564c = od1Var;
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8604b
    /* JADX INFO: renamed from: E */
    public final void mo45562E(Bundle bundle) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43671Se)).booleanValue()) {
            this.f52564c.m53810b(this.f52562a, this.f52563b, "0", bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8604b
    /* JADX INFO: renamed from: F2 */
    public final void mo45563F2(Bundle bundle) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43671Se)).booleanValue()) {
            this.f52564c.m53810b(this.f52562a, this.f52563b, "1", bundle);
        }
    }
}
