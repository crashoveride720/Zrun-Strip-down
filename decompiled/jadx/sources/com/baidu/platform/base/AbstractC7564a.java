package com.baidu.platform.base;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.district.DistrictResult;
import com.baidu.mapsdkplatform.comapi.util.AlgorithmUtil;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.core.district.C7910b;
import com.baidu.platform.core.district.C7911c;
import com.baidu.platform.core.geocode.C7916d;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11869f;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.base.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7564a {

    /* JADX INFO: renamed from: a */
    private AsyncHttpClient f36379a = new AsyncHttpClient();

    /* JADX INFO: renamed from: b */
    private Handler f36380b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    protected final Lock f36381c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    private boolean f36382d = true;

    /* JADX INFO: renamed from: e */
    private DistrictResult f36383e = null;

    /* JADX INFO: renamed from: f */
    private SearchType f36384f;

    /* JADX INFO: renamed from: com.baidu.platform.base.a$a */
    public class a extends HttpClient.ProtoResultCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC7565b f36385a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC7566c f36386b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f36387c;

        public a(AbstractC7565b abstractC7565b, AbstractC7566c abstractC7566c, Object obj) {
            this.f36385a = abstractC7565b;
            this.f36386b = abstractC7566c;
            this.f36387c = obj;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            AbstractC7564a.this.m40191a(httpStateError, this.f36386b.m40210a(), this.f36385a, this.f36387c);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001f  */
        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            String str2;
            if (AbstractC7564a.this.m40199b(str)) {
                str2 = str;
            } else {
                String strM40200c = this.f36385a instanceof C7916d ? AbstractC7564a.this.m40200c(str) : "";
                if (TextUtils.isEmpty(strM40200c)) {
                    str2 = str;
                } else {
                    str2 = strM40200c;
                }
            }
            AbstractC7564a.this.m40195a(str2, this.f36386b.m40210a(), this.f36385a, this.f36387c, AbstractC7564a.this.f36379a, this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.base.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC7565b f36389a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SearchResult f36390b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f36391c;

        public b(AbstractC7565b abstractC7565b, SearchResult searchResult, Object obj) {
            this.f36389a = abstractC7565b;
            this.f36390b = searchResult;
            this.f36391c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f36389a != null) {
                AbstractC7564a.this.f36381c.lock();
                try {
                    this.f36389a.mo40204a(this.f36390b, this.f36391c);
                } finally {
                    AbstractC7564a.this.f36381c.unlock();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m40199b(String str) {
        int iPermissionCheck;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") && !jSONObject.has("status_sp")) {
                return true;
            }
            int i10 = jSONObject.has("status") ? jSONObject.getInt("status") : jSONObject.getInt("status_sp");
            if ((i10 != 105 && i10 != 106) || (iPermissionCheck = PermissionCheck.permissionCheck()) == 0) {
                return true;
            }
            Log.e("BaseSearch", "permissionCheck result is: " + iPermissionCheck);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public String m40200c(String str) {
        byte[] urlNeedInfo = {102, CommandCode.COMMAND_RET_BIND, 105, 108, 100};
        try {
            urlNeedInfo = AlgorithmUtil.getUrlNeedInfo(AppMD5.getUrlNeedInfo(), AppMD5.getUrlNeedInfo(), Base64.decode(str.getBytes(), 0));
        } catch (Exception unused) {
            Log.e("BaseSearch", "transform result failed");
        }
        return new String(urlNeedInfo).trim();
    }

    /* JADX INFO: renamed from: a */
    public boolean m40201a(AbstractC7566c abstractC7566c, Object obj, AbstractC7565b abstractC7565b) {
        if (abstractC7565b == null) {
            Log.e(AbstractC7564a.class.getSimpleName(), "The SearchParser is null, must be applied.");
            return false;
        }
        SearchType searchTypeM40203a = abstractC7565b.m40203a();
        this.f36384f = searchTypeM40203a;
        String strM40214b = abstractC7566c.m40214b(searchTypeM40203a);
        if (strM40214b == null) {
            Log.e("BaseSearch", "The sendurl is: " + strM40214b);
            m40192a(abstractC7565b.mo40202a("{SDK_InnerError:{PermissionCheckError:Error}}"), obj, abstractC7565b);
            return false;
        }
        if (this.f36384f != SearchType.INTEGRAL_ROUTE || PermissionUtils.getInstance().isIntegralRoutePlanAuthorized()) {
            this.f36379a.get(strM40214b, new a(abstractC7565b, abstractC7566c, obj));
            return true;
        }
        Log.e("BaseSearch", "isIntegralRoutePlanAuthorized is false");
        m40192a(abstractC7565b.mo40202a("{SDK_InnerError:{NO_ADVANCED_PERMISSION:IntegralRoutePlanAuthorized}}"), obj, abstractC7565b);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m40195a(String str, String str2, AbstractC7565b abstractC7565b, Object obj, AsyncHttpClient asyncHttpClient, HttpClient.ProtoResultCallback protoResultCallback) {
        SearchResult searchResultMo40202a = abstractC7565b.mo40202a(str);
        if (searchResultMo40202a != null) {
            searchResultMo40202a.setCustomExtra(str2);
        }
        searchResultMo40202a.status = m40188a(str);
        if (m40197a(abstractC7565b, searchResultMo40202a)) {
            m40190a(asyncHttpClient, protoResultCallback, searchResultMo40202a);
            return;
        }
        if (abstractC7565b instanceof C7910b) {
            DistrictResult districtResult = this.f36383e;
            if (districtResult != null) {
                DistrictResult districtResult2 = (DistrictResult) searchResultMo40202a;
                districtResult2.setCityCode(districtResult.getCityCode());
                districtResult2.setCenterPt(this.f36383e.getCenterPt());
            }
            m40192a(searchResultMo40202a, obj, abstractC7565b);
            this.f36382d = true;
            this.f36383e = null;
            ((C7910b) abstractC7565b).m42531a(false);
            return;
        }
        m40192a(searchResultMo40202a, obj, abstractC7565b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m40191a(HttpClient.HttpStateError httpStateError, String str, AbstractC7565b abstractC7565b, Object obj) {
        SearchResult searchResultMo40202a = abstractC7565b.mo40202a("{SDK_InnerError:{httpStateError:" + httpStateError + "}}");
        if (searchResultMo40202a != null) {
            searchResultMo40202a.setCustomExtra(str);
        }
        m40192a(searchResultMo40202a, obj, abstractC7565b);
    }

    /* JADX INFO: renamed from: a */
    private void m40192a(SearchResult searchResult, Object obj, AbstractC7565b abstractC7565b) {
        this.f36380b.post(new b(abstractC7565b, searchResult, obj));
    }

    /* JADX INFO: renamed from: a */
    private boolean m40197a(AbstractC7565b abstractC7565b, SearchResult searchResult) {
        if (!(abstractC7565b instanceof C7910b)) {
            return false;
        }
        DistrictResult districtResult = (DistrictResult) searchResult;
        if (SearchResult.ERRORNO.RESULT_NOT_FOUND != districtResult.error || districtResult.getCityName() == null || !this.f36382d) {
            return false;
        }
        this.f36382d = false;
        this.f36383e = districtResult;
        ((C7910b) abstractC7565b).m42531a(true);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m40190a(AsyncHttpClient asyncHttpClient, HttpClient.ProtoResultCallback protoResultCallback, SearchResult searchResult) {
        asyncHttpClient.get(new C7911c(((DistrictResult) searchResult).getCityName()).m40214b(this.f36384f), protoResultCallback);
    }

    /* JADX INFO: renamed from: a */
    private int m40188a(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    return jSONObject.getInt("status");
                }
                if (jSONObject.has("status_sp")) {
                    return jSONObject.getInt("status_sp");
                }
                return (!jSONObject.has("result") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("result")) == null) ? ErrorCode.MSP_ERROR_NET_SENDSOCK : jSONObjectOptJSONObject.optInt(C11869f.f67394U);
            } catch (JSONException unused) {
                Log.e("BaseSearch", "Create JSONObject failed when get response result status");
            }
        }
        return ErrorCode.MSP_ERROR_NET_SENDSOCK;
    }
}
