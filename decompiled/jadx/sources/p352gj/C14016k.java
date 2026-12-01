package p352gj;

import java.util.Locale;
import p490n6.C16412h0;

/* JADX INFO: renamed from: gj.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C14016k {

    /* JADX INFO: renamed from: a */
    public final String f77535a;

    /* JADX INFO: renamed from: b */
    public final String f77536b;

    /* JADX INFO: renamed from: c */
    public final int f77537c;

    /* JADX INFO: renamed from: d */
    public final EnumC14027v f77538d;

    /* JADX INFO: renamed from: e */
    public final byte[] f77539e;

    public C14016k(String str, String str2, int i10, EnumC14027v enumC14027v, byte[] bArr) {
        String lowerCase = str == null ? null : str.trim().toLowerCase(Locale.US);
        if (lowerCase == null || lowerCase.isEmpty()) {
            C16412h0.m82600a("DiscoveredDevice: mac must not be null/empty");
            throw null;
        }
        this.f77535a = lowerCase;
        this.f77536b = str2;
        this.f77537c = i10;
        this.f77538d = enumC14027v;
        this.f77539e = bArr;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("DiscoveredDevice{mac=");
        sb2.append(this.f77535a);
        sb2.append(", name=");
        sb2.append(this.f77536b);
        sb2.append(", rssi=");
        sb2.append(this.f77537c);
        sb2.append(", protocol=");
        sb2.append(this.f77538d);
        sb2.append(", scanRecord=");
        if (this.f77539e == null) {
            str = "null";
        } else {
            str = this.f77539e.length + "B";
        }
        sb2.append(str);
        sb2.append('}');
        return sb2.toString();
    }
}
