package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class th5 implements sh5, lh5 {

    /* JADX INFO: renamed from: b */
    public static final th5 f57031b = new th5(null);

    /* JADX INFO: renamed from: a */
    public final Object f57032a;

    public th5(Object obj) {
        this.f57032a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static sh5 m56149a(Object obj) {
        ai5.m46272a(obj, "instance cannot be null");
        return new th5(obj);
    }

    /* JADX INFO: renamed from: b */
    public static sh5 m56150b(Object obj) {
        return obj == null ? f57031b : new th5(obj);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final Object mo45900p() {
        return this.f57032a;
    }
}
