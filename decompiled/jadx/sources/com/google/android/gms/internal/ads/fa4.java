package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class fa4 {
    /* JADX INFO: renamed from: a */
    public static Object m49160a(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    /* JADX INFO: renamed from: b */
    public static void m49161b(Iterator it) {
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }
}
