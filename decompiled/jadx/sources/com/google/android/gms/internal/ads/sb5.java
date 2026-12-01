package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class sb5 extends RuntimeException {
    public sb5(ra5 ra5Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    /* JADX INFO: renamed from: a */
    public final ca5 m55614a() {
        return new ca5(getMessage());
    }
}
