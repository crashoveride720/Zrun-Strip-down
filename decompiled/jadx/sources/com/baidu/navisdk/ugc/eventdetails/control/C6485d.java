package com.baidu.navisdk.ugc.eventdetails.control;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7338l;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6485d {

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.d$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (EnumC7268i.UGC.m38120d() && message.arg1 == 0) {
                try {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), ((JSONObject) ((C4539j) message.obj).f21758b).toString());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.d$b */
    public class b extends AbstractC6484c {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f30033c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f30034d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f30035e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f30036f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ int f30037g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ boolean f30038h;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ String f30039i;

        public b(String str, String str2, String str3, int i10, int i11, boolean z10, String str4) {
            this.f30033c = str;
            this.f30034d = str2;
            this.f30035e = str3;
            this.f30036f = i10;
            this.f30037g = i11;
            this.f30038h = z10;
            this.f30039i = str4;
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.AbstractC6484c
        /* JADX INFO: renamed from: a */
        public void mo31795a() throws UnsupportedEncodingException {
            this.f30032b.add(new C7336j("event_id", this.f30033c));
            this.f30031a.append("event_id=");
            this.f30031a.append(URLEncoder.encode(this.f30033c, DataUtil.UTF8));
            if (!TextUtils.isEmpty(this.f30034d)) {
                this.f30032b.add(new C7336j("bduss", this.f30034d));
                this.f30031a.append("&bduss=");
                this.f30031a.append(URLEncoder.encode(this.f30034d, DataUtil.UTF8));
            }
            if (!TextUtils.isEmpty(this.f30035e)) {
                this.f30032b.add(new C7336j("groupid", this.f30035e));
                this.f30031a.append("&groupid=");
                this.f30031a.append(URLEncoder.encode(this.f30035e, DataUtil.UTF8));
            }
            String str = this.f30036f + "";
            this.f30032b.add(new C7336j("vote_type", str));
            this.f30031a.append("&vote_type=");
            this.f30031a.append(URLEncoder.encode(str, DataUtil.UTF8));
            String str2 = this.f30037g + "";
            this.f30032b.add(new C7336j("vote_way", str2));
            this.f30031a.append("&vote_way=");
            this.f30031a.append(URLEncoder.encode(str2, DataUtil.UTF8));
            String strM32357a = C6516d.m32357a(this.f30038h);
            if (TextUtils.isEmpty(strM32357a)) {
                strM32357a = "";
            }
            this.f30032b.add(new C7336j("user_point", strM32357a));
            this.f30031a.append("&user_point=");
            this.f30031a.append(URLEncoder.encode(strM32357a, DataUtil.UTF8));
            String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
            this.f30032b.add(new C7336j("st", strValueOf));
            this.f30031a.append("&st=");
            this.f30031a.append(URLEncoder.encode(strValueOf, DataUtil.UTF8));
            if (TextUtils.isEmpty(this.f30039i)) {
                return;
            }
            this.f30032b.add(new C7336j("business_trigger", "" + this.f30039i));
            this.f30031a.append("&business_trigger=");
            this.f30031a.append(URLEncoder.encode(this.f30039i, DataUtil.UTF8));
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7326b.m38528d().m38534b("UgcEventFeedback");
        }
    }

    /* JADX INFO: renamed from: a */
    private static HashMap<String, String> m31810a(HashMap<String, String> map) {
        HashMap<String, String> map2 = new HashMap<>(map);
        map2.put(MapItem.KEY_ITEM_SID, "1");
        map2.put("cuid", C7261e0.m38054e());
        map2.put(C11807bt.f67116x, "0");
        map2.put("osv", C7261e0.m38062i() + "");
        map2.put("sv", C7261e0.m38065k());
        map2.put(C11807bt.f67054al, C4666b.m20974L());
        String strM21059g = C4666b.m21059g();
        if (!TextUtils.isEmpty(strM21059g)) {
            map2.put("bduss", strM21059g);
        }
        map2.put("st", (System.currentTimeMillis() / 1000) + "");
        map2.put(HttpConstants.SIGN, m31817b(map2));
        for (String str : map2.values()) {
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetailsHttp", "new netWork param = " + map2);
        }
        return map2;
    }

    /* JADX INFO: renamed from: b */
    private static String m31817b(HashMap<String, String> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new C7336j(entry.getKey(), entry.getValue()));
        }
        return JNITrajectoryControl.sInstance.getUrlParamsSign(C5042d.m23170a(arrayList));
    }

    /* JADX INFO: renamed from: a */
    public static void m31811a(String str, int i10) {
        m31812a(str, i10, null, 1, 0);
    }

    /* JADX INFO: renamed from: a */
    public static void m31812a(String str, int i10, Handler handler, int i11, int i12) {
        if (handler == null) {
            handler = new a("DynamicEventVerify");
        }
        m31814a(str, null, i10, C4666b.m21059g() == null ? "" : C4666b.m21059g(), null, handler, i11, true, i12);
    }

    /* JADX INFO: renamed from: a */
    public static void m31813a(String str, int i10, String str2, String str3, Handler handler, int i11, boolean z10) {
        m31814a(str, null, i10, str2, str3, handler, i11, z10, 0);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    private static void m31814a(String str, String str2, int i10, String str3, String str4, Handler handler, int i11, boolean z10, int i12) {
        String str5;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            StringBuilder sb2 = new StringBuilder("asyncRCEventFeedback - eventId :");
            sb2.append(str);
            sb2.append(", voteType : ");
            sb2.append(i10);
            sb2.append(", bduss : ");
            str5 = str3;
            sb2.append(str5);
            sb2.append(", handler : ");
            sb2.append(handler);
            sb2.append(", what :");
            sb2.append(i11);
            enumC7268i.m38128g("UgcModule_EventDetailsHttp", sb2.toString());
        } else {
            str5 = str3;
        }
        new b(str, str5, str2, i10, i12, z10, str4).m31809a(handler, i11);
    }

    /* JADX INFO: renamed from: a */
    public static void m31816a(HashMap<String, String> map, InterfaceC7338l interfaceC7338l) {
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("UgcEventFeedback"), m31810a(map), interfaceC7338l, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m31815a(String str, String str2, String str3, Handler handler, int i10, boolean z10) {
        m31814a(str, str2, 1, null, str3, handler, i10, z10, 0);
    }
}
