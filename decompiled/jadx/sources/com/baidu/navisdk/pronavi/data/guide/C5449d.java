package com.baidu.navisdk.pronavi.data.guide;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import p687vo.C19606c0;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.guide.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5449d {

    /* JADX INFO: renamed from: a */
    private int f26555a;

    /* JADX INFO: renamed from: b */
    private int f26556b;

    /* JADX INFO: renamed from: d */
    private boolean f26558d;

    /* JADX INFO: renamed from: f */
    private boolean f26560f;

    /* JADX INFO: renamed from: g */
    private boolean f26561g;

    /* JADX INFO: renamed from: h */
    private int f26562h;

    /* JADX INFO: renamed from: j */
    private int f26564j;

    /* JADX INFO: renamed from: k */
    private int f26565k;

    /* JADX INFO: renamed from: l */
    private String f26566l;

    /* JADX INFO: renamed from: c */
    private String f26557c = "";

    /* JADX INFO: renamed from: e */
    private String f26559e = RouteGuideParams.gTurnIconName[1];

    /* JADX INFO: renamed from: i */
    private String f26563i = "";

    static {
        new a(null);
    }

    public C5449d() {
        String strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_sg_cur_road_word);
        strM37807g.getClass();
        this.f26566l = strM37807g;
    }

    /* JADX INFO: renamed from: a */
    public final void m26317a(Bundle bundle, InterfaceC16567l<? super String, Integer> interfaceC16567l) {
        interfaceC16567l.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNormalGuideData", "updateFirstGuideInfo: " + bundle);
        }
        if (bundle == null) {
            return;
        }
        m26319a(true);
        this.f26559e = bundle.getString("icon_name", "turn_back.png");
        String string = bundle.getString("road_name", "");
        string.getClass();
        this.f26557c = string;
        this.f26556b = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist, 0);
        m26315a(this.f26557c, this.f26559e, interfaceC16567l);
    }

    /* JADX INFO: renamed from: b */
    public final void m26321b(Bundle bundle, InterfaceC16567l<? super String, Integer> interfaceC16567l) {
        interfaceC16567l.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNormalGuideData", "updateNextRoadFromFuzzyGuide: " + bundle);
        }
        if (bundle == null) {
            return;
        }
        m26319a(true);
        this.f26559e = bundle.getString("icon_name", "turn_back.png");
        String string = bundle.getString("road_name", "");
        string.getClass();
        this.f26557c = string;
        this.f26556b = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist, 0);
        m26315a(this.f26557c, this.f26559e, interfaceC16567l);
    }

    /* JADX INFO: renamed from: c */
    public final void m26323c(Bundle bundle, InterfaceC16567l<? super String, Integer> interfaceC16567l) {
        interfaceC16567l.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNormalGuideData", "updateNormalGuideData: " + bundle);
        }
        if (bundle == null) {
            return;
        }
        m26319a(true);
        String string = bundle.getString("road_name", null);
        String string2 = bundle.getString("icon_name", null);
        this.f26560f = bundle.getBoolean("remain_dist_hide", false);
        this.f26558d = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.Straight, 0) > 0;
        if (string2 != null && string2.length() != 0) {
            string2.getClass();
            int iIntValue = interfaceC16567l.invoke(string2).intValue();
            if (iIntValue != 0) {
                this.f26559e = string2;
                this.f26555a = iIntValue;
            }
        }
        if (string != null && string.length() != 0) {
            string.getClass();
            if (C19614g0.m93895a0(string, SystemInfoUtil.COMMA, false, 2, null)) {
                this.f26557c = C19606c0.m93824Q(string, SystemInfoUtil.COMMA, " ", false, 4, null);
            } else {
                this.f26557c = string;
            }
        }
        this.f26556b = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist);
        bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.StartDist);
        bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainTime, 0);
        this.f26562h = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TurnKind, 0);
        if (bundle.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.isRightRudder)) {
            bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.isRightRudder);
        }
        String string3 = bundle.getString(RouteGuideParams.RGKey.SimpleGuideInfo.IndoorParkFloor, null);
        if (string3 != null && string3.length() != 0) {
            string3.getClass();
            this.f26563i = string3;
        }
        this.f26564j = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.GP_ADD_DIST, 0);
        this.f26565k = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.GP_LENGTH, 0);
        if (bundle.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName)) {
            m26318a(bundle.getString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName));
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m26324d() {
        return this.f26565k;
    }

    /* JADX INFO: renamed from: e */
    public final String m26325e() {
        return this.f26559e;
    }

    /* JADX INFO: renamed from: f */
    public final String m26326f() {
        return this.f26563i;
    }

    /* JADX INFO: renamed from: g */
    public final int m26327g() {
        return this.f26562h;
    }

    /* JADX INFO: renamed from: h */
    public final String m26328h() {
        return this.f26557c;
    }

    /* JADX INFO: renamed from: i */
    public final int m26329i() {
        return this.f26556b;
    }

    /* JADX INFO: renamed from: j */
    public final int m26330j() {
        return this.f26555a;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m26331k() {
        return this.f26560f;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m26332l() {
        return this.f26558d;
    }

    public String toString() {
        return "RGNormalGuideData(turnToResId=" + this.f26555a + ", remainDist=" + this.f26556b + ", nextRoad='" + this.f26557c + "', isStraight=" + this.f26558d + ", iconName=" + this.f26559e + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.guide.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m26315a(String str, String str2, InterfaceC16567l<? super String, Integer> interfaceC16567l) {
        if (str != null && str.length() != 0) {
            if (C19614g0.m93895a0(str, SystemInfoUtil.COMMA, false, 2, null)) {
                this.f26557c = C19606c0.m93824Q(str, SystemInfoUtil.COMMA, " ", false, 4, null);
            } else {
                this.f26557c = str;
            }
        } else {
            this.f26557c = "";
        }
        int iIntValue = interfaceC16567l.invoke(str2).intValue();
        this.f26555a = iIntValue;
        if (iIntValue == 0 || iIntValue == -1) {
            this.f26555a = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m26320b() {
        return this.f26566l;
    }

    /* JADX INFO: renamed from: a */
    public final void m26316a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNormalGuideData", "clear: ");
        }
        this.f26555a = 0;
        this.f26556b = 0;
        this.f26557c = "";
        this.f26558d = false;
        this.f26559e = RouteGuideParams.gTurnIconName[1];
        this.f26560f = false;
        this.f26561g = false;
        this.f26562h = 0;
        this.f26565k = 0;
        this.f26564j = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m26319a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNormalGuideData", "updateIsFirstDataOk: " + this.f26561g + " -> " + z10);
        }
        if (this.f26561g != z10) {
            this.f26561g = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26318a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "updateCurRoadName:" + str);
        }
        if (str == null || str.length() == 0) {
            str = C7080b.m37807g(C4662R.string.nsdk_string_rg_sg_cur_road_word);
            str.getClass();
        }
        this.f26566l = str;
    }

    /* JADX INFO: renamed from: c */
    public final int m26322c() {
        return this.f26564j;
    }
}
