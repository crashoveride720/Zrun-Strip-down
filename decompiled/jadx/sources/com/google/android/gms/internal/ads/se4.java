package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class se4 extends je4 {

    /* JADX INFO: renamed from: p */
    public List f56405p;

    public se4(h94 h94Var, boolean z10) {
        super(h94Var, z10, true);
        List listM53777b = h94Var.isEmpty() ? Collections.EMPTY_LIST : oa4.m53777b(h94Var.size());
        for (int i10 = 0; i10 < h94Var.size(); i10++) {
            listM53777b.add(null);
        }
        this.f56405p = listM53777b;
    }

    @Override // com.google.android.gms.internal.ads.je4
    /* JADX INFO: renamed from: F */
    public final void mo51286F(int i10) {
        super.mo51286F(i10);
        this.f56405p = null;
    }

    @Override // com.google.android.gms.internal.ads.je4
    /* JADX INFO: renamed from: N */
    public final void mo51292N(int i10, Object obj) {
        List list = this.f56405p;
        if (list != null) {
            list.set(i10, new re4(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.je4
    /* JADX INFO: renamed from: O */
    public final void mo51293O() {
        List list = this.f56405p;
        if (list != null) {
            mo49719k(mo54677R(list));
        }
    }

    /* JADX INFO: renamed from: R */
    public abstract Object mo54677R(List list);
}
