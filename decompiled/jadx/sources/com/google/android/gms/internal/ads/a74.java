package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class a74 implements Serializable, z64 {

    /* JADX INFO: renamed from: a */
    public final transient f74 f42607a = new f74();

    /* JADX INFO: renamed from: b */
    public final z64 f42608b;

    /* JADX INFO: renamed from: c */
    public volatile transient boolean f42609c;

    /* JADX INFO: renamed from: d */
    public transient Object f42610d;

    public a74(z64 z64Var) {
        this.f42608b = z64Var;
    }

    @Override // com.google.android.gms.internal.ads.z64
    /* JADX INFO: renamed from: k */
    public final Object mo46013k() {
        if (!this.f42609c) {
            synchronized (this.f42607a) {
                try {
                    if (!this.f42609c) {
                        Object objMo46013k = this.f42608b.mo46013k();
                        this.f42610d = objMo46013k;
                        this.f42609c = true;
                        return objMo46013k;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f42610d;
    }

    public final String toString() {
        Object string;
        if (this.f42609c) {
            String strValueOf = String.valueOf(this.f42610d);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
            sb2.append("<supplier that returned ");
            sb2.append(strValueOf);
            sb2.append(">");
            string = sb2.toString();
        } else {
            string = this.f42608b;
        }
        String string2 = string.toString();
        StringBuilder sb3 = new StringBuilder(string2.length() + 19);
        sb3.append("Suppliers.memoize(");
        sb3.append(string2);
        sb3.append(")");
        return sb3.toString();
    }
}
