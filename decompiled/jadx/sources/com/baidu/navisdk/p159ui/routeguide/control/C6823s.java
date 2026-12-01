package com.baidu.navisdk.p159ui.routeguide.control;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.comapi.tts.C4621c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4913s;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.model.datastruct.destrec.C4893i;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.abtest.model.C4943l;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.module.routepreference.C5264c;
import com.baidu.navisdk.module.routepreference.C5271i;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6861d0;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6895j;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6932d;
import com.baidu.navisdk.p159ui.routeguide.model.C6933d0;
import com.baidu.navisdk.p159ui.routeguide.model.C6934e;
import com.baidu.navisdk.p159ui.routeguide.model.C6935f;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6944o;
import com.baidu.navisdk.p159ui.routeguide.model.C6950u;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.p159ui.widget.routesearchfilterview.BNRouteNearbySearchUtils;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.icar.p140ui.fragment.RGICarFragmentAdapterComponent;
import com.baidu.navisdk.pronavi.jmode.p144ui.notification.C5736b;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6221d;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6222e;
import com.baidu.navisdk.ugc.C6466d;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.navimageloader.C7376b;
import com.baidu.navisdk.util.navimageloader.InterfaceC7379e;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.yellowbannerui.controller.C7474a;
import com.baidu.navisdk.yellowtipdata.model.C7490c;
import com.baidu.navisdk.yellowtipdata.model.data.C7494c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.i18n.MessageBundle;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s */
/* JADX INFO: loaded from: classes3.dex */
public class C6823s {

    /* JADX INFO: renamed from: l */
    private static C6823s f32362l;

    /* JADX INFO: renamed from: i */
    private WeakReference<InterfaceC7030a> f32371i;

    /* JADX INFO: renamed from: a */
    private final ArrayList<C6895j> f32363a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private final ArrayList<C6935f> f32364b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private final ArrayList<C6222e> f32365c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    private final ArrayList<C6221d> f32366d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private final ArrayList<C6920u> f32367e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    private final ArrayList<C6950u> f32368f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private final ArrayList<C6888i> f32369g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private final ArrayList<C6934e> f32370h = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    private boolean f32372j = false;

    /* JADX INFO: renamed from: k */
    public boolean f32373k = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$a0 */
    public class a0 implements C6935f.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C7494c f32374a;

