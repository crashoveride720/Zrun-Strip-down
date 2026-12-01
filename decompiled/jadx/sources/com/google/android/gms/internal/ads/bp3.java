package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class bp3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f44619a;

    public bp3(bi5 bi5Var) {
        this.f44619a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static bp3 m47187a(bi5 bi5Var) {
        return new bp3(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        File dir = ((Context) this.f44619a.mo45900p()).getDir("yqzdkcache", 0);
        ai5.m46273b(dir);
        return dir;
    }
}
