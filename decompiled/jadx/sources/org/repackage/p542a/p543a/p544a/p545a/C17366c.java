package org.repackage.p542a.p543a.p544a.p545a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.repackage.p542a.p543a.p544a.InterfaceC17363a;

/* JADX INFO: renamed from: org.repackage.a.a.a.a.c */
/* JADX INFO: loaded from: classes6.dex */
public class C17366c {

    /* JADX INFO: renamed from: a */
    public InterfaceC17363a f88609a = null;

    /* JADX INFO: renamed from: b */
    public String f88610b = null;

    /* JADX INFO: renamed from: c */
    public String f88611c = null;

    /* JADX INFO: renamed from: d */
    public final Object f88612d = new Object();

    /* JADX INFO: renamed from: e */
    public ServiceConnection f88613e = new ServiceConnectionC17365b(this);

    /* JADX INFO: renamed from: org.repackage.a.a.a.a.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C17366c f88614a = new C17366c(null);
    }

    public /* synthetic */ C17366c(ServiceConnectionC17365b serviceConnectionC17365b) {
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m84818a(Context context, String str) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new IllegalStateException("Cannot run on MainThread");
            }
            if (this.f88609a != null) {
                try {
                    return m84820b(context, str);
                } catch (RemoteException e10) {
                    e10.printStackTrace();
                    return "";
                }
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
            intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
            if (context.bindService(intent, this.f88613e, 1)) {
                synchronized (this.f88612d) {
                    try {
                        this.f88612d.wait(3000L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            if (this.f88609a == null) {
                return "";
            }
            try {
                return m84820b(context, str);
            } catch (RemoteException e12) {
                e12.printStackTrace();
                return "";
            }
            throw th;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m84820b(Context context, String str) {
        Signature[] signatureArr;
        if (TextUtils.isEmpty(this.f88610b)) {
            this.f88610b = context.getPackageName();
        }
        if (TextUtils.isEmpty(this.f88611c)) {
            String string = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(this.f88610b, 64).signatures;
            } catch (PackageManager.NameNotFoundException e10) {
                e10.printStackTrace();
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b10 : bArrDigest) {
                            sb2.append(Integer.toHexString((b10 & 255) | 256).substring(1, 3));
                        }
                        string = sb2.toString();
                    }
                } catch (NoSuchAlgorithmException e11) {
                    e11.printStackTrace();
                }
            }
            this.f88611c = string;
        }
        String strM84817a = ((InterfaceC17363a.a.C21757a) this.f88609a).m84817a(this.f88610b, this.f88611c, str);
        return TextUtils.isEmpty(strM84817a) ? "" : strM84817a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m84819a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            if (Build.VERSION.SDK_INT >= 28) {
                return packageInfo != null && packageInfo.getLongVersionCode() >= 1;
            }
            return packageInfo != null && packageInfo.versionCode >= 1;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
