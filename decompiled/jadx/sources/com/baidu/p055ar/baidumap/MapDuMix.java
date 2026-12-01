package com.baidu.p055ar.baidumap;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.p055ar.ARType;
import com.baidu.p055ar.C3004by;
import com.baidu.p055ar.C3005bz;
import com.baidu.p055ar.C3023cb;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3271km;
import com.baidu.p055ar.C3276kr;
import com.baidu.p055ar.DefaultParams;
import com.baidu.p055ar.DefinedLuaListener;
import com.baidu.p055ar.DuMixCallback;
import com.baidu.p055ar.DuMixController;
import com.baidu.p055ar.DuMixErrorType;
import com.baidu.p055ar.DuMixInput;
import com.baidu.p055ar.DuMixOutput;
import com.baidu.p055ar.InterfaceC3008ca;
import com.baidu.p055ar.InterfaceC3044cv;
import com.baidu.p055ar.ability.AbilityType;
import com.baidu.p055ar.arrender.FrameRenderListener;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.arrender.IGLRenderer;
import com.baidu.p055ar.baidumap.bean.CommandDate;
import com.baidu.p055ar.baidumap.bean.CommandType;
import com.baidu.p055ar.baidumap.bean.VpasResource;
import com.baidu.p055ar.bean.Watermark;
import com.baidu.p055ar.content.IARCaseInfo;
import com.baidu.p055ar.lua.LuaMsgListener;
import com.baidu.p055ar.marker.IMarker;
import com.baidu.p055ar.photo.PhotoCallback;
import com.baidu.p055ar.record.IRecord;
import com.baidu.p055ar.record.RecordCallback;
import com.umeng.analytics.pro.C11869f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MapDuMix implements CaseDownloadListener, IMapDuMix, LuaMsgListener, IRecord {

    /* JADX INFO: renamed from: lQ */
    private static volatile MapDuMix f14196lQ;

    /* JADX INFO: renamed from: lF */
    private DuMixController f14197lF;

    /* JADX INFO: renamed from: lJ */
    private MapDuMixCallback f14198lJ;

    /* JADX INFO: renamed from: lK */
    private ILocationService f14199lK;

    /* JADX INFO: renamed from: lL */
    private C3005bz f14200lL;

    /* JADX INFO: renamed from: lM */
    private String f14201lM;

    /* JADX INFO: renamed from: lN */
    private InterfaceC2979a f14202lN;

    /* JADX INFO: renamed from: lO */
    private VpasResource f14203lO;

    /* JADX INFO: renamed from: lP */
    private boolean f14204lP;

    /* JADX INFO: renamed from: lx */
    private CaseStateListener f14205lx;
    private Context mContext;

    /* JADX INFO: renamed from: p */
    private MapDuMixParams f14206p;

    /* JADX INFO: renamed from: v */
    private C3004by f14207v;

    /* JADX INFO: renamed from: com.baidu.ar.baidumap.MapDuMix$a */
    public interface InterfaceC2979a {
        void onCaseQueryResult(IARCaseInfo iARCaseInfo);
    }

    private MapDuMix(Context context, MapDuMixParams mapDuMixParams) {
        boolean zM13093b = m13093b(context, "libdumixar.so");
        this.f14204lP = zM13093b;
        if (!zM13093b) {
            C3264kf.m14458b("MapDuMix", "MapDuMix create error!!! As libEglCore.so not exists!!!");
            return;
        }
        this.mContext = context.getApplicationContext();
        m13091a(mapDuMixParams);
        m13101f(this.mContext);
    }

    /* JADX INFO: renamed from: a */
    private void m13091a(MapDuMixParams mapDuMixParams) {
        this.f14206p = mapDuMixParams;
        DefaultParams defaultParams = new DefaultParams();
        defaultParams.setRenderPipeline("filter_pipeline = function()\n\n    fm = ae.FilterManager:get_instance();\n\n    engine_filter = fm:create_filter(\"EngineFilter\", \"globalEngineFilter\", true);\n    fm:update_property_int(engine_filter, \"is_enable\", 1);\n    fm:reset_pipeline();\n\n    fm:connect_filter_to_camera(engine_filter);\n    fm:connect_filter_to_output(engine_filter);\n\nend\n\nfilter_pipeline()\n\n");
        defaultParams.setUseBeautyFilter(false);
        defaultParams.setUseFaceFilter(false);
        defaultParams.setUseMakeupFilter(false);
        defaultParams.setUseTextureIO(mapDuMixParams.isUseTextureIO());
        defaultParams.setShareContext(mapDuMixParams.getShareContext());
        defaultParams.setUseInputSizeInEngine(false);
        defaultParams.setRecordAutoCrop(true);
        defaultParams.setOBRConfig(mapDuMixParams.getOBRConfig());
        DuMixController duMixController = DuMixController.getInstance(this.mContext, defaultParams);
        this.f14197lF = duMixController;
        this.f14200lL = new C3005bz(duMixController, mapDuMixParams);
    }

    /* JADX INFO: renamed from: b */
    private boolean m13093b(Context context, String str) {
        if (C3276kr.m14519a("com.baidu.ar.remoteres.RemoteResLoader", context.getClassLoader())) {
            return new File(DuMixController.getSoDownLoadDir(context), str).exists();
        }
        return true;
    }

    /* JADX INFO: renamed from: cn */
    private C3004by.a m13095cn() {
        return new C3004by.a() { // from class: com.baidu.ar.baidumap.MapDuMix.1
            @Override // com.baidu.p055ar.C3004by.a
            /* JADX INFO: renamed from: b */
            public void mo13103b(IARCaseInfo iARCaseInfo) {
                if (MapDuMix.this.f14202lN != null) {
                    MapDuMix.this.f14202lN.onCaseQueryResult(iARCaseInfo);
                }
                if (iARCaseInfo == null || TextUtils.isEmpty(iARCaseInfo.getArCasePath()) || MapDuMix.this.f14197lF == null) {
                    return;
                }
                boolean zM14493n = C3271km.m14493n(new File(iARCaseInfo.getArCasePath()));
                MapDuMix mapDuMix = MapDuMix.this;
                if (zM14493n) {
                    mapDuMix.f14197lF.loadCase(ARType.valueOf(iARCaseInfo.getARType()), iARCaseInfo.getArCasePath(), iARCaseInfo.getARKey());
                } else {
                    mapDuMix.loadCase(iARCaseInfo.getARKey());
                }
            }
        };
    }

    /* JADX INFO: renamed from: co */
    private DuMixCallback m13096co() {
        return new DuMixCallback() { // from class: com.baidu.ar.baidumap.MapDuMix.3
            @Override // com.baidu.p055ar.DuMixCallback
            public void onCaseCreate(boolean z10, String str, String str2) {
                if (MapDuMix.this.f14205lx != null) {
                    MapDuMix.this.f14205lx.onCaseCreated(z10, str2, str);
                    if (z10 && MapDuMix.this.f14203lO != null && MapDuMix.this.f14203lO.getNavigationRes() != null && MapDuMix.this.f14203lO.getNavigationRes().getNavigationContents() != null) {
                        MapDuMix mapDuMix = MapDuMix.this;
                        mapDuMix.m13098d(mapDuMix.f14203lO.getNavigationRes().getNavigationContents());
                    }
                }
                if (z10) {
                    C3023cb.m13321o(2);
                }
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onCaseDestroy() {
                if (MapDuMix.this.f14205lx != null) {
                    MapDuMix.this.f14205lx.onCaseDestroy();
                }
                C3023cb.clear();
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onError(DuMixErrorType duMixErrorType, String str, String str2) {
                C3264kf.m14458b("MapDuMix", "onError" + duMixErrorType + ", errorMessage:" + str);
                if ((duMixErrorType == DuMixErrorType.LibraryError || duMixErrorType == DuMixErrorType.LoadCaseError) && MapDuMix.this.f14198lJ != null) {
                    MapDuMix.this.f14198lJ.onError();
                }
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onRelease() {
                if (MapDuMix.this.f14198lJ != null) {
                    MapDuMix.this.f14198lJ.onRelease(true);
                }
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onSetup(boolean z10, DuMixInput duMixInput, DuMixOutput duMixOutput) {
                if (MapDuMix.this.f14198lJ != null) {
                    MapDuMix.this.f14198lJ.onSetup(z10, duMixInput, duMixOutput);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m13098d(List<HashMap<String, Object>> list) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "__update_vpas_content_map");
        HashMap map2 = new HashMap();
        map2.put("content_map", list);
        map.put("event_data", map2);
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.sendMsg2Lua(map);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m13102f(String str, String str2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "__vpas_content_res_ready");
        HashMap map2 = new HashMap();
        map2.put("arkey", str);
        map2.put("resource_path", str2);
        map.put("event_data", map2);
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.sendMsg2Lua(map);
        }
    }

    public static MapDuMix getInstance(Context context, MapDuMixParams mapDuMixParams) {
        if (f14196lQ == null) {
            synchronized (MapDuMix.class) {
                try {
                    if (f14196lQ == null) {
                        f14196lQ = new MapDuMix(context, mapDuMixParams);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14196lQ;
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void addFrameRenderListener(FrameRenderListener frameRenderListener) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.addFrameRenderListener(frameRenderListener);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public boolean addLuaMsgListener(LuaMsgListener luaMsgListener) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null) {
            return false;
        }
        duMixController.addLuaMsgListener(luaMsgListener);
        this.f14197lF.addLuaMsgListener(this);
        return false;
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void cancelAll() {
        C3004by c3004by = this.f14207v;
        if (c3004by != null) {
            c3004by.cancel();
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void cancelCaseDownload(String str) {
        C3004by c3004by = this.f14207v;
        if (c3004by != null) {
            c3004by.m13223O(str);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void changeOutputObject(Object obj, int i10, int i11) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.changeOutputObject(obj, i10, i11);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void changeOutputSize(int i10, int i11) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.changeOutputSize(i10, i11);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void checkCaseUpdate(String str, InterfaceC3044cv interfaceC3044cv) {
        C3004by c3004by = this.f14207v;
        if (c3004by != null) {
            c3004by.checkCaseUpdate(str, interfaceC3044cv);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void clearCase() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.clearCase();
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void doCommand(CommandType commandType, CommandDate commandDate) {
        C3005bz c3005bz = this.f14200lL;
        if (c3005bz != null) {
            c3005bz.doCommand(commandType, commandDate);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void downloadCase(String str, CaseDownloadListener caseDownloadListener) {
        m13101f(this.mContext);
        C3004by c3004by = this.f14207v;
        if (c3004by != null) {
            c3004by.downloadCase(str, caseDownloadListener);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public IARRenderer getARRenderer() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            return duMixController.getARRenderer();
        }
        return null;
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public IGLRenderer getGLRenderer() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            return duMixController.getGLRenderer();
        }
        return null;
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public IMarker getMarkerManager() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null || duMixController.getARProxyManager() == null) {
            return null;
        }
        return this.f14197lF.getARProxyManager().getMarkerAR();
    }

    @Override // com.baidu.p055ar.lua.LuaMsgListener
    public List<String> getMsgKeyListened() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("event_name");
        return arrayList;
    }

    public void getVpasResByBuildingId(Context context, String str, InterfaceC3008ca interfaceC3008ca) {
        C3005bz c3005bz = this.f14200lL;
        if (c3005bz != null) {
            c3005bz.m13229a(context, str, interfaceC3008ca);
        }
    }

    public void getVpsResBySessionId(String str, final OnNavigationInfoCallback onNavigationInfoCallback) {
        C3005bz c3005bz = this.f14200lL;
        if (c3005bz != null) {
            c3005bz.m13232a(str, new InterfaceC3008ca() { // from class: com.baidu.ar.baidumap.MapDuMix.2
                @Override // com.baidu.p055ar.InterfaceC3008ca
                /* JADX INFO: renamed from: a */
                public void mo13104a(boolean z10, String str2, VpasResource vpasResource) {
                    OnNavigationInfoCallback onNavigationInfoCallback2 = onNavigationInfoCallback;
                    if (onNavigationInfoCallback2 != null) {
                        onNavigationInfoCallback2.onNavInfoResult(z10, str2, vpasResource);
                    }
                    if (vpasResource == null || vpasResource.getNavigationRes() == null) {
                        return;
                    }
                    MapDuMix.this.loadCase("10328131");
                    MapDuMix.this.f14203lO = vpasResource;
                }
            });
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void loadCase(String str) {
        String str2;
        if ((C3023cb.m13320cp() || (str2 = this.f14201lM) == null || !str2.equals(str)) && this.f14207v != null) {
            if (!TextUtils.isEmpty(this.f14201lM)) {
                this.f14207v.m13223O(this.f14201lM);
            }
            this.f14201lM = str;
            this.f14207v.m13222N(str);
            C3023cb.m13321o(1);
        }
    }

    @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
    public void onDownloadFinish(boolean z10, String str, String str2, int i10, String str3) {
        if (z10 && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            m13102f(str, "../../bar_" + str + "/ar");
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "__vpas_content_res_download_failed");
        HashMap map2 = new HashMap();
        map2.put("arkey", str);
        map.put("event_data", map2);
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.sendMsg2Lua(map);
        }
    }

    @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
    public void onDownloadProgress(int i10, String str) {
        C3264kf.m14458b("MapDuMix", "onDownloadProgress:" + i10);
    }

    @Override // com.baidu.p055ar.lua.LuaMsgListener
    public void onLuaMessage(HashMap<String, Object> map) {
        if (map == null || map.keySet().size() < 1 || !map.containsKey("event_name") || !"__vpas_content_prepare_res".equals((String) map.get("event_name"))) {
            return;
        }
        float fFloatValue = ((Float) ((HashMap) map.get("event_data")).get("arkey")).floatValue();
        C3004by c3004by = this.f14207v;
        if (c3004by != null) {
            c3004by.downloadCase(String.valueOf((int) fFloatValue), this);
        }
    }

    @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
    public void onRefused() {
        C3264kf.m14459c("MapDuMix", "onRefused");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            return duMixController.onTouch(view, motionEvent);
        }
        return false;
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void pause() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.pause();
        }
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void pauseRecord() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.pauseRecord();
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void pauseScene() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.pauseScene();
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void release() {
        C3004by c3004by = this.f14207v;
        if (c3004by != null) {
            c3004by.release();
            this.f14207v = null;
        }
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.release();
            this.f14197lF = null;
        }
        C3005bz c3005bz = this.f14200lL;
        if (c3005bz != null) {
            c3005bz.release();
            this.f14200lL = null;
        }
        this.mContext = null;
        f14196lQ = null;
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void removeFrameRenderListener(FrameRenderListener frameRenderListener) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.removeFrameRenderListener(frameRenderListener);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public boolean removeLuaMsgListener(LuaMsgListener luaMsgListener) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null) {
            return false;
        }
        duMixController.removeLuaMsgListener(luaMsgListener);
        return false;
    }

    public void render(long j10) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null || duMixController.getARRenderer() == null) {
            return;
        }
        this.f14197lF.getARRenderer().render(j10);
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void resume() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.resume();
        }
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void resumeRecord() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.resumeRecord();
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void resumeScene() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.resumeScene();
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public boolean sendLuaScript2Engine(String str) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null) {
            return false;
        }
        duMixController.sendLuaScript2Engine(str);
        return false;
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public boolean sendMsg2Lua(HashMap<String, Object> map) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null) {
            return false;
        }
        duMixController.sendMsg2Lua(map);
        return false;
    }

    public void setCaseQueryResourcecallback(InterfaceC2979a interfaceC2979a) {
        this.f14202lN = interfaceC2979a;
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void setCaseStateListener(CaseStateListener caseStateListener) {
        this.f14205lx = caseStateListener;
        C3004by c3004by = this.f14207v;
        if (c3004by != null) {
            c3004by.setCaseStateListener(caseStateListener);
        }
    }

    public void setDefinedLuaListener(DefinedLuaListener definedLuaListener) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.setDefinedLuaListener(definedLuaListener);
        }
    }

    public void setDownloadComplete() {
        this.f14197lF.setDownloadComplete();
    }

    public void setEulerAngle(float f10, float f11, float f12) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null || duMixController.getARRenderer() == null) {
            return;
        }
        this.f14197lF.getARRenderer().setRootNodeEulerAngle(f10, f11, f12);
    }

    public void setFieldOfView(float f10) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null || duMixController.getARRenderer() == null) {
            return;
        }
        this.f14197lF.getARRenderer().setFieldOfView(f10);
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void setLocationService(ILocationService iLocationService) {
        this.f14199lK = iLocationService;
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void setRecordWatermark(Watermark watermark) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.setRecordWatermark(watermark);
        }
    }

    public void setRotation(float f10, float f11, float f12) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null || duMixController.getARRenderer() == null) {
            return;
        }
        this.f14197lF.getARRenderer().setRootNodeRotation(f10, f11, f12);
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void setup(DuMixInput duMixInput, DuMixOutput duMixOutput, MapDuMixCallback mapDuMixCallback) {
        this.f14198lJ = mapDuMixCallback;
        if (!this.f14204lP) {
            mapDuMixCallback.onError();
            return;
        }
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.setup(duMixInput, duMixOutput, m13096co());
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public boolean startAbility(AbilityType abilityType, HashMap<String, Object> map) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null || abilityType == null) {
            return false;
        }
        return duMixController.startAbility(abilityType, map);
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void startMarker() {
        if (this.f14197lF == null || this.f14206p == null) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        if (this.f14206p.getInitGPSInfo() != null) {
            map.put("lat", Double.valueOf(this.f14206p.getInitGPSInfo()[0]));
            map.put(C11869f.f67377D, Double.valueOf(this.f14206p.getInitGPSInfo()[1]));
        }
        if (!TextUtils.isEmpty(this.f14206p.getBuildingId())) {
            map.put("building_id", this.f14206p.getBuildingId());
        }
        MapDuMixParams mapDuMixParams = this.f14206p;
        if (mapDuMixParams != null && !TextUtils.isEmpty(mapDuMixParams.getCuid())) {
            map.put("cuid", this.f14206p.getCuid());
        }
        map.put("camera_input_width", Integer.valueOf(this.f14206p.getWidth()));
        map.put("camera_input_height", Integer.valueOf(this.f14206p.getHeight()));
        this.f14197lF.startAbility(AbilityType.VPAS_MARKER, map);
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void startRecord(String str, long j10, RecordCallback recordCallback) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.startRecord(str, j10, recordCallback);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public boolean stopAbility(AbilityType abilityType) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController == null || abilityType == null) {
            return false;
        }
        return duMixController.stopAbility(abilityType);
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void stopMarker() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.stopAbility(AbilityType.VPAS_MARKER);
        }
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void stopRecord() {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.stopRecord();
        }
    }

    public void takePicture(String str, PhotoCallback photoCallback) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.takePicture(str, photoCallback);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m13101f(Context context) {
        if (this.f14207v != null || context == null) {
            return;
        }
        C3004by c3004by = new C3004by(context);
        this.f14207v = c3004by;
        c3004by.setCaseStateListener(this.f14205lx);
        this.f14207v.m13224a(m13095cn());
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void loadCase(String str, ARType aRType) {
        if (this.f14207v != null) {
            if (!TextUtils.isEmpty(this.f14201lM)) {
                this.f14207v.m13223O(this.f14201lM);
            }
            this.f14201lM = str;
            this.f14207v.m13222N(str);
        }
    }

    @Override // com.baidu.p055ar.baidumap.IMapDuMix
    public void loadCase(String str, String str2) {
        DuMixController duMixController = this.f14197lF;
        if (duMixController != null) {
            duMixController.loadCase(str, str2);
        }
    }
}
