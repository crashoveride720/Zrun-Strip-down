package com.google.android.gms.internal.ads;

import p370he.AbstractC14278i1;
import p370he.C14305v;
import p370he.InterfaceC14275h1;

/* JADX INFO: loaded from: classes4.dex */
public final class h11 implements InterfaceC14275h1 {

    /* JADX INFO: renamed from: a */
    public final b01 f49056a;

    /* JADX INFO: renamed from: b */
    public ae1 f49057b;

    /* JADX INFO: renamed from: c */
    public C14305v f49058c;

    public /* synthetic */ h11(b01 b01Var, byte[] bArr) {
        this.f49056a = b01Var;
    }

    @Override // p370he.InterfaceC14275h1
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC14275h1 mo50142a(C14305v c14305v) {
        this.f49058c = c14305v;
        return this;
    }

    @Override // p370he.InterfaceC14275h1
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC14275h1 mo50143b(ae1 ae1Var) {
        this.f49057b = ae1Var;
        return this;
    }

    @Override // p370he.InterfaceC14275h1
    /* JADX INFO: renamed from: k */
    public final AbstractC14278i1 mo50144k() {
        ai5.m46274c(this.f49057b, ae1.class);
        ai5.m46274c(this.f49058c, C14305v.class);
        return new i11(this.f49056a, this.f49058c, new pa1(), new uc1(), new z22(), this.f49057b, null, null);
    }
}
