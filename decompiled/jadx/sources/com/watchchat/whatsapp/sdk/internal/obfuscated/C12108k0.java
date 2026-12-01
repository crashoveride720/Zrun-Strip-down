package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.system.ErrnoException;
import android.system.OsConstants;
import java.io.IOException;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.k0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12108k0 implements InterfaceC12075N {
    /* JADX INFO: renamed from: a */
    public final boolean m66543a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if (cause instanceof ErrnoException) {
                int i10 = ((ErrnoException) cause).errno;
                return i10 == OsConstants.EAGAIN || i10 == OsConstants.EACCES;
            }
        }
        return false;
    }
}
