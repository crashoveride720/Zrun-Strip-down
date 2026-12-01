package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.drm.C8537c;
import p438kd.C15329z;
import p438kd.InterfaceC15299d0;
import p438kd.InterfaceC15317n;
import p456ld.C15678a;
import p603rc.C18060g;
import p603rc.InterfaceC18058f;
import p603rc.InterfaceC18082r;
import p727xb.InterfaceC20124q;
import p728xc.C20133a;
import p728xc.InterfaceC20134b;

/* JADX INFO: loaded from: classes3.dex */
public final class SsMediaSource$Factory implements InterfaceC18082r.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20134b f41921a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15317n.a f41922b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18058f f41923c;

    /* JADX INFO: renamed from: d */
    public InterfaceC20124q f41924d;

    /* JADX INFO: renamed from: e */
    public InterfaceC15299d0 f41925e;

    /* JADX INFO: renamed from: f */
    public long f41926f;

    public SsMediaSource$Factory(InterfaceC20134b interfaceC20134b, InterfaceC15317n.a aVar) {
        this.f41921a = (InterfaceC20134b) C15678a.m80393e(interfaceC20134b);
        this.f41922b = aVar;
        this.f41924d = new C8537c();
        this.f41925e = new C15329z();
        this.f41926f = 30000L;
        this.f41923c = new C18060g();
    }

    public SsMediaSource$Factory(InterfaceC15317n.a aVar) {
        this(new C20133a(aVar), aVar);
    }
}
