package com.baidu.navisdk.pronavi.jmode.p145vm;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5741c extends C5403b {

    /* JADX INFO: renamed from: a */
    private final b f27628a = new b();

    /* JADX INFO: renamed from: b */
    private final C1014a0<b> f27629b = new C1014a0<>();

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: d */
    private final void m27989d() {
        m25961a(this.f27629b, this.f27628a);
    }

    /* JADX INFO: renamed from: a */
    public final void m27990a(Bundle bundle, boolean z10) {
        int i10;
        String strSubstring;
        String string;
        int iEnd;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeMapViewVM", "updateEnlargeGuideInfo: " + bundle + ", " + z10);
        }
        if (bundle == null) {
            return;
        }
        if (!this.f27628a.m28002e()) {
            this.f27628a.m27997a(true);
        }
        int iM36564h = C6938i.m36542u().m36564h();
        if (iM36564h != this.f27628a.m28000c()) {
            this.f27628a.m27994a(iM36564h);
        }
        String strSubstring2 = null;
        String string2 = bundle.getString("road_name", null);
        string2.getClass();
        String string3 = bundle.getString(RouteGuideParams.RGKey.ExpandMap.REPLACE_TEXT, null);
        bundle.getInt(RouteGuideParams.RGKey.ExpandMap.TotalDist);
        int i11 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.RemainDist);
        String string4 = bundle.getString(RouteGuideParams.RGKey.ExpandMap.RasterType, null);
        string4.getClass();
        boolean z11 = bundle.getBoolean("remain_dist_hide", false);
        this.f27628a.m27995a(((C15526s.m79938b(RouteGuideParams.RasterType.VECTOR, string4) || C15526s.m79938b(RouteGuideParams.RasterType.DIRECT_BOARD, string4) || C15526s.m79938b(RouteGuideParams.RasterType.GRID, string4) || C15526s.m79938b(RouteGuideParams.RasterType.COMMON_WINDOW, string4)) && (i10 = bundle.getInt("resid", 0)) != 0 && i10 != C4662R.drawable.nsdk_drawable_rg_ic_turn_via_1 && (string3 == null || string3.length() == 0)) ? C7080b.m37806f(i10) : null);
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(i11, C7283p0.a.ZH, sb2);
        try {
            Matcher matcher = Pattern.compile("\\d+").matcher(sb2);
            if (!matcher.find() || (iEnd = matcher.end()) < 0 || iEnd >= sb2.length()) {
                strSubstring = "";
            } else {
                strSubstring2 = sb2.substring(0, iEnd);
                strSubstring = sb2.substring(iEnd);
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGEnlargeMapViewVM", "updateEnlargeGuideInfo: " + e10);
            }
        }
        if (string3 != null && string3.length() != 0) {
            strSubstring = "米后";
        }
        if (!TextUtils.isEmpty(strSubstring2) && !TextUtils.isEmpty(strSubstring) && z11) {
            strSubstring2 = "现在";
            strSubstring = "";
        }
        if (!C15526s.m79938b(RouteGuideParams.RasterType.STREET, string4)) {
            string = "";
        } else if (string2.length() == 0) {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_arrive);
        } else {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_arrive) + string2;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGEnlargeMapViewVM", "updateEnlargeGuideInfo: " + strSubstring2 + ',' + strSubstring + ',' + string + ',' + string3);
        }
        this.f27628a.m27996a(strSubstring2);
        b bVar = this.f27628a;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(strSubstring);
        sb3.append(string);
        sb3.append(string3 != null ? string3 : "");
        bVar.m27999b(sb3.toString());
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGEnlargeMapViewVM", "updateEnlargeGuideInfo: " + this.f27628a);
        }
        m27989d();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1063x<b> m27991b() {
        return this.f27629b;
    }

    /* JADX INFO: renamed from: c */
    public final void m27992c() {
        if (this.f27628a.m28002e()) {
            this.f27628a.m27997a(false);
            m27989d();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private boolean f27630a;

        /* JADX INFO: renamed from: b */
        private int f27631b;

        /* JADX INFO: renamed from: c */
        private Drawable f27632c;

        /* JADX INFO: renamed from: d */
        private String f27633d;

        /* JADX INFO: renamed from: e */
        private String f27634e;

        /* JADX INFO: renamed from: a */
        public final void m27997a(boolean z10) {
            this.f27630a = z10;
        }

        /* JADX INFO: renamed from: b */
        public final String m27998b() {
            return this.f27634e;
        }

        /* JADX INFO: renamed from: c */
        public final int m28000c() {
            return this.f27631b;
        }

        /* JADX INFO: renamed from: d */
        public final Drawable m28001d() {
            return this.f27632c;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m28002e() {
            return this.f27630a;
        }

        public String toString() {
            return "RGEnlargeMapShowModel(isShowEnlarge=" + this.f27630a + ", progress=" + this.f27631b + ", turnIcon=" + this.f27632c + ", distanceContent=" + this.f27633d + ", distanceUnitContent=" + this.f27634e + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m27994a(int i10) {
            this.f27631b = i10;
        }

        /* JADX INFO: renamed from: b */
        public final void m27999b(String str) {
            this.f27634e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m27995a(Drawable drawable) {
            this.f27632c = drawable;
        }

        /* JADX INFO: renamed from: a */
        public final String m27993a() {
            return this.f27633d;
        }

        /* JADX INFO: renamed from: a */
        public final void m27996a(String str) {
            this.f27633d = str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
