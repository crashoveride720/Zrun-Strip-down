package com.baidu.navisdk.pronavi.p154ui.park.component;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.AbstractC4350h;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.datastruct.destrec.C4888d;
import com.baidu.navisdk.model.datastruct.destrec.C4893i;
import com.baidu.navisdk.module.asr.model.C4982a;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.pronavi.model.C5245a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6738a;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot.C6910a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot.C6911b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot.C6913d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot.ViewOnClickListenerC6912c;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.AbstractC7079a;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.logic.service.parkrec.C5863a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p057b.C3582i;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.zijun.baidu.location.BaiduLocationProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p687vo.C19614g0;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public final class RGParkingLotListComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: A */
    private String f29229A;

    /* JADX INFO: renamed from: B */
    private boolean f29230B;

    /* JADX INFO: renamed from: C */
    private boolean f29231C;

    /* JADX INFO: renamed from: D */
    private boolean f29232D;

    /* JADX INFO: renamed from: E */
    private boolean f29233E;

    /* JADX INFO: renamed from: F */
    private String f29234F;

    /* JADX INFO: renamed from: G */
    private C6339k f29235G;

    /* JADX INFO: renamed from: s */
    private C6913d f29236s;

    /* JADX INFO: renamed from: t */
    private ViewOnClickListenerC6912c f29237t;

    /* JADX INFO: renamed from: u */
    private AbstractC7079a f29238u;

    /* JADX INFO: renamed from: v */
    private boolean f29239v;

    /* JADX INFO: renamed from: w */
    private boolean f29240w;

    /* JADX INFO: renamed from: x */
    private final C5476q f29241x;

    /* JADX INFO: renamed from: y */
    private final C5568o f29242y;

    /* JADX INFO: renamed from: z */
    private final BNDynamicOverlay f29243z;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$b */
    public static final class C6330b extends AbstractRunnableC7425b {
        public C6330b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            BNMapController.getInstance().resetRouteDetailIndex();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$c */
    public static final class C6331c extends AbstractRunnableC7425b {
        public C6331c(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RGParkingLotListComponent.this.f29243z.cancelZoomBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
            RGParkingLotListComponent.this.f29243z.cancelZoom(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$e */
    public static final class C6333e extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f29246a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6333e(Bundle bundle, String str) {
            super(str);
            this.f29246a = bundle;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, this.f29246a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$f */
    public static final class C6334f extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f29248b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6334f(int i10, String str) {
            super(str);
            this.f29248b = i10;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6911b c6911bM36222R;
            C6911b c6911bM36222R2;
            ArrayList<C6910a> arrayListM36177b;
            RecyclerView recyclerViewM36224T;
            C6913d c6913d = RGParkingLotListComponent.this.f29236s;
            if (c6913d != null && (recyclerViewM36224T = c6913d.m36224T()) != null) {
                recyclerViewM36224T.scrollToPosition(this.f29248b);
            }
            C6913d c6913d2 = RGParkingLotListComponent.this.f29236s;
            C6910a c6910a = (c6913d2 == null || (c6911bM36222R2 = c6913d2.m36222R()) == null || (arrayListM36177b = c6911bM36222R2.m36177b()) == null) ? null : arrayListM36177b.get(this.f29248b);
            if (c6910a != null) {
                c6910a.m36163a(true);
            }
            C6913d c6913d3 = RGParkingLotListComponent.this.f29236s;
            if (c6913d3 != null && (c6911bM36222R = c6913d3.m36222R()) != null) {
                c6911bM36222R.notifyItemChanged(this.f29248b);
            }
            RGParkingLotListComponent.this.m30855f(this.f29248b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$g */
    public static final class C6335g extends AbstractRunnableC7425b {
        public C6335g(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (RouteGuideFSM.getInstance().isTopState(RGFSMTable.FsmState.DynamicLayer)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$h */
    public static final class C6336h extends AbstractC7079a {
        public C6336h() {
            super(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS);
        }

        @Override // com.baidu.navisdk.p159ui.util.AbstractC7079a
        public void onFinish() {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$k */
    public static final class C6339k extends AbstractRunnableC7425b {
        public C6339k(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(RGParkingLotListComponent.this.f29234F)) {
                RGParkingLotListComponent.this.f29243z.zoomIdsBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER, 3, BNMapController.getInstance().getZoomLevel(), RGParkingLotListComponent.this.f29234F);
            }
            BNMapController.getInstance().resetRouteDetailIndex();
        }
    }

    static {
        new C6329a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGParkingLotListComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f29241x = (C5476q) c5978b.m25968b(C5476q.class);
        this.f29242y = (C5568o) ((C5978b) this.f22320i).mo25969c(C5568o.class);
        this.f29243z = BNMapController.getDynamicOverlay();
        this.f29234F = "";
        this.f29235G = new C6339k("BNWorkerCenter::zoomCarAndPark");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m30810K() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "cancelZoomCarAndPark");
        }
        this.f29243z.cancelFocusAllBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        C7424a.m39136b(new C6330b("BNWorkerCenter::cancelZoomCarAndPark"), ErrorCode.ERROR_NO_NETWORK);
    }

    /* JADX INFO: renamed from: L */
    private final void m30812L() {
        C4338e.m19198E().m19241d();
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        C7411b.m39083r().mo21702a("38.0.21.1469", this.f29233E ? "0" : "1");
    }

    /* JADX INFO: renamed from: M */
    private final String m30813M() {
        C1014a0<C5863a> c1014a0M26581g;
        C5863a value;
        C4888d c4888dM28557a;
        C5476q c5476q = this.f29241x;
        if (c5476q == null || (c1014a0M26581g = c5476q.m26581g()) == null || (value = c1014a0M26581g.getValue()) == null || (c4888dM28557a = value.m28557a()) == null) {
            return null;
        }
        return c4888dM28557a.m22283f();
    }

    /* JADX INFO: renamed from: N */
    private final ArrayList<C4893i> m30815N() {
        C1014a0<C5863a> c1014a0M26581g;
        C5863a value;
        C4888d c4888dM28557a;
        ArrayList<C4893i> arrayList = new ArrayList<>();
        C5476q c5476q = this.f29241x;
        if (c5476q != null && (c1014a0M26581g = c5476q.m26581g()) != null && (value = c1014a0M26581g.getValue()) != null && (c4888dM28557a = value.m28557a()) != null) {
            arrayList.addAll(c4888dM28557a.m22278b());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O */
    private final String m30816O() {
        int i10;
        int i11;
        C1014a0<C5863a> c1014a0M26581g;
        C5863a value;
        C4888d c4888dM28557a;
        C5476q c5476q = this.f29241x;
        ArrayList<C4893i> arrayListM22278b = (c5476q == null || (c1014a0M26581g = c5476q.m26581g()) == null || (value = c1014a0M26581g.getValue()) == null || (c4888dM28557a = value.m28557a()) == null) ? null : c4888dM28557a.m22278b();
        int i12 = 0;
        if (arrayListM22278b != null) {
            int i13 = 0;
            i10 = 0;
            i11 = 0;
            for (C4893i c4893i : arrayListM22278b) {
                List<String> listM22322h = c4893i.m22322h();
                if (listM22322h == null || !listM22322h.isEmpty()) {
                    String str = c4893i.m22322h().get(0);
                    str.getClass();
                    if (C19614g0.m93895a0(str, "官方", false, 2, null)) {
                        i13 = 1;
                    } else {
                        String str2 = c4893i.m22322h().get(0);
                        str2.getClass();
                        if (C19614g0.m93895a0(str2, "违停", false, 2, null)) {
                            i10 = 2;
                        }
                    }
                }
                i11 = 4;
            }
            i12 = i13;
        } else {
            i10 = 0;
            i11 = 0;
        }
        return String.valueOf(i12 + i10 + i11);
    }

    /* JADX INFO: renamed from: P */
    private final void m30817P() {
        this.f29243z.clear(BNDynamicOverlay.Key.PANORAMA_TRANSHIP_LAYER);
        this.f29243z.hideAll(BNDynamicOverlay.Key.PANORAMA_TRANSHIP_LAYER);
    }

    /* JADX INFO: renamed from: Q */
    private final void m30818Q() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideParkingLotLayer --> isLayerShow = " + this.f29240w);
        }
        if (this.f29240w) {
            this.f29240w = false;
            this.f29243z.clear(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
            this.f29243z.cancelFocusAllBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
            this.f29243z.cancelZoomBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        }
    }

    /* JADX INFO: renamed from: R */
    private final void m30819R() {
        if (this.f29232D) {
            ViewOnClickListenerC6912c viewOnClickListenerC6912c = this.f29237t;
            if (viewOnClickListenerC6912c != null) {
                viewOnClickListenerC6912c.mo23851a();
                return;
            }
            return;
        }
        C6913d c6913d = this.f29236s;
        if (c6913d != null) {
            c6913d.mo23851a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    private final boolean m30820S() {
        if (((C5978b) m21129l()).m26178C() == 2 || ((C5978b) m21129l()).m26178C() == 3) {
            return false;
        }
        return C5032a.m23099b().m23105a("talos_switch_parklot_list", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    private final void m30821T() {
        ((C5978b) m21129l()).m20786j().m19141e("RGBucketGroupComponent").m19123a(1026).m19124a(Boolean.TRUE).m19126a();
    }

    /* JADX INFO: renamed from: U */
    private final void m30822U() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingLotListComponent", "startAutoHideTime: ");
        }
        AbstractC7079a abstractC7079a = this.f29238u;
        if (abstractC7079a != null) {
            abstractC7079a.cancel();
        }
        C6336h c6336h = new C6336h();
        this.f29238u = c6336h;
        c6336h.start();
    }

    /* JADX INFO: renamed from: V */
    private final void m30823V() {
        C4338e.m19198E().m19222a(new C4343a("为您推荐终点附近停车场，需要查看吗?", new C6337i()));
    }

    /* JADX INFO: renamed from: W */
    private final void m30824W() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingLotListComponent", "stopAutoHideTime: ");
        }
        AbstractC7079a abstractC7079a = this.f29238u;
        if (abstractC7079a != null) {
            abstractC7079a.cancel();
        }
        this.f29238u = null;
    }

    /* JADX INFO: renamed from: c */
    private final int m30849c(String str) {
        RecyclerView recyclerViewM36224T;
        RecyclerView recyclerViewM36224T2;
        C6913d c6913d = this.f29236s;
        RecyclerView.AbstractC1126h adapter = null;
        if (!(((c6913d == null || (recyclerViewM36224T2 = c6913d.m36224T()) == null) ? null : recyclerViewM36224T2.getAdapter()) instanceof C6911b)) {
            return -1;
        }
        C6913d c6913d2 = this.f29236s;
        if (c6913d2 != null && (recyclerViewM36224T = c6913d2.m36224T()) != null) {
            adapter = recyclerViewM36224T.getAdapter();
        }
        if (adapter == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.ParkingLotListAdapter");
            return 0;
        }
        ArrayList<C4893i> arrayListM36174a = ((C6911b) adapter).m36174a();
        int size = arrayListM36174a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (C15526s.m79938b(str, arrayListM36174a.get(i10).m22329o())) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    private final C4893i m30851d(String str) {
        C5476q c5476q;
        C1014a0<C5863a> c1014a0M26581g;
        C5863a value;
        C4888d c4888dM28557a;
        Object obj = null;
        if (TextUtils.isEmpty(str) || (c5476q = this.f29241x) == null || (c1014a0M26581g = c5476q.m26581g()) == null || (value = c1014a0M26581g.getValue()) == null || (c4888dM28557a = value.m28557a()) == null) {
            return null;
        }
        for (Object obj2 : c4888dM28557a.m22278b()) {
            C4893i c4893i = (C4893i) obj2;
            if (!TextUtils.isEmpty(c4893i.m22329o()) && c4893i.m22329o().equals(str)) {
                obj = obj2;
                break;
            }
        }
        return (C4893i) obj;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m30854e(String str) {
        C1014a0<C5863a> c1014a0M26581g;
        C5863a value;
        C4888d c4888dM28557a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f("isPoiInParkingLotList");
            enumC7268i.m38122e(this.f22318g, "isPoiInParkingLotList --> uid = " + str);
        }
        boolean z10 = false;
        if (str != null && str.length() != 0) {
            C5476q c5476q = this.f29241x;
            ArrayList<C4893i> arrayListM22278b = (c5476q == null || (c1014a0M26581g = c5476q.m26581g()) == null || (value = c1014a0M26581g.getValue()) == null || (c4888dM28557a = value.m28557a()) == null) ? null : c4888dM28557a.m22278b();
            if (arrayListM22278b != null) {
                Iterator<T> it = arrayListM22278b.iterator();
                while (it.hasNext()) {
                    if (C15526s.m79938b(str, ((C4893i) it.next()).m22329o())) {
                        z10 = true;
                    }
                }
            }
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "isPoiInParkingLotList --> isInList = " + z10);
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m30855f(int i10) {
        C6910a c6910a;
        C6911b c6911bM36222R;
        C6911b c6911bM36222R2;
        RecyclerView recyclerViewM36224T;
        RecyclerView.AbstractC1134p layoutManager;
        C6913d c6913d = this.f29236s;
        ArrayList<C6910a> arrayListM36177b = null;
        Integer numValueOf = (c6913d == null || (recyclerViewM36224T = c6913d.m36224T()) == null || (layoutManager = recyclerViewM36224T.getLayoutManager()) == null) ? null : Integer.valueOf(layoutManager.getItemCount());
        C6913d c6913d2 = this.f29236s;
        if (c6913d2 != null && (c6911bM36222R2 = c6913d2.m36222R()) != null) {
            arrayListM36177b = c6911bM36222R2.m36177b();
        }
        numValueOf.getClass();
        int iIntValue = numValueOf.intValue();
        for (int i11 = 0; i11 < iIntValue; i11++) {
            if (i11 != i10 && arrayListM36177b != null && (c6910a = arrayListM36177b.get(i11)) != null && c6910a.m36171i()) {
                arrayListM36177b.get(i11).m36163a(false);
                C6913d c6913d3 = this.f29236s;
                if (c6913d3 != null && (c6911bM36222R = c6913d3.m36222R()) != null) {
                    c6911bM36222R.notifyItemChanged(i11);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m30858g(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "zoomCarAndPark --> uid = " + str);
        }
        if (str == null || str.length() == 0) {
            m30810K();
            return;
        }
        this.f29234F = str;
        this.f29243z.zoomAll(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        this.f29243z.cancelFocusAllBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        this.f29243z.focusIdsBySid(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER, this.f29234F);
        C7424a.m39132a((AbstractRunnableC7425b) this.f29235G, ErrorCode.ERROR_NO_NETWORK, 200);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m30859h(int i10) {
        C1014a0<C5863a> c1014a0M26581g;
        C5863a value;
        C4888d c4888dM28557a;
        ArrayList<C4893i> arrayListM22278b;
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onItemNavToClick, index=" + i10);
        }
        if (!this.f29232D) {
            C6913d c6913d = this.f29236s;
            if (c6913d != null) {
                c6913d.m36234e(i10);
                return;
            }
            return;
        }
        C5476q c5476q = this.f29241x;
        if (c5476q == null || (c1014a0M26581g = c5476q.m26581g()) == null || (value = c1014a0M26581g.getValue()) == null || (c4888dM28557a = value.m28557a()) == null || (arrayListM22278b = c4888dM28557a.m22278b()) == null) {
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onItemNavToClick listSize=" + arrayListM22278b.size());
        }
        if (arrayListM22278b.size() > i10) {
            m30837a(arrayListM22278b.get(i10).m22329o(), (String) null);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) throws JSONException {
        C1014a0<C5863a> c1014a0M26581g;
        C5863a value;
        C4888d c4888dM28557a;
        ArrayList<C4893i> arrayListM22278b;
        C1014a0<C5863a> c1014a0M26581g2;
        C5863a value2;
        C4888d c4888dM28557a2;
        C1014a0<C5863a> c1014a0M26581g3;
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 1:
                Bundle bundle = (Bundle) c4323a.m19127a("paramA");
                boolean z10 = bundle.getBoolean("show_by_click", false);
                boolean z11 = bundle.getBoolean("call_by_xd", false);
                boolean z12 = bundle.getBoolean("isStringRec", false);
                String string = bundle.getString("uid", this.f29229A);
                this.f29231C = z10;
                this.f29233E = z12;
                m30838a(m30813M(), m30815N(), string, false, z10, z11, z12);
                return null;
            case 2:
                m30853e(true);
                return null;
            case 3:
                return C4330h.m19157a().m19159a(Boolean.valueOf(this.f29239v));
            case 4:
                C5476q c5476q = this.f29241x;
                if (c5476q != null && (c1014a0M26581g = c5476q.m26581g()) != null && (value = c1014a0M26581g.getValue()) != null && (c4888dM28557a = value.m28557a()) != null && (arrayListM22278b = c4888dM28557a.m22278b()) != null) {
                    m30844a(arrayListM22278b, true);
                }
                return null;
            case 5:
                C5476q c5476q2 = this.f29241x;
                if (c5476q2 != null && (c1014a0M26581g2 = c5476q2.m26581g()) != null && (value2 = c1014a0M26581g2.getValue()) != null && (c4888dM28557a2 = value2.m28557a()) != null && c4888dM28557a2.m22278b() != null) {
                    m30823V();
                }
                return null;
            case 6:
                C5476q c5476q3 = this.f29241x;
                m30827a((c5476q3 == null || (c1014a0M26581g3 = c5476q3.m26581g()) == null) ? null : c1014a0M26581g3.getValue());
                return null;
            case 7:
                m30817P();
                return null;
            case 8:
                return C4330h.m19157a().m19164b("ret", Boolean.valueOf(m30854e(c4323a.m19129a("uid", (String) null))));
            case 9:
                String str = (String) c4323a.m19127a("paramA");
                Boolean bool = (Boolean) c4323a.m19127a("paramB");
                bool.getClass();
                m30841a(str, bool.booleanValue());
                return null;
            case 10:
                m30837a((String) c4323a.m19127a("paramA"), (String) c4323a.m19127a("paramB"));
                return null;
            case 11:
                m30812L();
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGParkingLotListComponent";
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: x */
    public void mo28928x() {
        super.mo28928x();
        C6913d c6913d = this.f29236s;
        if (c6913d != null) {
            c6913d.mo23869h();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$a */
    public static final class C6329a {
        public /* synthetic */ C6329a(C15509j c15509j) {
            this();
        }

        private C6329a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$j */
    public static final class C6338j extends AbstractC4350h {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f29249c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RGParkingLotListComponent f29250d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ JSONArray f29251e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C15510j0<String> f29252f;

        public C6338j(boolean z10, RGParkingLotListComponent rGParkingLotListComponent, JSONArray jSONArray, C15510j0<String> c15510j0) {
            this.f29249c = z10;
            this.f29250d = rGParkingLotListComponent;
            this.f29251e = jSONArray;
            this.f29252f = c15510j0;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: a */
        public void mo19314a(String str, int i10) {
            super.mo19314a(str, i10);
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("smart park select");
            }
            C7411b.m39083r().mo21702a("38.0.21.1468", this.f29249c ? "1" : "0");
            this.f29250d.m30859h(i10);
            C4338e.m19198E().m19241d();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("smart park stop");
            }
            this.f29250d.m30853e(false);
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return this.f29250d.m30861a("park_intention", this.f29251e, "park_select", this.f29252f.f83335a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$d */
    public static final class C6332d implements C6911b.b {
        public C6332d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot.C6911b.b
        /* JADX INFO: renamed from: a */
        public void mo30863a(boolean z10, int i10, C4893i c4893i) {
            RecyclerView recyclerViewM36224T;
            C6913d c6913d = RGParkingLotListComponent.this.f29236s;
            if (c6913d != null && (recyclerViewM36224T = c6913d.m36224T()) != null) {
                recyclerViewM36224T.scrollToPosition(i10);
            }
            RGParkingLotListComponent rGParkingLotListComponent = RGParkingLotListComponent.this;
            if (z10) {
                rGParkingLotListComponent.f29229A = c4893i != null ? c4893i.m22329o() : null;
                RGParkingLotListComponent.this.m30855f(i10);
                RGParkingLotListComponent.this.m30858g(c4893i != null ? c4893i.m22329o() : null);
            } else {
                rGParkingLotListComponent.f29229A = null;
                RGParkingLotListComponent.this.m30810K();
            }
            RGParkingLotListComponent.this.m30845a(z10, i10);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot.C6911b.b
        /* JADX INFO: renamed from: a */
        public void mo30862a(C4893i c4893i) {
            RGParkingLotListComponent.this.m30837a(c4893i != null ? c4893i.m22329o() : null, (String) null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingLotListComponent$i */
    public static final class C6337i extends AbstractC4346d {
        @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
        /* JADX INFO: renamed from: a */
        public void mo19280a(String str, boolean z10) {
            super.mo19280a(str, z10);
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("startWeakXDQuery confirm = " + z10);
            }
            C4338e.m19198E().m19241d();
            if (z10) {
                Bundle bundle = new Bundle();
                bundle.putInt("key_type_show_views", 9);
                bundle.putBoolean("call_by_xd", true);
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
            }
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("startWeakXDQuery stop");
            }
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            interfaceC4353k.getClass();
            C4354a c4354aMo19328a = interfaceC4353k.mo19328a("park_recommend");
            c4354aMo19328a.getClass();
            return c4354aMo19328a;
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m30857g(int i10) {
        if (i10 < 0) {
            return;
        }
        C7424a.m39137c(new C6334f(i10, "BNWorkerCenter::onItemCardClick"));
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        ViewOnClickListenerC6912c viewOnClickListenerC6912c = this.f29237t;
        if (viewOnClickListenerC6912c != null) {
            viewOnClickListenerC6912c.m36216c(this.f29229A);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        C1014a0<C5863a> c1014a0M26581g;
        super.mo19426d();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingLotListComponent", "onCreate");
        }
        this.f29232D = m30820S();
        C5476q c5476q = this.f29241x;
        if (c5476q != null && (c1014a0M26581g = c5476q.m26581g()) != null) {
            c1014a0M26581g.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.park.component.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) throws JSONException {
                    RGParkingLotListComponent.m30832a(this.f29261a, (C5863a) obj);
                }
            });
        }
        C5568o c5568o = this.f29242y;
        if (c5568o != null) {
            c5568o.m27127e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.park.component.c
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGParkingLotListComponent.m30831a(this.f29262a, (C5474o.b) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        ViewOnClickListenerC6912c viewOnClickListenerC6912c = this.f29237t;
        if (viewOnClickListenerC6912c != null) {
            viewOnClickListenerC6912c.mo23857a(z10);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30856f(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        m30857g(m30849c(str));
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
        ViewOnClickListenerC6912c viewOnClickListenerC6912c = this.f29237t;
        if (viewOnClickListenerC6912c != null) {
            viewOnClickListenerC6912c.onPause();
        }
        ViewOnClickListenerC6912c viewOnClickListenerC6912c2 = this.f29237t;
        if (viewOnClickListenerC6912c2 != null) {
            viewOnClickListenerC6912c2.m36212R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final void m30853e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideParkingLotList");
            enumC7268i.m38125f("hideParkingLotList");
        }
        this.f29239v = false;
        C5568o c5568o = this.f29242y;
        C4749c<Boolean> c4749cM27129g = c5568o != null ? c5568o.m27129g() : null;
        if (c4749cM27129g != null) {
            c4749cM27129g.setValue(Boolean.FALSE);
        }
        this.f29229A = null;
        if (!this.f29231C && z10) {
            C4338e.m19198E().m19241d();
        }
        m30819R();
        m30810K();
        m30824W();
        m30821T();
        C7424a.m39136b(new C6331c("BNWorkerCenter::cancelZoomCarAndPark"), ErrorCode.ERROR_NO_NETWORK);
        C7424a.m39130a(this.f29235G);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingLotListComponent", "onDestroy");
        }
        super.mo19427e();
        m30824W();
        m30818Q();
        C7424a.m39130a(this.f29235G);
        this.f29236s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30832a(RGParkingLotListComponent rGParkingLotListComponent, C5863a c5863a) throws JSONException {
        rGParkingLotListComponent.getClass();
        if (c5863a != null) {
            if (c5863a.m28559c()) {
                C4888d c4888dM28557a = c5863a.m28557a();
                if (c4888dM28557a != null) {
                    rGParkingLotListComponent.m30826a(c4888dM28557a);
                    if (!rGParkingLotListComponent.f29239v) {
                        if (c4888dM28557a.m22286i() && !rGParkingLotListComponent.f29230B) {
                            rGParkingLotListComponent.f29230B = true;
                            rGParkingLotListComponent.f29229A = c4888dM28557a.m22278b().isEmpty() ? null : c4888dM28557a.m22278b().get(0).m22329o();
                            if (!c4888dM28557a.m22278b().isEmpty()) {
                                rGParkingLotListComponent.m30844a(c4888dM28557a.m22278b(), false);
                            }
                            Bundle bundle = new Bundle();
                            bundle.putString("uid", rGParkingLotListComponent.f29229A);
                            bundle.putInt("key_type_show_views", 9);
                            bundle.putBoolean("isStringRec", true);
                            C7424a.m39137c(new C6333e(bundle, "BNWorkerCenter::enterParkListState"));
                            rGParkingLotListComponent.m30817P();
                            C7411b.m39083r().m39089b("38.0.21.1462");
                        } else {
                            rGParkingLotListComponent.m30827a(c5863a);
                        }
                    } else {
                        ArrayList<C4893i> arrayListM22278b = c4888dM28557a.m22278b();
                        String str = rGParkingLotListComponent.f29229A;
                        rGParkingLotListComponent.m30843a(arrayListM22278b, str, str);
                        rGParkingLotListComponent.m30817P();
                    }
                    rGParkingLotListComponent.m30842a(c4888dM28557a.m22278b());
                    return;
                }
                return;
            }
            if (rGParkingLotListComponent.f29239v) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            }
            rGParkingLotListComponent.m30817P();
            rGParkingLotListComponent.m30818Q();
            return;
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        rGParkingLotListComponent.m30818Q();
        rGParkingLotListComponent.m30817P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30831a(RGParkingLotListComponent rGParkingLotListComponent, C5474o.b bVar) {
        C1014a0<C5863a> c1014a0M26581g;
        rGParkingLotListComponent.getClass();
        if (bVar.m26572c() != EnumC5850a.INVALID && bVar.m26572c() != EnumC5850a.D2) {
            rGParkingLotListComponent.m30817P();
        } else {
            C5476q c5476q = rGParkingLotListComponent.f29241x;
            rGParkingLotListComponent.m30827a((c5476q == null || (c1014a0M26581g = c5476q.m26581g()) == null) ? null : c1014a0M26581g.getValue());
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30842a(ArrayList<C4893i> arrayList) {
        ArrayList<C5245a> arrayList2 = new ArrayList<>();
        for (C4893i c4893i : arrayList) {
            String strM22325k = c4893i.m22325k();
            strM22325k.getClass();
            C7505c c7505cM22328n = c4893i.m22328n();
            c7505cM22328n.getClass();
            arrayList2.add(new C5245a(strM22325k, c7505cM22328n, c4893i.m22316b()));
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19991c(arrayList2);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30838a(String str, ArrayList<C4893i> arrayList, String str2, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        boolean z15;
        boolean z16;
        String str3 = this.f29229A;
        this.f29229A = str2;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str4 = this.f22318g;
            StringBuilder sb2 = new StringBuilder("showParkingLotList --> isShowing = ");
            sb2.append(this.f29239v);
            sb2.append(", title = ");
            sb2.append(str);
            sb2.append(", uid = ");
            sb2.append(str2);
            sb2.append(", lastUid = ");
            sb2.append(str3);
            sb2.append(", isConfigChange = ");
            sb2.append(z10);
            sb2.append(", isByClick = ");
            z14 = z11;
            sb2.append(z14);
            sb2.append(", isCallByXD = ");
            z15 = z12;
            sb2.append(z15);
            sb2.append(", isStrongRec = ");
            z16 = z13;
            sb2.append(z16);
            enumC7268i.m38122e(str4, sb2.toString());
            enumC7268i.m38106a(this.f22318g, "showParkingLotList", "dataList", arrayList);
            enumC7268i.m38125f("showParkingLotList");
        } else {
            z14 = z11;
            z15 = z12;
            z16 = z13;
        }
        if (this.f29239v) {
            m30843a(arrayList, str2, str3);
        } else {
            if (str2 == null || str2.length() == 0) {
                this.f29229A = !arrayList.isEmpty() ? arrayList.get(0).m22329o() : null;
            }
            m30840a(str, arrayList, z14, z15, this.f29229A, z16);
        }
        if (!z10) {
            m30822U();
        }
        m30858g(this.f29229A);
        this.f29239v = true;
        C5568o c5568o = this.f29242y;
        C4749c<Boolean> c4749cM27129g = c5568o != null ? c5568o.m27129g() : null;
        if (c4749cM27129g == null) {
            return;
        }
        c4749cM27129g.setValue(Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private final void m30840a(String str, ArrayList<C4893i> arrayList, boolean z10, boolean z11, String str2, boolean z12) {
        ((C5978b) this.f22320i).m20786j().m19141e("RGSaveParkComponent").m19123a(10002).m19126a();
        ((C5978b) this.f22320i).m20786j().m19141e("RGChargeStationListComponent").m19123a(2).m19126a();
        C6851a.m35113X1().m35282e(false);
        C5574q c5574q = (C5574q) ((C5978b) this.f22320i).mo25969c(C5574q.class);
        if (c5574q != null) {
            c5574q.m27142a(true);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingLotListComponent", "show");
        }
        C7411b.m39083r().mo21702a("38.0.21.1466", z12 ? "0" : "1");
        boolean zM37582a = C7050b.m37582a("parkingLotList", false);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingLotListComponent", "showParkingLotListView : exitHDNavi: " + zM37582a);
        }
        if (!this.f29232D) {
            if (this.f29236s == null) {
                m30839a(str, arrayList, z12);
            }
            C6913d c6913d = this.f29236s;
            if (c6913d != null) {
                c6913d.m36231a(arrayList);
            }
            C6913d c6913d2 = this.f29236s;
            if (c6913d2 != null) {
                C6913d.m36219a(c6913d2, false, null, 3, null);
            }
            C6913d c6913d3 = this.f29236s;
            if (c6913d3 != null) {
                c6913d3.m36233b(str);
            }
            C6913d c6913d4 = this.f29236s;
            if (c6913d4 != null) {
                c6913d4.mo23955g();
            }
            m30856f(str2);
        } else {
            if (this.f29237t == null) {
                C c10 = this.f22320i;
                c10.getClass();
                this.f29237t = new ViewOnClickListenerC6912c((C5978b) c10, this, ((C5978b) m21129l()).m29097S());
            }
            Bundle bundle = new Bundle();
            bundle.putString("uid", str2);
            ViewOnClickListenerC6912c viewOnClickListenerC6912c = this.f29237t;
            if (viewOnClickListenerC6912c != null) {
                viewOnClickListenerC6912c.mo23858a(bundle);
            }
        }
        C7411b.m39083r().m39087a("38.0.22.1627", ((C5978b) this.f22320i).m29091M(), z12 ? "0" : "1", m30816O());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private final void m30844a(ArrayList<C4893i> arrayList, boolean z10) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", arrayList.get(i10).m22325k());
            jSONArray.put(jSONObject);
        }
        C15510j0 c15510j0 = new C15510j0();
        c15510j0.f83335a = "";
        c15510j0.f83335a = z10 ? "为您找到以下停车场，是否切换" : "目的地停车场已满，推荐终点更多停车场，是否切换";
        C4338e.m19198E().m19222a(new C4343a((String) c15510j0.f83335a, new C6338j(z10, this, jSONArray, c15510j0), false));
    }

    /* JADX INFO: renamed from: a */
    public final C4354a m30861a(String str, JSONArray jSONArray, String str2, String str3) {
        str.getClass();
        jSONArray.getClass();
        str2.getClass();
        str3.getClass();
        C4354a c4354aM19336a = C6738a.m33897c().m19344c((Object) str).m19347d(jSONArray).m19354i(str2).m19336a(str3);
        C4982a.m22804a(c4354aM19336a);
        c4354aM19336a.getClass();
        return c4354aM19336a;
    }

    /* JADX INFO: renamed from: a */
    private final void m30826a(C4888d c4888d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showParkingLotLayer");
        }
        this.f29243z.clear(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        ArrayList<C4873b> arrayListM22274a = c4888d.m22274a();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38106a(this.f22318g, "showParkingLotLayer", "allRecPoiList", c4888d.m22278b());
        }
        if (arrayListM22274a.isEmpty()) {
            m30818Q();
            return;
        }
        this.f29240w = true;
        this.f29243z.setDataSet(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER, arrayListM22274a);
        this.f29243z.showAll(BNDynamicOverlay.Key.ACE_REC_PARK_LAYER);
        boolean z10 = false;
        for (C4873b c4873b : arrayListM22274a) {
            if (!z10 && (c4873b.m22035a() == 1805 || c4873b.m22035a() == 1808 || c4873b.m22035a() == 1811 || c4873b.m22035a() == 1814)) {
                z10 = true;
            }
        }
        C7411b.m39083r().mo21702a("38.0.21.1464", z10 ? "1" : "0");
    }

    /* JADX INFO: renamed from: a */
    private final void m30827a(C5863a c5863a) {
        C20221e0 c20221e0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showPanoramaTranShipLayer --> dataWrapper = " + c5863a);
        }
        this.f29243z.clear(BNDynamicOverlay.Key.PANORAMA_TRANSHIP_LAYER);
        if (C6936g.m36525g().m36530a()) {
            m30817P();
            return;
        }
        C5568o c5568o = this.f29242y;
        if (c5568o != null && c5568o.m27128f()) {
            m30817P();
            return;
        }
        if (c5863a != null) {
            if (c5863a.m28559c() && !this.f29239v) {
                C4888d c4888dM28557a = c5863a.m28557a();
                if (c4888dM28557a != null) {
                    ArrayList arrayList = new ArrayList();
                    C4873b c4873bM22285h = c4888dM28557a.m22285h();
                    if (c4873bM22285h != null) {
                        arrayList.add(c4873bM22285h);
                    }
                    C4873b c4873bM22284g = c4888dM28557a.m22284g();
                    if (c4873bM22284g != null) {
                        arrayList.add(c4873bM22284g);
                    }
                    this.f29243z.setDataSet(BNDynamicOverlay.Key.PANORAMA_TRANSHIP_LAYER, (List<C4873b>) arrayList);
                    this.f29243z.showAll(BNDynamicOverlay.Key.PANORAMA_TRANSHIP_LAYER);
                    c20221e0 = C20221e0.f100007a;
                } else {
                    c20221e0 = null;
                }
                if (c20221e0 == null) {
                    m30817P();
                    return;
                }
                return;
            }
            m30817P();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        C6911b c6911bM36222R;
        super.mo27504a(configuration);
        arrayListM36177b = null;
        ArrayList<C6910a> arrayListM36177b = null;
        if (!this.f29232D) {
            C6913d c6913d = this.f29236s;
            if (c6913d != null) {
                ViewGroup viewGroupM29097S = ((C5978b) m21129l()).m29097S();
                Integer numValueOf = configuration != null ? Integer.valueOf(configuration.orientation) : null;
                numValueOf.getClass();
                int iIntValue = numValueOf.intValue();
                C6913d c6913d2 = this.f29236s;
                if (c6913d2 != null && (c6911bM36222R = c6913d2.m36222R()) != null) {
                    arrayListM36177b = c6911bM36222R.m36177b();
                }
                c6913d.m36228a(viewGroupM29097S, iIntValue, arrayListM36177b);
                if (c6913d.mo23778f()) {
                    c6913d.mo23955g();
                } else {
                    c6913d.mo23851a();
                }
            }
        } else {
            ViewOnClickListenerC6912c viewOnClickListenerC6912c = this.f29237t;
            if (viewOnClickListenerC6912c != null) {
                ViewGroup viewGroupM29097S2 = ((C5978b) m21129l()).m29097S();
                Integer numValueOf2 = configuration != null ? Integer.valueOf(configuration.orientation) : null;
                numValueOf2.getClass();
                viewOnClickListenerC6912c.m36214b(viewGroupM29097S2, numValueOf2.intValue());
                if (viewOnClickListenerC6912c.mo23778f()) {
                    viewOnClickListenerC6912c.mo23955g();
                } else {
                    viewOnClickListenerC6912c.mo23851a();
                }
            }
        }
        if (this.f29239v) {
            m30858g(this.f29229A);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private final void m30839a(String str, ArrayList<C4893i> arrayList, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGParkingLotListComponent", "init");
        }
        C cM21129l = m21129l();
        cM21129l.getClass();
        C6913d c6913d = new C6913d((C5978b) cM21129l, ((C5978b) m21129l()).mo20774a(), ((C5978b) m21129l()).m29097S(), arrayList, z10, new C6332d(), null, 0, 192, null);
        this.f29236s = c6913d;
        c6913d.m36226a(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.park.component.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RGParkingLotListComponent.m30830a(this.f29260a, view);
            }
        });
        C6913d c6913d2 = this.f29236s;
        if (c6913d2 != null) {
            C6913d.m36219a(c6913d2, false, null, 3, null);
        }
        C6913d c6913d3 = this.f29236s;
        if (c6913d3 != null) {
            c6913d3.m36233b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30830a(RGParkingLotListComponent rGParkingLotListComponent, View view) {
        rGParkingLotListComponent.getClass();
        rGParkingLotListComponent.m30812L();
    }

    /* JADX INFO: renamed from: a */
    private final void m30841a(String str, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onCardItemClick uid=" + str + ", isChecked=" + z10);
        }
        C4893i c4893iM30851d = m30851d(str);
        if (c4893iM30851d == null) {
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onCardItemClick data=" + c4893iM30851d);
        }
        if (z10) {
            this.f29229A = str;
            m30858g(str);
        } else {
            this.f29229A = null;
            m30810K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30837a(String str, String str2) {
        RGRoutePlanFunc rGRoutePlanFunc;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "parkHere uid=" + str + " buttonText=" + str2);
        }
        if (str2 != null && str2.length() > 0 && C15526s.m79938b(str2, "当前终点")) {
            m30812L();
            return;
        }
        C4893i c4893iM30851d = m30851d(str);
        if (c4893iM30851d == null) {
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "parkHere data=" + c4893iM30851d);
        }
        C7411b.m39083r().mo21702a("38.0.21.1467", this.f29233E ? "0" : "1");
        C7411b c7411bM39083r = C7411b.m39083r();
        String strM29091M = ((C5978b) this.f22320i).m29091M();
        String strM30825a = m30825a(c4893iM30851d);
        String strM22329o = c4893iM30851d.m22329o();
        if (strM22329o == null) {
            strM22329o = "";
        }
        c7411bM39083r.m39087a("38.0.22.1628", strM29091M, strM30825a, strM22329o);
        RoutePlanNode routePlanNode = new RoutePlanNode();
        routePlanNode.setName(c4893iM30851d.m22325k());
        routePlanNode.setUID(c4893iM30851d.m22329o());
        routePlanNode.setGeoPoint(C7286r.m38257a(c4893iM30851d.m22328n()));
        routePlanNode.setFrom(2);
        routePlanNode.setNodeType(2);
        BNRoutePlaner.getInstance().m20503h(0);
        C6929b0.f33537E = 14;
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28235a(routePlanNode, 1, (Bundle) null);
        }
        C7424a.m39137c(new C6335g("BNWorkerCenter::parkHere"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30845a(boolean z10, int i10) {
        C6911b c6911bM36222R;
        C6913d c6913d = this.f29236s;
        ArrayList<C6910a> arrayListM36177b = (c6913d == null || (c6911bM36222R = c6913d.m36222R()) == null) ? null : c6911bM36222R.m36177b();
        C6910a c6910a = arrayListM36177b != null ? arrayListM36177b.get(i10) : null;
        if (c6910a != null) {
            c6910a.m36163a(z10);
        }
        if (!z10 || arrayListM36177b == null || arrayListM36177b.size() <= 0) {
            return;
        }
        int size = arrayListM36177b.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 != i10) {
                arrayListM36177b.get(i11).m36163a(false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30843a(ArrayList<C4893i> arrayList, String str, String str2) {
        C6911b c6911bM36222R;
        C6911b c6911bM36222R2;
        ArrayList<C4893i> arrayListM36174a;
        C6911b c6911bM36222R3;
        ArrayList<C4893i> arrayListM36174a2;
        ViewOnClickListenerC6912c viewOnClickListenerC6912c;
        if (this.f29232D) {
            ViewOnClickListenerC6912c viewOnClickListenerC6912c2 = this.f29237t;
            if (viewOnClickListenerC6912c2 != null) {
                viewOnClickListenerC6912c2.m36213S();
            }
            if (C15526s.m79938b(str, str2) || (viewOnClickListenerC6912c = this.f29237t) == null) {
                return;
            }
            viewOnClickListenerC6912c.m36217d(str);
            return;
        }
        C6913d c6913d = this.f29236s;
        if (c6913d != null && (c6911bM36222R3 = c6913d.m36222R()) != null && (arrayListM36174a2 = c6911bM36222R3.m36174a()) != null) {
            arrayListM36174a2.clear();
        }
        C6913d c6913d2 = this.f29236s;
        if (c6913d2 != null && (c6911bM36222R2 = c6913d2.m36222R()) != null && (arrayListM36174a = c6911bM36222R2.m36174a()) != null) {
            arrayListM36174a.addAll(arrayList);
        }
        C6913d c6913d3 = this.f29236s;
        if (c6913d3 != null && (c6911bM36222R = c6913d3.m36222R()) != null) {
            c6911bM36222R.notifyDataSetChanged();
        }
        m30856f(str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX INFO: renamed from: a */
    private final String m30825a(C4893i c4893i) {
        int i10;
        if (c4893i == null) {
            return "4";
        }
        List<String> listM22322h = c4893i.m22322h();
        int i11 = 1;
        int i12 = 0;
        if (listM22322h == null || !listM22322h.isEmpty()) {
            String str = c4893i.m22322h().get(0);
            str.getClass();
            if (C19614g0.m93895a0(str, "官方", false, 2, null)) {
                i10 = 0;
            } else {
                String str2 = c4893i.m22322h().get(0);
                str2.getClass();
                if (C19614g0.m93895a0(str2, "违停", false, 2, null)) {
                    i10 = 0;
                    i11 = 0;
                    i12 = 2;
                } else {
                    i10 = 4;
                    i11 = 0;
                }
            }
        } else {
            i10 = 4;
            i11 = 0;
        }
        String strValueOf = String.valueOf(i11 + i12 + i10);
        return strValueOf == null ? "4" : strValueOf;
    }
}
