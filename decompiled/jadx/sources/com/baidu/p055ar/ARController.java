package com.baidu.p055ar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import com.baidu.location.LocationConst;
import com.baidu.p055ar.arrender.FrameRenderListener;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.baidumap.CaseDownloadListener;
import com.baidu.p055ar.baidumap.CaseStateListener;
import com.baidu.p055ar.baidumap.MapDuMix;
import com.baidu.p055ar.baidumap.MapDuMixCallback;
import com.baidu.p055ar.baidumap.MapDuMixParams;
import com.baidu.p055ar.base.MsgField;
import com.baidu.p055ar.base.RequestController;
import com.baidu.p055ar.bean.ARResource;
import com.baidu.p055ar.bean.BrowserBean;
import com.baidu.p055ar.bean.DuMixRes;
import com.baidu.p055ar.bean.Watermark;
import com.baidu.p055ar.content.IARCaseInfo;
import com.baidu.p055ar.lua.LuaMsgListener;
import com.baidu.p055ar.obr.OBRConfig;
import com.baidu.p055ar.record.RecordCallback;
import com.baidu.p055ar.recorder.MovieRecorderCallback;
import com.baidu.p055ar.resloader.ArCaseDownloadListener;
import com.baidu.p055ar.vps.IARInnerLocationTransService;
import com.jieli.component.audio.AudioConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes.dex */
public class ARController implements MapDuMix.InterfaceC2979a {

    /* JADX INFO: renamed from: h */
    private DuMixSource f13677h;

    /* JADX INFO: renamed from: i */
    private DuMixTarget f13678i;

    /* JADX INFO: renamed from: j */
    private ARCallback f13679j;

    /* JADX INFO: renamed from: k */
    private C3161gm f13680k;

    /* JADX INFO: renamed from: l */
    private MapDuMix f13681l;

    /* JADX INFO: renamed from: m */
    private AudioManager f13682m;
    private Context mContext;

    /* JADX INFO: renamed from: n */
    private boolean f13683n = false;

    /* JADX INFO: renamed from: o */
    private RequestController f13684o;

    /* JADX INFO: renamed from: p */
    private MapDuMixParams f13685p;

    public ARController(Context context, OBRConfig oBRConfig) {
        this.mContext = context;
        MapDuMixParams mapDuMixParams = new MapDuMixParams();
        this.f13685p = mapDuMixParams;
        mapDuMixParams.setOBRConfig(oBRConfig);
        this.f13681l = MapDuMix.getInstance(context, this.f13685p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m12734a(Map<String, Object> map) {
        int i10;
        if (map == null) {
            return;
        }
        if (map.containsKey("event_name")) {
            if ("vps_recreate_session".equals(map.get("event_name"))) {
                i10 = MsgField.MSG_SESSION_INVALID;
            } else if ("vps_hide_sdk_btn".equals(map.get("event_name"))) {
                i10 = MsgField.MSG_HIDE_UI_BTN;
            }
            outputStateMessage(i10, "");
        }
        if (map.containsKey("id") && ((Integer) map.get("id")).intValue() == 10301) {
            outputStateMessage(1006, "");
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m12737b(String str) {
        return C3271km.m14482cm(C3263ke.m14453ch(str));
    }

    public static boolean isContainMusic(String str) {
        DuMixRes duMixResM13888aX;
        if (TextUtils.isEmpty(str) || !ProjectParams.isHuaweiProject() || (duMixResM13888aX = C3164gp.m13888aX(m12737b(str))) == null) {
            return false;
        }
        return duMixResM13888aX.isContainMusic();
    }

    public static boolean isSupportFrontCamera(String str) {
        DuMixRes duMixResM13888aX;
        if (TextUtils.isEmpty(str) || (duMixResM13888aX = C3164gp.m13888aX(m12737b(str))) == null) {
            return false;
        }
        return duMixResM13888aX.isSupportFrontCamera();
    }

    public void addFrameRenderListener(FrameRenderListener frameRenderListener) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.addFrameRenderListener(frameRenderListener);
        }
    }

    public void cancelDownloadCase(String str) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.cancelCaseDownload(str);
        }
    }

