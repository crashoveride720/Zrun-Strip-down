package com.baidu.navisdk.pronavi.p139hd;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.NaviMapGestureAdapter;
import com.baidu.platform.comapi.map.NaviMapViewListener;
import com.baidu.platform.comapi.map.SimpleGestureAdapter;
import kotlin.jvm.internal.C15509j;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGHDMapGestureManager {

    /* JADX INFO: renamed from: a */
    private final MapTextureView f27251a;

    /* JADX INFO: renamed from: b */
    private final MapController f27252b;

    /* JADX INFO: renamed from: c */
    private final Context f27253c;

    /* JADX INFO: renamed from: d */
    private boolean f27254d;

    /* JADX INFO: renamed from: e */
    private OnMapActionCallback f27255e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27256f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f27257g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC20227i f27258h;

    /* JADX INFO: renamed from: i */
    private NaviMapGestureAdapter f27259i;

    public static final class HDSimpleGestureAdapter extends SimpleGestureAdapter {
        @Override // com.baidu.platform.comapi.map.SimpleGestureAdapter, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            motionEvent.getClass();
            return false;
        }
    }

    public interface OnMapActionCallback {
        void onAction(int i10);
    }

    static {
        new Companion(null);
    }

    public RGHDMapGestureManager(MapTextureView mapTextureView, MapController mapController, Context context) {
        mapTextureView.getClass();
        mapController.getClass();
        context.getClass();
        this.f27251a = mapTextureView;
        this.f27252b = mapController;
        this.f27253c = context;
        this.f27254d = true;
        this.f27256f = C20228j.m95603a(RGHDMapGestureManager$simpleGestureAdapter$2.INSTANCE);
        this.f27257g = C20228j.m95603a(new RGHDMapGestureManager$gestureDetector$2(this));
        this.f27258h = C20228j.m95603a(new RGHDMapGestureManager$naviMapViewListener$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m27403a(int i10, Object obj) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDMapGesture", "onAction: actionType --> " + i10 + ',' + this.f27254d);
        }
        OnMapActionCallback onMapActionCallback = this.f27255e;
        if (onMapActionCallback != null) {
            onMapActionCallback.onAction(i10);
        }
        if (this.f27254d) {
            return;
        }
        switch (i10) {
            case 513:
                BNMapController.getInstance().handleDoubleTouch(null);
                break;
            case 514:
                BNMapController.getInstance().handleSingleTouch(null);
                break;
            case 515:
                BNMapController.getInstance().notifyMapObservers(2, 515, null);
                break;
            case 516:
                C4591b.m20535f().m20553d("td");
                BNMapController.getInstance().notifyMapObservers(2, 516, null);
                break;
            case 517:
                C4591b.m20535f().m20553d("dc");
                BNMapController.getInstance().notifyMapObservers(2, 517, obj);
                break;
            case 518:
                BNMapController.getInstance().notifyMapObservers(2, 518, null);
                break;
            case 520:
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MAP_MOVE);
                break;
            case 521:
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MAP_MOVE);
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    private final GestureDetector m27409c() {
        return (GestureDetector) this.f27257g.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final NaviMapViewListener m27410d() {
        return (NaviMapViewListener) this.f27258h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final SimpleGestureAdapter m27411e() {
        return (SimpleGestureAdapter) this.f27256f.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final void m27415b() {
        MapController mapController = this.f27252b;
        if (mapController != null) {
            mapController.setNaviMapViewListener(null);
        }
        m27411e().removeSimpleOnGestureListener(this.f27259i);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27414a(boolean z10) {
        this.f27254d = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m27413a(OnMapActionCallback onMapActionCallback) {
        this.f27255e = onMapActionCallback;
    }

    /* JADX INFO: renamed from: a */
    public final void m27412a() {
        m27411e().setMapController(this.f27252b);
        this.f27252b.setNaviMapViewListener(m27410d());
        if (this.f27259i != null) {
            m27411e().removeSimpleOnGestureListener(this.f27259i);
        } else {
            NaviMapGestureAdapter naviMapGestureAdapter = new NaviMapGestureAdapter();
            this.f27259i = naviMapGestureAdapter;
            naviMapGestureAdapter.setMapController(this.f27252b);
        }
        m27411e().addSimpleOnGestureListener(this.f27259i);
        MapTextureView mapTextureView = this.f27251a;
        if (mapTextureView != null) {
            mapTextureView.setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.navisdk.pronavi.hd.e
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return RGHDMapGestureManager.m27406a(this.f27282a, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m27406a(RGHDMapGestureManager rGHDMapGestureManager, View view, MotionEvent motionEvent) {
        rGHDMapGestureManager.getClass();
        view.getClass();
        motionEvent.getClass();
        return rGHDMapGestureManager.m27405a(view, motionEvent);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m27405a(View view, MotionEvent motionEvent) {
        MapStatus mapStatus = this.f27252b.getMapStatus();
        mapStatus.getClass();
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int x10 = (int) motionEvent.getX(i10);
            int y10 = (int) motionEvent.getY(i10);
            MapStatus.WinRound winRound = mapStatus.winRound;
            if (x10 < winRound.left || x10 > winRound.right || y10 < winRound.top || y10 > winRound.bottom) {
                return false;
            }
        }
        try {
            if (m27409c().onTouchEvent(motionEvent)) {
                return true;
            }
            this.f27252b.handleTouchEvent(motionEvent);
        } catch (Exception unused) {
        }
        return true;
    }
}
