package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.InterfaceC4527c;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5306d {

    /* JADX INFO: renamed from: a */
    private boolean f25902a;

    /* JADX INFO: renamed from: b */
    private f f25903b;

    /* JADX INFO: renamed from: c */
    private d f25904c;

    /* JADX INFO: renamed from: d */
    private final HandlerC7426a f25905d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.d$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message != null && message.what == 291) {
                if (message.arg1 == 0) {
                    LogUtil.m37974e("LongDistanceController", "mFetchWeatherHandler: RET_OK --> ");
                    if (C5306d.this.f25904c != null) {
                        C5306d.this.f25904c.mo19119a(C5306d.this.f25903b);
                    }
                } else {
                    LogUtil.m37974e("LongDistanceController", "mFetchWeatherHandler: RET_ERR --> " + message.arg1);
                    f fVar = new f(C5306d.this);
                    fVar.f25917a = message.arg1;
                    if (C5306d.this.f25904c != null) {
                        C5306d.this.f25904c.mo19119a(fVar);
                    }
                }
                C5306d.this.f25902a = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.d$b */
    public class b implements CmdGeneralHttpRequestFunc.InterfaceC4532b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f25907a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f25908b;

        public b(String str, String str2) {
            this.f25907a = str;
            this.f25908b = str2;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            ArrayList arrayList = new ArrayList();
            StringBuffer stringBuffer = new StringBuffer();
            try {
                arrayList.add(new C7336j("cuid", C7261e0.m38054e()));
                stringBuffer.append("cuid=" + C7283p0.m38226c(C7261e0.m38054e()));
                arrayList.add(new C7336j(C11807bt.f67116x, SpeechSynthesizer.REQUEST_HTTP_DNS_ON));
                stringBuffer.append("&os=2");
                arrayList.add(new C7336j("osv", C7261e0.f34692b));
                stringBuffer.append("&osv=" + C7283p0.m38226c(C7261e0.f34692b));
                arrayList.add(new C7336j("sv", C7261e0.f34693c));
                stringBuffer.append("&sv=" + C7283p0.m38226c(C7261e0.f34693c));
                arrayList.add(new C7336j("pcn", VDeviceAPI.getAppPackageName()));
                stringBuffer.append("&pcn=" + C7283p0.m38226c(VDeviceAPI.getAppPackageName()));
                arrayList.add(new C7336j("mb", VDeviceAPI.getPhoneType()));
                stringBuffer.append("&mb=" + C7283p0.m38226c(VDeviceAPI.getPhoneType()));
                arrayList.add(new C7336j(MapItem.KEY_ITEM_SID, "1"));
                stringBuffer.append("&sid=1");
                int iM22013c = C4864a.m22006g().m22013c();
                String str = "";
                if (iM22013c != Integer.MIN_VALUE) {
                    arrayList.add(new C7336j("cityid", "" + iM22013c));
                    stringBuffer.append("&cityid=" + iM22013c);
                }
                Bundle bundle = new Bundle();
                BNRoutePlaner.getInstance().m20357d(bundle);
                String string = bundle.getString(C11869f.f67403aC);
                if (string != null) {
                    arrayList.add(new C7336j("session_id", string));
                    stringBuffer.append("&session_id=" + C7283p0.m38226c(string));
                } else {
                    LogUtil.m37974e("LongDistanceController", "fetchWeather: sessionId --> " + string);
                }
                arrayList.add(new C7336j("city_list", this.f25907a));
                stringBuffer.append("&city_list=" + C7283p0.m38226c(this.f25907a));
                arrayList.add(new C7336j("eta_list", this.f25908b));
                stringBuffer.append("&eta_list=" + C7283p0.m38226c(this.f25908b));
                C7325a.m38526a(arrayList);
                String urlParamsSign = JNITrajectoryControl.sInstance.getUrlParamsSign(C5042d.m23170a(arrayList));
                if (!TextUtils.isEmpty(urlParamsSign)) {
                    str = urlParamsSign;
                }
                arrayList.add(new C7336j(HttpConstants.SIGN, str));
                stringBuffer.append("&sign=" + URLEncoder.encode(str, DataUtil.UTF8));
                LogUtil.m37974e("LongDistanceController", "fetchWeather: --> " + ((Object) stringBuffer));
                return arrayList;
            } catch (UnsupportedEncodingException unused) {
                LogUtil.m37974e("LongDistanceController", "fetchWeather: --> UnsupportedEncodingException");
                return null;
            }
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7326b.m38528d().m38534b("GetWeather");
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) {
            return C5306d.this.m25281a(jSONObject);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.d$c */
    public class c {

        /* JADX INFO: renamed from: a */
        public int f25910a;

        /* JADX INFO: renamed from: b */
        public String f25911b;

        /* JADX INFO: renamed from: c */
        public String f25912c;

        /* JADX INFO: renamed from: d */
        public String f25913d;

        /* JADX INFO: renamed from: e */
        public String f25914e;

        /* JADX INFO: renamed from: f */
        public boolean f25915f;

        public c(C5306d c5306d) {
        }

        public String toString() {
            return "CityWeather{cityId=" + this.f25910a + ", cityName='" + this.f25911b + ", weather='" + this.f25912c + ", temperature='" + this.f25913d + ", iconUrl='" + this.f25914e + ", alarm=" + this.f25915f + '}';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.d$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo19119a(f fVar);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.d$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        private static final C5306d f25916a = new C5306d(null);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.d$f */
    public class f {

        /* JADX INFO: renamed from: a */
        public int f25917a = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: b */
        public String f25918b = null;

        /* JADX INFO: renamed from: c */
        public int f25919c = 0;

        /* JADX INFO: renamed from: d */
        public SparseArray<c> f25920d = null;

        public f(C5306d c5306d) {
        }

        public String toString() {
            return "WeatherData{errno=" + this.f25917a + ", errmsg='" + this.f25918b + ", date=" + this.f25919c + ", weatherMap=" + this.f25920d + '}';
        }
    }

    private C5306d() {
        this.f25902a = false;
        this.f25903b = null;
        this.f25904c = null;
        this.f25905d = new a("LDC");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized boolean m25281a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            LogUtil.m37974e("LongDistanceController", "parseFetchWeatherJson: --> " + jSONObject);
            f fVar = new f(this);
            try {
                fVar.f25917a = jSONObject.optInt("errno");
                fVar.f25918b = jSONObject.optString("errmsg");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("LongDistanceController", "parseFetchWeatherJson --> dataJson = " + jSONObjectOptJSONObject);
                }
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("date")) {
                        fVar.f25919c = jSONObjectOptJSONObject.optInt("date");
                    }
                    if (jSONObjectOptJSONObject.has("list")) {
                        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("list");
                        fVar.f25920d = new SparseArray<>();
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("LongDistanceController", "parseFetchWeatherJson --> list = " + jSONArray);
                        }
                        if (jSONArray == null) {
                            return false;
                        }
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i10);
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e("LongDistanceController", "parseFetchWeatherJson --> item = " + jSONObjectOptJSONObject2);
                            }
                            if (jSONObjectOptJSONObject2 != null) {
                                c cVar = new c(this);
                                cVar.f25910a = jSONObjectOptJSONObject2.optInt("id");
                                if (jSONObjectOptJSONObject2.has("city")) {
                                    cVar.f25911b = jSONObjectOptJSONObject2.optString("city");
                                }
                                cVar.f25912c = jSONObjectOptJSONObject2.optString("weather");
                                cVar.f25913d = jSONObjectOptJSONObject2.optString("temp");
                                cVar.f25915f = jSONObjectOptJSONObject2.optInt("critical") == 1;
                                cVar.f25914e = jSONObjectOptJSONObject2.optString("icon");
                                fVar.f25920d.put(cVar.f25910a, cVar);
                            }
                        }
                    }
                }
            } catch (Exception e10) {
                LogUtil.m37974e("LongDistanceController", "parseFetchWeatherJson: Exception --> " + e10.getMessage());
            }
            this.f25903b = fVar;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("LongDistanceController", "parseFetchWeatherJson --> weatherData = " + fVar);
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public /* synthetic */ C5306d(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C5306d m25278a() {
        return e.f25916a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m25283a(String str, String str2, d dVar) {
        LogUtil.m37974e("LongDistanceController", "fetchWeather: --> mIsFetchingWeather: " + this.f25902a + ", cityList: " + str);
        if (!this.f25902a && !TextUtils.isEmpty(str)) {
            this.f25902a = true;
            this.f25904c = dVar;
            C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, this.f25905d, 291, 3000);
            CmdGeneralHttpRequestFunc.m20079a(c4538i, new b(str, str2));
            C4526b.m20057a().m20064a(c4538i);
        }
    }
}
