package com.baidu.navisdk.pronavi.p154ui.multimap;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4722b;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6895j;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5778a;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5779b;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5780c;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5851b;
import com.baidu.navisdk.pronavi.p139hd.hdnavi.C5630a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.navimageloader.C7376b;
import com.baidu.navisdk.util.navimageloader.InterfaceC7379e;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGMultiMapComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: A */
    private boolean f29003A;

    /* JADX INFO: renamed from: B */
    private int f29004B;

    /* JADX INFO: renamed from: C */
    private boolean f29005C;

    /* JADX INFO: renamed from: s */
    private C5568o f29006s;

    /* JADX INFO: renamed from: t */
    private C5474o f29007t;

    /* JADX INFO: renamed from: u */
    private ViewGroup f29008u;

    /* JADX INFO: renamed from: v */
    protected InterfaceC6249a f29009v;

    /* JADX INFO: renamed from: w */
    private TextView f29010w;

    /* JADX INFO: renamed from: x */
    private InterfaceC4722b f29011x;

    /* JADX INFO: renamed from: y */
    private C5630a f29012y;

    /* JADX INFO: renamed from: z */
    private int f29013z;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.RGMultiMapComponent$b */
    public /* synthetic */ class C6239b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f29014a;

        static {
            int[] iArr = new int[EnumC5850a.values().length];
            iArr[EnumC5850a.D3.ordinal()] = 1;
            iArr[EnumC5850a.SPLIT.ordinal()] = 2;
            iArr[EnumC5850a.D2.ordinal()] = 3;
            iArr[EnumC5850a.INVALID.ordinal()] = 4;
            f29014a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.RGMultiMapComponent$c */
    public static final class C6240c implements InterfaceC4722b {
        public C6240c() {
        }

        @Override // com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4722b
        /* JADX INFO: renamed from: a */
        public void mo21261a() {
            RGMultiMapComponent.this.f29013z++;
        }

        @Override // com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4722b
        /* JADX INFO: renamed from: b */
        public void mo21262b() {
            RGMultiMapComponent.this.f29003A = true;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RGMultiMapComponent.this).f22318g, "onConfirmClick: overheat");
            }
            C5568o c5568o = RGMultiMapComponent.this.f29006s;
            if (c5568o != null) {
                C5568o.m27112a(c5568o, EnumC5850a.D2, false, 2, null);
            }
        }

        @Override // com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4722b
        /* JADX INFO: renamed from: c */
        public boolean mo21263c() {
            return RGMultiMapComponent.this.f29013z < 1;
        }
    }

    static {
        new C6238a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGMultiMapComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: O */
    private final int m30460O() {
        return C5044f.m23195c().f24096H.f24437e ? 500 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    private final void m30462P() {
        if (((C5978b) m21129l()).m26194c(RGFSMTable.FsmState.BrowseMap)) {
            C6828x.m34987a().m35300i();
        }
        if (!((C5978b) m21129l()).m26196d(RGFSMTable.FsmState.Fullview)) {
            RouteGuideFSM.getInstance().setFullViewByUser(false);
        } else {
            RouteGuideFSM.getInstance().setFullViewByUser(false);
            RouteGuideFSM.getInstance().run(RouteGuideFSM.getInstance().getLastestMap2DOr3DStateFromLocal());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    private final void m30464Q() {
        if (((C5978b) m21129l()).m26194c(RGFSMTable.FsmState.BrowseMap)) {
            C6828x.m34987a().m35300i();
        }
    }

    /* JADX INFO: renamed from: R */
    private final void m30466R() {
        if (this.f29010w == null) {
            ViewGroup viewGroupM29094P = ((C5978b) this.f22320i).m29094P();
            TextView textView = viewGroupM29094P != null ? (TextView) viewGroupM29094P.findViewById(C4662R.id.bnav_close_hd_map_btn) : null;
            this.f29010w = textView;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.multimap.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RGMultiMapComponent.m30477a(this.f29048a, view);
                    }
                });
            }
            m30487f(this.f28203q);
        }
    }

    /* JADX INFO: renamed from: S */
    private final void m30467S() {
        if (this.f29011x == null) {
            this.f29011x = new C6240c();
        }
        if (C5044f.m23195c().f24096H.f24436d && this.f29012y == null) {
            C5630a c5630a = new C5630a();
            this.f29012y = c5630a;
            InterfaceC4722b interfaceC4722b = this.f29011x;
            interfaceC4722b.getClass();
            c5630a.m27471a(interfaceC4722b);
        }
    }

    /* JADX INFO: renamed from: T */
    private final void m30468T() {
        View viewInflate;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "initSecondMapContainerView: ");
        }
        if (this.f29008u == null) {
            ViewGroup viewGroupM29094P = ((C5978b) this.f22320i).m29094P();
            if (viewGroupM29094P == null) {
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c(this.f22318g, "initSecondMapContainerView: rootView is null");
                    return;
                }
                return;
            }
            View viewFindViewById = viewGroupM29094P.findViewById(C4662R.id.bnav_rg_hd_map_stub);
            ViewGroup viewGroup = null;
            ViewStub viewStub = viewFindViewById instanceof ViewStub ? (ViewStub) viewFindViewById : null;
            if (viewStub != null) {
                try {
                    viewInflate = viewStub.inflate();
                } catch (Exception e10) {
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38117c()) {
                        enumC7268i2.m38116c(this.f22318g, "initSecondMapContainerView: " + e10);
                    }
                    viewGroup = (ViewGroup) viewGroupM29094P.findViewById(C4662R.id.bnav_rg_hd_map_container);
                }
            } else {
                viewInflate = null;
            }
            if (viewInflate == null) {
                viewInflate = viewGroupM29094P.findViewById(C4662R.id.bnav_rg_hd_map_container);
                viewInflate.getClass();
            }
            if (viewInflate instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewInflate;
            }
            this.f29008u = viewGroup;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.multimap.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RGMultiMapComponent.m30483b(this.f29042a, view);
                    }
                });
            }
        }
        if (this.f28203q == 2) {
            mo26221N();
        } else {
            m30471W();
        }
    }

    /* JADX INFO: renamed from: U */
    private final boolean m30469U() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getHdLaneDataInfo(bundle);
        return bundle.getInt("type", 0) == 1;
    }

    /* JADX INFO: renamed from: V */
    private final boolean m30470V() {
        C4330h c4330hM19126a = ((C5978b) this.f22320i).m20786j().m19141e("RGUgcGroupComponent").m19123a(10001).m19126a();
        Boolean bool = c4330hM19126a != null ? (Boolean) c4330hM19126a.m19161a("resultA", Boolean.FALSE) : null;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: W */
    private final void m30471W() {
        ViewGroup viewGroup = this.f29008u;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.width = m30490L().mo27608d(true);
            layoutParams2.height = m30490L().mo27601a(true);
            layoutParams2.gravity = 8388691;
            layoutParams2.bottomMargin = m30490L().mo27603b();
            layoutParams2.topMargin = 0;
            layoutParams2.leftMargin = 0;
            ViewGroup viewGroup2 = this.f29008u;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundResource(m30490L().mo27606c(true));
            }
            ViewGroup viewGroup3 = this.f29008u;
            if (viewGroup3 != null) {
                viewGroup3.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: X */
    private final void m30472X() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showNotification: " + this.f29004B);
        }
        if (this.f29004B >= 2) {
            return;
        }
        if (m30470V()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showNotification: isUgcReportVisible");
                return;
            }
            return;
        }
        Boolean value = C7369k.m38753r().m38767k().getValue();
        value.getClass();
        if (value.booleanValue() && C5032a.m23099b().m23105a("open_bei_dou_tag", true)) {
            C6895j c6895jM35908a = C6828x.m34987a().m35278e(124).m35925k(100).m35921g(3000).m35908a(new AbstractC6919t.d() { // from class: com.baidu.navisdk.pronavi.ui.multimap.c
                @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
                public final void onDismiss() {
                    RGMultiMapComponent.m30485d(this.f29043a);
                }
            });
            String strM23102a = C5032a.m23099b().m23102a("bei_dou_hd_tx", (String) null);
            if (TextUtils.isEmpty(strM23102a)) {
                strM23102a = JarUtils.getResources().getString(C4662R.string.bnav_rg_preload_hd_navi_bei_dou);
            }
            c6895jM35908a.m35916c(strM23102a);
            C7376b c7376bM38831a = new C7376b.b().m38830a(C4662R.drawable.bnav_ic_beidou_enter_guide).m38831a();
            String strM23102a2 = C5032a.m23099b().m23102a("bei_dou_hd_icon", (String) null);
            if (TextUtils.isEmpty(strM23102a2)) {
                c6895jM35908a.m35914b(C7080b.m37806f(C4662R.drawable.bnav_ic_beidou_enter_guide));
            } else {
                c6895jM35908a.m35911a(strM23102a2, c7376bM38831a, (InterfaceC7379e) null);
            }
            c6895jM35908a.mo23955g();
        } else {
            C6828x.m34987a().m35278e(124).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.bnav_ic_hd_tip)).m35916c(JarUtils.getResources().getString(C4662R.string.bnav_rg_preload_hd_navi)).m35921g(3000).m35908a(new AbstractC6919t.d() { // from class: com.baidu.navisdk.pronavi.ui.multimap.d
                @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
                public final void onDismiss() {
                    RGMultiMapComponent.m30486e(this.f29044a);
                }
            }).mo23955g();
        }
        this.f29004B++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private final void m30475a(C5474o.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onMultiMapTypeStateChange: " + bVar);
        }
        int i10 = C6239b.f29014a[bVar.m26572c().ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (bVar.m26570b() == EnumC5850a.D2 || bVar.m26570b() == EnumC5850a.INVALID) {
                C5630a c5630a = this.f29012y;
                if (c5630a != null) {
                    c5630a.m27472b();
                }
                m30462P();
            }
            C5568o c5568o = this.f29006s;
            if (c5568o != null) {
                c5568o.m27120a(this.f28203q, bVar, m30474a(bVar.m26573d(), bVar.m26572c(), bVar.m26570b()), bVar.m26569a() ? new C5778a(m30460O(), null, null, 6, null) : null);
                return;
            }
            return;
        }
        if (i10 == 3 || i10 == 4) {
            if (bVar.m26570b() == EnumC5850a.D3 || bVar.m26570b() == EnumC5850a.SPLIT) {
                m30464Q();
                C5568o c5568o2 = this.f29006s;
                if (c5568o2 != null) {
                    c5568o2.m27120a(this.f28203q, bVar, m30474a(bVar.m26573d(), EnumC5850a.D2, bVar.m26570b()), bVar.m26569a() ? new C5778a(m30460O(), null, null, 6, null) : null);
                }
                C5474o c5474o = (C5474o) ((C5978b) m21129l()).m25968b(C5474o.class);
                if ((c5474o == null || !c5474o.m26564h()) && C6823s.m34780f0().m34926k(130)) {
                    C6823s.m34780f0().m34901d(130);
                }
                C5630a c5630a2 = this.f29012y;
                if (c5630a2 != null) {
                    c5630a2.m27474d();
                }
                C6823s.m34780f0().m34916f(135);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30483b(RGMultiMapComponent rGMultiMapComponent, View view) {
        rGMultiMapComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGMultiMapComponent.f22318g, "initSecondMapContainerView mParentView: click");
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30487f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setCloseViewLayout: " + i10);
        }
        TextView textView = this.f29010w;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (i10 == 2) {
                layoutParams2.width = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_90dp);
                layoutParams2.height = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_28dp);
                layoutParams2.gravity = 53;
                layoutParams2.bottomMargin = 0;
                layoutParams2.leftMargin = 0;
                layoutParams2.rightMargin = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_6dp) + C6854a.m35415c().m35416a();
                layoutParams2.topMargin = ScreenUtil.getInstance().getStatusBarHeightFullScreen(textView.getContext().getApplicationContext());
                textView.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_12dp));
            } else {
                layoutParams2.width = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_100dp);
                layoutParams2.height = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_29dp);
                layoutParams2.gravity = 83;
                layoutParams2.topMargin = 0;
                layoutParams2.rightMargin = 0;
                layoutParams2.bottomMargin = m30490L().mo27609e() + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
                layoutParams2.leftMargin = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
                textView.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_14dp));
            }
            textView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m30488g(int i10) {
        if (i10 != 0) {
            TextView textView = this.f29010w;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        m30466R();
        TextView textView2 = this.f29010w;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    /* JADX INFO: renamed from: K */
    public C5780c mo27579K() {
        return new C5780c(m30490L().mo27611g(), 0, 2, null);
    }

    /* JADX INFO: renamed from: L */
    public final InterfaceC6249a m30490L() {
        InterfaceC6249a interfaceC6249a = this.f29009v;
        if (interfaceC6249a != null) {
            return interfaceC6249a;
        }
        C15526s.m79949m("secondMapSize");
        return null;
    }

    /* JADX INFO: renamed from: N */
    public abstract void mo26221N();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final String m30493c(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleAsrAction: " + str);
        }
        if (C5044f.m23195c().f24096H.f24435c || C7255b0.m38005s() || !EnumC4802b.FUNC_HD_NAVI_SETTING_ITEM.m21675b()) {
            return "暂不支持该指令";
        }
        if (C7050b.m37609q()) {
            return "AR导航不支持车道级引导模式";
        }
        RGMultiMapStateService.C5842a c5842a = RGMultiMapStateService.f27926y;
        int iM28512a = c5842a.m28512a(C6378a.f29433a.m31110k(), ((C5978b) m21129l()).mo20781e());
        BNCommSettingManager.getInstance().getUserSetMultiMapState(iM28512a);
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        boolean z10 = false;
        if (iHashCode == -89294738) {
            if (!str.equals("all_scene")) {
                return null;
            }
            C5474o c5474o = this.f29007t;
            if (c5474o != null && c5474o.m26562f()) {
                return "当前已是全屏模式";
            }
            C5568o c5568o = this.f29006s;
            if (c5568o != null && c5568o.m27123a(EnumC5850a.D3, true)) {
                z10 = true;
            }
            if (z10) {
                return "已为您切换至全屏模式";
            }
            return m30469U() ? "好的，前方将为您开启智能车道指引模式" : "抱歉，当前路段暂不支持车道级导航";
        }
        if (iHashCode == -81917568) {
            if (!str.equals("half_scene")) {
                return null;
            }
            if (!c5842a.m28514a(((C5978b) m21129l()).mo20781e())) {
                return "抱歉，暂不支持分屏模式";
            }
            C5474o c5474o2 = this.f29007t;
            if (c5474o2 != null && c5474o2.m26565i()) {
                return "当前已是分屏模式";
            }
            C5568o c5568o2 = this.f29006s;
            if (c5568o2 != null && c5568o2.m27123a(EnumC5850a.SPLIT, true)) {
                z10 = true;
            }
            if (z10) {
                return "已为您切换至分屏模式";
            }
            return m30469U() ? "好的，前方将为您开启智能车道指引模式" : "抱歉，当前路段暂不支持车道级导航";
        }
        if (iHashCode != 3417674) {
            if (iHashCode != 94756344 || !str.equals(NavigationLuaField.NAVI_LUA_NPC_CLOSE)) {
                return null;
            }
            C5568o c5568o3 = this.f29006s;
            if (c5568o3 == null) {
                return "已关闭车道级导航";
            }
            c5568o3.m27123a(EnumC5850a.D2, true);
            return "已关闭车道级导航";
        }
        if (!str.equals(NavigationLuaField.NAVI_LUA_NPC_OPEN)) {
            return null;
        }
        C5474o c5474o3 = this.f29007t;
        if (c5474o3 != null && c5474o3.m26561e()) {
            return "当前功能已开启";
        }
        if (iM28512a != 3 && iM28512a != 2) {
            iM28512a = 3;
        }
        EnumC5850a enumC5850a = iM28512a == 3 ? EnumC5850a.D3 : EnumC5850a.SPLIT;
        C5568o c5568o4 = this.f29006s;
        if (c5568o4 != null && c5568o4.m27123a(enumC5850a, true)) {
            z10 = true;
        }
        if (z10) {
            return "好的，已为您开启智能车道指引模式";
        }
        return m30469U() ? "好的，前方将为您开启智能车道指引模式" : "抱歉，当前路段暂不支持车道级导航";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f29006s = (C5568o) ((C5978b) m21129l()).mo25969c(C5568o.class);
        this.f29007t = (C5474o) ((C5978b) m21129l()).m25968b(C5474o.class);
        C5568o c5568o = this.f29006s;
        if (c5568o != null) {
            c5568o.m27122a(m30490L());
        }
        int i10 = this.f28203q;
        boolean z10 = i10 != 2;
        C5568o c5568o2 = this.f29006s;
        if (c5568o2 != null) {
            ViewGroup viewGroup = this.f29008u;
            c5568o2.m27121a(i10, viewGroup != null ? new C5779b(viewGroup, m30490L().mo27601a(z10), m30490L().mo27608d(z10), m30490L().mo27604b(z10), mo27579K()) : null, false);
        }
        C5568o c5568o3 = this.f29006s;
        if (c5568o3 != null) {
            c5568o3.m27127e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.multimap.e
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGMultiMapComponent.m30478a(this.f29045a, (C5474o.b) obj);
                }
            });
            c5568o3.m27126d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.multimap.f
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGMultiMapComponent.m30480a(this.f29046a, (Integer) obj);
                }
            });
            c5568o3.m27130h().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.multimap.g
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGMultiMapComponent.m30479a(this.f29047a, (Boolean) obj);
                }
            });
        }
        m30467S();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C5630a c5630a = this.f29012y;
        if (c5630a != null) {
            c5630a.m27470a();
        }
        this.f29012y = null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGMultiMapComponent";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.RGMultiMapComponent$a */
    public static final class C6238a {
        public /* synthetic */ C6238a(C15509j c15509j) {
            this();
        }

        private C6238a() {
        }
    }

    /* JADX INFO: renamed from: M */
    public final ViewGroup m30491M() {
        return this.f29008u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m30486e(RGMultiMapComponent rGMultiMapComponent) {
        rGMultiMapComponent.getClass();
        rGMultiMapComponent.f29005C = false;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        C5568o c5568o = this.f29006s;
        if (c5568o != null) {
            c5568o.m27125c(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m30485d(RGMultiMapComponent rGMultiMapComponent) {
        rGMultiMapComponent.getClass();
        rGMultiMapComponent.f29005C = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m30492a(InterfaceC6249a interfaceC6249a) {
        interfaceC6249a.getClass();
        this.f29009v = interfaceC6249a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30478a(RGMultiMapComponent rGMultiMapComponent, C5474o.b bVar) {
        rGMultiMapComponent.getClass();
        bVar.getClass();
        rGMultiMapComponent.m30475a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30480a(RGMultiMapComponent rGMultiMapComponent, Integer num) {
        rGMultiMapComponent.getClass();
        num.getClass();
        rGMultiMapComponent.m30488g(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30479a(RGMultiMapComponent rGMultiMapComponent, Boolean bool) {
        rGMultiMapComponent.getClass();
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        rGMultiMapComponent.m30472X();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        if (this.f28203q == 2) {
            mo26221N();
        } else {
            m30471W();
        }
        int i10 = this.f28203q;
        boolean z10 = i10 != 2;
        C5568o c5568o = this.f29006s;
        if (c5568o != null) {
            ViewGroup viewGroup = this.f29008u;
            C5568o.m27108a(c5568o, i10, viewGroup != null ? new C5779b(viewGroup, m30490L().mo27601a(z10), m30490L().mo27608d(z10), m30490L().mo27604b(z10), mo27579K()) : null, false, 4, null);
        }
        m30487f(this.f28203q);
    }

    /* JADX INFO: renamed from: a */
    private final C5779b m30474a(EnumC5851b enumC5851b, EnumC5850a enumC5850a, EnumC5850a enumC5850a2) {
        boolean z10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "createContainerParams: " + enumC5851b + ",  " + enumC5850a2 + " -> " + enumC5850a + ' ');
        }
        if (C6239b.f29014a[enumC5850a.ordinal()] == 2) {
            m30468T();
            z10 = this.f28203q != 2;
            ViewGroup viewGroup = this.f29008u;
            viewGroup.getClass();
            return new C5779b(viewGroup, m30490L().mo27601a(z10), m30490L().mo27608d(z10), m30490L().mo27604b(z10), mo27579K());
        }
        if (enumC5850a2 != EnumC5850a.SPLIT) {
            return null;
        }
        z10 = this.f28203q != 2;
        m30468T();
        ViewGroup viewGroup2 = this.f29008u;
        viewGroup2.getClass();
        return new C5779b(viewGroup2, m30490L().mo27601a(z10), m30490L().mo27608d(z10), m30490L().mo27604b(z10), mo27579K());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30477a(RGMultiMapComponent rGMultiMapComponent, View view) {
        rGMultiMapComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGMultiMapComponent.f22318g, "mCloseHDMapView: onclick");
        }
        if (C7084f.m37828b()) {
            return;
        }
        C6828x.m34987a().m35278e(130).m35916c("点击左侧模式切换按钮，再次开启车道级").m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_rg_hd_navi_icon)).m35924j(C4662R.drawable.nsdk_common_notification_beidou_bg).m35921g(5000).mo23955g();
        C5568o c5568o = rGMultiMapComponent.f29006s;
        if (c5568o != null) {
            c5568o.m27119a(rGMultiMapComponent.f28203q);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo28924c() {
        super.mo28924c();
        C5568o c5568o = this.f29006s;
        if (c5568o != null) {
            c5568o.m27132j();
        }
    }
}
