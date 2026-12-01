package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import com.umeng.analytics.pro.C11807bt;
import java.util.List;
import p566q1.C17531a;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yi */
/* JADX INFO: loaded from: classes4.dex */
public final class C9677yi extends AbstractC9453si {

    /* JADX INFO: renamed from: a */
    public int f60260a = 0;

    /* JADX INFO: renamed from: b */
    public final Context f60261b;

    /* JADX INFO: renamed from: c */
    public final String f60262c;

    /* JADX INFO: renamed from: d */
    public InterfaceC9094iw f60263d;

    /* JADX INFO: renamed from: e */
    public ServiceConnection f60264e;

    public C9677yi(Context context) {
        this.f60261b = context.getApplicationContext();
        String packageName = (C17531a.m85564c() && SdkExtensions.getExtensionVersion(34) >= 8 && Process.isSdkSandbox()) ? C9603wi.m57414a(context.getSystemService(C9565vi.m56982a())).getClientPackageName() : context.getPackageName();
        this.f60262c = packageName;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9453si
    /* JADX INFO: renamed from: a */
    public final boolean mo55696a() {
        return (this.f60260a != 2 || this.f60263d == null || this.f60264e == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9453si
    /* JADX INFO: renamed from: b */
    public final void mo55697b(InterfaceC9714zi interfaceC9714zi) {
        ServiceInfo serviceInfo;
        if (mo55696a()) {
            C8822bj.m47006a("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            interfaceC9714zi.mo46056a(0);
            return;
        }
        int i10 = this.f60260a;
        if (i10 == 1) {
            C8822bj.m47007b("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            interfaceC9714zi.mo46056a(3);
            return;
        }
        if (i10 == 3) {
            C8822bj.m47007b("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            interfaceC9714zi.mo46056a(3);
            return;
        }
        C8822bj.m47006a("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.f60261b;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f60260a = 0;
            C8822bj.m47006a("InstallReferrerClient", "Install Referrer service unavailable on device.");
            interfaceC9714zi.mo46056a(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    ServiceConnectionC9491ti serviceConnectionC9491ti = new ServiceConnectionC9491ti(this, interfaceC9714zi, null);
                    this.f60264e = serviceConnectionC9491ti;
                    try {
                        if (this.f60261b.bindService(intent2, serviceConnectionC9491ti, 1)) {
                            C8822bj.m47006a("InstallReferrerClient", "Service was bonded successfully.");
                            return;
                        }
                        C8822bj.m47007b("InstallReferrerClient", "Connection to service is blocked.");
                        this.f60260a = 0;
                        interfaceC9714zi.mo46056a(1);
                        return;
                    } catch (SecurityException unused) {
                        C8822bj.m47007b("InstallReferrerClient", "No permission to connect to service.");
                        this.f60260a = 0;
                        interfaceC9714zi.mo46056a(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        C8822bj.m47007b("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.f60260a = 0;
        interfaceC9714zi.mo46056a(2);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9453si
    /* JADX INFO: renamed from: c */
    public final void mo55698c() {
        this.f60260a = 3;
        if (this.f60264e != null) {
            C8822bj.m47006a("InstallReferrerClient", "Unbinding from service.");
            this.f60261b.unbindService(this.f60264e);
            this.f60264e = null;
        }
        this.f60263d = null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9453si
    /* JADX INFO: renamed from: d */
    public final C8784aj mo55699d() throws RemoteException {
        if (!mo55696a()) {
            C18248r0.m88772a("Service not connected. Please start a connection before using the service.");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(C11807bt.f67107o, this.f60262c);
        try {
            return new C8784aj(this.f60263d.mo50053R(bundle));
        } catch (RemoteException e10) {
            C8822bj.m47007b("InstallReferrerClient", "RemoteException getting install referrer information");
            this.f60260a = 0;
            throw e10;
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m58239e(int i10) {
        this.f60260a = i10;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m58240f(InterfaceC9094iw interfaceC9094iw) {
        this.f60263d = interfaceC9094iw;
    }
}
