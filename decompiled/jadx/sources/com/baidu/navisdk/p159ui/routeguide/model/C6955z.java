package com.baidu.navisdk.p159ui.routeguide.model;

import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7331e;
import com.jieli.component.audio.AudioConfig;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.z */
/* JADX INFO: loaded from: classes3.dex */
public class C6955z {

    /* JADX INFO: renamed from: a */
    private static String f33871a;

    /* JADX INFO: renamed from: d */
    public static void m36896d() {
        f33871a = null;
        if (C5232a.f25532j == 2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("scenic_broadcast", "queryScenicBroadcast, is demo");
                return;
            }
            return;
        }
        if (C4820j.m21708c()) {
            return;
        }
        if (!BNCommSettingManager.getInstance().isScenicBroadcastOpen()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("scenic_broadcast", "queryScenicBroadcast, not open");
                return;
            }
            return;
        }
        RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
        if (routePlanNodeM22508g == null) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("scenic_broadcast", "endNode == null");
            }
            f33871a = null;
            C6851a.m35113X1().m35284e1();
            return;
        }
        String str = routePlanNodeM22508g.mUID;
        if (!TextUtils.isEmpty(str)) {
            C7328b.m38537a().mo18692a("https://content.map.baidu.com/scope?qt=scope_v2_audiointroduce&uid=" + str, null, new a(), new C7331e(true));
            return;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("scenic_broadcast", "uid == null");
        }
        f33871a = null;
        C6851a.m35113X1().m35284e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static String m36897e(String str) {
        try {
            return new JSONObject(str).getJSONObject("data").getString(AudioConfig.DIR_AUDIO);
        } catch (Throwable th2) {
            if (!EnumC7268i.PRO_NAV.m38120d()) {
                return "";
            }
            th2.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m36892b() {
        f33871a = null;
    }

    /* JADX INFO: renamed from: c */
    public static String m36894c() {
        return f33871a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.z$a */
    public class a extends AbstractC7333g {
        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("scenic_broadcast", "success code:" + i10 + " response:" + str);
            }
            if (i10 == 200) {
                String unused = C6955z.f33871a = C6955z.m36897e(str);
                if (!TextUtils.isEmpty(C6955z.f33871a)) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("scenic_broadcast", "content length " + C6955z.m36895d(C6955z.f33871a));
                    }
                    if (C6955z.m36895d(C6955z.f33871a) >= 1024) {
                        String unused2 = C6955z.f33871a = null;
                    }
                }
            }
            C6851a.m35113X1().m35284e1();
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("scenic_broadcast", "error code:" + i10 + " response:" + str);
            }
            String unused = C6955z.f33871a = null;
            C6851a.m35113X1().m35284e1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static int m36895d(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes("GBK").length;
        } catch (Exception e10) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                e10.printStackTrace();
            }
            return 0;
        }
    }
}
