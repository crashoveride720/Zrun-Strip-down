package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class h54 {

    /* JADX INFO: renamed from: a */
    public static final e54 f49109a = new e54("PhoneskyVerificationUtils");

    /* JADX INFO: renamed from: a */
    public static boolean m50180a(Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                try {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                    if (signatureArr == null || (signatureArr.length) == 0) {
                        f49109a.m48559b("Play Store package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            String strM49061a = f54.m49061a(signature.toByteArray());
                            arrayList.add(strM49061a);
                            if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strM49061a)) {
                                return true;
                            }
                            String str = Build.TAGS;
                            if ((str.contains("dev-keys") || str.contains("test-keys")) && "GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strM49061a)) {
                                return true;
                            }
                        }
                        f49109a.m48559b(String.format("Play Store package certs are not valid. Found these sha256 certs: [%s].", String.join(", ", arrayList)), new Object[0]);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    f49109a.m48559b("Play Store package is not found.", new Object[0]);
                }
            } else {
                f49109a.m48559b("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            f49109a.m48559b("Play Store package is not found.", new Object[0]);
        }
        return false;
    }
}
