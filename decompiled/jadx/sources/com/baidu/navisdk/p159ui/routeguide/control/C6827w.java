package com.baidu.navisdk.p159ui.routeguide.control;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.w */
/* JADX INFO: loaded from: classes3.dex */
public class C6827w implements InterfaceC4728m, InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private static String f32423a;

    /* JADX INFO: renamed from: b */
    private static int f32424b;

    /* JADX INFO: renamed from: c */
    private static int f32425c;

    /* JADX INFO: renamed from: b */
    public static void m34986b(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGTrajectoryRestoreC", "setTrajectoryRestoreData:" + bundle);
        }
        if (bundle == null || !bundle.containsKey(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_ID)) {
            f32423a = null;
            f32424b = 0;
            f32425c = 0;
        } else {
            f32423a = bundle.getString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_ID, null);
            f32424b = bundle.getInt(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_TYPE, 0);
            if (TextUtils.isEmpty(f32423a)) {
                return;
            }
            f32425c = 1048576;
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m
    /* JADX INFO: renamed from: a */
    public void mo21331a(Bundle bundle, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGTrajectoryRestoreC", "addTrajectoryRestoreDataIfNeed:" + i10 + ", bundle:" + bundle);
        }
        if (bundle == null || i10 != 1003) {
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGTrajectoryRestoreC", "addTrajectoryRestoreDataIfNeed:" + f32423a + ", mRouteLabelType:" + f32425c + ",mTrajectoryType: " + f32424b);
        }
        if (mo21333a()) {
            bundle.putString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_ID, f32423a);
            bundle.putInt(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_TYPE, f32424b);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m
    /* JADX INFO: renamed from: c */
    public void mo21335c() {
        if (TextUtils.isEmpty(f32423a)) {
            return;
        }
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        f32425c = JNIGuidanceControl.getInstance().getRouteLabelType(selectRouteIdx);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGTrajectoryRestoreC", "obtainRouteLabelType mRouteLabelType:" + f32425c + ",curRouteIdx: " + selectRouteIdx);
        }
        if ((f32425c & 1048576) != 1048576) {
            f32423a = null;
            f32424b = 0;
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m
    /* JADX INFO: renamed from: b */
    public int mo21334b() {
        return f32424b;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m
    /* JADX INFO: renamed from: a */
    public boolean mo21333a() {
        return !TextUtils.isEmpty(f32423a) && (f32425c & 1048576) == 1048576;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m
    /* JADX INFO: renamed from: a */
    public void mo21332a(String str, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGTrajectoryRestoreC", "setTrajectoryRestoreData:" + str + ", type:" + i10);
        }
        f32423a = str;
        f32424b = i10;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m
    /* JADX INFO: renamed from: a */
    public int mo21330a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGTrajectoryRestoreC", "convertRoutePlanEntryValue:" + i10);
        }
        if (i10 == 1003) {
            return 2;
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static void m34985a(Bundle bundle) {
        if (!TextUtils.isEmpty(f32423a) && (f32425c & 1048576) == 1048576) {
            bundle.putString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_ID, f32423a);
            bundle.putInt(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_TYPE, f32424b);
        } else {
            bundle.putString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_ID, null);
            bundle.putInt(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_TYPE, 0);
        }
    }
}
