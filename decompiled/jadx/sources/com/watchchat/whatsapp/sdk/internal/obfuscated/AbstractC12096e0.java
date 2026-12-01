package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.content.Context;
import com.umeng.analytics.pro.C11869f;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import java.io.File;
import java.util.Objects;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.e0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12096e0 {
    /* JADX INFO: renamed from: a */
    public static File m66512a(Context context, WaEnvironment waEnvironment) {
        Objects.requireNonNull(context, C11869f.f67397X);
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        File noBackupFilesDir = context.getNoBackupFilesDir();
        Objects.requireNonNull(waEnvironment, "environment");
        if (waEnvironment == WaEnvironment.TEST) {
            return noBackupFilesDir;
        }
        File file = new File(noBackupFilesDir, "watchchat-wa-environments/production");
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        C0315s1.m1252a(WaErrorCode.NOT_READY, "production WhatsApp private storage is unavailable");
        return null;
    }
}
