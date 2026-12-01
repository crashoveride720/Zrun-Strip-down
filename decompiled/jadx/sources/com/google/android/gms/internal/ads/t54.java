package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class t54 extends r54 {

    /* JADX INFO: renamed from: b */
    public static final int f56848b = Integer.numberOfLeadingZeros(31);

    /* JADX INFO: renamed from: c */
    public static final u54 f56849c = new t54();

    public t54() {
        super("CharMatcher.whitespace()");
    }

    @Override // com.google.android.gms.internal.ads.u54
    /* JADX INFO: renamed from: b */
    public final boolean mo54594b(char c10) {
        return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c10) >>> f56848b) == c10;
    }
}
