package com.google.android.gms.internal.consent_sdk;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.rh */
/* JADX INFO: loaded from: classes4.dex */
public final class C10095rh implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a */
    public final Comparable f62047a;

    /* JADX INFO: renamed from: b */
    public Object f62048b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10175vh f62049c;

    public C10095rh(C10175vh c10175vh, Comparable comparable, Object obj) {
        Objects.requireNonNull(c10175vh);
        this.f62049c = c10175vh;
        this.f62047a = comparable;
        this.f62048b = obj;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m59339b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: a */
    public final Comparable m59340a() {
        return this.f62047a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f62047a.compareTo(((C10095rh) obj).f62047a);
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
        return m59339b(this.f62047a, entry.getKey()) && m59339b(this.f62048b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f62047a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f62048b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f62047a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f62048b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f62049c.m59423r();
        Object obj2 = this.f62048b;
        this.f62048b = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f62047a) + "=" + String.valueOf(this.f62048b);
    }
}
