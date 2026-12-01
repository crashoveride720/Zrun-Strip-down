package com.watchchat.whatsapp.sdk;

import android.content.Context;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12077P;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12076O;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12078Q;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12079S;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12108k0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12110l0;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class WaInstallationIdentity {
    public final String appPackage;
    public final String clientDeviceId;
    public final long createdAtMillis;
    public final int schemaVersion = 1;

    public WaInstallationIdentity(C12078Q c12078q) {
        this.clientDeviceId = c12078q.f69046a;
        this.createdAtMillis = c12078q.f69047b;
        this.appPackage = c12078q.f69048c;
    }

    /* JADX INFO: renamed from: a */
    public static WaException m66208a(IOException iOException) {
        String strM66461a = iOException instanceof C12076O ? AbstractC12077P.m66461a(((C12076O) iOException).f69045a) : "STORAGE";
        return new WaException(WaErrorCode.INSTALLATION_ID_UNAVAILABLE, "Installation identity unavailable: ".concat(strM66461a), "STORAGE".equals(strM66461a) || "LOCK_TIMEOUT".equals(strM66461a) || "INTERRUPTED".equals(strM66461a), 0L, iOException);
    }

    public static WaInstallationIdentity getOrCreate(Context context) {
        try {
            Objects.requireNonNull(context, C11869f.f67397X);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (context.isDeviceProtectedStorage()) {
                throw new C12110l0();
            }
            return new WaInstallationIdentity(new C12079S(context.getNoBackupFilesDir(), context.getPackageName(), new C12108k0()).m66466a(true));
        } catch (IOException e10) {
            throw m66208a(e10);
        }
    }

    public static WaInstallationIdentity readExisting(Context context) {
        try {
            Objects.requireNonNull(context, C11869f.f67397X);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (context.isDeviceProtectedStorage()) {
                throw new C12110l0();
            }
            C12078Q c12078qM66466a = new C12079S(context.getNoBackupFilesDir(), context.getPackageName(), new C12108k0()).m66466a(false);
            if (c12078qM66466a == null) {
                return null;
            }
            return new WaInstallationIdentity(c12078qM66466a);
        } catch (IOException e10) {
            throw m66208a(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66209a(File file) {
        FileDescriptor fileDescriptorOpen = null;
        try {
            try {
                fileDescriptorOpen = Os.open(file.getPath(), OsConstants.O_RDONLY, 0);
                Os.fsync(fileDescriptorOpen);
                if (fileDescriptorOpen != null) {
                    try {
                        Os.close(fileDescriptorOpen);
                    } catch (ErrnoException e10) {
                        throw new IOException("installation storage close failed", e10);
                    }
                }
            } catch (ErrnoException e11) {
                throw new IOException("installation storage synchronization failed", e11);
            }
        } catch (Throwable th2) {
            if (fileDescriptorOpen != null) {
                try {
                    Os.close(fileDescriptorOpen);
                } catch (ErrnoException e12) {
                    throw new IOException("installation storage close failed", e12);
                }
            }
            throw th2;
        }
    }
}
