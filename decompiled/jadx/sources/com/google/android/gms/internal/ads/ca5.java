package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ca5 extends IOException {

    /* JADX INFO: renamed from: a */
    public boolean f45223a;

    public ca5(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    /* JADX INFO: renamed from: a */
    public final void m47705a() {
        this.f45223a = true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m47706b() {
        return this.f45223a;
    }

    public ca5(String str) {
        super(str);
    }

    public ca5(String str, IOException iOException) {
        super("Unable to parse map entry.", iOException);
    }
}
