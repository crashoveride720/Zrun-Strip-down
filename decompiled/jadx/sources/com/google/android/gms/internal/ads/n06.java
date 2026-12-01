package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class n06 {

    /* JADX INFO: renamed from: d */
    public static final n06 f53059d = new n06(new C9691yw[0]);

    /* JADX INFO: renamed from: a */
    public final int f53060a;

    /* JADX INFO: renamed from: b */
    public final m94 f53061b;

    /* JADX INFO: renamed from: c */
    public int f53062c;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
    }

    public n06(C9691yw... c9691ywArr) {
        this.f53061b = m94.m52743z(c9691ywArr);
        this.f53060a = c9691ywArr.length;
        int i10 = 0;
        while (i10 < this.f53061b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f53061b.size(); i12++) {
                if (((C9691yw) this.f53061b.get(i10)).equals(this.f53061b.get(i12))) {
                    t82.m56038f("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C9691yw m53225a(int i10) {
        return (C9691yw) this.f53061b.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public final int m53226b(C9691yw c9691yw) {
        int iIndexOf = this.f53061b.indexOf(c9691yw);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final m94 m53227c() {
        return m94.m52742y(oa4.m53778c(this.f53061b, new x54() { // from class: com.google.android.gms.internal.ads.m06
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                n06 n06Var = n06.f53059d;
                return Integer.valueOf(((C9691yw) obj).f60525c);
            }
        }));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n06.class == obj.getClass()) {
            n06 n06Var = (n06) obj;
            if (this.f53060a == n06Var.f53060a && this.f53061b.equals(n06Var.f53061b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f53062c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = this.f53061b.hashCode();
        this.f53062c = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.f53061b.toString();
    }
}
