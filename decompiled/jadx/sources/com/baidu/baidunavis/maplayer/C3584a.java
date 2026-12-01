package com.baidu.baidunavis.maplayer;

import com.baidu.mapframework.common.mapview.MapViewFactory;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.platform.comapi.map.EngineMsgListener;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapViewListener;
import com.baidu.platform.comapi.map.OnLongPressListener;
import com.baidu.platform.comapi.map.Overlay;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.baidunavis.maplayer.a */
/* JADX INFO: loaded from: classes.dex */
public class C3584a {

    /* JADX INFO: renamed from: e */
    private static final String f16457e = "a";

    /* JADX INFO: renamed from: a */
    private MapSurfaceView f16458a;

    /* JADX INFO: renamed from: b */
    private MapViewListener f16459b;

    /* JADX INFO: renamed from: c */
    private EngineMsgListener f16460c;

    /* JADX INFO: renamed from: d */
    private OnLongPressListener f16461d;

    /* JADX INFO: renamed from: com.baidu.baidunavis.maplayer.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C3584a f16462a = new C3584a();
    }

    private C3584a() {
        this.f16458a = null;
        m15516i();
    }

    /* JADX INFO: renamed from: h */
    public static C3584a m15515h() {
        return b.f16462a;
    }

    /* JADX INFO: renamed from: i */
    private void m15516i() {
        try {
            this.f16458a = MapViewFactory.getInstance().getMapView();
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.baidu.baidunavis.maplayer.c, com.baidu.platform.comapi.map.EngineMsgListener, com.baidu.platform.comapi.map.MapViewListener, com.baidu.platform.comapi.map.OnLongPressListener] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public void m15520a(InterfaceC3585b interfaceC3585b) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f16457e, "registerMapViewListener,mapViewEventListener:" + interfaceC3585b);
        }
        ?? c3586c = new C3586c();
        c3586c.m15533a(interfaceC3585b);
        if (m15517a() != null) {
            this.f16459b = m15517a().getMapViewListener();
            this.f16460c = m15517a().getIndoorMapListener();
            m15517a().setMapViewListener(c3586c);
            m15517a().setEngineMsgListener(c3586c);
            m15517a().setDoubleClickZoom(true);
            m15517a().setMapClickEnable(true);
        }
        MapSurfaceView mapSurfaceView = this.f16458a;
        if (mapSurfaceView != null) {
            this.f16461d = mapSurfaceView.getOnLongPressListener();
            this.f16458a.setOnLongPressListener(c3586c);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m15525b(Overlay overlay) {
        MapSurfaceView mapSurfaceView;
        if (overlay == null || (mapSurfaceView = this.f16458a) == null) {
            return;
        }
        mapSurfaceView.refresh(overlay);
    }

    /* JADX INFO: renamed from: c */
    public synchronized boolean m15527c(Overlay overlay) {
        if (overlay != null) {
            MapSurfaceView mapSurfaceView = this.f16458a;
            if (mapSurfaceView != null) {
                return mapSurfaceView.removeOverlay(overlay);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public int m15528d() {
        return m15517a() != null ? m15517a().getScreenHeight() : ScreenUtil.getInstance().getHeightPixels();
    }

    /* JADX INFO: renamed from: e */
    public int m15529e() {
        return m15517a() != null ? m15517a().getScreenWidth() : ScreenUtil.getInstance().getWidthPixels();
    }

    /* JADX INFO: renamed from: f */
    public float m15530f() {
        MapSurfaceView mapSurfaceView = this.f16458a;
        return mapSurfaceView == null ? LlmConfig.TEMPERATURE_MIN : mapSurfaceView.getZoomLevel();
    }

    /* JADX INFO: renamed from: g */
    public void m15531g() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f16457e, "unRegisterMapViewListener,getController():" + m15517a() + ",mMapViewListener:" + this.f16459b + ",mEngineMsgListener:" + this.f16460c);
        }
        if (m15517a() != null) {
            m15517a().setMapViewListener(this.f16459b);
            m15517a().setEngineMsgListener(this.f16460c);
            m15517a().setDoubleClickZoom(true);
            m15517a().setMapClickEnable(true);
        }
        MapSurfaceView mapSurfaceView = this.f16458a;
        if (mapSurfaceView != null) {
            mapSurfaceView.setOnLongPressListener(this.f16461d);
        }
    }

    /* JADX INFO: renamed from: b */
    public MapSurfaceView m15524b() {
        return this.f16458a;
    }

    /* JADX INFO: renamed from: c */
    public List<Overlay> m15526c() {
        MapSurfaceView mapSurfaceView = this.f16458a;
        if (mapSurfaceView == null) {
            return null;
        }
        return mapSurfaceView.getOverlays();
    }

    /* JADX INFO: renamed from: a */
    public MapController m15517a() {
        MapSurfaceView mapSurfaceView = this.f16458a;
        if (mapSurfaceView == null) {
            return null;
        }
        return mapSurfaceView.getController();
    }

    /* JADX INFO: renamed from: a */
    public synchronized Overlay m15518a(Class<?> cls) {
        MapSurfaceView mapSurfaceView = this.f16458a;
        if (mapSurfaceView == null) {
            return null;
        }
        return mapSurfaceView.getOverlay(cls);
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m15523a(Overlay overlay) {
        MapSurfaceView mapSurfaceView = this.f16458a;
        if (mapSurfaceView == null) {
            return false;
        }
        return mapSurfaceView.addOverlay(overlay);
    }

    /* JADX INFO: renamed from: a */
    public void m15522a(MapSurfaceView mapSurfaceView) {
        this.f16458a = mapSurfaceView;
    }

    /* JADX INFO: renamed from: a */
    public void m15519a(double d10, double d11, int i10) {
        if (m15517a() != null) {
            MapStatus mapStatus = m15517a().getMapStatus();
            mapStatus.centerPtX = d10;
            mapStatus.centerPtY = d11;
            m15521a(mapStatus, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15521a(MapStatus mapStatus, int i10) {
        MapSurfaceView mapSurfaceView = this.f16458a;
        if (mapSurfaceView != null) {
            mapSurfaceView.animateTo(mapStatus, i10);
        }
    }
}
