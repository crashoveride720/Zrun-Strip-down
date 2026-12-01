package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class n94 {

    /* JADX INFO: renamed from: a */
    public final Object f53204a;

    /* JADX INFO: renamed from: b */
    public final Object f53205b;

    /* JADX INFO: renamed from: c */
    public final Object f53206c;

    public n94(Object obj, Object obj2, Object obj3) {
        this.f53204a = obj;
        this.f53205b = obj2;
        this.f53206c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final IllegalArgumentException m53322a() {
        Object obj = this.f53206c;
        Object obj2 = this.f53205b;
        Object obj3 = this.f53204a;
        String strValueOf = String.valueOf(obj3);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(obj3);
        String strValueOf4 = String.valueOf(obj);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        StringBuilder sb2 = new StringBuilder(length + 33 + length2 + 5 + strValueOf3.length() + 1 + strValueOf4.length());
        sb2.append("Multiple entries with same key: ");
        sb2.append(strValueOf);
        sb2.append("=");
        sb2.append(strValueOf2);
        sb2.append(" and ");
        sb2.append(strValueOf3);
        sb2.append("=");
        sb2.append(strValueOf4);
        return new IllegalArgumentException(sb2.toString());
    }
}
