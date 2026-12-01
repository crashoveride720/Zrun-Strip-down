package com.baidu.p055ar;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.p055ar.arplay.core.engine.ARPScriptEnvironment;
import com.baidu.p055ar.arplay.core.pixel.PixelReadListener;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.auth.ARAuth;
import com.baidu.p055ar.auth.IAuthCallback;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.bean.CaseModel;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.g */
/* JADX INFO: loaded from: classes.dex */
class C3148g {

    /* JADX INFO: renamed from: D */
    private DefaultParams f14941D;

    /* JADX INFO: renamed from: F */
    private C3140fs f14942F;

    /* JADX INFO: renamed from: G */
    private C2980bb f14943G;

    /* JADX INFO: renamed from: aA */
    private List<Integer> f14944aA;

    /* JADX INFO: renamed from: aB */
    private InterfaceC3141ft f14945aB;

    /* JADX INFO: renamed from: aC */
    private C3006c f14946aC;

    /* JADX INFO: renamed from: aG */
    private CaseModel f14950aG;

    /* JADX INFO: renamed from: aH */
    private String f14951aH;

    /* JADX INFO: renamed from: aI */
    private String f14952aI;

    /* JADX INFO: renamed from: aK */
    private CaseModel f14954aK;

    /* JADX INFO: renamed from: aR */
    private a f14961aR;

    /* JADX INFO: renamed from: ab */
    private C3101ej f14963ab;

    /* JADX INFO: renamed from: ax */
    private DuMixInput f14964ax;

    /* JADX INFO: renamed from: ay */
    private DuMixOutput f14965ay;

    /* JADX INFO: renamed from: az */
    protected DuMixCallback f14966az;
    private Context mContext;

    /* JADX INFO: renamed from: aD */
    private boolean f14947aD = false;

    /* JADX INFO: renamed from: aE */
    private boolean f14948aE = false;

    /* JADX INFO: renamed from: aF */
    private boolean f14949aF = false;

    /* JADX INFO: renamed from: aJ */
    private volatile boolean f14953aJ = false;

    /* JADX INFO: renamed from: aL */
    private boolean f14955aL = false;

    /* JADX INFO: renamed from: aM */
    private boolean f14956aM = true;

    /* JADX INFO: renamed from: aN */
    private boolean f14957aN = false;

    /* JADX INFO: renamed from: aO */
    private boolean f14958aO = false;

    /* JADX INFO: renamed from: aP */
    private boolean f14959aP = false;

    /* JADX INFO: renamed from: aQ */
    private boolean f14960aQ = true;

