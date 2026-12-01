package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class wh4 {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArrayList f59094a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public static vh4 m57411a(String str) throws GeneralSecurityException {
        for (vh4 vh4Var : f59094a) {
            if (vh4Var.m56978k()) {
                return vh4Var;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
