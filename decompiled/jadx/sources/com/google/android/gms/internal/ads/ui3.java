package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class ui3 {

    /* JADX INFO: renamed from: a */
    public final oh3 f57959a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f57960b;

    public ui3(oh3 oh3Var, String str) {
        ArrayList arrayList = new ArrayList();
        this.f57960b = arrayList;
        this.f57959a = oh3Var;
        arrayList.add(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m56601a(String str) {
        this.f57960b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public final oh3 m56602b() {
        return this.f57959a;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m56603c() {
        return this.f57960b;
    }
}
