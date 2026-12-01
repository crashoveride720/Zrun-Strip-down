package com.google.android.gms.internal.ads;

import android.location.Location;
import java.util.Date;
import java.util.Set;
import p049ce.InterfaceC2177e;

/* JADX INFO: loaded from: classes4.dex */
public final class ch0 implements InterfaceC2177e {

    /* JADX INFO: renamed from: a */
    public final Date f45316a;

    /* JADX INFO: renamed from: b */
    public final int f45317b;

    /* JADX INFO: renamed from: c */
    public final Set f45318c;

    /* JADX INFO: renamed from: d */
    public final boolean f45319d;

    /* JADX INFO: renamed from: e */
    public final Location f45320e;

    /* JADX INFO: renamed from: f */
    public final int f45321f;

    /* JADX INFO: renamed from: g */
    public final boolean f45322g;

    public ch0(Date date, int i10, Set set, Location location, boolean z10, int i11, boolean z11, int i12, String str) {
        this.f45316a = date;
        this.f45317b = i10;
        this.f45318c = set;
        this.f45320e = location;
        this.f45319d = z10;
        this.f45321f = i11;
        this.f45322g = z11;
    }

    @Override // p049ce.InterfaceC2177e
    /* JADX INFO: renamed from: a */
    public final int mo9228a() {
        return this.f45321f;
    }

    @Override // p049ce.InterfaceC2177e
    @Deprecated
    /* JADX INFO: renamed from: b */
    public final boolean mo9229b() {
        return this.f45322g;
    }

    @Override // p049ce.InterfaceC2177e
    /* JADX INFO: renamed from: c */
    public final boolean mo9230c() {
        return this.f45319d;
    }

    @Override // p049ce.InterfaceC2177e
    /* JADX INFO: renamed from: d */
    public final Set<String> mo9231d() {
        return this.f45318c;
    }
}
