package com.baidu.navisdk.module.init;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.C1014a0;
import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.navcore.carresult.C4236a;
import com.baidu.navisdk.C4649d;
import com.baidu.navisdk.C4813g;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.impl.BNVdrController;
import com.baidu.navisdk.carresult.CarResultPage;
import com.baidu.navisdk.challenge.BNChallengeRecordPageProxy;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.NavMapManager;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.C4580d;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.comapi.tts.C4623e;
import com.baidu.navisdk.comapi.tts.C4624f;
import com.baidu.navisdk.commute.BNCommutePageController;
import com.baidu.navisdk.crash.C4644c;
import com.baidu.navisdk.cruiser.C4645a;
import com.baidu.navisdk.debug.C4653b;
import com.baidu.navisdk.debug.C4658d;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4676b;
import com.baidu.navisdk.framework.interfaces.InterfaceC4693i;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.impl.C4694a;
import com.baidu.navisdk.framework.interfaces.impl.C4695b;
import com.baidu.navisdk.framework.interfaces.impl.C4696c;
import com.baidu.navisdk.framework.interfaces.impl.C4697d;
import com.baidu.navisdk.framework.interfaces.impl.C4698e;
import com.baidu.navisdk.framework.interfaces.impl.C4699f;
import com.baidu.navisdk.framework.interfaces.impl.C4700g;
import com.baidu.navisdk.framework.interfaces.impl.C4701h;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4754b;
import com.baidu.navisdk.im.ChatRoomProxy;
import com.baidu.navisdk.im.util.xml.PrefUtils;
import com.baidu.navisdk.jni.nativeif.JNIOfflineDataControl;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.lightnavi.C4828a;
import com.baidu.navisdk.locationshare.impl.BNLocationShareImpl;
import com.baidu.navisdk.locationshare.network.HttpRequestManager;
import com.baidu.navisdk.model.datastruct.EngineCommonConfig;
import com.baidu.navisdk.module.abtest.mpabtest.C4946c;
import com.baidu.navisdk.module.asr.C4976f;
import com.baidu.navisdk.module.brule.C4994c;
import com.baidu.navisdk.module.cloudconfig.C5033b;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.module.dynamicui.C5067e;
import com.baidu.navisdk.module.longlink.InterfaceC5107a;
import com.baidu.navisdk.module.longlink.JNILonglinkControl;
import com.baidu.navisdk.module.newguide.settings.ViewOnClickListenerC5138d;
import com.baidu.navisdk.module.newguide.settings.shortcut.C5156c;
import com.baidu.navisdk.module.operationactivities.C5199b;
import com.baidu.navisdk.module.page.C5201a;
import com.baidu.navisdk.module.perform.C5205b;
import com.baidu.navisdk.module.routepreference.C5268f;
import com.baidu.navisdk.module.tingphone.control.C5341a;
import com.baidu.navisdk.module.trucknavi.view.support.module.perimeter.views.ViewOnClickListenerC5356a;
import com.baidu.navisdk.module.userclassification.C5366f;
import com.baidu.navisdk.module.voicesquare.C5383a;
import com.baidu.navisdk.motorresult.MotorResultPage;
import com.baidu.navisdk.nearbysearch.C5392b;
import com.baidu.navisdk.neresult.NeResultPage;
import com.baidu.navisdk.offlinedata.BNOfflineDataManager;
import com.baidu.navisdk.offlinedata.ui.BNDownloadUIManager;
import com.baidu.navisdk.onwaysearch.clarify.page.OnwaySearchClarifyPage;
import com.baidu.navisdk.onwaysearch.page.OnwaySearchPage;
import com.baidu.navisdk.p159ui.photoview.C6713a;
import com.baidu.navisdk.p159ui.routeguide.C6722a;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.module.diyspeak.C6960d;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.debug.CmdDebugModeGetURL;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.pronavi.impl.C5681b;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.trace.BNavTraceManager;
import com.baidu.navisdk.truckpro.TruckProPage;
import com.baidu.navisdk.truckresult.TruckResultPage;
import com.baidu.navisdk.ugc.InterfaceC6476e;
import com.baidu.navisdk.ugc.InterfaceC6512f;
import com.baidu.navisdk.ugc.utils.C6618i;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7298x;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.InterfaceC7338l;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.statistic.C7407s;
import com.baidu.navisdk.util.statistic.rookie.C7406a;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.C7428c;
import com.baidu.tts.client.SpeechSynthesizer;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.init.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5099b {

    /* JADX INFO: renamed from: h */
    public static final String f24573h = "b";

    /* JADX INFO: renamed from: i */
    private static C5099b f24574i;

    /* JADX INFO: renamed from: j */
    private static final C4678c.a f24575j = new i();

    /* JADX INFO: renamed from: a */
    private C5100c f24576a = null;

    /* JADX INFO: renamed from: b */
    private boolean f24577b = false;

    /* JADX INFO: renamed from: c */
    private volatile boolean f24578c = false;

    /* JADX INFO: renamed from: d */
    private volatile boolean f24579d = false;

    /* JADX INFO: renamed from: e */
    private final Object f24580e = new Object();

    /* JADX INFO: renamed from: f */
    private final List<InterfaceC4676b> f24581f = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: g */
    private final C1014a0<Integer> f24582g = new C1014a0<>(0);

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$a */
    public class a implements InterfaceC5107a {
        public a(C5099b c5099b) {
        }

        @Override // com.baidu.navisdk.module.longlink.InterfaceC5107a
        /* JADX INFO: renamed from: a */
        public void mo23445a(String str, int i10, boolean z10, String str2) {
            EnumC7268i enumC7268i = EnumC7268i.INIT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("lyrebird", "longlink onSuccess moduleName: " + str + ",content:" + str2 + ", msgID:" + i10 + ", isPush:" + z10);
            }
            if (TextUtils.isEmpty(str) || !str.equals("lyrebird")) {
                return;
            }
            C7411b.m39083r().m39087a("3.12.a.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                C4666b.m21071i(new JSONObject(str2).getJSONObject("yellow_banner").toString());
            } catch (Exception e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.INIT;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38108a("", e10);
                    enumC7268i2.m38122e("lyrebird", "long link parse error");
                }
            }
            AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
            if (abstractC4714bM21157g == null || !abstractC4714bM21157g.mo21251y0()) {
                return;
            }
            C6823s.m34780f0().m34854a("您录制的语音包可以下载使用了", true);
        }

        @Override // com.baidu.navisdk.module.longlink.InterfaceC5107a
        /* JADX INFO: renamed from: b */
        public void mo23446b(String str, int i10, boolean z10, String str2) {
            EnumC7268i enumC7268i = EnumC7268i.INIT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("lyrebird", "longlink onFail moduleName: " + str + ",content:" + str2 + ", msgID:" + i10 + ", isPush:" + z10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f24583a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5100c f24584b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, Context context, C5100c c5100c) {
            super(str, str2);
            this.f24583a = context;
            this.f24584b = c5100c;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (Looper.myLooper() == null) {
                Looper.prepare();
            }
            try {
                C5099b.this.m23428b(this.f24583a, this.f24584b);
                return null;
            } catch (Throwable th2) {
                LogUtil.out(C5099b.f24573h, th2.toString());
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$c */
    public class c extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f24586a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, Context context) {
            super(str, str2);
            this.f24586a = context;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5099b.this.m23430c(this.f24586a);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$d */
    public class d implements BNDownloadUIManager.OnNewVersionListener {
        public d(C5099b c5099b) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$e */
    public class e extends AbstractC7421f<String, String> {
        public e(C5099b c5099b, String str, String str2) {
            super(str, str2);
        }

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
        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            EnumC7268i enumC7268i = EnumC7268i.INIT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "initAfterEngineInited()  updateUserInfo, bduss=" + C4666b.m21059g() + ", uid=" + C4666b.m20973K() + ", islogin=" + (C4666b.m21082m0() ? 1 : 0));
            }
            try {
                JNITrajectoryControl.sInstance.updateUserInfo(C4666b.m21059g(), C4666b.m20973K(), C4666b.m21082m0() ? 1 : 0);
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$f */
    public class f extends AbstractC7421f<String, String> {
        public f(C5099b c5099b, String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5042d c5042d = new C5042d();
            c5042d.m23187a(new C5033b());
            c5042d.m23185a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$h */
    public class h extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f24588a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, String str2, Context context) {
            super(str, str2);
            this.f24588a = context;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            try {
                if (C7257c0.m38017d(this.f24588a) && JNIOfflineDataControl.getInstance().checkNewVer(new Bundle(), new int[35])) {
                    return null;
                }
                C5099b.this.m23427b(this.f24588a);
            } catch (Throwable th2) {
                EnumC7268i enumC7268i = EnumC7268i.INIT;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38108a("", th2);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$i */
    public class i implements C4678c.a {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:107:0x0190  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.baidu.navisdk.framework.interfaces.C4678c.a
        /* JADX INFO: renamed from: a */
        public InterfaceC4693i mo21166a(String str) {
            byte b10;
            switch (str.hashCode()) {
                case -2141095305:
                    if (!str.equals("RoutePreferSetting")) {
                        b10 = -1;
                    } else {
                        b10 = 11;
                    }
                    break;
                case -1955300159:
                    if (!str.equals("truck_pro_page")) {
                        b10 = -1;
                    } else {
                        b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                    }
                    break;
                case -1777719372:
                    if (!str.equals("custom_navi")) {
                        b10 = -1;
                    } else {
                        b10 = 25;
                    }
                    break;
                case -1763919704:
                    if (!str.equals("FutureTrip")) {
                        b10 = -1;
                    } else {
                        b10 = 9;
                    }
                    break;
                case -1713563679:
                    if (!str.equals("challenge_record_page")) {
                        b10 = -1;
                    } else {
                        b10 = 12;
                    }
                    break;
                case -1686472601:
                    if (!str.equals("RoutePlanInterface")) {
                        b10 = -1;
                    } else {
                        b10 = 18;
                    }
                    break;
                case -1676226247:
                    if (!str.equals("lyrebird")) {
                        b10 = -1;
                    } else {
                        b10 = 17;
                    }
                    break;
                case -1630430653:
                    if (!str.equals("LightRouteGuideScene")) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case -1514985092:
                    if (!str.equals("voice_page")) {
                        b10 = -1;
                    } else {
                        b10 = 19;
                    }
                    break;
                case -1413500694:
                    if (!str.equals("OnwaySearchClarify")) {
                        b10 = -1;
                    } else {
                        b10 = CommandCode.COMMAND_RET_SYNCH_STATE;
                    }
                    break;
                case -1100387161:
                    if (!str.equals("motor_result_page")) {
                        b10 = -1;
                    } else {
                        b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                    }
                    break;
                case -783691628:
                    if (!str.equals("commute_page")) {
                        b10 = -1;
                    } else {
                        b10 = 13;
                    }
                    break;
                case -710614639:
                    if (!str.equals("truck_result_page")) {
                        b10 = -1;
                    } else {
                        b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                    }
                    break;
                case -659357359:
                    if (!str.equals("truck_perimeter_page")) {
                        b10 = -1;
                    } else {
                        b10 = 15;
                    }
                    break;
                case -507712388:
                    if (!str.equals("photo_page")) {
                        b10 = -1;
                    } else {
                        b10 = 16;
                    }
                    break;
                case -505057559:
                    if (!str.equals("ne_result_page")) {
                        b10 = -1;
                    } else {
                        b10 = 26;
                    }
                    break;
                case -504308539:
                    if (!str.equals("open_sdk")) {
                        b10 = -1;
                    } else {
                        b10 = BTConstants.NOTIFY_TYPE_XMLY;
                    }
                    break;
                case -327700242:
                    if (!str.equals("asr_manager")) {
                        b10 = -1;
                    } else {
                        b10 = 5;
                    }
                    break;
                case -129775493:
                    if (!str.equals("route_result_page")) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                case 65428978:
                    if (!str.equals("guide_page")) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case 70966867:
                    if (!str.equals("nav_2_voice_square")) {
                        b10 = -1;
                    } else {
                        b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                    }
                    break;
                case 76256182:
                    if (!str.equals("sdk_route_result_page")) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                case 138802901:
                    if (!str.equals("location_share")) {
                        b10 = -1;
                    } else {
                        b10 = 7;
                    }
                    break;
                case 479024937:
                    if (!str.equals("nav_trace")) {
                        b10 = -1;
                    } else {
                        b10 = BTConstants.NOTIFY_TYPE_OTHER;
                    }
                    break;
                case 494840766:
                    if (!str.equals("DiySpeak")) {
                        b10 = -1;
                    } else {
                        b10 = 8;
                    }
                    break;
                case 696552434:
                    if (!str.equals("route_nearby_search")) {
                        b10 = -1;
                    } else {
                        b10 = 4;
                    }
                    break;
                case 961480198:
                    if (!str.equals("shortcut_fun")) {
                        b10 = -1;
                    } else {
                        b10 = BTConstants.NOTIFY_TYPE_MEITUAN;
                    }
                    break;
                case 1043568189:
                    if (!str.equals("cruiser")) {
                        b10 = -1;
                    } else {
                        b10 = 20;
                    }
                    break;
                case 1780219670:
                    if (!str.equals("on_way_search_page")) {
                        b10 = -1;
                    } else {
                        b10 = CommandCode.COMMAND_SET_REAL_SYNCH;
                    }
                    break;
                case 1896160953:
                    if (!str.equals("nav_result")) {
                        b10 = -1;
                    } else {
                        b10 = 21;
                    }
                    break;
                case 1924450387:
                    if (!str.equals("ABTest")) {
                        b10 = -1;
                    } else {
                        b10 = 10;
                    }
                    break;
                case 1948386815:
                    if (!str.equals("sdk_vdr")) {
                        b10 = -1;
                    } else {
                        b10 = 22;
                    }
                    break;
                case 1985941072:
                    if (!str.equals("setting")) {
                        b10 = -1;
                    } else {
                        b10 = 14;
                    }
                    break;
                case 2024019467:
                    if (!str.equals("Common")) {
                        b10 = -1;
                    } else {
                        b10 = 6;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    return new C6722a();
                case 1:
                    return new C4828a();
                case 2:
                    if (C4820j.m21710e()) {
                        return new CarResultPage();
                    }
                    return null;
                case 3:
                    return new C4236a();
                case 4:
                    return new C5392b();
                case 5:
                    return new C4698e();
                case 6:
                    return new C4695b();
                case 7:
                    if (C4820j.m21710e()) {
                        return new BNLocationShareImpl();
                    }
                    return null;
                case 8:
                    return new C6960d();
                case 9:
                    return new C4697d();
                case 10:
                    return new C4694a();
                case 11:
                    return new C5268f();
                case 12:
                    return new BNChallengeRecordPageProxy();
                case 13:
                    if (C4820j.m21710e()) {
                        return new BNCommutePageController();
                    }
                    return null;
                case 14:
                    return new C4696c();
                case 15:
                    return new ViewOnClickListenerC5356a();
                case 16:
                    return new C6713a();
                case 17:
                case 19:
                default:
                    return null;
                case 18:
                    return new C4580d();
                case 20:
                    return new C4645a();
                case 21:
                    return new C4699f();
                case 22:
                    if (C4820j.m21710e()) {
                        return null;
                    }
                    return new BNVdrController();
                case 23:
                    return C4820j.m21710e() ? new C5681b() : new C4649d();
                case 24:
                    return new C5156c();
                case 25:
                    return new ViewOnClickListenerC5138d();
                case 26:
                    return new NeResultPage();
                case 27:
                    return new TruckResultPage();
                case 28:
                    return new MotorResultPage();
                case 29:
                    return new TruckProPage();
                case 30:
                    return new C5383a();
                case 31:
                    return new BNavTraceManager();
                case 32:
                    return new OnwaySearchPage();
                case 33:
                    return new OnwaySearchClarifyPage();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$j */
    public class j implements InterfaceC5107a {

        /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$j$a */
        public class a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f24590a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(j jVar, String str, String str2, int i10) {
                super(str, str2);
                this.f24590a = i10;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                EnumC7268i enumC7268i = EnumC7268i.INIT;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractCallableC7422g.TAG, "收到云端配置push，重新请求配置信息");
                }
                C5042d c5042d = new C5042d();
                c5042d.m23187a(new C5033b());
                c5042d.m23186a(this.f24590a);
                return null;
            }
        }

        public j(C5099b c5099b) {
        }

        @Override // com.baidu.navisdk.module.longlink.InterfaceC5107a
        /* JADX INFO: renamed from: a */
        public void mo23445a(String str, int i10, boolean z10, String str2) {
            EnumC7268i enumC7268i = EnumC7268i.INIT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5099b.f24573h, "onSuccess moduleName: " + str + ",content:" + str2 + ", msgID:" + i10 + ", isPush:" + z10);
            }
            if (TextUtils.isEmpty(str) || !str.equals("ABTest")) {
                return;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5099b.f24573h, "onSuccess->");
            }
            int i11 = 1003;
            if (!C7283p0.m38228d(str2)) {
                try {
                    int i12 = Integer.parseInt(new JSONObject(str2).getString("request_type"));
                    if (i12 == 1) {
                        i11 = 1001;
                    } else if (i12 == 2) {
                        i11 = 1002;
                    }
                } catch (JSONException e10) {
                    EnumC7268i enumC7268i2 = EnumC7268i.INIT;
                    if (enumC7268i2.m38117c()) {
                        enumC7268i2.m38108a("", e10);
                    }
                }
            }
            C7418c.m39119a().mo39125b(new a(this, C5099b.f24573h + "_PUSH", null, i11), new C7420e(200, 0), 0L);
        }

        @Override // com.baidu.navisdk.module.longlink.InterfaceC5107a
        /* JADX INFO: renamed from: b */
        public void mo23446b(String str, int i10, boolean z10, String str2) {
            EnumC7268i enumC7268i = EnumC7268i.INIT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C5099b.f24573h, "onSuccess moduleName: " + str + ",content:" + str2 + ", msgID:" + i10 + ", isPush:" + z10);
            }
        }
    }

    private C5099b() {
    }

    /* JADX INFO: renamed from: a */
    private void m23423a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.INIT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f24573h, "handleEngineInitFailed()");
        }
        C7411b.m39083r().m39087a("7.2", "1", null, null);
        this.f24578c = false;
        this.f24579d = false;
        this.f24582g.postValue(2);
        C6433a.m31364m().m31371b(false);
        InterfaceC4676b interfaceC4676b = this.f24576a.f24595e;
        if (interfaceC4676b != null) {
            interfaceC4676b.initFailed(i10);
        }
        if (this.f24581f.size() > 0) {
            synchronized (this.f24581f) {
                try {
                    for (int size = this.f24581f.size() - 1; size >= 0; size--) {
                        EnumC7268i enumC7268i2 = EnumC7268i.INIT;
                        if (enumC7268i2.m38120d()) {
                            enumC7268i2.m38122e(f24573h, "handleEngineInitFailed() dispatch to listen" + size);
                        }
                        this.f24581f.get(size).initFailed(i10);
                        this.f24581f.remove(size);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C4751a.m21395a().m21408c(new C4754b(false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23428b(Context context, C5100c c5100c) {
        EnumC7268i enumC7268i = EnumC7268i.INIT;
        String str = f24573h;
        enumC7268i.m38105a(str, "initInThread onStart");
        InterfaceC4676b interfaceC4676b = c5100c.f24595e;
        if (interfaceC4676b != null) {
            interfaceC4676b.initStart();
        }
        synchronized (this.f24580e) {
            try {
                if (this.f24579d) {
                    InterfaceC4676b interfaceC4676b2 = c5100c.f24595e;
                    if (interfaceC4676b2 != null) {
                        interfaceC4676b2.initSuccess(false);
                    }
                    enumC7268i.m38105a(str, "initBaseEngine() return 2 inited");
                    return;
                }
                if (this.f24578c) {
                    if (c5100c.f24595e != null) {
                        if (enumC7268i.m38123e()) {
                            enumC7268i.m38128g(str, "initBaseEngine() return 3 , listen is added to list.");
                        }
                        this.f24581f.add(c5100c.f24595e);
                    }
                    enumC7268i.m38105a(str, "initBaseEngine() return 3 is initing.");
                    return;
                }
                this.f24578c = true;
                this.f24579d = false;
                this.f24582g.postValue(0);
                this.f24576a = c5100c;
                C4666b.a aVar = c5100c.f24599i;
                if (aVar != null) {
                    C4666b.m21007a(aVar);
                }
                if (this.f24576a.m23449c() != null) {
                    C4666b.m21009a(this.f24576a.m23449c());
                }
                C5201a.m24611b().m24613a(this.f24576a.f24600j);
                if (C4820j.m21710e()) {
                    m23444f();
                    if (!m23443e()) {
                        this.f24578c = false;
                        this.f24579d = false;
                        this.f24582g.postValue(2);
                        InterfaceC4676b interfaceC4676b3 = this.f24576a.f24595e;
                        if (interfaceC4676b3 != null) {
                            interfaceC4676b3.initFailed(3);
                        }
                        enumC7268i.m38105a(str, "onCreateView failed for so");
                        return;
                    }
                }
                C7411b.m39083r().m39091d(ScreenUtil.isTablet(context.getResources().getConfiguration()) ? 1 : 0);
                C7407s.m39037s().m39040p();
                C7407s.m39037s().m39042r();
                C4665a.m20958c().m20960a(context.getApplicationContext());
                TipTool.setContext(context.getApplicationContext());
                C4644c.f22156c.m20819a().m20816a(context.getApplicationContext(), C7411b.m39083r());
                m23441c();
                C7261e0.m38044a(context, C7285q0.m38240j().m38241a(), false, C4820j.m21704a());
                C7261e0.m38047a(this.f24576a.f24593c);
                VDeviceAPI.init(context, C7285q0.m38240j().m38247c(), C7285q0.m38240j().m38245b());
                ScreenUtil.getInstance().init(context);
                BNSettingManager.init(context);
                LogUtil.setLoggable(BNSettingManager.isShowJavaLog());
                EnumC7268i.m38103b(BNSettingManager.isShowJavaLog());
                C7328b.m38538a(this.f24576a.f24598h);
                C4624f.m20754a().m20755a(this.f24576a.m23448b());
                C4814h.m21692b(context);
                C4814h.m21687a(context);
                C7326b.m38528d().m38535b();
                if (this.f24576a.f24606p != null) {
                    C4658d.m20926g().m20930a(this.f24576a.f24606p);
                }
                C6433a.m31364m().m31375f();
                C6433a.m31364m().m31380k();
                if (m23436h()) {
                    m23431d(context);
                } else {
                    m23423a(7);
                }
                if (BNSettingManager.isLeakEnabled()) {
                    C7298x.m38320a();
                }
                if (BNSettingManager.isLocationShareOnline() && C4820j.m21710e()) {
                    HttpRequestManager.getInstance().performMapEntryRequest((String) null, (InterfaceC7338l) null);
                    BNSettingManager.setLocationShareOnline(false);
                }
                C5199b.m24589a();
                if (C4820j.m21710e()) {
                    C5067e.m23329b().m23333a();
                    C4994c.m22854a();
                    ChatRoomProxy.bindService();
                    PrefUtils.setPrefInt(context, "passportindex", 1);
                }
                m23424a(context);
                if (C4820j.m21710e()) {
                    boolean zM20751a = C4623e.f22099f.m20753a().m20751a();
                    BNRouteGuider.getInstance().setJMode(false, zM20751a, BNSettingManager.getJStyle(), BNSettingManager.getJCall());
                    C7411b.m39083r().m39087a("31.0.16.1614", "0", zM20751a ? "1" : "0", BNSettingManager.getJCall());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m23430c(Context context) {
        try {
            CmdDebugModeGetURL.initDebugUrl();
        } catch (Throwable unused) {
        }
        try {
            C5366f.m25719a().m25738a(context);
        } catch (Throwable unused2) {
        }
        C4946c.f23714a.m22652a(context);
        try {
            BNOfflineDataManager.getInstance().initDownloadAndUpdateUIIfNeed(true);
            BNOfflineDataManager.getInstance();
            BNDownloadUIManager.checkNewVersion(context, false, new d(this));
            C4666b.m21033c(this.f24576a.f24605o);
        } catch (Throwable unused3) {
        }
        try {
            C7369k.m38753r().m38765b(context);
        } catch (Throwable unused4) {
        }
        m23437i();
        try {
            C7411b.m39083r();
            C4591b.m20535f().m20552d();
        } catch (Throwable unused5) {
        }
        C7418c.m39119a().mo39125b(new e(this, "CarNavi-UpdateUserInfo", null), new C7420e(200, 0), 10000L);
        C7418c.m39119a().mo39125b(new f(this, "CarNavi-CloudConfig", null), new C7420e(200, 0), 1000L);
        C7418c.m39119a().mo39125b(new g(this, "CarNavi-TingPhone", null), new C7420e(200, 0), 12000L);
        m23427b(context);
        C4976f.m22781b();
    }

    /* JADX INFO: renamed from: d */
    private void m23431d(Context context) {
        EnumC7268i.INIT.m38105a(f24573h, "handleEngineInitSuccess");
        this.f24578c = false;
        this.f24579d = true;
        this.f24582g.postValue(1);
        try {
            C4814h.m21693b(true);
        } catch (Throwable unused) {
        }
        m23432e(context);
        C5205b.m24640d().m24643a("navi_init");
        C6433a.m31364m().m31371b(true);
        EnumC7268i enumC7268i = EnumC7268i.INIT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f24573h, "handleEngineInitSuccess --> initListener = " + this.f24576a.f24595e);
        }
        InterfaceC4676b interfaceC4676b = this.f24576a.f24595e;
        if (interfaceC4676b != null) {
            interfaceC4676b.initSuccess(true);
        }
        int size = this.f24581f.size();
        if (enumC7268i.m38120d()) {
            String str = f24573h;
            enumC7268i.m38122e(str, "handleEngineInitSuccess --> listenerSize = " + size);
            synchronized (this.f24581f) {
                enumC7268i.m38106a(str, "handleEngineInitSuccess", "mInitListeners", this.f24581f);
            }
        }
        if (size > 0) {
            synchronized (this.f24581f) {
                try {
                    for (int size2 = this.f24581f.size() - 1; size2 >= 0; size2--) {
                        EnumC7268i enumC7268i2 = EnumC7268i.INIT;
                        if (enumC7268i2.m38123e()) {
                            enumC7268i2.m38127g("handleEngineInitSuccess() dispatch to listen" + size2);
                        }
                        this.f24581f.get(size2).initSuccess(false);
                        this.f24581f.remove(size2);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C4751a.m21395a().m21408c(new C4754b(true));
        C7418c.m39119a().mo39126c(new c("CarNavi-Init-Delay", null, context), new C7420e(2, 1));
    }

    /* JADX INFO: renamed from: e */
    private void m23432e(Context context) {
        InterfaceC4704l interfaceC4704lM21161k;
        m23440b();
        BNRoutePlaner.getInstance().m20343a(context);
        BNRoutePlaner.getInstance().m20479a(new C4700g());
        C6618i c6618i = C6618i.f31303a;
        c6618i.m33276a((InterfaceC6476e) new C4701h());
        c6618i.m33277a((InterfaceC6512f) new C4701h());
        m23435g(context);
        NavMapManager.getInstance().init();
        try {
            C4678c.m21147p().m21148a().mo21130I();
        } catch (Throwable unused) {
        }
        C7407s.m39037s().m39038n();
        try {
            if (C4820j.m21710e() || !BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().isDuplicate() || (interfaceC4704lM21161k = C4678c.m21147p().m21161k()) == null) {
                return;
            }
            BNMapController.getInstance().enterCarPlayMode(interfaceC4704lM21161k.mo19957N());
        } catch (Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.INIT;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(f24573h, th2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m23433f(Context context) {
        C7406a.m39033d().m39035a();
        if (BNSettingManager.isNoviceMode()) {
            C7411b.m39083r().m39089b("13.1.0");
        }
        if (!C7269i0.m38129a(context).m38136a("first_init_time_stamp")) {
            C7269i0.m38129a(context).m38142b("first_init_time_stamp", System.currentTimeMillis());
            return;
        }
        long jM38132a = C7269i0.m38129a(context).m38132a("first_init_time_stamp", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = !C7261e0.m38059g(context) ? 1 : 0;
        if (jCurrentTimeMillis - jM38132a >= 604800000) {
            if (C7269i0.m38129a(context).m38136a(SettingParams.Key.HAS_TURN_ON_ROOKIE_MODE)) {
                C7411b.m39083r().m39086a("13.3.0", Integer.toString(1), Integer.toString(i10));
            } else {
                C7411b.m39083r().m39086a("13.3.0", Integer.toString(0), Integer.toString(i10));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m23435g(Context context) {
        String str;
        String str2;
        try {
            str = "&mb=" + URLEncoder.encode(VDeviceAPI.getPhoneType(), "UTF-8");
            try {
                str = (str + "&sv=" + URLEncoder.encode(VDeviceAPI.getAppPackageVersion(), "UTF-8")) + "&pcn=" + URLEncoder.encode(VDeviceAPI.getAppPackageName(), "UTF-8");
                str2 = str + "&kv=" + URLEncoder.encode(VDeviceAPI.getSDKVersion(), "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e = e10;
                EnumC7268i enumC7268i = EnumC7268i.INIT;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38108a("", e);
                }
                str2 = str;
            }
        } catch (UnsupportedEncodingException e11) {
            e = e11;
            str = "";
        }
        String str3 = ((str2.concat("&os=android") + "&net=" + C7257c0.m38016c(context)) + "&channel=" + C7261e0.f34697g) + "&vn=" + Build.VERSION.SDK_INT;
        BNRoutePlaner.getInstance().m20354b(str3);
        EnumC7268i enumC7268i2 = EnumC7268i.INIT;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(f24573h, "setRoutePlanStatistcsUrl() url=".concat(str3));
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m23436h() {
        try {
            return C4813g.m21677a().m21680a(m23438a(), null);
        } catch (Throwable th2) {
            C6433a c6433aM31364m = C6433a.m31364m();
            EnumC7268i enumC7268i = EnumC7268i.INIT;
            c6433aM31364m.m31367a(enumC7268i, "initEngine err:" + th2.getLocalizedMessage());
            if (!enumC7268i.m38117c()) {
                return false;
            }
            enumC7268i.m38108a("", th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m23437i() {
        JNILonglinkControl.getInstance().registerLongLink(new JNILonglinkControl.C5106c(4, "ABTest"), new j(this));
        JNILonglinkControl.getInstance().registerLongLink(new JNILonglinkControl.C5106c(6, "lyrebird"), new a(this));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.init.b$g */
    public class g extends AbstractC7421f<String, String> {
        public g(C5099b c5099b, String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5341a.m25482d();
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m23444f() {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                if (C4666b.m21063g("gnustl_shared") && C4666b.m21063g("app_BaiduVIlib") && C4666b.m21063g("app_BaiduNaviApplib")) {
                    this.f24577b = true;
                    break;
                }
                this.f24577b = false;
            } catch (Throwable th2) {
                this.f24577b = false;
                EnumC7268i.INIT.m38122e(f24573h, "loadNaviSO exception : " + th2.getCause());
                th2.printStackTrace();
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.INIT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f24573h, "static load so. sIsNaviSoLoadSuccess=" + this.f24577b);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m23443e() {
        return this.f24577b;
    }

    /* JADX INFO: renamed from: c */
    public void m23441c() {
        C4678c.m21147p().m21151a(f24575j);
    }

    /* JADX INFO: renamed from: a */
    public boolean m23439a(Context context, C5100c c5100c) {
        C4653b.m20853a(context);
        EnumC7268i enumC7268i = EnumC7268i.INIT;
        String str = f24573h;
        enumC7268i.m38105a(str, "BNInitManager init");
        if (context != null && c5100c.m23447a()) {
            C5205b.m24640d().m24643a("app_start_time");
            C5205b.m24640d().m24648b("navi_init");
            C4820j.m21705a(1);
            TipTool.setIsForBaiduMap(false);
            C7428c.m39139a(c5100c.f24596f);
            C7418c.m39120a(c5100c.f24597g);
            C7285q0.m38240j().m38243a(context, c5100c.f24591a, c5100c.f24592b);
            if (!C4820j.m21710e()) {
                try {
                    BNOuterMapViewManager.getInstance().preInitMapView();
                } catch (Throwable th2) {
                    LogUtil.out(f24573h, th2.getMessage());
                    Context contextM20959a = C4665a.m20958c().m20959a();
                    InterfaceC4676b interfaceC4676b = c5100c.f24595e;
                    if (contextM20959a == null) {
                        interfaceC4676b.initFailed(6);
                    } else {
                        interfaceC4676b.initFailed(2);
                    }
                    return false;
                }
            }
            C7418c.m39119a().mo39126c(new b("CarNavi-Init", null, context, c5100c), new C7420e(2, 1));
            return true;
        }
        enumC7268i.m38105a(str, "params are invalid.");
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m23424a(Context context) {
        m23433f(context);
    }

    /* JADX INFO: renamed from: a */
    public EngineCommonConfig m23438a() {
        EngineCommonConfig engineCommonConfig = new EngineCommonConfig();
        engineCommonConfig.mSearchNetMode = BNSettingManager.getPrefSearchMode();
        engineCommonConfig.mGuidanceNetMode = 0;
        engineCommonConfig.mMapEngineNetMode = 0;
        engineCommonConfig.mOtherEngineNetMode = 0;
        engineCommonConfig.mStrProductName = VDeviceAPI.APP_PRODUCT_KIND;
        engineCommonConfig.mRootPath = C7285q0.m38240j().m38249e();
        engineCommonConfig.mStrMapPath = C7285q0.m38240j().m38249e() + File.separator + C7285q0.m38240j().m38248d();
        engineCommonConfig.mStrAppFolderName = C7285q0.m38240j().m38248d();
        engineCommonConfig.mStrPath = C7285q0.m38240j().m38247c();
        engineCommonConfig.mTTSEngineVersion = String.valueOf(C4666b.m20971I());
        try {
            engineCommonConfig.mMengMengDaTTSPath = this.f24576a.f24604n;
        } catch (Throwable unused) {
        }
        return engineCommonConfig;
    }

    /* JADX INFO: renamed from: g */
    public static C5099b m23434g() {
        if (f24574i == null) {
            synchronized (C5099b.class) {
                f24574i = new C5099b();
            }
        }
        return f24574i;
    }

    /* JADX INFO: renamed from: d */
    public boolean m23442d() {
        return this.f24579d;
    }

    /* JADX INFO: renamed from: b */
    public void m23440b() {
        C4814h.f22754c = this.f24576a.f24603m;
        C4814h.m21697e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23427b(Context context) {
        C7418c.m39119a().mo39125b(new h("CarNavi-checkXiJiang", null, context), new C7420e(200, 0), 43200000L);
    }
}
