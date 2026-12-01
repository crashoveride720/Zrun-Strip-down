package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.umeng.ccg.C11902a;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ae */
/* JADX INFO: loaded from: classes3.dex */
public class C11764ae extends C11761ab {

    /* JADX INFO: renamed from: a */
    private int f66791a;

    /* JADX INFO: renamed from: b */
    private int f66792b;

    /* JADX INFO: renamed from: c */
    private int f66793c;

    /* JADX INFO: renamed from: d */
    private int f66794d;

    /* JADX INFO: renamed from: e */
    private int f66795e;

    /* JADX INFO: renamed from: f */
    private ArrayList<Pair<String, Integer>> f66796f;

    /* JADX INFO: renamed from: g */
    private int f66797g;

    public C11764ae(String str, ArrayList<InterfaceC11762ac> arrayList) {
        super(str, arrayList);
        this.f66793c = 60;
        this.f66794d = 180;
    }

    /* JADX INFO: renamed from: a */
    private void m64546a(JSONObject jSONObject) {
        int i10;
        if (jSONObject != null) {
            try {
                int i11 = this.f66791a;
                int i12 = 0;
                if (i11 != 0) {
                    if (i11 == 1) {
                        int randNumber = DeviceConfig.getRandNumber(0, this.f66795e - 1);
                        String str = (String) this.f66796f.get(randNumber).first;
                        int iIntValue = ((Integer) this.f66796f.get(randNumber).second).intValue();
                        jSONObject.put("target", str);
                        jSONObject.put(C11902a.f67814D, iIntValue);
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "selPoclicy: 1, currIndex: " + randNumber);
                        return;
                    }
                    if (i11 != 2 || (i10 = this.f66797g) >= this.f66795e) {
                        return;
                    }
                    String str2 = (String) this.f66796f.get(i10).first;
                    int iIntValue2 = ((Integer) this.f66796f.get(this.f66797g).second).intValue();
                    jSONObject.put("target", str2);
                    jSONObject.put(C11902a.f67814D, iIntValue2);
                    jSONObject.put("index", this.f66797g);
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "processInternal():: selPoclicy: 2, currIndex: " + this.f66797g);
                    this.f66797g = this.f66797g + 1;
                    return;
                }
                SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(UMGlobalContext.getAppContext());
                if (sharedPreferencesM64612a != null) {
                    int i13 = sharedPreferencesM64612a.getInt(C11780au.f66869h, 0);
                    int i14 = this.f66795e;
                    ArrayList<Pair<String, Integer>> arrayList = this.f66796f;
                    if (i13 < i14) {
                        String str3 = (String) arrayList.get(i13).first;
                        int iIntValue3 = ((Integer) this.f66796f.get(i13).second).intValue();
                        jSONObject.put("target", str3);
                        jSONObject.put(C11902a.f67814D, iIntValue3);
                        jSONObject.put("index", i13);
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "selPoclicy: 0, currIndex: " + i13);
                        if (i13 < this.f66795e - 1) {
                            i12 = i13 + 1;
                        }
                    } else {
                        String str4 = (String) arrayList.get(0).first;
                        int iIntValue4 = ((Integer) this.f66796f.get(0).second).intValue();
                        jSONObject.put("target", str4);
                        jSONObject.put(C11902a.f67814D, iIntValue4);
                        jSONObject.put("index", 0);
                    }
                    sharedPreferencesM64612a.edit().putInt(C11780au.f66869h, i12).commit();
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.umeng.analytics.pro.C11761ab, com.umeng.analytics.pro.InterfaceC11769aj
    /* JADX INFO: renamed from: b */
    public void mo64537b(String str, JSONObject jSONObject) {
        super.mo64537b(str, jSONObject);
        if (jSONObject.has(C11902a.f67840y)) {
            m64547a(jSONObject.optInt(C11902a.f67840y));
        }
        if (jSONObject.has(C11902a.f67841z)) {
            m64548b(jSONObject.optInt(C11902a.f67841z));
        }
        if (jSONObject.has(C11902a.f67839x)) {
            m64550c(jSONObject.optString(C11902a.f67839x));
        }
        if (jSONObject.has(C11902a.f67811A)) {
            m64549c(jSONObject.optInt(C11902a.f67811A));
        }
        if (jSONObject.has(C11902a.f67812B)) {
            m64553d(jSONObject.optInt(C11902a.f67812B));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m64550c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(new String(C11783ax.m64624a(Base64.decode(str, 0), UMUtils.genSin())));
            int length = jSONArray.length();
            if (length > 0) {
                this.f66796f = new ArrayList<>();
            }
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String strOptString = jSONObject.has("type") ? jSONObject.optString("type") : "";
                int iValueOf = jSONObject.has(C11902a.f67814D) ? Integer.valueOf(jSONObject.optInt(C11902a.f67814D)) : 1;
                if (!TextUtils.isEmpty(strOptString)) {
                    this.f66796f.add(new Pair<>(strOptString, iValueOf));
                }
            }
            this.f66795e = this.f66796f.size();
            this.f66797g = 0;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m64552d(String str) {
        JSONObject jSONObject = null;
        try {
            if (this.f66797g < this.f66795e) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    String str2 = (String) this.f66796f.get(this.f66797g).first;
                    int iIntValue = ((Integer) this.f66796f.get(this.f66797g).second).intValue();
                    jSONObject2.put("target", str2);
                    jSONObject2.put(C11902a.f67814D, iIntValue);
                    jSONObject2.put("index", this.f66797g);
                    jSONObject2.put("actionName", str);
                    jSONObject2.put(C11902a.f67836u, mo64538c());
                    jSONObject2.put(C11902a.f67833r, "uapp");
                    jSONObject2.put(C11902a.f67834s, "");
                    jSONObject2.put(C11902a.f67835t, "");
                    jSONObject2.put(C11902a.f67841z, this.f66792b);
                    jSONObject2.put(C11902a.f67840y, this.f66791a);
                    int iM64558i = m64558i();
                    jSONObject2.put("delay", iM64558i);
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "getNextTypeArg():: currIndex: " + this.f66797g + "; delay: " + iM64558i);
                    this.f66797g = this.f66797g + 1;
                    return jSONObject2;
                } catch (Throwable unused) {
                    jSONObject = jSONObject2;
                }
            } else {
                this.f66797g = 0;
            }
        } catch (Throwable unused2) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: e */
    public int m64554e() {
        return this.f66791a;
    }

