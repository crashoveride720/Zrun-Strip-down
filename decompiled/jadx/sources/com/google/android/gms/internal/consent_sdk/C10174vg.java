package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.vg */
/* JADX INFO: loaded from: classes4.dex */
public final class C10174vg {

    /* JADX INFO: renamed from: a */
    public final C10154ug f62153a;

    public C10174vg(EnumC9996mi enumC9996mi, Object obj, EnumC9996mi enumC9996mi2, Object obj2) {
        this.f62153a = new C10154ug(enumC9996mi, "", enumC9996mi2, obj2);
    }

    /* JADX INFO: renamed from: b */
    public static int m59406b(C10154ug c10154ug, Object obj, Object obj2) {
        return C10093rf.m59325a(c10154ug.f62138a, 1, obj) + C10093rf.m59325a(c10154ug.f62139b, 2, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static C10174vg m59407d(EnumC9996mi enumC9996mi, Object obj, EnumC9996mi enumC9996mi2, Object obj2) {
        return new C10174vg(enumC9996mi, "", enumC9996mi2, obj2);
    }

    /* JADX INFO: renamed from: a */
    public final int m59408a(int i10, Object obj, Object obj2) {
        C10154ug c10154ug = this.f62153a;
        int iM59001d = AbstractC9853ff.m59001d(i10 << 3);
        int iM59406b = m59406b(c10154ug, obj, obj2);
        return iM59001d + AbstractC9853ff.m59001d(iM59406b) + iM59406b;
    }

    /* JADX INFO: renamed from: c */
    public final C10154ug m59409c() {
        return this.f62153a;
    }
}
