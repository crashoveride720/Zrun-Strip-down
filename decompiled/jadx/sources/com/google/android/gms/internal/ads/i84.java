package com.google.android.gms.internal.ads;

import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class i84 {
    /* JADX INFO: renamed from: a */
    public static boolean m50645a(Collection collection, Object obj) {
        collection.getClass();
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}
