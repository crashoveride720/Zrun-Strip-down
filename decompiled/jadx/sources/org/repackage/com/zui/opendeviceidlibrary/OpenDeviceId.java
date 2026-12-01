package org.repackage.com.zui.opendeviceidlibrary;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.baidu.p057b.C3582i;
import org.repackage.com.zui.deviceidservice.IDeviceidInterface;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes6.dex */
public class OpenDeviceId {

    /* JADX INFO: renamed from: c */
    private static String f88747c = "OpenDeviceId library";

    /* JADX INFO: renamed from: d */
    private static boolean f88748d = false;

    /* JADX INFO: renamed from: b */
    private IDeviceidInterface f88750b;

    /* JADX INFO: renamed from: e */
    private ServiceConnection f88751e;

    /* JADX INFO: renamed from: a */
    private Context f88749a = null;

    /* JADX INFO: renamed from: f */
    private CallBack f88752f = null;

    public interface CallBack<T> {
        /* JADX INFO: renamed from: a */
        void m84960a(T t10, OpenDeviceId openDeviceId);
    }

    /* JADX INFO: renamed from: a */
    public int m84952a(Context context, CallBack<String> callBack) {
        if (context == null) {
            C3582i.m15514a("Context can not be null.");
            return 0;
        }
        this.f88749a = context;
        this.f88752f = callBack;
        this.f88751e = new ServiceConnection() { // from class: org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId.1
            @Override // android.content.ServiceConnection
            public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                try {
                    OpenDeviceId.this.f88750b = IDeviceidInterface.Stub.m84945a(iBinder);
                    if (OpenDeviceId.this.f88752f != null) {
                        OpenDeviceId.this.f88752f.m84960a("Deviceid Service Connected", OpenDeviceId.this);
                    }
                    OpenDeviceId.this.m84949a("Service onServiceConnected");
                } catch (Throwable th2) {
                    throw th2;
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                OpenDeviceId.this.f88750b = null;
                OpenDeviceId.this.m84949a("Service onServiceDisconnected");
            }
        };
        Intent intent = new Intent();
        intent.setClassName("org.repackage.com.zui.deviceidservice", "org.repackage.com.zui.deviceidservice.DeviceidService");
        if (this.f88749a.bindService(intent, this.f88751e, 1)) {
            m84949a("bindService Successful!");
            return 1;
        }
        m84949a("bindService Failed!");
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public String m84955b() {
        if (this.f88749a == null) {
            m84951b("Context is null.");
            C16412h0.m82600a("Context is null, must be new OpenDeviceId first");
            return null;
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f88750b;
            if (iDeviceidInterface != null) {
                return iDeviceidInterface.mo84941b();
            }
            return null;
        } catch (RemoteException e10) {
            m84951b("getUDID error, RemoteException!");
            e10.printStackTrace();
            return null;
        } catch (Exception e11) {
            m84951b("getUDID error, Exception!");
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m84956c() {
        try {
            if (this.f88750b == null) {
                return false;
            }
            m84949a("Device support opendeviceid");
            return this.f88750b.mo84943c();
        } catch (RemoteException unused) {
            m84951b("isSupport error, RemoteException!");
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public String m84957d() {
        Context context = this.f88749a;
        if (context == null) {
            m84949a("Context is null.");
            C16412h0.m82600a("Context is null, must be new OpenDeviceId first");
            return null;
        }
        String packageName = context.getPackageName();
        m84949a("liufeng, getVAID package：" + packageName);
        if (packageName == null || packageName.equals("")) {
            m84949a("input package is null!");
            return null;
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f88750b;
            if (iDeviceidInterface != null) {
                return iDeviceidInterface.mo84940a(packageName);
            }
            return null;
        } catch (RemoteException e10) {
            m84951b("getVAID error, RemoteException!");
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public String m84958e() {
        Context context = this.f88749a;
        if (context == null) {
            m84949a("Context is null.");
            C16412h0.m82600a("Context is null, must be new OpenDeviceId first");
            return null;
        }
        String packageName = context.getPackageName();
        m84949a("liufeng, getAAID package：" + packageName);
        String strMo84942b = null;
        if (packageName == null || packageName.equals("")) {
            m84949a("input package is null!");
            return null;
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f88750b;
            return (iDeviceidInterface == null || !(((strMo84942b = iDeviceidInterface.mo84942b(packageName)) == null || "".equals(strMo84942b)) && this.f88750b.mo84944c(packageName))) ? strMo84942b : this.f88750b.mo84942b(packageName);
        } catch (RemoteException unused) {
            m84951b("getAAID error, RemoteException!");
            return strMo84942b;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m84959f() {
        try {
            this.f88749a.unbindService(this.f88751e);
            m84949a("unBind Service successful");
        } catch (IllegalArgumentException unused) {
            m84951b("unBind Service exception");
        }
        this.f88750b = null;
    }

    /* JADX INFO: renamed from: b */
    private void m84951b(String str) {
        if (f88748d) {
            Log.e(f88747c, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m84953a() {
        if (this.f88749a != null) {
            try {
                IDeviceidInterface iDeviceidInterface = this.f88750b;
                if (iDeviceidInterface != null) {
                    return iDeviceidInterface.mo84939a();
                }
                return null;
            } catch (RemoteException e10) {
                m84951b("getOAID error, RemoteException!");
                e10.printStackTrace();
                return null;
            }
        }
        m84951b("Context is null.");
        C16412h0.m82600a("Context is null, must be new OpenDeviceId first");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m84954a(boolean z10) {
        f88748d = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m84949a(String str) {
        if (f88748d) {
            Log.i(f88747c, str);
        }
    }
}
