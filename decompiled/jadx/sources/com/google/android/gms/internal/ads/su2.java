package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class su2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f56603a;

    /* JADX INFO: renamed from: b */
    public final t53 f56604b;

    /* JADX INFO: renamed from: c */
    public final PackageInfo f56605c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21190o1 f56606d;

    public su2(tf4 tf4Var, t53 t53Var, PackageInfo packageInfo, InterfaceC21190o1 interfaceC21190o1) {
        this.f56603a = tf4Var;
        this.f56604b = t53Var;
        this.f56605c = packageInfo;
        this.f56606d = interfaceC21190o1;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ tu2 m55846a() {
        return new tu2(this.f56604b, this.f56605c, this.f56606d);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f56603a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.ru2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f55815a.m55846a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 26;
    }
}
