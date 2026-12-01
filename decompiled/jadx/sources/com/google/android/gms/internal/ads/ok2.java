package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ok2 extends c71 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok2(sk2 sk2Var, View view, sv0 sv0Var, d91 d91Var, a53 a53Var) {
        super(view, null, d91Var, a53Var);
        Objects.requireNonNull(sk2Var);
    }

    @Override // com.google.android.gms.internal.ads.c71
    /* JADX INFO: renamed from: e */
    public final eg1 mo47666e(Set set) {
        return new eg1(Collections.EMPTY_SET);
    }
}
