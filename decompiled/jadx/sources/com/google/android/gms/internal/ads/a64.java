package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import p614rp.C18227h;

/* JADX INFO: loaded from: classes4.dex */
public final class a64 {
    /* JADX INFO: renamed from: a */
    public static final CharSequence m46043a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final StringBuilder m46044b(StringBuilder sb2, Iterable iterable, String str) {
        m46045c(sb2, iterable.iterator(), str);
        return sb2;
    }

    /* JADX INFO: renamed from: c */
    public static final StringBuilder m46045c(StringBuilder sb2, Iterator it, String str) {
        try {
            if (it.hasNext()) {
                sb2.append(m46043a(it.next()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) str);
                    sb2.append(m46043a(it.next()));
                }
            }
            return sb2;
        } catch (IOException e10) {
            C18227h.m88594a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m46046d(Iterable iterable, String str) {
        Iterator it = iterable.iterator();
        StringBuilder sb2 = new StringBuilder();
        m46045c(sb2, it, str);
        return sb2.toString();
    }
}
