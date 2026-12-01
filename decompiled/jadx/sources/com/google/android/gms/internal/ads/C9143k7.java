package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.k7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9143k7 extends C9367q6 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC8920e7 f51199b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9181l7 f51200c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9143k7(C9181l7 c9181l7, InterfaceC8920e7 interfaceC8920e7, InterfaceC8920e7 interfaceC8920e8) {
        super(interfaceC8920e7);
        this.f51199b = interfaceC8920e8;
        Objects.requireNonNull(c9181l7);
        this.f51200c = c9181l7;
    }

    @Override // com.google.android.gms.internal.ads.C9367q6, com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        C8846c7 c8846c7Mo46908a = this.f51199b.mo46908a(j10);
        C8958f7 c8958f7 = c8846c7Mo46908a.f45161a;
        long j11 = c8958f7.f47380a;
        C9181l7 c9181l7 = this.f51200c;
        C8958f7 c8958f8 = new C8958f7(j11, c8958f7.f47381b + c9181l7.m52154a());
        C8958f7 c8958f9 = c8846c7Mo46908a.f45162b;
        return new C8846c7(c8958f8, new C8958f7(c8958f9.f47380a, c8958f9.f47381b + c9181l7.m52154a()));
    }
}
