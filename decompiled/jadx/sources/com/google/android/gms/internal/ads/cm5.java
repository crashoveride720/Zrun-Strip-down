package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class cm5 extends RuntimeException {
    public cm5(int i10) {
        super(i10 != 1 ? i10 != 2 ? "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.");
    }
}
