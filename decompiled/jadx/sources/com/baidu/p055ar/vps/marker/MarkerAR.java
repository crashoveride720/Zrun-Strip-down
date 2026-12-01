package com.baidu.p055ar.vps.marker;

import android.opengl.Matrix;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.AbstractC3049d;
import com.baidu.p055ar.AbstractC3058dc;
import com.baidu.p055ar.C3069dk;
import com.baidu.p055ar.C3128fh;
import com.baidu.p055ar.C3132fk;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3276kr;
import com.baidu.p055ar.C3328mj;
import com.baidu.p055ar.C3329mk;
import com.baidu.p055ar.C3341mw;
import com.baidu.p055ar.C3342mx;
import com.baidu.p055ar.C3344mz;
import com.baidu.p055ar.C3346na;
import com.baidu.p055ar.C3349nd;
import com.baidu.p055ar.C3352ng;
import com.baidu.p055ar.C3353nh;
import com.baidu.p055ar.C3356nk;
import com.baidu.p055ar.C3357nl;
import com.baidu.p055ar.C3358nm;
import com.baidu.p055ar.C3360no;
import com.baidu.p055ar.C3361np;
import com.baidu.p055ar.EnumC3124fd;
import com.baidu.p055ar.EnumC3343my;
import com.baidu.p055ar.InterfaceC3061df;
import com.baidu.p055ar.InterfaceC3129fi;
import com.baidu.p055ar.InterfaceC3145fx;
import com.baidu.p055ar.InterfaceC3147fz;
import com.baidu.p055ar.InterfaceC3324mf;
import com.baidu.p055ar.InterfaceC3331mm;
import com.baidu.p055ar.InterfaceC3333mo;
import com.baidu.p055ar.InterfaceC3337ms;
import com.baidu.p055ar.InterfaceC3350ne;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import com.baidu.p055ar.arplay.representation.Vector3f;
import com.baidu.p055ar.arplay.representation.Vector4f;
import com.baidu.p055ar.marker.IMakerAxisCallback;
import com.baidu.p055ar.marker.IMarker;
import com.baidu.p055ar.marker.IMarkerLocationTimeCallBack;
import com.baidu.p055ar.marker.IMarkerStateListener;
import com.baidu.p055ar.marker.MarkerFrameInfo;
import com.baidu.p055ar.marker.OnCoordinateBoundListener;
import com.baidu.p055ar.marker.OnEulerAngleCallback;
import com.baidu.p055ar.marker.OnTrackerSessionCallback;
import com.baidu.p055ar.marker.PositioningModuleAddListener;
import com.baidu.p055ar.marker.TrackerType;
import com.baidu.p055ar.marker.model.Existance;
import com.baidu.p055ar.marker.model.LocationMarkerData;
import com.baidu.p055ar.marker.model.Segments;
import com.baidu.p055ar.marker.model.TranslationPrior;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11869f;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MarkerAR extends AbstractC3049d implements IMarker, InterfaceC3337ms, C3358nm.a {

    /* JADX INFO: renamed from: FX */
    private C3353nh f16200FX;

    /* JADX INFO: renamed from: FY */
    private IMarkerStateListener f16201FY;

    /* JADX INFO: renamed from: FZ */
    private C3352ng f16202FZ;

    /* JADX INFO: renamed from: Ga */
    private IMakerAxisCallback f16203Ga;

    /* JADX INFO: renamed from: Gc */
    private float f16205Gc;

    /* JADX INFO: renamed from: Gd */
    private C3356nk f16206Gd;

    /* JADX INFO: renamed from: Ge */
    private C3357nl f16207Ge;

    /* JADX INFO: renamed from: Gf */
    private C3342mx f16208Gf;

    /* JADX INFO: renamed from: Gg */
    private C3341mw f16209Gg;

    /* JADX INFO: renamed from: Gh */
    private C3346na f16210Gh;

    /* JADX INFO: renamed from: Gi */
    private boolean f16211Gi;

    /* JADX INFO: renamed from: Gk */
    private boolean f16213Gk;

    /* JADX INFO: renamed from: Gn */
    private boolean f16216Gn;

    /* JADX INFO: renamed from: Gp */
    private float[] f16218Gp;

    /* JADX INFO: renamed from: Gq */
    private boolean f16219Gq;

    /* JADX INFO: renamed from: Gr */
    private float[] f16220Gr;

    /* JADX INFO: renamed from: Gw */
    private TrackerType f16225Gw;

    /* JADX INFO: renamed from: Gx */
    private C3506b f16226Gx;

    /* JADX INFO: renamed from: Gy */
    private boolean f16227Gy;

    /* JADX INFO: renamed from: Gz */
    boolean f16228Gz;

    /* JADX INFO: renamed from: cP */
    private OnEulerAngleCallback f16230cP;

    /* JADX INFO: renamed from: df */
    private OnCoordinateBoundListener f16231df;

    /* JADX INFO: renamed from: dl */
    private boolean f16232dl;

    /* JADX INFO: renamed from: ds */
    private PositioningModuleAddListener f16233ds;
    private IMarkerLocationTimeCallBack iMarkerLocationTimeCallBack;
    private InterfaceC3145fx iMarkerPositionCallback;
    private OnTrackerSessionCallback mOnTrackerSessionCallback;

    /* JADX INFO: renamed from: sW */
    private InterfaceC3129fi f16234sW;

    /* JADX INFO: renamed from: tQ */
    private InterfaceC3147fz f16235tQ;

    /* JADX INFO: renamed from: vG */
    private int f16236vG;

    /* JADX INFO: renamed from: Gb */
    private float f16204Gb = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: ag */
    private HashMap<String, Object> f16229ag = null;

    /* JADX INFO: renamed from: Gj */
    private float[] f16212Gj = new float[16];

    /* JADX INFO: renamed from: Gl */
    private float[] f16214Gl = null;

    /* JADX INFO: renamed from: Gm */
    private int f16215Gm = -1;

    /* JADX INFO: renamed from: Go */
    private C3329mk f16217Go = new C3329mk();

    /* JADX INFO: renamed from: Gs */
    private C3358nm f16221Gs = new C3358nm(10000);

    /* JADX INFO: renamed from: Gt */
    private C3358nm f16222Gt = new C3358nm(30000);

    /* JADX INFO: renamed from: Gu */
    private List<Segments> f16223Gu = new ArrayList();

    /* JADX INFO: renamed from: Gv */
    private int f16224Gv = -1;

    /* JADX INFO: renamed from: com.baidu.ar.vps.marker.MarkerAR$a */
    public class C3505a implements InterfaceC3350ne {

        /* JADX INFO: renamed from: FX */
        private C3353nh f16241FX;

        public C3505a(C3353nh c3353nh) {
            this.f16241FX = c3353nh;
        }

        @Override // com.baidu.p055ar.InterfaceC3350ne
        /* JADX INFO: renamed from: d */
        public void mo14772d(float f10, float f11, float f12) {
            C3353nh c3353nh = this.f16241FX;
            if (c3353nh != null) {
                c3353nh.m14786e(f10, f11, f12);
            }
            if (MarkerAR.this.f16202FZ != null) {
                MarkerAR.this.f16202FZ.m14776E(new float[]{f10, f11, f12});
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.vps.marker.MarkerAR$b */
    public class C3506b implements InterfaceC3129fi {

        /* JADX INFO: renamed from: GB */
        private C3356nk f16244GB;

        public C3506b(C3356nk c3356nk) {
            this.f16244GB = c3356nk;
        }

        public void clear() {
            this.f16244GB = null;
        }

        @Override // com.baidu.p055ar.InterfaceC3129fi
        public void onImuUpdate(C3128fh c3128fh) {
            C3356nk c3356nk = this.f16244GB;
            if (c3356nk != null && c3128fh != null) {
                c3356nk.m14801F(c3128fh.getMatrix());
            }
            if (MarkerAR.this.f16202FZ == null || c3128fh == null) {
                return;
            }
            MarkerAR.this.f16202FZ.m14775D(c3128fh.getMatrix());
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.vps.marker.MarkerAR$c */
    public class C3507c implements InterfaceC3129fi {

        /* JADX INFO: renamed from: FX */
        private C3353nh f16245FX;

        public C3507c(C3353nh c3353nh) {
            this.f16245FX = c3353nh;
        }

        @Override // com.baidu.p055ar.InterfaceC3129fi
        public void onImuUpdate(C3128fh c3128fh) {
            C3353nh c3353nh = this.f16245FX;
            if (c3353nh != null) {
                c3353nh.m14785d(c3128fh.getMatrix(), c3128fh.m13705dV());
            }
            if (MarkerAR.this.f16202FZ == null || c3128fh == null) {
                return;
            }
            MarkerAR.this.f16202FZ.m14775D(c3128fh.getMatrix());
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.vps.marker.MarkerAR$d */
    public class C3508d implements C3358nm.a {
        private C3508d() {
        }

        @Override // com.baidu.p055ar.C3358nm.a
        public void onTick() {
            if (MarkerAR.this.f16218Gp != null) {
                HashMap map = new HashMap();
                map.put(StatisticConstants.NAVIGATION_SHOW_LAT, String.valueOf(MarkerAR.this.f16218Gp[0]));
                map.put(StatisticConstants.NAVIGATION_SHOW_LNG, String.valueOf(MarkerAR.this.f16218Gp[1]));
                if (MarkerAR.this.f16220Gr != null) {
                    map.put(StatisticConstants.NAVIGATION_SHOW_POSE, Arrays.toString(MarkerAR.this.f16220Gr));
                }
                if (MarkerAR.this.f16224Gv == 3) {
                    map.put("type", "3DOF");
                }
                StatisticApi.onEvent(StatisticConstants.NAVIGATION_SHOW_TRAVEL, map);
                MarkerAR.this.f16219Gq = false;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15207a(double[] dArr, float f10, String str) {
        float[] locationTransforms;
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh == null || dArr == null || dArr.length <= 0 || (locationTransforms = c3353nh.m14787iP().getLocationTransforms()) == null) {
            return;
        }
        float[] fArrM15210a = m15210a(new float[]{(float) dArr[0], (float) dArr[1], LlmConfig.TEMPERATURE_MIN, 1.0f}, new double[]{locationTransforms[0], locationTransforms[1], locationTransforms[2], 0.0d, locationTransforms[3], locationTransforms[4], locationTransforms[5], 0.0d, locationTransforms[6], locationTransforms[7], locationTransforms[8], 0.0d, locationTransforms[9], locationTransforms[10], locationTransforms[11], 1.0d});
        Vector3f vector3f = new Vector3f();
        vector3f.setX(fArrM15210a[0]);
        vector3f.setY(fArrM15210a[1]);
        vector3f.setZ(this.f16204Gb - 1.0f);
        Vector3f vector3f2 = new Vector3f();
        vector3f2.setX(f10);
        vector3f2.setY(f10);
        vector3f2.setZ(f10);
        m15205a(str, vector3f, vector3f2, new Vector4f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f));
    }

    /* JADX INFO: renamed from: b */
    private void m15212b(Vector3f vector3f) {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__vpas_update_user_position");
            HashMap map2 = new HashMap();
            map2.put("position", vector3f);
            map.put("event_data", map2);
            m13399d(map);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m15222i(float f10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        m15228j(f10);
    }

    /* JADX INFO: renamed from: iA */
    private void m15223iA() {
        C3341mw c3341mw;
        C3357nl c3357nl;
        if (this.f16211Gi || this.f16228Gz || !this.f16213Gk || (c3341mw = this.f16209Gg) == null || !c3341mw.mo14698iq() || !this.f16209Gg.m14694im() || (c3357nl = this.f16207Ge) == null || !c3357nl.mo14702is()) {
            return;
        }
        boolean zBindingCoordinate = bindingCoordinate();
        this.f16228Gz = true;
        PositioningModuleAddListener positioningModuleAddListener = this.f16233ds;
        if (positioningModuleAddListener != null) {
            positioningModuleAddListener.addPositioningResult(zBindingCoordinate);
        }
    }

    /* JADX INFO: renamed from: ix */
    private void m15224ix() {
        if (this.f16208Gf == null) {
            C3342mx c3342mx = new C3342mx();
            this.f16208Gf = c3342mx;
            c3342mx.m14738a(this);
            Matrix.setIdentityM(this.f16212Gj, 0);
        }
    }

    /* JADX INFO: renamed from: iy */
    private void m15225iy() {
        C3341mw c3341mw;
        if (this.f16224Gv != 3 || this.f16211Gi || (c3341mw = this.f16209Gg) == null || !c3341mw.m14694im()) {
            return;
        }
        boolean zM14745iD = this.f16208Gf.m14745iD();
        PositioningModuleAddListener positioningModuleAddListener = this.f16233ds;
        if (positioningModuleAddListener != null) {
            positioningModuleAddListener.addPositioningResult(zM14745iD);
        }
        this.f16211Gi = zM14745iD;
    }

    /* JADX INFO: renamed from: iz */
    private void m15226iz() {
        bindingCoordinate();
        if (this.f16223Gu.size() > 0) {
            postNavigationRoute(this.f16223Gu);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m15228j(float f10) {
        this.f16205Gc = f10;
        if (!this.f16216Gn || f10 <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "__update_fov");
        HashMap map2 = new HashMap();
        map2.put("fov", Float.valueOf(f10));
        map.put("event_data", map2);
        m13399d(map);
    }

    /* JADX INFO: renamed from: u */
    private void m15232u(HashMap<String, Object> map) {
        String str;
        if (map != null) {
            double[] dArr = new double[2];
            String str2 = null;
            try {
                dArr[0] = ((Double) map.get("lat")).doubleValue();
                dArr[1] = ((Double) map.get(C11869f.f67377D)).doubleValue();
            } catch (Exception unused) {
                C3264kf.m14458b("MarkerAR", "initMarker gpsInfo error!!!");
                dArr = null;
            }
            try {
                str = (String) map.get("building_id");
            } catch (Exception unused2) {
                C3264kf.m14458b("MarkerAR", "initMarker buildingId error!!!");
                str = null;
            }
            this.f16200FX.m14787iP().setMapIndoorParams(dArr, str);
            try {
                str2 = (String) map.get("cuid");
            } catch (Exception unused3) {
                C3264kf.m14458b("MarkerAR", "initMarker cuid error!!!");
            }
            this.f16200FX.m14787iP().setBaiduMapCuid(str2);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public boolean bindingCoordinate() {
        C3342mx c3342mx = this.f16208Gf;
        if (c3342mx == null) {
            return false;
        }
        boolean zM14745iD = c3342mx.m14745iD();
        this.f16211Gi = zM14745iD;
        return zM14745iD;
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void choiceOneCoordinate(LocationMarkerData locationMarkerData) {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh == null || c3353nh.m14787iP() == null) {
            return;
        }
        this.f16200FX.m14787iP().choiceOneCoordinate(locationMarkerData);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void clearNavigationRoute() {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__reset_navigation_route");
            m13399d(map);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void clearRoute() {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__remove_navi_route");
            m13399d(map);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public float[] convertLatLngFromPosition(float f10, float f11) {
        return this.f16208Gf.m14736A(new float[]{f10, f11, LlmConfig.TEMPERATURE_MIN, 1.0f});
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public float[] convertPositionFromLatlng(float[] fArr) {
        return this.f16208Gf.m14748r(new float[]{fArr[0], fArr[1]});
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void createSession() {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh == null || c3353nh.m14787iP() == null) {
            return;
        }
        this.f16200FX.m14787iP().createSession(this.f16225Gw);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public float[] getGeolocationByTransform() {
        C3342mx c3342mx = this.f16208Gf;
        return (c3342mx == null || c3342mx.m14744iC() == null) ? new float[2] : new float[]{this.f16208Gf.m14744iC().f15774GU.f15734FH, this.f16208Gf.m14744iC().f15774GU.f15733FG};
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void hideFinalPoint() {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__hide_final_point");
            m13399d(map);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void hideNavigationContent() {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__vpas_content_res_hide");
            m13399d(map);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void initMarkerByTrackerType(TrackerType trackerType) {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh == null || c3353nh.m14787iP() == null) {
            return;
        }
        this.f16200FX.m14787iP().initMarkerByTrackerType(trackerType);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public float[] location2ScreenPoint(float[] fArr) {
        return m13404t() != null ? m13404t().location2ScreenPoint(fArr) : new float[0];
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void onCaseCreate(String str) {
        super.onCaseCreate(str);
        this.f16216Gn = true;
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void onCaseDestroy() {
        this.f16216Gn = false;
        super.onCaseDestroy();
    }

    @Override // com.baidu.p055ar.C3358nm.a
    public void onTick() {
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void openDataMock() {
        this.f16227Gy = true;
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void openDataRecorde() {
        if (C3276kr.m14519a("com.baidu.ar.maprecord.NavigationRecoderController", getContext().getClassLoader())) {
            int iIntValue = ((Integer) this.f16229ag.get("camera_input_width")).intValue();
            int iIntValue2 = ((Integer) this.f16229ag.get("camera_input_height")).intValue();
            if (this.f16202FZ == null) {
                this.f16202FZ = new C3352ng(getContext(), iIntValue, iIntValue2);
            }
            C3352ng c3352ng = this.f16202FZ;
            if (c3352ng != null) {
                m13384a(c3352ng, (InterfaceC3061df) null);
            }
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void pause() {
        super.pause();
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh != null) {
            c3353nh.pause();
            C3349nd.m14770iM().onStop();
        }
        C3352ng c3352ng = this.f16202FZ;
        if (c3352ng != null) {
            c3352ng.pause();
            this.f16202FZ = null;
        }
        this.f16228Gz = false;
        this.f16211Gi = false;
        C3357nl c3357nl = this.f16207Ge;
        if (c3357nl != null) {
            c3357nl.reset();
        }
        C3506b c3506b = this.f16226Gx;
        if (c3506b != null) {
            c3506b.clear();
            this.f16226Gx = null;
        }
        this.f16207Ge = null;
        this.f16209Gg = null;
        C3342mx c3342mx = this.f16208Gf;
        if (c3342mx != null) {
            c3342mx.clear();
        }
        m13386a(this.f16234sW);
    }

    @Override // com.baidu.p055ar.InterfaceC3337ms
    public void positioningServiceDidUpdateGeoHeading(float f10, float f11) {
        IMarkerStateListener iMarkerStateListener = this.f16201FY;
        if (iMarkerStateListener != null) {
            iMarkerStateListener.compassResult(f10);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3337ms
    public void positioningServiceDidUpdateGeoLocalTransform() {
        OnCoordinateBoundListener onCoordinateBoundListener = this.f16231df;
        if (onCoordinateBoundListener != null) {
            onCoordinateBoundListener.onCoordinateBound();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3337ms
    public void positioningServiceDidUpdateLocalTransform(float[] fArr) {
        if (fArr == null || fArr.length <= 0) {
            return;
        }
        if (!this.f16219Gq) {
            this.f16219Gq = true;
            this.f16220Gr = new float[16];
            for (int i10 = 0; i10 < fArr.length; i10++) {
                this.f16220Gr[i10] = fArr[i10];
            }
        }
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        matrixf4x4.setMatrixValues(fArr);
        if (m13404t() != null && this.f16216Gn) {
            m13404t().updateTransforms(matrixf4x4);
            C3352ng c3352ng = this.f16202FZ;
            if (c3352ng != null) {
                c3352ng.m14779z(matrixf4x4.matrix);
            }
        }
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[14];
        this.f16204Gb = f12;
        int i11 = this.f16236vG + 1;
        this.f16236vG = i11;
        if (i11 >= 30) {
            this.f16236vG = 0;
            m15212b(new Vector3f(f10, f11, f12));
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3337ms
    public void positioningServiceDidupdateGeoLocation(C3344mz c3344mz) {
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postARRoute(List<Vector3f> list) {
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(String.valueOf(i10), list.get(i10));
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("event_name", "__add_navi_route");
        HashMap map3 = new HashMap();
        map3.put("ctrl_points", map);
        map3.put("ctrl_points_count", Integer.valueOf(map.size()));
        map2.put("event_data", map3);
        m13399d(map2);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postArrow(String str, int i10, double[] dArr, double[] dArr2, double[] dArr3, float f10, float f11) throws Throwable {
        float[] locationTransforms = this.f16200FX.m14787iP().getLocationTransforms();
        this.f16210Gh.mo14703it();
        if (locationTransforms == null) {
            return;
        }
        float[] fArr = {(float) dArr[0], (float) dArr[1], LlmConfig.TEMPERATURE_MIN, 1.0f};
        float[] fArr2 = {(float) dArr2[0], (float) dArr2[1], LlmConfig.TEMPERATURE_MIN, 1.0f};
        double[] dArr4 = {locationTransforms[0], locationTransforms[1], locationTransforms[2], 0.0d, locationTransforms[3], locationTransforms[4], locationTransforms[5], 0.0d, locationTransforms[6], locationTransforms[7], locationTransforms[8], 0.0d, locationTransforms[9], locationTransforms[10], locationTransforms[11], 1.0d};
        float[] fArrM15210a = m15210a(fArr, dArr4);
        float[] fArrM15210a2 = m15210a(fArr2, dArr4);
        Vector3f vector3f = new Vector3f();
        vector3f.setX(fArrM15210a[0]);
        vector3f.setY(fArrM15210a[1]);
        vector3f.setZ(this.f16204Gb - f11);
        Vector3f vector3f2 = new Vector3f();
        vector3f2.setX(f10);
        vector3f2.setY(f10);
        vector3f2.setZ(f10);
        Vector4f vector4fM14817a = C3361np.m14817a(fArrM15210a2[0] - fArrM15210a[0], fArrM15210a2[1] - fArrM15210a[1], i10);
        m15206a("__add_navi_arrow", vector3f, vector3f2, vector4fM14817a, str);
        C3264kf.m14459c("post", "positionVec:" + Arrays.toString(vector3f.toArray()) + ",rotationVec :" + Arrays.toString(vector4fM14817a.toArray()));
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postFinalArrow(String str, double[] dArr) {
        float[] locationTransforms = this.f16200FX.m14787iP().getLocationTransforms();
        if (locationTransforms == null) {
            return;
        }
        float[] fArrM15210a = m15210a(new float[]{(float) dArr[0], (float) dArr[1], LlmConfig.TEMPERATURE_MIN, 1.0f}, new double[]{locationTransforms[0], locationTransforms[1], locationTransforms[2], 0.0d, locationTransforms[3], locationTransforms[4], locationTransforms[5], 0.0d, locationTransforms[6], locationTransforms[7], locationTransforms[8], 0.0d, locationTransforms[9], locationTransforms[10], locationTransforms[11], 1.0d});
        Vector3f vector3f = new Vector3f();
        vector3f.setX(fArrM15210a[0]);
        vector3f.setY(fArrM15210a[1]);
        vector3f.setZ(this.f16204Gb - 1.0f);
        Vector3f vector3f2 = new Vector3f();
        vector3f2.setX(0.5f);
        vector3f2.setY(0.5f);
        vector3f2.setZ(0.5f);
        m15206a("__show_final_point", vector3f, vector3f2, new Vector4f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f), str);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postLiftDown(double[] dArr, float f10) {
        m15207a(dArr, f10, "__show_navi_lift_down");
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postLiftUp(double[] dArr, float f10) {
        m15207a(dArr, f10, "__show_navi_lift_up");
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postNavigationRoute(List<Segments> list) {
        if (list == null || list.size() <= 0 || this.f16208Gf == null || !this.f16216Gn) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        new ArrayList();
        this.f16223Gu = list;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < list.size()) {
            Segments segments = list.get(i10);
            List<double[]> points = segments.getPoints();
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArray2 = new JSONArray();
            int i11 = 0;
            while (i11 < points.size()) {
                int i12 = i10;
                float[] fArrM14748r = this.f16208Gf.m14748r(new float[]{(float) points.get(i11)[0], (float) points.get(i11)[1]});
                if (fArrM14748r == null) {
                    return;
                }
                arrayList2.add(new Vector3f(fArrM14748r[0], fArrM14748r[1], LlmConfig.TEMPERATURE_MIN));
                try {
                    JSONArray jSONArray3 = new JSONArray();
                    jSONArray3.put((float) points.get(i11)[0]);
                    jSONArray3.put((float) points.get(i11)[1]);
                    jSONArray2.put(jSONArray3);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                i11++;
                i10 = i12;
            }
            int i13 = i10;
            Existance existance = segments.getExistance();
            int pointsCount = segments.getPointsCount();
            HashMap map = new HashMap();
            map.put("points_count", Integer.valueOf(pointsCount));
            map.put("points", arrayList2);
            float[] fArrM14748r2 = this.f16208Gf.m14748r(new float[]{(float) existance.getLatlng()[0], (float) existance.getLatlng()[1]});
            HashMap map2 = new HashMap();
            map2.put("location", new Vector3f(fArrM14748r2[0], fArrM14748r2[1], LlmConfig.TEMPERATURE_MIN));
            map2.put("type", existance.getType());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("points", jSONArray2);
                jSONObject.put("pointsCount", pointsCount);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            if (!TextUtils.isEmpty(existance.getDirectionType())) {
                map2.put("direction_type", existance.getDirectionType());
            }
            if (!TextUtils.isEmpty(existance.getStreetName())) {
                map2.put("street_name", existance.getStreetName());
            }
            map.put("existance", map2);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("type", existance.getType());
                if (!TextUtils.isEmpty(existance.getDirectionType())) {
                    jSONObject2.put("direction_type", existance.getDirectionType());
                }
                jSONObject2.put("street_name", existance.getStreetName());
                JSONArray jSONArray4 = new JSONArray();
                jSONArray4.put(existance.getLatlng()[0]);
                jSONArray4.put(existance.getLatlng()[1]);
                jSONObject2.put("latlng", jSONArray4);
                jSONObject.put("existance", jSONObject2);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
            jSONArray.put(jSONObject);
            arrayList.add(map);
            Log.e("MarkerAR", segments.toString());
            i10 = i13 + 1;
        }
        C3352ng c3352ng = this.f16202FZ;
        if (c3352ng != null) {
            c3352ng.m14777cA(jSONArray.toString());
        }
        HashMap map3 = new HashMap();
        map3.put("segment_count", "" + arrayList.size());
        map3.put("segments", arrayList);
        HashMap map4 = new HashMap();
        map4.put("route", map3);
        HashMap<String, Object> map5 = new HashMap<>();
        map5.put("event_name", "__update_navigation_route");
        map5.put("event_data", map4);
        m13399d(map5);
        m15208a(this.f16214Gl, this.f16232dl);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postRoute(List<double[]> list) {
        float[] locationTransforms;
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh == null || !this.f16216Gn || (locationTransforms = c3353nh.m14787iP().getLocationTransforms()) == null) {
            return;
        }
        double[] dArr = {locationTransforms[0], locationTransforms[1], locationTransforms[2], 0.0d, locationTransforms[3], locationTransforms[4], locationTransforms[5], 0.0d, locationTransforms[6], locationTransforms[7], locationTransforms[8], 0.0d, locationTransforms[9], locationTransforms[10], locationTransforms[11], 1.0d};
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            double[] dArr2 = list.get(i10);
            try {
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put((float) dArr2[0]);
                jSONArray2.put((float) dArr2[1]);
                jSONArray.put(jSONArray2);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            float[] fArrM15210a = m15210a(new float[]{(float) dArr2[0], (float) dArr2[1], LlmConfig.TEMPERATURE_MIN, 1.0f}, dArr);
            Vector3f vector3f = new Vector3f();
            vector3f.setX(fArrM15210a[0]);
            vector3f.setY(fArrM15210a[1]);
            vector3f.setZ(LlmConfig.TEMPERATURE_MIN);
            map.put(String.valueOf(i10), vector3f);
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("event_name", "__add_navi_route");
        HashMap map3 = new HashMap();
        map3.put("ctrl_points", map);
        map3.put("ctrl_points_count", Integer.valueOf(map.size()));
        map2.put("event_data", map3);
        m13399d(map2);
        C3352ng c3352ng = this.f16202FZ;
        if (c3352ng != null) {
            c3352ng.m14777cA(jSONArray.toString());
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void release() {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh != null) {
            c3353nh.release();
            C3349nd.m14770iM().onStop();
            m13383a(this.f16200FX);
            this.f16200FX = null;
        }
        C3506b c3506b = this.f16226Gx;
        if (c3506b != null) {
            c3506b.clear();
            this.f16226Gx = null;
        }
        C3352ng c3352ng = this.f16202FZ;
        if (c3352ng != null) {
            c3352ng.pause();
            this.f16202FZ.release();
            m13383a(this.f16202FZ);
            this.f16202FZ = null;
        }
        this.f16201FY = null;
        this.f16203Ga = null;
        this.iMarkerLocationTimeCallBack = null;
        this.mOnTrackerSessionCallback = null;
        this.f16207Ge = null;
        C3342mx c3342mx = this.f16208Gf;
        if (c3342mx != null) {
            c3342mx.clear();
            this.f16210Gh = null;
            this.f16207Ge = null;
            this.mOnTrackerSessionCallback = null;
            this.f16208Gf = null;
        }
        C3358nm c3358nm = this.f16221Gs;
        if (c3358nm != null) {
            c3358nm.m14805iR();
        }
        C3358nm c3358nm2 = this.f16222Gt;
        if (c3358nm2 != null) {
            c3358nm2.m14805iR();
        }
        super.release();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void releaseMarker() {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh == null || c3353nh.m14787iP() == null) {
            return;
        }
        this.f16200FX.m14787iP().releaseAlgo();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void removeAllArrow() {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__clear_navi_arrow");
            m13399d(map);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void removeArrowByArrowId(String str) {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__remove_navi_arrow");
            HashMap map2 = new HashMap();
            map2.put("id", str);
            map.put("event_data", map2);
            m13399d(map);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void removeLiftDown() {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__hide_navi_lift_down");
            m13399d(map);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void removeLiftUp() {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__hide_navi_lift_up");
            m13399d(map);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void resetMarker() {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh == null || c3353nh.m14787iP() == null) {
            return;
        }
        this.f16200FX.m14787iP().resetAlgo();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void resetNavigationController() {
        C3342mx c3342mx = this.f16208Gf;
        if (c3342mx != null) {
            c3342mx.clear();
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void resume() {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh != null) {
            c3353nh.resume();
            C3349nd.m14770iM().m14771a(getContext(), new C3505a(this.f16200FX));
        }
        m15224ix();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void runAREngineWithNavigation(PositioningModuleAddListener positioningModuleAddListener) {
        this.f16233ds = positioningModuleAddListener;
        if (this.f16207Ge == null) {
            this.f16207Ge = new C3357nl("AREngine", EnumC3343my.Local6Dof.f15773Fr);
        }
        this.f16224Gv = 2;
        this.f16207Ge.m14701a(this.f16208Gf);
        this.f16207Ge.m14700a(new InterfaceC3324mf() { // from class: com.baidu.ar.vps.marker.MarkerAR.1
            @Override // com.baidu.p055ar.InterfaceC3324mf
            /* JADX INFO: renamed from: il */
            public void mo14693il() {
                MarkerAR markerAR = MarkerAR.this;
                markerAR.f16213Gk = markerAR.f16208Gf.m14739a((InterfaceC3333mo) MarkerAR.this.f16207Ge);
                if (MarkerAR.this.f16213Gk) {
                    MarkerAR.this.f16208Gf.m14743c(MarkerAR.this.f16207Ge);
                    MarkerAR.this.f16208Gf.m14741b(MarkerAR.this.f16207Ge);
                    MarkerAR.this.f16209Gg = new C3341mw("Geo", EnumC3343my.GeoHeading.f15773Fr);
                    MarkerAR.this.f16209Gg.m14732a(MarkerAR.this.f16208Gf);
                    MarkerAR.this.f16208Gf.m14737a((InterfaceC3331mm) MarkerAR.this.f16209Gg);
                    MarkerAR.this.f16208Gf.m14742c(MarkerAR.this.f16209Gg);
                    MarkerAR.this.f16208Gf.m14740b(MarkerAR.this.f16209Gg);
                    if (MarkerAR.this.f16214Gl != null) {
                        MarkerAR markerAR2 = MarkerAR.this;
                        markerAR2.updateLocation(markerAR2.f16214Gl, MarkerAR.this.f16215Gm, MarkerAR.this.f16232dl);
                    }
                    if (MarkerAR.this.f16222Gt != null) {
                        MarkerAR.this.f16222Gt.m14804a(new C3508d());
                        MarkerAR.this.f16222Gt.startTimer();
                    }
                }
            }
        });
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void runImuWithNavigation(PositioningModuleAddListener positioningModuleAddListener) {
        this.f16233ds = positioningModuleAddListener;
        if (this.f16206Gd == null) {
            this.f16206Gd = new C3356nk(getContext());
        }
        if (!this.f16227Gy) {
            if (this.f16226Gx == null) {
                this.f16226Gx = new C3506b(this.f16206Gd);
            }
            m15213b(this.f16226Gx);
        }
        this.f16224Gv = 3;
        this.f16206Gd.m14701a(this.f16208Gf);
        this.f16206Gd.m14700a(new InterfaceC3324mf() { // from class: com.baidu.ar.vps.marker.MarkerAR.2
            @Override // com.baidu.p055ar.InterfaceC3324mf
            /* JADX INFO: renamed from: il */
            public void mo14693il() {
                MarkerAR markerAR = MarkerAR.this;
                markerAR.f16213Gk = markerAR.f16208Gf.m14739a((InterfaceC3333mo) MarkerAR.this.f16206Gd);
                if (MarkerAR.this.f16213Gk) {
                    MarkerAR.this.f16208Gf.m14743c(MarkerAR.this.f16206Gd);
                    MarkerAR.this.f16208Gf.m14741b(MarkerAR.this.f16206Gd);
                    MarkerAR.this.f16209Gg = new C3341mw("Geo", EnumC3343my.GeoHeading.f15773Fr);
                    MarkerAR.this.f16209Gg.m14732a(MarkerAR.this.f16208Gf);
                    MarkerAR.this.f16208Gf.m14737a((InterfaceC3331mm) MarkerAR.this.f16209Gg);
                    MarkerAR.this.f16208Gf.m14742c(MarkerAR.this.f16209Gg);
                    MarkerAR.this.f16208Gf.m14740b(MarkerAR.this.f16209Gg);
                }
                if (MarkerAR.this.f16214Gl != null) {
                    MarkerAR markerAR2 = MarkerAR.this;
                    markerAR2.updateLocation(markerAR2.f16214Gl, MarkerAR.this.f16215Gm, MarkerAR.this.f16232dl);
                }
                if (MarkerAR.this.f16222Gt != null) {
                    MarkerAR.this.f16222Gt.m14804a(new C3508d());
                    MarkerAR.this.f16222Gt.startTimer();
                }
            }
        });
        C3352ng c3352ng = this.f16202FZ;
        if (c3352ng != null) {
            m13384a(c3352ng, (InterfaceC3061df) null);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void runPedometerWithNavigation(PositioningModuleAddListener positioningModuleAddListener) {
        if (this.f16210Gh == null) {
            this.f16210Gh = new C3346na("Pedometer-Vpas", EnumC3343my.Local6Dof.f15773Fr | EnumC3343my.GeoHeading.f15773Fr | EnumC3343my.GeoLocation.f15773Fr);
        }
        int iIntValue = ((Integer) this.f16229ag.get("camera_input_width")).intValue();
        int iIntValue2 = ((Integer) this.f16229ag.get("camera_input_height")).intValue();
        this.f16210Gh.m14762b(this.f16208Gf);
        this.f16224Gv = 1;
        if (this.f16200FX == null && this.f16229ag != null) {
            C3353nh c3353nh = new C3353nh(getContext(), iIntValue, iIntValue2, this.f16201FY, this.f16210Gh);
            this.f16200FX = c3353nh;
            if (!this.f16227Gy) {
                m15213b(new C3507c(c3353nh));
                C3349nd.m14770iM().m14771a(getContext(), new C3505a(this.f16200FX));
            }
            m15232u(this.f16229ag);
            this.f16200FX.m14783a(this.mOnTrackerSessionCallback);
            this.f16200FX.m14780a(this.iMarkerPositionCallback);
            this.f16200FX.m14781a(this.iMarkerLocationTimeCallBack);
            m15232u(this.f16229ag);
            C3353nh c3353nh2 = this.f16200FX;
            TrackerType trackerType = TrackerType.STEP_ODOMETRY_ANDROID;
            c3353nh2.m14784a(trackerType);
            this.f16225Gw = trackerType;
            m13384a(this.f16200FX, new InterfaceC3061df() { // from class: com.baidu.ar.vps.marker.MarkerAR.4
                @Override // com.baidu.p055ar.InterfaceC3061df
                /* JADX INFO: renamed from: a */
                public void mo13426a(AbstractC3058dc abstractC3058dc) {
                    C3264kf.m14461cj("addDetector:onDetected");
                }

                @Override // com.baidu.p055ar.InterfaceC3061df
                /* JADX INFO: renamed from: b */
                public void mo13428b(C3069dk c3069dk) {
                    C3264kf.m14461cj("addDetector:onRelease");
                }

                @Override // com.baidu.p055ar.InterfaceC3061df
                /* JADX INFO: renamed from: a */
                public void mo13427a(C3069dk c3069dk) {
                    C3264kf.m14461cj("addDetector:onSetup");
                }
            });
        }
        if (positioningModuleAddListener != null) {
            positioningModuleAddListener.addPositioningResult(true);
        }
        C3352ng c3352ng = this.f16202FZ;
        if (c3352ng != null) {
            m13384a(c3352ng, (InterfaceC3061df) null);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void runVpasWithNavigation(PositioningModuleAddListener positioningModuleAddListener) {
        HashMap<String, Object> map;
        if (this.f16210Gh == null) {
            this.f16210Gh = new C3346na("Vpas", EnumC3343my.Local6Dof.f15773Fr | EnumC3343my.GeoHeading.f15773Fr | EnumC3343my.GeoLocation.f15773Fr);
        }
        this.f16210Gh.m14762b(this.f16208Gf);
        this.f16224Gv = 1;
        if (this.f16200FX == null && (map = this.f16229ag) != null) {
            this.f16200FX = new C3353nh(getContext(), ((Integer) map.get("camera_input_width")).intValue(), ((Integer) this.f16229ag.get("camera_input_height")).intValue(), this.f16201FY, this.f16210Gh);
            m15232u(this.f16229ag);
            C3353nh c3353nh = this.f16200FX;
            TrackerType trackerType = TrackerType.VIO_ARCORE_DATA;
            c3353nh.m14784a(trackerType);
            this.f16225Gw = trackerType;
            this.f16200FX.m14783a(this.mOnTrackerSessionCallback);
            this.f16200FX.m14781a(this.iMarkerLocationTimeCallBack);
            this.f16200FX.m14780a(this.iMarkerPositionCallback);
            m13384a(this.f16200FX, new InterfaceC3061df() { // from class: com.baidu.ar.vps.marker.MarkerAR.3
                @Override // com.baidu.p055ar.InterfaceC3061df
                /* JADX INFO: renamed from: a */
                public void mo13426a(AbstractC3058dc abstractC3058dc) {
                    Log.e("MarkerAR", "onDetected");
                }

                @Override // com.baidu.p055ar.InterfaceC3061df
                /* JADX INFO: renamed from: b */
                public void mo13428b(C3069dk c3069dk) {
                    Log.e("MarkerAR", "onRelease");
                }

                @Override // com.baidu.p055ar.InterfaceC3061df
                /* JADX INFO: renamed from: a */
                public void mo13427a(C3069dk c3069dk) {
                    Log.e("MarkerAR", "onSetup");
                }
            });
        }
        if (positioningModuleAddListener != null) {
            positioningModuleAddListener.addPositioningResult(true);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setAvailableFrame(MarkerFrameInfo markerFrameInfo) {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh != null) {
            c3353nh.m14782a(markerFrameInfo);
        }
        if (markerFrameInfo != null) {
            m15222i(markerFrameInfo.getScaleY());
            C3357nl c3357nl = this.f16207Ge;
            if (c3357nl != null) {
                float[] fArrM14802a = c3357nl.m14802a(markerFrameInfo.getTrackingState(), markerFrameInfo.getOrignalTransform());
                OnEulerAngleCallback onEulerAngleCallback = this.f16230cP;
                if (onEulerAngleCallback != null) {
                    onEulerAngleCallback.onEulerAngleUpdate(fArrM14802a);
                }
            }
            C3352ng c3352ng = this.f16202FZ;
            if (c3352ng != null) {
                c3352ng.m14778d(markerFrameInfo.getOrignalTransform(), markerFrameInfo.getTrackingState());
            }
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setAxisCallback(IMakerAxisCallback iMakerAxisCallback) {
        this.f16203Ga = iMakerAxisCallback;
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setCoordinateBoundListener(OnCoordinateBoundListener onCoordinateBoundListener) {
        this.f16231df = onCoordinateBoundListener;
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setEulerAngleCallback(OnEulerAngleCallback onEulerAngleCallback) {
        this.f16230cP = onEulerAngleCallback;
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setLocationTimeCallBack(IMarkerLocationTimeCallBack iMarkerLocationTimeCallBack) {
        this.iMarkerLocationTimeCallBack = iMarkerLocationTimeCallBack;
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh == null || c3353nh.m14787iP() == null) {
            return;
        }
        this.f16200FX.m14787iP().setMarkerLocationTimeCallBack(this.iMarkerLocationTimeCallBack);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setMarkerARSetupCallback(InterfaceC3147fz interfaceC3147fz) {
        this.f16235tQ = interfaceC3147fz;
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setMarkerStateListener(IMarkerStateListener iMarkerStateListener) {
        this.f16201FY = iMarkerStateListener;
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setPositionCallback(InterfaceC3145fx interfaceC3145fx) {
        this.iMarkerPositionCallback = interfaceC3145fx;
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setTrackerSessionCallback(OnTrackerSessionCallback onTrackerSessionCallback) {
        this.mOnTrackerSessionCallback = onTrackerSessionCallback;
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh != null) {
            c3353nh.m14783a(onTrackerSessionCallback);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void setup(HashMap<String, Object> map) {
        super.setup(map);
        this.f16229ag = map;
        m15224ix();
        InterfaceC3147fz interfaceC3147fz = this.f16235tQ;
        if (interfaceC3147fz != null) {
            interfaceC3147fz.mo12805aj();
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void showNavigationContent() {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__vpas_content_res_show");
            m13399d(map);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void test() {
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateHeading(float f10, float f11) {
        C3341mw c3341mw = this.f16209Gg;
        if (c3341mw != null) {
            c3341mw.updateHeading(f10, f11);
            if (this.f16211Gi && this.f16217Go.m14707g(f11)) {
                m15226iz();
            }
            m15223iA();
            m15225iy();
        }
        C3352ng c3352ng = this.f16202FZ;
        if (c3352ng != null) {
            c3352ng.updateHeading(f10, f11);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateImuData(float[] fArr) {
        C3356nk c3356nk = this.f16206Gd;
        if (c3356nk != null && fArr != null) {
            c3356nk.m14801F(fArr);
        }
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh != null) {
            c3353nh.m14785d(fArr, null);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateLocation(float[] fArr, int i10, boolean z10) {
        if (fArr == null || fArr.length <= 0) {
            return;
        }
        this.f16214Gl = fArr;
        this.f16215Gm = i10;
        this.f16232dl = z10;
        C3352ng c3352ng = this.f16202FZ;
        if (c3352ng != null) {
            c3352ng.updateLocation(fArr, i10, z10);
        }
        this.f16218Gp = new float[]{fArr[0], fArr[1]};
        if (this.f16209Gg != null) {
            C3344mz c3344mz = new C3344mz();
            C3328mj c3328mj = new C3328mj();
            c3328mj.f15734FH = fArr[0];
            c3328mj.f15733FG = fArr[1];
            c3344mz.f15774GU = c3328mj;
            this.f16209Gg.m14733a(c3344mz);
            if (this.f16211Gi && this.f16217Go.m14706a(fArr, i10)) {
                m15226iz();
            }
            if (this.f16208Gf != null && this.f16211Gi && this.f16216Gn) {
                m15208a(fArr, z10);
            }
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateMeters(float f10) {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", "__ar_navi_update_meters");
            HashMap map2 = new HashMap();
            map2.put("meters", Float.valueOf(f10));
            map.put("event_data", map2);
            m13399d(map);
        }
        C3352ng c3352ng = this.f16202FZ;
        if (c3352ng != null) {
            c3352ng.updateMeters(f10);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateMockAccelerometer(float f10, float f11, float f12) {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh != null) {
            c3353nh.m14786e(f10, f11, f12);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateTransformData(int i10, float[] fArr) {
        C3357nl c3357nl = this.f16207Ge;
        if (c3357nl != null) {
            c3357nl.m14802a(i10, fArr);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateTranslationPrior(TranslationPrior translationPrior) {
        C3353nh c3353nh = this.f16200FX;
        if (c3353nh == null || c3353nh.m14787iP() == null) {
            return;
        }
        this.f16200FX.m14787iP().updateTranslationPrior(translationPrior);
    }

    /* JADX INFO: renamed from: b */
    private void m15213b(InterfaceC3129fi interfaceC3129fi) {
        C3132fk c3132fk = new C3132fk();
        c3132fk.m13714a(EnumC3124fd.WORLD);
        c3132fk.m13713C(0);
        c3132fk.m13721y(false);
        c3132fk.m13722z(true);
        c3132fk.m13712A(true);
        m13391a(c3132fk, interfaceC3129fi);
    }

    /* JADX INFO: renamed from: a */
    private void m15205a(String str, Vector3f vector3f, Vector3f vector3f2, Vector4f vector4f) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", str);
        HashMap map2 = new HashMap();
        map2.put("position", vector3f);
        map2.put("scale", vector3f2);
        map2.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, vector4f);
        map.put("event_data", map2);
        m13399d(map);
    }

    /* JADX INFO: renamed from: a */
    private void m15206a(String str, Vector3f vector3f, Vector3f vector3f2, Vector4f vector4f, String str2) {
        if (this.f16216Gn) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("event_name", str);
            HashMap map2 = new HashMap();
            map2.put("position", vector3f);
            map2.put("scale", vector3f2);
            map2.put("id", str2);
            map2.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, vector4f);
            map.put("event_data", map2);
            m13399d(map);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15208a(float[] fArr, boolean z10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "__update_located_location");
        HashMap map2 = new HashMap();
        float[] fArrM14748r = this.f16208Gf.m14748r(new float[]{fArr[0], fArr[1]});
        if (fArrM14748r == null) {
            return;
        }
        map2.put("location", new Vector3f(fArrM14748r[0], fArrM14748r[1], LlmConfig.TEMPERATURE_MIN));
        map2.put("on_route", Integer.valueOf(z10 ? 1 : 0));
        map.put("event_data", map2);
        m13399d(map);
    }

    /* JADX INFO: renamed from: a */
    private float[] m15210a(float[] fArr, double[] dArr) {
        float[] fArr2 = new float[16];
        C3360no.m14815a(fArr2, 0, dArr, 0);
        float[] fArr3 = new float[4];
        Matrix.multiplyMV(fArr3, 0, fArr2, 0, fArr, 0);
        return new float[]{fArr3[0], fArr3[1]};
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postArrow(float f10, float f11, float f12, float f13, int i10) throws Throwable {
        Vector3f vector3f = new Vector3f();
        vector3f.setX(f10);
        vector3f.setY(f11);
        vector3f.setZ(this.f16204Gb - f13);
        Vector3f vector3f2 = new Vector3f();
        vector3f2.setX(0.5f);
        vector3f2.setY(0.5f);
        vector3f2.setZ(0.5f);
        m15206a("__add_navi_arrow", vector3f, vector3f2, C3361np.m14817a(f10, f11, i10), "" + System.currentTimeMillis());
    }
}
