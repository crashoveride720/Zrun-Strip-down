package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class fi5 implements bi5 {

    /* JADX INFO: renamed from: c */
    public static final Object f47598c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile bi5 f47599a;

    /* JADX INFO: renamed from: b */
    public volatile Object f47600b = f47598c;

    public fi5(bi5 bi5Var) {
        this.f47599a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static bi5 m49289a(bi5 bi5Var) {
        return ((bi5Var instanceof fi5) || (bi5Var instanceof rh5)) ? bi5Var : new fi5(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final Object mo45900p() {
        Object obj = this.f47600b;
        if (obj != f47598c) {
            return obj;
        }
        bi5 bi5Var = this.f47599a;
        if (bi5Var == null) {
            return this.f47600b;
        }
        Object objMo45900p = bi5Var.mo45900p();
        this.f47600b = objMo45900p;
        this.f47599a = null;
        return objMo45900p;
    }
}