        public a0(C7494c c7494c) {
            this.f32374a = c7494c;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.model.C6935f.c
        /* JADX INFO: renamed from: a */
        public void mo34947a(int i10) {
            if (i10 == 1) {
                if (this.f32374a.m39652l() == 3) {
                    C6823s.this.m34794q0();
                } else {
                    int iM39640e = this.f32374a.m39640e();
                    if (iM39640e == 0) {
                        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RGNotificationController", "nothing");
                        }
                    } else if (iM39640e == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putString("url", this.f32374a.m39653m());
                        C4666b.m20999a(15, (Object) RGICarFragmentAdapterComponent.f27328u.m27544a(bundle));
                    } else if (iM39640e == 2) {
                        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                        if (enumC7268i2.m38120d()) {
                            enumC7268i2.m38122e("RGNotificationController", "CLICK_ACTION_RE_CAL");
                        }
                    }
                }
            }
            C7411b.m39083r().m39087a("11.0.3.1352", String.valueOf(this.f32374a.m39652l()), "1", String.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$b */
    public class b extends AbstractC6919t.f {
        public b(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$c */
    public class c extends AbstractC6919t.f {
        public c(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$c0 */
    public class c0 extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C7494c f32379a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6933d0 f32380b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Bundle f32381c;

        public c0(C7494c c7494c, C6933d0 c6933d0, Bundle bundle) {
            this.f32379a = c7494c;
            this.f32380b = c6933d0;
            this.f32381c = bundle;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().m39087a("3.6.2", String.valueOf(this.f32379a.m39652l()), null, "1");
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showComOperableNoteWithCloud,onConfirmBtnClick");
            }
            int iM39640e = this.f32379a.m39640e();
            if (iM39640e != 0) {
                if (iM39640e != 1) {
                    if (iM39640e == 2) {
                        C7411b.m39083r().m39087a("3.6.2", String.valueOf(this.f32379a.m39652l()), null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        C6929b0.f33537E = C6823s.this.m34801u(this.f32379a.m39652l());
                        GeoPoint geoPointM34771c = C6823s.m34771c(this.f32380b.m36482b(), this.f32380b.m36486c());
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RGNotificationController", " showComOperableNoteWithCloud, geoPoint:" + geoPointM34771c);
                            enumC7268i.m38122e("RGNotificationController", " showComOperableNoteWithCloud, mode, x:" + this.f32380b.m36482b() + ",y:" + this.f32380b.m36486c());
                        }
                        C4585b c4585b = new C4585b();
                        c4585b.f21868a = new RoutePlanNode(C7366h.m38716b(), 3, "我的位置", "");
                        c4585b.f21869b = new RoutePlanNode(geoPointM34771c, 8, this.f32380b.m36481a(), "", this.f32380b.m36493d());
                        c4585b.f21873f = 2;
                        c4585b.f21874g = 0;
                        c4585b.f21883p = null;
                        Bundle bundle = this.f32381c;
                        bundle.putBoolean("restore_dest_cal", true);
                        c4585b.f21885r = bundle;
                        C6784b.m34169g0().m34207a(c4585b, true);
                    }
                } else if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNotificationController", "nothing");
                }
            } else if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "nothing");
            }
            C7411b.m39083r().m39087a("11.0.3.1352", String.valueOf(this.f32379a.m39652l()), "1", "1");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$d */
    public class d extends AbstractC6919t.f {
        public d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            C5416b.m26061p().m26073b(true);
            C6822r.m34746h().m34749a();
            C6823s.this.m34786i0();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C5416b.m26061p().m26073b(false);
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
                C6822r.m34746h().m34761g();
                C6823s.this.m34800t0();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C5416b.m26061p().m26073b(false);
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
                C6822r.m34746h().m34761g();
                C6823s.this.m34800t0();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            C5416b.m26061p().m26073b(true);
            C6822r.m34746h().m34749a();
            C6823s.this.m34786i0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$d0 */
    public class d0 implements InterfaceC4673a0 {
        public d0() {
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
        /* JADX INFO: renamed from: k */
        public View[] mo21135k() {
            View viewM36238R;
            View viewM36238R2;
            View viewM36238R3;
            if (C6823s.this.m34929m() && C6823s.this.f32369g != null && !C6823s.this.f32369g.isEmpty()) {
                C6888i c6888i = (C6888i) C6823s.this.f32369g.get(C6823s.this.f32369g.size() - 1);
                if (c6888i == null || (viewM36238R3 = c6888i.m36238R()) == null || !viewM36238R3.isShown()) {
                    return null;
                }
                return new View[]{viewM36238R3};
            }
            if (C6823s.this.m34933o() && C6823s.this.f32367e != null && !C6823s.this.f32367e.isEmpty()) {
                C6920u c6920u = (C6920u) C6823s.this.f32367e.get(C6823s.this.f32367e.size() - 1);
                if (c6920u == null || (viewM36238R2 = c6920u.m36238R()) == null || !viewM36238R2.isShown()) {
                    return null;
                }
                return new View[]{viewM36238R2};
            }
            if (!C6823s.this.m34931n() || C6823s.this.f32363a.isEmpty()) {
                return null;
            }
            C6935f c6935f = (C6935f) C6823s.this.f32364b.get(C6823s.this.f32364b.size() - 1);
            C6895j c6895j = (C6895j) C6823s.this.f32363a.get(C6823s.this.f32363a.size() - 1);
            if (c6895j == null || c6935f.f33629w != 1 || (viewM36238R = c6895j.m36238R()) == null || !viewM36238R.isShown()) {
                return null;
            }
            return new View[]{viewM36238R};
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$e */
    public class e extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4913s f32385a;

        public e(C6823s c6823s, C4913s c4913s) {
            this.f32385a = c4913s;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C5416b.m26061p().m26073b(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C5416b.m26061p().m26073b(false);
            C5415a.m26041k().m26060j();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGRoutePlanFunc rGRoutePlanFunc;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showPickPoint() --> onConfirmBtnClick()");
            }
            C5416b.m26061p().m26073b(false);
            EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
            ArrayList<C5119a> arrayListM23679e = enumC5120b.m23679e();
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("onConfirmBtnClick() --> viaNodeList.size = ");
                sb2.append(arrayListM23679e == null ? 0 : arrayListM23679e.size());
                enumC7268i.m38122e("RGNotificationController", sb2.toString());
            }
            if (C4820j.m21710e()) {
                int iM37601i = C7050b.m37601i();
                if (arrayListM23679e != null && arrayListM23679e.size() >= iM37601i) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGNotificationController", "showPickPoint --> 途经点数量大于" + iM37601i + "个，直接返回！！！");
                    }
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_max_add_via_by_waysearch));
                    return;
                }
            } else if (arrayListM23679e != null && arrayListM23679e.size() >= BNSettingManager.getViaPointCount()) {
                if (EnumC7268i.f34756h0) {
                    EnumC7268i.OPEN_SDK.m38126f("RGNotificationController", "showPickPoint --> " + BNSettingManager.getViaPointCount());
                }
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_over));
                return;
            }
            BNRoutePlaner.getInstance().m20503h(1);
            if (C5415a.m26041k().m26058h()) {
                C5415a.m26041k().m26046a(false);
                C5415a.m26041k().m26055e(-1);
                C5412c.m26019a();
                BNMapController.getInstance().updateLayer(4);
                BNMapController.getInstance().showLayer(4, false);
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410310", "410310");
            }
            C6929b0.m36405D();
            C6929b0.f33537E = 1;
            String str = C5416b.m26061p().m26083h() != null ? C5416b.m26061p().m26083h().f23443a : "";
            GeoPoint geoPointM26078e = C5416b.m26061p().m26078e();
            String str2 = C5416b.m26061p().m26083h().f23444b;
            C5119a c5119a = new C5119a();
            c5119a.setName(str);
            c5119a.setGeoPoint(geoPointM26078e);
            c5119a.setUID(str2);
            c5119a.m23648c(BNRouteNearbySearchUtils.getRouteAroundCategoryByStyleId(this.f32385a.f23445c));
            enumC5120b.m23667a(c5119a, false);
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28240a(geoPointM26078e, str, str2);
            }
            C6822r.m34746h().m34758d();
            C7411b.m39083r().m39087a("3.g.3.2", BNRouteNearbySearchUtils.getRouteAroundOpsTypeByStyleId(this.f32385a.f23445c), null, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$e0 */
    public class e0 extends C6920u.l {
        public e0(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C7411b.m39083r().m39087a("3.6.2.2", null, "3", null);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().m39087a("3.6.2.2", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGRoutePlanFunc rGRoutePlanFunc;
            C6929b0.m36405D();
            C6929b0.f33537E = 11;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28253c(48);
            }
            C6823s.m34780f0().m34862a(false, false, false);
            C7411b.m39083r().m39087a("3.6.2.2", null, "1", null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$f */
    public class f extends AbstractC6919t.f {
        public f() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            C5416b.m26061p().m26079e(true);
            C6822r.m34746h().m34749a();
            C6823s.this.m34786i0();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C5416b.m26061p().m26079e(false);
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
                C6822r.m34746h().m34761g();
                C6823s.this.m34800t0();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C5416b.m26061p().m26079e(false);
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
                C6822r.m34746h().m34761g();
                C6823s.this.m34800t0();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            C5416b.m26061p().m26079e(true);
            C6822r.m34746h().m34749a();
            C6823s.this.m34786i0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$f0 */
    public class f0 extends AbstractC6919t.f {
        public f0(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            BNSettingManager.setVoiceRecommendNotificationShowCnt(BNSettingManager.getVoiceRecommendNotificationShowCnt() + 1);
            C7411b.m39083r().m39087a("5.4.1", "1", null, null);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$g */
    public class g implements C6920u.j {
        public g(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.j
        /* JADX INFO: renamed from: a */
        public void mo34161a() {
            C5416b.m26061p().m26079e(false);
            C5415a.m26041k().m26060j();
            if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState()) && C6784b.m34169g0().m34179I()) {
                C6822r.m34746h().m34758d();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$g0 */
    public class g0 extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f32387a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f32388b;

        public g0(C6823s c6823s, String str, String str2) {
            this.f32387a = str;
            this.f32388b = str2;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().m39087a("5.4.1", "3", null, null);
            BNCommSettingManager.getInstance().setHasVoiceRecommendClicked(true);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            Context contextM20959a = C4665a.m20958c().m20959a();
            if (!C7259d0.m38034b(contextM20959a)) {
                TipTool.onCreateToastDialog(contextM20959a, "当前网络异常");
                return;
            }
            C7411b.m39083r().m39087a("5.4.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
            if (voiceInterfaceImplProxyM21165o != null) {
                voiceInterfaceImplProxyM21165o.downloadVoice(this.f32387a);
            }
            BNCommSettingManager.getInstance().setHasVoiceRecommendClicked(true);
            String str = "正在为你下载" + this.f32388b;
            TTSPlayerControl.playTTS(str, 1);
            TipTool.onCreateToastDialog(contextM20959a, str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$h */
    public class h extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4918x f32389a;

        public h(C4918x c4918x) {
            this.f32389a = c4918x;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C5416b.m26061p().m26079e(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C5416b.m26061p().m26079e(false);
            C5415a.m26041k().m26060j();
            if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState()) && C6784b.m34169g0().m34179I()) {
                C6822r.m34746h().m34758d();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGRoutePlanFunc rGRoutePlanFunc;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showPickPoint() --> onConfirmBtnClick()");
            }
            C5416b.m26061p().m26079e(false);
            C5415a.m26041k().m26060j();
            EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
            ArrayList<C5119a> arrayListM23679e = enumC5120b.m23679e();
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("onConfirmBtnClick() --> viaNodeList.size = ");
                sb2.append(arrayListM23679e == null ? 0 : arrayListM23679e.size());
                enumC7268i.m38122e("RGNotificationController", sb2.toString());
            }
            if (C4820j.m21710e()) {
                int iM37601i = C7050b.m37601i();
                if (arrayListM23679e != null && arrayListM23679e.size() >= iM37601i) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGNotificationController", "showPickPoint --> 途经点数量大于" + iM37601i + "个，直接返回！！！");
                    }
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_max_add_via_by_waysearch));
                    if (C6823s.this.f32371i == null || C6823s.this.f32371i.get() == null) {
                        return;
                    }
                    ((InterfaceC7030a) C6823s.this.f32371i.get()).mo37335e();
                    return;
                }
            } else if (arrayListM23679e != null && arrayListM23679e.size() >= BNSettingManager.getViaPointCount()) {
                if (EnumC7268i.f34756h0) {
                    EnumC7268i.OPEN_SDK.m38126f("RGNotificationController", "showPickPoint --> " + BNSettingManager.getViaPointCount());
                }
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_over));
                if (C6823s.this.f32371i == null || C6823s.this.f32371i.get() == null) {
                    return;
                }
                ((InterfaceC7030a) C6823s.this.f32371i.get()).mo37335e();
                return;
            }
            BNRoutePlaner.getInstance().m20503h(1);
            if (C5415a.m26041k().m26058h()) {
                C5415a.m26041k().m26046a(false);
                C5415a.m26041k().m26055e(-1);
                if (C6784b.m34169g0().m34179I()) {
                    C6822r.m34746h().m34757c();
                } else {
                    C5412c.m26019a();
                    BNMapController.getInstance().updateLayer(4);
                    BNMapController.getInstance().showLayer(4, false);
                }
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410310", "410310");
            }
            C6929b0.m36405D();
            C6929b0.f33537E = 1;
            C4918x c4918x = this.f32389a;
            String str = c4918x.f23485e;
            GeoPoint geoPoint = c4918x.f23491k;
            String str2 = c4918x.f23496p;
            C5119a c5119a = new C5119a();
            c5119a.setName(str);
            c5119a.setGeoPoint(geoPoint);
            c5119a.setUID(str2);
            c5119a.m23648c(C5415a.m26041k().m26047b());
            c5119a.m23647b(C5415a.m26041k().m26052d());
            enumC5120b.m23667a(c5119a, false);
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28240a(geoPoint, str, str2);
            }
            C6822r.m34746h().m34758d();
            if (C5415a.m26041k().m26056f() == 1) {
                C7411b.m39083r().m39087a("3.g.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            } else {
                C7411b.m39083r().m39087a("3.g.1", "1", null, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$h0 */
    public class h0 extends AbstractC6919t.f {
        public h0(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C6929b0.f33535C = false;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C6929b0.f33535C = false;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$i */
    public class i extends AbstractC6919t.f {
        public i() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            C5416b.m26061p().m26079e(true);
            C6822r.m34746h().m34749a();
            C6823s.this.m34786i0();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C5416b.m26061p().m26079e(false);
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
                C6822r.m34746h().m34761g();
                C6823s.this.m34800t0();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C5416b.m26061p().m26079e(false);
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
                C6822r.m34746h().m34761g();
                C6823s.this.m34800t0();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            C5416b.m26061p().m26079e(true);
            C6822r.m34746h().m34749a();
            C6823s.this.m34786i0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$i0 */
    public class i0 extends C6920u.l {
        public i0(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showWaitRPResult --> click cancel btn, quit nav!!!");
            }
            C7411b.m39083r().m39087a("3.v.a", "1", "1", null);
            C4943l.m22634x().m22645t();
            C6784b.m34169g0().m34186P();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGRoutePlanFunc rGRoutePlanFunc;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showWaitRPResult --> click confirm btn, re calc route!!!");
            }
            C6929b0.m36405D().f33558s = false;
            C6828x.m34987a().m35146A1();
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28254d(C6813d.m34556K().m34634m());
            }
            C6823s.m34780f0().m34862a(false, false, false);
            C7054f.f34366a.m37679a(C6784b.m34169g0().m34233j(), "RGRouteGuideService", 600010);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$j */
    public class j implements j0<C6950u> {
        public j(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.control.C6823s.j0
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean mo34950a(C6950u c6950u) {
            return c6950u != null && c6950u.f33814l;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$j0 */
    public interface j0<T> {
        /* JADX INFO: renamed from: a */
        boolean mo34950a(T t10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$k */
    public class k extends C6920u.l {
        public k() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C5416b.m26061p().m26079e(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C5416b.m26061p().m26079e(false);
            C5415a.m26041k().m26060j();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showPickPoint() --> onConfirmBtnClick()");
            }
            C5416b.m26061p().m26079e(false);
            C5415a.m26041k().m26060j();
            EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
            ArrayList<C5119a> arrayListM23679e = enumC5120b.m23679e();
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("onConfirmBtnClick() --> viaNodeList.size = ");
                sb2.append(arrayListM23679e == null ? 0 : arrayListM23679e.size());
                enumC7268i.m38122e("RGNotificationController", sb2.toString());
            }
            if (C4820j.m21710e()) {
                int iM37601i = C7050b.m37601i();
                if (arrayListM23679e != null && arrayListM23679e.size() >= iM37601i) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGNotificationController", "showPickPoint --> 途经点数量大于" + iM37601i + "个，直接返回！！！");
                    }
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37785a(C4662R.string.nsdk_string_rg_max_add_via_exceeded, Integer.valueOf(iM37601i)));
                    if (C6823s.this.f32371i == null || C6823s.this.f32371i.get() == null) {
                        return;
                    }
                    ((InterfaceC7030a) C6823s.this.f32371i.get()).mo37335e();
                    return;
                }
            } else if (arrayListM23679e != null && arrayListM23679e.size() >= BNSettingManager.getViaPointCount()) {
                if (EnumC7268i.f34756h0) {
                    EnumC7268i.OPEN_SDK.m38126f("RGNotificationController", "showPickPoint --> " + BNSettingManager.getViaPointCount());
                }
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_over));
                if (C6823s.this.f32371i == null || C6823s.this.f32371i.get() == null) {
                    return;
                }
                ((InterfaceC7030a) C6823s.this.f32371i.get()).mo37335e();
                return;
            }
            BNRoutePlaner.getInstance().m20503h(1);
            if (C5415a.m26041k().m26058h()) {
                C5415a.m26041k().m26046a(false);
                C5415a.m26041k().m26055e(-1);
                C5412c.m26019a();
                BNMapController.getInstance().updateLayer(4);
                BNMapController.getInstance().showLayer(4, false);
                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410310", "410310");
            }
            C6929b0.m36405D();
            C6929b0.f33537E = 1;
            String str = C5416b.m26061p().m26062a() != null ? C5416b.m26061p().m26062a().f23485e : "";
            GeoPoint geoPointM26078e = C5416b.m26061p().m26078e();
            String str2 = C5416b.m26061p().m26062a().f23496p;
            C5119a c5119a = new C5119a();
            c5119a.setName(str);
            c5119a.setGeoPoint(geoPointM26078e);
            c5119a.setUID(str2);
            c5119a.m23648c(C5415a.m26041k().m26047b());
            c5119a.m23647b(C5415a.m26041k().m26052d());
            enumC5120b.m23667a(c5119a, false);
            C6818n.m34704f().m34712a(geoPointM26078e, str, str2);
            C6822r.m34746h().m34758d();
            if (C5415a.m26041k().m26056f() == 1) {
                C7411b.m39083r().m39087a("3.g.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            } else {
                C7411b.m39083r().m39087a("3.g.1", "1", null, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$l */
    public class l extends AbstractC6919t.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4878b f32393a;

        public l(C6823s c6823s, C4878b c4878b) {
            this.f32393a = c4878b;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            C5416b.m26061p().m26071a(true);
            BNMapController.getDynamicOverlay().focusIdsBySid(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE, this.f32393a.m22104r());
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C5416b.m26061p().m26071a(false);
            BNMapController.getDynamicOverlay().cancelFocusAll(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C5416b.m26061p().m26073b(false);
            BNMapController.getDynamicOverlay().cancelFocusAll(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            C5416b.m26061p().m26071a(true);
            BNMapController.getDynamicOverlay().focusIdsBySid(BNDynamicOverlay.Key.ROUTE_AROUND_NE_CS_BUBBLE, this.f32393a.m22104r());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$m */
    public class m extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4878b f32394a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f32395b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f32396c;

        public m(C6823s c6823s, C4878b c4878b, int i10, String str) {
            this.f32394a = c4878b;
            this.f32395b = i10;
            this.f32396c = str;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C5416b.m26061p().m26071a(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showAroundNeCsPoint --> onCancelBtnClick()");
            }
            C5416b.m26061p().m26071a(false);
            C5415a.m26041k().m26060j();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            C7411b.m39083r().mo21702a("3.17.1.9", this.f32396c);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGRoutePlanFunc rGRoutePlanFunc;
            RGRoutePlanFunc rGRoutePlanFunc2;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showAroundNeCsPoint --> onConfirmBtnClick()");
            }
            C5416b.m26061p().m26073b(false);
            String strM22098l = this.f32394a.m22098l();
            GeoPoint geoPointM22094h = this.f32394a.m22094h();
            String strM22104r = this.f32394a.m22104r();
            C5119a c5119a = new C5119a();
            c5119a.setName(strM22098l);
            c5119a.setGeoPoint(geoPointM22094h);
            c5119a.setUID(strM22104r);
            c5119a.setIconType(1);
            c5119a.m23648c(IBNRouteResultManager.NearbySearchKeyword.Charging_Station);
            int i10 = this.f32395b;
            if (i10 == 1 || i10 == 3) {
                EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
                ArrayList<C5119a> arrayListM23679e = enumC5120b.m23679e();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNotificationController", "showAroundNeCsPoint --> onConfirmBtnClick() --> viaNodeList.size = " + arrayListM23679e.size());
                }
                if (C4820j.m21710e()) {
                    int iM37601i = C7050b.m37601i();
                    if (arrayListM23679e.size() >= iM37601i) {
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RGNotificationController", "showAroundNeCsPoint --> 途经点数量大于" + iM37601i + "个，直接返回！！！");
                        }
                        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_max_add_via_by_waysearch));
                        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
                        return;
                    }
                } else if (arrayListM23679e.size() >= BNSettingManager.getViaPointCount()) {
                    if (EnumC7268i.f34756h0) {
                        EnumC7268i.OPEN_SDK.m38126f("RGNotificationController", "showAroundNeCsPoint --> " + BNSettingManager.getViaPointCount());
                    }
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_over));
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
                    return;
                }
                BNRoutePlaner.getInstance().m20503h(1);
                C6929b0.f33537E = 1;
                enumC5120b.m23667a(c5119a, false);
                RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
                if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                    rGRoutePlanFunc.m28241a(geoPointM22094h, strM22098l, strM22104r, 1);
                }
                if (this.f32395b == 1) {
                    C7411b.m39083r().m39087a("3.g.3.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
                }
            } else {
                BNRoutePlaner.getInstance().m20503h(0);
                C6929b0.f33537E = 14;
                C5416b.m26061p().m26070a(c5119a.mName);
                RGBaseLogicFrame rGBaseLogicFrameM34234k2 = C6784b.m34169g0().m34234k();
                if (rGBaseLogicFrameM34234k2 != null && (rGRoutePlanFunc2 = (RGRoutePlanFunc) rGBaseLogicFrameM34234k2.m21969c("RGRoutePlanFunc")) != null) {
                    rGRoutePlanFunc2.m28230a(c5119a);
                }
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            C7411b.m39083r().mo21702a("3.17.1.8", this.f32396c);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$n */
    public class n extends AbstractC6919t.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5249e f32397a;

        public n(C6823s c6823s, C5249e c5249e) {
            this.f32397a = c5249e;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            C5416b.m26061p().m26075c(true);
            BNMapController.getDynamicOverlay().focusIdsBySid(BNDynamicOverlay.Key.SERVICE_AREA_ADD_VIA, this.f32397a.m24881k());
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C5416b.m26061p().m26075c(false);
            BNMapController.getDynamicOverlay().cancelFocusAll(BNDynamicOverlay.Key.SERVICE_AREA_ADD_VIA);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C5416b.m26061p().m26075c(false);
            BNMapController.getDynamicOverlay().cancelFocusAll(BNDynamicOverlay.Key.SERVICE_AREA_ADD_VIA);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            C5416b.m26061p().m26075c(true);
            BNMapController.getDynamicOverlay().focusIdsBySid(BNDynamicOverlay.Key.SERVICE_AREA_ADD_VIA, this.f32397a.m24881k());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$o */
    public class o extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5249e f32398a;

        public o(C6823s c6823s, C5249e c5249e) {
            this.f32398a = c5249e;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C5416b.m26061p().m26075c(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showAroundCarServiceAreaPoint --> onCancelBtnClick()");
            }
            C5416b.m26061p().m26075c(false);
            C5415a.m26041k().m26060j();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGRoutePlanFunc rGRoutePlanFunc;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showAroundCarServiceAreaPoint --> onConfirmBtnClick()");
            }
            C5416b.m26061p().m26073b(false);
            String strM24880j = this.f32398a.m24880j();
            GeoPoint geoPointM24882l = this.f32398a.m24882l();
            String strM24881k = this.f32398a.m24881k();
            C5119a c5119a = new C5119a();
            c5119a.setName(strM24880j);
            c5119a.setGeoPoint(geoPointM24882l);
            c5119a.setUID(strM24881k);
            c5119a.m23648c(IBNRouteResultManager.NearbySearchKeyword.Service);
            EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
            ArrayList<C5119a> arrayListM23679e = enumC5120b.m23679e();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showAroundCarServiceAreaPoint --> onConfirmBtnClick() --> viaNodeList.size = " + arrayListM23679e.size());
            }
            if (C4820j.m21710e()) {
                int iM37601i = C7050b.m37601i();
                if (arrayListM23679e.size() >= iM37601i) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGNotificationController", "showAroundCarServiceAreaPoint --> 途经点数量大于" + iM37601i + "个，直接返回！！！");
                    }
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_max_add_via_by_waysearch));
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
                    return;
                }
            } else if (arrayListM23679e.size() >= BNSettingManager.getViaPointCount()) {
                if (EnumC7268i.f34756h0) {
                    EnumC7268i.OPEN_SDK.m38126f("RGNotificationController", "showAroundCarServiceAreaPoint --> " + BNSettingManager.getViaPointCount());
                }
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_over));
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
                return;
            }
            BNRoutePlaner.getInstance().m20503h(1);
            C6929b0.f33537E = 1;
            enumC5120b.m23667a(c5119a, false);
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28242a(geoPointM24882l, strM24880j, strM24881k, 0, 2, 2);
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$p */
    public class p extends AbstractC6919t.f {
        public p(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            C5416b.m26061p().m26077d(true);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C5416b.m26061p().m26077d(false);
            BNMapController.getDynamicOverlay().cancelZoom(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
            BNMapController.getDynamicOverlay().cancelFocusAll(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C5416b.m26061p().m26077d(false);
            BNMapController.getDynamicOverlay().cancelZoom(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
            BNMapController.getDynamicOverlay().cancelFocusAll(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            C5416b.m26061p().m26077d(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$q */
    public class q implements View.OnClickListener {
        public q(C6823s c6823s) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5416b.m26061p().m26077d(false);
            if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$r */
    public class r extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4893i f32399a;

        public r(C6823s c6823s, C4893i c4893i) {
            this.f32399a = c4893i;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C5416b.m26061p().m26077d(false);
            if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C5416b.m26061p().m26077d(false);
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null) {
                C7411b.m39083r().m39087a("11.0.22.1793", c5978bM34245v.m29091M(), this.f32399a.m22329o(), "1");
            }
            Bundle bundle = new Bundle();
            bundle.putInt("key_type_show_views", 9);
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGRoutePlanFunc rGRoutePlanFunc;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showDestRecParkPoint() --> onConfirmBtnClick()");
            }
            C5416b.m26061p().m26077d(false);
            RoutePlanNode routePlanNode = new RoutePlanNode();
            routePlanNode.setName(this.f32399a.m22325k());
            routePlanNode.setUID(this.f32399a.m22329o());
            routePlanNode.setGeoPoint(C7286r.m38257a(this.f32399a.m22328n()));
            routePlanNode.setFrom(2);
            routePlanNode.setNodeType(2);
            BNRoutePlaner.getInstance().m20503h(0);
            C6929b0.f33537E = 14;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28235a(routePlanNode, 1, (Bundle) null);
            }
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null) {
                C7411b.m39083r().m39087a("11.0.22.1793", c5978bM34245v.m29091M(), this.f32399a.m22329o(), "0");
            }
            if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$s */
    public class s extends AbstractC6919t.f {
        public s() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            C5416b.m26061p().m26081f(true);
            C6822r.m34746h().m34749a();
            C6828x.m34987a().m35248b();
            C6823s.this.m34786i0();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C5416b.m26061p().m26081f(false);
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            C6828x.m34987a().m35227a(0L);
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
                C6822r.m34746h().m34761g();
                C6823s.this.m34800t0();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C5416b.m26061p().m26081f(false);
            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
            C6828x.m34987a().m35227a(0L);
            if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState())) {
                C6822r.m34746h().m34761g();
                C6823s.this.m34800t0();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            C5416b.m26061p().m26081f(true);
            C6822r.m34746h().m34749a();
            C6828x.m34987a().m35248b();
            C6823s.this.m34786i0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$t */
    public class t extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ GeoPoint f32401a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoutePlanNode f32402b;

        public t(C6823s c6823s, GeoPoint geoPoint, RoutePlanNode routePlanNode) {
            this.f32401a = geoPoint;
            this.f32402b = routePlanNode;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C5416b.m26061p().m26081f(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C5416b.m26061p().m26081f(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            RGRoutePlanFunc rGRoutePlanFunc;
            C5416b.m26061p().m26081f(false);
            BNRoutePlaner.getInstance().m20503h(3);
            if (C5415a.m26041k().m26058h()) {
                C5415a.m26041k().m26046a(false);
                C5415a.m26041k().m26055e(-1);
                C5412c.m26019a();
                BNMapController.getInstance().updateLayer(4);
                BNMapController.getInstance().showLayer(4, false);
            }
            C6929b0.m36405D();
            C6929b0.f33537E = 6;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                RoutePlanNode routePlanNode = new RoutePlanNode();
                routePlanNode.setGeoPoint(this.f32401a);
                rGRoutePlanFunc.m28252b(routePlanNode);
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo19973a(this.f32402b);
            }
            C7411b.m39083r().m39087a("3.g.2", null, null, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$u */
    public class u implements j0<C6950u> {
        public u(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.control.C6823s.j0
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public boolean mo34950a(C6950u c6950u) {
            return c6950u != null && c6950u.f33814l;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$v */
    public class v extends AbstractC7421f<String, String> {
        public v(C6823s c6823s, String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoice", "showFirstVoiceGuide()");
            }
            C6828x.m34987a().m35278e(113).m35925k(100).m35921g(10000).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_asr_normal)).m35916c("呼叫'小度小度'开启语音控制").mo23955g();
            BNCommSettingManager.getInstance().setFirstVoiceNotifyGuide(false);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$w */
    public class w implements C6935f.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32403a;

        public w(C6823s c6823s, int i10) {
            this.f32403a = i10;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.model.C6935f.c
        /* JADX INFO: renamed from: a */
        public void mo34947a(int i10) {
            C7411b.m39083r().m39087a("3.15.1.3", String.valueOf(this.f32403a), String.valueOf(i10), null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$x */
    public class x extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32404a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Bundle f32405b;

        public x(C6823s c6823s, int i10, Bundle bundle) {
            this.f32404a = i10;
            this.f32405b = bundle;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C7411b.m39083r().m39087a("11.0.3.1352", String.valueOf(this.f32404a), "1", "1");
            C4585b c4585b = new C4585b();
            c4585b.f21868a = new RoutePlanNode(C7366h.m38716b(), 3, "我的位置", "");
            c4585b.f21873f = 2;
            c4585b.f21874g = 0;
            c4585b.f21871d = C6784b.m34169g0().m34229f().m37354d();
            c4585b.f21883p = null;
            C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
            RoutePlanNode routePlanNodeM22508g = c4927f.m22508g();
            Bundle bundle = this.f32405b;
            if (bundle != null && bundle.containsKey("permitInfoId")) {
                String string = this.f32405b.getString("permitInfoId");
                String strM22514i = c4927f.m22514i();
                if (!TextUtils.isEmpty(strM22514i)) {
                    if (C7283p0.m38220a(strM22514i.split(SystemInfoUtil.COMMA), string)) {
                        string = strM22514i;
                    } else {
                        string = string + SystemInfoUtil.COMMA + strM22514i;
                    }
                }
                c4927f.m22486a(string);
            }
            c4585b.f21869b = routePlanNodeM22508g;
            C6784b.m34169g0().m34207a(c4585b, true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$y */
    public class y implements C6935f.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32406a;

        public y(int i10) {
            this.f32406a = i10;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.model.C6935f.c
        /* JADX INFO: renamed from: a */
        public void mo34947a(int i10) {
            if (i10 == 1 && this.f32406a == 3) {
                C6823s.this.m34794q0();
            }
            C7411b.m39083r().m39087a("11.0.3.1352", String.valueOf(this.f32406a), "1", String.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static C6823s m34780f0() {
        C6823s c6823s = f32362l;
        if (c6823s == null || !c6823s.m34883b(C6784b.m34169g0().m34182L())) {
            synchronized (C6823s.class) {
                try {
                    C6823s c6823s2 = f32362l;
                    if (c6823s2 == null || !c6823s2.m34883b(C6784b.m34169g0().m34182L())) {
                        if (C6784b.m34169g0().m34182L()) {
                            f32362l = new C5736b();
                        } else {
                            f32362l = new C6823s();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32362l;
    }

    /* JADX INFO: renamed from: g0 */
    private Bundle m34783g0() {
        Bundle bundle = new Bundle();
        if (JNIGuidanceControl.getInstance().getLocalRouteInfo(bundle)) {
            return bundle;
        }
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    private String m34785h0() {
        String strM25087b = C5271i.m25081i().m25087b();
        return !TextUtils.isEmpty(strM25087b) ? JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_common_notification_route_prefer, strM25087b) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public void m34786i0() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10005).m19126a();
        }
    }

    /* JADX INFO: renamed from: j0 */
    private boolean m34787j0() {
        Iterator<C6950u> it = m34924j().iterator();
        while (it.hasNext()) {
            if (it.next().f33808f == 116) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k0 */
    private boolean m34788k0() {
        Iterator<C6950u> it = m34924j().iterator();
        while (it.hasNext()) {
            if (it.next().f33808f == 145) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l0 */
    private boolean m34789l0() {
        Iterator<C6935f> it = m34909e().iterator();
        while (it.hasNext()) {
            if (it.next().f33625s == 114) {
                return true;
            }
        }
        return m34787j0();
    }

    /* JADX INFO: renamed from: m0 */
    private boolean m34790m0() {
        int iM20496e = BNRoutePlaner.getInstance().m20496e();
        return iM20496e == 3 || iM20496e == 1;
    }

    /* JADX INFO: renamed from: n0 */
    private boolean m34791n0() {
        Iterator<C6950u> it = m34924j().iterator();
        while (it.hasNext()) {
            if (it.next().f33808f == 144) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o0 */
    private boolean m34792o0() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null) {
            return false;
        }
        return c5978bM34245v.m29105a("RGSettingPageComponent", 10004);
    }

    /* JADX INFO: renamed from: p0 */
    private boolean m34793p0() {
        C4330h c4330hM19126a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "isUgcShow");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGUgcComponent").m19123a(10004).m19126a()) == null) {
            return false;
        }
        return c4330hM19126a.m19162a("resultA", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public void m34794q0() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGSettingPageComponent").m19123a(10008).m19126a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public Drawable m34795r(int i10) {
        int[] iArrM39394a = C7474a.m39392c().m39394a();
        Drawable drawableM37806f = (iArrM39394a == null || i10 < 0 || i10 >= iArrM39394a.length) ? null : C7080b.m37806f(iArrM39394a[i10]);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("getNotificationYBarIcon(), iconId=");
            sb2.append(i10);
            sb2.append("， drawable=");
            sb2.append(drawableM37806f);
            sb2.append("drawableIds.length=");
            sb2.append(iArrM39394a == null ? "0" : String.valueOf(iArrM39394a.length));
            enumC7268i.m38122e("RGNotificationController", sb2.toString());
        }
        return drawableM37806f;
    }

    /* JADX INFO: renamed from: r0 */
    private void m34796r0() {
        Iterator<C6935f> it = this.f32364b.iterator();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "onConfigurationChanged iterator common");
        }
        while (it.hasNext()) {
            C6935f next = it.next();
            if (next != null) {
                if (it.hasNext()) {
                    next.m36524c();
                    it.remove();
                } else {
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e("RGNotificationController", "recoveryCommonView NotificationType:" + next);
                    }
                    if (next.m36523b()) {
                        C6895j c6895jM35223a = C6851a.m35113X1().m35223a(next.f33625s, next.f33629w);
                        next.f33607a = c6895jM35223a;
                        if (c6895jM35223a != null) {
                            next.f33608b = String.valueOf(c6895jM35223a.hashCode());
                            int i10 = next.f33609c;
                            if (i10 == 100 || i10 == 200 || i10 == 300 || i10 == 130) {
                                next.f33607a.m35910a(next).m35925k(next.f33609c).m35916c(next.f33611e).m35917d(next.f33612f).m35918e(next.f33613g).m35914b(next.f33617k).m35912a(next.f33618l, true).m35911a(next.f33622p, next.f33623q, next.f33624r).mo35843a(next.f33620n).m35908a(next.f33621o).mo30387S();
                            } else {
                                next.f33607a.m35910a(next).m35916c(next.f33611e).m35917d(next.f33612f).m35918e(next.f33613g).m35923i(next.f33614h).m35926l(next.f33615i).m35929o(next.f33616j).m35924j(next.f33619m).m35914b(next.f33617k).m35912a(next.f33618l, true).m35911a(next.f33622p, next.f33623q, next.f33624r).mo35843a(next.f33620n).m35908a(next.f33621o).mo30387S();
                            }
                        }
                    } else {
                        it.remove();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private String m34797s(int i10) {
        String[] strArrM39552a = C7490c.m39542c().m39552a();
        String str = (strArrM39552a == null || i10 < 0 || i10 >= strArrM39552a.length) ? null : strArrM39552a[i10];
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("getNotificationYBarIcon(), iconId=");
            sb2.append(i10);
            sb2.append("， iconUrl=");
            sb2.append(str);
            sb2.append("iconUrls.length=");
            sb2.append(strArrM39552a == null ? "0" : String.valueOf(strArrM39552a.length));
            enumC7268i.m38122e("RGNotificationController", sb2.toString());
        }
        return str;
    }

    /* JADX INFO: renamed from: s0 */
    private void m34798s0() {
        Iterator<C6221d> it = this.f32366d.iterator();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "onConfigurationChanged iterator Light");
        }
        while (it.hasNext()) {
            C6221d next = it.next();
            if (next != null) {
                if (it.hasNext()) {
                    next.m30379h();
                    it.remove();
                } else {
                    C6222e c6222eM30378g = next.m30378g();
                    if (c6222eM30378g != null) {
                        c6222eM30378g.mo30386K();
                        C6222e c6222eM35221a = C6851a.m35113X1().m35221a(next);
                        c6222eM35221a.m30392g(c6222eM30378g.m30389W());
                        next.m30368a(c6222eM35221a);
                        if (next.m30378g() != null) {
                            next.m30378g().mo30387S();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public void m34800t0() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10004).m19126a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public int m34801u(int i10) {
        if (i10 != 39) {
            return i10 != 49 ? 0 : 12;
        }
        return 9;
    }

    /* JADX INFO: renamed from: u0 */
    private boolean m34802u0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showRouteRecommend");
        }
        if (!C6954y.m36851z().f33846a) {
            return false;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            m34766a(c5978bM34245v);
            c5978bM34245v.m29104a(true);
            c5978bM34245v.m29117h0();
        }
        C6828x.m34987a().m35213Y();
        AbstractC6919t abstractC6919tM36860c = C6954y.m36851z().m36860c();
        if (abstractC6919tM36860c == null) {
            return false;
        }
        abstractC6919tM36860c.mo23955g();
        C7411b.m39083r().m39087a("3.s.d", "", null, null);
        int iM36875l = C6954y.m36851z().m36875l();
        if (C6954y.m36851z().m36866e() != 3 && (iM36875l == 7 || iM36875l == 13)) {
            int iM36873j = C6954y.m36851z().m36873j();
            int i10 = C6954y.m36851z().f33863r;
            int iM36874k = C6954y.m36851z().m36874k();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "setShowRouteChoose, showStatus:1, pushType:" + iM36873j + "sourceType:" + i10 + "routeId:" + iM36874k);
            }
            JNIGuidanceControl.getInstance().setShowRouteChoose(1, iM36873j, i10);
            BNMapController.getInstance().setLabelBreathing(iM36874k, true);
            if (enumC7268i.m38120d()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "回传类型： 1");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    private int m34803v(int i10) {
        if (i10 == 39) {
            return 116;
        }
        if (i10 != 49) {
            return -1;
        }
        return WebSocketProtocol.PAYLOAD_SHORT;
    }

    /* JADX INFO: renamed from: w */
    private Drawable m34804w(int i10) {
        return i10 == 39 ? C7080b.m37806f(C4662R.drawable.nsdk_ic_dest_arrive_reminder) : C7080b.m37806f(C4662R.drawable.nsdk_yellow_banner_gaosuyouxian_yellow);
    }

    /* JADX INFO: renamed from: y */
    private boolean m34806y(int i10) {
        return i10 == 52 || i10 == 5;
    }

    /* JADX INFO: renamed from: A */
    public void m34807A() {
        if (m34780f0().m34932n(131)) {
            m34780f0().m34916f(131);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m34808B() {
        m34916f(106);
        m34916f(111);
    }

    /* JADX INFO: renamed from: C */
    public void m34809C() {
        m34916f(109);
    }

    /* JADX INFO: renamed from: D */
    public void m34810D() {
        if (m34780f0().m34932n(124)) {
            m34780f0().m34916f(124);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m34811E() {
        m34916f(113);
    }

    /* JADX INFO: renamed from: F */
    public void m34812F() {
        if (m34780f0().m34932n(125)) {
            m34780f0().m34916f(125);
        }
    }

    /* JADX INFO: renamed from: G */
    public boolean m34813G() {
        Iterator<C6935f> it = m34909e().iterator();
        while (it.hasNext()) {
            if (it.next().f33629w == 1) {
                return true;
            }
        }
        return m34787j0();
    }

    /* JADX INFO: renamed from: H */
    public void m34814H() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "onConfigurationChanged");
        }
        if (this.f32364b == null || this.f32368f == null || this.f32369g == null) {
            return;
        }
        ArrayList<C6934e> arrayList = this.f32370h;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<C6934e> it = this.f32370h.iterator();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "onConfigurationChanged iterator checkbox");
            }
            while (it.hasNext()) {
                C6934e next = it.next();
                if (next != null) {
                    if (it.hasNext()) {
                        next.m36519m();
                        it.remove();
                    } else {
                        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                        if (enumC7268i2.m38120d()) {
                            enumC7268i2.m38122e("RGNotificationController", "recoveryCheckboxView NotificationType:" + next.m36512f());
                        }
                        C6888i c6888iM36514h = next.m36514h();
                        if (c6888iM36514h != null) {
                            c6888iM36514h.m35840U();
                        }
                    }
                }
            }
            return;
        }
        if (this.f32368f.isEmpty()) {
            if (!this.f32364b.isEmpty()) {
                m34796r0();
                return;
            } else {
                if (this.f32366d.isEmpty()) {
                    return;
                }
                m34798s0();
                return;
            }
        }
        Iterator<C6950u> it2 = this.f32368f.iterator();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "onConfigurationChanged iterator Operable");
        }
        while (it2.hasNext()) {
            C6950u next2 = it2.next();
            if (next2 != null) {
                if (it2.hasNext()) {
                    next2.m36816a();
                    it2.remove();
                } else {
                    next2.f33803a.mo30387S();
                }
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public void mo27959I() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29104a(false);
        }
    }

    /* JADX INFO: renamed from: J */
    public void mo27960J() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29104a(false);
        }
    }

    /* JADX INFO: renamed from: K */
    public void mo27961K() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29104a(false);
        }
    }

    /* JADX INFO: renamed from: L */
    public void m34815L() {
        C6920u c6920u;
        for (C6950u c6950u : this.f32368f) {
            if (c6950u != null && (c6920u = c6950u.f33803a) != null) {
                c6920u.m36270Y();
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public void m34816M() {
        ArrayList<C6934e> arrayList = this.f32370h;
        if (arrayList == null) {
            return;
        }
        for (C6934e c6934e : arrayList) {
            if (c6934e != null && c6934e.m36514h() != null) {
                c6934e.m36514h().mo30387S();
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public void m34817N() {
        C6920u c6920u;
        if (this.f32368f == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "recoveryOperableNotification");
        }
        for (C6950u c6950u : this.f32368f) {
            if (c6950u != null && (c6920u = c6950u.f33803a) != null) {
                c6920u.mo30387S();
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public void m34818O() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showCancelRouteRecommend");
        }
        C6828x.m34987a().m35278e(100).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m35916c(C7080b.m37807g(C4662R.string.nsdk_string_rg_common_notification_cancel_route_recommend)).mo23955g();
    }

    /* JADX INFO: renamed from: P */
    public void m34819P() {
        C6895j c6895jM35921g = C6828x.m34987a().m35278e(WebSocketProtocol.PAYLOAD_SHORT).m35925k(100).m35924j(C4662R.drawable.nsdk_common_notification_beidou_bg).m35921g(3000);
        String strM23102a = C5032a.m23099b().m23102a("bei_dou_guide_tx", (String) null);
        if (TextUtils.isEmpty(strM23102a)) {
            strM23102a = JarUtils.getResources().getString(C4662R.string.bnav_rg_enter_bei_dou_guide);
        }
        c6895jM35921g.m35916c(strM23102a);
        C7376b c7376bM38831a = new C7376b.b().m38830a(C4662R.drawable.bnav_ic_beidou_enter_guide).m38831a();
        String strM23102a2 = C5032a.m23099b().m23102a("bei_dou_guide_icon", (String) null);
        if (TextUtils.isEmpty(strM23102a2)) {
            c6895jM35921g.m35914b(C7080b.m37806f(C4662R.drawable.bnav_ic_beidou_enter_guide));
        } else {
            c6895jM35921g.m35911a(strM23102a2, c7376bM38831a, (InterfaceC7379e) null);
        }
        c6895jM35921g.mo23955g();
        C4355a.m19359a(C4665a.m20958c().m20959a()).m19362a("local_guide_bei_dou");
    }

    /* JADX INFO: renamed from: Q */
    public void m34820Q() {
        C7418c.m39119a().mo39124a(new v(this, getClass().getSimpleName(), null), new C7420e(99, 0), 5000L);
    }

    /* JADX INFO: renamed from: R */
    public void m34821R() {
        C6828x.m34987a().m35278e(101).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_success)).m35916c(C7080b.m37807g(C4662R.string.nsdk_string_rg_common_notification_show_float_window)).mo23955g();
    }

    /* JADX INFO: renamed from: S */
    public void m34822S() {
        C6828x.m34987a().m35278e(102).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_gps)).m35916c(C7080b.m37807g(C4662R.string.nsdk_string_rg_common_notification_gps_weak_maintitle)).mo23955g();
    }

    /* JADX INFO: renamed from: T */
    public void m34823T() {
        String str;
        String string;
        int i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showPickPoint");
        }
        if (!m34780f0().m34878b(106)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showPickPoint allowOperableNotificationShow return false!");
                return;
            }
            return;
        }
        m34808B();
        C4918x c4918xM26062a = C5416b.m26061p().m26062a();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showPickPoint --> poi is " + c4918xM26062a);
        }
        if (c4918xM26062a == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        String strM38212a = C7283p0.m38212a(c4918xM26062a.f23488h, sb2);
        if (TextUtils.isEmpty(c4918xM26062a.f23505y)) {
            StringBuilder sb3 = new StringBuilder("距您");
            sb3.append((Object) sb2);
            sb3.append(strM38212a);
            if (c4918xM26062a.f23501u != null) {
                str = " " + c4918xM26062a.f23501u;
            } else {
                str = "";
            }
            sb3.append(str);
            string = sb3.toString();
        } else {
            string = c4918xM26062a.f23505y;
        }
        if (TextUtils.isEmpty(c4918xM26062a.f23505y)) {
            i10 = C4662R.color.nsdk_rg_operable_notification_subtitle;
        } else {
            i10 = c4918xM26062a.f23504x == 1 ? C4662R.color.nsdk_rg_operable_notification_subtitle_shop_time_yellow : C4662R.color.nsdk_rg_operable_notification_subtitle_shop_time_red;
        }
        C6828x.m34987a().m35285f(106).m36311o(100).m36290e(30000).m36282b((CharSequence) string).m36313p(i10).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_add_via)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_cancle)).m36276a(new h(c4918xM26062a)).m36275a(new g(this)).mo35843a((AbstractC6919t.e) new f()).m36288d(C7080b.m37806f(BNRouteNearbySearchUtils.getPoiViaPointNotificationIcon(C5415a.m26041k().m26050c(), c4918xM26062a.f23499s))).m36289d(c4918xM26062a.f23500t).m36277a(c4918xM26062a.f23485e).mo23955g();
    }

    /* JADX INFO: renamed from: U */
    public void m34824U() {
        String str;
        String string;
        int i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showPickPoint");
        }
        if (!m34780f0().m34878b(106)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showPickPoint allowOperableNotificationShow return false!");
                return;
            }
            return;
        }
        m34808B();
        C4918x c4918xM26062a = C5416b.m26061p().m26062a();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showPickPoint --> poi is " + c4918xM26062a);
        }
        if (c4918xM26062a == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        String strM38212a = C7283p0.m38212a(c4918xM26062a.f23488h, sb2);
        if (TextUtils.isEmpty(c4918xM26062a.f23505y)) {
            StringBuilder sb3 = new StringBuilder("距您");
            sb3.append((Object) sb2);
            sb3.append(strM38212a);
            if (c4918xM26062a.f23501u != null) {
                str = " " + c4918xM26062a.f23501u;
            } else {
                str = "";
            }
            sb3.append(str);
            string = sb3.toString();
        } else {
            string = c4918xM26062a.f23505y;
        }
        if (TextUtils.isEmpty(c4918xM26062a.f23505y)) {
            i10 = C4662R.color.nsdk_rg_operable_notification_subtitle;
        } else {
            i10 = c4918xM26062a.f23504x == 1 ? C4662R.color.nsdk_rg_operable_notification_subtitle_shop_time_yellow : C4662R.color.nsdk_rg_operable_notification_subtitle_shop_time_red;
        }
        C6828x.m34987a().m35285f(106).m36311o(100).m36290e(30000).m36282b((CharSequence) string).m36313p(i10).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_add_via)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_cancle)).m36276a(new k()).mo35843a((AbstractC6919t.e) new i()).m36288d(C7080b.m37806f(BNRouteNearbySearchUtils.getPoiViaPointNotificationIcon(C5415a.m26041k().m26050c(), c4918xM26062a.f23499s))).m36277a(c4918xM26062a.f23485e).m36289d(c4918xM26062a.f23500t).mo23955g();
    }

    /* JADX INFO: renamed from: V */
    public void m34825V() {
        InterfaceC4704l interfaceC4704lM21161k;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showRPPrefer - RGSimpleGuideModel.mIsRPPrefer : " + C6929b0.f33534B + ", getRPPreferTipsText() : " + m34785h0());
        }
        if (C6929b0.f33534B) {
            if (C6929b0.f33537E == 2 && (interfaceC4704lM21161k = C4678c.m21147p().m21161k()) != null) {
                interfaceC4704lM21161k.mo19992d(C5264c.m25060f(C5369b.m25766i().mo21370c()));
            }
            String strM34785h0 = m34785h0();
            if (TextUtils.isEmpty(strM34785h0)) {
                return;
            }
            C6828x.m34987a().m35278e(106).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_success)).m35916c(strM34785h0).mo23955g();
        }
    }

    /* JADX INFO: renamed from: W */
    public void m34826W() {
        if (!m34780f0().m34878b(109)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showRemoveViaNode allowOperableNotificationShow return false!");
                return;
            }
            return;
        }
        GeoPoint geoPointM26080f = C5416b.m26061p().m26080f();
        String strM26082g = C5416b.m26061p().m26082g();
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGNotificationController", "showRemoveViaNode: geoPoint --> " + geoPointM26080f + ", uid = " + strM26082g);
        }
        if (geoPointM26080f == null && TextUtils.isEmpty(strM26082g)) {
            if (enumC7268i2.m38120d()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "不存在该途经点");
                enumC7268i2.m38122e("RGNotificationController", "showRemoveViaNode: Error --> geoPoint is null");
            }
            C5416b.m26061p().m26081f(false);
            return;
        }
        EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
        C5119a c5119aM23662a = enumC5120b.m23662a(geoPointM26080f, strM26082g);
        if (c5119aM23662a == null) {
            if (enumC7268i2.m38120d()) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "不存在该途经点");
                enumC7268i2.m38122e("RGNotificationController", "showRemoveViaNode: Error --> Via Node Does Not Exist");
            }
            C5416b.m26061p().m26081f(false);
            return;
        }
        if (enumC7268i2.m38120d()) {
            C5119a c5119aM23664a = enumC5120b.m23664a(c5119aM23662a.mName, c5119aM23662a.mGeoPoint);
            Context contextM20959a = C4665a.m20958c().m20959a();
            if (c5119aM23664a != null) {
                TipTool.onCreateToastDialog(contextM20959a, "搜索一级类别是：" + c5119aM23664a.m23646b() + ", 二级类别是：" + c5119aM23664a.m23644a());
            } else {
                TipTool.onCreateToastDialog(contextM20959a, "获取到途经点为空，node.mName = " + c5119aM23662a.mName + ", node.mGeoPoint = " + c5119aM23662a.mGeoPoint);
            }
        }
        if (m34780f0().m34878b(109)) {
            m34941u();
            C6828x.m34987a().m35285f(109).m36311o(100).m36290e(-1).m36277a(C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_remove_via)).m36282b((CharSequence) c5119aM23662a.getName()).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_remove_via_confirm)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_cancle)).m36276a(new t(this, geoPointM26080f, c5119aM23662a)).mo35843a((AbstractC6919t.e) new s()).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_via_point_delect)).mo23955g();
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGNotificationController", "showRemoveViaNode allowOperableNotificationShow false");
        }
    }

