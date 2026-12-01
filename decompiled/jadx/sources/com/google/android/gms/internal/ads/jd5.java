package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class jd5 extends vy4 {

    /* JADX INFO: renamed from: b */
    public final int f50736b;

    public jd5(z15 z15Var, int i10, int i11) {
        super(m51272b(2008, 1));
        this.f50736b = 1;
    }

    /* JADX INFO: renamed from: a */
    public static jd5 m51271a(IOException iOException, z15 z15Var, int i10) {
        int i11;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = 1004;
        } else {
            i11 = (message == null || !o54.m53735a(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i11 == 2007 ? new ic5(iOException, z15Var) : new jd5(iOException, z15Var, i11, i10);
    }

    /* JADX INFO: renamed from: b */
    public static int m51272b(int i10, int i11) {
        if (i10 == 2000) {
            return i11 != 1 ? 2000 : 2001;
        }
        return i10;
    }

    public jd5(IOException iOException, z15 z15Var, int i10, int i11) {
        super(iOException, m51272b(i10, i11));
        this.f50736b = i11;
    }

    public jd5(String str, z15 z15Var, int i10, int i11) {
        super(str, m51272b(i10, i11));
        this.f50736b = i11;
    }

    public jd5(String str, IOException iOException, z15 z15Var, int i10, int i11) {
        super(str, iOException, m51272b(i10, i11));
        this.f50736b = i11;
    }
}
