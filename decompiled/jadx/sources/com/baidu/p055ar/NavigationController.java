package com.baidu.p055ar;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLSurfaceView;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.arrender.Texture;
import com.baidu.p055ar.baidumap.CaseStateListener;
import com.baidu.p055ar.baidumap.MapDuMix;
import com.baidu.p055ar.baidumap.MapDuMixCallback;
import com.baidu.p055ar.baidumap.MapDuMixParams;
import com.baidu.p055ar.baidumap.bean.CommandDate;
import com.baidu.p055ar.baidumap.bean.CommandType;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.p055ar.bean.ARCameraInputSize;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.bean.DuMixARConfig;
import com.baidu.p055ar.bean.NavigationNpc;
import com.baidu.p055ar.camera.CameraManager;
import com.baidu.p055ar.content.ARResourceManager;
import com.baidu.p055ar.lua.LuaMsgListener;
import com.baidu.p055ar.marker.IMakerAxisCallback;
import com.baidu.p055ar.marker.IMarkerLocationTimeCallBack;
import com.baidu.p055ar.marker.IMarkerStateListener;
import com.baidu.p055ar.marker.OnCoordinateBoundListener;
import com.baidu.p055ar.marker.OnEulerAngleCallback;
import com.baidu.p055ar.marker.OnTrackerSessionCallback;
import com.baidu.p055ar.marker.PositioningModuleAddListener;
import com.baidu.p055ar.marker.model.Segments;
import com.baidu.p055ar.marker.model.TranslationPrior;
import com.baidu.p055ar.photo.PhotoCallback;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.baidu.p055ar.util.DeviceSupportAbility;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NavigationController implements OnFrmeTrackingStateCallback, CaseStateListener, InterfaceC3145fx, C3258k.a, LuaMsgListener {

    /* JADX INFO: renamed from: cJ */
    private static Map<NavigationType, ARCameraInputSize> f13798cJ;

    /* JADX INFO: renamed from: cE */
    private String f13801cE;

    /* JADX INFO: renamed from: cL */
    private boolean f13803cL;

    /* JADX INFO: renamed from: cN */
    private C2922a f13805cN;

    /* JADX INFO: renamed from: cO */
    private C3258k f13806cO;

    /* JADX INFO: renamed from: cP */
    private OnEulerAngleCallback f13807cP;

    /* JADX INFO: renamed from: cQ */
    private VpasManager f13808cQ;

    /* JADX INFO: renamed from: cR */
    private IMarkerLocationTimeCallBack f13809cR;

    /* JADX INFO: renamed from: cT */
    private boolean f13811cT;

    /* JADX INFO: renamed from: cU */
    private boolean f13812cU;

    /* JADX INFO: renamed from: cV */
    private boolean f13813cV;

    /* JADX INFO: renamed from: cW */
    private boolean f13814cW;

    /* JADX INFO: renamed from: cY */
    private OnFrmeTrackingStateCallback f13816cY;

    /* JADX INFO: renamed from: cZ */
    private OnReciveLatLngFormLuaListener f13817cZ;

    /* JADX INFO: renamed from: d */
    private GLSurfaceView f13818d;

    /* JADX INFO: renamed from: dA */
    private long f13819dA;

    /* JADX INFO: renamed from: dB */
    private boolean f13820dB;

    /* JADX INFO: renamed from: dC */
    private long f13821dC;

    /* JADX INFO: renamed from: dF */
    private List<double[]> f13824dF;

    /* JADX INFO: renamed from: dG */
    private C3202i f13825dG;

    /* JADX INFO: renamed from: dI */
    private TranslationPrior f13827dI;

    /* JADX INFO: renamed from: da */
    private OnReciveCrossStreetFormLuaListener f13830da;

    /* JADX INFO: renamed from: db */
    private OnReciveTunnelFormLuaListener f13831db;

    /* JADX INFO: renamed from: dc */
    private OnReciveFootBridgeFormLuaListener f13832dc;

    /* JADX INFO: renamed from: dd */
    private OnReciveLuaListener f13833dd;

    /* JADX INFO: renamed from: de */
    private OnSetupComplete f13834de;

    /* JADX INFO: renamed from: df */
    private OnCoordinateBoundListener f13835df;

    /* JADX INFO: renamed from: dg */
    private OnRecive2DMapPlaneListener f13836dg;

    /* JADX INFO: renamed from: dh */
    private OnReciveShakeListener f13837dh;

    /* JADX INFO: renamed from: di */
    private float[] f13838di;

    /* JADX INFO: renamed from: dj */
    private int f13839dj;

    /* JADX INFO: renamed from: dk */
    private long f13840dk;

    /* JADX INFO: renamed from: dl */
    private boolean f13841dl;

    /* JADX INFO: renamed from: dm */
    private boolean f13842dm;

    /* JADX INFO: renamed from: dn */
    private boolean f13843dn;

    /* JADX INFO: renamed from: do */
    private boolean f13844do;

    /* JADX INFO: renamed from: dq */
    private int f13846dq;

    /* JADX INFO: renamed from: dr */
    private NavigationType f13847dr;

    /* JADX INFO: renamed from: ds */
    private PositioningModuleAddListener f13848ds;

    /* JADX INFO: renamed from: du */
    private boolean f13850du;

    /* JADX INFO: renamed from: dv */
    private C3261kc f13851dv;

    /* JADX INFO: renamed from: dw */
    private ImageView f13852dw;

    /* JADX INFO: renamed from: dx */
    private TextView f13853dx;

    /* JADX INFO: renamed from: dy */
    private boolean f13854dy;

    /* JADX INFO: renamed from: dz */
    private InterfaceC2921a f13855dz;
    private boolean isNight;

    /* JADX INFO: renamed from: l */
    private MapDuMix f13856l;
    private Context mContext;
    public IMakerAxisCallback mIMakerAxisZCallback;
    public IMarkerStateListener mIMarkerStateListener;

    /* JADX INFO: renamed from: cK */
    private int f13802cK = 0;

    /* JADX INFO: renamed from: cM */
    private int f13804cM = -1;

    /* JADX INFO: renamed from: p */
    private MapDuMixParams f13857p = new MapDuMixParams();
    public boolean mMapDuMixSetuped = false;

    /* JADX INFO: renamed from: cB */
    private int f13799cB = 1280;

    /* JADX INFO: renamed from: cC */
    private int f13800cC = CameraManager.DEFAULTHEIGHT;

    /* JADX INFO: renamed from: cS */
    private int f13810cS = 1;

    /* JADX INFO: renamed from: cX */
    private List<Segments> f13815cX = new ArrayList();

    /* JADX INFO: renamed from: dp */
    private int f13845dp = -1;

    /* JADX INFO: renamed from: dt */
    private C3358nm f13849dt = null;

    /* JADX INFO: renamed from: dD */
    private boolean f13822dD = true;

    /* JADX INFO: renamed from: dE */
    private boolean f13823dE = true;

    /* JADX INFO: renamed from: dH */
    private boolean f13826dH = false;

    /* JADX INFO: renamed from: dJ */
    private boolean f13828dJ = true;

    /* JADX INFO: renamed from: dK */
    private long f13829dK = System.currentTimeMillis();

    /* JADX INFO: renamed from: com.baidu.ar.NavigationController$a */
    public interface InterfaceC2921a {
    }

    static {
        HashMap map = new HashMap();
        f13798cJ = map;
        map.put(NavigationType.ARCore, new ARCameraInputSize(1280, CameraManager.DEFAULTHEIGHT));
        f13798cJ.put(NavigationType.AREngine, new ARCameraInputSize(1440, ScreenUtil.DEFAULT_WIDTH));
        f13798cJ.put(NavigationType.ARIMU, new ARCameraInputSize(1280, CameraManager.DEFAULTHEIGHT));
        f13798cJ.put(NavigationType.ARPedometer, new ARCameraInputSize(1280, CameraManager.DEFAULTHEIGHT));
        f13798cJ.put(NavigationType.None, new ARCameraInputSize(1280, CameraManager.DEFAULTHEIGHT));
    }

    /* JADX INFO: renamed from: a */
    private void m12777a(Texture texture, SurfaceTexture surfaceTexture, int i10, int i11) {
        this.f13857p.setShareContext(EGL14.eglGetCurrentContext());
        this.f13857p.setUseTextureIO(true);
        DuMixInput duMixInput = new DuMixInput(texture, this.f13799cB, this.f13800cC);
        duMixInput.setCameraInput(true);
        duMixInput.setFrontCamera(false);
        surfaceTexture.setOnFrameAvailableListener(this.f13805cN);
        DuMixOutput duMixOutput = new DuMixOutput(surfaceTexture, i10, i11);
        getMapDuMixInstance();
        this.f13856l.addFrameRenderListener(this.f13805cN);
        this.f13856l.setup(duMixInput, duMixOutput, createMapDuMixCallback());
        this.f13856l.addLuaMsgListener(this);
    }

    /* JADX INFO: renamed from: aa */
    private void m12778aa() {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            mapDuMix.release();
            this.f13856l = null;
        }
    }

    /* JADX INFO: renamed from: ad */
    private void m12779ad() {
        MapDuMix mapDuMix;
        if (!this.mMapDuMixSetuped || this.f13815cX.size() <= 0 || (mapDuMix = this.f13856l) == null || !this.f13850du) {
            return;
        }
        mapDuMix.getMarkerManager().postNavigationRoute(this.f13815cX);
    }

    /* JADX INFO: renamed from: ae */
    private void m12780ae() {
        PositioningModuleAddListener positioningModuleAddListener = this.f13848ds;
        if (positioningModuleAddListener == null || this.f13814cW || !this.f13850du) {
            return;
        }
        boolean z10 = this.f13811cT && this.f13812cU && this.f13813cV;
        this.f13814cW = z10;
        if (z10) {
            positioningModuleAddListener.addPositioningResult(z10);
        }
    }

    /* JADX INFO: renamed from: af */
    private void m12781af() {
        this.f13814cW = false;
        this.f13813cV = false;
    }

    /* JADX INFO: renamed from: ag */
    private void m12782ag() {
        if (this.f13804cM == 4 && this.f13856l != null && this.f13803cL) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", NavigationLuaField.NAVI_LUA_NAVIGATION_VPAS_MSG);
            HashMap map2 = new HashMap();
            map2.put(NavigationLuaField.NAVI_LUA_LAUNCH_NAVI_MODE_MSG, 1);
            map.put("event_data", map2);
            this.f13856l.sendMsg2Lua(map);
        }
    }

    /* JADX INFO: renamed from: ah */
    private void m12783ah() {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14448gY();
        }
        this.f13856l.getMarkerManager().createSession();
    }

    /* JADX INFO: renamed from: ai */
    private void m12784ai() {
        if (this.f13856l == null || !this.f13803cL) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", NavigationLuaField.NAVI_LUA_NPC_RUNTIME_STATE_UPDATE_MSG);
        map.put("event_data", NavigationLuaField.NAVI_LUA_NPC_LAUNCH_TIME);
        this.f13856l.sendMsg2Lua(map);
    }

    /* JADX INFO: renamed from: c */
    private void m12789c(boolean z10) {
        this.f13811cT = z10;
        m12780ae();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m12791d(boolean z10) {
        this.f13812cU = z10;
        m12780ae();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m12793e(boolean z10) {
        this.f13813cV = z10;
        m12780ae();
    }

    /* JADX INFO: renamed from: f */
    private void m12794f(boolean z10) {
        if (this.f13856l == null || !this.f13803cL) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", NavigationLuaField.NAVI_LUA_NPC_LAUNCH_STATE_UPDATE_MSG);
        HashMap map2 = new HashMap();
        map2.put(NavigationLuaField.NAVI_LUA_NPC_LAUNCH_STATE, z10 ? NavigationLuaField.NAVI_LUA_NPC_FIRST_LAUNCH : NavigationLuaField.NAVI_LUA_NPC_RE_LAUNCH);
        map.put("event_data", map2);
        this.f13856l.sendMsg2Lua(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startMarker() {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            mapDuMix.startMarker();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopMarker() {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            mapDuMix.stopMarker();
        }
    }

    public void choseFloor() {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.choseFloor();
        }
    }

    public void clearCase() {
        IMarkerStateListener iMarkerStateListener;
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            this.f13803cL = false;
            mapDuMix.clearCase();
            this.f13819dA = System.currentTimeMillis();
            this.f13854dy = false;
            if (this.f13804cM != 4 || (iMarkerStateListener = this.mIMarkerStateListener) == null) {
                return;
            }
            iMarkerStateListener.onCoordinateResult(-1, null);
        }
    }

    public void clearNavigationRoute() {
        C3264kf.m14458b("DuMixController", "clearNavigationRoute");
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            mapDuMix.getMarkerManager().clearNavigationRoute();
        } else {
            Log.e("DuMixController", "clearNavigationRoute mMapDuMix = null");
        }
    }

    public float[] convertLatLngFromPosition(float f10, float f11) {
        return this.f13856l.getMarkerManager().convertLatLngFromPosition(f10, f11);
    }

    public float[] convertPositionFromLatlng(float[] fArr) {
        return this.f13856l.getMarkerManager().convertPositionFromLatlng(fArr);
    }

    public ViewGroup createGLSurfaceViewWithSize(Context context, NavigationType navigationType, boolean z10) {
        boolean z11;
        C3264kf.m14458b("DuMixController", "createGLSurfaceViewWithSize()");
        if (context == null) {
            Log.e("DuMixController", "createGLSurfaceViewWithContext error!!");
            return null;
        }
        C3348nc.m14763iF();
        this.f13819dA = System.currentTimeMillis();
        this.f13850du = z10;
        this.f13847dr = navigationType;
        if (f13798cJ.containsKey(navigationType)) {
            this.f13799cB = f13798cJ.get(navigationType).getWidth();
            this.f13800cC = f13798cJ.get(navigationType).getHeight();
        }
        ViewGroup viewGroup = (ViewGroup) View.inflate(context, C3594R.layout.bdar_vpas_ui, null);
        this.mContext = context;
        this.f13818d = (GLSurfaceView) viewGroup.findViewById(C3594R.id.bdar_surface);
        DuMixARConfig.setAppId("6");
        DuMixARConfig.setAPIKey("43fb0bbd611ce4bff83ab5688bb2e0d1");
        DuMixARConfig.setSecretKey("");
        this.f13818d.setEGLContextClientVersion(2);
        if (navigationType == NavigationType.ARCore || navigationType == NavigationType.AREngine) {
            C3258k c3258k = new C3258k();
            this.f13806cO = c3258k;
            c3258k.m14348a(this);
            this.f13806cO.m14349b(this.f13799cB, this.f13800cC);
            this.f13818d.setRenderer(this.f13806cO);
            this.f13818d.setRenderMode(0);
            C2922a c2922a = new C2922a();
            this.f13805cN = c2922a;
            z11 = z10;
            c2922a.m12811a(this.mContext, this.f13799cB, this.f13800cC, navigationType, z11);
            this.f13805cN.m12812a(this.f13818d);
            this.f13805cN.setTrackingStateCallback(this);
            this.f13844do = true;
        } else {
            if (navigationType == NavigationType.ARIMU || navigationType == NavigationType.ARPedometer) {
                if (this.f13825dG == null) {
                    this.f13825dG = new C3202i(this.mContext, this.f13856l, this);
                }
                this.f13825dG.m14104b(this.f13799cB, this.f13800cC);
                this.f13825dG.m14102a(this.f13818d, this.f13857p, new C3202i.a() { // from class: com.baidu.ar.NavigationController.5
                    @Override // com.baidu.p055ar.C3202i.a
                    /* JADX INFO: renamed from: a */
                    public void mo12806a(MapDuMix mapDuMix) {
                        NavigationController.this.f13856l = mapDuMix;
                    }
                });
            }
            z11 = z10;
        }
        this.f13852dw = (ImageView) viewGroup.findViewById(C3594R.id.bdar_image_close);
        TextView textView = (TextView) viewGroup.findViewById(C3594R.id.bdar_txt_center);
        this.f13853dx = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.ar.NavigationController.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NavigationController.this.f13856l.resume();
            }
        });
        if (this.f13851dv == null) {
            C3261kc c3261kcM14371a = C3261kc.m14371a(context, viewGroup, z11);
            this.f13851dv = c3261kcM14371a;
            c3261kcM14371a.m14432a(new View.OnClickListener() { // from class: com.baidu.ar.NavigationController.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (NavigationController.this.f13856l == null || NavigationController.this.f13856l.getMarkerManager() == null) {
                        return;
                    }
                    NavigationController.this.f13856l.getMarkerManager().createSession();
                }
            });
            this.f13851dv.m14438b(new View.OnClickListener() { // from class: com.baidu.ar.NavigationController.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (NavigationController.this.f13856l == null || NavigationController.this.f13856l.getMarkerManager() == null) {
                        return;
                    }
                    NavigationController.this.f13856l.getMarkerManager().createSession();
                }
            });
            this.f13851dv.m14433a(new InterfaceC3259ka() { // from class: com.baidu.ar.NavigationController.9
            });
        }
        return viewGroup;
    }

    public MapDuMixCallback createMapDuMixCallback() {
        return new MapDuMixCallback() { // from class: com.baidu.ar.NavigationController.10
            @Override // com.baidu.p055ar.baidumap.MapDuMixCallback
            public void onError() {
            }

            @Override // com.baidu.p055ar.baidumap.MapDuMixCallback
            public void onRelease(boolean z10) {
                NavigationController.this.stopMarker();
            }

            @Override // com.baidu.p055ar.baidumap.MapDuMixCallback
            public void onSetup(boolean z10, DuMixInput duMixInput, DuMixOutput duMixOutput) {
                C3264kf.m14459c("DuMixController", "MapDuMixCallback onSetup() result = " + z10);
                NavigationController.this.startMarker();
                NavigationController navigationController = NavigationController.this;
                navigationController.mMapDuMixSetuped = true;
                if (navigationController.f13856l == null || duMixInput == null) {
                    Log.e("DuMixController", "onSetup mMapDuMix = null");
                    return;
                }
                NavigationController.this.f13856l.setCaseStateListener(NavigationController.this);
                NavigationController.this.f13856l.getMarkerManager().setMarkerARSetupCallback(new InterfaceC3147fz() { // from class: com.baidu.ar.NavigationController.10.1
                    @Override // com.baidu.p055ar.InterfaceC3147fz
                    /* JADX INFO: renamed from: aj */
                    public void mo12805aj() {
                        if (NavigationController.this.f13834de != null) {
                            NavigationController.this.f13834de.onSetup();
                        }
                        if (NavigationController.this.f13835df != null) {
                            NavigationController.this.f13856l.getMarkerManager().setCoordinateBoundListener(NavigationController.this.f13835df);
                        }
                        if (NavigationController.this.f13851dv == null || !NavigationController.this.f13851dv.m14444gL()) {
                            return;
                        }
                        NavigationController.this.f13856l.getMarkerManager().openDataRecorde();
                    }
                });
                if (!NavigationController.this.f13850du) {
                    HashMap map = new HashMap();
                    map.put("cuid", ARConfig.getCUID());
                    StatisticApi.onEvent(StatisticConstants.VPS_INDOOR_SDK_RECALL_SUCCESS, map);
                }
                if (NavigationController.this.f13851dv != null) {
                    NavigationController.this.f13851dv.m14428V(9);
                    String str = "profile_sdk_init_time: " + (Math.abs(System.currentTimeMillis() - NavigationController.this.f13819dA) / 1000.0d);
                    Log.e("DuMixController", str);
                    NavigationController.this.f13851dv.m14439cf(str);
                }
                if (NavigationController.this.f13856l.getMarkerManager() != null) {
                    NavigationController navigationController2 = NavigationController.this;
                    if (navigationController2.mIMarkerStateListener != null) {
                        navigationController2.f13856l.getMarkerManager().setMarkerStateListener(NavigationController.this.mIMarkerStateListener);
                    }
                    if (NavigationController.this.f13809cR != null) {
                        NavigationController.this.f13856l.getMarkerManager().setLocationTimeCallBack(NavigationController.this.f13809cR);
                    }
                    NavigationController navigationController3 = NavigationController.this;
                    if (navigationController3.mIMakerAxisZCallback != null) {
                        navigationController3.f13856l.getMarkerManager().setAxisCallback(NavigationController.this.mIMakerAxisZCallback);
                    }
                    NavigationController.this.f13856l.getMarkerManager().setPositionCallback(NavigationController.this);
                    NavigationController.this.f13856l.getMarkerManager().setTrackerSessionCallback(new OnTrackerSessionCallback() { // from class: com.baidu.ar.NavigationController.10.2
                        @Override // com.baidu.p055ar.marker.OnTrackerSessionCallback
                        public void onSessionCallback(String str2) {
                            NavigationController.this.f13856l.getVpsResBySessionId(str2, null);
                        }
                    });
                }
                if ((NavigationController.this.f13847dr == NavigationType.ARCore || NavigationController.this.f13847dr == NavigationType.AREngine) && NavigationController.this.f13805cN != null) {
                    NavigationController.this.f13805cN.m12813a(NavigationController.this.f13856l.getGLRenderer());
                    NavigationController.this.f13856l.getMarkerManager().setEulerAngleCallback(NavigationController.this.f13807cP);
                    NavigationController.this.f13805cN.m12815a(NavigationController.this.f13856l.getMarkerManager());
                }
                NavigationController.this.m12791d(true);
            }
        };
    }

    public void doCommand(CommandType commandType, CommandDate commandDate) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            mapDuMix.doCommand(commandType, commandDate);
        }
    }

    public void farwayElevator() {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14446gW();
            m12783ah();
        }
    }

    public MapDuMix getMapDuMixInstance() {
        if (this.f13856l == null) {
            this.f13857p.setUseTextureIO(true);
            this.f13857p.setHeight(this.f13800cC);
            this.f13857p.setWidth(this.f13799cB);
            MapDuMix mapDuMix = MapDuMix.getInstance(this.mContext, this.f13857p);
            this.f13856l = mapDuMix;
            mapDuMix.addLuaMsgListener(this);
        }
        return this.f13856l;
    }

    @Override // com.baidu.p055ar.lua.LuaMsgListener
    public List<String> getMsgKeyListened() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("event_name");
        return arrayList;
    }

    public VpasManager getVpasManager() {
        if (this.f13808cQ == null) {
            this.f13808cQ = new VpasManager(this);
        }
        return this.f13808cQ;
    }

    public void isDebug(boolean z10) {
        C3202i c3202i = this.f13825dG;
        if (c3202i != null) {
            c3202i.setDebug(z10);
        }
    }

    public void loadCase(String str) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            mapDuMix.loadCase(str, "vpas_debug_arkey");
        }
    }

    public void nearElevator() {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix == null || this.f13851dv == null) {
            return;
        }
        mapDuMix.getMarkerManager().clearRoute();
        this.f13851dv.m14436ac(true);
        this.f13856l.getMarkerManager().releaseMarker();
    }

    @Override // com.baidu.p055ar.baidumap.CaseStateListener
    public void onCaseCreated(boolean z10, String str, String str2) {
        this.f13803cL = z10;
        if (z10) {
            C3348nc.m14768iK();
        }
        String str3 = "profile_resource_load_time: " + (Math.abs(System.currentTimeMillis() - this.f13819dA) / 1000.0d);
        Log.e("DuMixController", str3);
        m12779ad();
        m12789c(z10);
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.onResuourceCreated();
            this.f13851dv.m14439cf(str3);
        }
        IMarkerStateListener iMarkerStateListener = this.mIMarkerStateListener;
        if (iMarkerStateListener != null) {
            iMarkerStateListener.onResuourceCreated();
        }
        int i10 = this.f13804cM;
        if (i10 == 1) {
            Map<String, String> mapM14769iL = C3348nc.m14769iL();
            mapM14769iL.put("cuid", ARConfig.getCUID());
            mapM14769iL.put("building_id", this.f13857p.getBuildingId());
            StatisticApi.onEvent(StatisticConstants.EVENT_AR_VPAS_INDOOR_KEYPOINTS, mapM14769iL);
            if (!this.f13854dy || this.f13810cS == 1) {
                clearCase();
            }
        } else if (i10 == 5 && this.isNight) {
            m12784ai();
        }
        float[] fArr = this.f13838di;
        if (fArr != null) {
            updateLocation(fArr, this.f13839dj, this.f13841dl);
        }
        if (this.f13824dF != null) {
            C3261kc c3261kc2 = this.f13851dv;
            if (c3261kc2 != null) {
                c3261kc2.m14439cf("ar inner cache post routes");
            }
            postRoute(this.f13824dF);
            this.f13824dF = null;
        }
        m12794f(this.f13823dE);
        m12782ag();
        updateMeters(this.f13846dq);
    }

    @Override // com.baidu.p055ar.baidumap.CaseStateListener
    public void onCaseDestroy() {
        IMarkerStateListener iMarkerStateListener;
        C3264kf.m14459c("DuMixController", "onCaseDestroy");
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null && mapDuMix.getMarkerManager() != null && !this.f13850du) {
            this.f13856l.getMarkerManager().releaseMarker();
            C3261kc c3261kc = this.f13851dv;
            if (c3261kc != null) {
                if (!c3261kc.m14447gX()) {
                    m12783ah();
                }
                this.f13851dv.onCaseDestroy();
            }
        }
        if (this.f13850du || (iMarkerStateListener = this.mIMarkerStateListener) == null) {
            return;
        }
        iMarkerStateListener.onResuourceCreated();
    }

    @Override // com.baidu.p055ar.InterfaceC3145fx
    public void onCreateSessionFail() {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.onCreateSessionFail();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3145fx
    public void onCreateVpasAlgoFail() {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.onCreateVpasAlgoFail();
        }
    }

    public void onDestroy() {
        String str;
        C3264kf.m14458b("DuMixController", "onDestroy()");
        long j10 = this.f13840dk;
        if (j10 > 0) {
            long jAbs = (long) (Math.abs(j10 - System.currentTimeMillis()) / 1000.0f);
            HashMap map = new HashMap();
            int i10 = this.f13804cM;
            if (i10 == 3) {
                str = "3DOF";
            } else if (i10 == 5) {
                str = "6DOF-NPC";
            } else if (i10 == 6) {
                str = "3DOF-NPC";
            } else {
                if (i10 == 2) {
                    str = "6DOF";
                }
                map.put("duration", String.valueOf(jAbs));
                map.put("cuid", ARConfig.getCUID());
                StatisticApi.onEvent(StatisticConstants.NAVIGATION_DURATION, map);
            }
            map.put("type", str);
            map.put("duration", String.valueOf(jAbs));
            map.put("cuid", ARConfig.getCUID());
            StatisticApi.onEvent(StatisticConstants.NAVIGATION_DURATION, map);
        }
        this.f13804cM = -1;
        C2922a c2922a = this.f13805cN;
        if (c2922a != null) {
            c2922a.release();
            this.f13805cN = null;
        }
        m12778aa();
        C3258k c3258k = this.f13806cO;
        if (c3258k != null) {
            c3258k.release();
            this.f13806cO = null;
        }
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14442gE();
            this.f13851dv = null;
        }
        C3202i c3202i = this.f13825dG;
        if (c3202i != null) {
            c3202i.m14101Z();
        }
        this.mContext = null;
        this.mIMakerAxisZCallback = null;
        this.mIMarkerStateListener = null;
        this.f13809cR = null;
    }

    @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
    public void onDownloadFinish(boolean z10, String str, String str2, int i10, String str3) {
    }

    @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
    public void onDownloadProgress(int i10, String str) {
    }

    @Override // com.baidu.p055ar.C3258k.a
    public void onDrawFrame() {
        C3258k c3258k;
        try {
            C2922a c2922a = this.f13805cN;
            if (c2922a != null && (c3258k = this.f13806cO) != null) {
                if (!this.mMapDuMixSetuped) {
                    c2922a.onRenderStarted(System.currentTimeMillis());
                    return;
                }
                int i10 = this.f13802cK;
                if (i10 < 5) {
                    c2922a.onRenderStarted(System.currentTimeMillis());
                    this.f13805cN.onFrameAvailable(null);
                    this.f13802cK++;
                } else if (i10 == 5) {
                    c3258k.m14350g(true);
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.baidu.p055ar.lua.LuaMsgListener
    public void onLuaMessage(HashMap<String, Object> map) {
        HashMap map2;
        HashMap<String, Object> map3;
        OnReciveShakeListener onReciveShakeListener;
        HashMap<String, Object> map4;
        HashMap map5;
        C3261kc c3261kc;
        OnReciveCrossStreetFormLuaListener onReciveCrossStreetFormLuaListener;
        OnReciveCrossStreetFormLuaListener onReciveCrossStreetFormLuaListener2;
        OnReciveLuaListener onReciveLuaListener = this.f13833dd;
        if (onReciveLuaListener != null) {
            onReciveLuaListener.onReciveMsg(map);
        }
        if (map.containsKey("event_name")) {
            String str = (String) map.get("event_name");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if ("__ar_navi_cross_street_show".equals(str) && (onReciveCrossStreetFormLuaListener2 = this.f13830da) != null) {
                onReciveCrossStreetFormLuaListener2.onReciveCrossStreetShow(map);
            }
            if ("__ar_navi_cross_street_hide".equals(str) && (onReciveCrossStreetFormLuaListener = this.f13830da) != null) {
                onReciveCrossStreetFormLuaListener.onReciveCrossStreetHide(map);
            }
            if ("__log_route_shape_point".equals(str)) {
                HashMap<String, Object> map6 = (HashMap) map.get("event_data");
                OnReciveLatLngFormLuaListener onReciveLatLngFormLuaListener = this.f13817cZ;
                if (onReciveLatLngFormLuaListener != null) {
                    onReciveLatLngFormLuaListener.onReciveLatLngData(map6);
                }
            }
            if ("__ar_navi_foot_bridge".equals(str)) {
                HashMap<String, Object> map7 = (HashMap) map.get("event_data");
                OnReciveFootBridgeFormLuaListener onReciveFootBridgeFormLuaListener = this.f13832dc;
                if (onReciveFootBridgeFormLuaListener != null) {
                    onReciveFootBridgeFormLuaListener.onReciveFootBridge(map7);
                }
            }
            if ("__ar_navi_tunnel".equals(str)) {
                HashMap<String, Object> map8 = (HashMap) map.get("event_data");
                OnReciveTunnelFormLuaListener onReciveTunnelFormLuaListener = this.f13831db;
                if (onReciveTunnelFormLuaListener != null) {
                    onReciveTunnelFormLuaListener.onReciveTunnel(map8);
                }
            }
            if (NavigationLuaField.NAVI_LUA_NPC_UI_UPDATE_MSG.equals(str) && (map5 = (HashMap) map.get("event_data")) != null && map5.keySet().size() > 0) {
                String str2 = (String) map5.get(NavigationLuaField.NAVI_LUA_NPC_BG_PATH_MSG);
                String str3 = (String) map5.get(NavigationLuaField.NAVI_LUA_NPC_NPC_ICON_MSG);
                String str4 = (String) map5.get(NavigationLuaField.NAVI_LUA_NPC_DIR_ICON_MSG);
                String str5 = (String) map5.get(NavigationLuaField.NAVI_LUA_NPC_NPC_TXT_MSG);
                ARResourceManager aRResourceManager = new ARResourceManager(this.mContext);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(aRResourceManager.getCaseDirPath(this.f13801cE));
                String str6 = File.separator;
                sb2.append(str6);
                String string = sb2.toString();
                NavigationNpc navigationNpc = new NavigationNpc();
                navigationNpc.setDirPath(string + str6 + str4);
                navigationNpc.setBGPath(string + str6 + str2);
                navigationNpc.setIconPath(string + str6 + str3);
                navigationNpc.setTitleTxt(str5);
                int i10 = this.f13804cM;
                if ((i10 == 5 || i10 == 6) && (c3261kc = this.f13851dv) != null) {
                    c3261kc.m14434a(true, navigationNpc);
                }
            }
            if (NavigationLuaField.NAVI_LUA_NPC_2D_MAP_STATE_UPDATE_MSG.equals(str) && (map4 = (HashMap) map.get("event_data")) != null && map4.keySet().size() > 0) {
                boolean zEquals = NavigationLuaField.NAVI_LUA_NPC_OPEN.equals((String) map4.get(NavigationLuaField.NAVI_LUA_NPC_NEW_STATE));
                OnRecive2DMapPlaneListener onRecive2DMapPlaneListener = this.f13836dg;
                if (zEquals) {
                    if (onRecive2DMapPlaneListener != null) {
                        onRecive2DMapPlaneListener.on2DMapPlaneShow(map4);
                    }
                } else if (onRecive2DMapPlaneListener != null) {
                    onRecive2DMapPlaneListener.on2DMapPlaneHide(map4);
                }
            }
            if (NavigationLuaField.NAVI_LUA_NPC_MESSAGE_NATIVE_SHAKE_MSG.equals(str) && (map3 = (HashMap) map.get("event_data")) != null && map3.keySet().size() > 0 && NavigationLuaField.NAVI_LUA_NPC_SHAKE.equals((String) map3.get("message")) && (onReciveShakeListener = this.f13837dh) != null) {
                onReciveShakeListener.onShake(map3);
            }
            if (!NavigationLuaField.NAVI_LUA_NPC_MESSAGE_DISTANCE_BY_USER.equals(str) || (map2 = (HashMap) map.get("event_data")) == null || map2.keySet().size() <= 0) {
                return;
            }
            float fFloatValue = ((Float) map2.get("distance")).floatValue();
            C3261kc c3261kc2 = this.f13851dv;
            if (c3261kc2 != null) {
                c3261kc2.m14441e(fFloatValue);
            }
        }
    }

    public void onPause() {
        this.f13843dn = true;
        C3264kf.m14458b("DuMixController", "onPause()");
        C2922a c2922a = this.f13805cN;
        if (c2922a != null) {
            c2922a.pause();
        }
        this.f13823dE = false;
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.onPause();
        }
        this.f13822dD = true;
        C3202i c3202i = this.f13825dG;
        if (c3202i != null) {
            c3202i.onPause();
        }
        m12781af();
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            if (this.f13850du) {
                mapDuMix.getMarkerManager().resetNavigationController();
                this.f13856l.cancelAll();
            }
            clearCase();
            this.f13845dp = 0;
            this.f13856l.pause();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3145fx
    public void onPositionSuccess(int i10) {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14429W(i10);
        }
        this.f13854dy = true;
    }

    @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
    public void onRefused() {
        C3264kf.m14463cl("onRefused");
    }

    public void onResume() {
        C3261kc c3261kc;
        if (this.f13843dn) {
            this.f13842dm = true;
        }
        C3264kf.m14458b("DuMixController", "nav onResume()");
        C2922a c2922a = this.f13805cN;
        if (c2922a != null) {
            c2922a.resume();
        }
        C3202i c3202i = this.f13825dG;
        if (c3202i != null) {
            c3202i.onResume();
        }
        C3261kc c3261kc2 = this.f13851dv;
        if (c3261kc2 != null) {
            c3261kc2.onResume();
        }
        if (this.f13856l == null) {
            return;
        }
        C3348nc.m14763iF();
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            mapDuMix.resume();
        }
        int i10 = this.f13804cM;
        if (i10 == 2) {
            HashMap map = new HashMap();
            map.put("cuid", ARConfig.getCUID());
            map.put("type", "6DOF");
            StatisticApi.onEvent(StatisticConstants.NAVIGATION_RESUME, map);
            if (this.f13845dp == 0) {
                this.f13845dp = 1;
                runWithInitConfiguration(NavigationConfiguration.VIO, this.f13848ds);
                this.f13845dp = -1;
                return;
            }
            return;
        }
        if (i10 == 5) {
            HashMap map2 = new HashMap();
            map2.put("cuid", ARConfig.getCUID());
            map2.put("type", "6DOF-NPC");
            StatisticApi.onEvent(StatisticConstants.NAVIGATION_RESUME, map2);
            if (this.f13845dp == 0) {
                this.f13845dp = 1;
                runWithInitConfiguration(NavigationConfiguration.NPC_VIO, this.f13848ds, this.f13801cE);
                this.f13845dp = -1;
                return;
            }
            return;
        }
        if (i10 == 6) {
            HashMap map3 = new HashMap();
            map3.put("cuid", ARConfig.getCUID());
            map3.put("type", "3DOF-NPC");
            StatisticApi.onEvent(StatisticConstants.NAVIGATION_RESUME, map3);
            if (this.f13845dp == 0) {
                this.f13845dp = 1;
                runWithInitConfiguration(NavigationConfiguration.NPC_IMU, this.f13848ds, this.f13801cE);
                this.f13845dp = -1;
                return;
            }
            return;
        }
        if (i10 == 3) {
            HashMap map4 = new HashMap();
            map4.put("type", "3DOF");
            map4.put("cuid", ARConfig.getCUID());
            StatisticApi.onEvent(StatisticConstants.NAVIGATION_RESUME, map4);
            runWithInitConfiguration(NavigationConfiguration.IMU, this.f13848ds);
            return;
        }
        if ((i10 != 1 && i10 != 4) || (c3261kc = this.f13851dv) == null || c3261kc.m14447gX()) {
            return;
        }
        this.f13856l.getMarkerManager().createSession();
    }

    @Override // com.baidu.p055ar.C3258k.a
    public void onSurfaceChanged(int i10, int i11) {
        Log.d("DuMixController", "onSurfaceChanged width * height = " + i10 + " * " + i11);
        getMapDuMixInstance().changeOutputSize(i10, i11);
    }

    @Override // com.baidu.p055ar.C3258k.a
    public void onSurfaceCreated(Texture texture, SurfaceTexture surfaceTexture, int i10, int i11) {
        Log.d("DuMixController", "surfaceCreated cameraTexture.getId() = " + texture.getId());
        m12777a(texture, surfaceTexture, i10, i11);
        Log.d("DuMixController", " setupMapDuMix width:" + i10 + ", height:" + i11);
    }

    public boolean onTouch(MotionEvent motionEvent) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            return mapDuMix.onTouch(null, motionEvent);
        }
        return false;
    }

    @Override // com.baidu.p055ar.OnFrmeTrackingStateCallback
    public void onTrackingState(int i10) {
        OnFrmeTrackingStateCallback onFrmeTrackingStateCallback = this.f13816cY;
        if (onFrmeTrackingStateCallback != null) {
            onFrmeTrackingStateCallback.onTrackingState(i10);
        }
        updateTrackingState(i10);
    }

    @Override // com.baidu.p055ar.InterfaceC3145fx
    public void onVpasAlgoStatePrint(int i10, int i11, float f10) {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.onVpasAlgoStatePrint(i10, i11, f10);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3145fx
    public void onVpasLocationSuccess() {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14449hc();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3145fx
    public void onVpasSendFrame() {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14443gI();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3145fx
    public void onVpasTrackingState(int i10) {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            int i11 = this.f13804cM;
            if (i11 == 2 || i11 == 5) {
                c3261kc.onVpasTrackingState(i10);
            }
        }
    }

    public void postNavigationRoute(List<Segments> list) {
        String str;
        if (this.f13856l == null) {
            Log.e("DuMixController", "loadCase mMapDuMix = null");
            return;
        }
        if (list != null && list.size() > 0) {
            this.f13815cX.clear();
            this.f13815cX.addAll(list);
        }
        this.f13856l.getMarkerManager().postNavigationRoute(list);
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14431Z(true);
        }
        if (this.f13826dH) {
            int i10 = this.f13804cM;
            if (i10 == 3 || i10 == 2 || i10 == 5 || i10 == 6) {
                this.f13826dH = false;
                HashMap map = new HashMap();
                map.put("duration", String.valueOf(Math.abs(System.currentTimeMillis() - this.f13821dC) / 1000.0d));
                int i11 = this.f13804cM;
                if (i11 == 5) {
                    str = "6DOF-NPC";
                } else if (i11 == 6) {
                    str = "3DOF-NPC";
                } else {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            str = "3DOF";
                        }
                        StatisticApi.onEvent(StatisticConstants.EVENT_AR_VPAS_NAVI_INIT_SUCCESS, map);
                    }
                    str = "6DOF";
                }
                map.put("type", str);
                StatisticApi.onEvent(StatisticConstants.EVENT_AR_VPAS_NAVI_INIT_SUCCESS, map);
            }
        }
    }

    public boolean postRoute(List<double[]> list) {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14431Z(true);
            this.f13851dv.m14439cf("BaiduMap invoke Post Route!");
        }
        if (this.f13856l != null && this.f13803cL && getVpasManager() != null) {
            getVpasManager().postRouteByList(list);
            return true;
        }
        C3264kf.m14459c("DuMixController", "postRoute: isCaseCreated is false need to cache!!");
        this.f13824dF = list;
        return false;
    }

    public void reLocationByResourceUnLoad() {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            mapDuMix.getMarkerManager().releaseMarker();
            m12783ah();
            C3261kc c3261kc = this.f13851dv;
            if (c3261kc != null) {
                c3261kc.choseFloor();
            }
        }
    }

    public boolean resourceIsCreate() {
        return this.f13803cL;
    }

    public void runWithInitConfiguration(final NavigationConfiguration navigationConfiguration, PositioningModuleAddListener positioningModuleAddListener, String str) {
        MapDuMix mapDuMix;
        C3261kc c3261kc;
        MapDuMix mapDuMix2;
        MapDuMix mapDuMix3;
        this.f13826dH = true;
        NavigationType selectedNavigationType = DeviceSupportAbility.getSelectedNavigationType();
        NavigationConfiguration navigationConfiguration2 = NavigationConfiguration.VPAS;
        if (navigationConfiguration == navigationConfiguration2 && selectedNavigationType == NavigationType.ARPedometer) {
            navigationConfiguration = NavigationConfiguration.ARPedometer;
        }
        if ((navigationConfiguration == null || (mapDuMix3 = this.f13856l) == null || mapDuMix3.getMarkerManager() == null) && positioningModuleAddListener != null) {
            positioningModuleAddListener.addPositioningResult(false);
            return;
        }
        this.f13801cE = str;
        this.f13848ds = positioningModuleAddListener;
        this.f13840dk = System.currentTimeMillis();
        if (this.f13838di != null && (mapDuMix2 = this.f13856l) != null) {
            mapDuMix2.getMarkerManager().updateLocation(this.f13838di, this.f13839dj, this.f13841dl);
        }
        if (!this.f13822dD) {
            if (!this.f13850du || (mapDuMix = this.f13856l) == null) {
                return;
            }
            if (navigationConfiguration != NavigationConfiguration.NPC_VIO) {
                if (navigationConfiguration == NavigationConfiguration.VIO) {
                    this.f13804cM = 2;
                    mapDuMix.loadCase(ARConfig.getNavigation6DofARKey());
                    c3261kc = this.f13851dv;
                    if (c3261kc == null) {
                        return;
                    }
                } else if (navigationConfiguration == NavigationConfiguration.NPC_IMU) {
                    this.f13804cM = 6;
                    if (TextUtils.isEmpty(this.f13801cE)) {
                        this.f13856l.loadCase(ARConfig.getNavigation3DofARKey());
                        return;
                    }
                } else {
                    if (navigationConfiguration != NavigationConfiguration.IMU) {
                        return;
                    }
                    this.f13804cM = 3;
                    mapDuMix.loadCase(ARConfig.getNavigation3DofARKey());
                    c3261kc = this.f13851dv;
                    if (c3261kc == null) {
                        return;
                    }
                }
                c3261kc.m14434a(false, (NavigationNpc) null);
                return;
            }
            this.f13804cM = 5;
            if (TextUtils.isEmpty(this.f13801cE)) {
                this.f13856l.loadCase(ARConfig.getNavigation6DofARKey());
                return;
            }
            this.f13856l.loadCase(this.f13801cE);
            return;
        }
        this.f13822dD = false;
        NavigationConfiguration navigationConfiguration3 = NavigationConfiguration.VIO;
        if (navigationConfiguration == navigationConfiguration3 || navigationConfiguration == NavigationConfiguration.NPC_VIO) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f13819dA = jCurrentTimeMillis;
            this.f13821dC = jCurrentTimeMillis;
            HashMap map = new HashMap();
            map.put("type", navigationConfiguration == navigationConfiguration3 ? "6DOF" : "6DOF-NPC");
            map.put("cuid", ARConfig.getCUID());
            StatisticApi.onEvent(StatisticConstants.NAVIGATION_START, map);
            this.f13804cM = 2;
            if (navigationConfiguration == NavigationConfiguration.NPC_VIO) {
                this.f13804cM = 5;
            }
            MapDuMix mapDuMix4 = this.f13856l;
            if (mapDuMix4 != null) {
                mapDuMix4.getMarkerManager().runAREngineWithNavigation(new PositioningModuleAddListener() { // from class: com.baidu.ar.NavigationController.11
                    @Override // com.baidu.p055ar.marker.PositioningModuleAddListener
                    public void addPositioningResult(boolean z10) {
                        MapDuMix mapDuMix5;
                        String navigation6DofARKey;
                        if (NavigationController.this.f13848ds != null) {
                            NavigationController.this.f13848ds.addPositioningResult(z10);
                            Log.e("DuMixController", "Run VIO Callback Yes! And Result is:" + z10);
                        }
                        if (NavigationController.this.f13851dv != null) {
                            NavigationController.this.f13851dv.m14437ad(z10);
                        }
                        NavigationConfiguration navigationConfiguration4 = navigationConfiguration;
                        NavigationConfiguration navigationConfiguration5 = NavigationConfiguration.NPC_VIO;
                        NavigationController navigationController = NavigationController.this;
                        if (navigationConfiguration4 == navigationConfiguration5) {
                            if (navigationController.f13856l != null) {
                                boolean zIsEmpty = TextUtils.isEmpty(NavigationController.this.f13801cE);
                                NavigationController navigationController2 = NavigationController.this;
                                if (zIsEmpty) {
                                    mapDuMix5 = navigationController2.f13856l;
                                    navigation6DofARKey = ARConfig.getNavigation6DofARKey();
                                } else {
                                    mapDuMix5 = navigationController2.f13856l;
                                    navigation6DofARKey = NavigationController.this.f13801cE;
                                }
                                mapDuMix5.loadCase(navigation6DofARKey);
                            }
                            if (z10) {
                                HashMap map2 = new HashMap();
                                map2.put("type", "6DOF-NPC");
                                map2.put("cuid", ARConfig.getCUID());
                                StatisticApi.onEvent(StatisticConstants.NAVIGATION_START_SUCCESS, map2);
                            }
                        } else if (navigationController.f13856l != null) {
                            NavigationController.this.f13856l.loadCase(ARConfig.getNavigation6DofARKey());
                            if (NavigationController.this.f13851dv != null) {
                                NavigationController.this.f13851dv.m14434a(false, (NavigationNpc) null);
                            }
                        }
                        if (z10) {
                            HashMap map3 = new HashMap();
                            map3.put("cuid", ARConfig.getCUID());
                            if (navigationConfiguration == NavigationConfiguration.VIO) {
                                map3.put("type", "6DOF");
                            } else {
                                map3.put("type", "6DOF-NPC");
                            }
                            StatisticApi.onEvent(StatisticConstants.NAVIGATION_START_SUCCESS, map3);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (navigationConfiguration == navigationConfiguration2) {
            this.f13804cM = 1;
            this.f13819dA = System.currentTimeMillis();
            this.f13856l.getMarkerManager().runVpasWithNavigation(new PositioningModuleAddListener() { // from class: com.baidu.ar.NavigationController.2
                @Override // com.baidu.p055ar.marker.PositioningModuleAddListener
                public void addPositioningResult(boolean z10) {
                    NavigationController.this.f13820dB = z10;
                    Log.e("DuMixController", "Run Vpas Callback Yes! And Result is:" + z10);
                    NavigationController.this.m12793e(true);
                    if (NavigationController.this.f13851dv != null) {
                        NavigationController.this.f13851dv.m14437ad(z10);
                    }
                    if (NavigationController.this.f13848ds != null) {
                        NavigationController.this.f13848ds.addPositioningResult(z10);
                    }
                }
            });
            return;
        }
        NavigationConfiguration navigationConfiguration4 = NavigationConfiguration.IMU;
        if (navigationConfiguration == navigationConfiguration4 || navigationConfiguration == NavigationConfiguration.NPC_IMU) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.f13819dA = jCurrentTimeMillis2;
            this.f13821dC = jCurrentTimeMillis2;
            HashMap map2 = new HashMap();
            map2.put("type", navigationConfiguration == navigationConfiguration4 ? "3DOF" : "3DOF-NPC");
            map2.put("cuid", ARConfig.getCUID());
            StatisticApi.onEvent(StatisticConstants.NAVIGATION_START, map2);
            this.f13848ds = positioningModuleAddListener;
            this.f13856l.getMarkerManager().runImuWithNavigation(new PositioningModuleAddListener() { // from class: com.baidu.ar.NavigationController.3
                @Override // com.baidu.p055ar.marker.PositioningModuleAddListener
                public void addPositioningResult(boolean z10) {
                    NavigationController.this.m12793e(z10);
                    if (NavigationController.this.f13851dv != null) {
                        NavigationController.this.f13851dv.m14437ad(z10);
                    }
                    if (navigationConfiguration == NavigationConfiguration.NPC_IMU) {
                        if (z10) {
                            HashMap map3 = new HashMap();
                            map3.put("type", "3DOF-NPC");
                            map3.put("cuid", ARConfig.getCUID());
                            StatisticApi.onEvent(StatisticConstants.NAVIGATION_START_SUCCESS, map3);
                        }
                        NavigationController.this.f13804cM = 6;
                        if (NavigationController.this.f13825dG != null) {
                            NavigationController.this.f13825dG.m14105b(NavigationController.this.f13801cE, z10);
                        }
                    } else {
                        NavigationController.this.f13804cM = 3;
                        if (NavigationController.this.f13856l != null) {
                            NavigationController.this.f13856l.loadCase(ARConfig.getNavigation3DofARKey());
                            if (NavigationController.this.f13851dv != null) {
                                NavigationController.this.f13851dv.m14434a(false, (NavigationNpc) null);
                            }
                        }
                    }
                    if (z10) {
                        HashMap map4 = new HashMap();
                        if (navigationConfiguration == NavigationConfiguration.IMU) {
                            map4.put("type", "3DOF");
                        } else {
                            map4.put("type", "3DOF-NPC");
                        }
                        map4.put("cuid", ARConfig.getCUID());
                        StatisticApi.onEvent(StatisticConstants.NAVIGATION_START_SUCCESS, map4);
                    }
                }
            });
            return;
        }
        if (navigationConfiguration == NavigationConfiguration.ARPedometer) {
            this.f13819dA = System.currentTimeMillis();
            if (!this.f13850du) {
                HashMap map3 = new HashMap();
                map3.put("type", "ARPEDOMETER");
                map3.put("cuid", ARConfig.getCUID());
                StatisticApi.onEvent(StatisticConstants.NAVIGATION_START, map3);
            }
            this.f13804cM = 4;
            this.f13848ds = positioningModuleAddListener;
            C3261kc c3261kc2 = this.f13851dv;
            if (c3261kc2 != null) {
                c3261kc2.m14445gV();
            }
            PositioningModuleAddListener positioningModuleAddListener2 = this.f13848ds;
            if (positioningModuleAddListener2 != null) {
                positioningModuleAddListener2.addPositioningResult(true);
            }
            this.f13856l.getMarkerManager().runPedometerWithNavigation(new PositioningModuleAddListener() { // from class: com.baidu.ar.NavigationController.4
                @Override // com.baidu.p055ar.marker.PositioningModuleAddListener
                public void addPositioningResult(boolean z10) {
                    NavigationController.this.m12793e(z10);
                    if (z10 && !NavigationController.this.f13850du) {
                        HashMap map4 = new HashMap();
                        map4.put("type", "ARPEDOMETER");
                        map4.put("cuid", ARConfig.getCUID());
                        StatisticApi.onEvent(StatisticConstants.NAVIGATION_START_SUCCESS, map4);
                    }
                    if (NavigationController.this.f13851dv != null) {
                        NavigationController.this.f13851dv.m14437ad(z10);
                    }
                }
            });
        }
    }

    public void senMessageToAR(Map<String, Object> map) {
        Map map2;
        if (map != null) {
            try {
                if (map.keySet().size() > 0) {
                    String str = (String) map.get("message_name");
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if ("update_presenttime".equals(str)) {
                        String str2 = (String) map.get("message_value");
                        if (!TextUtils.isEmpty(str2)) {
                            if (NavigationLuaField.NAVI_LUA_NPC_LAUNCH_NIGHT.equals(str2)) {
                                this.isNight = true;
                                m12784ai();
                            } else {
                                this.isNight = false;
                                C3264kf.m14458b("DuMixController", "night model");
                            }
                        }
                    }
                    if (!"right_button_position".equals(str) || (map2 = (Map) map.get("message_value")) == null || map2.keySet().size() <= 0) {
                        return;
                    }
                    int iIntValue = ((Integer) map2.get(BNMapController.BNMapConfigParams.KEY_SCREEN_WIDTH)).intValue();
                    int iIntValue2 = ((Integer) map2.get(BNMapController.BNMapConfigParams.KEY_SCREEN_HEIGHT)).intValue();
                    int iIntValue3 = ((Integer) map2.get("button_x")).intValue();
                    int iIntValue4 = ((Integer) map2.get("button_y")).intValue();
                    C3261kc c3261kc = this.f13851dv;
                    if (c3261kc != null) {
                        c3261kc.m14440d(iIntValue, iIntValue2, iIntValue3, iIntValue4);
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                C3264kf.m14458b("DuMixController", th2.getMessage());
            }
        }
    }

    public void setARRenderFpsCallback(InterfaceC2921a interfaceC2921a) {
        this.f13855dz = interfaceC2921a;
    }

    public void setBlueToothOpen(boolean z10) {
        this.f13828dJ = z10;
    }

    public void setEulerAngleCalback(OnEulerAngleCallback onEulerAngleCallback) {
        this.f13807cP = onEulerAngleCallback;
    }

    public void setFrameAvailableListener(IMockFrameAvailable iMockFrameAvailable) {
        C3202i c3202i = this.f13825dG;
        if (c3202i != null) {
            c3202i.setFrameAvailableListener(iMockFrameAvailable);
        }
    }

    public void setIMUSourceTypeIsLocal() {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14430Y(false);
        }
    }

    public void setLocationTimeCallBack(IMarkerLocationTimeCallBack iMarkerLocationTimeCallBack) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null && mapDuMix.getMarkerManager() != null) {
            this.f13856l.getMarkerManager().setLocationTimeCallBack(iMarkerLocationTimeCallBack);
        }
        this.f13809cR = iMarkerLocationTimeCallBack;
    }

    public void setMapIndoorParams(double[] dArr, String str, String str2) {
        this.f13857p.setInitGPSInfo(dArr);
        this.f13857p.setBuildingId(str);
        this.f13857p.setCuid(str2);
    }

    public void setMarkerAxisCallback(IMakerAxisCallback iMakerAxisCallback) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix == null || mapDuMix.getMarkerManager() == null) {
            this.mIMakerAxisZCallback = iMakerAxisCallback;
        } else {
            this.f13856l.getMarkerManager().setAxisCallback(iMakerAxisCallback);
        }
    }

    public void setMarkerStateListener(IMarkerStateListener iMarkerStateListener) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null && mapDuMix.getMarkerManager() != null) {
            this.f13856l.getMarkerManager().setMarkerStateListener(iMarkerStateListener);
        }
        this.mIMarkerStateListener = iMarkerStateListener;
        if (this.f13850du || iMarkerStateListener == null) {
            return;
        }
        iMarkerStateListener.onResuourceCreated();
    }

    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
        this.f13852dw.setOnClickListener(onClickListener);
    }

    public void setOnRecive2DMapPlaneListener(OnRecive2DMapPlaneListener onRecive2DMapPlaneListener) {
        this.f13836dg = onRecive2DMapPlaneListener;
    }

    public void setOnReciveCrossStreetFormLuaListener(OnReciveCrossStreetFormLuaListener onReciveCrossStreetFormLuaListener) {
        this.f13830da = onReciveCrossStreetFormLuaListener;
    }

    public void setOnReciveFootBridgeFormLuaListener(OnReciveFootBridgeFormLuaListener onReciveFootBridgeFormLuaListener) {
        this.f13832dc = onReciveFootBridgeFormLuaListener;
    }

    public void setOnReciveLatLngFormLuaListener(OnReciveLatLngFormLuaListener onReciveLatLngFormLuaListener) {
        this.f13817cZ = onReciveLatLngFormLuaListener;
    }

    public void setOnReciveLuaListener(OnReciveLuaListener onReciveLuaListener) {
        this.f13833dd = onReciveLuaListener;
    }

    public void setOnReciveShakeListener(OnReciveShakeListener onReciveShakeListener) {
        this.f13837dh = onReciveShakeListener;
    }

    public void setOnReciveTunnelFormLuaListener(OnReciveTunnelFormLuaListener onReciveTunnelFormLuaListener) {
        this.f13831db = onReciveTunnelFormLuaListener;
    }

    public void setOnSetupComplete(OnSetupComplete onSetupComplete) {
        this.f13834de = onSetupComplete;
    }

    public void setTrackingStateCallback(OnFrmeTrackingStateCallback onFrmeTrackingStateCallback) {
        this.f13816cY = onFrmeTrackingStateCallback;
    }

    public void startReverseTransformCalculation(int i10, final OnReverseTransformCalculationListener onReverseTransformCalculationListener, OnCoordinateBoundListener onCoordinateBoundListener) {
        this.f13835df = onCoordinateBoundListener;
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null && mapDuMix.getMarkerManager() != null) {
            this.f13856l.getMarkerManager().setCoordinateBoundListener(this.f13835df);
        }
        C3358nm c3358nm = this.f13849dt;
        if (c3358nm != null) {
            c3358nm.m14805iR();
            this.f13849dt = null;
        }
        C3358nm c3358nm2 = new C3358nm(i10);
        this.f13849dt = c3358nm2;
        c3358nm2.m14804a(new C3358nm.a() { // from class: com.baidu.ar.NavigationController.1
            @Override // com.baidu.p055ar.C3358nm.a
            public void onTick() {
                if (NavigationController.this.f13856l == null || NavigationController.this.f13856l.getMarkerManager() == null) {
                    return;
                }
                float[] geolocationByTransform = NavigationController.this.f13856l.getMarkerManager().getGeolocationByTransform();
                OnReverseTransformCalculationListener onReverseTransformCalculationListener2 = onReverseTransformCalculationListener;
                if (onReverseTransformCalculationListener2 != null) {
                    onReverseTransformCalculationListener2.onCalculation(geolocationByTransform[0], geolocationByTransform[1]);
                }
            }
        });
        this.f13849dt.startTimer();
    }

    public void stopReverseTransformCalculation() {
        C3358nm c3358nm = this.f13849dt;
        if (c3358nm != null) {
            c3358nm.m14805iR();
            this.f13849dt = null;
        }
    }

    public void takePicture(String str, PhotoCallback photoCallback) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null) {
            mapDuMix.takePicture(str, photoCallback);
        }
    }

    public void test() {
        this.f13856l.getMarkerManager().test();
    }

    public void testResetButtonPixel(int i10, int i11, int i12, int i13) {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14440d(i10, i11, i12, i13);
        }
    }

    public boolean tryBindingCoordinate() {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix == null || mapDuMix.getMarkerManager() == null) {
            return false;
        }
        return this.f13856l.getMarkerManager().bindingCoordinate();
    }

    public void updateAccelerometer(float[] fArr) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix == null || mapDuMix.getMarkerManager() == null || fArr == null || fArr.length <= 0) {
            return;
        }
        this.f13856l.getMarkerManager().updateMockAccelerometer(fArr[0], fArr[1], fArr[2]);
    }

    public void updateAuxiliaryLPositions(TranslationPrior translationPrior) {
        C3264kf.m14459c("DuMixController", "postRoute");
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix == null || mapDuMix.getMarkerManager() == null || translationPrior == null) {
            return;
        }
        translationPrior.setTime(System.currentTimeMillis());
        translationPrior.setConfidence(1.0f);
        this.f13827dI = translationPrior;
        translationPrior.setType(this.f13828dJ ? 4 : 0);
        this.f13856l.getMarkerManager().updateTranslationPrior(this.f13827dI);
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.updateAuxiliaryLPositions(this.f13827dI);
        }
    }

    public void updateHeading(float f10, float f11) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix == null || mapDuMix.getMarkerManager() == null) {
            return;
        }
        this.f13856l.getMarkerManager().updateHeading(f10, f11);
    }

    public void updateImuMatrix(float[] fArr) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix == null || mapDuMix.getMarkerManager() == null) {
            return;
        }
        this.f13856l.getMarkerManager().updateImuData(fArr);
    }

    public void updateLocation(float[] fArr, int i10, boolean z10) {
        C3264kf.m14458b("DuMixController", "updateLocation");
        if (fArr != null) {
            this.f13838di = new float[]{fArr[0], fArr[1]};
            this.f13839dj = i10;
            this.f13841dl = z10;
        }
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix != null && mapDuMix.getMarkerManager() != null) {
            this.f13856l.getMarkerManager().updateLocation(fArr, i10, z10);
        }
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc != null) {
            c3261kc.m14450hd();
        }
    }

    public void updateMeters(int i10) {
        C3264kf.m14458b("DuMixController", "updateMeters");
        this.f13846dq = i10;
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix == null || i10 <= 0) {
            return;
        }
        mapDuMix.getMarkerManager().updateMeters(i10);
    }

    public void updateTrackingState(int i10) {
        C3261kc c3261kc;
        C3261kc c3261kc2 = this.f13851dv;
        if (c3261kc2 != null) {
            c3261kc2.m14435aa(i10 == 0);
        }
        int i11 = this.f13810cS;
        if (i11 != i10) {
            if (i11 == 0 && i10 == 1 && (c3261kc = this.f13851dv) != null && this.f13804cM == 5) {
                c3261kc.m14434a(false, (NavigationNpc) null);
            }
            if (this.f13810cS == 1 && i10 == 0) {
                int i12 = this.f13804cM;
                if (i12 == 2 || i12 == 5) {
                    if (!this.f13842dm && !this.f13843dn && !this.f13844do && tryBindingCoordinate()) {
                        m12779ad();
                    }
                    this.f13842dm = false;
                    this.f13843dn = false;
                    this.f13844do = false;
                }
            } else {
                clearNavigationRoute();
            }
            this.f13810cS = i10;
        }
    }

    public void updateTrans() {
        TranslationPrior translationPrior = new TranslationPrior();
        translationPrior.setBuildingId("1");
        translationPrior.setFloorID("B2");
        translationPrior.setType(4);
        translationPrior.setConfidence(1.0f);
        translationPrior.setPrecision(1.0f);
        float[] fArr = new float[12];
        fArr[0] = 116.326324f;
        fArr[1] = 39.7882f;
        translationPrior.setCoordinate(fArr);
        updateAuxiliaryLPositions(translationPrior);
    }

    public void updateTransformData(int i10, float[] fArr) {
        MapDuMix mapDuMix = this.f13856l;
        if (mapDuMix == null || mapDuMix.getMarkerManager() == null) {
            return;
        }
        this.f13856l.getMarkerManager().updateTransformData(i10, fArr);
    }

    public void updateUIByClearRoute() {
        C3261kc c3261kc = this.f13851dv;
        if (c3261kc == null || !this.f13820dB) {
            return;
        }
        c3261kc.clearRoute();
    }

    @Override // com.baidu.p055ar.C3258k.a
    public void onSurfaceCreated(Texture texture) {
        Log.d("DuMixController", "surfaceCreated cameraTexture.getId() = " + texture.getId());
        C2922a c2922a = this.f13805cN;
        if (c2922a != null) {
            c2922a.m12814a(texture);
        }
    }

    public void runWithInitConfiguration(NavigationConfiguration navigationConfiguration, PositioningModuleAddListener positioningModuleAddListener) {
        runWithInitConfiguration(navigationConfiguration, positioningModuleAddListener, null);
    }
}
