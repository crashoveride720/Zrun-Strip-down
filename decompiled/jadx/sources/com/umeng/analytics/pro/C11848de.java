package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.de */
/* JADX INFO: loaded from: classes3.dex */
public final class C11848de {

    /* JADX INFO: renamed from: a */
    public final String f67327a;

    /* JADX INFO: renamed from: b */
    public final byte f67328b;

    /* JADX INFO: renamed from: c */
    public final int f67329c;

    public C11848de(String str, byte b10, int i10) {
        this.f67327a = str;
        this.f67328b = b10;
        this.f67329c = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m65017a(C11848de c11848de) {
        return this.f67327a.equals(c11848de.f67327a) && this.f67328b == c11848de.f67328b && this.f67329c == c11848de.f67329c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C11848de) {
            return m65017a((C11848de) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.f67327a + "' type: " + ((int) this.f67328b) + " seqid:" + this.f67329c + ">";
    }

    public C11848de() {
        this("", (byte) 0, 0);
    }
}
