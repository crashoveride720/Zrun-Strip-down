package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes4.dex */
public final class fs5 {

    /* JADX INFO: renamed from: a */
    public final SparseBooleanArray f47731a;

    /* JADX INFO: renamed from: a */
    public final boolean m49443a(int i10) {
        return this.f47731a.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public final int m49444b() {
        return this.f47731a.size();
    }

    /* JADX INFO: renamed from: c */
    public final int m49445c(int i10) {
        SparseBooleanArray sparseBooleanArray = this.f47731a;
        g64.m49641l(i10, sparseBooleanArray.size(), "index");
        return sparseBooleanArray.keyAt(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fs5) {
            return this.f47731a.equals(((fs5) obj).f47731a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f47731a.hashCode();
    }
}
