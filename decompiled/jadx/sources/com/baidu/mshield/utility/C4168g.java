package com.baidu.mshield.utility;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.p088b.p094f.C4145d;

/* JADX INFO: renamed from: com.baidu.mshield.utility.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4168g {

    /* JADX INFO: renamed from: a */
    public static final String[] f20756a = {"On7h9W1_KIkIa50wk9Fnl1friw1cdOsubmr_O-Hrgss=", "73Ry_SRX9WDHPoeAkGWfJbuntGR7RQ3rde1s6KyyCoo=", "iQirV45vitYDQfzxgr68ylBY1DWLBKje2Pl428sE27Q=", "czwe2zUrt14MfnaeH474T5prOCIik3agOnBud_KwFa0=", "JzLix2JtXzSSsVkQFD0Cnf37028Rco5rGb7_-t_C8Qk=", "lUApGLCwwTIqYrpC4ZaqkVItjc8DeoJ5fB_pxizrjnc=", "6PzPHS4JINi0q8yUj180JTMbpq1Q44DuQggknxVmVPA=", "fCbyLrInjq1BOByP4wH4mUGBidquiIKIy6zcJCBuKtk=", "qEeaB7chq_oSIUyWhq_EwETFQIu3w3myIFyGD80p_u8=", "UNzyljxPfmKANfePasqvdfmpLS4aJ1v0S1Aj2BGl75o=", "8aRmj9NoeaLTFLe54rCmNLYIZoWE7hrVdjvM3xBfHQ4=", "WtGvBTWjt2PyMX5rQclkgiNR3aDxFtoBNe1UnNpbL1I="};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static Bundle m18235a(Context context, String str, Bundle bundle, boolean z10, String str2, boolean z11) {
        ProviderInfo[] providerInfoArr;
        Bundle bundle2;
        String str3;
        Bundle bundle3;
        Bundle bundle4 = null;
        try {
            try {
                providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
                providerInfoArr = null;
            }
            if (providerInfoArr == null || providerInfoArr.length <= 0) {
                return null;
            }
            String[] strArr = f20756a;
            int length = strArr.length;
            int i10 = 0;
            boolean z12 = false;
            while (i10 < length) {
                try {
                    str3 = new String(C4145d.m18010a(Base64.decode(strArr[i10], 10), C4142a.m18001a(16)), "UTF-8");
                } catch (Throwable th3) {
                    C4162a.m18186a(th3);
                    str3 = bundle4;
                }
                if (TextUtils.isEmpty(str3)) {
                    bundle3 = bundle4;
                } else {
                    if ("mshield".equals(str3)) {
                        if (!z10) {
                            return bundle4;
                        }
                        z12 = true;
                    }
                    StringBuilder sb2 = new StringBuilder("content://");
                    sb2.append(context.getPackageName());
                    sb2.append(".");
                    sb2.append(str3);
                    sb2.append(".ac.provider");
                    String string = sb2.toString();
                    C4134a.m17967b("request targetUri=" + string);
                    int length2 = providerInfoArr.length;
                    int i11 = 0;
                    while (i11 < length2) {
                        String str4 = providerInfoArr[i11].authority;
                        C4134a.m17967b("request authority=" + str4);
                        if (string.contains(str4)) {
                            Bundle bundleM18233a = m18233a(context, str, bundle, Uri.parse(sb2.toString()));
                            if (!z11) {
                                return bundleM18233a;
                            }
                            boolean z13 = bundleM18233a.getBoolean("handle_flag");
                            bundle2 = bundle4;
                            try {
                                String string2 = bundleM18233a.getString("server_version");
                                if (z13 && m18236a(string2, str2)) {
                                    return bundleM18233a;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            bundle2 = bundle4;
                        }
                        i11++;
                        bundle4 = bundle2;
                    }
                    bundle3 = bundle4;
                    if (z12) {
                        return bundle3;
                    }
                }
                i10++;
                bundle4 = bundle3;
            }
            return bundle4;
        } catch (Throwable th5) {
            th = th5;
            bundle2 = bundle4;
        }
        C4162a.m18186a(th);
        return bundle2;
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m18232a(Context context, String str, Bundle bundle) {
        return m18234a(context, str, bundle, "mshield");
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m18234a(Context context, String str, Bundle bundle, String str2) {
        try {
            context.getApplicationContext().getContentResolver();
            return m18233a(context, str, bundle, Uri.parse("content://" + context.getPackageName() + "." + str2 + ".ac.provider"));
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m18233a(Context context, String str, Bundle bundle, Uri uri) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        try {
            try {
                contentProviderClientAcquireUnstableContentProviderClient = context.getApplicationContext().getContentResolver().acquireUnstableContentProviderClient(uri);
                try {
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, null, bundle);
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    return bundleCall;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C4162a.m18186a(th);
                        return null;
                    } finally {
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                contentProviderClientAcquireUnstableContentProviderClient = null;
            }
        } catch (Throwable th4) {
            C4162a.m18186a(th4);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18236a(String str, String str2) {
        try {
            if (str.equals(str2)) {
                return true;
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            for (int i10 = 0; i10 < strArrSplit.length && i10 < strArrSplit2.length; i10++) {
                int iIntValue = Integer.valueOf(strArrSplit[i10]).intValue() - Integer.valueOf(strArrSplit2[i10]).intValue();
                if (iIntValue != 0) {
                    return iIntValue > 0;
                }
            }
            if (strArrSplit.length > strArrSplit2.length) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
