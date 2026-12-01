package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class ba4 extends h74 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Iterator f44375c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ i64 f44376d;

    public ba4(Iterator it, i64 i64Var) {
        this.f44375c = it;
        this.f44376d = i64Var;
    }

    @Override // com.google.android.gms.internal.ads.h74
    /* JADX INFO: renamed from: a */
    public final Object mo46898a() {
        i64 i64Var;
        Object next;
        do {
            Iterator it = this.f44375c;
            if (!it.hasNext()) {
                m50193b();
                return null;
            }
            i64Var = this.f44376d;
            next = it.next();
        } while (!i64Var.mo48098a(next));
        return next;
    }
}
