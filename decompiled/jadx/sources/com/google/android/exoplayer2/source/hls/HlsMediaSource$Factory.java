package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.drm.C8537c;
import p438kd.C15329z;
import p438kd.InterfaceC15299d0;
import p438kd.InterfaceC15317n;
import p456ld.C15678a;
import p603rc.C18060g;
import p603rc.InterfaceC18058f;
import p603rc.InterfaceC18082r;
import p702wc.C19697a;
import p702wc.C19699c;
import p702wc.InterfaceC19700d;
import p702wc.InterfaceC19701e;
import p727xb.InterfaceC20124q;
import vc.C19322a;
import vc.InterfaceC19324c;
import vc.InterfaceC19325d;

/* JADX INFO: loaded from: classes3.dex */
public final class HlsMediaSource$Factory implements InterfaceC18082r.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19324c f41908a;

    /* JADX INFO: renamed from: b */
    public InterfaceC19325d f41909b;

    /* JADX INFO: renamed from: c */
    public InterfaceC19700d f41910c;

    /* JADX INFO: renamed from: d */
    public InterfaceC19701e f41911d;

    /* JADX INFO: renamed from: e */
    public InterfaceC18058f f41912e;

    /* JADX INFO: renamed from: f */
    public InterfaceC20124q f41913f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15299d0 f41914g;

    /* JADX INFO: renamed from: h */
    public boolean f41915h;

    /* JADX INFO: renamed from: i */
    public int f41916i;

    /* JADX INFO: renamed from: j */
    public long f41917j;

    public HlsMediaSource$Factory(InterfaceC19324c interfaceC19324c) {
        this.f41908a = (InterfaceC19324c) C15678a.m80393e(interfaceC19324c);
        this.f41913f = new C8537c();
        this.f41910c = new C19697a();
        this.f41911d = C19699c.f98406a;
        this.f41909b = InterfaceC19325d.f97741a;
        this.f41914g = new C15329z();
        this.f41912e = new C18060g();
        this.f41916i = 1;
        this.f41917j = -9223372036854775807L;
        this.f41915h = true;
    }

    public HlsMediaSource$Factory(InterfaceC15317n.a aVar) {
        this(new C19322a(aVar));
    }
}
