package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import p680vd.C19327a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ur */
/* JADX INFO: loaded from: classes4.dex */
public final class C9537ur {
    /* JADX INFO: renamed from: a */
    public static final String m56675a(Context context, String str, long j10, boolean z10) {
        String strEncodeToString = "E";
        try {
            C9052hq c9052hqM50813f0 = C9089iq.m50813f0();
            c9052hqM50813f0.m50408B(str);
            c9052hqM50813f0.m50407A("0.933379543");
            c9052hqM50813f0.m50410D(context.getPackageName());
            c9052hqM50813f0.m50412F((System.currentTimeMillis() - j10) / 1000);
            c9052hqM50813f0.m50409C(System.currentTimeMillis() / 1000);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43389C4)).booleanValue()) {
                try {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                    if (signatureArr != null && signatureArr.length > 0) {
                        byte[] bArrDigest = MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1).digest(signatureArr[0].toByteArray());
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b10 : bArrDigest) {
                            String hexString = Integer.toHexString(b10 & 255);
                            if (hexString.length() == 1) {
                                sb2.append('0');
                            }
                            sb2.append(hexString);
                        }
                        strEncodeToString = Base64.encodeToString(sb2.toString().getBytes(StandardCharsets.UTF_8), 11);
                    }
                } catch (Exception unused) {
                }
                c9052hqM50813f0.m50413G(strEncodeToString);
            }
            try {
                c9052hqM50813f0.m50411E(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused2) {
                c9052hqM50813f0.m50411E(-1L);
            }
            C9387qq c9387qqM48814c = C8940er.m48814c(((C9089iq) c9052hqM50813f0.m48133v()).m51687e(), null);
            c9387qqM48814c.m54788C(5);
            c9387qqM48814c.m54789D(2);
            return Base64.encodeToString(((C9424rq) c9387qqM48814c.m48133v()).m51687e(), 11);
        } catch (UnsupportedEncodingException | GeneralSecurityException unused3) {
            return Integer.toString(7);
        }
    }
}
