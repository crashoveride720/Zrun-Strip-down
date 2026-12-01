package com.google.android.gms.internal.ads;

import android.view.View;
import p657ud.InterfaceC19058g;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class s40 extends t40 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19058g f56193a;

    /* JADX INFO: renamed from: b */
    public final String f56194b;

    /* JADX INFO: renamed from: c */
    public final String f56195c;

    public s40(InterfaceC19058g interfaceC19058g, String str, String str2) {
        this.f56193a = interfaceC19058g;
        this.f56194b = str;
        this.f56195c = str2;
    }

    @Override // com.google.android.gms.internal.ads.u40
    /* JADX INFO: renamed from: O */
    public final void mo55436O(InterfaceC19071a interfaceC19071a) {
        if (interfaceC19071a == null) {
            return;
        }
        this.f56193a.mo47828a((View) BinderC19072b.m92463z0(interfaceC19071a));
    }

    @Override // com.google.android.gms.internal.ads.u40
    /* JADX INFO: renamed from: i */
    public final void mo55437i() {
        this.f56193a.zzc();
    }

    @Override // com.google.android.gms.internal.ads.u40
    /* JADX INFO: renamed from: j */
    public final void mo55438j() {
        this.f56193a.mo47830p();
    }

    @Override // com.google.android.gms.internal.ads.u40
    /* JADX INFO: renamed from: k */
    public final String mo55439k() {
        return this.f56194b;
    }

    @Override // com.google.android.gms.internal.ads.u40
    /* JADX INFO: renamed from: p */
    public final String mo55440p() {
        return this.f56195c;
    }
}
