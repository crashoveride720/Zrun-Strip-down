package com.baidu.navisdk.p159ui.routeguide.control.indoorpark;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.baidunavis.maplayer.C3587d;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.basestruct.C7505c;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6812c {

    /* JADX INFO: renamed from: a */
    private BluetoothListenerReceiver f32284a;

    /* JADX WARN: Code duplicated, block: B:11:0x004d  */
    /* JADX INFO: renamed from: a */
    public String m34538a(boolean z10, int i10, int i11, String str) {
        String string;
        if (z10) {
            String string2 = JarUtils.getResources().getString(C4662R.string.nsdk_indoorpark_more_stall_card_text);
            if (TextUtils.isEmpty(str)) {
                string = null;
            } else {
                string = String.format(string2, str);
            }
        } else if (i11 > 0) {
            string = String.format(JarUtils.getResources().getString(C4662R.string.nsdk_indoorpark_more_stall_card_unoccupied_stall_text), Integer.valueOf(i11));
        } else {
            String string3 = JarUtils.getResources().getString(C4662R.string.nsdk_indoorpark_more_stall_card_total_stall_text);
            if (i10 > 0) {
                string = String.format(string3, Integer.valueOf(i10));
            } else {
                string = null;
            }
        }
        if (TextUtils.isEmpty(string)) {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_indoorpark_more_stall_not_info);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IndoorParkHelper", "presetIndoorStallText-> cardText=" + string);
        }
        return string;
    }

    /* JADX INFO: renamed from: b */
    public void m34548b(boolean z10) {
        C6378a c6378a = C6378a.f29433a;
        int iM31099d = c6378a.m31099d();
        BNMapController.getInstance().zoomToFullView(new Rect(10, ScreenUtil.getInstance().dip2px(52), c6378a.m31101e() - 10, iM31099d - ScreenUtil.getInstance().dip2px(72)), true, iM31099d, c6378a.m31101e(), z10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m34549c() {
        boolean zIsEnabled = BluetoothAdapter.getDefaultAdapter().isEnabled();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IndoorParkHelper", "isBluetoothEnable-> enable:" + zIsEnabled);
        }
        return zIsEnabled;
    }

    /* JADX INFO: renamed from: b */
    public String m34547b() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(34, bundle);
        String string = bundle.isEmpty() ? "" : bundle.getString("floorInfo", "");
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("indoorPark getFloorInfo() --> floor=" + string);
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    public void m34545a(boolean z10) {
        C3588e.m15545k().m15555a(z10);
    }

    /* JADX INFO: renamed from: a */
    public C6920u m34535a(C6920u.l lVar) {
        return C6828x.m34987a().m35285f(129).m36311o(100).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_indoor_park_bluetooth_icon)).m36277a("室内导航需要蓝牙定位,是否现在开启蓝牙?").m36303k(2).m36290e(-1).m36298h(false).m36314p(false).m36287c("去设置").m36283b("结束导航").m36276a(lVar);
    }

    /* JADX INFO: renamed from: a */
    public C6920u m34537a(String str, boolean z10, C6920u.l lVar) {
        C6920u c6920uM36276a = C6828x.m34987a().m35285f(128).m36311o(100).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_success)).m36277a(str).m36303k(1).m36282b((CharSequence) "已到达").m36290e(20000).m36298h(false).m36287c("结束导航").m36276a(lVar);
        if (z10) {
            c6920uM36276a.m36283b("更多车位");
        }
        return c6920uM36276a;
    }

    /* JADX INFO: renamed from: a */
    public C6920u m34536a(String str, C6920u.l lVar) {
        return C6828x.m34987a().m35285f(130).m36311o(100).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_success)).m36277a(str).m36303k(1).m36282b((CharSequence) "可停放").m36290e(-1).m36298h(false).m36287c("停在这").m36283b("取消").m36276a(lVar);
    }

    /* JADX INFO: renamed from: a */
    public void m34546a(boolean z10, int i10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("bShow", z10);
        BNMapController.getInstance().setMapFuncInfoMapClass(i10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m34540a(double d10, double d11) {
        C7505c c7505c = new C7505c();
        c7505c.m39794a(d10);
        c7505c.m39799b(d11);
        C3587d c3587d = new C3587d(c7505c, "", "");
        c3587d.m15538a(JarUtils.getResources().getDrawable(C4662R.drawable.bnav_icon_gcoding));
        C3588e.m15545k().m15559b(c3587d, null);
    }

    /* JADX INFO: renamed from: a */
    public void m34539a() {
        C3588e.m15545k().m15550a();
    }

    /* JADX INFO: renamed from: a */
    public void m34544a(String str, String str2) {
        boolean zM15557a = C3588e.m15545k().m15557a(str, str2);
        if (EnumC7268i.PRO_NAV.m38120d()) {
            Activity activityM20961b = C4665a.m20958c().m20961b();
            StringBuilder sb2 = new StringBuilder("切换楼层-");
            sb2.append(str);
            sb2.append(zM15557a ? "成功" : "失败");
            TipTool.onCreateToastDialog(activityM20961b, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34542a(Context context, BluetoothListenerReceiver.InterfaceC6809a interfaceC6809a) {
        if (this.f32284a == null) {
            this.f32284a = new BluetoothListenerReceiver(interfaceC6809a);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            int i10 = Build.VERSION.SDK_INT;
            BluetoothListenerReceiver bluetoothListenerReceiver = this.f32284a;
            if (i10 >= 33) {
                context.registerReceiver(bluetoothListenerReceiver, intentFilter, 4);
            } else {
                context.registerReceiver(bluetoothListenerReceiver, intentFilter);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34541a(Context context) {
        BluetoothListenerReceiver bluetoothListenerReceiver = this.f32284a;
        if (bluetoothListenerReceiver == null || context == null) {
            return;
        }
        context.unregisterReceiver(bluetoothListenerReceiver);
        this.f32284a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m34543a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str2 = "--------" + str + "---------";
            TipTool.onCreateToastDialog(C4665a.m20958c().m20961b(), str2);
            enumC7268i.m38122e("IndoorParkHelper", "室内导航错误!! ".concat(str2));
        }
    }
}