    /* JADX INFO: renamed from: aS */
    private ConcurrentHashMap<PixelReadParams, PixelReadListener> f14962aS = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.baidu.ar.g$8, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass8 {

        /* JADX INFO: renamed from: aW */
        static final /* synthetic */ int[] f14976aW;

        static {
            int[] iArr = new int[ARType.values().length];
            f14976aW = iArr;
            try {
                iArr[ARType.IMU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14976aW[ARType.TRACK_2D.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14976aW[ARType.CLOUD_IR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14976aW[ARType.ON_DEVICE_IR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14976aW[ARType.VO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.g$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 4001:
                    C3264kf.m14459c("ControllerHelper", "CaseHandler MSG_CREATE_CASE");
                    CaseModel caseModel = (CaseModel) message.obj;
                    C3148g.this.m13784c(caseModel.mCaseType, caseModel.mCasePath, caseModel.mCaseId);
                    break;
                case 4002:
                    C3264kf.m14459c("ControllerHelper", "CaseHandler MSG_DESTROY_CASE");
                    C3148g.this.m13765I();
                    break;
                case 4003:
                    C3264kf.m14459c("ControllerHelper", "CaseHandler MSG_ON_FILTER_CREATE");
                    C3148g.this.m13766J();
                    break;
                case 4004:
                    C3264kf.m14459c("ControllerHelper", "CaseHandler MSG_ON_FILTER_CHANGE");
                    C3148g.this.m13785c((List<String>) ((HashMap) message.obj).get("filter_name_list"));
                    break;
                case Constant.RESULT_CODE_4005 /* 4005 */:
                    C3264kf.m14459c("ControllerHelper", "CaseHandler MSG_ON_ENGINE_CREATE");
                    C3148g.this.m13767K();
                    break;
                case Constant.RESULT_CODE_4006 /* 4006 */:
                    C3264kf.m14459c("ControllerHelper", "CaseHandler MSG_ON_ENGINE_DESTROY");
                    C3148g.this.m13768L();
                    break;
                case Constant.RESULT_CODE_4007 /* 4007 */:
                    C3264kf.m14459c("ControllerHelper", "CaseHandler MSG_ON_CASE_CREATE");
                    C3148g.this.m13769M();
                    break;
                case 4008:
                    C3264kf.m14459c("ControllerHelper", "CaseHandler MSG_ON_CASE_DESTROY");
                    C3148g.this.m13770N();
                    break;
            }
        }
    }

    public C3148g(Context context, DefaultParams defaultParams, HandlerThread handlerThread) {
        this.mContext = context;
        this.f14941D = defaultParams;
        this.f14961aR = new a(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: A */
    private void m13759A() {
        this.f14944aA = Arrays.asList(12, 50, 6, 7, 8, 9);
        InterfaceC3141ft interfaceC3141ft = new InterfaceC3141ft() { // from class: com.baidu.ar.g.3
            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: a */
            public void mo13283a(int i10, int i11, HashMap<String, Object> map) {
                a aVar;
                a aVar2;
                int i12;
                Message messageObtainMessage;
                C3264kf.m14466u("ControllerHelper", "DigitalTime onEngineMessage msgType = " + i10 + " && msgId = " + i11);
                C3264kf.m14459c("ControllerHelper", "onEngineMessage msgType = " + i10 + " && msgId = " + i11);
                if (i10 != 12) {
                    if (i10 != 50) {
                        switch (i10) {
                            case 6:
                                if (C3148g.this.f14961aR == null) {
                                    return;
                                }
                                aVar = C3148g.this.f14961aR;
                                aVar2 = C3148g.this.f14961aR;
                                i12 = Constant.RESULT_CODE_4005;
                                break;
                            case 7:
                                if (C3148g.this.f14961aR == null) {
                                    return;
                                }
                                aVar = C3148g.this.f14961aR;
                                aVar2 = C3148g.this.f14961aR;
                                i12 = Constant.RESULT_CODE_4006;
                                break;
                            case 8:
                                C3148g.this.f14943G.updateDeviceOrientation();
                                if (C3148g.this.f14961aR == null) {
                                    return;
                                }
                                aVar = C3148g.this.f14961aR;
                                aVar2 = C3148g.this.f14961aR;
                                i12 = Constant.RESULT_CODE_4007;
                                break;
                            case 9:
                                if (C3148g.this.f14961aR == null) {
                                    return;
                                }
                                aVar = C3148g.this.f14961aR;
                                aVar2 = C3148g.this.f14961aR;
                                i12 = 4008;
                                break;
                            default:
                                return;
                        }
                    } else {
                        if (C3148g.this.f14961aR == null) {
                            return;
                        }
                        aVar = C3148g.this.f14961aR;
                        messageObtainMessage = C3148g.this.f14961aR.obtainMessage(4004, map);
                    }
                    aVar.sendMessage(messageObtainMessage);
                }
                if (C3148g.this.f14961aR == null) {
                    return;
                }
                aVar = C3148g.this.f14961aR;
                aVar2 = C3148g.this.f14961aR;
                i12 = 4003;
                messageObtainMessage = aVar2.obtainMessage(i12);
                aVar.sendMessage(messageObtainMessage);
            }

            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: q */
            public List<Integer> mo13284q() {
                return C3148g.this.f14944aA;
            }
        };
        this.f14945aB = interfaceC3141ft;
        C3140fs c3140fs = this.f14942F;
        if (c3140fs != null) {
            c3140fs.m13746c(interfaceC3141ft);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m13760B() {
        C3135fn.load(this.mContext, new ILibLoader.InterfaceC3296b() { // from class: com.baidu.ar.g.4
            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3296b
            /* JADX INFO: renamed from: a */
            public void mo13805a(DuMixErrorType duMixErrorType, Exception exc) {
                C3148g c3148g = C3148g.this;
                DuMixCallback duMixCallback = c3148g.f14966az;
                if (duMixCallback != null) {
                    duMixCallback.onSetup(false, c3148g.f14964ax, C3148g.this.f14965ay);
                    if (exc != null) {
                        C3148g.this.f14966az.onError(duMixErrorType, exc.getMessage(), "");
                    }
                }
            }

            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3296b
            public void onSuccess() {
            }
        });
    }

    /* JADX INFO: renamed from: C */
    private void m13761C() {
        ARAuth.loadAuthInfo(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m13762F() {
        Bitmap bitmapCreateTipBitmap;
        if (this.f14943G == null || this.f14965ay == null || (bitmapCreateTipBitmap = ARAuth.createTipBitmap(this.mContext)) == null) {
            return;
        }
        float outputWidth = ((this.f14965ay.getOutputWidth() * bitmapCreateTipBitmap.getHeight()) * 0.78125f) / (this.f14965ay.getOutputHeight() * bitmapCreateTipBitmap.getWidth());
        this.f14943G.m13113a(bitmapCreateTipBitmap, 0.109375f, (0.25f - outputWidth) / 2.0f, 0.78125f, outputWidth);
    }

    /* JADX INFO: renamed from: G */
    private void m13763G() {
        if (this.f14946aC == null) {
            return;
        }
        if (this.f14957aN && this.f14954aK != null && m13764H()) {
            this.f14946aC.m13280i();
        } else {
            this.f14946aC.m13279h();
        }
    }

    /* JADX INFO: renamed from: H */
    private boolean m13764H() {
        ARType aRType = this.f14954aK.mCaseType;
        return (aRType == null || aRType == ARType.FACE) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m13765I() {
        m13763G();
        C2980bb c2980bb = this.f14943G;
        if (c2980bb != null) {
            c2980bb.mo13125bt();
        }
        StatisticApi.onEventEnd(StatisticConstants.EVENT_CASE_END);
        C3101ej c3101ej = this.f14963ab;
        if (c3101ej != null) {
            c3101ej.clearCaseLutFilter();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m13766J() {
        this.f14947aD = true;
        C3101ej c3101ej = this.f14963ab;
        if (c3101ej != null && !this.f14958aO) {
            c3101ej.m13655dC();
        }
        m13771O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public void m13767K() {
        C3006c c3006c = this.f14946aC;
        if (c3006c != null) {
            c3006c.m13278g();
        }
        C2980bb c2980bb = this.f14943G;
        if (c2980bb != null) {
            c2980bb.mo13129o(true);
        }
        this.f14948aE = true;
        m13771O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public void m13768L() {
        DuMixCallback duMixCallback = this.f14966az;
        if (duMixCallback != null) {
            duMixCallback.onRelease();
            this.f14966az = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m13769M() {
        a aVar;
        this.f14955aL = true;
        this.f14958aO = false;
        C3006c c3006c = this.f14946aC;
        if (c3006c != null) {
            c3006c.onCaseCreate(this.f14951aH + File.separator + "ar");
        }
        if ((this.f14957aN || this.f14959aP) && (aVar = this.f14961aR) != null) {
            aVar.removeMessages(4002);
            a aVar2 = this.f14961aR;
            aVar2.sendMessage(aVar2.obtainMessage(4002));
        } else {
            this.f14956aM = true;
        }
        DuMixCallback duMixCallback = this.f14966az;
        if (duMixCallback != null) {
            duMixCallback.onCaseCreate(true, this.f14951aH, this.f14952aI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public void m13770N() {
        CaseModel caseModel;
        this.f14955aL = false;
        m13763G();
        C3006c c3006c = this.f14946aC;
        if (c3006c != null) {
            c3006c.onCaseDestroy();
        }
        if (!this.f14957aN || (caseModel = this.f14954aK) == null || this.f14961aR == null) {
            this.f14956aM = true;
            this.f14951aH = null;
            this.f14952aI = null;
            C3101ej c3101ej = this.f14963ab;
            if (c3101ej != null) {
                c3101ej.m13653av(null);
            }
        } else {
            this.f14958aO = true;
            CaseModel caseModel2 = new CaseModel(caseModel.mCaseType, caseModel.mCasePath, caseModel.mCaseId);
            this.f14961aR.removeMessages(4001);
            a aVar = this.f14961aR;
            aVar.sendMessageDelayed(aVar.obtainMessage(4001, caseModel2), 100L);
        }
        this.f14954aK = null;
        this.f14957aN = false;
        this.f14959aP = false;
        DuMixCallback duMixCallback = this.f14966az;
        if (duMixCallback != null) {
            duMixCallback.onCaseDestroy();
        }
    }

    /* JADX INFO: renamed from: O */
    private void m13771O() {
        DuMixCallback duMixCallback;
        if (!this.f14947aD || !this.f14948aE || this.f14949aF || (duMixCallback = this.f14966az) == null) {
            return;
        }
        this.f14949aF = true;
        duMixCallback.onSetup(true, this.f14964ax, this.f14965ay);
    }

    /* JADX INFO: renamed from: P */
    private void m13772P() {
        HashMap map = new HashMap();
        map.put("continuous_mapping", m13795p("interaction_plane_move"));
        HashMap map2 = new HashMap();
        map2.put("limit_radius", 1);
        map2.put("radius_min", Float.valueOf(LlmConfig.TEMPERATURE_MIN));
        map2.put("radius_max", Float.valueOf(3000.0f));
        map2.put("limit_step_length", 1);
        map2.put("step_length", Float.valueOf(80.0f));
        map2.put("limit_far_frustum", 1);
        map2.put("move_leave_callback", 1);
        map.put("plane_move_config", map2);
        HashMap map3 = new HashMap();
        map3.put("limit_world_axis", 1);
        map3.put("world_axis", "y");
        map.put("rotate_config", map3);
        HashMap map4 = new HashMap();
        map4.put("limit_distance_factor", 1);
        map.put("scale_config", map4);
        ARPScriptEnvironment.getInstance().setSharedEnvironmentKV("interactioninfo", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m13781b(ARType aRType, String str, String str2) {
        a aVar;
        Message messageObtainMessage;
        C3264kf.m14459c("ControllerHelper", "executeLoadCase arType = " + aRType + " && casePath = " + str + "&& mLoadCaseEnable = " + this.f14956aM + " && mCaseSwitched = " + this.f14957aN);
        if (!ARType.ON_DEVICE_IR.equals(aRType) && !ARType.CLOUD_IR.equals(aRType) && TextUtils.isEmpty(str)) {
            C3264kf.m14458b("ControllerHelper", "casePath is empty!!!");
            DuMixCallback duMixCallback = this.f14966az;
            if (duMixCallback != null) {
                duMixCallback.onCaseCreate(false, str, str2);
                return;
            }
            return;
        }
        if (this.f14953aJ) {
            C3264kf.m14458b("ControllerHelper", "auth rejected");
            return;
        }
        CaseModel caseModel = new CaseModel(aRType, str + File.separator + "ar", str2);
        if (this.f14956aM) {
            this.f14956aM = false;
            C3264kf.m14459c("ControllerHelper", "executeLoadCase mCaseLoaded = " + this.f14955aL);
            if (this.f14955aL) {
                this.f14954aK = caseModel;
                this.f14957aN = true;
                aVar = this.f14961aR;
                messageObtainMessage = aVar.obtainMessage(4002);
            } else {
                aVar = this.f14961aR;
                messageObtainMessage = aVar.obtainMessage(4001, caseModel);
            }
            aVar.sendMessage(messageObtainMessage);
        } else {
            this.f14954aK = caseModel;
            this.f14957aN = true;
        }
        this.f14959aP = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m13784c(ARType aRType, String str, String str2) {
        C3006c c3006c;
        if (this.f14953aJ) {
            C3264kf.m14458b("ControllerHelper", "handleCreateCase ignored; auth rejected");
            return;
        }
        if (aRType != null) {
            ARConfig.setARType(aRType.getTypeValue());
            m13780b(aRType);
        }
        ARConfig.setARKey(str2);
        boolean z10 = false;
        if (this.f14960aQ) {
            this.f14960aQ = false;
            StatisticApi.onEvent(StatisticConstants.EVENT_CASE_FIRST);
        }
        StatisticApi.onEventStart(StatisticConstants.EVENT_CASE_START);
        if (this.f14943G != null && !TextUtils.isEmpty(str)) {
            String strSubstring = str.substring(0, str.lastIndexOf(File.separator + "ar"));
            this.f14951aH = strSubstring;
            this.f14952aI = str2;
            C3101ej c3101ej = this.f14963ab;
            if (c3101ej != null) {
                c3101ej.m13653av(strSubstring);
            }
            C2980bb c2980bb = this.f14943G;
            if (!this.f14941D.isUseInputSizeInEngine() && aRType != ARType.FACE && aRType != ARType.VPAS) {
                z10 = true;
            }
            c2980bb.mo13130p(z10);
            this.f14943G.mo13112J(str);
        }
        if (aRType == null || (c3006c = this.f14946aC) == null) {
            return;
        }
        c3006c.m13273a(aRType);
    }

    public static String getSoDownLoadDir(Context context) {
        if (context == null) {
            C3264kf.m14458b("ControllerHelper", "get so download dir error");
            return null;
        }
        File file = new File(context.getFilesDir(), "arlibs");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: p */
    private HashMap<String, Object> m13795p(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("gesture_scroll", str);
        map.put("gesture_two_finger_scroll", "interaction_rotate");
        map.put("gesture_two_finger_pinch", "interaction_scale_down");
        map.put("gesture_two_finger_unpinch", "interaction_scale_up");
        return map;
    }

    /* JADX INFO: renamed from: D */
    public void m13796D() {
        boolean zM13692m = C3118f.m13692m(this.mContext.getPackageName());
        Context context = this.mContext;
        if (zM13692m) {
            ARAuth.loadWhiteAuthInfo(context);
        } else {
            ARAuth.doAuth(context, new IAuthCallback() { // from class: com.baidu.ar.g.7

                /* JADX INFO: renamed from: aV */
                private boolean f14975aV = false;

                @Override // com.baidu.p055ar.auth.IAuthCallback
                public void onError(String str, int i10) {
                    C3264kf.m14458b("ControllerHelper", String.format("auth fail feature: %d msg: %s", Integer.valueOf(i10), str));
                    if (i10 == 0) {
                        C3148g.this.f14953aJ = true;
                        if (C3148g.this.f14961aR != null) {
                            C3148g.this.f14961aR.sendMessage(C3148g.this.f14961aR.obtainMessage(4002));
                        }
                    }
                    if (this.f14975aV || !ARAuth.isShowAuthTip()) {
                        return;
                    }
                    this.f14975aV = true;
                    C3148g.this.m13762F();
                }

                @Override // com.baidu.p055ar.auth.IAuthCallback
                public void onSuccess() {
                    C3264kf.m14459c("ControllerHelper", "auth success");
                }
            });
        }
    }

    /* JADX INFO: renamed from: E */
    public void m13797E() {
        ConcurrentHashMap<PixelReadParams, PixelReadListener> concurrentHashMap = this.f14962aS;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return;
        }
        for (Map.Entry<PixelReadParams, PixelReadListener> entry : this.f14962aS.entrySet()) {
            this.f14943G.createPixelReader(entry.getKey(), entry.getValue());
        }
        this.f14962aS.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m13798a(DuMixController duMixController) {
        ILibLoader iLibLoader;
        String soDownLoadDir = getSoDownLoadDir(this.mContext);
        Object objM14516a = C3276kr.m14516a("com.baidu.ar.remoteres.RemoteResLoader", new Class[]{DuMixController.class, String.class}, new Object[]{duMixController, soDownLoadDir});
        if (objM14516a != null) {
            iLibLoader = (ILibLoader) objM14516a;
        } else if (TextUtils.isEmpty(soDownLoadDir) || C3135fn.isRegistered()) {
            C3135fn.m13731eg();
            return;
        } else {
            C3137fp c3137fp = new C3137fp(soDownLoadDir);
            c3137fp.m13733a(new C3137fp.a() { // from class: com.baidu.ar.g.2
                @Override // com.baidu.p055ar.C3137fp.a
                /* JADX INFO: renamed from: a */
                public void mo13734a(String str, String str2) {
                    DuMixCallback duMixCallback = C3148g.this.f14966az;
                    if (duMixCallback != null) {
                        duMixCallback.onError(DuMixErrorType.LibraryError, str2, str);
                    }
                }
            });
            iLibLoader = c3137fp;
        }
        C3135fn.m13729a(iLibLoader);
    }

    public void clearCase() {
        C3264kf.m14466u("ControllerHelper", "DigitalTime clearCase mLoadCaseEnable = " + this.f14956aM + " && mCaseLoaded = " + this.f14955aL);
        C3264kf.m14459c("ControllerHelper", "clearCase mLoadCaseEnable = " + this.f14956aM + " && mCaseLoaded = " + this.f14955aL);
        if (this.f14956aM && this.f14955aL) {
            this.f14956aM = false;
            a aVar = this.f14961aR;
            if (aVar != null) {
                aVar.sendMessage(aVar.obtainMessage(4002));
            }
        } else {
            this.f14954aK = null;
            this.f14959aP = true;
        }
        this.f14950aG = null;
    }

    public void loadCase(ARType aRType, String str, String str2) {
        if (this.f14953aJ) {
            C3264kf.m14458b("ControllerHelper", "auth rejected");
            return;
        }
        CaseModel caseModel = new CaseModel(aRType, str, str2);
        CaseModel caseModel2 = this.f14950aG;
        if (caseModel2 == null || !caseModel.equals(caseModel2)) {
            this.f14950aG = caseModel;
            C3135fn.prepareCaseRes(aRType, str, str2, new ILibLoader.InterfaceC3295a() { // from class: com.baidu.ar.g.1
                @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3295a
                /* JADX INFO: renamed from: a */
                public void mo13282a(DuMixErrorType duMixErrorType, String str3) {
                    DuMixCallback duMixCallback = C3148g.this.f14966az;
                    if (duMixCallback != null) {
                        duMixCallback.onError(duMixErrorType, str3, "");
                    }
                }

                @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3295a
                /* JADX INFO: renamed from: a */
                public void mo13281a(ARType aRType2, String str3, String str4) {
                    C3148g.this.m13781b(aRType2, str3, str4);
                }
            });
            return;
        }
        C3264kf.m14466u("ControllerHelper", "DigitalTime loadCase() case has loaded!!!:" + str);
        C3264kf.m14459c("ControllerHelper", "loadCase() case has loaded!!!");
        DuMixCallback duMixCallback = this.f14966az;
        if (duMixCallback != null) {
            duMixCallback.onCaseCreate(true, str, str2);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m13802n(String str) {
        m13777a("recorder_video", "msg", str);
    }

    /* JADX INFO: renamed from: o */
    public void m13803o(String str) {
        m13777a("dumix_system_message", "system_message", str);
    }

    public void release() {
        ConcurrentHashMap<PixelReadParams, PixelReadListener> concurrentHashMap = this.f14962aS;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
            this.f14962aS = null;
        }
        this.f14943G = null;
        this.f14946aC = null;
        this.f14963ab = null;
        this.f14964ax = null;
        this.f14965ay = null;
        this.mContext = null;
        this.f14941D = null;
        this.f14944aA = null;
        this.f14945aB = null;
        this.f14942F = null;
        this.f14961aR = null;
    }

    public void setup(DuMixInput duMixInput, DuMixOutput duMixOutput, DuMixCallback duMixCallback) {
        this.f14964ax = duMixInput;
        this.f14965ay = duMixOutput;
        this.f14966az = duMixCallback;
        m13759A();
        m13761C();
        m13760B();
    }

    /* JADX INFO: renamed from: v */
    public void m13804v() {
        a aVar = this.f14961aR;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13774a(int i10) {
        HashMap map = new HashMap();
        map.put("continuous_mapping", m13795p("interaction_space_move"));
        HashMap map2 = new HashMap();
        map2.put("limit_radius_invariant", Integer.valueOf(i10));
        map.put("space_move_config", map2);
        ARPScriptEnvironment.getInstance().setSharedEnvironmentKV("interactioninfo", map);
    }

    /* JADX INFO: renamed from: a */
    public void m13799a(PixelReadParams pixelReadParams, PixelReadListener pixelReadListener) {
        ConcurrentHashMap<PixelReadParams, PixelReadListener> concurrentHashMap = this.f14962aS;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(pixelReadParams, pixelReadListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13800a(C2980bb c2980bb, C3006c c3006c, C3101ej c3101ej, C3140fs c3140fs) {
        this.f14943G = c2980bb;
        this.f14946aC = c3006c;
        this.f14963ab = c3101ej;
        this.f14942F = c3140fs;
    }

    /* JADX INFO: renamed from: a */
    public void m13801a(final C3427p c3427p) {
        if (c3427p != null) {
            c3427p.m14983a(new ICallbackWith<String>() { // from class: com.baidu.ar.g.5
                @Override // com.baidu.p055ar.callback.ICallbackWith
                /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
                public void run(String str) {
                    DuMixCallback duMixCallback = C3148g.this.f14966az;
                    if (duMixCallback != null) {
                        duMixCallback.onError(DuMixErrorType.AbilitySchemeFetchFail, str, null);
                    }
                }
            });
            c3427p.m14986b(new ICallbackWith<JSONObject>() { // from class: com.baidu.ar.g.6
                @Override // com.baidu.p055ar.callback.ICallbackWith
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void run(JSONObject jSONObject) {
                    if (C3148g.this.f14943G != null) {
                        if (jSONObject != null) {
                            C3148g.this.f14943G.mo13118a(jSONObject);
                        } else if (c3427p != null) {
                            C3148g.this.f14943G.setLocalDeviceGrade(c3427p.m14985ar());
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13777a(String str, String str2, String str3) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", str);
        HashMap map2 = new HashMap();
        map2.put(str2, str3);
        map.put("event_data", map2);
        C3140fs c3140fs = this.f14942F;
        if (c3140fs != null) {
            c3140fs.m13745b(1902, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m13785c(List<String> list) {
        C3101ej c3101ej = this.f14963ab;
        if (c3101ej != null) {
            c3101ej.m13658f(list);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m13780b(ARType aRType) {
        int i10 = AnonymousClass8.f14976aW[aRType.ordinal()];
        if (i10 == 1) {
            m13774a(1);
            return;
        }
        if (i10 == 2 || i10 == 3 || i10 == 4) {
            m13774a(0);
        } else {
            if (i10 != 5) {
                return;
            }
            m13772P();
        }
    }
}
