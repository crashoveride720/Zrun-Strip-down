package com.google.android.gms.common.internal;

import android.content.ComponentName;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.w0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8715w0 {

    /* JADX INFO: renamed from: a */
    public final String f42360a;

    /* JADX INFO: renamed from: b */
    public final String f42361b;

    /* JADX INFO: renamed from: c */
    public final ComponentName f42362c;

    /* JADX INFO: renamed from: d */
    public final int f42363d;

    /* JADX INFO: renamed from: e */
    public final boolean f42364e;

    public C8715w0(String str, String str2, int i10, boolean z10) {
        C8690k.m45794f(str);
        this.f42360a = str;
        C8690k.m45794f(str2);
        this.f42361b = str2;
        this.f42362c = null;
        this.f42363d = 4225;
        this.f42364e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final String m45828a() {
        return this.f42360a;
    }

    /* JADX INFO: renamed from: b */
    public final String m45829b() {
        return this.f42361b;
    }

    /* JADX INFO: renamed from: c */
    public final ComponentName m45830c() {
        return this.f42362c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m45831d() {
        return this.f42364e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8715w0)) {
            return false;
        }
        C8715w0 c8715w0 = (C8715w0) obj;
        return C8688j.m45785a(this.f42360a, c8715w0.f42360a) && C8688j.m45785a(this.f42361b, c8715w0.f42361b) && C8688j.m45785a(this.f42362c, c8715w0.f42362c) && this.f42364e == c8715w0.f42364e;
    }

    public final int hashCode() {
        return C8688j.m45786b(this.f42360a, this.f42361b, this.f42362c, 4225, Boolean.valueOf(this.f42364e));
    }

    public final String toString() {
        String str = this.f42360a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f42362c;
        C8690k.m45797i(componentName);
        return componentName.flattenToString();
    }
}
