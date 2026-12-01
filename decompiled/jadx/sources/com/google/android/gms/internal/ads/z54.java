package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class z54 extends w54 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Pattern f60818a;

    public z54(Pattern pattern) {
        pattern.getClass();
        this.f60818a = pattern;
    }

    @Override // com.google.android.gms.internal.ads.w54
    /* JADX INFO: renamed from: a */
    public final v54 mo57253a(CharSequence charSequence) {
        return new y54(this.f60818a.matcher(charSequence));
    }

    public final String toString() {
        return this.f60818a.toString();
    }
}
