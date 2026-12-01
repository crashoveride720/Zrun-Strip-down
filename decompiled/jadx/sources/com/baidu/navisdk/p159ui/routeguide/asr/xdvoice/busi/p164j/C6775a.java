package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j;

import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.nplatform.comapi.MapItem;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6775a {

    /* JADX INFO: renamed from: e */
    private static volatile C6775a f32081e;

    /* JADX INFO: renamed from: a */
    private final BNDynamicOverlay f32082a = BNMapController.getDynamicOverlay();

    /* JADX INFO: renamed from: b */
    private final BNDynamicOverlay.OnClickListener f32083b = new a();

    /* JADX INFO: renamed from: c */
    private b f32084c;

    /* JADX INFO: renamed from: d */
    private List<C4873b> f32085d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.a$a */
    public class a implements BNDynamicOverlay.OnClickListener {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay.OnClickListener
        public void onClicked(int i10, int i11, String str, MapItem mapItem) {
            C6775a.this.m34121a(i10, i11, str, mapItem);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo34132a(String str);
    }

    private C6775a() {
    }

    /* JADX INFO: renamed from: c */
    public static C6775a m34123c() {
        if (f32081e == null) {
            synchronized (C6775a.class) {
                try {
                    if (f32081e == null) {
                        f32081e = new C6775a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32081e;
    }

    /* JADX INFO: renamed from: d */
    private void m34124d() {
        this.f32082a.clear(BNDynamicOverlay.Key.J_POI_LAYER);
        this.f32082a.cancelFocusAll(BNDynamicOverlay.Key.J_POI_LAYER);
        this.f32082a.cancelZoom(BNDynamicOverlay.Key.J_POI_LAYER);
        this.f32082a.hideAll(BNDynamicOverlay.Key.J_POI_LAYER);
    }

    /* JADX INFO: renamed from: a */
    public void m34130a(long[] jArr, int[] iArr) {
        Bundle bundle = new Bundle();
        bundle.putInt("key_type_show_views", 7);
        if (C6938i.m36542u().m36568l()) {
            C6784b.m34169g0().m34249z();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
        }
        if (RouteGuideFSM.getInstance().isTopState(RGFSMTable.FsmState.BrowseMap)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        }
        bundle.putLongArray("JAsrDynamicLayer_ids", jArr);
        bundle.putIntArray("JAsrDynamicLayer_extras", iArr);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m34131b() {
        m34124d();
        this.f32082a.removeClickedListener(this.f32083b);
    }

    /* JADX INFO: renamed from: a */
    public void m34125a() {
        this.f32082a.addClickedListener(this.f32083b);
    }

    /* JADX INFO: renamed from: a */
    public void m34126a(Bundle bundle) {
        this.f32082a.clear(BNDynamicOverlay.Key.J_POI_LAYER);
        List<C4873b> list = this.f32085d;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f32082a.setDataSet(BNDynamicOverlay.Key.J_POI_LAYER, this.f32085d);
        this.f32082a.showAll(BNDynamicOverlay.Key.J_POI_LAYER);
        int[] intArray = bundle.getIntArray("JAsrDynamicLayer_extras");
        long[] longArray = bundle.getLongArray("JAsrDynamicLayer_ids");
        if (intArray == null && longArray == null) {
            this.f32082a.zoomAll(BNDynamicOverlay.Key.J_POI_LAYER, 3, 14);
        } else {
            this.f32082a.zoom(BNDynamicOverlay.Key.J_POI_LAYER, 3, longArray, intArray, 3, 14);
        }
        BNMapController.getInstance().resetRouteDetailIndex();
    }

    /* JADX INFO: renamed from: a */
    public void m34127a(C4873b c4873b) {
        this.f32082a.cancelFocusAll(BNDynamicOverlay.Key.J_POI_LAYER);
        if (c4873b != null) {
            this.f32082a.focusIds(BNDynamicOverlay.Key.J_POI_LAYER, c4873b.f23040a);
            b bVar = this.f32084c;
            if (bVar != null) {
                bVar.mo34132a(c4873b.f23041b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34121a(int i10, int i11, String str, MapItem mapItem) {
        if (i10 != 981) {
            return;
        }
        for (C4873b c4873b : this.f32085d) {
            if (c4873b.f23040a == i11) {
                m34127a(c4873b);
            }
        }
        c4873b = null;
        m34127a(c4873b);
    }

    /* JADX INFO: renamed from: a */
    public void m34128a(b bVar) {
        this.f32084c = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m34129a(List<C4873b> list) {
        this.f32085d = list;
    }
}
