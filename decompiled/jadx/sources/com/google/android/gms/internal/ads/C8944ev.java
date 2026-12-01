package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.p017pm.PackageManager$OnChecksumsReadyListener;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import android.os.Build;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ev */
/* JADX INFO: loaded from: classes4.dex */
public final class C8944ev {
    /* JADX INFO: renamed from: a */
    public static String m48877a(Context context, String str, List list, Executor executor) throws ExecutionException, InterruptedException, PackageManager.NameNotFoundException, CertificateEncodingException {
        if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
            return null;
        }
        final gg4 gg4VarM49718C = gg4.m49718C();
        context.getPackageManager().requestChecksums(str, false, 8, list, new PackageManager$OnChecksumsReadyListener() { // from class: com.google.android.gms.internal.ads.dv
            public final /* synthetic */ void onChecksumsReady(List list2) {
                gg4 gg4Var = gg4VarM49718C;
                if (list2 == null) {
                    gg4Var.mo49719k(null);
                    return;
                }
                try {
                    int size = list2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ApkChecksum apkChecksumM57530a = C9611wq.m57530a(list2.get(i10));
                        if (apkChecksumM57530a.getType() == 8) {
                            gg4Var.mo49719k(C9315ot.m53995a(apkChecksumM57530a.getValue()));
                            return;
                        }
                    }
                    gg4Var.mo49719k(null);
                } catch (Throwable unused) {
                    gg4Var.mo49719k(null);
                }
            }
        });
        return (String) gg4VarM49718C.get();
    }
}
