package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class qe4 extends se4 {
    public qe4(h94 h94Var, boolean z10) {
        super(h94Var, z10);
        m51291M();
    }

    @Override // com.google.android.gms.internal.ads.se4
    /* JADX INFO: renamed from: R */
    public final /* bridge */ /* synthetic */ Object mo54677R(List list) {
        ArrayList arrayListM53777b = oa4.m53777b(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            re4 re4Var = (re4) it.next();
            arrayListM53777b.add(re4Var != null ? re4Var.f55578a : null);
        }
        return Collections.unmodifiableList(arrayListM53777b);
    }
}
