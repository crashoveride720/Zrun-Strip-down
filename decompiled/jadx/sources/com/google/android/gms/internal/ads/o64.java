package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes4.dex */
public final class o64 extends u64 {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ v54 f53703h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o64(w64 w64Var, CharSequence charSequence, v54 v54Var) {
        super(w64Var, charSequence);
        this.f53703h = v54Var;
    }

    @Override // com.google.android.gms.internal.ads.u64
    /* JADX INFO: renamed from: c */
    public final int mo53291c(int i10) {
        Matcher matcher = ((y54) this.f53703h).f60104a;
        if (matcher.find(i10)) {
            return matcher.start();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.u64
    /* JADX INFO: renamed from: d */
    public final int mo53292d(int i10) {
        return ((y54) this.f53703h).f60104a.end();
    }
}