    /* JADX INFO: renamed from: X */
    public void m34827X() {
        if (!m34780f0().m34878b(124)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showRoadCondNotRefreshWarningNotification return !");
                return;
            }
            return;
        }
        if (C6813d.m34556K().m34634m()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "isIndoorParkState return !");
                return;
            }
            return;
        }
        if (!m34790m0()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNotificationController", "showRoadCondNotRefreshWarningNotification,not online mode, return !");
                return;
            }
            return;
        }
        m34941u();
        C7411b.m39083r().m39087a("3.6.2.1", "1", null, null);
        if (BNSettingManager.isShowRemindDialog()) {
            C6828x.m34987a().m35278e(129).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m35925k(100).m35916c(JarUtils.getResources().getString(C4662R.string.nsdk_road_cond_refresh_warning)).m35921g(10000).mo23955g();
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m34828Y() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showRouteAroundElement");
        }
        if (!m34780f0().m34878b(113)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showRouteAroundElement allowOperableNotificationShow return false!");
                return;
            }
            return;
        }
        m34811E();
        C4913s c4913sM26083h = C5416b.m26061p().m26083h();
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("showRouteAroundElement --> poi is ");
            sb2.append(c4913sM26083h == null ? "null" : c4913sM26083h.toString());
            enumC7268i.m38122e("RGNotificationController", sb2.toString());
        }
        if (c4913sM26083h == null) {
            return;
        }
        C6828x.m34987a().m35285f(113).m36311o(100).m36290e(30000).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_add_via)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_cancle)).m36276a(new e(this, c4913sM26083h)).mo35843a((AbstractC6919t.e) new d()).m36288d(C7080b.m37806f(BNRouteNearbySearchUtils.getRouteAroundIconByStyleId(c4913sM26083h.f23445c))).m36277a(c4913sM26083h.f23443a).mo23955g();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m34829Z() {
        if (!m34779f(false)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showRouteRecommendAsr false return");
            }
            return false;
        }
        String strM36877n = C6954y.m36851z().m36877n();
        if (TextUtils.isEmpty(strM36877n)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "showRouteRecommendAsr voiceTips is null");
            }
            return false;
        }
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if ((2 == voiceMode || 3 == voiceMode) && !C6954y.m36851z().m36886w()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNotificationController", "showRouteRecommendAsr isPlayVoice false");
            }
            return false;
        }
        TTSPlayerControl.stopVoiceTTSOutput();
        if (!C6954y.m36851z().m36886w()) {
            TTSPlayerControl.playFastRouteVoice();
        }
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (C4355a.m19359a(contextM20959a).m19367e("fast_route")) {
            C4355a.m19359a(contextM20959a).m19362a("fast_route");
            C6954y.m36851z().f33846a = true;
            C6741d.m33915k().m33919a(strM36877n, C6954y.m36851z().f33863r);
        } else {
            int iM36870g = C6954y.m36851z().m36870g();
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGNotificationController", "CarLimitVoice-, showRouteRecommendAsr(), voiceTips=" + strM36877n + ", voiceTipType=" + iM36870g);
            }
            TTSPlayerControl.playXDTTSText(new C4621c.a(strM36877n).m20727a(true).m20725a("1319", strM36877n).m20734e(iM36870g == 1 ? TTSPlayerControl.CAR_LIMIT_VOICE_TAG : null).m20728a());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:99:0x014c  */
    /* JADX WARN: Instruction removed from duplicated block: B:99:0x014c, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public boolean m34866a(int i10, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        EnumC7268i enumC7268i;
        if (z10) {
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "ugc panel enlargeMapTogether allowCheckboxNotificationShow ok");
            }
            return true;
        }
        if (C5232a.f25532j == 2) {
            return false;
        }
        if (C6784b.m34169g0().m34174D()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNotificationController", "allowCheckboxNotificationShow: --> isBackgroundNavi");
            }
            return false;
        }
        if (C6784b.m34169g0().m34245v().m29109b0()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGNotificationController", "allowCheckboxNotificationShow: --> hud is showing");
            }
            return false;
        }
        if (RouteGuideFSM.getInstance().isTopState(RGFSMTable.FsmState.HUD) || RouteGuideFSM.getInstance().isTopState(RGFSMTable.FsmState.HUDMirror)) {
            return false;
        }
        boolean zM35181M0 = C6828x.m34987a().m35181M0();
        boolean zM35351t0 = C6828x.m34987a().m35351t0();
        boolean zM35354u0 = C6828x.m34987a().m35354u0();
        boolean zM36568l = C6938i.m36542u().m36568l();
        boolean zM31544a = C6466d.m31544a();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        boolean z14 = c5978bM34245v != null && c5978bM34245v.m29109b0();
        boolean z15 = c5978bM34245v != null && c5978bM34245v.mo28629Y();
        boolean z16 = c5978bM34245v != null && c5978bM34245v.m29113d0();
        boolean z17 = c5978bM34245v != null && c5978bM34245v.m29112c0();
        boolean z18 = c5978bM34245v != null && c5978bM34245v.m29102X();
        boolean z19 = c5978bM34245v != null && c5978bM34245v.m29114e0();
        if (c5978bM34245v != null) {
            z11 = false;
            if (c5978bM34245v.m29105a("RGNearbySearchComponent", 10003)) {
                z12 = true;
            }
            if (c5978bM34245v == null && c5978bM34245v.m29103Z()) {
                z13 = true;
            } else {
                z13 = z11;
            }
            if (i10 != 108 && !z14 && !zM35354u0 && !z19 && !z18) {
                EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
                if (enumC7268i5.m38120d()) {
                    enumC7268i5.m38122e("RGNotificationController", "allowCheckboxNotificationShow return true type = " + i10);
                }
                return true;
            }
            if (z19 && !z18 && !z12 && !zM35181M0 && !zM35351t0 && !zM35354u0 && !zM36568l && !z14 && !zM31544a && !z15 && !z16 && !z17 && !z13) {
                return mo27962b(i10, z10);
            }
            enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                return z11;
            }
            enumC7268i.m38122e("RGNotificationController", "allowCheckboxNotificationShow return false !, isSafetyVisible = " + z19 + ", isBlueToothUSBGuideVisible = " + z18 + ", isRouteSearchVisible = " + z12 + ", isUGCPanelVisible = " + zM35181M0 + ", isCommomViewShow = " + zM35351t0 + ", isEnlargeOrColladaShow = " + zM35354u0 + ", isHUDStatus = " + z14 + ", isUgcUserOperating = " + zM31544a + ", isAnyEnlargeRoadMapShowing = " + zM36568l + ", isShowChargeList = " + z15 + ", isShowDestRecParkPointView = " + z13);
            return z11;
        }
        z11 = false;
        z12 = z11;
        if (c5978bM34245v == null) {
            z13 = z11;
        } else {
            z13 = z11;
        }
        if (i10 != 108) {
        }
        if (z19) {
        }
        enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            return z11;
        }
        enumC7268i.m38122e("RGNotificationController", "allowCheckboxNotificationShow return false !, isSafetyVisible = " + z19 + ", isBlueToothUSBGuideVisible = " + z18 + ", isRouteSearchVisible = " + z12 + ", isUGCPanelVisible = " + zM35181M0 + ", isCommomViewShow = " + zM35351t0 + ", isEnlargeOrColladaShow = " + zM35354u0 + ", isHUDStatus = " + z14 + ", isUgcUserOperating = " + zM31544a + ", isAnyEnlargeRoadMapShowing = " + zM36568l + ", isShowChargeList = " + z15 + ", isShowDestRecParkPointView = " + z13);
        return z11;
    }

    /* JADX INFO: renamed from: a0 */
    public void m34867a0() {
        if (!m34780f0().m34878b(125)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showSessionRecoveryNotification return false!");
                return;
            }
            return;
        }
        if (this.f32372j) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "showSessionRecoveryNotification isShowSessionRecovery true!");
            }
            C7411b.m39083r().m39087a("3.6.2.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            return;
        }
        m34941u();
        C7411b.m39083r().m39087a("3.6.2.2", "1", null, null);
        C6828x.m34987a().m35285f(125).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m36311o(100).m36277a(JarUtils.getResources().getString(C4662R.string.nsdk_road_cond_can_refresh_warning)).m36303k(2).m36287c(JarUtils.getResources().getString(C4662R.string.nsdk_road_cond_can_refresh_confirm)).m36283b(JarUtils.getResources().getString(C4662R.string.nsdk_road_cond_can_refresh_cancel)).m36290e(10000).m36276a(new e0(this)).mo23955g();
        this.f32372j = true;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x015b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0193  */
    /* JADX WARN: Code duplicated, block: B:152:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:95:0x0136  */
    /* JADX WARN: Instruction removed from duplicated block: B:131:0x0193, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:152:0x01cf, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public boolean m34878b(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        EnumC7268i enumC7268i;
        EnumC7268i enumC7268i2;
        boolean z14 = true;
        boolean z15 = false;
        if (i10 == 145) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNotificationController", "allowOperableNotificationShow poi状态");
            }
            if (!m34791n0()) {
                return true;
            }
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNotificationController", "allowOperableNotificationShow syncCarSystemShowing false");
            }
            return false;
        }
        if (i10 != 144 && m34788k0()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGNotificationController", "allowOperableNotificationShow EndPoiStatusOperationShowing false");
            }
            return false;
        }
        if (i10 == 112) {
            EnumC7268i enumC7268i5 = EnumC7268i.UGC;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("RGNotificationController", "force allowOperableNotificationShow ok");
            }
            return true;
        }
        if (i10 != 114 && i10 != 116 && m34789l0()) {
            if (i10 != 119) {
                EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
                if (enumC7268i6.m38120d()) {
                    enumC7268i6.m38122e("RGNotificationController", "allowOperableNotificationShow isNotificationYBarShowing ,return false");
                }
                return false;
            }
            if (m34787j0()) {
                EnumC7268i enumC7268i7 = EnumC7268i.PRO_NAV;
                if (enumC7268i7.m38120d()) {
                    enumC7268i7.m38122e("RGNotificationController", "allowOperableNotificationShow AvoidPoorDestShowing false");
                }
                return false;
            }
            EnumC7268i enumC7268i8 = EnumC7268i.PRO_NAV;
            if (enumC7268i8.m38120d()) {
                enumC7268i8.m38122e("RGNotificationController", "allowOperableNotificationShow ,TYPE_BROADCAST_DIY_GUIDE 可能将显示");
            }
        }
        boolean zM35181M0 = C6828x.m34987a().m35181M0();
        boolean zM35351t0 = C6828x.m34987a().m35351t0();
        boolean zM36568l = C6938i.m36542u().m36568l();
        boolean zM31544a = C6466d.m31544a();
        boolean zM34929m = m34780f0().m34929m();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        boolean z16 = c5978bM34245v != null && c5978bM34245v.m29109b0();
        boolean z17 = c5978bM34245v != null && c5978bM34245v.m29101W();
        boolean z18 = c5978bM34245v != null && c5978bM34245v.mo28629Y();
        boolean z19 = c5978bM34245v != null && c5978bM34245v.m29113d0();
        boolean z20 = c5978bM34245v != null && c5978bM34245v.m29112c0();
        if (c5978bM34245v == null || !c5978bM34245v.m29102X()) {
            z14 = false;
        }
        if (c5978bM34245v != null && c5978bM34245v.m29114e0()) {
            z15 = true;
        }
        if (c5978bM34245v != null) {
            z10 = zM36568l;
            if (c5978bM34245v.m29105a("RGNearbySearchComponent", 10003)) {
                z11 = z14;
            }
            if (c5978bM34245v == null && c5978bM34245v.m29103Z()) {
                z12 = z14;
            } else {
                z12 = z15;
            }
            if (C6741d.m33915k().m33928d() || !(i10 == 106 || i10 == 113 || i10 == 132 || i10 == 134 || i10 == 111 || i10 == 114)) {
                z19 = z19;
                z13 = z10;
            } else {
                EnumC7268i enumC7268i9 = EnumC7268i.PRO_NAV;
                if (enumC7268i9.m38120d()) {
                    enumC7268i9.m38122e("RGNotificationController", "沿途检索，更改终点，instant刷新这三种状态不管是不是语音态都能弹出来");
                }
                z13 = false;
            }
            if ((i10 != 107 || i10 == 108 || i10 == 102) && !z16 && !z15 && !z14 && !z13 && !z17) {
                enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNotificationController", "allowOperableNotificationShow return true type = " + i10);
                }
                return z14;
            }
            if (z15 && !z14 && !z11 && !zM35181M0 && !zM35351t0 && !z13 && !z16 && !zM31544a && !zM34929m && !z17 && !z18 && !z19 && !z20 && !z12) {
                return mo27964j(i10);
            }
            enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "allowOperableNotificationShow return false !, isSafetyVisible = " + z15 + ", isBlueToothUSBGuideVisible = " + z14 + ", isRouteSearchVisible = " + z11 + ", isUGCPanelVisible = " + zM35181M0 + ", isCommomViewShow = " + zM35351t0 + ", isHUDStatus = " + z16 + ", isUgcUserOperating = " + zM31544a + ", isAnyEnlargeRoadMapShowing = " + z13 + ", hasCheckboxNotification = " + zM34929m + ", isHighwaySubscribeViewShowing = " + z17 + ", isShowChargeList = " + z18 + ", isShowDestRecParkPointView = " + z12);
            }
            return z15;
        }
        z10 = zM36568l;
        z11 = z15;
        if (c5978bM34245v == null) {
            z12 = z15;
        } else {
            z12 = z15;
        }
        if (C6741d.m33915k().m33928d()) {
            z19 = z19;
            z13 = z10;
        } else {
            z19 = z19;
            z13 = z10;
        }
        if (i10 != 107) {
            enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "allowOperableNotificationShow return true type = " + i10);
            }
            return z14;
        }
        enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "allowOperableNotificationShow return true type = " + i10);
        }
        return z14;
        if (z15) {
        }
        enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGNotificationController", "allowOperableNotificationShow return false !, isSafetyVisible = " + z15 + ", isBlueToothUSBGuideVisible = " + z14 + ", isRouteSearchVisible = " + z11 + ", isUGCPanelVisible = " + zM35181M0 + ", isCommomViewShow = " + zM35351t0 + ", isHUDStatus = " + z16 + ", isUgcUserOperating = " + zM31544a + ", isAnyEnlargeRoadMapShowing = " + z13 + ", hasCheckboxNotification = " + zM34929m + ", isHighwaySubscribeViewShowing = " + z17 + ", isShowChargeList = " + z18 + ", isShowDestRecParkPointView = " + z12);
        }
        return z15;
    }

    /* JADX INFO: renamed from: b0 */
    public void m34884b0() {
        C6828x.m34987a().m35278e(107).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m35916c(C7080b.m37807g(C4662R.string.nsdk_string_rg_rp_build_fail)).mo23955g();
    }

    /* JADX INFO: renamed from: c */
    public void m34894c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showJamReport: --> " + C6944o.m36715e().f33733a);
        }
        if (C6466d.m31544a()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showJamReport: --> UgcExternalImpl.isUserOperating true ");
                return;
            }
            return;
        }
        C6944o.m36715e().f33733a = true;
        if (C6944o.m36715e().f33733a && C4820j.m21710e()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("caoyujieTodo", m34780f0().f32370h.size() + ", view = " + m34780f0().f32369g.size());
            }
            if (C6944o.m36715e().m36724d()) {
                C6828x.m34987a().m35213Y();
                C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
                if (c5978bM34245v != null) {
                    m34766a(c5978bM34245v);
                    c5978bM34245v.m29117h0();
                }
                mo27959I();
                C6944o.m36715e().m36719a(true);
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m34898c0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showUgcOfficialEvent");
        }
        if (C6929b0.f33535C) {
            String roadEventText = JNIGuidanceControl.getInstance().getRoadEventText();
            if (!TextUtils.isEmpty(roadEventText)) {
                C6828x.m34987a().m35278e(109).m35925k(100).m35921g(10000).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_ugc_official_event)).m35916c(roadEventText).mo35843a((AbstractC6919t.e) new h0(this)).mo23955g();
            } else if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "title is null or empty");
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m34907d(boolean z10) {
        String strM36877n;
        if (!m34779f(z10)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showRouteRecommend false return");
            }
            return false;
        }
        if (!BNSettingManager.isMultiRouteEnable()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "sdk单路线 不展示更快路线");
            }
            return false;
        }
        C6954y.m36851z().f33846a = true;
        if (!m34780f0().m34802u0()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNotificationController", "showRouteRecommend show notification fail");
            }
            C6954y.m36851z().f33846a = false;
            return false;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGNotificationController", "showRouteRecommend: mVoiceBroadType --> " + C6954y.m36851z().m36876m());
        }
        if (C6954y.m36851z().m36876m() == 1 && (strM36877n = C6954y.m36851z().m36877n()) != null) {
            TTSPlayerControl.stopVoiceTTSOutput();
            if (!C6954y.m36851z().m36886w()) {
                TTSPlayerControl.playFastRouteVoice();
            }
            if (!C6954y.m36851z().f33846a) {
                return false;
            }
            int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
            boolean z11 = !(2 == voiceMode || 3 == voiceMode) || C6954y.m36851z().m36886w();
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGNotificationController", "showRouteRecommend --> isUseTTSPlay = " + C6954y.m36851z().f33847b);
            }
            if (z11) {
                Context contextM20959a = C4665a.m20958c().m20959a();
                if (C6954y.m36851z().m36879p() || (C4355a.m19359a(contextM20959a).m19367e("fast_route") && !C6954y.m36851z().f33847b)) {
                    C4355a.m19359a(contextM20959a).m19362a("fast_route");
                    C6741d.m33915k().m33919a(strM36877n, C6954y.m36851z().f33863r);
                } else {
                    int iM36870g = C6954y.m36851z().m36870g();
                    C6954y.m36851z().f33847b = false;
                    if (enumC7268i4.m38120d()) {
                        enumC7268i4.m38122e("RGNotificationController", "CarLimitVoice-, showRouteRecommend(), voiceTips=" + strM36877n + ", voiceTipType=" + iM36870g);
                    }
                    TTSPlayerControl.playXDTTSText(new C4621c.a(strM36877n).m20727a(true).m20725a("1319", strM36877n).m20734e(iM36870g == 1 ? TTSPlayerControl.CAR_LIMIT_VOICE_TAG : null).m20728a());
                }
            }
        }
        if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getTopState())) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        }
        if (C6954y.m36851z().m36875l() == 7 || C6954y.m36851z().m36875l() == 13) {
            if (!((C6954y.m36851z().f33863r == 11 || C6954y.m36851z().f33863r == 12) ? BNMapController.getInstance().setMapFuncInfoFastRoute(true, C6954y.m36851z().m36874k(), C6954y.m36851z().f33851f, C6954y.m36851z().f33852g) : false)) {
                C6784b.m34169g0().m34244u().m37274c(false);
            }
            BNMapController.getInstance().setHighLightAvoidTrafficRoute(C6954y.m36851z().m36874k());
        } else if (C6954y.m36851z().m36875l() == 3) {
            C6784b.m34169g0().m34244u().m37274c(false);
        }
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGNotificationController", "showRouteRecommend subType: " + C6954y.m36851z().m36875l());
        }
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    public void m34908d0() {
        ArrayList<C6935f> arrayList = this.f32364b;
        if (arrayList == null || this.f32363a == null || this.f32368f == null || this.f32367e == null) {
            return;
        }
        if (!arrayList.isEmpty()) {
            Iterator<C6935f> it = this.f32364b.iterator();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "uninit iterator common");
            }
            while (it.hasNext()) {
                C6935f next = it.next();
                if (next != null) {
                    next.m36524c();
                }
                it.remove();
            }
        }
        if (!this.f32366d.isEmpty()) {
            Iterator<C6221d> it2 = this.f32366d.iterator();
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "uninit iterator light");
            }
            while (it2.hasNext()) {
                C6221d next2 = it2.next();
                if (next2 != null) {
                    next2.m30379h();
                }
                it2.remove();
            }
        }
        if (this.f32368f.isEmpty()) {
            return;
        }
        Iterator<C6950u> it3 = this.f32368f.iterator();
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGNotificationController", "uninit iterator Operable");
        }
        while (it3.hasNext()) {
            C6950u next3 = it3.next();
            if (next3 != null) {
                next3.m36816a();
            }
            it3.remove();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m34911e(int i10, boolean z10) {
        String str;
        String strM37807g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showAroundNeCsPoint --> type = " + i10 + ", isAutoHide = " + z10);
        }
        if (!m34780f0().m34878b(132)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showAroundNeCsPoint allowOperableNotificationShow return false!");
                return;
            }
            return;
        }
        m34944x();
        if (RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState()) || C5415a.m26041k().m26058h()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showAroundNeCsPoint --> is in nearby search mode, return!");
                return;
            }
            return;
        }
        C4878b c4878bM26074c = C5416b.m26061p().m26074c();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showAroundNeCsPoint --> neCsPoi is " + c4878bM26074c);
        }
        if (c4878bM26074c == null) {
            return;
        }
        m34941u();
        String strM22098l = c4878bM26074c.m22098l();
        String strM38211a = C7283p0.m38211a(c4878bM26074c.m22088e().m22114a(), C7283p0.a.ZH);
        String strM38213a = C7283p0.m38213a(c4878bM26074c.m22088e().m22133i());
        int i11 = z10 ? 30000 : -1;
        if (i10 == 4) {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_change_dest);
            str = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        } else if (i10 == 1) {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_add_via);
            str = "0";
        } else {
            str = "1";
            strM37807g = i10 == 2 ? C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_change_dest) : C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_add_via);
        }
        String[] strArrSplit = c4878bM26074c.m22088e().m22125e().split("\\|");
        ArrayList arrayList = new ArrayList();
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20017m()) {
            for (String str2 : strArrSplit) {
                if (!TextUtils.isEmpty(str2)) {
                    C6920u.k kVar = new C6920u.k();
                    kVar.f33415a = str2;
                    arrayList.add(kVar);
                }
            }
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(C7080b.m37778a(C4662R.color.nsdk_rg_operable_notification_ne_cs_confirm_background, true));
        gradientDrawable.setCornerRadius(ScreenUtil.getInstance().dip2px(30));
        C6828x.m34987a().m35285f(132).m36290e(i11).m36287c(strM37807g).m36285c(gradientDrawable).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_cancle)).m36281b(C7080b.m37802c(C4662R.drawable.nsdk_note_cancel_bt_bg_selector, true)).m36307m(C4662R.color.nsdk_rg_operable_notification_background).m36301j(C4662R.color.nsdk_rg_operable_notification_maintitle).m36313p(C4662R.color.nsdk_rg_operable_notification_subtitle).m36317r(C7080b.m37804d(C4662R.dimen.navi_dimens_14dp)).m36299i(C4662R.color.nsdk_note_confirm_bt_txt_selector).m36295g(C4662R.color.nsdk_note_cancel_bt_txt_selector).m36276a(new m(this, c4878bM26074c, i10, str)).mo35843a((AbstractC6919t.e) new l(this, c4878bM26074c)).m36278a(C6932d.m36467f().m36470a(c4878bM26074c.m22088e().m22135j()), new C7376b.b().m38832b(C4662R.drawable.nsdk_notification_charge_station_icon).m38830a(C4662R.drawable.nsdk_notification_charge_station_icon).m38831a(), (InterfaceC7379e) null).m36277a(strM22098l).m36282b((CharSequence) strM38211a).m36286c((CharSequence) strM38213a).m36279a(arrayList).mo23955g();
    }

    /* JADX INFO: renamed from: e0 */
    public void m34914e0() {
    }

    /* JADX INFO: renamed from: f */
    public void m34917f(int i10, boolean z10) {
        C4889e c4889e;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showDestRecParkPoint");
        }
        if (!m34780f0().m34878b(147)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showDestRecParkPoint allowOperableNotificationShow return false!");
                return;
            }
            return;
        }
        m34946z();
        C4893i c4893iM26076d = C5416b.m26061p().m26076d();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showDestRecParkPoint --> poi is " + c4893iM26076d);
        }
        if (c4893iM26076d == null) {
            return;
        }
        ArrayList<C4889e> arrayListM22317c = c4893iM26076d.m22317c();
        String str = (arrayListM22317c == null || arrayListM22317c.isEmpty() || (c4889e = arrayListM22317c.get(0)) == null) ? null : c4889e.f23245b;
        C6828x.m34987a().m35285f(147).m36311o(100).m36290e(-1).m36277a("导航去" + c4893iM26076d.m22325k()).m36282b((CharSequence) str).m36313p(C4662R.color.nsdk_rg_operable_notification_subtitle).m36287c("停这里").m36283b("查看更多").m36276a(new r(this, c4893iM26076d)).m36272a(new q(this)).mo35843a((AbstractC6919t.e) new p(this)).mo23955g();
    }

    /* JADX INFO: renamed from: g */
    public boolean m34920g(int i10, boolean z10) {
        int i11;
        int i12;
        Bundle bundleM34783g0 = m34783g0();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showLocalRoute(), isStartNav=" + i10 + ", isFromCommute=" + z10 + ", infos=" + bundleM34783g0);
        }
        if (bundleM34783g0 == null || bundleM34783g0.isEmpty()) {
            return false;
        }
        int i13 = bundleM34783g0.getInt("type", -1);
        int i14 = bundleM34783g0.getInt("iconId", -1);
        int i15 = bundleM34783g0.getInt("backColorId", -1);
        String string = bundleM34783g0.getString("info", "");
        if (i13 != 1) {
            if (i13 != 0) {
                return false;
            }
            if ((i10 != 1 && i10 != 3) || C6784b.m34169g0().m34243t() == 7 || !C4820j.m21710e() || C6784b.m34169g0().m34175E() || !mo27965o(i10)) {
                return false;
            }
            m34835a(103, 3, string, (String) null, i15, i14);
            return true;
        }
        if (z10) {
            string = "<font color=\"#ffffff\">" + string.replaceAll("</?[^>]+>", "") + "</font>";
            i11 = 2;
            i12 = 2;
        } else {
            i11 = i15;
            i12 = i14;
        }
        m34835a(103, 4, string, (String) null, i11, i12);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public void m34922h(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideRepeatedLightView type:" + i10);
        }
        if (this.f32366d.isEmpty()) {
            return;
        }
        for (C6221d c6221d : new ArrayList(this.f32366d)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "hideRepeatedCommonView item:" + c6221d);
            }
            if (c6221d != null && c6221d.m30377f() == i10 && c6221d.m30378g() != null) {
                c6221d.m30378g().mo30391a(1, (Bundle) null);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean mo27963i(int i10) {
        boolean zEquals = RouteGuideParams.NavState.NAV_STATE_OPERATE.equals(C6936g.m36525g().m36531b());
        boolean zM34792o0 = m34792o0();
        if (i10 == 112) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "allowCommonNotificationShow isNavOperate type = " + i10);
            }
            zEquals = false;
        }
        if (!zEquals && !zM34792o0) {
            return true;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGNotificationController", "allowCommonNotificationShow return false !, isNavOperate = " + zEquals + ", isToolboxOpened = " + zM34792o0);
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo27964j(int i10) {
        boolean zIsBrowseState = RouteGuideFSM.getInstance().isBrowseState();
        boolean zM34792o0 = m34792o0();
        if (C6741d.m33915k().m33928d() && (i10 == 106 || i10 == 113 || i10 == 132 || i10 == 134 || i10 == 111 || i10 == 114)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "沿途检索，更改终点，instant刷新这三种状态不管是不是语音态都能弹出来");
            }
            zIsBrowseState = false;
        }
        if (i10 == 106 || i10 == 113 || i10 == 132 || i10 == 134 || i10 == 109 || i10 == 111 || i10 == 103 || i10 == 114) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "allowOperableNotificationShow 修改isNavOperate值 type = " + i10);
            }
            zIsBrowseState = false;
        }
        if (i10 == 100 || i10 == 105 || i10 == 104 || i10 == 127 || i10 == 101) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNotificationController", "allowOperableNotificationShow 修改isNavOperate值 type = " + i10);
            }
            zM34792o0 = false;
        }
        if (!zIsBrowseState && !zM34792o0) {
            return true;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGNotificationController", "allowOperableNotificationShow return false !, isNavOperate = " + zIsBrowseState + ", isToolboxOpened = " + zM34792o0);
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m34926k(int i10) {
        C6895j c6895j;
        ArrayList<C6935f> arrayList = this.f32364b;
        boolean zMo23778f = false;
        if (arrayList == null) {
            return false;
        }
        for (C6935f c6935f : arrayList) {
            if (c6935f != null && c6935f.f33625s == i10 && (c6895j = c6935f.f33607a) != null) {
                zMo23778f = c6895j.mo23778f();
                break;
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "isCommonViewShowing type:" + i10 + ", isShowing:" + zMo23778f);
        }
        return zMo23778f;
    }

    /* JADX INFO: renamed from: l */
    public boolean m34928l(int i10) {
        ArrayList<C6934e> arrayList = this.f32370h;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < this.f32370h.size(); i11++) {
                C6934e c6934e = this.f32370h.get(i11);
                if (c6934e != null && c6934e.m36512f() == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m34930m(int i10) {
        ArrayList<C6950u> arrayList = this.f32368f;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < this.f32368f.size(); i11++) {
                C6950u c6950u = this.f32368f.get(i11);
                if (c6950u != null && c6950u.f33808f == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean m34932n(int i10) {
        C6920u c6920u;
        boolean zMo23778f = false;
        if (this.f32368f == null) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "isOperableViewShowing start type:" + i10);
        }
        for (C6950u c6950u : this.f32368f) {
            if (c6950u != null && c6950u.f33808f == i10 && (c6920u = c6950u.f33803a) != null) {
                zMo23778f = c6920u.mo23778f();
                break;
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGNotificationController", "isOperableViewShowing end type:" + i10 + ", isShowing:" + zMo23778f);
        }
        return zMo23778f;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo27965o(int i10) {
        int iM24974f;
        int iM24975g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "isShowOpenPlateLimitYB: " + i10);
        }
        C5252h c5252hM34240q = C6784b.m34169g0().m34240q();
        if (c5252hM34240q != null) {
            iM24974f = c5252hM34240q.m24974f();
            iM24975g = c5252hM34240q.m24975g();
        } else {
            iM24974f = 0;
            iM24975g = 1;
        }
        String strM37682a = C7054f.f34366a.m37682a(iM24975g, iM24974f);
        if (iM24975g == 2) {
            return TextUtils.isEmpty(strM37682a);
        }
        if (iM24975g != 3 && iM24974f != 1) {
            return true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(strM37682a);
        return !zIsEmpty;
    }

    /* JADX INFO: renamed from: p */
    public boolean m34935p(int i10) {
        return m34920g(i10, false);
    }

    /* JADX INFO: renamed from: q */
    public void m34937q(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showWaitRPResult");
        }
        if (!m34780f0().m34878b(101)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showWaitRPResult allowOperableNotificationShow return false!");
            }
        } else if (C6784b.m34169g0().m34226e() != null) {
            C6828x.m34987a().m35285f(101).m36311o(100).m36290e(-1).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m36277a(C7080b.m37807g(C4662R.string.f22279xeeac2bf2)).m36282b((CharSequence) C7080b.m37807g(C4662R.string.f22281x6efa8ff9)).m36287c(C7080b.m37807g(C4662R.string.f22278x60c47b20)).m36283b(C7080b.m37807g(C4662R.string.f22277x65728e1a)).m36276a(new i0(this)).mo23955g();
        } else if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("RGNotificationController", "showWaitRPResult: context == null");
            C16412h0.m82600a("showWaitRPResult: context == null");
        }
    }

    /* JADX INFO: renamed from: t */
    public void m34940t() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "[hideAllLightView] mLightModelList = " + this.f32366d);
        }
        for (C6221d c6221d : this.f32366d) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "[hideAllLightView] model =  " + c6221d);
            }
            if (c6221d == null || c6221d.m30378g() == null || c6221d.m30378g().f33326l == null) {
                m34890c(c6221d);
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGNotificationController", "[hideAllLightView] continue");
                }
            } else {
                c6221d.m30378g().mo30391a(2, (Bundle) null);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m34944x() {
        m34916f(132);
    }

    /* JADX INFO: renamed from: z */
    public void m34946z() {
        m34916f(147);
    }

    /* JADX INFO: renamed from: x */
    private void m34805x(int i10) {
        m34773d(i10, (Bundle) null);
    }

    /* JADX INFO: renamed from: p */
    public void m34934p() {
        m34838a((Bundle) null);
    }

    /* JADX INFO: renamed from: y */
    public void m34945y() {
        m34916f(134);
    }

    /* JADX INFO: renamed from: u */
    public void m34941u() {
        m34856a(true);
    }

    /* JADX INFO: renamed from: v */
    public void m34942v() {
        m34859a(true, (Bundle) null, (j0<C6950u>) new j(this));
    }

    /* JADX INFO: renamed from: w */
    public void m34943w() {
        m34841a((j0<C6950u>) new u(this), true, (Bundle) null);
    }

    /* JADX INFO: renamed from: m */
    public boolean m34929m() {
        ArrayList<C6934e> arrayList = this.f32370h;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public void m34927l() {
        this.f32372j = false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$z */
    public class z implements InterfaceC7379e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32408a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6895j f32409b;

        public z(int i10, C6895j c6895j) {
            this.f32408a = i10;
            this.f32409b = c6895j;
        }

        @Override // com.baidu.navisdk.util.navimageloader.InterfaceC7379e
        /* JADX INFO: renamed from: a */
        public void mo34949a(String str, View view, Bitmap bitmap, int i10) {
            Drawable drawableM34795r = C6823s.this.m34795r(this.f32408a);
            if (TextUtils.isEmpty(str) && drawableM34795r != null) {
                this.f32409b.m35914b(drawableM34795r);
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "onLoadingComplete(), imageUri=" + str + ", from=" + i10 + ", drawableIcon=" + drawableM34795r);
            }
        }

        @Override // com.baidu.navisdk.util.navimageloader.InterfaceC7379e
        /* JADX INFO: renamed from: a */
        public void mo34948a(String str, View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "onLoadingStarted(), imageUri=" + str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$b0 */
    public class b0 implements InterfaceC7379e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C7494c f32376a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6895j f32377b;

        public b0(C7494c c7494c, C6895j c6895j) {
            this.f32376a = c7494c;
            this.f32377b = c6895j;
        }

        @Override // com.baidu.navisdk.util.navimageloader.InterfaceC7379e
        /* JADX INFO: renamed from: a */
        public void mo34949a(String str, View view, Bitmap bitmap, int i10) {
            Drawable drawableM34795r = C6823s.this.m34795r(this.f32376a.m39646g());
            if (TextUtils.isEmpty(str) && drawableM34795r != null) {
                this.f32377b.m35914b(drawableM34795r);
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "onLoadingComplete(), imageUri=" + str + ", from=" + i10 + ", drawableIcon=" + drawableM34795r);
            }
        }

        @Override // com.baidu.navisdk.util.navimageloader.InterfaceC7379e
        /* JADX INFO: renamed from: a */
        public void mo34948a(String str, View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "onLoadingStarted(), imageUri=" + str);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public ArrayList<C6920u> m34925k() {
        return this.f32367e;
    }

    /* JADX INFO: renamed from: s */
    public void m34939s() {
        m34938r();
        m34940t();
    }

    /* JADX INFO: renamed from: r */
    public void m34938r() {
        m34889c((Bundle) null);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.s$a */
    public class a implements AbstractC6919t.e {
        public a(C6823s c6823s) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34347a(boolean z10) {
            int i10 = C6954y.m36851z().f33863r;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "setShowRouteChoose, showStatus:1, pushType:10, sourceType:" + i10);
            }
            JNIGuidanceControl.getInstance().setShowRouteChoose(1, 10, i10);
            BNMapController.getInstance().setMapForceSwitchStrategy(true);
            BNRouteGuider.getInstance().setFullViewState(true);
            C6828x.m34987a().f32543A = true;
            C6828x.m34987a().m35241a(24, 23, 22);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34348b(boolean z10) {
            int i10 = C6954y.m36851z().f33863r;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "setShowRouteChoose, showStatus:4, pushType:10, sourceType:" + i10 + ", isFullViewState:" + C6936g.m36525g().m36530a());
            }
            BNMapController.getInstance().setMapForceSwitchStrategy(false);
            if (!C6936g.m36525g().m36530a()) {
                BNRouteGuider.getInstance().setFullViewState(false);
            }
            JNIGuidanceControl.getInstance().setShowRouteChoose(4, 10, i10);
            C6828x.m34987a().f32543A = false;
            C6828x.m34987a().m35241a(24, 23, 22);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m34933o() {
        ArrayList<C6950u> arrayList = this.f32368f;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC4673a0 m34923i() {
        return new d0();
    }

    /* JADX INFO: renamed from: n */
    public boolean m34931n() {
        ArrayList<C6935f> arrayList = this.f32364b;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public int m34921h() {
        Bundle bundle = new Bundle();
        if (!JNIGuidanceControl.getInstance().getLocalRouteInfo(bundle)) {
            return -1;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "getLocalRouteType: " + bundle);
        }
        if (TextUtils.isEmpty(Html.fromHtml(bundle.getString("info")).toString())) {
            return -1;
        }
        return bundle.getInt("type");
    }

    /* JADX INFO: renamed from: t */
    private int m34799t(int i10) {
        if (i10 == 1) {
            return 100;
        }
        if (i10 == 2) {
            return 300;
        }
        if (i10 != 4) {
            return i10 != 5 ? 200 : 160;
        }
        return BNExpandConstraintLayout.MIN_DISTANCE;
    }

    /* JADX INFO: renamed from: q */
    public void m34936q() {
        m34870b((Bundle) null);
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C6934e> m34885c() {
        return this.f32370h;
    }

    /* JADX INFO: renamed from: c */
    public void m34890c(C6221d c6221d) {
        if (c6221d == null) {
            return;
        }
        if (!this.f32366d.contains(c6221d)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "[removeLightModel] failed: " + c6221d + SystemInfoUtil.COMMA + this.f32366d);
                return;
            }
            return;
        }
        Iterator<C6221d> it = this.f32366d.iterator();
        while (it.hasNext()) {
            C6221d next = it.next();
            if (next != null && next.equals(c6221d)) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGNotificationController", "[removeLightModel] remove model = " + next);
                }
                next.m30379h();
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34891c(C6895j c6895j) {
        ArrayList<C6895j> arrayList = this.f32363a;
        if (arrayList == null || c6895j == null || !arrayList.contains(c6895j)) {
            return;
        }
        Iterator<C6895j> it = this.f32363a.iterator();
        while (it.hasNext()) {
            C6895j next = it.next();
            if (next != null && next.equals(c6895j)) {
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m34896c(C6935f c6935f) {
        ArrayList<C6935f> arrayList = this.f32364b;
        if (arrayList == null || arrayList.isEmpty() || c6935f == null) {
            return false;
        }
        return this.f32364b.contains(c6935f);
    }

    /* JADX INFO: renamed from: c */
    public boolean m34897c(C6950u c6950u) {
        ArrayList<C6950u> arrayList = this.f32368f;
        if (arrayList == null || arrayList.isEmpty() || c6950u == null) {
            return false;
        }
        return this.f32368f.contains(c6950u);
    }

    /* JADX INFO: renamed from: c */
    public boolean m34895c(C6934e c6934e) {
        ArrayList<C6888i> arrayList = this.f32369g;
        if (arrayList == null || arrayList.isEmpty() || c6934e == null) {
            return false;
        }
        return this.f32369g.contains(c6934e);
    }

    /* JADX INFO: renamed from: g */
    public void m34919g(int i10) {
        m34887c(i10, (Bundle) null);
    }

    /* JADX INFO: renamed from: g */
    private void m34782g(int i10, Bundle bundle) {
        if (this.f32368f == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideOperableViewInner type:" + i10);
        }
        for (C6950u c6950u : new ArrayList(this.f32368f)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "hideOperableViewInner mView is null type:" + c6950u);
            }
            if (c6950u != null && c6950u.f33808f == i10) {
                C6920u c6920u = c6950u.f33803a;
                if (c6920u != null) {
                    c6920u.mo30391a(1, bundle);
                } else {
                    m34906d(c6950u);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34887c(int i10, Bundle bundle) {
        C6895j c6895j;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideRepeatedCommonView type:" + i10);
        }
        ArrayList<C6935f> arrayList = this.f32364b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (C6935f c6935f : new ArrayList(this.f32364b)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "hideRepeatedCommonView item:" + c6935f);
            }
            if (c6935f != null && c6935f.f33625s == i10 && (c6895j = c6935f.f33607a) != null) {
                c6895j.mo30391a(1, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public ArrayList<C6950u> m34924j() {
        return this.f32368f;
    }

    /* JADX INFO: renamed from: f */
    private void m34777f(int i10, Bundle bundle) {
        if (this.f32366d.isEmpty()) {
            return;
        }
        C6221d c6221d = this.f32366d.get(this.f32366d.size() - 1);
        if (c6221d == null || c6221d.m30377f() != i10 || c6221d.m30378g() == null) {
            return;
        }
        c6221d.m30378g().mo30391a(1, bundle);
    }

    /* JADX INFO: renamed from: f */
    public ArrayList<C6895j> m34915f() {
        return this.f32363a;
    }

    /* JADX INFO: renamed from: f */
    private boolean m34779f(boolean z10) {
        if (C5232a.f25532j == 2) {
            return false;
        }
        if (C6741d.m33915k().m33930f() && !z10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoice", "XDPlan have been shown , can't showRouteRecommend");
            }
            return false;
        }
        if (C6784b.m34169g0().m34174D()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "showRouteRecommend: --> isBackgroundNavi");
            }
            return false;
        }
        if (m34793p0()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNotificationController", "showRouteRecommend: --> isUGC show");
            }
            return false;
        }
        if (C6784b.m34169g0().m34245v().m29109b0()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGNotificationController", "showRouteRecommend: --> hud is showing");
            }
            return false;
        }
        if (C6954y.m36851z().m36883t()) {
            return true;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e("RGNotificationController", "showRouteRecommend: --> params error");
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m34892c(C6920u c6920u) {
        ArrayList<C6920u> arrayList = this.f32367e;
        if (arrayList == null || c6920u == null || !arrayList.contains(c6920u)) {
            return;
        }
        Iterator<C6920u> it = this.f32367e.iterator();
        while (it.hasNext()) {
            C6920u next = it.next();
            if (next != null && next.equals(c6920u)) {
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public ArrayList<C6222e> m34918g() {
        return this.f32365c;
    }

    /* JADX INFO: renamed from: c */
    public void m34889c(Bundle bundle) {
        C6895j c6895j;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hide all common, commonModelList = " + this.f32364b);
        }
        if (this.f32364b == null) {
            return;
        }
        for (C6935f c6935f : new ArrayList(this.f32364b)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "hide all common, model =  " + c6935f);
            }
            if (c6935f != null && (c6895j = c6935f.f33607a) != null && c6895j.f33326l != null) {
                c6895j.mo30391a(2, bundle);
            } else {
                m34905d(c6935f);
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGNotificationController", "hide all common, continue");
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m34916f(int i10) {
        m34869b(i10, (Bundle) null);
    }

    /* JADX INFO: renamed from: c */
    public void m34893c(String str) {
        C6828x.m34987a().m35278e(110).m35925k(170).m35923i(C4662R.color.nsdk_service_area_zone_type_item_text).m35922h(100).m35915b("lottie/nsdk_common_notification_like_anim.json").m35921g(3000).m35919f(true).m35916c(str).mo23955g();
    }

    /* JADX INFO: renamed from: c */
    public void m34888c(int i10, boolean z10) {
        C6920u c6920u;
        ArrayList<C6950u> arrayList = this.f32368f;
        if (arrayList == null) {
            return;
        }
        for (C6950u c6950u : arrayList) {
            if (c6950u != null && c6950u.f33808f == i10 && (c6920u = c6950u.f33803a) != null) {
                c6920u.m36306l(z10);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34886c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideCheckboxView type = " + i10);
        }
        m34805x(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static GeoPoint m34771c(int i10, int i11) {
        Bundle bundleM38261b = C7286r.m38261b(i10, i11);
        GeoPoint geoPoint = new GeoPoint();
        geoPoint.setLongitudeE6(bundleM38261b.getInt("LLx"));
        geoPoint.setLatitudeE6(bundleM38261b.getInt("LLy"));
        return geoPoint;
    }

    /* JADX INFO: renamed from: a */
    public void m34847a(C6935f c6935f) {
        ArrayList<C6935f> arrayList = this.f32364b;
        if (arrayList == null || c6935f == null || arrayList.contains(c6935f)) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "add model = " + c6935f);
        }
        this.f32364b.add(c6935f);
    }

    /* JADX INFO: renamed from: a */
    public void m34839a(C6221d c6221d) {
        if (c6221d == null || this.f32366d.contains(c6221d)) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "[addLightModel] add model = " + c6221d);
        }
        this.f32366d.add(c6221d);
    }

    /* JADX INFO: renamed from: a */
    public void m34849a(C6950u c6950u) {
        ArrayList<C6950u> arrayList = this.f32368f;
        if (arrayList == null || c6950u == null || arrayList.contains(c6950u)) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "addOperableModel mNotificationType:" + c6950u.f33808f + " title" + ((Object) c6950u.f33806d));
        }
        this.f32368f.add(c6950u);
    }

    /* JADX INFO: renamed from: a */
    public void m34846a(C6934e c6934e) {
        ArrayList<C6934e> arrayList = this.f32370h;
        if (arrayList == null || c6934e == null || arrayList.contains(c6934e)) {
            return;
        }
        this.f32370h.add(c6934e);
    }

    /* JADX INFO: renamed from: a */
    public void m34843a(C6895j c6895j) {
        ArrayList<C6895j> arrayList = this.f32363a;
        if (arrayList == null || c6895j == null || arrayList.contains(c6895j)) {
            return;
        }
        this.f32363a.add(c6895j);
    }

    /* JADX INFO: renamed from: a */
    public void m34840a(C6222e c6222e) {
        if (c6222e == null || this.f32365c.contains(c6222e)) {
            return;
        }
        this.f32365c.add(c6222e);
    }

    /* JADX INFO: renamed from: a */
    public void m34845a(C6920u c6920u) {
        ArrayList<C6920u> arrayList = this.f32367e;
        if (arrayList == null || c6920u == null || arrayList.contains(c6920u)) {
            return;
        }
        this.f32367e.add(c6920u);
    }

    /* JADX INFO: renamed from: a */
    public void m34842a(C6888i c6888i) {
        ArrayList<C6888i> arrayList = this.f32369g;
        if (arrayList == null || c6888i == null || arrayList.contains(c6888i)) {
            return;
        }
        this.f32369g.add(c6888i);
    }

    /* JADX INFO: renamed from: a */
    public void m34860a(boolean z10, boolean z11) {
        m34861a(z10, z11, (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    public void m34861a(boolean z10, boolean z11, Bundle bundle) {
        C6920u c6920u;
        C6895j c6895j;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideAllView isCommonViewRecoverable = " + z10 + ", isOperableViewRecoverable = " + z11);
        }
        ArrayList<C6935f> arrayList = this.f32364b;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (C6935f c6935f : new ArrayList(this.f32364b)) {
                if (c6935f == null || (c6895j = c6935f.f33607a) == null) {
                    m34905d(c6935f);
                } else if (z10) {
                    c6895j.mo30391a(3, bundle);
                } else {
                    c6895j.mo30391a(2, bundle);
                }
            }
        }
        ArrayList<C6950u> arrayList2 = this.f32368f;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        for (C6950u c6950u : new ArrayList(this.f32368f)) {
            if (c6950u != null && (c6920u = c6950u.f33803a) != null && c6950u.f33813k) {
                if (z11) {
                    c6920u.mo30391a(3, bundle);
                } else {
                    c6920u.mo30391a(2, bundle);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m34776e(int i10, Bundle bundle) {
        C6895j c6895j;
        if (this.f32364b.isEmpty()) {
            return;
        }
        C6935f c6935f = this.f32364b.get(this.f32364b.size() - 1);
        if (c6935f == null || c6935f.f33625s != i10 || (c6895j = c6935f.f33607a) == null) {
            return;
        }
        c6895j.mo30391a(1, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m34862a(boolean z10, boolean z11, boolean z12) {
        m34863a(z10, z11, z12, null);
    }

    /* JADX INFO: renamed from: a */
    public void m34863a(boolean z10, boolean z11, boolean z12, Bundle bundle) {
        C6920u c6920u;
        C6895j c6895j;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideAllView isCommonViewRecoverable = " + z10 + ", isOperableViewRecoverable = " + z11);
        }
        if (this.f32364b != null) {
            for (C6935f c6935f : new ArrayList(this.f32364b)) {
                if (c6935f == null || (c6895j = c6935f.f33607a) == null) {
                    m34905d(c6935f);
                } else if (z10) {
                    c6895j.mo30391a(3, bundle);
                } else {
                    c6895j.mo30391a(2, bundle);
                }
            }
        }
        if (this.f32368f != null) {
            for (C6950u c6950u : new ArrayList(this.f32368f)) {
                if (c6950u == null || (c6920u = c6950u.f33803a) == null) {
                    m34906d(c6950u);
                } else if (z11) {
                    c6920u.mo30391a(3, bundle);
                } else {
                    c6920u.mo30391a(2, bundle);
                }
            }
        }
        for (C6221d c6221d : new ArrayList(this.f32366d)) {
            if (c6221d == null || c6221d.m30378g() == null) {
                m34890c(c6221d);
            } else if (z11) {
                c6221d.m30378g().mo30391a(3, bundle);
            } else {
                c6221d.m30378g().mo30391a(2, bundle);
            }
        }
        if (this.f32370h != null) {
            for (C6934e c6934e : new ArrayList(this.f32370h)) {
                if (c6934e == null || c6934e.m36514h() == null) {
                    m34904d(c6934e);
                } else if (z12) {
                    c6934e.m36514h().mo30391a(3, bundle);
                } else {
                    c6934e.m36514h().mo30391a(2, bundle);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<C6935f> m34909e() {
        return this.f32364b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m34913e(boolean z10) {
        String strM36877n;
        if (!m34779f(z10)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showSupplyDataNoRoute false return");
            }
            return false;
        }
        C6954y.m36851z().f33846a = true;
        if (!m34780f0().m34802u0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNotificationController", "showSupplyDataNoRoute show notification fail");
            }
            C6954y.m36851z().f33846a = false;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGNotificationController", "showRouteRecommend: mVoiceBroadType --> " + C6954y.m36851z().m36876m());
        }
        if (C6954y.m36851z().m36876m() == 1 && (strM36877n = C6954y.m36851z().m36877n()) != null) {
            TTSPlayerControl.stopVoiceTTSOutput();
            if (!C6954y.m36851z().m36886w()) {
                TTSPlayerControl.playFastRouteVoice();
            }
            int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
            boolean z11 = !(2 == voiceMode || 3 == voiceMode) || C6954y.m36851z().m36886w();
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNotificationController", "showRouteRecommend --> isUseTTSPlay = " + C6954y.m36851z().f33847b);
            }
            if (z11) {
                Context contextM20959a = C4665a.m20958c().m20959a();
                if (C4355a.m19359a(contextM20959a).m19367e("fast_route") && !C6954y.m36851z().f33847b) {
                    C4355a.m19359a(contextM20959a).m19362a("fast_route");
                    C6741d.m33915k().m33919a(strM36877n, C6954y.m36851z().f33863r);
                } else {
                    int iM36870g = C6954y.m36851z().m36870g();
                    C6954y.m36851z().f33847b = false;
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e("RGNotificationController", "CarLimitVoice-, showRouteRecommend(), voiceTips=" + strM36877n + ", voiceTipType=" + iM36870g);
                    }
                    TTSPlayerControl.playXDTTSText(new C4621c.a(strM36877n).m20727a(true).m20725a("1319", strM36877n).m20734e(iM36870g == 1 ? TTSPlayerControl.CAR_LIMIT_VOICE_TAG : null).m20728a());
                }
            }
        }
        if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getCurrentState())) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        }
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGNotificationController", "showRouteRecommend subType: " + C6954y.m36851z().m36875l());
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m34848a(C6935f c6935f, Bundle bundle) {
        ArrayList<C6935f> arrayList = this.f32364b;
        if (arrayList != null && c6935f != null) {
            if (!arrayList.contains(c6935f)) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNotificationController", "mode is not in the list");
                    return;
                }
                return;
            }
            for (C6935f c6935f2 : new ArrayList(this.f32364b)) {
                if (c6935f2 != null && !c6935f2.equals(c6935f)) {
                    C6895j c6895j = c6935f2.f33607a;
                    if (c6895j == null) {
                        m34905d(c6935f2);
                    } else {
                        c6895j.mo30391a(2, bundle);
                    }
                } else if (c6935f2 != null && c6935f2.equals(c6935f)) {
                    return;
                }
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGNotificationController", "mCommonModelList = " + this.f32364b + ", model = " + c6935f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34856a(boolean z10) {
        m34859a(z10, (Bundle) null, (j0<C6950u>) null);
    }

    /* JADX INFO: renamed from: a */
    public void m34859a(boolean z10, Bundle bundle, j0<C6950u> j0Var) {
        C6920u c6920u;
        ArrayList<C6950u> arrayList = this.f32368f;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideAllOperableView");
        }
        for (C6950u c6950u : new ArrayList(this.f32368f)) {
            if (j0Var == null || !j0Var.mo34950a(c6950u)) {
                if (c6950u != null && (c6920u = c6950u.f33803a) != null) {
                    Animation animation = c6920u.f33326l;
                    if (animation != null && animation.hasEnded() && z10) {
                        c6950u.f33803a.mo30391a(1, bundle);
                    } else {
                        c6950u.f33803a.mo30391a(2, bundle);
                    }
                } else {
                    m34906d(c6950u);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m34910e(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "[hideLightView]");
        }
        m34777f(i10, (Bundle) null);
    }

    /* JADX INFO: renamed from: e */
    public void m34912e(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showPermitOperationYBar(), bundle=" + bundle);
        }
        int i10 = bundle.getInt("tipId", -1);
        String string = bundle.getString("mainTitle", "");
        String string2 = bundle.getString("subTitle", "");
        int i11 = bundle.getInt("backColorId", -1);
        int i12 = bundle.getInt("iconId", -1);
        String string3 = bundle.getString("permitInfoId", "");
        if (bundle.getBoolean("showPanel", false) || i10 != 48 || TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || i12 == -1 || i11 == -1 || TextUtils.isEmpty(string3)) {
            return;
        }
        if (!m34780f0().m34878b(123)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showPermitOperationYBar allowOperableNotificationShow false");
                return;
            }
            return;
        }
        m34765a(123, i10, string, string2, i11, i12, bundle);
    }

    /* JADX INFO: renamed from: d */
    public void m34905d(C6935f c6935f) {
        ArrayList<C6935f> arrayList = this.f32364b;
        if (arrayList == null || c6935f == null) {
            return;
        }
        if (!arrayList.contains(c6935f)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "removeCommonModel failed: " + c6935f + SystemInfoUtil.COMMA + this.f32364b);
                return;
            }
            return;
        }
        Iterator<C6935f> it = this.f32364b.iterator();
        while (it.hasNext()) {
            C6935f next = it.next();
            if (next != null && next.equals(c6935f)) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGNotificationController", "remove model = " + next);
                }
                next.m36524c();
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34841a(j0<C6950u> j0Var, boolean z10, Bundle bundle) {
        C6920u c6920u;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideAllOperableViewWithRecovery, mOperableModelList = " + this.f32368f + ", isOperableViewRecoverable=" + z10 + ", data=" + bundle);
        }
        if (this.f32368f != null) {
            for (C6950u c6950u : new ArrayList(this.f32368f)) {
                if (j0Var == null || !j0Var.mo34950a(c6950u)) {
                    if (c6950u == null || (c6920u = c6950u.f33803a) == null) {
                        m34906d(c6950u);
                    } else if (z10) {
                        c6920u.mo30391a(3, bundle);
                    } else {
                        c6920u.mo30391a(2, bundle);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m34906d(C6950u c6950u) {
        ArrayList<C6950u> arrayList = this.f32368f;
        if (arrayList == null || c6950u == null || !arrayList.contains(c6950u)) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "removeOperableModel mNotificationType:" + c6950u.f33808f);
        }
        Iterator<C6950u> it = this.f32368f.iterator();
        while (it.hasNext()) {
            C6950u next = it.next();
            if (next != null && next.equals(c6950u)) {
                next.m36816a();
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34838a(Bundle bundle) {
        ArrayList<C6934e> arrayList = this.f32370h;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (C6934e c6934e : new ArrayList(this.f32370h)) {
            if (c6934e != null && c6934e.m36514h() != null && c6934e.m36514h().f33326l != null) {
                c6934e.m36514h().mo30391a(2, bundle);
            } else {
                m34904d(c6934e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34858a(boolean z10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideAllCheckboxView, mCheckboxModelList = " + this.f32370h + ", isCheckboxViewRecoverable=" + z10 + ", data=" + bundle);
        }
        if (this.f32370h != null) {
            for (C6934e c6934e : new ArrayList(this.f32370h)) {
                if (c6934e == null || c6934e.m36514h() == null) {
                    m34904d(c6934e);
                } else if (z10) {
                    c6934e.m36514h().mo30391a(3, bundle);
                } else {
                    c6934e.m36514h().mo30391a(2, bundle);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m34904d(C6934e c6934e) {
        ArrayList<C6934e> arrayList = this.f32370h;
        if (arrayList == null || c6934e == null || !arrayList.contains(c6934e)) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "removeCheckboxModel mNotificationType:" + c6934e.m36512f());
        }
        Iterator<C6934e> it = this.f32370h.iterator();
        while (it.hasNext()) {
            C6934e next = it.next();
            if (next != null && next.equals(c6934e)) {
                next.m36519m();
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m34773d(int i10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideCheckboxViewInner type:" + i10);
        }
        ArrayList<C6934e> arrayList = this.f32370h;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (C6934e c6934e : new ArrayList(this.f32370h)) {
            if (c6934e != null && c6934e.m36512f() == i10 && c6934e.m36514h() != null) {
                c6934e.m36514h().mo30391a(1, bundle);
            } else {
                m34904d(c6934e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m34864a() {
        if (m34770b(2, -1)) {
            return !m34792o0();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m34865a(int i10) {
        if (i10 == 117) {
            return true;
        }
        if (i10 != 114 && m34789l0()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "allowCommonNotificationShow isNotificationYBarShowing ,return false");
            }
            return false;
        }
        if (m34770b(1, i10)) {
            return mo27963i(i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m34883b(boolean z10) {
        return z10 == this.f32373k;
    }

    /* JADX INFO: renamed from: b */
    public boolean m34879b(C6221d c6221d) {
        if (this.f32366d.isEmpty() || c6221d == null) {
            return false;
        }
        return this.f32366d.contains(c6221d);
    }

    /* JADX INFO: renamed from: b */
    public void m34871b(C6888i c6888i) {
        ArrayList<C6888i> arrayList = this.f32369g;
        if (arrayList == null || c6888i == null || !arrayList.contains(c6888i)) {
            return;
        }
        Iterator<C6888i> it = this.f32369g.iterator();
        while (it.hasNext()) {
            C6888i next = it.next();
            if (next != null && next.equals(c6888i)) {
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34837a(int i10, String str, String str2, String str3, String str4, String str5) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("voice_page", "showBusinessVoiceRecommend");
        }
        C6828x.m34987a().m35285f(104).m36311o(100).m36290e(i10 * 1000).m36309n(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_92dp)).m36293f(str).m36277a(str2).m36282b((CharSequence) str3).m36303k(2).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_operable_notification_voice_recommend_confirm)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_operable_notification_voice_recommend_cancel)).m36276a(new g0(this, str4, str5)).mo35843a((AbstractC6919t.e) new f0(this)).mo23955g();
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C6888i> m34900d() {
        return this.f32369g;
    }

    /* JADX INFO: renamed from: d */
    public void m34903d(C6920u c6920u) {
        if (c6920u != null) {
            c6920u.m36284b0();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m34901d(int i10) {
        m34836a(i10, (Bundle) null);
    }

    /* JADX INFO: renamed from: b */
    public void m34872b(C6895j c6895j) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideCommonViewByHandler");
        }
        c6895j.m35906W();
        c6895j.mo30391a(1, (Bundle) null);
    }

    /* JADX INFO: renamed from: d */
    public void m34902d(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showAroundCarServiceAreaPoint --> type = " + i10 + ", isAutoHide = " + z10);
        }
        if (!m34780f0().m34878b(134)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showAroundCarServiceAreaPoint allowOperableNotificationShow return false!");
                return;
            }
            return;
        }
        m34945y();
        if (!RGFSMTable.FsmState.NearbySearch.equals(RouteGuideFSM.getInstance().getTopState()) && !C5415a.m26041k().m26058h()) {
            C5249e c5249eM26072b = C5416b.m26061p().m26072b();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showAroundCarServiceAreaPoint --> serviceAreaPoi is " + c5249eM26072b);
            }
            if (c5249eM26072b == null) {
                return;
            }
            String strM38211a = C7283p0.m38211a(c5249eM26072b.m24847a(), C7283p0.a.ZH);
            C6828x.m34987a().m35285f(134).m36311o(100).m36290e(z10 ? 30000 : -1).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_route_search_add_via)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_cancle)).m36276a(new o(this, c5249eM26072b)).mo35843a((AbstractC6919t.e) new n(this, c5249eM26072b)).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_service_area)).m36277a(c5249eM26072b.m24880j()).m36282b((CharSequence) ("距您" + strM38211a)).m36273a(c5249eM26072b).mo23955g();
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showAroundCarServiceAreaPoint --> is in nearby search mode, return!");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m34873b(C6920u c6920u) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideOperableViewByHandler");
        }
        c6920u.mo30391a(1, (Bundle) null);
        c6920u.m36267U();
    }

    /* JADX INFO: renamed from: b */
    public void m34868b() {
        if (!this.f32363a.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f32363a);
            this.f32363a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C6895j) it.next()).mo23860b();
            }
            arrayList.clear();
        }
        if (!this.f32365c.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(this.f32365c);
            this.f32365c.clear();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((C6222e) it2.next()).mo23860b();
            }
            arrayList2.clear();
        }
        if (!this.f32367e.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(this.f32367e);
            this.f32367e.clear();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                ((C6920u) it3.next()).mo23860b();
            }
            arrayList3.clear();
        }
        this.f32366d.clear();
        this.f32364b.clear();
        this.f32368f.clear();
        this.f32370h.clear();
        ViewGroup viewGroupM35159F = C6828x.m34987a().m35159F();
        if (viewGroupM35159F != null) {
            ViewGroup viewGroupM35218a = C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_panel);
            ViewGroup viewGroupM35218a2 = C6828x.m34987a().m35218a(C4662R.id.bnav_rg_notification_container);
            if (viewGroupM35218a2 != null) {
                viewGroupM35159F.removeView(viewGroupM35218a2);
                viewGroupM35218a2.setVisibility(8);
            }
            if (viewGroupM35218a != null) {
                viewGroupM35159F.removeView(viewGroupM35218a);
                viewGroupM35218a.setVisibility(8);
            }
        }
        f32362l = null;
    }

    /* JADX INFO: renamed from: a */
    public void m34857a(boolean z10, int i10) {
        C6954y.m36851z().f33846a = false;
        m34780f0().m34888c(103, true);
        C6741d.m33915k().m33933i();
        m34780f0().m34916f(103);
        BNMapController.getInstance().recoveryHighLightRoute();
        BNMapController.getInstance().setMapFuncInfoFastRoute(false, -1, -1, -1);
        C6784b.m34169g0().m34244u().m37279p();
        int iM36875l = C6954y.m36851z().m36875l();
        if (C6954y.m36851z().m36866e() != 3) {
            if (iM36875l == 7 || iM36875l == 13) {
                int iM36873j = C6954y.m36851z().m36873j();
                int i11 = C6954y.m36851z().f33863r;
                int iM36874k = C6954y.m36851z().m36874k();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNotificationController", "setShowRouteChoose, showStatus:" + i10 + ", pushType:" + iM36873j + "source:" + i11);
                }
                JNIGuidanceControl.getInstance().setShowRouteChoose(i10, iM36873j, i11);
                BNMapController.getInstance().setLabelBreathing(iM36874k, false);
                if (enumC7268i.m38120d()) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "回传类型： " + i10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public int m34899d(Bundle bundle) {
        if (bundle == null) {
            return -1;
        }
        C7494c c7494cM39627a = C7494c.m39627a(bundle);
        c7494cM39627a.m39643f(114);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showComNoteYBarJumpNavigation,model:" + c7494cM39627a);
        }
        C6895j c6895jM35909a = C6828x.m34987a().m35278e(c7494cM39627a.m39650j()).m35916c(Html.fromHtml(c7494cM39627a.m39648h()).toString()).m35917d((String) null).m35925k(m34799t(c7494cM39627a.m39631b())).m35927m(c7494cM39627a.m39652l()).m35909a(new a0(c7494cM39627a));
        int iM39393a = C7474a.m39392c().m39393a(c7494cM39627a.m39646g());
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showNotificationYBar iconDrawableId: " + iM39393a + ", iconId:" + c7494cM39627a.m39646g());
        }
        c6895jM35909a.m35911a(m34797s(c7494cM39627a.m39646g()), iM39393a > 0 ? new C7376b.b().m38832b(iM39393a).m38830a(iM39393a).m38831a() : null, new b0(c7494cM39627a, c6895jM35909a));
        c6895jM35909a.mo23955g();
        C7411b.m39083r().m39086a("11.0.3.1352", String.valueOf(c7494cM39627a.m39652l()), "0");
        if (!m34806y(c7494cM39627a.m39652l()) || TextUtils.isEmpty(c7494cM39627a.m39636c())) {
            return 0;
        }
        TTSPlayerControl.playTTS(c7494cM39627a.m39636c(), 1);
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public C6920u m34833a(C6920u.l lVar, AbstractC6919t.d dVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showOfflineToOnlineNotification");
        }
        mo27960J();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            m34766a(c5978bM34245v);
            c5978bM34245v.m29117h0();
        }
        C6828x.m34987a().m35213Y();
        String string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_offline_to_online_title);
        m34916f(110);
        return C6828x.m34987a().m35285f(110).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_fail)).m36311o(100).m36290e(20000).m36277a(string).m36287c(RGFSMTable.FsmEvent.CONTINUE_NAVI).m36314p(false).m36276a(lVar).m36274a(dVar);
    }

    /* JADX INFO: renamed from: b */
    public void m34877b(boolean z10, Bundle bundle) {
        C6895j c6895j;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hide all common, commonModelList = " + this.f32364b + ", isCommonViewRecoverable=" + z10 + ", data=" + bundle);
        }
        if (this.f32364b != null) {
            for (C6935f c6935f : new ArrayList(this.f32364b)) {
                if (c6935f == null || (c6895j = c6935f.f33607a) == null) {
                    m34905d(c6935f);
                } else if (z10) {
                    c6895j.mo30391a(3, bundle);
                } else {
                    c6895j.mo30391a(2, bundle);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C6920u m34832a(C6920u.l lVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "getYawingNotificationView");
        }
        mo27961K();
        C6828x.m34987a().m35213Y();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            m34766a(c5978bM34245v);
            c5978bM34245v.m29117h0();
        }
        String string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_first_yawing_failed_title);
        String string2 = JarUtils.getResources().getString(C4662R.string.f22281x6efa8ff9);
        m34916f(117);
        return C6828x.m34987a().m35285f(117).m36277a(string).m36282b((CharSequence) string2).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_fail)).m36311o(100).m36287c("立即重算").m36283b("取消").m36298h(false).m36300i(false).m36314p(false).m36290e(-1).m36303k(2).m36276a(lVar);
    }

    /* JADX INFO: renamed from: b */
    public void m34874b(C6935f c6935f) {
        m34848a(c6935f, (Bundle) null);
    }

    /* JADX INFO: renamed from: b */
    public void m34870b(Bundle bundle) {
        if (this.f32370h == null) {
            return;
        }
        for (C6934e c6934e : new ArrayList(this.f32370h)) {
            if (c6934e != null && c6934e.m36514h() != null && c6934e.m36514h().f33326l != null) {
                if (!c6934e.m36516j()) {
                    if (c6934e.m36514h().f33326l.hasEnded()) {
                        c6934e.m36514h().mo30391a(1, bundle);
                    } else {
                        c6934e.m36514h().mo30391a(2, bundle);
                    }
                    c6934e.m36519m();
                }
            } else {
                m34904d(c6934e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0100, please report this as an issue */
    /* JADX INFO: renamed from: b */
    private boolean m34770b(int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        EnumC7268i enumC7268i;
        boolean zM35181M0 = C6828x.m34987a().m35181M0();
        boolean zM35544q = C6861d0.m35544q();
        boolean zM35351t0 = C6828x.m34987a().m35351t0();
        boolean zM35354u0 = C6828x.m34987a().m35354u0();
        boolean zM36568l = C6938i.m36542u().m36568l();
        boolean zM31544a = C6466d.m31544a();
        boolean zM34670b = C6815k.m34664g().m34670b();
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        boolean z15 = c5978bM34245v != null && c5978bM34245v.m29109b0();
        boolean z16 = c5978bM34245v != null && c5978bM34245v.mo28629Y();
        boolean z17 = c5978bM34245v != null && c5978bM34245v.m29113d0();
        boolean z18 = c5978bM34245v != null && c5978bM34245v.m29112c0();
        boolean z19 = c5978bM34245v != null && c5978bM34245v.m29102X();
        boolean z20 = c5978bM34245v != null && c5978bM34245v.m29114e0();
        if (c5978bM34245v != null) {
            z10 = zM35354u0;
            if (c5978bM34245v.m29105a("RGNearbySearchComponent", 10003)) {
                z11 = true;
            }
            if (c5978bM34245v == null && c5978bM34245v.m29103Z()) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z21 = z17;
            if (i10 == 1 || i11 != 999) {
                z18 = z18;
                z13 = z10;
                z14 = zM36568l;
            } else {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGNotificationController", "allowCommonNotificationShow isEnlargeOrColladaShow type = " + i11);
                }
                z13 = false;
                z14 = false;
            }
            if (z20 && !z19 && !z11 && !zM35181M0 && !zM35544q && !zM35351t0 && !z13 && !z14 && !z15 && !zM31544a && !zM34670b && !z16 && !z21 && !z18 && !z12) {
                return true;
            }
            enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "allowCommonNotificationShow return false !, isSafetyVisible = " + z20 + ", isBlueToothUSBGuideVisible = " + z19 + ", isRouteSearchVisible = " + z11 + ", isUGCPanelVisible = " + zM35181M0 + ", isCommomViewShow = " + zM35351t0 + ", isEnlargeOrColladaShow = " + z13 + ", isHUDStatus = " + z15 + ", isUgcUserOperating = " + zM31544a + ", isAnyEnlargeRoadMapShowing = " + z14 + ", isCardShow = " + zM34670b + ", isUGCDetailViewShow = " + zM35544q + ", isShowChargeList = " + z16 + ", isShowDestRecParkPointView = " + z12);
            }
            return false;
        }
        z10 = zM35354u0;
        z11 = false;
        if (c5978bM34245v == null) {
            z12 = false;
        } else {
            z12 = false;
        }
        boolean z22 = z17;
        if (i10 == 1) {
            z18 = z18;
            z13 = z10;
            z14 = zM36568l;
        } else {
            z18 = z18;
            z13 = z10;
            z14 = zM36568l;
        }
        if (z20) {
        }
        enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "allowCommonNotificationShow return false !, isSafetyVisible = " + z20 + ", isBlueToothUSBGuideVisible = " + z19 + ", isRouteSearchVisible = " + z11 + ", isUGCPanelVisible = " + zM35181M0 + ", isCommomViewShow = " + zM35351t0 + ", isEnlargeOrColladaShow = " + z13 + ", isHUDStatus = " + z15 + ", isUgcUserOperating = " + zM31544a + ", isAnyEnlargeRoadMapShowing = " + z14 + ", isCardShow = " + zM34670b + ", isUGCDetailViewShow = " + zM35544q + ", isShowChargeList = " + z16 + ", isShowDestRecParkPointView = " + z12);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m34852a(String str, int i10) {
        C6828x.m34987a().m35278e(UMErrorCode.E_UM_BE_ERROR_WORK_MODE).m35925k(100).m35914b(C7080b.m37806f(i10)).m35916c(str).mo23955g();
    }

    /* JADX INFO: renamed from: a */
    public void m34836a(int i10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideCommonView type = " + i10);
        }
        m34776e(i10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m34854a(String str, boolean z10) {
        m34855a(str, z10, -1);
    }

    /* JADX INFO: renamed from: a */
    public void m34855a(String str, boolean z10, int i10) {
        Drawable drawableM37806f;
        C6895j c6895jM35925k = C6828x.m34987a().m35278e(112).m35925k(100);
        if (z10) {
            drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_notification_success);
        } else {
            drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_notification_fail);
        }
        C6895j c6895jM35916c = c6895jM35925k.m35914b(drawableM37806f).m35916c(str);
        if (i10 >= 0) {
            c6895jM35916c.m35921g(i10);
        }
        c6895jM35916c.mo23955g();
    }

    /* JADX INFO: renamed from: b */
    public boolean mo27962b(int i10, boolean z10) {
        if (C6741d.m33915k().m33928d()) {
            if (i10 != 108) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNotificationController", "allowCheckboxNotificationShow RGAsrProxy.getInstance().isRoused()");
                }
            } else {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGNotificationController", "allowCheckboxNotificationShow 异常拥堵上报不管是不是语音态都能弹出来");
                }
            }
        }
        boolean zIsBrowseState = RouteGuideFSM.getInstance().isBrowseState();
        boolean zM34792o0 = m34792o0();
        if (!zIsBrowseState && !zM34792o0) {
            return true;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (!enumC7268i3.m38120d()) {
            return false;
        }
        enumC7268i3.m38122e("RGNotificationController", "allowCheckboxNotificationShow return false !, isNavOperate = " + zIsBrowseState + ", isToolboxOpened = " + zM34792o0);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m34851a(String str) {
        C6895j c6895jM35916c = C6828x.m34987a().m35278e(112).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_success)).m35916c(str);
        c6895jM35916c.m35921g(10000);
        c6895jM35916c.mo35843a((AbstractC6919t.e) new a(this));
        c6895jM35916c.mo23955g();
    }

    /* JADX INFO: renamed from: b */
    public void m34875b(String str) {
        C6895j c6895jM35921g = C6828x.m34987a().m35278e(110).m35925k(110).m35923i(C4662R.color.nsdk_service_area_zone_type_item_text).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_drawable_common_notification_icon_thanks)).m35924j(C4662R.drawable.nsdk_drawable_rg_notification_white_bg).m35919f(true).m35921g(3000);
        if (C7283p0.m38228d(str)) {
            str = "提交成功，感谢您的反馈";
        }
        c6895jM35921g.m35916c(str).mo23955g();
    }

    /* JADX INFO: renamed from: a */
    public void m34853a(String str, String str2, C6920u.l lVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showDestinationPoint");
        }
        if (!m34780f0().m34878b(111)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showDestinationPoint allowOperableNotificationShow return false!");
            }
        } else {
            m34916f(111);
            C6828x.m34987a().m35285f(111).m36311o(100).m36290e(-1).m36282b((CharSequence) str2).m36287c(C7080b.m37807g(C4662R.string.asr_rg_modify_destination_confirm)).m36283b(C7080b.m37807g(C4662R.string.alert_cancel)).m36276a(lVar).mo35843a((AbstractC6919t.e) new b(this)).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_via_point)).m36277a(str).mo23955g();
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m34882b(String str, int i10) {
        return C6828x.m34987a().m35278e(UMErrorCode.E_UM_BE_NOT_MAINPROCESS).m35925k(300).m35914b(C7080b.m37806f(i10)).m35916c(str).mo23955g();
    }

    /* JADX INFO: renamed from: b */
    public boolean m34881b(C6950u c6950u) {
        if (this.f32368f != null && c6950u != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "hasOtherOperableModelShowMasking");
            }
            for (C6950u c6950u2 : this.f32368f) {
                if (c6950u2 != null && !c6950u2.equals(c6950u) && c6950u2.f33809g) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m34850a(InterfaceC7030a interfaceC7030a) {
        if (interfaceC7030a == null) {
            WeakReference<InterfaceC7030a> weakReference = this.f32371i;
            if (weakReference != null) {
                weakReference.clear();
                this.f32371i = null;
                return;
            }
            return;
        }
        this.f32371i = new WeakReference<>(interfaceC7030a);
    }

    /* JADX INFO: renamed from: b */
    public boolean m34880b(C6934e c6934e) {
        ArrayList<C6934e> arrayList = this.f32370h;
        if (arrayList != null && c6934e != null) {
            for (C6934e c6934e2 : arrayList) {
                if (c6934e2 != null && !c6934e2.equals(c6934e) && c6934e2.m36518l()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public int m34831a(boolean z10, int i10, Bundle bundle) {
        int i11;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showCommonNotificationForJNI isShow =" + z10 + bundle);
        }
        if (i10 == 2 && C5232a.f25532j == 2) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("showCommonNotificationForJNI is DemoGPS");
            }
            return 1;
        }
        if (z10) {
            String string = bundle.getString(MessageBundle.TITLE_ENTRY);
            String string2 = bundle.getString("subText");
            String string3 = bundle.getString("voice");
            if (!TextUtils.isEmpty(string3)) {
                C5458a c5458a = (C5458a) C6784b.m34169g0().m34245v().m25968b(C5458a.class);
                C7411b.m39083r().m39086a("36.0.2.1433", c5458a == null ? "" : c5458a.m26396c().m33833a(), String.valueOf(BNRouteGuider.getInstance().getACEABTag()));
                if (BNRouteGuider.getInstance().getACEABTag() != 1) {
                    TTSPlayerControl.playTTS(string3, 1);
                }
            }
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                return 1;
            }
            int i12 = bundle.getInt("displayDuation", 0);
            int i13 = bundle.getInt("iconType", 0);
            int i14 = bundle.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL, 0);
            int i15 = bundle.getInt("enBaseMapType", 0);
            Drawable drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_notification_fail);
            if (i13 == 0) {
                drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_notification_success);
            } else if (i13 == 1007) {
                drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_notification_abnormal);
            }
            if (i14 == 0) {
                i11 = 100;
            } else {
                i11 = i14 == 1 ? 200 : 300;
            }
            if (i15 == 2) {
                i11 = 130;
            }
            C6895j c6895jM35278e = C6828x.m34987a().m35278e(999);
            c6895jM35278e.m35916c(string).m35917d(string2).m35914b(drawableM37806f);
            c6895jM35278e.m35925k(i11);
            if (i12 > 0) {
                c6895jM35278e.m35921g(i12 * 1000);
            }
            c6895jM35278e.m35909a(new w(this, i10));
            c6895jM35278e.mo23955g();
            C7411b.m39083r().m39087a("3.15.1.1", String.valueOf(i10), null, null);
        } else {
            m34776e(999, bundle);
            C7411b.m39083r().m39087a("3.15.1.2", String.valueOf(i10), null, null);
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public void m34869b(int i10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "hideOperableView type = " + i10);
        }
        m34782g(i10, bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m34876b(String str, String str2, C6920u.l lVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showETAPoint");
        }
        if (!m34780f0().m34878b(114)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showETAPoint allowOperableNotificationShow return false!");
            }
        } else {
            m34916f(114);
            C6828x.m34987a().m35285f(114).m36311o(100).m36290e(-1).m36282b((CharSequence) str2).m36287c(C7080b.m37807g(C4662R.string.asr_rg_eta_query_confirm)).m36283b(C7080b.m37807g(C4662R.string.alert_cancel)).m36276a(lVar).mo35843a((AbstractC6919t.e) new c(this)).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_via_point)).m36277a(str).mo23955g();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34765a(int i10, int i11, String str, String str2, int i12, int i13, Bundle bundle) {
        C6920u c6920uM36276a = C6828x.m34987a().m35285f(i10).m36277a(Html.fromHtml(str).toString()).m36282b((CharSequence) str2).m36311o(100).m36290e(20000).m36276a(new x(this, i11, bundle));
        c6920uM36276a.m36288d(C7080b.m37806f(C4662R.drawable.nsdk_yellow_banner_green));
        C7490c.g gVarM39559g = C7490c.m39542c().m39559g(i11);
        String strM39596b = "可穿行";
        String strM39593a = "取消";
        if (gVarM39559g != null) {
            strM39596b = TextUtils.isEmpty(gVarM39559g.m39596b()) ? "可穿行" : gVarM39559g.m39596b();
            if (!TextUtils.isEmpty(gVarM39559g.m39593a())) {
                strM39593a = gVarM39559g.m39593a();
            }
        }
        boolean zMo23955g = c6920uM36276a.m36287c(strM39596b).m36283b(strM39593a).mo23955g();
        if (!zMo23955g) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "non car plate show ret =" + zMo23955g);
                return;
            }
            return;
        }
        C7411b.m39083r().m39086a("11.0.3.1352", String.valueOf(i11), "0");
        TTSPlayerControl.playTTS(str2, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m34835a(int i10, int i11, String str, String str2, int i12, int i13) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showNotificationYBar --> notificationType = " + i10 + " tipId = " + i11 + " mainTitle = " + str + " subTitle = " + str2 + " backColorId = " + i12 + " iconId = " + i13);
        }
        C6895j c6895jM35909a = C6828x.m34987a().m35278e(i10).m35916c(Html.fromHtml(str).toString()).m35917d(str2).m35925k(m34799t(i12)).m35927m(i11).m35909a(new y(i11));
        int iM39393a = C7474a.m39392c().m39393a(i13);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showNotificationYBar iconDrawableId: " + iM39393a + ", iconId:" + i13);
        }
        c6895jM35909a.m35911a(m34797s(i13), iM39393a > 0 ? new C7376b.b().m38832b(iM39393a).m38830a(iM39393a).m38831a() : null, new z(i13, c6895jM35909a));
        c6895jM35909a.mo23955g();
        C7411b.m39083r().m39086a("11.0.3.1352", String.valueOf(i11), "0");
    }

    /* JADX INFO: renamed from: a */
    public void m34834a(int i10, int i11, String str) {
        C6895j c6895jM35278e = C6828x.m34987a().m35278e(117);
        Drawable drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_notification_success);
        if (i10 == 1) {
            drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_notification_fail);
        }
        c6895jM35278e.m35916c(str).m35914b(drawableM37806f);
        c6895jM35278e.m35925k(300);
        if (i11 > 0) {
            c6895jM35278e.m35921g(i11 * 1000);
        }
        c6895jM35278e.mo23955g();
    }

    /* JADX INFO: renamed from: a */
    public int m34830a(Bundle bundle, ArrayList<Bundle> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showComOperableNoteWithCloud");
        }
        if (bundle == null) {
            return 4;
        }
        if (arrayList == null || arrayList.size() < 1) {
            return 5;
        }
        Bundle bundle2 = arrayList.get(0);
        if (bundle2 == null) {
            return 6;
        }
        C7494c c7494cM39627a = C7494c.m39627a(bundle);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showComOperableNoteWithCloud, pointInfo:" + bundle2);
            enumC7268i.m38122e("RGNotificationController", "showComOperableNoteWithCloud, notifyModel:" + c7494cM39627a);
        }
        if (m34930m(m34803v(c7494cM39627a.m39652l()))) {
            if (!enumC7268i.m38120d()) {
                return 2;
            }
            enumC7268i.m38122e("RGNotificationController", "showComOperableNoteWithCloud,isContainsOperableType ->true");
            return 2;
        }
        if (!m34780f0().m34878b(m34803v(c7494cM39627a.m39652l()))) {
            if (!enumC7268i.m38120d()) {
                return 3;
            }
            enumC7268i.m38122e("RGNotificationController", "showComOperableNoteWithCloud,allowOperableNotificationShow->false");
            return 3;
        }
        C6933d0 c6933d0M36477a = C6933d0.m36477a(bundle2);
        if (c6933d0M36477a == null) {
            return 7;
        }
        if (c7494cM39627a.m39652l() == 49) {
            String strM39648h = c7494cM39627a.m39648h();
            String strM38215a = C7283p0.m38215a(strM39648h, "<", 14, "...");
            c7494cM39627a.m39638d(strM38215a);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNotificationController", "showOperableNoteYBarWithCloud(), title = " + strM39648h + ", result=" + strM38215a);
            }
        }
        C7411b.m39083r().m39087a("3.6.2", String.valueOf(c7494cM39627a.m39652l()), "1", null);
        C6920u c6920uM35285f = C6828x.m34987a().m35285f(m34803v(c7494cM39627a.m39652l()));
        c6920uM35285f.m36311o(100).m36277a(Html.fromHtml(c7494cM39627a.m39648h())).m36303k(c7494cM39627a.m39649i()).m36283b(c7494cM39627a.m39639d()).m36276a(new c0(c7494cM39627a, c6933d0M36477a, bundle));
        if (c7494cM39627a.m39652l() == 49) {
            c6920uM35285f.m36282b((CharSequence) null);
            c6920uM35285f.m36288d(C7080b.m37806f(C4662R.drawable.nsdk_ic_dest_arrive_reminder));
            c6920uM35285f.m36290e(20000);
            c6920uM35285f.m36287c(c6933d0M36477a.m36481a());
        } else {
            c6920uM35285f.m36282b((CharSequence) c7494cM39627a.m39651k());
            c6920uM35285f.m36288d(m34804w(c7494cM39627a.m39652l()));
            c6920uM35285f.m36290e(c7494cM39627a.m39628a());
            c6920uM35285f.m36287c(c7494cM39627a.m39645f());
        }
        boolean zMo23955g = c6920uM35285f.mo23955g();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNotificationController", "showComOperableNoteWithCloud,success init, ret=" + zMo23955g);
        }
        C7411b.m39083r().m39086a("11.0.3.1352", String.valueOf(c7494cM39627a.m39652l()), "0");
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public void m34844a(C6920u.l lVar, AbstractC6919t.e eVar, AbstractC6919t.d dVar) {
        m34941u();
        C6828x.m34987a().m35285f(131).m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m36311o(100).m36277a(JarUtils.getResources().getString(C4662R.string.nsdk_wifi_switch_title)).m36303k(2).m36287c(JarUtils.getResources().getString(C4662R.string.nsdk_wifi_switch_confirm)).m36283b(JarUtils.getResources().getString(C4662R.string.nsdk_wifi_switch_cancel)).m36290e(15000).m36298h(true).m36300i(true).mo35843a(eVar).m36274a(dVar).m36276a(lVar).mo23955g();
    }

    /* JADX INFO: renamed from: a */
    private void m34766a(C5978b c5978b) {
        c5978b.m20786j().m19141e("RGNearbySearchComponent").m19123a(10002).m19126a();
    }
}
