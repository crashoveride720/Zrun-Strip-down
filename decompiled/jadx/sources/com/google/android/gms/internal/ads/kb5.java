package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class kb5 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final x85 f51310a;

    /* JADX INFO: renamed from: b */
    public Object f51311b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ nb5 f51312c;

    public kb5(nb5 nb5Var, x85 x85Var, Object obj) {
        Objects.requireNonNull(nb5Var);
        this.f51312c = nb5Var;
        this.f51310a = x85Var;
        this.f51311b = obj;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m51766b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: a */
    public final x85 m51767a() {
        return this.f51310a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f51310a.compareTo(((kb5) obj).f51310a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return m51766b(this.f51310a, entry.getKey()) && m51766b(this.f51311b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f51310a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f51311b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        x85 x85Var = this.f51310a;
        int iHashCode = x85Var == null ? 0 : x85Var.hashCode();
        Object obj = this.f51311b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f51312c.m53376e();
        Object obj2 = this.f51311b;
        this.f51311b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f51310a);
        String strValueOf2 = String.valueOf(this.f51311b);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append("=");
        sb2.append(strValueOf2);
        return sb2.toString();
    }
}
