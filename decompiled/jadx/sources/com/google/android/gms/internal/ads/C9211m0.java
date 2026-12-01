package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.m0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9211m0 {

    /* JADX INFO: renamed from: a */
    public final C9691yw f52346a;

    /* JADX INFO: renamed from: b */
    public final int[] f52347b;

    public C9211m0(C9691yw c9691yw, int[] iArr, int i10) {
        if (iArr.length == 0) {
            t82.m56038f("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f52346a = c9691yw;
        this.f52347b = iArr;
    }
}
