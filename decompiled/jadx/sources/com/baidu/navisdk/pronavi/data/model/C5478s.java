package com.baidu.navisdk.pronavi.data.model;

import android.os.Bundle;
import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.model.C6939j;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.data.guide.C5447b;
import com.baidu.navisdk.pronavi.data.guide.C5448c;
import com.baidu.navisdk.pronavi.data.guide.C5450e;
import com.baidu.navisdk.pronavi.data.guide.EnumC5446a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C5478s extends C5403b {

    /* JADX INFO: renamed from: a */
    private final C5448c f26764a = new C5448c();

    /* JADX INFO: renamed from: b */
    private final C4750d<C5448c> f26765b = new C4750d<>();

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26766c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26767d;

    /* JADX INFO: renamed from: e */
    private final C4750d<C6939j> f26768e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f26769f;

    /* JADX INFO: renamed from: g */
    private final C4750d<C5450e> f26770g;

    /* JADX INFO: renamed from: h */
    private final AbstractC1063x<C5450e> f26771h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC20227i f26772i;

    /* JADX INFO: renamed from: j */
    private HashMap<String, Integer> f26773j;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final b f26774a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C6939j> {

        /* JADX INFO: renamed from: a */
        public static final c f26775a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6939j invoke() {
            return new C6939j();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return C5478s.this.m26607k();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final e f26777a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C5450e> {

        /* JADX INFO: renamed from: a */
        public static final f f26778a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5450e invoke() {
            return new C5450e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s$g */
    public static final class g extends AbstractC15528u implements InterfaceC16567l<String, Integer> {
        public g() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(String str) {
            return Integer.valueOf(C5478s.this.m26600a(str));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s$h */
    public static final class h extends AbstractC15528u implements InterfaceC16567l<String, Integer> {
        public h() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(String str) {
            return Integer.valueOf(C5478s.this.m26600a(str));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s$i */
    public static final class i extends AbstractC15528u implements InterfaceC16567l<String, Integer> {
        public i() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(String str) {
            str.getClass();
            return Integer.valueOf(C5478s.this.m26600a(str));
        }
    }

    static {
        new a(null);
    }

    public C5478s() {
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f26766c = C20228j.m95604b(enumC20229k, b.f26774a);
        C20228j.m95604b(enumC20229k, new d());
        this.f26767d = C20228j.m95604b(enumC20229k, c.f26775a);
        this.f26768e = new C4750d<>();
        this.f26769f = C20228j.m95604b(enumC20229k, f.f26778a);
        C4750d<C5450e> c4750d = new C4750d<>();
        this.f26770g = c4750d;
        this.f26771h = c4750d;
        this.f26772i = C20228j.m95603a(e.f26777a);
    }

    /* JADX INFO: renamed from: j */
    private final C6939j m26606j() {
        return (C6939j) this.f26767d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final C4750d<Integer> m26607k() {
        return (C4750d) this.f26766c.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final void m26608l() {
        m25961a(this.f26765b, this.f26764a);
    }

    /* JADX INFO: renamed from: m */
    private final void m26609m() {
        m25961a(this.f26770g, m26633f());
    }

    /* JADX INFO: renamed from: a */
    public final void m26612a(int i10, String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "handleVdrStateChange: " + i10 + ", " + str);
        }
        if (i10 == 4) {
            return;
        }
        this.f26764a.m26313f().m26319a(true);
        if (i10 == -1 || i10 == 0 || i10 == 1 || i10 == 2) {
            this.f26764a.m26308b(EnumC5446a.VDR_FUZZY);
            this.f26764a.m26308b(EnumC5446a.VDR_LOW_PRECISION);
            this.f26764a.m26311d().m26298b("");
        } else if (i10 == 3) {
            this.f26764a.m26308b(EnumC5446a.VDR_FUZZY);
            this.f26764a.m26306a(EnumC5446a.VDR_LOW_PRECISION);
        } else if (i10 == 5) {
            C5447b c5447bM26311d = this.f26764a.m26311d();
            if (str == null) {
                str = "";
            }
            c5447bM26311d.m26298b(str);
            this.f26764a.m26308b(EnumC5446a.VDR_LOW_PRECISION);
            this.f26764a.m26306a(EnumC5446a.VDR_FUZZY);
        }
        m26608l();
    }

    /* JADX INFO: renamed from: b */
    public final void m26619b(int i10) {
        Integer value = m26607k().getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue = value.intValue();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "updateIsShowExitMainRoadGuide:" + iIntValue + " -> " + i10 + ", ");
        }
        if (i10 != iIntValue) {
            m26607k().setValue(Integer.valueOf(i10));
            C5448c c5448c = this.f26764a;
            if (i10 == 0) {
                EnumC5446a enumC5446a = EnumC5446a.EXIT_MAIN_ROAD;
                if (c5448c.m26310c(enumC5446a)) {
                    this.f26764a.m26308b(enumC5446a);
                    return;
                }
                return;
            }
            EnumC5446a enumC5446a2 = EnumC5446a.EXIT_MAIN_ROAD;
            if (c5448c.m26310c(enumC5446a2)) {
                return;
            }
            this.f26764a.m26306a(enumC5446a2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m26625c(Bundle bundle) {
        bundle.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "updateFirstGuideData: " + bundle);
        }
        int i10 = bundle.getInt("resid", 0);
        this.f26764a.m26304a(bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.MatchMode, 0));
        if (i10 > 0 || this.f26764a.m26314g()) {
            this.f26764a.m26313f().m26317a(bundle, new g());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m26629d(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "setIsYawing = " + z10);
        }
        if (m26633f().m26342e() != z10) {
            m26633f().m26341e(z10);
            if (z11) {
                m26609m();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m26632e(boolean z10, boolean z11) {
        if (m26633f().m26336b() != z10) {
            m26633f().m26335b(z10);
            if (z11) {
                m26609m();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m26634f(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "updateNormalGuideData: " + bundle);
        }
        if (bundle == null) {
            return;
        }
        m26632e(false, false);
        this.f26764a.m26305a(bundle, this.f26773j);
        this.f26764a.m26313f().m26323c(bundle, new i());
        m26619b(bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.BroadType, 0));
        boolean zContainsKey = bundle.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName);
        C5448c c5448c = this.f26764a;
        if (zContainsKey) {
            c5448c.m26312e().m36617a(bundle.getString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName));
        } else {
            c5448c.m26312e().m36617a((String) null);
        }
        m26608l();
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC1063x<C5450e> m26635g() {
        return this.f26771h;
    }

    /* JADX INFO: renamed from: h */
    public final void m26636h() {
        m26618b();
    }

    /* JADX INFO: renamed from: i */
    public final void m26637i() {
        m26608l();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.s$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m26631e(Bundle bundle) {
        bundle.getClass();
        this.f26764a.m26313f().m26321b(bundle, new h());
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Integer> m26630e() {
        return (C4750d) this.f26772i.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<C5448c> m26627d() {
        return this.f26765b;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m26605d(C5478s c5478s, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        c5478s.m26629d(z10, z11);
    }

    /* JADX INFO: renamed from: d */
    public final void m26628d(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "updateHighwayEntryData: " + bundle);
        }
        this.f26764a.m26312e().m36620b(bundle);
    }

    /* JADX INFO: renamed from: c */
    public final C5448c m26623c() {
        return this.f26764a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m26604c(C5478s c5478s, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        c5478s.m26626c(z10, z11);
    }

    /* JADX INFO: renamed from: c */
    public final void m26626c(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "setIsPreYawing = " + z10 + ", " + z11);
        }
        if (m26633f().m26340d() != z10) {
            m26633f().m26339d(z10);
            if (z11) {
                m26609m();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m26624c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "updateGuidePanelMode: " + i10);
        }
        Integer value = m26630e().getValue();
        if (value == null) {
            value = 1;
        }
        if (value.intValue() != i10) {
            m26630e().setValue(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: f */
    public final C5450e m26633f() {
        return (C5450e) this.f26769f.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m26618b() {
        this.f26764a.m26303a();
        m26619b(0);
        m26633f().m26343f();
    }

    /* JADX INFO: renamed from: b */
    public final void m26620b(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "updateFastWayExitModel: " + bundle);
        }
        m26606j().m36579a(bundle);
        m25961a(this.f26768e, m26606j());
    }

    /* JADX INFO: renamed from: b */
    public final void m26621b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "resetFastWayExitModel: ");
        }
        m26606j().m36582d();
        if (z10) {
            m25961a(this.f26768e, m26606j());
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m26603b(C5478s c5478s, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        c5478s.m26622b(z10, z11);
    }

    /* JADX INFO: renamed from: b */
    public final void m26622b(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "setIsFakeYawing = " + z10 + ", " + z11);
        }
        if (m26633f().m26338c() != z10) {
            m26633f().m26337c(z10);
            if (z11) {
                m26609m();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26611a(int i10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "updateHighwayGuideData: " + bundle + ", " + i10);
        }
        m26632e(false, false);
        if (i10 != 4146 && i10 != 4147) {
            this.f26764a.m26312e().m36642u();
            this.f26764a.m26308b(EnumC5446a.HIGHWAY);
        } else {
            this.f26764a.m26312e().m36615a(bundle);
            boolean zM36641t = this.f26764a.m26312e().m36641t();
            C5448c c5448c = this.f26764a;
            if (zM36641t) {
                c5448c.m26306a(EnumC5446a.HIGHWAY);
                m26619b(0);
            } else {
                c5448c.m26308b(EnumC5446a.HIGHWAY);
            }
        }
        m26608l();
    }

    /* JADX INFO: renamed from: a */
    public final void m26610a(int i10) {
        if (i10 == 1) {
            m26618b();
            this.f26764a.m26306a(EnumC5446a.HIDE_GUIDE);
        } else {
            this.f26764a.m26308b(EnumC5446a.HIDE_GUIDE);
            m26608l();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26614a(boolean z10) {
        this.f26764a.m26312e().m36642u();
        this.f26764a.m26308b(EnumC5446a.HIGHWAY);
        if (z10) {
            m26608l();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26616a(int[] iArr) {
        iArr.getClass();
        int length = RouteGuideParams.gTurnIconName.length;
        this.f26773j = new HashMap<>(length, 1.0f);
        for (int i10 = 0; i10 < length; i10++) {
            HashMap<String, Integer> map = this.f26773j;
            map.getClass();
            String str = RouteGuideParams.gTurnIconName[i10];
            str.getClass();
            map.put(str, Integer.valueOf(iArr[i10]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final int m26600a(String str) {
        int iIntValue;
        HashMap<String, Integer> map = this.f26773j;
        if (map == null || str == null || !map.containsKey(str)) {
            iIntValue = 0;
        } else {
            HashMap<String, Integer> map2 = this.f26773j;
            map2.getClass();
            Integer num = map2.get(str);
            num.getClass();
            iIntValue = num.intValue();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "getTurnIconRes() in=" + str + ", id=" + iIntValue);
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m26602a(C5478s c5478s, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        c5478s.m26615a(z10, z11);
    }

    /* JADX INFO: renamed from: a */
    public final void m26615a(boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRouteGuideM", "setIsCalcRouteFail = " + z10);
        }
        if (m26633f().m26334a() != z10) {
            m26633f().m26333a(z10);
            if (z11) {
                m26609m();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m26617a(EnumC5446a enumC5446a) {
        enumC5446a.getClass();
        return this.f26764a.m26308b(enumC5446a);
    }

    /* JADX INFO: renamed from: a */
    public final void m26613a(Bundle bundle) {
        if (bundle != null && bundle.containsKey("road_name")) {
            String string = bundle.getString("road_name");
            this.f26764a.m26313f().m26318a(string);
            this.f26764a.m26312e().m36617a(string);
            return;
        }
        this.f26764a.m26312e().m36617a((String) null);
    }
}
