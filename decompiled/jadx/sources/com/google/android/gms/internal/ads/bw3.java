package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public final class bw3 implements aw3 {

    /* JADX INFO: renamed from: a */
    public final Context f44757a;

    /* JADX INFO: renamed from: b */
    public final a34 f44758b;

    /* JADX INFO: renamed from: c */
    public final pt3 f44759c;

    /* JADX INFO: renamed from: d */
    public final String f44760d;

    /* JADX INFO: renamed from: e */
    public final boolean f44761e;

    public bw3(Context context, a34 a34Var, pt3 pt3Var, np3 np3Var) {
        this.f44757a = context;
        this.f44758b = a34Var;
        this.f44759c = pt3Var;
        this.f44760d = np3Var.m53544B0();
        this.f44761e = np3Var.m53561S0();
    }

    @Override // com.google.android.gms.internal.ads.aw3
    /* JADX INFO: renamed from: a */
    public final String mo46657a(boolean z10, long j10) {
        String strEncodeToString = "E";
        y24 y24VarM46005a = this.f44758b.m46005a(55);
        try {
            y24VarM46005a.m58087a();
            C9052hq c9052hqM50813f0 = C9089iq.m50813f0();
            c9052hqM50813f0.m50408B(this.f44760d);
            c9052hqM50813f0.m50407A("0.960507516");
            Context context = this.f44757a;
            c9052hqM50813f0.m50410D(context.getPackageName());
            c9052hqM50813f0.m50409C(System.currentTimeMillis() / 1000);
            c9052hqM50813f0.m50412F((System.currentTimeMillis() - j10) / 1000);
            if (this.f44761e) {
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
                Context context2 = this.f44757a;
                c9052hqM50813f0.m50411E(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused2) {
                c9052hqM50813f0.m50411E(-1L);
            }
            pt3 pt3Var = this.f44759c;
            if (!pt3Var.m54385c()) {
                pt3Var.m54383a();
            }
            C9387qq c9387qqM54388f = pt3Var.m54388f(((C9089iq) c9052hqM50813f0.m48133v()).m51687e(), null);
            c9387qqM54388f.m54788C(5);
            c9387qqM54388f.m54789D(2);
            String strM53070a = mq3.m53070a(((C9424rq) c9387qqM54388f.m48133v()).m51687e(), true);
            y24VarM46005a.m58089c();
            return strM53070a;
        } catch (Throwable th2) {
            try {
                y24VarM46005a.m58088b(th2);
                throw th2;
            } catch (Throwable th3) {
                y24VarM46005a.m58089c();
                throw th3;
            }
        }
    }
}
