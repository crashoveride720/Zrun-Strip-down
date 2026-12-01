package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class rf3 extends d94 {

    /* JADX INFO: renamed from: a */
    public final LinkedList f55596a = new LinkedList();

    @Override // java.util.Collection, java.util.Queue
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        ze3 ze3Var = (ze3) obj;
        int iM58685f = ze3Var.m58685f();
        LinkedList linkedList = this.f55596a;
        if (iM58685f != 3) {
            linkedList.add(ze3Var);
            return true;
        }
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            ze3 ze3Var2 = (ze3) listIterator.next();
            if (ze3Var2.m58685f() == 3) {
                double dM58684e = ze3Var2.m58684e();
                double dM58684e2 = ze3Var.m58684e();
                if (dM58684e < dM58684e2 || (dM58684e == dM58684e2 && ze3Var2.m58682c() > ze3Var.m58682c())) {
                    listIterator.set(ze3Var);
                    ze3Var = ze3Var2;
                }
            }
        }
        linkedList.add(ze3Var);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.c94
    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object mo47700o() {
        return this.f55596a;
    }

    @Override // com.google.android.gms.internal.ads.a94
    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Collection mo46114q() {
        return this.f55596a;
    }

    @Override // com.google.android.gms.internal.ads.d94
    /* JADX INFO: renamed from: r */
    public final Queue mo48123r() {
        return this.f55596a;
    }
}