    /* JADX INFO: renamed from: f */
    public int m64555f() {
        return this.f66792b;
    }

    /* JADX INFO: renamed from: g */
    public int m64556g() {
        return this.f66793c;
    }

    /* JADX INFO: renamed from: h */
    public int m64557h() {
        return this.f66794d;
    }

    /* JADX INFO: renamed from: i */
    public int m64558i() {
        return C11778as.m64600a(this.f66793c, this.f66794d);
    }

    /* JADX INFO: renamed from: j */
    public ArrayList<Pair<String, Integer>> m64559j() {
        return this.f66796f;
    }

    @Override // com.umeng.analytics.pro.C11761ab
    /* JADX INFO: renamed from: b */
    public String mo64535b() {
        return super.mo64535b();
    }

    @Override // com.umeng.analytics.pro.C11761ab
    /* JADX INFO: renamed from: b */
    public void mo64536b(String str) {
        super.mo64536b(str);
    }

    /* JADX INFO: renamed from: b */
    public void m64548b(int i10) {
        this.f66792b = i10;
    }

    /* JADX INFO: renamed from: c */
    public void m64549c(int i10) {
        this.f66793c = i10;
    }

    @Override // com.umeng.analytics.pro.C11761ab
    /* JADX INFO: renamed from: c */
    public String mo64538c() {
        return super.mo64538c();
    }

    /* JADX INFO: renamed from: d */
    public void m64553d(int i10) {
        this.f66794d = i10;
    }

    /* JADX INFO: renamed from: d */
    public int m64551d() {
        return this.f66795e;
    }

    @Override // com.umeng.analytics.pro.C11761ab
    /* JADX INFO: renamed from: a */
    public String mo64532a() {
        return super.mo64532a();
    }

    @Override // com.umeng.analytics.pro.C11761ab
    /* JADX INFO: renamed from: a */
    public void mo64534a(String str) {
        super.mo64534a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m64547a(int i10) {
        this.f66791a = i10;
    }

    @Override // com.umeng.analytics.pro.C11761ab, com.umeng.analytics.pro.InterfaceC11769aj
    /* JADX INFO: renamed from: a */
    public JSONObject mo64533a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectMo64533a = super.mo64533a(str, jSONObject);
        if (this.f66795e == 0) {
            return null;
        }
        if (jSONObject != null) {
            try {
                jSONObjectMo64533a.put(C11902a.f67841z, this.f66792b);
                jSONObjectMo64533a.put(C11902a.f67840y, this.f66791a);
                int iOptInt = jSONObject.optInt(C11902a.f67825j);
                if (this.f66792b == 0 && iOptInt == 202) {
                    m64546a(jSONObjectMo64533a);
                }
                if (this.f66792b == 1 && iOptInt == 304) {
                    m64546a(jSONObjectMo64533a);
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObjectMo64533a;
    }
}
