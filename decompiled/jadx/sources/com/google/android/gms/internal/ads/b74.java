package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class b74 implements z64 {

    /* JADX INFO: renamed from: a */
    public final f74 f44350a = new f74();

    /* JADX INFO: renamed from: b */
    public volatile z64 f44351b;

    /* JADX INFO: renamed from: c */
    public Object f44352c;

    public b74(z64 z64Var) {
        this.f44351b = z64Var;
    }

    @Override // com.google.android.gms.internal.ads.z64
    /* JADX INFO: renamed from: k */
    public final Object mo46013k() {
        if (this.f44351b != null) {
            synchronized (this.f44350a) {
                try {
                    if (this.f44351b != null) {
                        Object objMo46013k = this.f44351b.mo46013k();
                        this.f44352c = objMo46013k;
                        this.f44351b = null;
                        return objMo46013k;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f44352c;
    }

    public final String toString() {
        Object string = this.f44351b;
        if (string == null) {
            String strValueOf = String.valueOf(this.f44352c);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
            sb2.append("<supplier that returned ");
            sb2.append(strValueOf);
            sb2.append(">");
            string = sb2.toString();
        }
        String string2 = string.toString();
        StringBuilder sb3 = new StringBuilder(string2.length() + 19);
        sb3.append("Suppliers.memoize(");
        sb3.append(string2);
        sb3.append(")");
        return sb3.toString();
    }
}
