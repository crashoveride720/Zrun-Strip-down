package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.internal.C8690k;
import java.util.Arrays;
import p782ze.AbstractC21232i;
import p782ze.AbstractC21236m;
import p782ze.C21228e;
import p782ze.C21242s;
import se.C18462a;

/* JADX INFO: renamed from: com.google.android.gms.common.i */
/* JADX INFO: loaded from: classes3.dex */
public class C8661i {

    /* JADX INFO: renamed from: b */
    public static C8661i f42260b;

    /* JADX INFO: renamed from: a */
    public final Context f42261a;

    public C8661i(Context context) {
        this.f42261a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C8661i m45680a(Context context) {
        C8690k.m45797i(context);
        synchronized (C8661i.class) {
            try {
                if (f42260b == null) {
                    C8751z.m45863a(context);
                    f42260b = new C8661i(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42260b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* JADX INFO: renamed from: b */
    public static final boolean m45681b(PackageInfo packageInfo, boolean z10) {
        AbstractC21232i abstractC21232iM99044o;
        if (packageInfo == null) {
            return false;
        }
        if (z10 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        try {
            AbstractC21232i abstractC21232i = z10 ? C8750y.f42397c : C8750y.f42396b;
            Object obj = C18462a.f94161a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 28) {
                Signature[] signatureArr = packageInfo.signatures;
                byte[] byteArray = null;
                if (signatureArr != null && signatureArr.length == 1) {
                    byteArray = signatureArr[0].toByteArray();
                }
                abstractC21232iM99044o = byteArray != null ? AbstractC21232i.m99045q(byteArray) : AbstractC21232i.m99044o();
            } else {
                C21242s.m99056a(i10 >= 28);
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    abstractC21232iM99044o = AbstractC21232i.m99044o();
                } else {
                    AbstractC21236m abstractC21236m = AbstractC21232i.f102966b;
                    C21228e c21228e = new C21228e();
                    for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                        c21228e.m99038b(signature.toByteArray());
                    }
                    abstractC21232iM99044o = c21228e.m99039c();
                }
            }
            if (abstractC21232iM99044o.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            AbstractC21232i abstractC21232iMo99041j = abstractC21232iM99044o.mo99041j();
            int size = abstractC21232iMo99041j.size();
            int i11 = 0;
            while (i11 < size) {
                byte[] bArr = (byte[]) abstractC21232iMo99041j.get(i11);
                AbstractC21236m abstractC21236mM99049u = abstractC21232i.listIterator(0);
                do {
                    int i12 = i11 + 1;
                    if (!abstractC21236mM99049u.hasNext()) {
                        i11 = i12;
                    }
                } while (!Arrays.equals(bArr, (byte[]) abstractC21236mM99049u.next()));
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            return (z10 ? m45682c(packageInfo, C8750y.f42395a) : m45682c(packageInfo, C8750y.f42395a[0])) != null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractBinderC8747v m45682c(PackageInfo packageInfo, AbstractBinderC8747v... abstractBinderC8747vArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            BinderC8748w binderC8748w = new BinderC8748w(packageInfo.signatures[0].toByteArray());
            for (int i10 = 0; i10 < abstractBinderC8747vArr.length; i10++) {
                if (abstractBinderC8747vArr[i10].equals(binderC8748w)) {
                    return abstractBinderC8747vArr[i10];
                }
            }
        }
        return null;
    }
}
