package com.baidu.navisdk.comapi.routeplan;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4588e;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.C4667c;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.C4914t;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.vehiclemanager.C5368a;
import com.baidu.navisdk.p159ui.widget.BNBaseDialog;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7273k0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7300y;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.center.AbstractC7327a;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.listener.NetworkListener;
import com.baidu.navisdk.util.statistic.C7403p;
import com.baidu.navisdk.util.statistic.C7405r;
import com.baidu.navisdk.util.statistic.C7408t;
import com.baidu.navisdk.util.statistic.C7409u;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7429d;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class BNRoutePlaner extends AbstractC4588e {

    /* JADX INFO: renamed from: B */
    private static volatile BNRoutePlaner f21828B = null;

    /* JADX INFO: renamed from: C */
    private static boolean f21829C = false;

    /* JADX INFO: renamed from: D */
    public static RoutePlanNode f21830D = null;

    /* JADX INFO: renamed from: E */
    public static int f21831E = 0;

    /* JADX INFO: renamed from: F */
    public static boolean f21832F = false;

    /* JADX INFO: renamed from: G */
    private static InterfaceC4576g f21833G;

    /* JADX INFO: renamed from: H */
    private static InterfaceC4576g f21834H;

    /* JADX INFO: renamed from: A */
    private InterfaceC4575f f21835A;

    /* JADX INFO: renamed from: v */
    public int f21837v;

    /* JADX INFO: renamed from: x */
    private final AbstractHandlerC7429d f21839x;

    /* JADX INFO: renamed from: y */
    private Handler f21840y;

    /* JADX INFO: renamed from: z */
    private final HandlerC7426a f21841z;

    /* JADX INFO: renamed from: u */
    private int f21836u = 1;

    /* JADX INFO: renamed from: w */
    public RoutePlanNode f21838w = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.BNRoutePlaner$a */
    public class HandlerC4570a extends AbstractHandlerC7429d {
        public HandlerC4570a() {
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4099);
            observe(4400);
            observe(4170);
            observe(4173);
            observe(4403);
            observe(ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE);
            observe(4175);
            observe(4209);
            observe(4115);
            observe(4418);
            observe(4449);
            observe(4525);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7429d
        public void onMessage(Message message) {
            C4587d c4587dM20493c;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RoutePlan", "baidu_navi_route_plan_handler: msg.what = " + message.what + ", msg.arg1 = " + message.arg1 + ", msg.arg2 = " + message.arg2 + ", msg.obj = " + message.obj);
            }
            switch (message.what) {
                case 4099:
                    C7409u.m39052u().m39056a(Long.valueOf(System.currentTimeMillis()));
                    BNRoutePlaner.this.m20314a(message);
                    break;
                case 4115:
                    BNRoutePlaner.this.m20486a((C4587d) null, 145, message.arg1);
                    if (LogUtil.LOGGABLE && 3 == message.arg1) {
                        SDKDebugFileUtil.get(SDKDebugFileUtil.RoutePlan_FILENAME).add(" msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2 + " msg.what=" + message.what);
                        break;
                    }
                    break;
                case 4170:
                    if (BNRoutePlaner.this.f21840y != null) {
                        Message messageObtainMessage = BNRoutePlaner.this.f21840y.obtainMessage();
                        messageObtainMessage.what = 4170;
                        BNRoutePlaner.this.f21840y.dispatchMessage(messageObtainMessage);
                    }
                    if (BNRoutePlaner.f21834H != null) {
                        BNRoutePlaner.f21834H.m20381a(4170, 0, 0, null);
                        InterfaceC4576g unused = BNRoutePlaner.f21834H = null;
                    }
                    C4582f.m20417c(null, 18);
                    BNRoutePlaner.this.m20486a((C4587d) null, 18, message.arg1);
                    BNRoutePlaner.this.m20342a(1, 2, (Object) null);
                    LogUtil.m37974e("RoutePlan", "MSG_NAVI_Success_BuildGuideRoute msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2);
                    if (BNRoutePlaner.this.m20496e() == 2 || BNRoutePlaner.this.m20496e() == 0) {
                        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410371", "410371");
                        if ((BNRoutePlaner.this.m20487b() & 64) > 0) {
                            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410372", "410372");
                        }
                    }
                    if (LogUtil.LOGGABLE) {
                        SDKDebugFileUtil.get(SDKDebugFileUtil.RoutePlan_FILENAME).add(" msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2 + " msg.what=" + message.what);
                    }
                    break;
                case 4173:
                    BNRoutePlaner.this.m20486a((C4587d) null, 19, message.arg1);
                    if (BNRoutePlaner.this.f21840y != null) {
                        Message messageObtainMessage2 = BNRoutePlaner.this.f21840y.obtainMessage();
                        messageObtainMessage2.what = 4173;
                        BNRoutePlaner.this.f21840y.dispatchMessage(messageObtainMessage2);
                    }
                    if (BNRoutePlaner.f21834H != null) {
                        BNRoutePlaner.f21834H.m20381a(4173, 0, 0, null);
                        InterfaceC4576g unused2 = BNRoutePlaner.f21834H = null;
                    }
                    BNRoutePlaner.this.m20342a(1, 3, (Object) null);
                    LogUtil.m37974e("RoutePlan", "MSG_NAVI_Fail_BuildGuideRoute msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2);
                    try {
                        C7409u.m39052u().m39064g(501);
                    } catch (ConcurrentModificationException e10) {
                        if (LogUtil.LOGGABLE) {
                            e10.printStackTrace();
                        }
                    }
                    if (LogUtil.LOGGABLE) {
                        SDKDebugFileUtil.get(SDKDebugFileUtil.RoutePlan_FILENAME).add(" msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2 + " msg.what=" + message.what);
                    }
                    break;
                case 4175:
                    EnumC7268i.ROUTE_PLAN.m38104a("CancelRoute MSG_NAVI_KeyWordResult arg1 :" + message.arg1 + " arg2 :" + message.arg2);
                    C6433a.m31364m().m31372c();
                    C7409u.m39052u().mo20615l();
                    ArrayList<Bundle> arrayList = new ArrayList<>();
                    Bundle bundle = new Bundle();
                    BNRoutePlaner.this.m20338a(arrayList, bundle);
                    int i10 = bundle.containsKey("unRoutePlanID") ? bundle.getInt("unRoutePlanID") : -1;
                    C4587d c4587dM20493c2 = (i10 < 0 || !BNRoutePlaner.this.f21915l.containsKey(Integer.valueOf(i10))) ? null : BNRoutePlaner.this.m20493c(i10);
                    int i11 = message.arg1;
                    if (i11 == 0 || i11 == 2) {
                        C5368a.m25764a(bundle, ((AbstractC4588e) BNRoutePlaner.this).f21917n);
                        ((AbstractC4588e) BNRoutePlaner.this).f21908e.m38194c();
                        C7403p.m39021n().m39022a((int) ((AbstractC4588e) BNRoutePlaner.this).f21908e.m38192a());
                        if (BNRoutePlaner.this.m20492c() == 3 || BNRoutePlaner.this.m20492c() == 1) {
                            C7403p.m39021n().m39023b("1");
                        } else {
                            C7403p.m39021n().m39023b(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        }
                        C7403p.m39021n().m39024c(true);
                        C7403p.m39021n().m20614k();
                        BNRoutePlaner.this.m20486a(c4587dM20493c2, 49, 0);
                        C4582f.m20417c(c4587dM20493c2, 49);
                        BNRoutePlaner.this.m20342a(1, 2, (Object) null);
                    }
                    if (EnumC7268i.f34754g0) {
                        SDKDebugFileUtil.get(SDKDebugFileUtil.RoutePlan_FILENAME).add(" msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2 + " msg.what=" + message.what);
                    }
                    break;
                case 4209:
                    EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
                    if (enumC7268i.m38111a()) {
                        enumC7268i.m38104a("CancelRoute IPO_ROUTE_PLAN_RESULT arg1 :" + message.arg1 + " arg2 :" + message.arg2);
                    }
                    C6433a.m31364m().m31372c();
                    C4666b.m21068h0();
                    ArrayList<Bundle> arrayList2 = new ArrayList<>();
                    Bundle bundle2 = new Bundle();
                    BNRoutePlaner.this.m20338a(arrayList2, bundle2);
                    int i12 = bundle2.containsKey("unRoutePlanID") ? bundle2.getInt("unRoutePlanID") : -1;
                    if (i12 < 0 || !BNRoutePlaner.this.f21915l.containsKey(Integer.valueOf(i12))) {
                        int iM20488b = BNRoutePlaner.this.m20488b(i12);
                        LogUtil.m37974e("RoutePlan", "rp.handler light.oid=" + iM20488b);
                        c4587dM20493c = BNRoutePlaner.this.m20493c(iM20488b);
                    } else {
                        c4587dM20493c = BNRoutePlaner.this.m20493c(i12);
                    }
                    int i13 = message.arg1;
                    BNRoutePlaner bNRoutePlaner = BNRoutePlaner.this;
                    if (i13 != 0) {
                        bNRoutePlaner.m20486a(c4587dM20493c, 98, 0);
                        InterfaceC4581e.c cVar = new InterfaceC4581e.c();
                        int i14 = message.arg1;
                        cVar.f21857a = i14;
                        cVar.f21858b = C4579c.m20395a(i14);
                        BNRoutePlaner.this.m20342a(1, 7, cVar);
                        C7408t.m39044n().m39046e(i13);
                    } else {
                        C5368a.m25764a(bundle2, ((AbstractC4588e) bNRoutePlaner).f21917n);
                        BNRoutePlaner.this.m20477a();
                        C4927f c4927f = ((AbstractC4588e) BNRoutePlaner.this).f21907d;
                        ArrayList<RoutePlanNode> arrayListM22519k = c4927f.m22519k();
                        BNRoutePlaner.this.m20318a(arrayList2, arrayListM22519k, c4587dM20493c, false);
                        if (arrayList2.size() > 0 && arrayList2.get(0).containsKey("routeCnt")) {
                            BNRoutePlaner.f21831E = arrayList2.get(0).getInt("routeCnt");
                        }
                        c4927f.m22495b(arrayListM22519k);
                        BNRoutePlaner.this.m20486a(c4587dM20493c, 97, 0);
                        BNRoutePlaner.this.m20342a(1, 2, (Object) null);
                        C7408t.m39044n().f35502l = BNRoutePlaner.getInstance().m20373t();
                        C7408t.m39044n().m20614k();
                        C7409u.m39052u().m39057b((Long) 0L);
                    }
                    break;
                case 4400:
                    BNRoutePlaner.this.m20486a((C4587d) null, 17, message.arg1);
                    LogUtil.m37974e("RoutePlan", "BuildGuideRoute msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2);
                    break;
                case 4403:
                    BNRoutePlaner.this.m20486a((C4587d) null, 33, 0);
                    LogUtil.m37974e("RoutePlan", "BuildGuideRoute msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2);
                    if (LogUtil.LOGGABLE) {
                        SDKDebugFileUtil.get(SDKDebugFileUtil.RoutePlan_FILENAME).add(" msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2 + " msg.what=" + message.what);
                    }
                    break;
                case 4418:
                    BNRoutePlaner.this.m20486a((C4587d) null, 4111, message.arg1);
                    break;
                case 4449:
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RoutePlan", "MSG_NAVI_Type_WeatherInfo msg.arg1 = " + message.arg1 + ", msg.arg2 = " + message.arg2);
                    }
                    int i15 = message.arg1;
                    BNRoutePlaner bNRoutePlaner2 = BNRoutePlaner.this;
                    if (i15 != 0) {
                        bNRoutePlaner2.m20486a((C4587d) null, 177, message.arg2);
                    } else {
                        bNRoutePlaner2.m20486a((C4587d) null, 178, message.arg2);
                    }
                    break;
                case 4525:
                    BNRoutePlaner.this.m20486a((C4587d) null, 4112, 0);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RoutePlan", "Message_Type_RouteLinkID_Update");
                    }
                    break;
                case ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE /* 7001 */:
                    if (message.arg1 == 12) {
                        BNRoutePlaner.this.m20486a((C4587d) null, 81, 0);
                        BNRoutePlaner.this.m20342a(1, 22, new InterfaceC4581e.c());
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.BNRoutePlaner$b */
    public class C4571b implements BNBaseDialog.OnNaviClickListener {
        public C4571b() {
        }

        @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
        public void onClick() {
            BNRoutePlaner.this.m20342a(5, 17, (Object) null);
            C4585b c4585bM20498f = BNRoutePlaner.this.m20498f();
            if (c4585bM20498f != null) {
                c4585bM20498f.f21874g = 0;
                BNRoutePlaner.this.m20484a(c4585bM20498f);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.BNRoutePlaner$c */
    public class HandlerC4572c extends HandlerC7426a {
        public HandlerC4572c(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message.what == 5555) {
                int i10 = message.arg2;
                BNRoutePlaner bNRoutePlaner = BNRoutePlaner.this;
                if (1 == i10) {
                    bNRoutePlaner.m20509k(3);
                } else {
                    bNRoutePlaner.m20509k(1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.BNRoutePlaner$e */
    public class RunnableC4574e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21845a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f21846b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f21847c;

        public RunnableC4574e(int i10, int i11, Object obj) {
            this.f21845a = i10;
            this.f21846b = i11;
            this.f21847c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            BNRoutePlaner.this.notifyObservers(this.f21845a, this.f21846b, this.f21847c);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.BNRoutePlaner$f */
    public interface InterfaceC4575f {
        /* JADX INFO: renamed from: a */
        void mo20380a(ArrayList<RoutePlanNode> arrayList);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.BNRoutePlaner$g */
    public interface InterfaceC4576g {
        /* JADX INFO: renamed from: a */
        int m20381a(int i10, int i11, int i12, Object obj);
    }

    private BNRoutePlaner() {
        HandlerC4570a handlerC4570a = new HandlerC4570a();
        this.f21839x = handlerC4570a;
        this.f21841z = new HandlerC4572c("RP-2");
        if (this.f21906c == null) {
            this.f21906c = JNIGuidanceControl.getInstance();
        }
        C7439b.m39156a(handlerC4570a);
    }

    /* JADX INFO: renamed from: E */
    private void m20307E() {
        NetworkListener.m38602a(this.f21841z);
    }

    /* JADX INFO: renamed from: F */
    private void m20308F() {
        LogUtil.m37974e("RoutePlan", "requestMapHandleRPcancel");
        InterfaceC4576g interfaceC4576g = f21833G;
        if (interfaceC4576g != null) {
            interfaceC4576g.m20381a(32, 0, 0, null);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m20309G() {
        InterfaceC4581e.b bVar = new InterfaceC4581e.b();
        bVar.f21855a = new C4571b();
        m20342a(5, 16, bVar);
    }

    /* JADX INFO: renamed from: H */
    private void m20310H() {
        NetworkListener.m38604b(this.f21841z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:203:0x05ba A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x05d6 A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x060e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0611 A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0644 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x0646 A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0677 A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x069a A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x06ab A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x06bd A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x06d5 A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x06f7 A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:241:0x070e  */
    /* JADX WARN: Code duplicated, block: B:245:0x076c A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0777 A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0791 A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x079e A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x07ac A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:25:0x0124, B:27:0x013b, B:33:0x016c, B:36:0x0172, B:37:0x0181, B:39:0x0189, B:43:0x0193, B:45:0x01a5, B:47:0x01b1, B:49:0x01b7, B:55:0x01f3, B:59:0x01fe, B:61:0x0202, B:63:0x020a, B:64:0x0222, B:66:0x0229, B:68:0x022f, B:69:0x0234, B:70:0x0237, B:72:0x0239, B:74:0x0241, B:75:0x024a, B:77:0x0252, B:78:0x025b, B:80:0x0263, B:81:0x026c, B:83:0x028d, B:88:0x0299, B:90:0x029f, B:91:0x02b8, B:93:0x02be, B:94:0x02d7, B:96:0x02e3, B:98:0x02f2, B:97:0x02ec, B:102:0x02f7, B:103:0x02fc, B:105:0x0304, B:107:0x0312, B:109:0x0324, B:110:0x0331, B:112:0x0339, B:113:0x0342, B:115:0x034a, B:117:0x0358, B:119:0x0360, B:121:0x036e, B:123:0x0376, B:125:0x0384, B:127:0x038c, B:129:0x039a, B:131:0x03a2, B:133:0x03b0, B:135:0x03b8, B:137:0x03c6, B:139:0x03ce, B:141:0x03de, B:143:0x03e6, B:145:0x03f4, B:148:0x03fd, B:149:0x0470, B:151:0x0474, B:152:0x047b, B:155:0x0487, B:157:0x048d, B:159:0x0499, B:166:0x04b5, B:168:0x04be, B:170:0x04cd, B:171:0x04d8, B:173:0x04de, B:175:0x04e2, B:177:0x04eb, B:179:0x04f1, B:180:0x0506, B:182:0x0516, B:201:0x05b0, B:203:0x05ba, B:205:0x05bf, B:207:0x05d6, B:225:0x0683, B:227:0x069a, B:229:0x06ab, B:230:0x06ae, B:232:0x06c8, B:234:0x06ce, B:239:0x070a, B:242:0x0710, B:243:0x0754, B:245:0x076c, B:247:0x0777, B:248:0x077f, B:250:0x0791, B:291:0x0892, B:295:0x089b, B:297:0x089f, B:298:0x08a6, B:300:0x08aa, B:301:0x0908, B:251:0x079e, B:253:0x07ac, B:236:0x06d5, B:238:0x06f7, B:231:0x06bd, B:210:0x0611, B:212:0x0646, B:214:0x0656, B:216:0x065e, B:218:0x0665, B:221:0x066d, B:222:0x0677, B:186:0x0524, B:188:0x0537, B:189:0x0545, B:191:0x054e, B:193:0x0554, B:196:0x0579, B:198:0x0593, B:200:0x059b, B:144:0x03f0, B:140:0x03da, B:136:0x03c2, B:132:0x03ac, B:128:0x0396, B:124:0x0380, B:120:0x036a, B:116:0x0354, B:106:0x030e, B:256:0x07bb, B:260:0x07d6, B:263:0x07ed, B:265:0x07ff, B:269:0x0806, B:270:0x0809, B:272:0x0821, B:275:0x0829, B:279:0x0840, B:280:0x0853, B:286:0x0863, B:288:0x0869, B:289:0x0886, B:283:0x085c, B:285:0x0860, B:277:0x0834, B:51:0x01c9, B:52:0x01da, B:54:0x01e0, B:32:0x015d), top: B:305:0x0124, inners: #1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.baidu.navisdk.comapi.routeplan.BNRoutePlaner, com.baidu.navisdk.comapi.routeplan.v2.e] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36, types: [int] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX INFO: renamed from: a */
    public void m20314a(Message message) {
        boolean z10;
        int i10;
        ArrayList arrayList;
        C4587d c4587dM20493c;
        int i11;
        int iM20335a;
        InterfaceC4575f interfaceC4575f;
        int i12;
        C4587d c4587d;
        InterfaceC4704l interfaceC4704lM21161k;
        int i13;
        String strM39067o;
        int i14;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("MSG_NAVI_ROUTE_PLAN_RESULT msg.arg1 :" + message.arg1 + " arg2:" + message.arg2);
        }
        C6433a.m31364m().m31372c();
        f21832F = false;
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getRoutePlanNetWorkTime(bundle);
        if (bundle.containsKey("nNetTime")) {
            C7409u.m39052u().f35537q = Long.valueOf(bundle.getLong("nNetTime"));
            C7405r.m39028a(0, "lib_network_server", C7409u.m39052u().f35537q.longValue());
        }
        if (bundle.containsKey("nEngineTime")) {
            C7409u.m39052u().f35538r = Long.valueOf(bundle.getLong("nEngineTime"));
        }
        if (bundle.containsKey("nServerTime")) {
            C7409u.m39052u().f35539s = Long.valueOf(bundle.getLong("nServerTime"));
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "MSG_NAVI_ROUTE_PLAN_RESULT nt=" + C7409u.m39052u().f35537q + ", et=" + C7409u.m39052u().f35538r);
        }
        if (message.arg1 == 0) {
            C7405r.m39028a(0, "lib_network_server", C7409u.m39052u().f35537q.longValue());
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "MSG_NAVI_ROUTE_PLAN_RESULT msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2);
            StringBuilder sb2 = new StringBuilder("[LOG][MTmark][RoutePlan][");
            sb2.append(System.currentTimeMillis());
            sb2.append("] -- finished");
            LogUtil.m37974e("MTmark", sb2.toString());
        }
        synchronized (this.f21904a) {
            try {
                C7273k0.m38157g().m38165f();
                int i15 = message.arg1;
                int i16 = message.arg2;
                ArrayList arrayList2 = new ArrayList();
                int iM20338a = m20338a(arrayList2, bundle);
                if (iM20338a == 1) {
                    z10 = true;
                    arrayList = arrayList2;
                    i10 = i15;
                    C4667c.m21096b().m21099a(16, 12);
                } else {
                    z10 = true;
                    i10 = i15;
                    arrayList = arrayList2;
                    if (iM20338a == 2) {
                        C4667c.m21096b().m21099a(15, 12);
                    }
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RoutePlan", "getRoutePlanSubResult - data = " + bundle);
                }
                int iM20488b = bundle.containsKey("unRoutePlanID") ? bundle.getInt("unRoutePlanID") : -1;
                LogUtil.m37974e("RoutePlan", "rp.handler enid=" + iM20488b);
                if (iM20488b >= 0 && this.f21915l.containsKey(Integer.valueOf(iM20488b))) {
                    c4587dM20493c = m20493c(iM20488b);
                    LogUtil.m37974e("RoutePlan", "find a session for id=" + iM20488b);
                } else if (iM20488b == 0) {
                    c4587dM20493c = new C4587d(null);
                    c4587dM20493c.m20443a(0);
                    LogUtil.m37974e("RoutePlan", "create a empty session for id=0.");
                } else {
                    iM20488b = m20488b(iM20488b);
                    LogUtil.m37974e("RoutePlan", "rp.handler light.oid=" + iM20488b);
                    c4587dM20493c = m20493c(iM20488b);
                }
                C7409u.m39052u().f35527U = i16 == 2 ? z10 : false;
                if (c4587dM20493c != null && bundle.containsKey("enComfrom")) {
                    c4587dM20493c.m20450f().f21889a = bundle.getInt("enComfrom");
                    C7409u.m39052u().f35532l = c4587dM20493c.m20450f().f21889a;
                }
                C4927f c4927f = this.f21907d;
                if (c4927f == null) {
                    if (enumC7268i.m38111a()) {
                        enumC7268i.m38104a("handleRoutePlanResultMsg mRoutePlanModel is null");
                    }
                    m20486a(c4587dM20493c, 3, 5056);
                    return;
                }
                if (bundle.containsKey("bToastOffline")) {
                    c4927f.m22518j(bundle.getBoolean("bToastOffline"));
                }
                if (bundle.containsKey("enToastType")) {
                    c4927f.m22512h(bundle.getInt("enToastType"));
                }
                if (bundle.containsKey("bAvoidRouteType")) {
                    c4927f.m22498c(bundle.getBoolean("bAvoidRouteType"));
                }
                boolean z11 = bundle.getBoolean("bIsHighPrecision", false);
                int i17 = bundle.getInt("enPosState", 0);
                int i18 = bundle.getInt("strongWeakFlag", 0);
                c4927f.m22510g(z11);
                c4927f.m22503e(i17);
                c4927f.m22509g(i18);
                m20500g();
                if (i10 == 0) {
                    m20477a();
                    if (iM20488b == this.f21909f || iM20488b == 0) {
                        i12 = 2;
                    } else {
                        i12 = 2;
                        if (i16 != 2) {
                            if (enumC7268i.m38111a()) {
                                enumC7268i.m38104a("unRoutePlanID " + iM20488b + " mCalcRequestID " + this.f21909f);
                            }
                            if (enumC7268i.m38120d()) {
                                enumC7268i.m38121e("calcRouteV2 --> calcRouteId not match, unRoutePlanID " + iM20488b + ", mCalcRequestID " + this.f21909f);
                            }
                            if (C5044f.m23195c().f24134j0.m23201a()) {
                                BNRouteGuider.getInstance().removeRoute(0, iM20488b);
                            } else {
                                m20486a(c4587dM20493c, 3, 5056);
                            }
                            return;
                        }
                    }
                    if (i16 != i12) {
                        C5368a.m25764a(bundle, this.f21917n);
                    }
                    if (bundle.containsKey("enNaviType")) {
                        c4927f.m22497c(bundle.getInt("enNaviType"));
                    } else {
                        c4927f.m22497c(0);
                    }
                    C7409u.m39052u().f35526T = c4927f.m22505f();
                    if (bundle.containsKey("enPlanNetMode")) {
                        getInstance().m20370r(bundle.getInt("enPlanNetMode"));
                    }
                    if (bundle.containsKey("enComfrom")) {
                        c4927f.m22493b(bundle.getInt("enComfrom"));
                    }
                    if (bundle.containsKey("bCripType")) {
                        c4927f.m22501d(bundle.getBoolean("bCripType"));
                    } else {
                        c4927f.m22501d(false);
                    }
                    if (bundle.containsKey("bIsolatedIsland")) {
                        c4927f.m22516i(bundle.getBoolean("bIsolatedIsland"));
                    } else {
                        c4927f.m22516i(false);
                    }
                    if (bundle.containsKey("bIsLongDistance")) {
                        c4927f.m22513h(bundle.getBoolean("bIsLongDistance"));
                    } else {
                        c4927f.m22513h(false);
                    }
                    if (bundle.containsKey("bHasYellowTips")) {
                        c4927f.m22507f(bundle.getBoolean("bHasYellowTips"));
                    } else {
                        c4927f.m22507f(false);
                    }
                    if (bundle.containsKey("bHasYellowTipSubNode")) {
                        c4927f.m22504e(bundle.getBoolean("bHasYellowTipSubNode"));
                    } else {
                        c4927f.m22504e(false);
                    }
                    if (bundle.containsKey("enGuideType")) {
                        c4927f.m22500d(bundle.getInt("enGuideType"));
                    } else {
                        c4927f.m22500d(-1);
                    }
                    if (bundle.containsKey("3tab")) {
                        c4927f.m22489a((Bundle[]) bundle.getParcelableArray("3tab"));
                    } else {
                        c4927f.m22489a((Bundle[]) null);
                    }
                    if (bundle.containsKey("trajectoryRestoreResult")) {
                        c4927f.m22515i(bundle.getInt("trajectoryRestoreResult"));
                    } else {
                        c4927f.m22515i(-1);
                    }
                    m20359f(bundle);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RoutePlan", "MSG_NAVI_ROUTE_PLAN_RESULT planResult: " + i10 + " isYawing: " + i16 + " subResult: " + iM20338a + "  unRoutePlanID: " + iM20488b + "  mCalcRequestID: " + this.f21909f + " mRoutePlanModel.getEnComfrom(): " + this.f21907d.m22502e() + " enPlanNetMode=" + m20374u() + " bToastOffline=" + this.f21907d.m22530v() + "bHasYellowTips=" + c4927f.m22527s() + "bIsLongDistance=" + c4927f.m22529u());
                    }
                    InterfaceC4578b interfaceC4578b = this.f21919p;
                    if (interfaceC4578b != null) {
                        interfaceC4578b.mo20388a(m20487b());
                    }
                    System.currentTimeMillis();
                    ArrayList<RoutePlanNode> arrayListM22519k = c4927f.m22519k();
                    ?? r10 = (i16 == 2 || arrayListM22519k == null || arrayListM22519k.size() <= 0 || arrayListM22519k.get(arrayListM22519k.size() + (-1)) == null) ? z10 : arrayListM22519k.get(arrayListM22519k.size() - 1).mFrom;
                    ArrayList arrayList3 = arrayList;
                    m20318a(arrayList3, arrayListM22519k, c4587dM20493c, i16 == 2 ? z10 : false);
                    if (arrayList3.size() > 0 && ((Bundle) arrayList3.get(0)).containsKey("routeCnt")) {
                        ((Bundle) arrayList3.get(0)).getInt("routeCnt");
                    }
                    c4927f.m22495b(arrayListM22519k);
                    if (i16 != 2) {
                        if (f21830D == null) {
                            f21830D = new RoutePlanNode();
                        }
                        if (arrayListM22519k != null && arrayListM22519k.size() > 0) {
                            f21830D.copy(arrayListM22519k.get(arrayListM22519k.size() - 1));
                            f21830D.mFrom = r10;
                        }
                    }
                    Bundle bundle2 = new Bundle();
                    iM20335a = getInstance().m20335a(0, bundle2);
                    if (iM20335a == 0) {
                        LogUtil.m37974e("RoutePlan", "in navi step route info: error");
                    } else {
                        if (iM20335a == z10) {
                            LogUtil.m37974e("RoutePlan", "in navi step route info: part");
                            int iM20373t = m20373t();
                            ArrayList<Bundle> arrayList4 = new ArrayList<>();
                            for (int i19 = 0; i19 < iM20373t; i19++) {
                                Bundle bundle3 = new Bundle();
                                m20335a(i19, bundle3);
                                arrayList4.add(bundle3);
                            }
                            c4927f.m22487a(arrayList4);
                            ArrayList<C4914t> arrayListM22520l = c4927f.m22520l();
                            if (arrayListM22520l != null && !arrayListM22520l.isEmpty()) {
                                c4587d = c4587dM20493c;
                                C7409u.m39052u().m39055a((long) arrayListM22520l.get(0).m22421b(), (long) arrayListM22520l.get(0).m22420a());
                            }
                        } else {
                            c4587d = c4587dM20493c;
                            if (iM20335a == 2) {
                                LogUtil.m37974e("RoutePlan", "in navi step route info: all");
                                c4927f.m22482a(C4665a.m20958c().m20959a(), bundle2);
                                if (bundle2.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime) && bundle2.containsKey("totaldistance")) {
                                    C7409u.m39052u().m39055a(bundle2.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime), bundle2.getInt("totaldistance"));
                                }
                            }
                        }
                        interfaceC4704lM21161k = C4678c.m21147p().m21161k();
                        if (interfaceC4704lM21161k != null) {
                            interfaceC4704lM21161k.mo20036w0();
                        }
                        LogUtil.m37974e("RoutePlan", "MSG_NAVI_ROUTE_PLAN_RESULT - subResult = " + iM20338a);
                        if (iM20338a == 1) {
                            C7409u.m39052u().m39058b("3");
                            m20501g(2);
                            m20505i(1);
                            LogUtil.m37974e("RoutePlan", "statics onevent online to offline");
                            InterfaceC4581e.c cVar = new InterfaceC4581e.c();
                            cVar.f21858b = JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_toast_online_to_offline);
                            m20342a(1, 21, cVar);
                            LogUtil.m37974e("XDVoice", "online to offline , XDPlan setEnable(true)");
                            i13 = 1;
                        } else if (iM20338a == 2) {
                            m20505i(2);
                            m20501g(3);
                            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410373", "410373");
                            C7409u.m39052u().m39058b("4");
                            LogUtil.m37974e("RoutePlan", "statics onevent offline to online");
                            LogUtil.m37974e("XDVoice", "offline to online , XDPlan setEnable(true)");
                            i13 = 2;
                        } else {
                            if (iM20338a == 0) {
                                strM39067o = C7409u.m39052u().m39067o();
                                if (!strM39067o.equals("4") && !strM39067o.equals("3")) {
                                    if (m20492c() != 1 || m20492c() == 3) {
                                        C7409u.m39052u().m39058b("1");
                                    } else {
                                        C7409u.m39052u().m39058b(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                                    }
                                }
                            }
                            i13 = 0;
                        }
                        LogUtil.m37974e("RoutePlan", "mRPResultHandlersTemp" + i16);
                        if (i16 == 2) {
                            boolean z12 = bundle.getBoolean("bNotRealYaw", false);
                            C4582f.m20417c(c4587d, 65);
                            m20486a(c4587d, 65, z12 ? 1 : 0);
                            if (interfaceC4704lM21161k != null) {
                                interfaceC4704lM21161k.mo20037x();
                            }
                            C7411b.m39083r().m39086a("4.0.25.1748", "0", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                            i14 = 1;
                        } else {
                            m20486a(c4587d, 2, i13);
                            C4582f.m20417c(c4587d, 2);
                            i14 = 1;
                            m20342a(1, 2, null);
                        }
                        if (m20496e() != i14 || m20496e() == 3) {
                            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410371", "410371");
                            LogUtil.m37974e("RoutePlan", "statics onevent online route plan success");
                            if ((m20487b() & 64) > 0) {
                                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410372", "410372");
                            }
                        }
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("RoutePlan", "rp.msg.stats.hasOnEvent=" + C7409u.m39052u().m39069q() + ", statsEntry=" + C7409u.m39052u().m39068p() + ", isNowOnEventByEntry=" + C7409u.m39052u().m39061d(C7409u.m39052u().m39068p()));
                        }
                        C7409u.m39052u().f35534n = getInstance().m20373t();
                        if (C7409u.m39052u().m39069q()) {
                            if (C7409u.m39052u().m39068p() == 2) {
                                C7409u.m39052u().m39060c(false);
                            }
                            if (C7409u.m39052u().m39061d(C7409u.m39052u().m39068p())) {
                                C7409u.m39052u().m39062e(m20511m());
                            } else if (!m20330t(C7409u.m39052u().m39068p())) {
                                C7409u.m39052u().m39066n();
                            }
                        } else if (!m20330t(C7409u.m39052u().m39068p())) {
                            C7409u.m39052u().m39066n();
                        }
                    }
                    c4587d = c4587dM20493c;
                    interfaceC4704lM21161k = C4678c.m21147p().m21161k();
                    if (interfaceC4704lM21161k != null) {
                        interfaceC4704lM21161k.mo20036w0();
                    }
                    LogUtil.m37974e("RoutePlan", "MSG_NAVI_ROUTE_PLAN_RESULT - subResult = " + iM20338a);
                    if (iM20338a == 1) {
                        C7409u.m39052u().m39058b("3");
                        m20501g(2);
                        m20505i(1);
                        LogUtil.m37974e("RoutePlan", "statics onevent online to offline");
                        InterfaceC4581e.c cVar2 = new InterfaceC4581e.c();
                        cVar2.f21858b = JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_toast_online_to_offline);
                        m20342a(1, 21, cVar2);
                        LogUtil.m37974e("XDVoice", "online to offline , XDPlan setEnable(true)");
                        i13 = 1;
                    } else if (iM20338a == 2) {
                        m20505i(2);
                        m20501g(3);
                        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410373", "410373");
                        C7409u.m39052u().m39058b("4");
                        LogUtil.m37974e("RoutePlan", "statics onevent offline to online");
                        LogUtil.m37974e("XDVoice", "offline to online , XDPlan setEnable(true)");
                        i13 = 2;
                    } else {
                        if (iM20338a == 0) {
                            strM39067o = C7409u.m39052u().m39067o();
                            if (!strM39067o.equals("4")) {
                                if (m20492c() != 1) {
                                    C7409u.m39052u().m39058b("1");
                                } else {
                                    C7409u.m39052u().m39058b("1");
                                }
                            }
                        }
                        i13 = 0;
                    }
                    LogUtil.m37974e("RoutePlan", "mRPResultHandlersTemp" + i16);
                    if (i16 == 2) {
                        boolean z13 = bundle.getBoolean("bNotRealYaw", false);
                        C4582f.m20417c(c4587d, 65);
                        m20486a(c4587d, 65, z13 ? 1 : 0);
                        if (interfaceC4704lM21161k != null) {
                            interfaceC4704lM21161k.mo20037x();
                        }
                        C7411b.m39083r().m39086a("4.0.25.1748", "0", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        i14 = 1;
                    } else {
                        m20486a(c4587d, 2, i13);
                        C4582f.m20417c(c4587d, 2);
                        i14 = 1;
                        m20342a(1, 2, null);
                    }
                    if (m20496e() != i14) {
                        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410371", "410371");
                        LogUtil.m37974e("RoutePlan", "statics onevent online route plan success");
                        if ((m20487b() & 64) > 0) {
                            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410372", "410372");
                        }
                    } else {
                        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410371", "410371");
                        LogUtil.m37974e("RoutePlan", "statics onevent online route plan success");
                        if ((m20487b() & 64) > 0) {
                            C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410372", "410372");
                        }
                    }
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("RoutePlan", "rp.msg.stats.hasOnEvent=" + C7409u.m39052u().m39069q() + ", statsEntry=" + C7409u.m39052u().m39068p() + ", isNowOnEventByEntry=" + C7409u.m39052u().m39061d(C7409u.m39052u().m39068p()));
                    }
                    C7409u.m39052u().f35534n = getInstance().m20373t();
                    if (C7409u.m39052u().m39069q()) {
                        if (C7409u.m39052u().m39068p() == 2) {
                            C7409u.m39052u().m39060c(false);
                        }
                        if (C7409u.m39052u().m39061d(C7409u.m39052u().m39068p())) {
                            C7409u.m39052u().m39062e(m20511m());
                        } else if (!m20330t(C7409u.m39052u().m39068p())) {
                            C7409u.m39052u().m39066n();
                        }
                    } else if (!m20330t(C7409u.m39052u().m39068p())) {
                        C7409u.m39052u().m39066n();
                    }
                } else {
                    C4587d c4587d2 = c4587dM20493c;
                    int i20 = i10;
                    if (6 == i20) {
                        m20486a(null, 81, 0);
                        InterfaceC4581e.c cVar3 = new InterfaceC4581e.c();
                        cVar3.f21857a = i20;
                        m20342a(1, 22, cVar3);
                    } else {
                        if (503 == i20) {
                            m20486a(null, 82, 0);
                            InterfaceC4581e.c cVar4 = new InterfaceC4581e.c();
                            cVar4.f21857a = i20;
                            m20342a(1, 23, cVar4);
                        } else {
                            C7405r.m39028a(0, "lib_network_server", C7409u.m39052u().f35537q.longValue());
                            if (108 == i20 && C7257c0.f34678b != 0 && i16 != 2) {
                                m20309G();
                            }
                            InterfaceC4581e.c cVar5 = new InterfaceC4581e.c();
                            cVar5.f21857a = i20;
                            cVar5.f21858b = C4579c.m20395a(i20);
                            m20342a(1, 7, cVar5);
                            if (m20492c() == 1 || m20492c() == 3) {
                                C7409u.m39052u().m39058b("1");
                            } else {
                                C7409u.m39052u().m39058b(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                            }
                            if (i20 == -1) {
                                C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410390", "410390");
                            }
                            try {
                                C7409u.m39052u().m39064g(i20);
                            } catch (ConcurrentModificationException e10) {
                                if (LogUtil.LOGGABLE) {
                                    e10.printStackTrace();
                                }
                            }
                            c4927f.m22496c();
                            if (i16 == 2) {
                                i11 = 0;
                                m20486a(c4587d2, 66, 0);
                                InterfaceC4581e.c cVar6 = new InterfaceC4581e.c();
                                cVar6.f21858b = JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_toast_fail_calc_fail);
                                m20342a(1, 5, cVar6);
                            } else {
                                i11 = 0;
                                m20486a(c4587d2, 4, i20);
                                m20342a(1, 3, null);
                            }
                        }
                        iM20335a = i11;
                    }
                    i11 = 0;
                    iM20335a = i11;
                }
                if (m20506j() == 0 && i16 != 2 && (interfaceC4575f = this.f21835A) != null) {
                    interfaceC4575f.mo20380a(c4927f.m22519k());
                }
                if (LogUtil.LOGGABLE) {
                    SDKDebugFileUtil.get(SDKDebugFileUtil.RoutePlan_FILENAME).add(" msg.arg1 = " + message.arg1 + " ||| msg.arg2 = " + message.arg2 + " msg.what=" + message.what + " subResult= " + iM20338a + " ret= " + iM20335a + " getEngineCalcRouteNetMode= " + m20496e() + " getEntry= " + getInstance().m20494d());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m20322b(ArrayList<Bundle> arrayList, ArrayList<RoutePlanNode> arrayList2) {
        int i10;
        boolean z10;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "updateRoutePlanNodesSmartSort");
        }
        if (arrayList2 == null || arrayList.size() < 2) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38111a()) {
                enumC7268i2.m38105a("RoutePlan", "updateRoutePlanNodesSmartSort: " + arrayList2 + SystemInfoUtil.COMMA + arrayList.size());
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z11 = true;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            Bundle bundle = arrayList.get(size);
            EnumC7268i enumC7268i3 = EnumC7268i.ROUTE_PLAN;
            if (enumC7268i3.m38123e()) {
                enumC7268i3.m38127g("updateRoutePlanNodesSmartSort --> nodeBundle i = " + size + " : " + bundle);
            }
            RoutePlanNode routePlanNode = new RoutePlanNode();
            arrayList3.add(0, routePlanNode);
            int i11 = bundle.getInt("cityId", -1);
            if (size == 0) {
                if (i11 != -1) {
                    routePlanNode.setDistrictID(i11);
                }
                routePlanNode.setUserPokingPoint(TextUtils.isEmpty(routePlanNode.mUID));
                if (!m20319a(routePlanNode.getGeoPoint())) {
                    i10 = size;
                    z10 = z11;
                }
                z11 = z10;
                size = i10 - 1;
            }
            String string = bundle.getString("keyword", "");
            String string2 = bundle.getString("roadNodeName", "");
            double d10 = bundle.getDouble("x", 0.0d);
            double d11 = bundle.getDouble("y", 0.0d);
            boolean z12 = bundle.getBoolean("isPassed", false);
            String string3 = bundle.getString("uid");
            String string4 = bundle.getString("floor");
            String string5 = bundle.getString("cityName");
            if (TextUtils.isEmpty(string)) {
                string = string2;
            }
            if (TextUtils.isEmpty(string)) {
                string = "地图上的点";
            }
            routePlanNode.setName(string);
            if (!TextUtils.isEmpty(string4)) {
                routePlanNode.setFloorId(string4);
            }
            if (i11 != -1) {
                routePlanNode.setDistrictID(i11);
            }
            i10 = size;
            routePlanNode.setGeoPoint(new GeoPoint((int) (d10 * 100000.0d), (int) (d11 * 100000.0d)));
            z10 = true;
            routePlanNode.setFrom(1);
            routePlanNode.setPassed(z12);
            routePlanNode.setUID(string3);
            routePlanNode.setCityName(string5);
            routePlanNode.setUserPokingPoint(TextUtils.isEmpty(string3));
            if (i10 != 0) {
                int i12 = bundle.getInt("nodeParkType", 0);
                routePlanNode.setParkType(i12);
                if (enumC7268i3.m38111a()) {
                    enumC7268i3.m38105a("RGIndoorParkC", "end node parkType1:" + i12);
                }
            }
            z11 = z10;
            size = i10 - 1;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public static void destory() {
        if (f21828B != null) {
            synchronized (BNRoutePlaner.class) {
                try {
                    if (f21828B != null) {
                        f21828B.dispose();
                        f21828B = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void dispose() {
        LogUtil.m37974e("RoutePlan", "dispose");
        C7439b.m39159b(this.f21839x);
        C4924c.m22463a().m22467b("RoutePlanModel");
        this.f21906c = null;
        this.f21907d = null;
        m20310H();
    }

    public static BNRoutePlaner getInstance() {
        if (f21828B == null) {
            synchronized (BNRoutePlaner.class) {
                try {
                    if (f21828B == null) {
                        f21828B = new BNRoutePlaner();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f21828B;
    }

    public static int requestMapLightService(String str, int i10, int i11) {
        LogUtil.out("RoutePlan", "requestMapLightService() url=" + str + ", orID=" + i10 + ", to=" + i11);
        AbstractC4588e.f21901r = i10;
        if (f21833G == null) {
            C7328b.m38537a().mo18692a(str, new HashMap<>(), new C4573d(), new C7331e());
            return 1;
        }
        LogUtil.m37974e("RoutePlan", "mMapComponentCallback toString=" + f21833G);
        return f21833G.m20381a(1, i11, 0, str);
    }

    public static int requestMapLightServiceV2(String str, int i10) {
        return requestMapLightService(str, -1, i10);
    }

    /* JADX INFO: renamed from: t */
    private boolean m20330t(int i10) {
        return i10 == 31 || i10 == 42;
    }

    /* JADX INFO: renamed from: A */
    public boolean m20331A() {
        C4927f c4927f = this.f21907d;
        if (c4927f != null) {
            return c4927f.m22529u();
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public boolean m20332B() {
        int iM20374u = m20374u();
        int iM20496e = m20496e();
        LogUtil.m37974e("RoutePlan", "isOfflineRoutePlan() engineNetMode=" + iM20374u + ", netMode=" + iM20496e);
        if (iM20374u == 0) {
            return iM20496e == 0 || iM20496e == 2;
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public void m20333C() {
        LogUtil.m37974e("RoutePlan", "showReCalRouteProgressDialog");
        m20342a(1, 1, (Object) null);
    }

    /* JADX INFO: renamed from: D */
    public boolean m20334D() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "stopDrivingCar()");
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        boolean zStopDrivingCar = jNIGuidanceControl != null ? jNIGuidanceControl.stopDrivingCar() : false;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "stopDrivingCar --> ret = " + zStopDrivingCar);
        }
        return zStopDrivingCar;
    }

    /* JADX INFO: renamed from: c */
    public int m20355c(ArrayList<Bundle> arrayList) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        int routePlanNodeList = jNIGuidanceControl != null ? jNIGuidanceControl.getRoutePlanNodeList(arrayList) : -1;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "getRoutePlanNodeList --> ret = " + routePlanNodeList);
            enumC7268i.m38106a("RoutePlan", "getRoutePlanNodeList", "nodeList", arrayList);
            enumC7268i.m38125f("getRoutePlanNodeList");
        }
        return routePlanNodeList;
    }

    /* JADX INFO: renamed from: d */
    public int m20357d(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        return (jNIGuidanceControl != null && jNIGuidanceControl.getRouteSessionIDAndMrsl(bundle) == 1) ? 0 : -1;
    }

    /* JADX INFO: renamed from: e */
    public boolean m20358e(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "getSmartHighwayData --> ");
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        return jNIGuidanceControl.getSmartHighwayData(bundle);
    }

    /* JADX INFO: renamed from: f */
    public void m20359f(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i10 = bundle.containsKey("enPreCalcRouteResult") ? bundle.getInt("enPreCalcRouteResult") : 0;
        LogUtil.m37974e("RoutePlan", "statisPreCalcRoute   enPreCalcRouteResult=" + i10);
        if (i10 > 1) {
            double d10 = bundle.containsKey("dDist") ? bundle.getDouble("dDist") : -1.0d;
            long j10 = bundle.containsKey("nTickInterval") ? bundle.getLong("nTickInterval") : -1L;
            int i11 = bundle.containsKey("enLocationType") ? bundle.getInt("enLocationType") : -1;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RoutePlan", "statisPreCalcRoute   enPreCalcRouteResult=" + i10 + ", dDist=" + d10 + ", nTickInterval=" + j10 + ", enLocationType=" + i11);
            }
            C7411b.m39083r().m39087a(i10 == 2 ? "2.g.2" : "2.g.3", String.valueOf(i11), String.valueOf(j10), String.valueOf(d10));
        }
    }

    /* JADX INFO: renamed from: l */
    public void m20360l(int i10) {
        try {
            C6433a.m31364m().m31372c();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        EnumC7268i.ROUTE_PLAN.m38104a("CancelRoute id :" + i10);
        m20351a(i10, false, 0);
    }

    /* JADX INFO: renamed from: m */
    public synchronized byte[] m20361m(int i10) {
        if (!C5098a.m23421a()) {
            if (LogUtil.OUT_LOGGABLE) {
                LogUtil.out("RoutePlan", "getRoutePlanResultMapProtoBuf --> init is failed.");
            }
            return null;
        }
        Bundle bundle = new Bundle();
        if (!this.f21906c.getRoutePlanResultMapProtoBuf(bundle, i10) || !bundle.containsKey("pb_data")) {
            return null;
        }
        return bundle.getByteArray("pb_data");
    }

    /* JADX INFO: renamed from: n */
    public boolean m20362n(int i10) {
        if (!C5098a.m23421a()) {
            if (LogUtil.OUT_LOGGABLE) {
                LogUtil.out("RoutePlan", "selectRoute --> init is failed.");
            }
            return false;
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        boolean zSelectRoute = jNIGuidanceControl != null ? jNIGuidanceControl.selectRoute(i10) : false;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "selectRoute --> unRouteIdx = " + i10 + ", isSelectSuccess = " + zSelectRoute);
        }
        return zSelectRoute;
    }

    /* JADX INFO: renamed from: o */
    public boolean m20364o(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "setNeCsShowFlag: " + i10);
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        return jNIGuidanceControl.setCsShowFlag(i10);
    }

    /* JADX INFO: renamed from: p */
    public void m20365p() {
        LogUtil.m37974e("RoutePlan", "cancleCalcRouteRequest() mCalcRequestID = " + this.f21909f);
        m20342a(1, 4, (Object) null);
        m20360l(this.f21909f);
        synchronized (this.f21904a) {
            m20486a(m20493c(this.f21909f), 5, 0);
        }
        m20308F();
    }

    /* JADX INFO: renamed from: q */
    public void m20367q() {
        LogUtil.m37974e("RoutePlan", "cancleCalcWhenQuitNavi() mCalcRequestID = " + this.f21909f);
        m20342a(1, 4, (Object) null);
        m20360l(this.f21909f);
        synchronized (this.f21904a) {
            m20486a(m20493c(this.f21909f), 5, 0);
        }
        m20308F();
    }

    /* JADX INFO: renamed from: r */
    public void m20369r() {
        LogUtil.m37974e("dengtianjian", "clearRouteInfoHandler");
        this.f21840y = null;
    }

    /* JADX INFO: renamed from: s */
    public boolean m20372s(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RoutePlan", "triggerFastRouteStatus --> " + i10);
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        return jNIGuidanceControl.triggerFastRouteStatus(i10);
    }

    /* JADX INFO: renamed from: u */
    public int m20374u() {
        C4927f c4927f = this.f21907d;
        if (c4927f != null) {
            return c4927f.m22522n();
        }
        return -1;
    }

    /* JADX INFO: renamed from: v */
    public int m20375v() {
        return this.f21909f;
    }

    /* JADX INFO: renamed from: w */
    public byte[] m20376w() {
        return m20361m(0);
    }

    /* JADX INFO: renamed from: x */
    public String m20377x() {
        Bundle bundle = new Bundle();
        if (m20357d(bundle) != 0) {
            return null;
        }
        return bundle.getString(C11869f.f67403aC, null);
    }

    /* JADX INFO: renamed from: y */
    public boolean m20378y() {
        C4927f c4927f = this.f21907d;
        if (c4927f != null) {
            return c4927f.m22526r();
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public boolean m20379z() {
        return f21829C;
    }

    /* JADX INFO: renamed from: r */
    public void m20370r(int i10) {
        C4927f c4927f = this.f21907d;
        if (c4927f != null) {
            c4927f.m22506f(i10);
        }
    }

    /* JADX INFO: renamed from: t */
    public int m20373t() {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return 0;
        }
        return jNIGuidanceControl.getRouteCnt();
    }

    /* JADX INFO: renamed from: o */
    public void m20363o() {
        m20360l(this.f21909f);
    }

    /* JADX INFO: renamed from: s */
    public int m20371s() {
        return this.f21836u;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.BNRoutePlaner$d */
    public class C4573d extends AbstractC7327a {
        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19082a(int i10, byte[] bArr) {
            LogUtil.out("RoutePlan", "requestMapLightService status = " + i10);
            C7411b.m39083r().mo21702a("30.0.39.46", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            BNRoutePlaner.getInstance().m20348a(1, 1, null, BNRoutePlaner.getInstance().m20487b(), bArr, bArr.length);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19083a(int i10, byte[] bArr, Throwable th2) {
            C7411b.m39083r().m39086a("30.0.39.46", "3", String.valueOf(i10));
            LogUtil.out("RoutePlan", "requestMapLightService onFailure");
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m20356c(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RoutePlan", "getNeSdeLineChargeStationInfo --> mGuidanceControl = " + this.f21906c);
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        return jNIGuidanceControl.getNeSdeLineChargeStationInfo(bundle);
    }

    /* JADX INFO: renamed from: p */
    public void m20366p(int i10) {
        this.f21836u = i10;
    }

    /* JADX INFO: renamed from: q */
    public void m20368q(int i10) {
        m20341a(i10, 0);
    }

    /* JADX INFO: renamed from: b */
    public int m20353b(ArrayList<Bundle> arrayList) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        int routeNodeIsPassList = jNIGuidanceControl != null ? jNIGuidanceControl.getRouteNodeIsPassList(arrayList) : -1;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "getRouteNodeList --> ret = " + routeNodeIsPassList);
            enumC7268i.m38106a("RoutePlan", "getRouteNodeList", "nodeList", arrayList);
            enumC7268i.m38125f("getRouteNodeList");
        }
        return routeNodeIsPassList;
    }

    /* JADX INFO: renamed from: b */
    public void m20354b(String str) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setRoutePlanStatistcsUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m20318a(ArrayList<Bundle> arrayList, ArrayList<RoutePlanNode> arrayList2, C4587d c4587d, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "updateRoutePlanNodes --> session = " + c4587d);
        }
        if (z10 && c4587d == null) {
            c4587d = m20500g();
        }
        C4585b c4585bM20449e = c4587d == null ? null : c4587d.m20449e();
        Bundle bundle = c4585bM20449e != null ? c4585bM20449e.f21885r : null;
        boolean z11 = bundle != null && bundle.getBoolean("smart_sort_via", false);
        boolean z12 = bundle != null && bundle.getBoolean("isJAsrServer", false);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "updateRoutePlanNodes --> isSmartSort = " + z11 + ", isJAsrServer = " + z12 + ", bundle = " + bundle + ", routePlanSubResult = " + arrayList + ", routePlanNodeList = " + arrayList2);
            LogUtil.printList("RoutePlan", "updateRoutePlanNodes", "routePlanSubResult", arrayList);
            LogUtil.printList("RoutePlan", "updateRoutePlanNodes", "routePlanNodeList", arrayList2);
        }
        if (!z11 && !z12) {
            m20317a(arrayList, arrayList2);
        } else {
            m20322b(arrayList, arrayList2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20317a(ArrayList<Bundle> arrayList, ArrayList<RoutePlanNode> arrayList2) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "updateRoutePlanNodesNormal");
        }
        if (arrayList2 != null && arrayList2.size() == arrayList.size()) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Bundle bundle = arrayList.get(size);
                EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_PLAN;
                if (enumC7268i2.m38123e()) {
                    enumC7268i2.m38127g("updateRoutePlanNodesNormal --> nodeBundle i = " + size + " : " + bundle);
                }
                int i10 = bundle.getInt("cityId", -1);
                double d10 = bundle.getDouble("x", 0.0d);
                double d11 = bundle.getDouble("y", 0.0d);
                boolean z10 = bundle.getBoolean("isPassed", false);
                String string = bundle.getString("uid");
                String string2 = bundle.getString("floor");
                RoutePlanNode routePlanNode = arrayList2.get(size);
                if (routePlanNode != null) {
                    if (size == 0) {
                        if (i10 != -1) {
                            routePlanNode.setDistrictID(i10);
                        }
                        routePlanNode.setUserPokingPoint(TextUtils.isEmpty(routePlanNode.mUID));
                        if (!m20319a(routePlanNode.getGeoPoint())) {
                        }
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        routePlanNode.setFloorId(string2);
                    }
                    if (i10 != -1) {
                        routePlanNode.setDistrictID(i10);
                    }
                    routePlanNode.setGeoPoint(new GeoPoint((int) (d10 * 100000.0d), (int) (d11 * 100000.0d)));
                    routePlanNode.setFrom(1);
                    routePlanNode.setPassed(z10);
                    routePlanNode.setUID(string);
                    routePlanNode.setUserPokingPoint(TextUtils.isEmpty(string));
                    if (size != 0) {
                        int i11 = bundle.getInt("nodeParkType", 0);
                        routePlanNode.setParkType(i11);
                        if (enumC7268i2.m38111a()) {
                            enumC7268i2.m38105a("RGIndoorParkC", "end node parkType1:" + i11);
                        }
                    }
                }
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "updateRoutePlanNodesNormal --> nodeListSize is not equal to subResultSize!");
        }
        m20322b(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m20319a(GeoPoint geoPoint) {
        if (geoPoint == null || geoPoint.getLongitudeE6() == Integer.MIN_VALUE || geoPoint.getLatitudeE6() == Integer.MIN_VALUE) {
            return true;
        }
        return geoPoint.getLongitudeE6() == 0 && geoPoint.getLatitudeE6() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m20343a(Context context) {
        this.f21907d = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (C7259d0.m38033a(context)) {
            m20509k(3);
        } else {
            m20509k(1);
        }
        m20307E();
    }

    /* JADX INFO: renamed from: a */
    public int m20335a(int i10, Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return 0;
        }
        return jNIGuidanceControl.getRouteInfo(i10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public boolean m20348a(int i10, int i11, ArrayList<RoutePlanNode> arrayList, int i12, byte[] bArr, int i13) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "calcRouteWithLightResultPB() routeDataMode=" + i10 + ", outDataType=" + i11 + ", pbDataLen=" + i13 + ", unPreference=" + i12);
        }
        if (this.f21906c == null) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38104a("calcRouteWithPBData mGuidanceControl is null");
            }
            return false;
        }
        InterfaceC4581e.c cVar = new InterfaceC4581e.c();
        C4927f c4927f = this.f21907d;
        if (c4927f != null) {
            c4927f.m22496c();
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray("pb_data", bArr);
        m20478a(bundle);
        int iCalcRouteWithPB = this.f21906c.calcRouteWithPB(i10, i11, i12, bundle, i13, this.f21912i);
        this.f21910g = iCalcRouteWithPB;
        this.f21909f = m20488b(iCalcRouteWithPB);
        LogUtil.m37974e("RoutePlan", "calcRouteWithLightResultPB. mCalcRequestID = " + this.f21909f + ", mLastLightRPRequestID=" + this.f21910g);
        if (this.f21909f < 0) {
            EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_PLAN;
            if (enumC7268i2.m38111a()) {
                enumC7268i2.m38104a("calcRouteWithLightResultPB. failed.mCalcRequestID < 0");
            }
            cVar.f21857a = 5050;
            cVar.f21858b = C4579c.m20396b(5050);
            m20342a(1, 6, cVar);
            return false;
        }
        m20342a(1, 1, (Object) null);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m20351a(int i10, boolean z10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "cancelCalcRoute --> mGuidanceControl = " + this.f21906c + ", requestId = " + i10 + ", isSwitchCalcRoute = " + z10 + ", cancelCalcType = " + i11);
        }
        C7300y.f34846a.m38328a(this.f21920q);
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        try {
            return jNIGuidanceControl.cancelCalcRoute(i10, z10, i11);
        } catch (Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RoutePlan", "cancelCalcRoute --> throwable = " + th2);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m20338a(ArrayList<Bundle> arrayList, Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return -1;
        }
        return jNIGuidanceControl.getRoutePlanSubResult(arrayList, bundle);
    }

    /* JADX INFO: renamed from: a */
    public boolean m20352a(ArrayList<Bundle> arrayList) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        return jNIGuidanceControl.getPassportInfo(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public boolean m20345a(double d10, double d11) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        try {
            return jNIGuidanceControl.triggerSensorAngle(d10, d11);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m20347a(float f10, float f11, float f12) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        try {
            return jNIGuidanceControl.triggerStartSensorData(f10, f11, f12);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m20346a(float f10) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        try {
            return jNIGuidanceControl.triggerPressureChange(f10);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m20337a(String str) {
        LogUtil.m37974e("RoutePlan", "selectRouteWithMrsl() routeMrsl=" + str + ", time=" + SystemClock.elapsedRealtime());
        int iSelectRouteWithMrsl = this.f21906c.selectRouteWithMrsl(str);
        StringBuilder sb2 = new StringBuilder("selectRouteWithMrsl() selectRet=");
        sb2.append(iSelectRouteWithMrsl);
        LogUtil.m37974e("RoutePlan", sb2.toString());
        if (iSelectRouteWithMrsl >= 0) {
            Bundle bundle = new Bundle();
            int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
            LogUtil.m37974e("RoutePlan", "selectRouteWithMrsl() curRouteIdx=" + selectRouteIdx);
            int iM20335a = getInstance().m20335a(selectRouteIdx, bundle);
            LogUtil.m37974e("RoutePlan", "selectRouteWithMrsl() ret=" + iM20335a);
            if (iM20335a == 2) {
                this.f21907d.m22482a(C4665a.m20958c().m20959a(), bundle);
            }
        }
        return iSelectRouteWithMrsl;
    }

    /* JADX INFO: renamed from: a */
    public String m20340a(String str, String str2) {
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return null;
        }
        return jNIGuidanceControl.getRoutePlanSessionIDAndMrsl(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m20344a(InterfaceC4575f interfaceC4575f) {
        this.f21835A = interfaceC4575f;
    }

    /* JADX INFO: renamed from: a */
    public int m20336a(C4906l c4906l, boolean z10) {
        RoutePlanNode routePlanNodeM22508g;
        C4927f c4927f = this.f21907d;
        if (c4927f == null) {
            routePlanNodeM22508g = null;
        } else if (z10) {
            routePlanNodeM22508g = c4927f.m22523o();
        } else {
            routePlanNodeM22508g = c4927f.m22508g();
        }
        if (routePlanNodeM22508g != null && routePlanNodeM22508g.getLatitudeE6() != 0 && routePlanNodeM22508g.getLongitudeE6() != 0 && c4906l != null) {
            double d10 = c4906l.f23359b;
            if (d10 != -1.0d) {
                double d11 = c4906l.f23358a;
                if (d11 != -1.0d) {
                    double dM38221b = C7283p0.m38221b(d10 * 100000.0d, d11 * 100000.0d, routePlanNodeM22508g.getLongitudeE6(), routePlanNodeM22508g.getLatitudeE6());
                    LogUtil.m37974e("RoutePlan", "getLineDist2RpNode: --> lDist: " + dM38221b);
                    return (int) dM38221b;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public void m20342a(int i10, int i11, Object obj) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            notifyObservers(i10, i11, obj);
        } else {
            this.f21841z.post(new RunnableC4574e(i10, i11, obj));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20341a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RoutePlan", "setNaviPageStatus --> naviPageStatus = " + i10 + ", naviPageType = " + i11 + ", mGuidanceControl = " + this.f21906c);
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setNaviPageStatus(i10, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public Bundle m20339a(int i10, String str) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RoutePlan", "getChargeStationById --> mGuidanceControl = " + this.f21906c);
        }
        if (this.f21906c == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        this.f21906c.getChargeStationById(i10, str, bundle);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public boolean m20350a(int i10, ArrayList<Bundle> arrayList, Bundle bundle, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RoutePlan", "getNeTransRouteInfo --> mGuidanceControl = " + this.f21906c + ", routeIndex = " + i10);
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        return jNIGuidanceControl.getNeTransRouteInfo(i10, arrayList, bundle, i11);
    }

    /* JADX INFO: renamed from: a */
    public boolean m20349a(int i10, ArrayList<Bundle> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RoutePlan", "getChargeStationBubbles --> mGuidanceControl = " + this.f21906c + ", routeIndex = " + i10);
        }
        JNIGuidanceControl jNIGuidanceControl = this.f21906c;
        if (jNIGuidanceControl == null) {
            return false;
        }
        return jNIGuidanceControl.getChargeStationBubbles(i10, arrayList);
    }
}
