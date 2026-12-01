package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.ccg.ActionInfo;
import com.umeng.ccg.C11902a;
import com.umeng.ccg.CcgAgent;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ab */
/* JADX INFO: loaded from: classes3.dex */
public class C11761ab implements InterfaceC11769aj {

    /* JADX INFO: renamed from: a */
    private String f66783a;

    /* JADX INFO: renamed from: b */
    private ArrayList<InterfaceC11762ac> f66784b;

    /* JADX INFO: renamed from: c */
    private String f66785c;

    /* JADX INFO: renamed from: d */
    private String f66786d;

    /* JADX INFO: renamed from: e */
    private String f66787e;

    /* JADX INFO: renamed from: f */
    private String f66788f;

    public C11761ab(String str, ArrayList<InterfaceC11762ac> arrayList) {
        this.f66783a = null;
        new ArrayList();
        this.f66785c = "";
        this.f66786d = "";
        this.f66787e = "";
        this.f66788f = "";
        this.f66783a = str;
        this.f66784b = arrayList;
    }

    /* JADX INFO: renamed from: c */
    private String m64531c(String str) {
        String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
        String str2 = "";
        if (strArrSplit.length > 0) {
            ArrayList<String> forbidSdkArray = CcgAgent.getForbidSdkArray(this.f66783a);
            if (forbidSdkArray == null || forbidSdkArray.size() <= 0) {
                for (String str3 : strArrSplit) {
                    ActionInfo actionInfo = CcgAgent.getActionInfo(str3);
                    if (actionInfo != null) {
                        String[] supportAction = actionInfo.getSupportAction(UMGlobalContext.getAppContext());
                        if (supportAction.length > 0) {
                            for (String str4 : supportAction) {
                                if (this.f66783a.equals(str4)) {
                                    str2 = str3;
                                    break;
                                }
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                return str2;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            } else {
                this.f66788f = forbidSdkArray.toString();
                for (String str5 : strArrSplit) {
                    if (CcgAgent.getActionInfo(str5) != null && !forbidSdkArray.contains(str5)) {
                        return str5;
                    }
                }
            }
        }
        return str2;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11769aj
    /* JADX INFO: renamed from: a */
    public JSONObject mo64533a(String str, JSONObject jSONObject) {
        try {
            int size = this.f66784b.size();
            if (size == 0) {
                return null;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f66784b.get(i10).mo64540b()) {
                    return null;
                }
            }
            if (CcgAgent.hasRegistedActionInfo() && !TextUtils.isEmpty(this.f66786d)) {
                String strM64531c = m64531c(this.f66786d);
                this.f66787e = strM64531c;
                if (TextUtils.isEmpty(strM64531c)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "采集项：" + this.f66783a + "; 未选中可用Module ; sdk: " + this.f66786d);
                } else {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "采集项：" + this.f66783a + "; 选中Module: " + this.f66787e + "; sdk: " + this.f66786d);
                }
            }
            InterfaceC11762ac interfaceC11762ac = this.f66784b.get(size - 1);
            if (interfaceC11762ac == null || !(interfaceC11762ac instanceof C11765af)) {
                return null;
            }
            long jMo64541c = interfaceC11762ac.mo64541c();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("actionName", this.f66783a);
                jSONObject2.put(C11902a.f67836u, this.f66786d);
                jSONObject2.put(C11902a.f67833r, this.f66785c);
                jSONObject2.put("delay", jMo64541c);
                jSONObject2.put(C11902a.f67834s, this.f66787e);
                jSONObject2.put(C11902a.f67835t, this.f66788f);
                return jSONObject2;
            } catch (Throwable unused) {
                return jSONObject2;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String mo64535b() {
        return this.f66785c;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11769aj
    /* JADX INFO: renamed from: b */
    public void mo64537b(String str, JSONObject jSONObject) {
    }

    /* JADX INFO: renamed from: b */
    public void mo64536b(String str) {
        this.f66786d = str;
    }

    /* JADX INFO: renamed from: c */
    public String mo64538c() {
        return this.f66786d;
    }

    /* JADX INFO: renamed from: a */
    public void mo64534a(String str) {
        this.f66785c = str;
    }

    /* JADX INFO: renamed from: a */
    public String mo64532a() {
        return this.f66783a;
    }
}
