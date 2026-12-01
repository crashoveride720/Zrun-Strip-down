package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class by5 extends vx5 {

    /* JADX INFO: renamed from: e */
    public static final Object f44804e = new Object();

    /* JADX INFO: renamed from: c */
    public final Object f44805c;

    /* JADX INFO: renamed from: d */
    public final Object f44806d;

    public by5(AbstractC9653xv abstractC9653xv, Object obj, Object obj2) {
        super(abstractC9653xv);
        this.f44805c = obj;
        this.f44806d = obj2;
    }

    /* JADX INFO: renamed from: p */
    public static by5 m47401p(C9332p9 c9332p9) {
        return new by5(new cy5(c9332p9), C9615wu.f59351o, f44804e);
    }

    /* JADX INFO: renamed from: q */
    public static by5 m47402q(AbstractC9653xv abstractC9653xv, Object obj, Object obj2) {
        return new by5(abstractC9653xv, obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.vx5, com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: b */
    public final C9615wu mo47403b(int i10, C9615wu c9615wu, long j10) {
        this.f58804b.mo47403b(i10, c9615wu, j10);
        if (Objects.equals(c9615wu.f59353a, this.f44805c)) {
            c9615wu.f59353a = C9615wu.f59351o;
        }
        return c9615wu;
    }

    @Override // com.google.android.gms.internal.ads.vx5, com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: d */
    public final C9539ut mo47404d(int i10, C9539ut c9539ut, boolean z10) {
        this.f58804b.mo47404d(i10, c9539ut, z10);
        if (Objects.equals(c9539ut.f58075b, this.f44806d) && z10) {
            c9539ut.f58075b = f44804e;
        }
        return c9539ut;
    }

    @Override // com.google.android.gms.internal.ads.vx5, com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: e */
    public final int mo47405e(Object obj) {
        Object obj2;
        if (f44804e.equals(obj) && (obj2 = this.f44806d) != null) {
            obj = obj2;
        }
        return this.f58804b.mo47405e(obj);
    }

    @Override // com.google.android.gms.internal.ads.vx5, com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: f */
    public final Object mo47406f(int i10) {
        Object objMo47406f = this.f58804b.mo47406f(i10);
        return Objects.equals(objMo47406f, this.f44806d) ? f44804e : objMo47406f;
    }

    /* JADX INFO: renamed from: r */
    public final by5 m47407r(AbstractC9653xv abstractC9653xv) {
        return new by5(abstractC9653xv, this.f44805c, this.f44806d);
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object m47408s() {
        return this.f44806d;
    }
}
