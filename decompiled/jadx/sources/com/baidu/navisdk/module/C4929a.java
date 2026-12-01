package com.baidu.navisdk.module;

import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.cmdrequest.InterfaceC4527c;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.trajectory.EnumC4606j;
import com.baidu.navisdk.comapi.trajectory.EnumC4609m;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.commute.InterfaceC4681b;
import com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4923b;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.business.C5003a;
import com.baidu.navisdk.module.business.C5004b;
import com.baidu.navisdk.module.business.C5005c;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;
import com.baidu.navisdk.module.trucknavi.C5346b;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.naviresult.C5388a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4929a {

    /* JADX INFO: renamed from: o */
    private static final Object f23658o = new Object();

    /* JADX INFO: renamed from: p */
    private static C4929a f23659p;

    /* JADX INFO: renamed from: h */
    private C4927f f23667h;

    /* JADX INFO: renamed from: i */
    private long f23668i;

    /* JADX INFO: renamed from: a */
    private WeakReference<Handler> f23660a = null;

    /* JADX INFO: renamed from: b */
    private int f23661b = -1;

    /* JADX INFO: renamed from: c */
    private Handler f23662c = null;

    /* JADX INFO: renamed from: d */
    private int f23663d = -1;

    /* JADX INFO: renamed from: e */
    private Handler f23664e = null;

    /* JADX INFO: renamed from: f */
    private int f23665f = -1;

    /* JADX INFO: renamed from: g */
    private C4923b f23666g = null;

    /* JADX INFO: renamed from: j */
    private final Handler f23669j = new f("BAM");

    /* JADX INFO: renamed from: k */
    private final Runnable f23670k = new g();

    /* JADX INFO: renamed from: l */
    public boolean f23671l = false;

    /* JADX INFO: renamed from: m */
    private boolean f23672m = false;

    /* JADX INFO: renamed from: n */
    public boolean f23673n = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.a$b */
    public class b implements CmdGeneralHttpRequestFunc.InterfaceC4532b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23674a;

        public b(int i10) {
            this.f23674a = i10;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) throws Throwable {
            if (bArr != null) {
                LogUtil.m37974e("BusinessActivityManager", "responseImage() what=" + this.f23674a);
                int i10 = this.f23674a;
                if (i10 == 1538) {
                    C4929a.this.f23666g.f23565b0 = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                    C5005c.m22899a(C4929a.this.f23666g.f23563a0, "", bArr);
                    return;
                }
                switch (i10) {
                    case 1510:
                        C4929a.this.f23666g.f23588n = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                        C5005c.m22899a(C4929a.this.f23666g.f23586m, "", bArr);
                        break;
                    case 1511:
                        C4929a.this.f23666g.f23592p = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                        C5005c.m22899a(C4929a.this.f23666g.f23590o, "", bArr);
                        break;
                    case 1512:
                        C4929a.this.f23666g.f23607x = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                        C5005c.m22899a(C4929a.this.f23666g.f23606w, "", bArr);
                        break;
                    case 1513:
                        C4929a.this.f23666g.f23541F = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                        C5005c.m22899a(C4929a.this.f23666g.f23540E, "", bArr);
                        break;
                    default:
                        switch (i10) {
                            case 1530:
                                C4929a.this.f23666g.f23547L = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                                C5005c.m22899a(C4929a.this.f23666g.f23542G, "", bArr);
                                break;
                            case 1531:
                                C4929a.this.f23666g.f23548M = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                                C5005c.m22899a(C4929a.this.f23666g.f23543H, "", bArr);
                                break;
                            case 1532:
                                C4929a.this.f23666g.f23549N = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                                C5005c.m22899a(C4929a.this.f23666g.f23544I, "", bArr);
                                break;
                            case 1533:
                                C4929a.this.f23666g.f23551P = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                                C5005c.m22899a(C4929a.this.f23666g.f23546K, "", bArr);
                                break;
                            case 1534:
                                C4929a.this.f23666g.f23550O = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                                C5005c.m22899a(C4929a.this.f23666g.f23545J, "", bArr);
                                break;
                        }
                        break;
                }
            }
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            return null;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 2;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            if (C4929a.this.f23666g == null) {
                return null;
            }
            int i10 = this.f23674a;
            if (i10 == 1538) {
                return C4929a.this.f23666g.f23563a0;
            }
            switch (i10) {
                case 1510:
                    return C4929a.this.f23666g.f23586m;
                case 1511:
                    return C4929a.this.f23666g.f23590o;
                case 1512:
                    return C4929a.this.f23666g.f23606w;
                case 1513:
                    return C4929a.this.f23666g.f23540E;
                default:
                    switch (i10) {
                        case 1530:
                            return C4929a.this.f23666g.f23542G;
                        case 1531:
                            return C4929a.this.f23666g.f23543H;
                        case 1532:
                            return C4929a.this.f23666g.f23544I;
                        case 1533:
                            return C4929a.this.f23666g.f23546K;
                        case 1534:
                            return C4929a.this.f23666g.f23545J;
                        default:
                            return null;
                    }
            }
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.a$c */
    public class c implements CmdGeneralHttpRequestFunc.InterfaceC4532b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23676a;

        public c(int i10) {
            this.f23676a = i10;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) {
            if (bArr != null) {
                LogUtil.m37974e("BusinessActivityManager", "responseImage() audio. what=" + this.f23676a);
                int i10 = this.f23676a;
                if (i10 == 1535) {
                    C4929a.this.f23666g.f23553R = C5005c.m22899a(C4929a.this.f23666g.f23552Q, "", bArr);
                    return;
                }
                switch (i10) {
                    case 1514:
                        C4929a.this.f23666g.f23574g = C5005c.m22899a(C4929a.this.f23666g.f23572f, "", bArr);
                        break;
                    case 1515:
                        C4929a.this.f23666g.f23578i = C5005c.m22899a(C4929a.this.f23666g.f23576h, "", bArr);
                        break;
                    case 1516:
                        C4929a.this.f23666g.f23602u = C5005c.m22899a(C4929a.this.f23666g.f23600t, "", bArr);
                        break;
                }
            }
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            return null;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 2;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            if (C4929a.this.f23666g == null) {
                return null;
            }
            int i10 = this.f23676a;
            if (i10 == 1535) {
                return C4929a.this.f23666g.f23552Q;
            }
            switch (i10) {
                case 1514:
                    return C4929a.this.f23666g.f23572f;
                case 1515:
                    return C4929a.this.f23666g.f23576h;
                case 1516:
                    return C4929a.this.f23666g.f23600t;
                default:
                    return null;
            }
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.a$f */
    public class f extends HandlerC7426a {
        public f(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            LogUtil.m37974e("BusinessActivityManager", "BusinessActivityManager onMessage , msg.what = " + message.what);
            int i10 = message.what;
            if (1500 == i10) {
                if (message.arg1 == 0) {
                    LogUtil.m37974e("BusinessActivityManager", "handleMessage(): --> MSG_BUSINESSACTIVITY_REQUEST_RET");
                    Handler handler = C4929a.this.f23660a != null ? (Handler) C4929a.this.f23660a.get() : null;
                    if (handler != null) {
                        handler.sendEmptyMessage(C4929a.this.f23661b);
                    }
                    if (C4929a.this.f23666g == null || C4929a.this.f23666g.f23562a != 0) {
                        if (LogUtil.LOGGABLE) {
                            if (C4929a.this.f23666g == null) {
                                LogUtil.m37974e("BusinessActivityManager", "onMessage: error --> model = null");
                                return;
                            }
                            LogUtil.m37974e("BusinessActivityManager", "onMessage: error --> errno: " + C4929a.this.f23666g.f23562a + ", uploadMileageInter: " + C4929a.this.f23666g.f23561Z);
                            return;
                        }
                        return;
                    }
                    if (C4929a.this.f23666g.f23561Z > 0) {
                        post(C4929a.this.f23670k);
                    }
                    C4929a.this.m22567m();
                    if (C4929a.this.f23666g.f23554S > 0) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("diffdist", C4929a.this.f23666g.f23554S);
                        bundle.putInt("max_enve_count", C4929a.this.f23666g.f23555T);
                        JNITrajectoryControl jNITrajectoryControl = JNITrajectoryControl.sInstance;
                        jNITrajectoryControl.checkNaviDistForBusiness(jNITrajectoryControl.getCurrentUUID(), bundle);
                        return;
                    }
                    return;
                }
                return;
            }
            if (1620 == i10) {
                if (C4929a.this.f23666g != null) {
                    C4929a.this.f23666g.m22462h();
                    return;
                }
                return;
            }
            if (1621 == i10) {
                C5004b.m22887d().m22895a(C4665a.m20958c().m20959a(), false);
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "测试超时触发商业水滴显示");
                return;
            }
            if (1510 == i10) {
                C4929a.this.m22576b(1511);
                return;
            }
            if (1511 == i10) {
                C4929a.this.m22576b(1512);
                return;
            }
            if (1512 == i10) {
                C4929a.this.m22576b(1513);
                return;
            }
            if (1513 == i10) {
                C4929a.this.m22569a(1516);
                return;
            }
            if (1514 == i10) {
                C4929a.this.m22576b(1510);
                C5003a.m22871f().m22875d();
                return;
            }
            if (1515 == i10) {
                C4929a.this.m22576b(1530);
                return;
            }
            if (1516 == i10) {
                C4929a.this.m22569a(1515);
                return;
            }
            if (1530 == i10) {
                C4929a.this.m22576b(1531);
                return;
            }
            if (1531 == i10) {
                C4929a.this.m22576b(1532);
                return;
            }
            if (1532 == i10) {
                C4929a.this.m22576b(1533);
                return;
            }
            if (1533 == i10) {
                C4929a.this.m22576b(1534);
                return;
            }
            if (1534 == i10) {
                C4929a.this.m22569a(1535);
                return;
            }
            if (1535 == i10) {
                C4929a.this.m22576b(1538);
                return;
            }
            if (1538 == i10) {
                LogUtil.m37974e("BusinessActivityManager", "reuqest completed.");
                return;
            }
            if (1501 == i10) {
                return;
            }
            if (1502 == i10) {
                if (C4929a.this.f23662c != null) {
                    C4929a.this.f23662c.obtainMessage(C4929a.this.f23663d).sendToTarget();
                    return;
                }
                return;
            }
            if (1503 == i10) {
                if (C4929a.this.f23664e != null) {
                    C4929a.this.f23664e.obtainMessage(C4929a.this.f23665f).sendToTarget();
                    return;
                }
                return;
            }
            if (1700 != i10) {
                if (1701 == i10) {
                    LogUtil.m37974e("BusinessActivityManager", "safety MSG_NAV_SAFETY_SHARE_END  --> msg.arg1: " + message.arg1);
                    return;
                } else {
                    if (1702 == i10) {
                        LogUtil.m37974e("BusinessActivityManager", "safety MSG_NAV_SAFETY_SHARE_CHANGE  --> msg.arg1: " + message.arg1);
                        return;
                    }
                    return;
                }
            }
            LogUtil.m37974e("BusinessActivityManager", "safety MSG_NAV_SAFETY_SHARE_START  --> msg.arg1: " + message.arg1);
            InterfaceC4733n interfaceC4733nM38000n = C7255b0.m38000n();
            if (interfaceC4733nM38000n != null) {
                interfaceC4733nM38000n.mo21353i();
            }
            if (C4665a.m20958c().m20961b() == null) {
                LogUtil.m37974e("BusinessActivityManager", "safety MSG_NAV_SAFETY_SHARE_START  --> getOuterActivity == null ");
                return;
            }
            if (C4678c.m21147p().m21158h() != null) {
                C4678c.m21147p().m21158h().mo21225g0();
            }
            if (message.arg1 == 0) {
                try {
                    C4539j c4539j = (C4539j) message.obj;
                    if (c4539j != null) {
                        Object obj = c4539j.f21758b;
                        JSONObject jSONObject = (JSONObject) obj;
                        if (jSONObject != null) {
                            int i11 = ((JSONObject) obj).getInt("errno");
                            String string = ((JSONObject) c4539j.f21758b).getString("share_url");
                            String string2 = jSONObject.has("share_icon") ? ((JSONObject) c4539j.f21758b).getString("share_icon") : null;
                            String string3 = jSONObject.has("share_title") ? ((JSONObject) c4539j.f21758b).getString("share_title") : null;
                            String string4 = jSONObject.has("share_desc") ? ((JSONObject) c4539j.f21758b).getString("share_desc") : null;
                            LogUtil.m37974e("BusinessActivityManager", "safety  --> jSONObject: " + jSONObject);
                            if (i11 == 0 && !C7283p0.m38228d(string)) {
                                C4929a.m22560i().m22544a(string, string2, string3, string4);
                                return;
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (C4929a.this.f23671l) {
                return;
            }
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "分享请求失败,请稍后重试");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.a$g */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String currentUUID = JNITrajectoryControl.sInstance.getCurrentUUID();
            if (currentUUID == null || currentUUID.length() <= 0) {
                if (LogUtil.LOGGABLE) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "导航中: uuid Error!");
                    LogUtil.m37974e("BusinessActivityManager", "mUploadMileaRunnable: uuid: " + currentUUID);
                }
                C7411b.m39083r().m39087a("8.2.b", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "1");
            } else {
                long trajectoryLength = JNITrajectoryControl.sInstance.getTrajectoryLength(currentUUID);
                if (C5369b.m25766i().mo21375h()) {
                    C5346b.m25512b().m25518a(trajectoryLength, C7255b0.m38002p());
                }
                if (C4929a.this.f23666g == null) {
                    C7411b.m39083r().m39087a("8.2.b", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "5");
                } else if (trajectoryLength - C4929a.this.f23668i >= C4929a.this.f23666g.f23561Z) {
                    if (LogUtil.LOGGABLE) {
                        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "导航中: 里程差: " + (trajectoryLength - C4929a.this.f23668i));
                    }
                    try {
                        Bundle bundle = new Bundle();
                        int postParamsForNavingUpload = JNITrajectoryControl.sInstance.getPostParamsForNavingUpload(currentUUID, bundle);
                        C7411b.m39083r().mo21702a("11.0.4.1687", trajectoryLength + "");
                        if (postParamsForNavingUpload != -1) {
                            C4929a.this.f23666g.f23585l0 = bundle;
                            C4929a c4929a = C4929a.this;
                            c4929a.m22572a(c4929a.f23669j, 100);
                            C4929a.this.f23668i = trajectoryLength;
                        } else {
                            if (LogUtil.LOGGABLE) {
                                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "导航中: getPostParams Error!");
                                LogUtil.m37974e("BusinessActivityManager", "mUploadMileaRunnable: getPostParamsForNavingUpload ret: " + postParamsForNavingUpload);
                            }
                            C7411b.m39083r().m39087a("8.2.b", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "4");
                        }
                    } catch (Exception e10) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.printException("mUploadMileaRunnable error:", e10);
                        }
                        C7411b.m39083r().m39087a("8.2.b", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "3");
                    }
                } else {
                    LogUtil.m37974e("BusinessActivityManager", "mUploadMileaRunnable: uuid: " + currentUUID + ", curMilea: " + trajectoryLength + ", mLastMilea: " + C4929a.this.f23668i + ", uploadMileageInter: " + C4929a.this.f23666g.f23561Z);
                }
            }
            C4929a.this.f23669j.postDelayed(C4929a.this.f23670k, 10000L);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.a$h */
    public class h implements CmdGeneralHttpPostFunc.InterfaceC4530a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23682a;

        public h(int i10) {
            this.f23682a = i10;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc.InterfaceC4530a
        public List<InterfaceC7339m> getRequestParams() {
            double longitudeE6;
            double latitudeE6;
            double longitudeE7;
            double latitudeE7;
            double d10;
            double d11;
            String str = "";
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C7336j("cuid", C7261e0.m38054e()));
                arrayList.add(new C7336j(C11807bt.f67116x, "0"));
                int i10 = this.f23682a;
                if (i10 == 0 || i10 == 2) {
                    RoutePlanNode routePlanNodeM22523o = C4929a.this.f23667h.m22523o();
                    RoutePlanNode routePlanNodeM22508g = C4929a.this.f23667h.m22508g();
                    if (routePlanNodeM22523o != null) {
                        longitudeE6 = ((double) routePlanNodeM22523o.mGeoPoint.getLongitudeE6()) / 100000.0d;
                        latitudeE6 = ((double) routePlanNodeM22523o.mGeoPoint.getLatitudeE6()) / 100000.0d;
                    } else {
                        longitudeE6 = -1.0d;
                        latitudeE6 = -1.0d;
                    }
                    if (routePlanNodeM22508g != null) {
                        longitudeE7 = ((double) routePlanNodeM22508g.mGeoPoint.getLongitudeE6()) / 100000.0d;
                        latitudeE7 = ((double) routePlanNodeM22508g.mGeoPoint.getLatitudeE6()) / 100000.0d;
                    } else {
                        longitudeE7 = -1.0d;
                        latitudeE7 = -1.0d;
                    }
                    String str2 = longitudeE6 + SystemInfoUtil.COMMA + latitudeE6;
                    String str3 = longitudeE7 + SystemInfoUtil.COMMA + latitudeE7;
                    arrayList.add(new C7336j("from_point", str2));
                    arrayList.add(new C7336j("to_point", str3));
                    Bundle bundle = new Bundle();
                    BNRoutePlaner.getInstance().m20357d(bundle);
                    String string = bundle.getString(C11869f.f67403aC);
                    String string2 = bundle.getString("mrsl");
                    arrayList.add(new C7336j("session_id", string));
                    arrayList.add(new C7336j("mrsl", string2));
                }
                arrayList.add(new C7336j("osv", "" + C7261e0.m38062i()));
                arrayList.add(new C7336j("sv", C7261e0.m38065k()));
                arrayList.add(new C7336j(C11902a.f67838w, "" + this.f23682a));
                C4906l c4906lM38709d = C7365g.m38703j().m38713h() ? C7365g.m38703j().m38709d() : C7359a.m38638j().m38691a();
                if (c4906lM38709d != null) {
                    d10 = c4906lM38709d.f23359b;
                    d11 = c4906lM38709d.f23358a;
                } else {
                    d10 = -1.0d;
                    d11 = -1.0d;
                }
                arrayList.add(new C7336j("current_point", d10 + SystemInfoUtil.COMMA + d11));
                C7325a.m38526a(arrayList);
                String strM23170a = C5042d.m23170a(arrayList);
                String urlParamsSign = JNITrajectoryControl.sInstance.getUrlParamsSign(strM23170a);
                if (!TextUtils.isEmpty(urlParamsSign)) {
                    str = urlParamsSign;
                }
                arrayList.add(new C7336j(HttpConstants.SIGN, str));
                LogUtil.m37974e("BusinessActivityManager", "safetyUpload() uploadPs=" + strM23170a);
                return arrayList;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc.InterfaceC4530a
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc.InterfaceC4530a
        public String getUrl() {
            return C7326b.m38528d().m38534b("tuanyuan");
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc.InterfaceC4530a
        public boolean parseResponseJSON(JSONObject jSONObject) {
            return true;
        }
    }

    private C4929a() {
        this.f23667h = null;
        this.f23667h = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
    }

    /* JADX INFO: renamed from: g */
    private String m22556g() {
        if (C5369b.m25766i().mo21370c() != 1) {
            return null;
        }
        return C5276a.m25105b().m25115b(C5369b.m25766i().mo21367a()).f25737k;
    }

    /* JADX INFO: renamed from: h */
    private EnumC4606j m22557h() {
        EnumC4606j enumC4606j;
        if (C5369b.m25766i().mo21371d()) {
            enumC4606j = EnumC4606j.MOTOR;
        } else {
            enumC4606j = C5369b.m25766i().mo21375h() ? EnumC4606j.TRUCK : EnumC4606j.CAR;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BusinessActivityManager", "getCarType,carType:" + enumC4606j);
        }
        return enumC4606j;
    }

    /* JADX INFO: renamed from: i */
    public static C4929a m22560i() {
        if (f23659p == null) {
            synchronized (f23658o) {
                try {
                    if (f23659p == null) {
                        f23659p = new C4929a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f23659p;
    }

    /* JADX INFO: renamed from: j */
    private int m22561j() {
        InterfaceC4681b interfaceC4681bM21154d = C4678c.m21147p().m21154d();
        if (interfaceC4681bM21154d != null && interfaceC4681bM21154d.m21170d()) {
            return 2;
        }
        if (7 == C7255b0.m37998l()) {
            return 4;
        }
        return C5232a.f25542t ? 1 : 0;
    }

    /* JADX INFO: renamed from: k */
    private List<InterfaceC7339m> m22564k() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(new C7336j("cuid", C7261e0.m38054e() + ""));
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
            String currentVoice = voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.getCurrentVoice() : "";
            arrayList.add(new C7336j("voice_id", currentVoice));
            StringBuffer stringBuffer = new StringBuffer();
            try {
                stringBuffer.append(URLEncoder.encode(C7261e0.m38054e() + "", DataUtil.UTF8));
                stringBuffer.append(URLEncoder.encode(currentVoice + "", DataUtil.UTF8));
                stringBuffer.append("04ddebf63cf72ei5c5b272f285161e3b");
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BusinessActivityManager", "getUploadVoiceDataRequestParams,ascendParams:" + ((Object) stringBuffer) + ",e:" + e10);
                }
            }
            String strM22542a = m22542a(stringBuffer.toString());
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BusinessActivityManager", "getUploadVoiceDataRequestParams,ascendParams:" + ((Object) stringBuffer) + ",signStr:" + strM22542a);
            }
            arrayList.add(new C7336j(HttpConstants.SIGN, strM22542a));
            if (LogUtil.LOGGABLE) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    LogUtil.m37974e("BusinessActivityManager", "getUploadVoiceDataRequestParams---> (" + ((InterfaceC7339m) arrayList.get(i10)).mo38582a() + SystemInfoUtil.COMMA + ((InterfaceC7339m) arrayList.get(i10)).mo38583b() + ")");
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    private boolean m22566l() {
        if (!C4666b.m21082m0()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BusinessActivityManager", "用户未登陆");
            }
            return false;
        }
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (!TextUtils.isEmpty(voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.getCurrentVoice() : "")) {
            return true;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BusinessActivityManager", "isNeedUploadVoiceData,非个性化语音");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m22567m() {
        m22569a(1514);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x036e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0370 A[Catch: Exception -> 0x0393, TryCatch #3 {Exception -> 0x0393, blocks: (B:98:0x035e, B:102:0x0374, B:104:0x038a, B:108:0x0397, B:110:0x03a5, B:112:0x03d1, B:114:0x03db, B:116:0x03f1, B:118:0x03fb, B:120:0x0409, B:122:0x0423, B:124:0x043d, B:126:0x0457, B:130:0x0475, B:132:0x047f, B:134:0x0497, B:136:0x04b5, B:138:0x04d5, B:140:0x04f7, B:141:0x0501, B:143:0x050f, B:144:0x0519, B:148:0x052e, B:150:0x0554, B:101:0x0370), top: B:160:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:104:0x038a A[Catch: Exception -> 0x0393, TryCatch #3 {Exception -> 0x0393, blocks: (B:98:0x035e, B:102:0x0374, B:104:0x038a, B:108:0x0397, B:110:0x03a5, B:112:0x03d1, B:114:0x03db, B:116:0x03f1, B:118:0x03fb, B:120:0x0409, B:122:0x0423, B:124:0x043d, B:126:0x0457, B:130:0x0475, B:132:0x047f, B:134:0x0497, B:136:0x04b5, B:138:0x04d5, B:140:0x04f7, B:141:0x0501, B:143:0x050f, B:144:0x0519, B:148:0x052e, B:150:0x0554, B:101:0x0370), top: B:160:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0396  */
    /* JADX WARN: Code duplicated, block: B:112:0x03d1 A[Catch: Exception -> 0x0393, TryCatch #3 {Exception -> 0x0393, blocks: (B:98:0x035e, B:102:0x0374, B:104:0x038a, B:108:0x0397, B:110:0x03a5, B:112:0x03d1, B:114:0x03db, B:116:0x03f1, B:118:0x03fb, B:120:0x0409, B:122:0x0423, B:124:0x043d, B:126:0x0457, B:130:0x0475, B:132:0x047f, B:134:0x0497, B:136:0x04b5, B:138:0x04d5, B:140:0x04f7, B:141:0x0501, B:143:0x050f, B:144:0x0519, B:148:0x052e, B:150:0x0554, B:101:0x0370), top: B:160:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:113:0x03da  */
    /* JADX WARN: Code duplicated, block: B:116:0x03f1 A[Catch: Exception -> 0x0393, TryCatch #3 {Exception -> 0x0393, blocks: (B:98:0x035e, B:102:0x0374, B:104:0x038a, B:108:0x0397, B:110:0x03a5, B:112:0x03d1, B:114:0x03db, B:116:0x03f1, B:118:0x03fb, B:120:0x0409, B:122:0x0423, B:124:0x043d, B:126:0x0457, B:130:0x0475, B:132:0x047f, B:134:0x0497, B:136:0x04b5, B:138:0x04d5, B:140:0x04f7, B:141:0x0501, B:143:0x050f, B:144:0x0519, B:148:0x052e, B:150:0x0554, B:101:0x0370), top: B:160:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:117:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:129:0x0473  */
    /* JADX WARN: Code duplicated, block: B:140:0x04f7 A[Catch: Exception -> 0x0393, TryCatch #3 {Exception -> 0x0393, blocks: (B:98:0x035e, B:102:0x0374, B:104:0x038a, B:108:0x0397, B:110:0x03a5, B:112:0x03d1, B:114:0x03db, B:116:0x03f1, B:118:0x03fb, B:120:0x0409, B:122:0x0423, B:124:0x043d, B:126:0x0457, B:130:0x0475, B:132:0x047f, B:134:0x0497, B:136:0x04b5, B:138:0x04d5, B:140:0x04f7, B:141:0x0501, B:143:0x050f, B:144:0x0519, B:148:0x052e, B:150:0x0554, B:101:0x0370), top: B:160:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:143:0x050f A[Catch: Exception -> 0x0393, TryCatch #3 {Exception -> 0x0393, blocks: (B:98:0x035e, B:102:0x0374, B:104:0x038a, B:108:0x0397, B:110:0x03a5, B:112:0x03d1, B:114:0x03db, B:116:0x03f1, B:118:0x03fb, B:120:0x0409, B:122:0x0423, B:124:0x043d, B:126:0x0457, B:130:0x0475, B:132:0x047f, B:134:0x0497, B:136:0x04b5, B:138:0x04d5, B:140:0x04f7, B:141:0x0501, B:143:0x050f, B:144:0x0519, B:148:0x052e, B:150:0x0554, B:101:0x0370), top: B:160:0x035e }] */
    /* JADX WARN: Code duplicated, block: B:146:0x052c  */
    /* JADX WARN: Code duplicated, block: B:147:0x052d  */
    /* JADX WARN: Code duplicated, block: B:73:0x026e A[PHI: r4
      0x026e: PHI (r4v27 java.lang.String) = (r4v26 java.lang.String), (r4v80 java.lang.String) binds: [B:65:0x024d, B:67:0x0255] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x02ac A[Catch: Exception -> 0x026b, TryCatch #0 {Exception -> 0x026b, blocks: (B:70:0x0267, B:74:0x0270, B:76:0x027e, B:78:0x02ac, B:80:0x02b6, B:82:0x02cc, B:84:0x02d6, B:86:0x02ec, B:88:0x02f6, B:90:0x030c, B:92:0x0322, B:94:0x0338, B:96:0x034e), top: B:154:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:82:0x02cc A[Catch: Exception -> 0x026b, TryCatch #0 {Exception -> 0x026b, blocks: (B:70:0x0267, B:74:0x0270, B:76:0x027e, B:78:0x02ac, B:80:0x02b6, B:82:0x02cc, B:84:0x02d6, B:86:0x02ec, B:88:0x02f6, B:90:0x030c, B:92:0x0322, B:94:0x0338, B:96:0x034e), top: B:154:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ec A[Catch: Exception -> 0x026b, TryCatch #0 {Exception -> 0x026b, blocks: (B:70:0x0267, B:74:0x0270, B:76:0x027e, B:78:0x02ac, B:80:0x02b6, B:82:0x02cc, B:84:0x02d6, B:86:0x02ec, B:88:0x02f6, B:90:0x030c, B:92:0x0322, B:94:0x0338, B:96:0x034e), top: B:154:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x030c A[Catch: Exception -> 0x026b, TryCatch #0 {Exception -> 0x026b, blocks: (B:70:0x0267, B:74:0x0270, B:76:0x027e, B:78:0x02ac, B:80:0x02b6, B:82:0x02cc, B:84:0x02d6, B:86:0x02ec, B:88:0x02f6, B:90:0x030c, B:92:0x0322, B:94:0x0338, B:96:0x034e), top: B:154:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0321  */
    /* JADX WARN: Code duplicated, block: B:94:0x0338 A[Catch: Exception -> 0x026b, TryCatch #0 {Exception -> 0x026b, blocks: (B:70:0x0267, B:74:0x0270, B:76:0x027e, B:78:0x02ac, B:80:0x02b6, B:82:0x02cc, B:84:0x02d6, B:86:0x02ec, B:88:0x02f6, B:90:0x030c, B:92:0x0322, B:94:0x0338, B:96:0x034e), top: B:154:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x034d  */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x030c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x0338, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public void m22574a(boolean z10, int i10) {
        String str;
        String str2;
        double latitudeE6;
        double d10;
        String str3;
        double latitudeE7;
        double d11;
        String str4;
        String str5;
        String string;
        String string2;
        String string3;
        String str6;
        String str7;
        String str8;
        String string4;
        String string5;
        String string6;
        String strM22556g;
        String strM20508k;
        String urlParamsSign;
        String currentUUID = JNITrajectoryControl.sInstance.getCurrentUUID();
        if (JNITrajectoryControl.sInstance.getTrajectoryLength(currentUUID) == 0) {
            LogUtil.m37974e("BusinessActivityManager", "uploadData: return --> curMilea = 0");
            C7411b.m39083r().m39087a("8.2.c", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            return;
        }
        if (this.f23666g == null) {
            LogUtil.m37974e("BusinessActivityManager", "uploadData: return --> model = null");
            C7411b.m39083r().m39087a("8.2.c", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, "1");
            return;
        }
        LogUtil.m37974e("BusinessActivityManager", "uploadData,mBusinessActivityModel.atype:" + this.f23666g.f23564b);
        Bundle bundle = new Bundle();
        JNITrajectoryControl.sInstance.getPostParams(this.f23666g.f23564b, currentUUID, bundle);
        C4923b c4923b = this.f23666g;
        c4923b.f23556U = bundle;
        if (!c4923b.m22458d() && !TextUtils.isEmpty(C4666b.m21059g())) {
            String strM21059g = C4666b.m21059g();
            Bundle bundle2 = new Bundle();
            JNITrajectoryControl.sInstance.getPostParamsForBdussUpdated(bundle2, strM21059g);
            LogUtil.m37974e("BusinessActivityManager", "reload upload Data. uploadData=" + bundle2);
            m22560i().m22568a().f23556U = bundle2;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BusinessActivityManager", "uploadData: isNeedUploadData --> " + m22577b());
            }
            arrayList.add(new C7336j("hit", m22577b() ? "0" : "1"));
            if (this.f23666g.f23556U != null) {
                RoutePlanNode routePlanNodeM22523o = this.f23667h.m22523o();
                RoutePlanNode routePlanNodeM22508g = this.f23667h.m22508g();
                if (routePlanNodeM22523o != null) {
                    double longitudeE6 = ((double) routePlanNodeM22523o.mGeoPoint.getLongitudeE6()) / 100000.0d;
                    latitudeE6 = ((double) routePlanNodeM22523o.mGeoPoint.getLatitudeE6()) / 100000.0d;
                    d10 = longitudeE6;
                } else {
                    latitudeE6 = -1.0d;
                    d10 = -1.0d;
                }
                if (routePlanNodeM22508g != null) {
                    str3 = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
                    try {
                        double longitudeE7 = ((double) routePlanNodeM22508g.mGeoPoint.getLongitudeE6()) / 100000.0d;
                        latitudeE7 = ((double) routePlanNodeM22508g.mGeoPoint.getLatitudeE6()) / 100000.0d;
                        d11 = longitudeE7;
                    } catch (Exception e10) {
                        e = e10;
                        str2 = "BusinessActivityManager";
                        str = str3;
                        LogUtil.m37974e(str2, "uploadData().e:" + e);
                        C7411b.m39083r().m39087a("8.2.c", str, null, "3");
                        return;
                    }
                } else {
                    str3 = r3;
                    latitudeE7 = -1.0d;
                    d11 = -1.0d;
                }
                try {
                    String str9 = d10 + SystemInfoUtil.COMMA + latitudeE6;
                    String str10 = d11 + SystemInfoUtil.COMMA + latitudeE7;
                    arrayList.add(new C7336j("aid", "0"));
                    String str11 = "";
                    arrayList.add(new C7336j("as", this.f23666g.f23556U.containsKey("pcDataSign") ? this.f23666g.f23556U.getString("pcDataSign") : ""));
                    arrayList.add(new C7336j("atype", "" + this.f23666g.f23564b));
                    if (C4864a.m22006g().m22014d() != null) {
                        str4 = "" + C4864a.m22006g().m22014d().f23348b;
                    } else {
                        str4 = "0";
                    }
                    arrayList.add(new C7336j("cityid", str4));
                    if (this.f23666g.f23556U.containsKey("ulCreateTime")) {
                        str5 = "" + this.f23666g.f23556U.getLong("ulCreateTime");
                    } else {
                        str5 = "";
                    }
                    arrayList.add(new C7336j("ct", str5));
                    String string7 = this.f23666g.f23556U.containsKey("pcCuid") ? this.f23666g.f23556U.getString("pcCuid") : "";
                    if (TextUtils.isEmpty(string7)) {
                        string7 = C7261e0.m38054e();
                        if (LogUtil.LOGGABLE) {
                            str2 = "BusinessActivityManager";
                            try {
                                LogUtil.m37974e(str2, "cuid is empty,reSet the cuid:" + string7);
                            } catch (Exception e11) {
                                e = e11;
                                str = str3;
                                LogUtil.m37974e(str2, "uploadData().e:" + e);
                                C7411b.m39083r().m39087a("8.2.c", str, null, "3");
                                return;
                            }
                        } else {
                            str2 = r4;
                        }
                        arrayList.add(new C7336j("cuid", string7));
                        arrayList.add(new C7336j("data_type", "" + EnumC4609m.FINAL.m20689a()));
                        arrayList.add(new C7336j("end_position", str10));
                        if (this.f23666g.f23556U.containsKey("pcFrom")) {
                            string = this.f23666g.f23556U.getString("pcFrom");
                        } else {
                            string = "";
                        }
                        arrayList.add(new C7336j("from", string));
                        if (this.f23666g.f23556U.containsKey("pcGuid")) {
                            string2 = this.f23666g.f23556U.getString("pcGuid");
                        } else {
                            string2 = "";
                        }
                        arrayList.add(new C7336j("guid", string2));
                        if (this.f23666g.f23556U.containsKey("pcNaviActInfo")) {
                            string3 = this.f23666g.f23556U.getString("pcNaviActInfo");
                        } else {
                            string3 = "";
                        }
                        arrayList.add(new C7336j("navi_act_info", string3));
                        if (this.f23666g.f23556U.containsKey("bIsChangedKey")) {
                            str6 = "" + (this.f23666g.f23556U.getBoolean("bIsChangedKey") ? 1 : 0);
                        } else {
                            str6 = "";
                        }
                        arrayList.add(new C7336j("pek", str6));
                        if (this.f23666g.f23556U.containsKey("unKeyVesion")) {
                            str7 = "" + this.f23666g.f23556U.getInt("unKeyVesion");
                        } else {
                            str7 = "";
                        }
                        arrayList.add(new C7336j(C11869f.f67393T, str7));
                        str = str3;
                        try {
                            arrayList.add(new C7336j("qtv", str));
                            if (TextUtils.isEmpty(this.f23666g.f23604v)) {
                                str8 = "";
                            } else {
                                str8 = this.f23666g.f23604v;
                            }
                            arrayList.add(new C7336j(C11869f.f67403aC, str8));
                            if (this.f23666g.f23556U.containsKey("pcSessionID")) {
                                string4 = this.f23666g.f23556U.getString("pcSessionID");
                            } else {
                                string4 = "";
                            }
                            arrayList.add(new C7336j(MapItem.KEY_ITEM_SID, string4));
                            arrayList.add(new C7336j("st", "" + this.f23666g.f23566c));
                            arrayList.add(new C7336j("start_position", str9));
                            if (this.f23666g.f23556U.containsKey("pcSoftVersion")) {
                                string5 = this.f23666g.f23556U.getString("pcSoftVersion");
                            } else {
                                string5 = "";
                            }
                            arrayList.add(new C7336j("sv", string5));
                            if (this.f23666g.f23556U.containsKey("pcPoiID")) {
                                string6 = this.f23666g.f23556U.getString("pcPoiID");
                            } else {
                                string6 = "";
                            }
                            arrayList.add(new C7336j("uid", string6));
                            arrayList.add(new C7336j("yaw_num", String.valueOf(C5388a.m25907f().m25909a().m25930g())));
                            arrayList.add(new C7336j("mainside_num", String.valueOf(C5388a.m25907f().m25909a().m25921b())));
                            arrayList.add(new C7336j("is_switch", String.valueOf(C5388a.m25907f().m25909a().m25924c())));
                            arrayList.add(new C7336j("pk_t", String.valueOf(C5388a.m25907f().m25909a().m25929f())));
                            arrayList.add(new C7336j("flag", z10 ? "1" : "0"));
                            arrayList.add(new C7336j("nav_way", "" + i10));
                            arrayList.add(new C7336j("car_type", "" + m22557h().m20684a()));
                            arrayList.add(new C7336j("truck_type", "" + C5350b.m25536f().mo25531b().f26152a));
                            arrayList.add(new C7336j("truck_ext", "" + C5350b.m25536f().mo25531b().f26168q));
                            strM22556g = m22556g();
                            if (strM22556g != null) {
                                arrayList.add(new C7336j("car_brand", strM22556g));
                            }
                            strM20508k = BNRoutePlaner.getInstance().m20508k();
                            if (!TextUtils.isEmpty(strM20508k)) {
                                arrayList.add(new C7336j("speech_id", strM20508k));
                            }
                            C7325a.m38526a(arrayList);
                            String strM23170a = C5042d.m23170a(arrayList);
                            urlParamsSign = JNITrajectoryControl.sInstance.getUrlParamsSign(strM23170a);
                            if (TextUtils.isEmpty(urlParamsSign)) {
                                str11 = urlParamsSign;
                            }
                            arrayList.add(new C7336j(HttpConstants.SIGN, str11));
                            LogUtil.m37974e(str2, "getRequestParams() uploadData --> " + strM23170a + "&sign=" + str11);
                        } catch (Exception e12) {
                            e = e12;
                            LogUtil.m37974e(str2, "uploadData().e:" + e);
                            C7411b.m39083r().m39087a("8.2.c", str, null, "3");
                            return;
                        }
                    } else {
                        str2 = r4;
                        arrayList.add(new C7336j("cuid", string7));
                        arrayList.add(new C7336j("data_type", "" + EnumC4609m.FINAL.m20689a()));
                        arrayList.add(new C7336j("end_position", str10));
                        if (this.f23666g.f23556U.containsKey("pcFrom")) {
                            string = this.f23666g.f23556U.getString("pcFrom");
                        } else {
                            string = "";
                        }
                        arrayList.add(new C7336j("from", string));
                        if (this.f23666g.f23556U.containsKey("pcGuid")) {
                            string2 = this.f23666g.f23556U.getString("pcGuid");
                        } else {
                            string2 = "";
                        }
                        arrayList.add(new C7336j("guid", string2));
                        if (this.f23666g.f23556U.containsKey("pcNaviActInfo")) {
                            string3 = this.f23666g.f23556U.getString("pcNaviActInfo");
                        } else {
                            string3 = "";
                        }
                        arrayList.add(new C7336j("navi_act_info", string3));
                        if (this.f23666g.f23556U.containsKey("bIsChangedKey")) {
                            str6 = "" + (this.f23666g.f23556U.getBoolean("bIsChangedKey") ? 1 : 0);
                        } else {
                            str6 = "";
                        }
                        arrayList.add(new C7336j("pek", str6));
                        if (this.f23666g.f23556U.containsKey("unKeyVesion")) {
                            str7 = "" + this.f23666g.f23556U.getInt("unKeyVesion");
                        } else {
                            str7 = "";
                        }
                        arrayList.add(new C7336j(C11869f.f67393T, str7));
                        str = str3;
                        arrayList.add(new C7336j("qtv", str));
                        if (TextUtils.isEmpty(this.f23666g.f23604v)) {
                            str8 = "";
                        } else {
                            str8 = this.f23666g.f23604v;
                        }
                        arrayList.add(new C7336j(C11869f.f67403aC, str8));
                        if (this.f23666g.f23556U.containsKey("pcSessionID")) {
                            string4 = this.f23666g.f23556U.getString("pcSessionID");
                        } else {
                            string4 = "";
                        }
                        arrayList.add(new C7336j(MapItem.KEY_ITEM_SID, string4));
                        arrayList.add(new C7336j("st", "" + this.f23666g.f23566c));
                        arrayList.add(new C7336j("start_position", str9));
                        if (this.f23666g.f23556U.containsKey("pcSoftVersion")) {
                            string5 = this.f23666g.f23556U.getString("pcSoftVersion");
                        } else {
                            string5 = "";
                        }
                        arrayList.add(new C7336j("sv", string5));
                        if (this.f23666g.f23556U.containsKey("pcPoiID")) {
                            string6 = this.f23666g.f23556U.getString("pcPoiID");
                        } else {
                            string6 = "";
                        }
                        arrayList.add(new C7336j("uid", string6));
                        arrayList.add(new C7336j("yaw_num", String.valueOf(C5388a.m25907f().m25909a().m25930g())));
                        arrayList.add(new C7336j("mainside_num", String.valueOf(C5388a.m25907f().m25909a().m25921b())));
                        arrayList.add(new C7336j("is_switch", String.valueOf(C5388a.m25907f().m25909a().m25924c())));
                        arrayList.add(new C7336j("pk_t", String.valueOf(C5388a.m25907f().m25909a().m25929f())));
                        arrayList.add(new C7336j("flag", z10 ? "1" : "0"));
                        arrayList.add(new C7336j("nav_way", "" + i10));
                        arrayList.add(new C7336j("car_type", "" + m22557h().m20684a()));
                        arrayList.add(new C7336j("truck_type", "" + C5350b.m25536f().mo25531b().f26152a));
                        arrayList.add(new C7336j("truck_ext", "" + C5350b.m25536f().mo25531b().f26168q));
                        strM22556g = m22556g();
                        if (strM22556g != null) {
                            arrayList.add(new C7336j("car_brand", strM22556g));
                        }
                        strM20508k = BNRoutePlaner.getInstance().m20508k();
                        if (!TextUtils.isEmpty(strM20508k)) {
                            arrayList.add(new C7336j("speech_id", strM20508k));
                        }
                        C7325a.m38526a(arrayList);
                        String strM23170a2 = C5042d.m23170a(arrayList);
                        urlParamsSign = JNITrajectoryControl.sInstance.getUrlParamsSign(strM23170a2);
                        if (TextUtils.isEmpty(urlParamsSign)) {
                            str11 = urlParamsSign;
                        }
                        arrayList.add(new C7336j(HttpConstants.SIGN, str11));
                        LogUtil.m37974e(str2, "getRequestParams() uploadData --> " + strM23170a2 + "&sign=" + str11);
                    }
                } catch (Exception e13) {
                    e = e13;
                    str2 = r4;
                }
            } else {
                str = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
                str2 = "BusinessActivityManager";
            }
            C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("BusinessUpload"), C7329c.m38542a(arrayList), new d(), null);
        } catch (Exception e14) {
            e = e14;
            str = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            str2 = "BusinessActivityManager";
        }
    }

    /* JADX INFO: renamed from: b */
    public void m22576b(int i10) {
        C4923b c4923b = this.f23666g;
        if (c4923b == null) {
            return;
        }
        if (i10 != 1538) {
            switch (i10) {
                case 1510:
                    if (TextUtils.isEmpty(c4923b.f23586m)) {
                        m22576b(1511);
                        return;
                    }
                    C4923b c4923b2 = this.f23666g;
                    c4923b2.f23588n = C5005c.m22901b(c4923b2.f23586m, "");
                    if (this.f23666g.f23588n != null) {
                        m22576b(1511);
                        return;
                    }
                    break;
                case 1511:
                    if (TextUtils.isEmpty(c4923b.f23590o)) {
                        m22576b(1512);
                        return;
                    }
                    C4923b c4923b3 = this.f23666g;
                    c4923b3.f23592p = C5005c.m22901b(c4923b3.f23590o, "");
                    if (this.f23666g.f23592p != null) {
                        m22576b(1512);
                        return;
                    }
                    break;
                case 1512:
                    if (TextUtils.isEmpty(c4923b.f23606w)) {
                        m22576b(1513);
                        return;
                    }
                    C4923b c4923b4 = this.f23666g;
                    c4923b4.f23607x = C5005c.m22901b(c4923b4.f23606w, "");
                    if (this.f23666g.f23607x != null) {
                        m22576b(1513);
                        return;
                    }
                    break;
                case 1513:
                    if (TextUtils.isEmpty(c4923b.f23540E)) {
                        m22569a(1516);
                        return;
                    }
                    C4923b c4923b5 = this.f23666g;
                    c4923b5.f23541F = C5005c.m22901b(c4923b5.f23540E, "");
                    if (this.f23666g.f23541F != null) {
                        m22569a(1516);
                        return;
                    }
                    break;
                default:
                    switch (i10) {
                        case 1530:
                            if (TextUtils.isEmpty(c4923b.f23542G)) {
                                m22576b(1531);
                                return;
                            }
                            C4923b c4923b6 = this.f23666g;
                            c4923b6.f23547L = C5005c.m22901b(c4923b6.f23542G, "");
                            if (this.f23666g.f23547L != null) {
                                m22576b(1531);
                                return;
                            }
                            break;
                        case 1531:
                            if (TextUtils.isEmpty(c4923b.f23543H)) {
                                m22576b(1532);
                                return;
                            }
                            C4923b c4923b7 = this.f23666g;
                            c4923b7.f23548M = C5005c.m22901b(c4923b7.f23543H, "");
                            if (this.f23666g.f23548M != null) {
                                m22576b(1532);
                                return;
                            }
                            break;
                        case 1532:
                            if (TextUtils.isEmpty(c4923b.f23544I)) {
                                m22576b(1533);
                                return;
                            }
                            C4923b c4923b8 = this.f23666g;
                            c4923b8.f23549N = C5005c.m22901b(c4923b8.f23544I, "");
                            if (this.f23666g.f23549N != null) {
                                m22576b(1533);
                                return;
                            }
                            break;
                        case 1533:
                            if (TextUtils.isEmpty(c4923b.f23546K)) {
                                m22576b(1534);
                                return;
                            }
                            C4923b c4923b9 = this.f23666g;
                            c4923b9.f23551P = C5005c.m22901b(c4923b9.f23546K, "");
                            if (this.f23666g.f23551P != null) {
                                m22576b(1534);
                                return;
                            }
                            break;
                        case 1534:
                            if (TextUtils.isEmpty(c4923b.f23545J)) {
                                m22569a(1535);
                                return;
                            }
                            C4923b c4923b10 = this.f23666g;
                            c4923b10.f23550O = C5005c.m22901b(c4923b10.f23545J, "");
                            if (this.f23666g.f23550O != null) {
                                m22569a(1535);
                                return;
                            }
                            break;
                        default:
                            return;
                    }
                    break;
            }
        } else {
            if (TextUtils.isEmpty(c4923b.f23563a0)) {
                return;
            }
            C4923b c4923b11 = this.f23666g;
            c4923b11.f23565b0 = C5005c.m22901b(c4923b11.f23563a0, "");
            if (this.f23666g.f23565b0 != null) {
                return;
            }
        }
        if (this.f23666g != null) {
            C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, this.f23669j, i10, 10000);
            CmdGeneralHttpRequestFunc.m20079a(c4538i, new b(i10));
            C4526b.m20057a().m20064a(c4538i);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m22578c() {
        if (this.f23666g == null) {
            return;
        }
        m22560i().m22568a().m22461g();
        m22560i().m22568a().m22460f();
        m22560i().m22568a().f23597r0 = -1;
        C5004b.m22887d().m22894a();
    }

    /* JADX INFO: renamed from: d */
    public void m22579d() {
        LogUtil.m37974e("BusinessActivityManager", "releaseAllRes:  --> ");
        C5003a.m22871f().m22873b();
        C4923b c4923b = this.f23666g;
        if (c4923b != null) {
            c4923b.m22455a();
        }
        Handler handler = this.f23669j;
        if (handler != null) {
            handler.removeCallbacks(this.f23670k);
        }
        this.f23660a = null;
        this.f23662c = null;
        this.f23664e = null;
        this.f23668i = 0L;
    }

    /* JADX INFO: renamed from: e */
    public void m22580e() {
        LogUtil.m37974e("BusinessActivityManager", "stopMileageCheck:  --> ");
        Handler handler = this.f23669j;
        if (handler != null) {
            handler.removeCallbacks(this.f23670k);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m22581f() {
        if (m22566l()) {
            try {
                C7328b.m38537a().mo18692a(C7326b.m38528d().m38531a("upload_on_voice_package_download_complete"), C7329c.m38542a(m22564k()), new a(this), new C7331e());
            } catch (Throwable th2) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("uploadVoiceData", "error:" + th2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.a$a */
    public class a extends AbstractC7333g {
        public a(C4929a c4929a) {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BusinessActivityManager", "uploadVoiceData,onFailure, statusCode:" + i10 + ",responseString:" + str);
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BusinessActivityManager", "uploadVoiceData,onSuccess, statusCode:" + i10 + ",responseString:" + str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.a$d */
    public class d extends AbstractC7333g {
        public d() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            LogUtil.m37974e("BusinessActivityManager", "uploadData().ok statusCode=" + i10 + ", s=" + str);
            C7411b c7411bM39083r = C7411b.m39083r();
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(i10);
            c7411bM39083r.m39087a("8.2.c", "1", sb2.toString(), null);
            if (str == null || str.length() <= 0) {
                return;
            }
            try {
                C4929a.this.m22546a(new JSONObject(str));
            } catch (JSONException e10) {
                if (LogUtil.LOGGABLE) {
                    e10.printStackTrace();
                }
                if (C4929a.this.f23669j != null) {
                    Message messageObtainMessage = C4929a.this.f23669j.obtainMessage();
                    messageObtainMessage.what = 1501;
                    messageObtainMessage.arg1 = -9999;
                    messageObtainMessage.sendToTarget();
                }
            }
            if (C4929a.this.f23669j != null) {
                Message messageObtainMessage2 = C4929a.this.f23669j.obtainMessage();
                messageObtainMessage2.what = 1501;
                messageObtainMessage2.arg1 = 0;
                messageObtainMessage2.sendToTarget();
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("BusinessActivityManager", "uploadData().err statusCode=" + i10 + ", s=" + str);
            C7411b c7411bM39083r = C7411b.m39083r();
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(i10);
            c7411bM39083r.m39087a("8.2.c", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, sb2.toString(), null);
            if (C4929a.this.f23669j != null) {
                Message messageObtainMessage = C4929a.this.f23669j.obtainMessage();
                messageObtainMessage.what = 1501;
                messageObtainMessage.arg1 = -9999;
                messageObtainMessage.sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.a$e */
    public class e extends AbstractC7333g {
        public e() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            LogUtil.m37974e("BusinessActivityManager", "uploadDataForNaving().ok statusCode=" + i10 + ", s=" + str);
            C7411b c7411bM39083r = C7411b.m39083r();
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(i10);
            c7411bM39083r.m39087a("8.2.b", "1", sb2.toString(), null);
            if (str == null || str.length() <= 0) {
                return;
            }
            try {
                C4929a.this.m22550b(new JSONObject(str));
            } catch (JSONException e10) {
                if (LogUtil.LOGGABLE) {
                    e10.printStackTrace();
                }
                if (C4929a.this.f23669j != null) {
                    Message messageObtainMessage = C4929a.this.f23669j.obtainMessage();
                    messageObtainMessage.what = 1502;
                    messageObtainMessage.arg1 = -9999;
                    messageObtainMessage.sendToTarget();
                }
            }
            if (C4929a.this.f23669j != null) {
                Message messageObtainMessage2 = C4929a.this.f23669j.obtainMessage();
                messageObtainMessage2.what = 1502;
                messageObtainMessage2.arg1 = 0;
                messageObtainMessage2.sendToTarget();
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("BusinessActivityManager", "uploadDataForNaving().err statusCode=" + i10 + ", s=" + str);
            C7411b c7411bM39083r = C7411b.m39083r();
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(i10);
            c7411bM39083r.m39087a("8.2.b", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, sb2.toString(), null);
            if (C4929a.this.f23669j != null) {
                Message messageObtainMessage = C4929a.this.f23669j.obtainMessage();
                messageObtainMessage.what = 1502;
                messageObtainMessage.arg1 = -9999;
                messageObtainMessage.sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private int m22547b(int i10, int i11) {
        if (!this.f23666g.m22456b()) {
            LogUtil.m37974e("BusinessActivityManager", "checkParking() check failed for disable");
            return 0;
        }
        if (i10 < 3 && i11 >= 200) {
            Bundle bundleM37997k = C7255b0.m37997k();
            if (bundleM37997k != null && bundleM37997k.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist) && 50 < bundleM37997k.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist)) {
                this.f23666g.m22460f();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BusinessActivityManager", "checkParking() check failed. nextTurnDist=" + bundleM37997k.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist));
                }
                return 0;
            }
            C4923b c4923b = this.f23666g;
            if (c4923b.f23601t0 <= 0) {
                c4923b.f23601t0 = SystemClock.elapsedRealtime();
                LogUtil.m37974e("BusinessActivityManager", "checkParking() check time 1 ");
                return 1;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C4923b c4923b2 = this.f23666g;
            if (jElapsedRealtime - c4923b2.f23601t0 > 5000) {
                c4923b2.f23599s0 = true;
                LogUtil.m37974e("BusinessActivityManager", "checkParking() check ok speed=" + i10);
                if (!LogUtil.LOGGABLE) {
                    return 2;
                }
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "停车触发商业水滴显示");
                return 2;
            }
            LogUtil.m37974e("BusinessActivityManager", "checkParking() check time 2 ");
            return 1;
        }
        this.f23666g.m22460f();
        LogUtil.m37974e("BusinessActivityManager", "checkParking() check failed. speed=" + i10 + ", naviDis=" + i11);
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m22577b() {
        if (!C5044f.m23195c().f24119c.f24256D) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BusinessActivityManager", "isNeedUploadData,isAntiOpen:false");
            }
            return true;
        }
        boolean z10 = !C7365g.m38703j().m38712g();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BusinessActivityManager", "isNeedUploadData,isNotMock:" + z10);
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m22550b(JSONObject jSONObject) {
        if (jSONObject == null || this.f23666g == null) {
            return false;
        }
        try {
            LogUtil.m37974e("BusinessActivityManager", "parseUploadJSONForNaving() json --> " + jSONObject);
            this.f23666g.f23587m0 = jSONObject.getInt("errno");
            this.f23666g.f23589n0 = jSONObject.getString("errmsg");
            C7411b.m39083r().m39087a("8.2.e", "1", "" + this.f23666g.f23587m0, null);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public C4923b m22568a() {
        if (this.f23666g == null) {
            this.f23666g = new C4923b();
        }
        return this.f23666g;
    }

    /* JADX INFO: renamed from: a */
    public void m22569a(int i10) {
        C4923b c4923b = this.f23666g;
        if (c4923b == null) {
            return;
        }
        if (i10 != 1535) {
            switch (i10) {
                case 1514:
                    if (TextUtils.isEmpty(c4923b.f23572f)) {
                        m22576b(1510);
                        C5003a.m22871f().m22875d();
                        return;
                    }
                    C4923b c4923b2 = this.f23666g;
                    c4923b2.f23574g = C5005c.m22898a(c4923b2.f23572f, "");
                    if (!TextUtils.isEmpty(this.f23666g.f23574g)) {
                        m22576b(1510);
                        C5003a.m22871f().m22875d();
                        return;
                    }
                    break;
                case 1515:
                    if (TextUtils.isEmpty(c4923b.f23576h)) {
                        m22576b(1530);
                        return;
                    }
                    C4923b c4923b3 = this.f23666g;
                    c4923b3.f23578i = C5005c.m22898a(c4923b3.f23576h, "");
                    if (!TextUtils.isEmpty(this.f23666g.f23578i)) {
                        m22576b(1530);
                        return;
                    }
                    break;
                case 1516:
                    if (TextUtils.isEmpty(c4923b.f23600t)) {
                        m22569a(1515);
                        return;
                    }
                    C4923b c4923b4 = this.f23666g;
                    c4923b4.f23602u = C5005c.m22898a(c4923b4.f23600t, "");
                    if (!TextUtils.isEmpty(this.f23666g.f23602u)) {
                        m22569a(1515);
                        return;
                    }
                    break;
                default:
                    return;
            }
        } else {
            if (TextUtils.isEmpty(c4923b.f23552Q)) {
                m22576b(1538);
                return;
            }
            C4923b c4923b5 = this.f23666g;
            c4923b5.f23553R = C5005c.m22898a(c4923b5.f23552Q, "");
            if (!TextUtils.isEmpty(this.f23666g.f23553R)) {
                m22576b(1538);
                return;
            }
        }
        if (this.f23666g != null) {
            C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, this.f23669j, i10, 10000);
            CmdGeneralHttpRequestFunc.m20079a(c4538i, new c(i10));
            C4526b.m20057a().m20064a(c4538i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22573a(boolean z10) {
        C4923b c4923b;
        if (z10 || (c4923b = this.f23666g) == null) {
            return;
        }
        c4923b.m22461g();
        this.f23666g.m22460f();
        C5004b.m22887d().m22894a();
    }

    /* JADX INFO: renamed from: a */
    public void m22570a(Activity activity, double d10) {
        C4923b c4923b;
        if (activity == null || (c4923b = this.f23666g) == null) {
            return;
        }
        if (!c4923b.f23580j) {
            LogUtil.m37974e("BusinessActivityManager", "updateGPSSpeed() return for activity is not open.");
            return;
        }
        if (C5004b.m22887d().m22897b()) {
            LogUtil.m37974e("BusinessActivityManager", "updateGPSSpeed() return for activity is showing.");
            return;
        }
        C4923b c4923b2 = this.f23666g;
        if (c4923b2.f23595q0 || c4923b2.f23599s0) {
            LogUtil.m37974e("BusinessActivityManager", "updateGPSSpeed() return for isTrafficJam=" + this.f23666g.f23595q0 + ", isParking=" + this.f23666g.f23599s0);
            return;
        }
        int i10 = (int) ((d10 * 3.6d) + 0.5d);
        if (i10 > 20) {
            LogUtil.m37974e("BusinessActivityManager", "updateGPSSpeed() return for speed over and hide views.");
            return;
        }
        if (!C5004b.m22887d().m22897b() && (m22560i().m22568a().f23537B >= m22560i().m22568a().f23609z || m22560i().m22568a().f23538C >= m22560i().m22568a().f23536A)) {
            LogUtil.m37974e("BusinessActivityManager", "updateGPSSpeed() return . received=" + m22560i().m22568a().f23539D + ", hasShowCount=" + m22560i().m22568a().f23537B);
            return;
        }
        int trajectoryLength = (int) JNITrajectoryControl.sInstance.getTrajectoryLength(JNITrajectoryControl.sInstance.getCurrentUUID());
        LogUtil.m37974e("BusinessActivityManager", "updateGPSSpeed() navidist=" + trajectoryLength);
        if (!m22575a(i10, trajectoryLength)) {
            int iM22547b = m22547b(i10, trajectoryLength);
            if (iM22547b == 0 || iM22547b == 1) {
                C5004b.m22887d().m22894a();
                return;
            } else {
                if (iM22547b == 2) {
                    C5004b.m22887d().m22895a((Context) activity, false);
                    return;
                }
                return;
            }
        }
        C5004b.m22887d().m22895a((Context) activity, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m22575a(int i10, int i11) {
        if (!this.f23666g.m22457c()) {
            LogUtil.m37974e("BusinessActivityManager", "checkTrafficJam() check failed for disable");
            return false;
        }
        if (i10 < 20 && i11 >= 200) {
            Bundle bundleM37999m = C7255b0.m37999m();
            if (bundleM37999m != null && bundleM37999m.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist)) {
                int i12 = bundleM37999m.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist);
                if (i12 <= 0) {
                    this.f23666g.m22461g();
                    LogUtil.m37974e("BusinessActivityManager", "checkTrafficJam() check failed for remainTotalDist=" + i12);
                    return false;
                }
                LogUtil.m37974e("BusinessActivityManager", "checkTrafficJam() check failed for road condition is null");
                return false;
            }
            this.f23666g.m22461g();
            LogUtil.m37974e("BusinessActivityManager", "checkTrafficJam() check failed for total guide info not exists");
            return false;
        }
        this.f23666g.m22461g();
        LogUtil.m37974e("BusinessActivityManager", "checkTrafficJam() check failed for speed=" + i10 + ", naviDis=" + i11);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m22546a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        String str;
        String str2;
        JSONArray jSONArray2;
        if (jSONObject == null || this.f23666g == null) {
            return false;
        }
        String str3 = "list";
        try {
            LogUtil.m37974e("BusinessActivityManager", "parseUploadJSON() uploadData --> " + jSONObject);
            this.f23666g.f23557V = jSONObject.getInt("errno");
            this.f23666g.f23558W = jSONObject.getString("errmsg");
            String str4 = "hicon";
            C7411b.m39083r().m39087a("8.2.e", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "" + this.f23666g.f23557V, null);
            JSONObject jSONObject3 = jSONObject.getJSONObject("data");
            if (jSONObject3 != null) {
                try {
                    this.f23666g.f23559X = jSONObject3.getString("tips");
                    this.f23666g.f23560Y = jSONObject3.getString("click_tips");
                } catch (Exception e10) {
                    if (LogUtil.LOGGABLE) {
                        e10.printStackTrace();
                    }
                }
            }
            if (jSONObject3 != null) {
                try {
                    if (jSONObject3.has("yellow_tip") && (jSONObject2 = jSONObject3.getJSONObject("yellow_tip")) != null && jSONObject2.has("is_show")) {
                        this.f23666g.f23583k0 = jSONObject2.getInt("is_show");
                    }
                } catch (Exception e11) {
                    if (!LogUtil.LOGGABLE) {
                        return true;
                    }
                    e11.printStackTrace();
                    return true;
                }
            }
            JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject("growth") : null;
            if (jSONObject4 == null) {
                return true;
            }
            if (jSONObject4.has(MessageBundle.TITLE_ENTRY)) {
                this.f23666g.f23567c0 = jSONObject4.getString(MessageBundle.TITLE_ENTRY);
            }
            if (jSONObject4.has("icon")) {
                this.f23666g.f23569d0 = jSONObject4.getString("icon");
            }
            if (jSONObject4.has("tips")) {
                this.f23666g.f23573f0 = jSONObject4.getString("tips");
            }
            if (jSONObject4.has("c_tips")) {
                this.f23666g.f23575g0 = jSONObject4.getString("c_tips");
            }
            if (jSONObject4.has("hlink")) {
                this.f23666g.f23577h0 = jSONObject4.getString("hlink");
            }
            if (jSONObject4.has("from")) {
                this.f23666g.f23579i0 = jSONObject4.getInt("from");
            }
            if (jSONObject4.has("to")) {
                this.f23666g.f23581j0 = jSONObject4.getInt("to");
            }
            if (!jSONObject4.has("privilege") || (jSONArray = jSONObject4.getJSONArray("privilege")) == null) {
                return true;
            }
            int length = jSONArray.length();
            int i10 = 0;
            while (i10 < length) {
                JSONObject jSONObject5 = jSONArray.getJSONObject(i10);
                C4923b.a aVar = new C4923b.a();
                try {
                    aVar.f23610a = jSONObject5.getString("card_type");
                    aVar.f23611b = jSONObject5.getString("hint");
                    aVar.f23612c = jSONObject5.getInt("unlock");
                    aVar.f23613d = jSONObject5.getString("tip");
                    if (jSONObject5.has("hlink")) {
                        aVar.f23614e = jSONObject5.getString("hlink");
                    }
                    str2 = str4;
                    try {
                        if (jSONObject5.has(str2)) {
                            aVar.f23615f = jSONObject5.getString(str2);
                        }
                        str = str3;
                        try {
                            if (jSONObject5.has(str) && (jSONArray2 = jSONObject5.getJSONArray(str)) != null) {
                                int length2 = jSONArray2.length();
                                aVar.f23616g = new String[length2];
                                for (int i11 = 0; i11 < length2; i11++) {
                                    aVar.f23616g[i11] = jSONArray2.getString(i11);
                                }
                            }
                            this.f23666g.f23593p0.add(aVar);
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        str = str3;
                    }
                } catch (Exception unused3) {
                    str = str3;
                    str2 = str4;
                }
                i10++;
                str4 = str2;
                str3 = str;
            }
            return true;
        } catch (Exception e12) {
            if (!LogUtil.LOGGABLE) {
                return true;
            }
            e12.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22572a(Handler handler, int i10) {
        double latitudeE6;
        double d10;
        double d11;
        double latitudeE7;
        String str;
        String str2;
        String str3;
        C4923b c4923b = this.f23666g;
        if (c4923b == null) {
            LogUtil.m37974e("BusinessActivityManager", "uploadDataForNaving: return --> model = null");
            return;
        }
        this.f23662c = handler;
        this.f23663d = i10;
        if (!c4923b.m22459e() && !TextUtils.isEmpty(C4666b.m21059g())) {
            String strM21059g = C4666b.m21059g();
            Bundle bundle = new Bundle();
            JNITrajectoryControl.sInstance.getPostParamsForBdussUpdated(bundle, strM21059g);
            LogUtil.m37974e("BusinessActivityManager", "reload upload Data. uploadDataForNaving=" + bundle);
            this.f23666g.f23585l0 = bundle;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BusinessActivityManager", "uploadData: isNeedUploadData --> " + m22577b());
            }
            String str4 = "0";
            arrayList.add(new C7336j("hit", m22577b() ? "0" : "1"));
            if (this.f23666g.f23585l0 != null) {
                RoutePlanNode routePlanNodeM22523o = this.f23667h.m22523o();
                RoutePlanNode routePlanNodeM22508g = this.f23667h.m22508g();
                if (routePlanNodeM22523o != null) {
                    double longitudeE6 = ((double) routePlanNodeM22523o.mGeoPoint.getLongitudeE6()) / 100000.0d;
                    latitudeE6 = ((double) routePlanNodeM22523o.mGeoPoint.getLatitudeE6()) / 100000.0d;
                    d10 = longitudeE6;
                } else {
                    latitudeE6 = -1.0d;
                    d10 = -1.0d;
                }
                if (routePlanNodeM22508g != null) {
                    double longitudeE7 = ((double) routePlanNodeM22508g.mGeoPoint.getLongitudeE6()) / 100000.0d;
                    latitudeE7 = ((double) routePlanNodeM22508g.mGeoPoint.getLatitudeE6()) / 100000.0d;
                    d11 = longitudeE7;
                } else {
                    d11 = -1.0d;
                    latitudeE7 = -1.0d;
                }
                String str5 = d10 + SystemInfoUtil.COMMA + latitudeE6;
                String str6 = d11 + SystemInfoUtil.COMMA + latitudeE7;
                arrayList.add(new C7336j("aid", "0"));
                String str7 = "";
                arrayList.add(new C7336j("as", this.f23666g.f23585l0.containsKey("pcDataSign") ? this.f23666g.f23585l0.getString("pcDataSign") : ""));
                arrayList.add(new C7336j("atype", "0"));
                if (C4864a.m22006g().m22014d() != null) {
                    str4 = "" + C4864a.m22006g().m22014d().f23348b;
                }
                arrayList.add(new C7336j("cityid", str4));
                if (this.f23666g.f23585l0.containsKey("ulCreateTime")) {
                    str = "" + this.f23666g.f23585l0.getLong("ulCreateTime");
                } else {
                    str = "";
                }
                arrayList.add(new C7336j("ct", str));
                arrayList.add(new C7336j("cuid", this.f23666g.f23585l0.containsKey(r9) ? this.f23666g.f23585l0.getString("pcCuid") : ""));
                arrayList.add(new C7336j("data_type", "" + EnumC4609m.TEMPORARY.m20689a()));
                arrayList.add(new C7336j("end_position", str6));
                arrayList.add(new C7336j("from", this.f23666g.f23585l0.containsKey("pcFrom") ? this.f23666g.f23585l0.getString("pcFrom") : ""));
                arrayList.add(new C7336j("guid", this.f23666g.f23585l0.containsKey("pcGuid") ? this.f23666g.f23585l0.getString("pcGuid") : ""));
                arrayList.add(new C7336j("navi_act_info", this.f23666g.f23585l0.containsKey("pcNaviActInfo") ? this.f23666g.f23585l0.getString("pcNaviActInfo") : ""));
                if (this.f23666g.f23585l0.containsKey("bIsChangedKey")) {
                    str2 = "" + (this.f23666g.f23585l0.getBoolean("bIsChangedKey") ? 1 : 0);
                } else {
                    str2 = "";
                }
                arrayList.add(new C7336j("pek", str2));
                if (this.f23666g.f23585l0.containsKey("unKeyVesion")) {
                    str3 = "" + this.f23666g.f23585l0.getInt("unKeyVesion");
                } else {
                    str3 = "";
                }
                arrayList.add(new C7336j(C11869f.f67393T, str3));
                arrayList.add(new C7336j("qtv", SpeechSynthesizer.REQUEST_HTTP_DNS_ON));
                arrayList.add(new C7336j(C11869f.f67403aC, TextUtils.isEmpty(this.f23666g.f23604v) ? "" : this.f23666g.f23604v));
                arrayList.add(new C7336j(MapItem.KEY_ITEM_SID, this.f23666g.f23585l0.containsKey("pcSessionID") ? this.f23666g.f23585l0.getString("pcSessionID") : ""));
                arrayList.add(new C7336j("st", "" + this.f23666g.f23566c));
                arrayList.add(new C7336j("start_position", str5));
                arrayList.add(new C7336j("sv", this.f23666g.f23585l0.containsKey("pcSoftVersion") ? this.f23666g.f23585l0.getString("pcSoftVersion") : ""));
                arrayList.add(new C7336j("uid", this.f23666g.f23585l0.containsKey("pcPoiID") ? this.f23666g.f23585l0.getString("pcPoiID") : ""));
                arrayList.add(new C7336j("nav_way", "" + m22561j()));
                arrayList.add(new C7336j("car_type", "" + m22557h().m20684a()));
                arrayList.add(new C7336j("truck_type", "" + C5350b.m25536f().mo25531b().f26152a));
                arrayList.add(new C7336j("truck_ext", "" + C5350b.m25536f().mo25531b().f26168q));
                String strM22556g = m22556g();
                if (strM22556g != null) {
                    arrayList.add(new C7336j("car_brand", strM22556g));
                }
                C7325a.m38526a(arrayList);
                String strM23170a = C5042d.m23170a(arrayList);
                String urlParamsSign = JNITrajectoryControl.sInstance.getUrlParamsSign(strM23170a);
                if (!TextUtils.isEmpty(urlParamsSign)) {
                    str7 = urlParamsSign;
                }
                arrayList.add(new C7336j(HttpConstants.SIGN, str7));
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BusinessActivityManager", "uploadDataForNaving() uploadPs=" + strM23170a + "&sign=" + str7);
                }
            }
            C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("BusinessUpload"), C7329c.m38542a(arrayList), new e(), null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22544a(String str, String str2, String str3, String str4) {
        InterfaceC4733n interfaceC4733nMo21250c0;
        if (this.f23671l) {
            LogUtil.m37974e("BusinessActivityManager", "safety shareSafety  --> isCancelShareSafe: " + this.f23671l);
            return;
        }
        m22560i().f23673n = true;
        InterfaceC4724i interfaceC4724iM37995i = C7255b0.m37995i();
        if (interfaceC4724iM37995i != null) {
            interfaceC4724iM37995i.mo21296f(false);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("OrientationUser", this.f23672m);
        bundle.putString("LinkUrl", str);
        bundle.putString("ImgUrl", str2);
        bundle.putString("Title", str3);
        bundle.putString("Desc", str4);
        C4666b.m21061g(bundle);
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        if (abstractC4714bM21157g != null && abstractC4714bM21157g.mo21251y0() && (interfaceC4733nMo21250c0 = abstractC4714bM21157g.mo21250c0()) != null) {
            interfaceC4733nMo21250c0.mo21350f();
        }
        if (C4678c.m21147p().m21158h() != null) {
            C4678c.m21147p().m21158h().mo21223a(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22571a(Activity activity, int i10, boolean z10) {
        int i11;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BusinessActivityManager", "safety safetyUpload  --> action: " + i10 + "  isShareSuc: " + this.f23673n);
        }
        if (activity == null) {
            LogUtil.m37974e("BusinessActivityManager", "safety safetyUpload context null");
            return;
        }
        if ((i10 == 1 || i10 == 2) && !this.f23673n) {
            return;
        }
        if (!C5044f.m23195c().f24119c.f24301l) {
            TipTool.onCreateToastDialog(activity, "行程分享敬请期待...");
            return;
        }
        if (!C7257c0.m38017d(activity)) {
            if (i10 == 0) {
                TipTool.onCreateToastDialog(activity, "无网或离线导航不能分享");
                return;
            }
            return;
        }
        if (i10 == 0 && !BNRouteGuider.getInstance().isCurDriveRouteOnline()) {
            TipTool.onCreateToastDialog(activity, "无网或离线导航不能分享");
            return;
        }
        this.f23672m = z10;
        if (i10 == 0) {
            this.f23671l = false;
            if (z10) {
                InterfaceC4733n interfaceC4733nM38000n = C7255b0.m38000n();
                if (interfaceC4733nM38000n != null) {
                    interfaceC4733nM38000n.mo21348d();
                }
            } else {
                InterfaceC4705a interfaceC4705aM21158h = C4678c.m21147p().m21158h();
                if (interfaceC4705aM21158h != null) {
                    interfaceC4705aM21158h.mo21222Z();
                }
            }
            i11 = FeatureCodes.BODY_SEG;
        } else {
            i11 = 1701;
            if (i10 != 1 && i10 == 2) {
                i11 = 1702;
            }
        }
        C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPPOST_FUNC, 7, this.f23669j, i11, 10000);
        CmdGeneralHttpPostFunc.m20077a(c4538i, new h(i10));
        C4526b.m20057a().m20064a(c4538i);
    }

    /* JADX INFO: renamed from: a */
    private String m22542a(String str) {
        return C7302z.m38345b(str);
    }
}
