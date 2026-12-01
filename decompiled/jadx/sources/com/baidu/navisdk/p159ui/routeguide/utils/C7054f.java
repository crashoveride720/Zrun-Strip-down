package com.baidu.navisdk.p159ui.routeguide.utils;

import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.module.motorbike.C5109a;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;
import com.baidu.navisdk.module.trucknavi.C5347c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.data.model.C5479t;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C7054f {

    /* JADX INFO: renamed from: a */
    public static final C7054f f34366a = new C7054f();

    private C7054f() {
    }

    /* JADX INFO: renamed from: a */
    public final String m37682a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGInnerUtil", "getPlate:" + i10 + ", " + i11 + ' ');
        }
        if (i10 == 1) {
            return i11 == 1 ? C5276a.m25105b().m25115b(1).getPlate(1) : C4814h.m21683a(true);
        }
        if (i10 == 2) {
            return C5109a.m23474a();
        }
        if (i10 != 3) {
            return null;
        }
        return C5347c.m25520a();
    }

    /* JADX INFO: renamed from: b */
    public final String m37684b(int i10) {
        if (i10 == 0 || i10 == 1) {
            return "0";
        }
        if (i10 == 2) {
            return "1";
        }
        if (i10 == 3) {
            return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        }
        return "" + i10;
    }

    @SettingParams.ScreenOrientation
    /* JADX INFO: renamed from: b */
    public final int m37683b() {
        if (C6378a.f29433a.m31110k()) {
            return 0;
        }
        return BNCommSettingManager.getInstance().getScreenOrientationMode();
    }

    /* JADX INFO: renamed from: a */
    public final C4330h m37680a(C5758a c5758a, String str, int i10, Object obj) {
        str.getClass();
        return m37676a(this, c5758a, str, i10, obj, null, null, 48, null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C4330h m37676a(C7054f c7054f, C5758a c5758a, String str, int i10, Object obj, Object obj2, Object obj3, int i11, Object obj4) {
        if ((i11 & 8) != 0) {
            obj = null;
        }
        if ((i11 & 16) != 0) {
            obj2 = null;
        }
        if ((i11 & 32) != 0) {
            obj3 = null;
        }
        return c7054f.m37681a(c5758a, str, i10, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: a */
    public final C4330h m37681a(C5758a c5758a, String str, int i10, Object obj, Object obj2, Object obj3) {
        str.getClass();
        if (c5758a != null) {
            return c5758a.m28075a(str, i10, obj, obj2, obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final C4330h m37679a(C5758a c5758a, String str, int i10) {
        str.getClass();
        return m37676a(this, c5758a, str, i10, null, null, null, 56, null);
    }

    @SettingParams.ScreenOrientation
    /* JADX INFO: renamed from: a */
    public final int m37678a() {
        C5978b c5978bM34245v;
        C5479t c5479t;
        C4750d<Integer> c4750dM26646d;
        if (C6378a.f29433a.m31110k()) {
            return 0;
        }
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        Integer value = (c6784bM34169g0 == null || (c5978bM34245v = c6784bM34169g0.m34245v()) == null || (c5479t = (C5479t) c5978bM34245v.m25968b(C5479t.class)) == null || (c4750dM26646d = c5479t.m26646d()) == null) ? null : c4750dM26646d.getValue();
        return value == null ? BNCommSettingManager.getInstance().getScreenOrientationMode() : value.intValue();
    }

    /* JADX INFO: renamed from: a */
    public final float m37677a(int i10) {
        return JarUtils.getResources().getDimensionPixelOffset(i10);
    }
}
