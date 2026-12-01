package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.db */
/* JADX INFO: loaded from: classes3.dex */
public class C11845db {

    /* JADX INFO: renamed from: a */
    public final String f67319a;

    /* JADX INFO: renamed from: b */
    public final byte f67320b;

    /* JADX INFO: renamed from: c */
    public final short f67321c;

    public C11845db(String str, byte b10, short s10) {
        this.f67319a = str;
        this.f67320b = b10;
        this.f67321c = s10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m65016a(C11845db c11845db) {
        return this.f67320b == c11845db.f67320b && this.f67321c == c11845db.f67321c;
    }

    public String toString() {
        return "<TField name:'" + this.f67319a + "' type:" + ((int) this.f67320b) + " field-id:" + ((int) this.f67321c) + ">";
    }

    public C11845db() {
        this("", (byte) 0, (short) 0);
    }
}