    public void changeCase(DuMixSource duMixSource) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.loadCase(duMixSource.getResFilePath(), duMixSource.getArKey());
        }
    }

    public void changeCloudArState(int i10) {
    }

    public void checkCaseUpdate(String str, final ArCaseDownloadListener arCaseDownloadListener) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.checkCaseUpdate(str, new InterfaceC3044cv() { // from class: com.baidu.ar.ARController.7
                @Override // com.baidu.p055ar.InterfaceC3044cv
                /* JADX INFO: renamed from: a */
                public void mo12741a(String str2, boolean z10, float f10) {
                    ArCaseDownloadListener arCaseDownloadListener2 = arCaseDownloadListener;
                    if (arCaseDownloadListener2 != null) {
                        arCaseDownloadListener2.onCaseUpdate(z10, f10);
                    }
                }
            });
        }
    }

    public void closeVolume() {
        Context context;
        if (this.f13682m == null && (context = this.mContext) != null) {
            this.f13682m = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        }
        AudioManager audioManager = this.f13682m;
        if (audioManager != null) {
            boolean zIsStreamMute = audioManager.isStreamMute(3);
            this.f13683n = zIsStreamMute;
            if (zIsStreamMute) {
                return;
            }
            this.f13682m.adjustStreamVolume(3, -100, 0);
        }
    }

    public void createSession(String str, boolean z10) {
        Log.i("ARController", "createSession");
    }

    public void deleteResourceByArKey(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            C16412h0.m82600a("ar key is null!");
            return;
        }
        String strM14454f = C3263ke.m14454f(this.mContext, str);
        if (!z10) {
            C3271km.m14477a(new File(strM14454f), false);
            return;
        }
        ArrayList<File> arrayListM14488i = C3271km.m14488i(new File(strM14454f));
        String strM12732a = m12732a(str);
        for (File file : arrayListM14488i) {
            if (!file.getAbsolutePath().equals(strM12732a)) {
                C3271km.m14485f(file);
            }
        }
    }

    public void downloadCase(String str, final ArCaseDownloadListener arCaseDownloadListener) {
        if (this.f13681l == null) {
            this.f13681l = MapDuMix.getInstance(this.mContext, this.f13685p);
        }
        this.f13681l.downloadCase(str, new CaseDownloadListener() { // from class: com.baidu.ar.ARController.6
            @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
            public void onDownloadFinish(boolean z10, String str2, String str3, int i10, String str4) {
                ArCaseDownloadListener arCaseDownloadListener2 = arCaseDownloadListener;
                if (arCaseDownloadListener2 != null) {
                    arCaseDownloadListener2.onFinish(str2, z10, str4);
                }
                ARController.this.outputStateMessage(MsgField.MSG_STAT_DOWNLOAD_3D_RES_SUCCESS, "");
                if (z10) {
                    return;
                }
                ARController.this.outputStateMessage(MsgField.IMSG_DEVICE_NOT_SUPPORT, "");
            }

            @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
            public void onDownloadProgress(int i10, String str2) {
                ArCaseDownloadListener arCaseDownloadListener2 = arCaseDownloadListener;
                if (arCaseDownloadListener2 != null) {
                    arCaseDownloadListener2.onProgress(str2, i10);
                }
            }

            @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
            public void onRefused() {
                ARController.this.outputStateMessage(MsgField.IMSG_DEVICE_NOT_SUPPORT, "");
            }
        });
    }

    public IARRenderer getARRenderer() {
        return this.f13681l.getARRenderer();
    }

    public DuMixTarget getDuMixTarget() {
        return this.f13678i;
    }

    public MapDuMix getMapDuMix() {
        return this.f13681l;
    }

    public RequestController getRequestController() {
        return this.f13684o;
    }

    public String getResourcePathByArKey(String str) {
        if (TextUtils.isEmpty(str)) {
            C16412h0.m82600a("ar key is null!");
            return null;
        }
        String strM14456h = C3263ke.m14456h(this.mContext, str);
        return strM14456h.substring(0, strM14456h.length() - 3);
    }

    public void loadLocalCase(String str, int i10) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.loadCase(str, "");
        }
    }

    public void onAppear() {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.resumeScene();
        }
    }

    public void onCameraPreviewFrame(byte[] bArr, int i10, int i11) {
        DuMixSource duMixSource;
        C3264kf.m14459c("ARController", "onCameraPreviewFrame width * height = " + i10 + " * " + i11);
        if (this.f13681l == null || (duMixSource = this.f13677h) == null || duMixSource.getBusinessType() != BusinessType.NPC) {
            return;
        }
        this.f13681l.render(System.currentTimeMillis());
    }

    @Override // com.baidu.p055ar.baidumap.MapDuMix.InterfaceC2979a
    public void onCaseQueryResult(IARCaseInfo iARCaseInfo) {
        if (this.f13679j != null) {
            ARResource aRResource = new ARResource();
            aRResource.setRefused(iARCaseInfo.isRefused());
            aRResource.setCodeDownloadUrl(iARCaseInfo.getResourceUrl());
            aRResource.setType(iARCaseInfo.getARType());
            aRResource.setFunctionMap(iARCaseInfo.getFeatures());
            this.f13679j.onCaseCreated(aRResource);
        }
    }

    public void onClickCameraButton() {
        C3264kf.m14459c("ARController", "onClickCameraButton");
    }

    public void onCover() {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.pauseScene();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            return mapDuMix.onTouch(null, motionEvent);
        }
        return false;
    }

    public void openVolume() {
        Context context;
        if (this.f13682m == null && (context = this.mContext) != null) {
            this.f13682m = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        }
        AudioManager audioManager = this.f13682m;
        if (audioManager != null) {
            audioManager.adjustStreamVolume(3, 100, 0);
        }
    }

    public void orientationChange(int i10) {
        C3264kf.m14466u("ARController", "orientationChange orientation = " + i10);
    }

    public void outputStateMessage(int i10, Object obj) {
        ARCallback aRCallback = this.f13679j;
        if (aRCallback != null) {
            aRCallback.onStateChange(i10, obj);
        }
    }

    public void pause() {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.pause();
        }
    }

    public void reSetup(SurfaceTexture surfaceTexture, int i10, int i11) {
        C3264kf.m14459c("ARController", "reSetup width * height = " + i10 + " * " + i11);
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.changeOutputObject(surfaceTexture, i10, i11);
        }
    }

    public void release() {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.release();
            this.f13681l = null;
        }
        C3161gm c3161gm = this.f13680k;
        if (c3161gm != null) {
            c3161gm.release();
            this.f13680k = null;
        }
        this.f13682m = null;
    }

    public void resume() {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.resume();
        }
    }

    public boolean sendMessage2Lua(HashMap<String, Object> map) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            return mapDuMix.sendMsg2Lua(map);
        }
        return false;
    }

    public void setDownloadComplete() {
        this.f13681l.setDownloadComplete();
    }

    public void setEulerAngle(float f10, float f11, float f12) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.setEulerAngle(f10, f11, f12);
        }
    }

    public void setFieldOfView(float f10) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.setFieldOfView(f10);
        }
    }

    public void setLocationTransService(IARInnerLocationTransService iARInnerLocationTransService) {
    }

    public void setRecgArRetry() {
    }

    public void setRecordMark(Bitmap bitmap, Point point, float f10) {
        if (this.f13681l != null) {
            Watermark watermark = new Watermark(bitmap, point);
            watermark.setScale(f10);
            this.f13681l.setRecordWatermark(watermark);
        }
    }

    public void setRotation(float f10, float f11, float f12) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.setRotation(f10, f11, f12);
        }
    }

    public void setup(DuMixSource duMixSource, DuMixTarget duMixTarget, ARCallback aRCallback) {
        C3264kf.m14459c("ARController", "setup start!!!");
        this.f13677h = duMixSource;
        this.f13678i = duMixTarget;
        this.f13679j = aRCallback;
        DuMixInput duMixInput = new DuMixInput();
        duMixInput.setInputSurface(duMixSource.getCameraSource());
        duMixInput.setInputWidth(duMixSource.getSourceWidth());
        duMixInput.setInputHeight(duMixSource.getSourceHeight());
        duMixInput.setCameraInput(true);
        duMixInput.setFrontCamera(duMixSource.isFrontCamera());
        DuMixOutput duMixOutput = new DuMixOutput();
        if (duMixTarget.getSurfaceHolder() != null) {
            duMixOutput.setOutputSurface(duMixTarget.getSurfaceHolder());
        } else {
            duMixOutput.setOutputSurface(duMixTarget.getDrawTarget());
        }
        duMixOutput.setOutputWidth(duMixTarget.getTargetWidth());
        duMixOutput.setOutputHeight(duMixTarget.getTargetHeight());
        if (this.f13684o == null) {
            this.f13684o = new RequestController(this.mContext, this, duMixSource);
        }
        this.f13681l.setCaseStateListener(m12736b());
        this.f13681l.setDefinedLuaListener(m12730a());
        this.f13681l.addLuaMsgListener(new LuaMsgListener() { // from class: com.baidu.ar.ARController.1
            @Override // com.baidu.p055ar.lua.LuaMsgListener
            public List<String> getMsgKeyListened() {
                return Arrays.asList("id", "event_id", "action_type", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "event_name");
            }

            @Override // com.baidu.p055ar.lua.LuaMsgListener
            public void onLuaMessage(HashMap<String, Object> map) {
                ARController.this.m12734a(map);
                if (ARController.this.f13679j != null) {
                    ARController.this.f13679j.onLuaMessage(map);
                }
            }
        });
        this.f13681l.setup(duMixInput, duMixOutput, m12731a(duMixSource));
        this.f13681l.setCaseQueryResourcecallback(this);
    }

    public void startRecord(String str, long j10, final MovieRecorderCallback movieRecorderCallback) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.startRecord(str, j10, new RecordCallback() { // from class: com.baidu.ar.ARController.5
                @Override // com.baidu.p055ar.record.RecordCallback
                public void onRecorderComplete(boolean z10, String str2) {
                    movieRecorderCallback.onRecorderComplete(z10, str2);
                }

                @Override // com.baidu.p055ar.record.RecordCallback
                public void onRecorderProcess(int i10) {
                    movieRecorderCallback.onRecorderProcess(i10);
                }

                @Override // com.baidu.p055ar.record.RecordCallback
                public void onRecorderStart(boolean z10) {
                    movieRecorderCallback.onRecorderStart(z10);
                }
            });
        }
    }

    public void stopRecord() {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.stopRecord();
        }
    }

    public void switchCamera(boolean z10) {
        C3264kf.m14459c("ARController", "switchCamera front = " + z10);
    }

    public void switchCase(String str, int i10) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.loadCase(str, ARType.valueOf(i10));
        }
    }

    public void takePicture(TakePictureCallback2 takePictureCallback2) {
    }

    public void takePicture(String str, TakePictureCallback takePictureCallback) {
    }

    public void vpsGetCaseList() {
    }

    public void vpsGpsExceptionToast(String str) {
    }

    /* JADX INFO: renamed from: b */
    private CaseStateListener m12736b() {
        return new CaseStateListener() { // from class: com.baidu.ar.ARController.4
            @Override // com.baidu.p055ar.baidumap.CaseStateListener
            public void onCaseCreated(boolean z10, String str, String str2) {
                if (z10) {
                    ARController.this.outputStateMessage(MsgField.IMSG_MODEL_LOADED, "");
                }
            }

            @Override // com.baidu.p055ar.baidumap.CaseStateListener
            public void onCaseDestroy() {
            }

            @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
            public void onDownloadFinish(boolean z10, String str, String str2, int i10, String str3) {
                if (z10) {
                    return;
                }
                ARController.this.outputStateMessage(MsgField.MSG_NO_NETWORK_FOR_DOWNLOAD_RES, "");
            }

            @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
            public void onDownloadProgress(int i10, String str) {
            }

            @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
            public void onRefused() {
                ARController.this.outputStateMessage(MsgField.IMSG_DEVICE_NOT_SUPPORT, "");
            }
        };
    }

    public void sendMessage2Lua(String str) {
        MapDuMix mapDuMix = this.f13681l;
        if (mapDuMix != null) {
            mapDuMix.sendLuaScript2Engine(str);
        }
    }

    public void setRecordMark(Bitmap bitmap, Point point) {
        setRecordMark(bitmap, point, 1.0f);
    }

    public ARController(Context context) {
        this.mContext = context;
        MapDuMixParams mapDuMixParams = new MapDuMixParams();
        this.f13685p = mapDuMixParams;
        this.f13681l = MapDuMix.getInstance(context, mapDuMixParams);
    }

    /* JADX INFO: renamed from: a */
    private DefinedLuaListener m12730a() {
        return new DefinedLuaListener() { // from class: com.baidu.ar.ARController.2
            @Override // com.baidu.p055ar.DefinedLuaListener
            public void onOpenUrl(String str, int i10, HashMap<String, Object> map) {
                BrowserBean browserBean = new BrowserBean();
                browserBean.setBrowserType(i10);
                browserBean.setBrowserUrl(str);
                ARController.this.outputStateMessage(MsgField.MSG_OPEN_URL, browserBean);
            }

            @Override // com.baidu.p055ar.DefinedLuaListener
            public void onRequireSwitchCamera(int i10) {
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private MapDuMixCallback m12731a(final DuMixSource duMixSource) {
        return new MapDuMixCallback() { // from class: com.baidu.ar.ARController.3
            @Override // com.baidu.p055ar.baidumap.MapDuMixCallback
            public void onError() {
                ARController.this.outputStateMessage(MsgField.MSG_NO_NETWORK_FOR_DOWNLOAD_RES, "network error!!!");
                if (ARController.this.f13679j != null) {
                    ARController.this.f13679j.onStateError(MsgField.MSG_ON_DOWNLOAD_SO_ERROR, "");
                }
            }

            @Override // com.baidu.p055ar.baidumap.MapDuMixCallback
            public void onRelease(boolean z10) {
                if (ARController.this.f13679j != null) {
                    ARController.this.f13679j.onRelease(z10);
                }
            }

            @Override // com.baidu.p055ar.baidumap.MapDuMixCallback
            public void onSetup(boolean z10, DuMixInput duMixInput, DuMixOutput duMixOutput) {
                DuMixSource duMixSource2;
                if (z10 && ARController.this.f13677h != null && !ARController.this.f13677h.isNeedDrawBackground() && ARController.this.f13681l != null) {
                    ARController.this.f13681l.getARRenderer().setRenderBlendInput(false);
                }
                ARController.this.outputStateMessage(z10 ? 1201 : MsgField.IMSG_SO_LOAD_FAILED, "");
                if (!z10 || (duMixSource2 = duMixSource) == null || TextUtils.isEmpty(duMixSource2.getArKey())) {
                    ARController.this.outputStateMessage(MsgField.MSG_NO_NETWORK_FOR_START_QUERY_RES, "");
                } else {
                    ARController.this.outputStateMessage(9003, "");
                    if (!C3275kq.m14510p(ARController.this.mContext)) {
                        C3264kf.m14458b("ARController", "No network");
                        ARController.this.outputStateMessage(MsgField.MSG_NO_NETWORK_FOR_START_QUERY_RES, "");
                        return;
                    } else if (C3275kq.m14511q(ARController.this.mContext) && ARController.this.f13681l != null) {
                        ARController.this.f13681l.loadCase(duMixSource.getArKey(), ARType.valueOf(duMixSource.getArType()));
                    } else if (C3275kq.m14513s(ARController.this.mContext)) {
                        ARController aRController = ARController.this;
                        aRController.outputStateMessage(MsgField.MSG_MOBILE_NETWORK_FOR_START_QUERY_RES, aRController.f13684o);
                    }
                }
                if (ARController.this.f13679j != null) {
                    ARController.this.f13679j.onSetup(z10);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private String m12732a(String str) {
        if (TextUtils.isEmpty(str)) {
            C16412h0.m82600a("ar key is null!");
            return null;
        }
        long jLastModified = 0;
        String absolutePath = "";
        for (File file : C3271km.m14488i(new File(C3263ke.m14454f(this.mContext, str)))) {
            if (jLastModified < file.lastModified()) {
                jLastModified = file.lastModified();
                absolutePath = file.getAbsolutePath();
            }
        }
        return absolutePath;
    }
}
