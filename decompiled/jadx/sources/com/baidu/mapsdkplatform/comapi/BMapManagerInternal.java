package com.baidu.mapsdkplatform.comapi;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapsdkplatform.comapi.util.C4116c;
import com.baidu.mapsdkplatform.comapi.util.C4119f;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.mapsdkplatform.comjni.tools.C4120a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class BMapManagerInternal implements PermissionCheck.InterfaceC4113d {

    /* JADX INFO: renamed from: a */
    private static BMapManagerInternal f20211a;

    /* JADX INFO: renamed from: b */
    private Context f20212b;

    /* JADX INFO: renamed from: c */
    private NetworkListener f20213c;

    /* JADX INFO: renamed from: d */
    private int f20214d;

    /* JADX INFO: renamed from: e */
    private CopyOnWriteArrayList<MapAuthListener> f20215e = new CopyOnWriteArrayList<>();

    static {
        NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
        C4120a.m17912a();
    }

    private BMapManagerInternal() {
    }

    /* JADX INFO: renamed from: b */
    private void m17444b() {
        Context context;
        NetworkListener networkListener = this.f20213c;
        if (networkListener == null || (context = this.f20212b) == null) {
            return;
        }
        context.unregisterReceiver(networkListener);
    }

    public static BMapManagerInternal getInstance() {
        if (f20211a == null) {
            f20211a = new BMapManagerInternal();
        }
        return f20211a;
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.PermissionCheck.InterfaceC4113d
    /* JADX INFO: renamed from: a */
    public void mo17446a(PermissionCheck.C4112c c4112c) {
        if (c4112c == null) {
            return;
        }
        if (c4112c.f20576a == 0) {
            C4119f.f20626F = c4112c.f20580e;
            for (MapAuthListener mapAuthListener : this.f20215e) {
                if (mapAuthListener != null) {
                    mapAuthListener.setAuthParam(C4119f.f20626F);
                }
            }
            C4119f.m17880a(c4112c.f20577b, c4112c.f20578c);
        } else {
            Log.e("baidumapsdk", "Authentication Error\n" + c4112c.toString());
        }
        int i10 = c4112c.f20576a;
        if (i10 == PermissionCheck.f20574k || i10 == PermissionCheck.f20573j || i10 == PermissionCheck.f20575l) {
            return;
        }
        C4116c.m17852a().m17859c(c4112c.f20581f);
        C4116c.m17852a().m17861d(c4112c.f20582g);
    }

    /* JADX INFO: renamed from: c */
    public void m17447c() {
        int i10 = this.f20214d - 1;
        this.f20214d = i10;
        if (i10 == 0) {
            m17444b();
            Iterator<MapAuthListener> it = this.f20215e.iterator();
            while (it.hasNext()) {
                this.f20215e.remove(it.next());
            }
            C4119f.m17908u();
        }
    }

    /* JADX INFO: renamed from: d */
    public Context m17448d() {
        if (this.f20212b == null) {
            this.f20212b = JNIInitializer.getCachedContext();
        }
        return this.f20212b;
    }

    /* JADX INFO: renamed from: e */
    public void m17449e() {
        if (this.f20214d == 0) {
            if (this.f20212b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                this.f20212b = cachedContext;
                if (cachedContext == null) {
                    Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            this.f20213c = new NetworkListener();
            m17443a();
            SysUpdateObservable.getInstance().updateNetworkInfo(this.f20212b);
        }
        this.f20214d++;
    }

    public boolean permcheck() {
        if (this.f20212b == null) {
            Context cachedContext = JNIInitializer.getCachedContext();
            this.f20212b = cachedContext;
            if (cachedContext == null) {
                Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                return false;
            }
        }
        C4119f.m17892e(this.f20212b);
        if (Initializer.isAgreePrivacyMode()) {
            PermissionCheck.setPrivacyMode(true);
        } else {
            PermissionCheck.setPrivacyMode(false);
        }
        C4119f.m17885b(this.f20212b);
        C4116c.m17852a().m17857a(this.f20212b);
        C4119f.m17909v();
        PermissionCheck.init(this.f20212b);
        PermissionCheck.setPermissionCheckResultListener(this);
        PermissionCheck.permissionCheck();
        if (Initializer.isAgreePrivacyMode()) {
            return true;
        }
        throw new BaiduMapSDKException("not agree privacyMode, please invoke SDKInitializer.setAgreePrivacy(Context, boolean) function");
    }

    public void removeMapAuthListener(MapAuthListener mapAuthListener) {
        if (mapAuthListener != null) {
            this.f20215e.remove(mapAuthListener);
        }
    }

    public void setMapAuthListener(MapAuthListener mapAuthListener) {
        if (mapAuthListener != null) {
            this.f20215e.add(mapAuthListener);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17443a() {
        NetworkListener networkListener;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        Context context = this.f20212b;
        if (context == null || (networkListener = this.f20213c) == null) {
            return;
        }
        context.registerReceiver(networkListener, intentFilter);
    }

    /* JADX INFO: renamed from: a */
    public void m17445a(Context context) {
        this.f20212b = context;
    }
}
