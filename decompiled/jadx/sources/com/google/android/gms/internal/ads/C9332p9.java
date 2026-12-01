package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.p9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9332p9 {

    /* JADX INFO: renamed from: a */
    public final String f54285a;

    /* JADX INFO: renamed from: b */
    public final C9216m5 f54286b;

    /* JADX INFO: renamed from: c */
    public final C9178l4 f54287c;

    /* JADX INFO: renamed from: d */
    public final C9447sc f54288d;

    /* JADX INFO: renamed from: e */
    public final C8839c0 f54289e;

    /* JADX INFO: renamed from: f */
    public final C9256n7 f54290f;

    static {
        new qz5().m54903c();
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ C9332p9(String str, C8878d1 c8878d1, C9216m5 c9216m5, C9178l4 c9178l4, C9447sc c9447sc, C9256n7 c9256n7, byte[] bArr) {
        this.f54285a = str;
        this.f54286b = c9216m5;
        this.f54287c = c9178l4;
        this.f54288d = c9447sc;
        this.f54289e = c8878d1;
        this.f54290f = c9256n7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9332p9)) {
            return false;
        }
        C9332p9 c9332p9 = (C9332p9) obj;
        return Objects.equals(this.f54285a, c9332p9.f54285a) && this.f54289e.equals(c9332p9.f54289e) && Objects.equals(this.f54286b, c9332p9.f54286b) && Objects.equals(this.f54287c, c9332p9.f54287c) && Objects.equals(this.f54288d, c9332p9.f54288d) && Objects.equals(this.f54290f, c9332p9.f54290f);
    }

    public final int hashCode() {
        int iHashCode = this.f54285a.hashCode() * 31;
        C9216m5 c9216m5 = this.f54286b;
        return (((((((iHashCode + (c9216m5 != null ? c9216m5.hashCode() : 0)) * 31) + this.f54287c.hashCode()) * 31) + this.f54289e.hashCode()) * 31) + this.f54288d.hashCode()) * 31;
    }
}
