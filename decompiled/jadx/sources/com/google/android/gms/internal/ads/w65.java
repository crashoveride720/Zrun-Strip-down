package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class w65 implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public w65 f58940a;

    /* JADX INFO: renamed from: b */
    public w65 f58941b;

    /* JADX INFO: renamed from: c */
    public w65 f58942c;

    /* JADX INFO: renamed from: d */
    public w65 f58943d;

    /* JADX INFO: renamed from: e */
    public w65 f58944e;

    /* JADX INFO: renamed from: f */
    public final Object f58945f;

    /* JADX INFO: renamed from: g */
    public final boolean f58946g;

    /* JADX INFO: renamed from: h */
    public Object f58947h;

    /* JADX INFO: renamed from: i */
    public int f58948i;

    public w65(boolean z10, w65 w65Var, Object obj, w65 w65Var2, w65 w65Var3) {
        this.f58940a = w65Var;
        this.f58945f = obj;
        this.f58946g = z10;
        this.f58948i = 1;
        this.f58943d = w65Var2;
        this.f58944e = w65Var3;
        w65Var3.f58943d = this;
        w65Var2.f58944e = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f58945f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f58947h;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f58945f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f58947h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f58945f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f58947h;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f58946g) {
            C3582i.m15514a("value == null");
            return null;
        }
        Object obj2 = this.f58947h;
        this.f58947h = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f58945f);
        String strValueOf2 = String.valueOf(this.f58947h);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append("=");
        sb2.append(strValueOf2);
        return sb2.toString();
    }

    public w65(boolean z10) {
        this.f58945f = null;
        this.f58946g = z10;
        this.f58944e = this;
        this.f58943d = this;
    }
}
