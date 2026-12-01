package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.drm.C8537c;
import p438kd.C15329z;
import p438kd.InterfaceC15299d0;
import p438kd.InterfaceC15317n;
import p456ld.C15678a;
import p603rc.C18060g;
import p603rc.InterfaceC18058f;
import p603rc.InterfaceC18082r;
import p656uc.C19051b;
import p656uc.InterfaceC19050a;
import p727xb.InterfaceC20124q;

/* JADX INFO: loaded from: classes3.dex */
public final class DashMediaSource$Factory implements InterfaceC18082r.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19050a f41902a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15317n.a f41903b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20124q f41904c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18058f f41905d;

    /* JADX INFO: renamed from: e */
    public InterfaceC15299d0 f41906e;

    /* JADX INFO: renamed from: f */
    public long f41907f;

    public DashMediaSource$Factory(InterfaceC19050a interfaceC19050a, InterfaceC15317n.a aVar) {
        this.f41902a = (InterfaceC19050a) C15678a.m80393e(interfaceC19050a);
        this.f41903b = aVar;
        this.f41904c = new C8537c();
        this.f41906e = new C15329z();
        this.f41907f = 30000L;
        this.f41905d = new C18060g();
    }

    public DashMediaSource$Factory(InterfaceC15317n.a aVar) {
        this(new C19051b(aVar), aVar);
    }
}
