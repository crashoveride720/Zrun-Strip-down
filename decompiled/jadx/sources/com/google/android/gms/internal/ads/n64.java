package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class n64 extends u64 {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ u54 f53144h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n64(w64 w64Var, CharSequence charSequence, u54 u54Var) {
        super(w64Var, charSequence);
        this.f53144h = u54Var;
    }

    @Override // com.google.android.gms.internal.ads.u64
    /* JADX INFO: renamed from: c */
    public final int mo53291c(int i10) {
        CharSequence charSequence = this.f57795c;
        int length = charSequence.length();
        g64.m49642m(i10, length, "index");
        while (i10 < length) {
            if (this.f53144h.mo54594b(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.u64
    /* JADX INFO: renamed from: d */
    public final int mo53292d(int i10) {
        return i10 + 1;
    }
}
