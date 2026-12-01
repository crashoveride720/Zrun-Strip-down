package com.baidu.navisdk.comapi.statistics;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4692h;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4592c {

    /* JADX INFO: renamed from: e */
    private long f21949e;

    /* JADX INFO: renamed from: a */
    private List<InterfaceC7339m> f21945a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private List<InterfaceC7339m> f21946b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private boolean f21947c = false;

    /* JADX INFO: renamed from: d */
    private int f21948d = 0;

    /* JADX INFO: renamed from: f */
    private UUID f21950f = UUID.randomUUID();

    /* JADX INFO: renamed from: d */
    private void m20562d(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            try {
                C7294v.m38312a(list.get(i10));
            } catch (IOException e10) {
                if (LogUtil.LOGGABLE) {
                    e10.printStackTrace();
                    LogUtil.printException("Statistics_NaviStatHelper", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m20564e(List<InterfaceC7339m> list) {
        boolean z10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics_NaviStatHelper", "pushStatisticsToService->");
        }
        if (list == null || list.size() == 0) {
            LogUtil.m37974e("Statistics_NaviStatHelper", "push params is null");
            return false;
        }
        this.f21948d = 0;
        ArrayList<InterfaceC7339m> arrayList = new ArrayList();
        if (this.f21945a.isEmpty()) {
            m20573b(this.f21945a);
            this.f21945a.add(new C7336j("isSession", "0"));
        }
        m20569a(this.f21946b);
        List<InterfaceC7339m> list2 = this.f21946b;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        arrayList.addAll(this.f21945a);
        arrayList.addAll(list);
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        HashMap<String, String> mapM38542a = C7329c.m38542a(arrayList);
        LogUtil.m37974e("Statistics_NaviStatHelper", "pushStatisticsToService-> postMethodParams=" + mapM38542a);
        LogUtil.m37974e("Statistics_NaviStatHelper", "STAT_URL = " + C7326b.m38528d().m38534b("NaviStat"));
        C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("NaviStat"), mapM38542a, new b(), c7331e);
        int i10 = this.f21948d;
        if ((i10 == 200 || i10 == -1) && (z10 = LogUtil.LOGGABLE) && z10) {
            StringBuilder sb2 = new StringBuilder("重要统计项上传成功");
            for (InterfaceC7339m interfaceC7339m : arrayList) {
                sb2.append(interfaceC7339m.mo38582a());
                sb2.append(SystemInfoUtil.COLON);
                sb2.append(interfaceC7339m.mo38583b());
                sb2.append(" ");
            }
            LogUtil.m37974e("Statistics_NaviStatHelper", sb2.toString());
        }
        int i11 = this.f21948d;
        if (i11 == 200 || i11 == -1) {
            m20565f(list);
        }
        int i12 = this.f21948d;
        return i12 == 200 || i12 == -1;
    }

    /* JADX INFO: renamed from: f */
    private void m20565f(List<InterfaceC7339m> list) {
        boolean z10 = LogUtil.LOGGABLE;
    }

    /* JADX INFO: renamed from: a */
    public void m20568a(C4594e c4594e) {
        if (c4594e.m20584d() > 0) {
            if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Statistics_NaviStatHelper", "pushSession->无网，统计上报失败!");
                    return;
                }
                return;
            }
            List<String> arrayList = new ArrayList<>();
            List<String> arrayList2 = new ArrayList<>();
            int i10 = 0;
            for (C4596g c4596g : c4594e.m20583c()) {
                String strM20625d = c4596g.m20625d();
                String str = C7261e0.m38065k() + C4666b.m21053f();
                if (strM20625d.equals(str)) {
                    int iM38222b = C7283p0.m38222b(c4596g.m20623c());
                    int iM20525d = C4591b.m20535f().mo20539a().m20525d();
                    if (i10 + iM38222b >= iM20525d) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("Statistics_NaviStatHelper", "pushSession ,上报内容超过最大限制" + iM20525d + "KB,立即上报");
                        }
                        if (m20577c(arrayList2)) {
                            m20562d(arrayList);
                        }
                        arrayList.clear();
                        arrayList2.clear();
                        i10 = 0;
                    }
                    arrayList.add(c4596g.m20617a());
                    arrayList2.add(c4596g.m20623c());
                    i10 += iM38222b;
                } else {
                    boolean zM20571a = m20571a(c4596g.m20623c(), strM20625d);
                    LogUtil.m37974e("Statistics_NaviStatHelper", " 当前地图版本 : " + str + " 统计项记录版本 ：" + strM20625d + " pushSession，发现不同版本统计，单条发送 :" + zM20571a);
                    StringBuilder sb2 = new StringBuilder("当前统计项 :");
                    sb2.append(c4596g.m20623c());
                    LogUtil.m37974e("Statistics_NaviStatHelper", sb2.toString());
                    if (zM20571a) {
                        List<String> arrayList3 = new ArrayList<>();
                        arrayList3.add(c4596g.m20617a());
                        m20562d(arrayList3);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            boolean zM20577c = m20577c(arrayList2);
            LogUtil.m37974e("Statistics_NaviStatHelper", "pushSession，上报剩余历史统计 result :" + zM20577c);
            if (zM20577c) {
                m20562d(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m20573b(List<InterfaceC7339m> list) {
        LogUtil.m37974e("Statistics_NaviStatHelper", "initStatParamsPrefix start");
        list.add(new C7336j("sv", C7261e0.m38065k() + C4666b.m21053f()));
        list.add(new C7336j(C11807bt.f67116x, AnalyticsConstants.SDK_TYPE));
        list.add(new C7336j("ov", C7261e0.f34692b));
        list.add(new C7336j("pcn", C7261e0.m38058g()));
        list.add(new C7336j("ch", C7261e0.m38052d()));
        list.add(new C7336j("mb", C7261e0.f34691a));
        list.add(new C7336j("cuid", C7261e0.m38054e()));
        list.add(new C7336j("brand", C7261e0.m38049b()));
        list.add(new C7336j("traceid", this.f21950f.toString()));
        if (!C4820j.m21710e()) {
            list.add(new C7336j("sdkver", C4820j.m21707b()));
        }
        LogUtil.m37974e("Statistics_NaviStatHelper", "initStatParamsPrefix end " + list.size());
    }

    /* JADX INFO: renamed from: c */
    public void m20576c(String str) {
        HashMap<String, String> mapM20567a = m20567a(str);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics_NaviStatHelper", "uploadHistoryStatistics ,上报" + str + "文件，共" + mapM20567a.size() + "条历史统计");
        }
        List<String> arrayList = new ArrayList<>();
        List<String> arrayList2 = new ArrayList<>();
        if (mapM20567a.size() > 0) {
            int iM20525d = C4591b.m20535f().mo20539a().m20525d();
            int i10 = 0;
            for (Map.Entry<String, String> entry : mapM20567a.entrySet()) {
                String value = entry.getValue();
                String key = entry.getKey();
                try {
                    JSONObject jSONObject = new JSONObject(value);
                    String str2 = C7261e0.m38065k() + C4666b.m21053f();
                    String strOptString = jSONObject.optString("compare_sv", str2);
                    if (strOptString.equals(str2)) {
                        int iM38222b = C7283p0.m38222b(value);
                        if (i10 + iM38222b >= iM20525d) {
                            boolean zM20577c = m20577c(arrayList);
                            LogUtil.m37974e("Statistics_NaviStatHelper", "uploadHistoryStatistics ,上报内容超过最大限制" + iM20525d + "KB,立即上报！result :" + zM20577c);
                            if (zM20577c) {
                                m20562d(arrayList2);
                            }
                            arrayList.clear();
                            arrayList2.clear();
                            i10 = 0;
                        }
                        arrayList.add(value);
                        arrayList2.add(key);
                        i10 += iM38222b;
                    } else {
                        boolean zM20571a = m20571a(value, strOptString);
                        LogUtil.m37974e("Statistics_NaviStatHelper", "uploadHistoryStatistics 当前地图版本 : " + str2 + " 统计项记录版本 ：" + strOptString + " uploadHistoryStatistics，发现不同版本统计，单条发送 :" + zM20571a);
                        StringBuilder sb2 = new StringBuilder("当前统计项 :");
                        sb2.append(value);
                        LogUtil.m37974e("Statistics_NaviStatHelper", sb2.toString());
                        if (zM20571a) {
                            List<String> arrayList3 = new ArrayList<>();
                            arrayList3.add(key);
                            m20562d(arrayList3);
                        }
                    }
                } catch (JSONException unused) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("Statistics_NaviStatHelper", "uploadHistoryStatistics->" + key + "不是json格式，删除！, statStr=" + value);
                    }
                    try {
                        C7294v.m38312a(key);
                    } catch (IOException e10) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.printException("Statistics_NaviStatHelper", e10);
                            e10.printStackTrace();
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zM20577c2 = m20577c(arrayList);
            LogUtil.m37974e("Statistics_NaviStatHelper", "uploadHistoryStatistics，上报剩余历史统计 result :" + zM20577c2);
            if (zM20577c2) {
                m20562d(arrayList2);
            }
            arrayList.clear();
            arrayList2.clear();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.c$a */
    public class a extends AbstractC7333g {
        public a() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            LogUtil.m37974e("Statistics_NaviStatHelper", "onSuccess().statusCode=" + i10);
            C4592c.this.f21948d = i10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("Statistics_NaviStatHelper", "onFailure().statusCode=" + i10);
            C4592c.this.f21948d = i10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.c$b */
    public class b extends AbstractC7333g {
        public b() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            LogUtil.m37974e("Statistics_NaviStatHelper", "onSuccess().statusCode=" + i10);
            C4592c.this.f21948d = i10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("Statistics_NaviStatHelper", "onFailure().statusCode=" + i10);
            C4592c.this.f21948d = i10;
        }
    }

    /* JADX INFO: renamed from: d */
    private int m20560d() {
        InterfaceC4692h interfaceC4692hM21153c = C4678c.m21147p().m21153c();
        return (interfaceC4692hM21153c == null || !interfaceC4692hM21153c.mo21186i()) ? 0 : 1;
    }

    /* JADX INFO: renamed from: d */
    private void m20561d(String str) {
        try {
            C7294v.m38312a(str);
        } catch (IOException e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("Statistics_NaviStatHelper", e10);
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m20572b() {
        if (this.f21947c) {
            return;
        }
        this.f21949e = System.currentTimeMillis();
        this.f21947c = true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m20574b(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return m20577c(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public boolean m20575b(List<String> list, String str) {
        if (!this.f21947c) {
            m20572b();
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList.set(i10, m20563e((String) arrayList.get(i10)));
            arrayList2.add(new C7336j("item" + String.valueOf(i10), (String) arrayList.get(i10)));
        }
        LogUtil.m37974e("Statistics_NaviStatHelper", "pushStatistics pushList = " + arrayList2);
        return m20559c(arrayList2, str);
    }

    /* JADX INFO: renamed from: e */
    private String m20563e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.remove("compare_sv");
            return jSONObject.toString();
        } catch (Exception e10) {
            if (!LogUtil.LOGGABLE) {
                return "";
            }
            e10.printStackTrace();
            LogUtil.printException("Statistics_NaviStatHelper", e10);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20570a(List<InterfaceC7339m> list, String str) {
        LogUtil.m37974e("Statistics_NaviStatHelper", "initStatParamsPrefix start");
        list.add(new C7336j("sv", str));
        list.add(new C7336j(C11807bt.f67116x, AnalyticsConstants.SDK_TYPE));
        list.add(new C7336j("ov", C7261e0.f34692b));
        list.add(new C7336j("pcn", C7261e0.m38058g()));
        list.add(new C7336j("ch", C7261e0.m38052d()));
        list.add(new C7336j("mb", C7261e0.f34691a));
        list.add(new C7336j("cuid", C7261e0.m38054e()));
        list.add(new C7336j("brand", C7261e0.m38049b()));
        list.add(new C7336j("traceid", this.f21950f.toString()));
        if (!C4820j.m21710e()) {
            list.add(new C7336j("sdkver", C4820j.m21707b()));
        }
        LogUtil.m37974e("Statistics_NaviStatHelper", "initStatParamsPrefix end " + list.size());
    }

    /* JADX INFO: renamed from: a */
    public void m20569a(List<InterfaceC7339m> list) {
        if (list == null) {
            return;
        }
        list.clear();
        list.add(new C7336j("area", m20560d() + ""));
        list.add(new C7336j("cityid", m20558c() + ""));
    }

    /* JADX INFO: renamed from: a */
    public HashMap<String, String> m20567a(String str) throws Throwable {
        HashMap<String, String> map = new HashMap<>();
        File file = new File(str);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    long jLastModified = file2.lastModified();
                    if (!file2.isDirectory() && jLastModified <= this.f21949e) {
                        long length = file2.length();
                        if (length > 0 && length <= 512000) {
                            String strM38317d = C7294v.m38317d(file2.getAbsolutePath());
                            if (!C7283p0.m38228d(strM38317d)) {
                                map.put(file2.getAbsolutePath(), strM38317d);
                            }
                        } else {
                            String absolutePath = file2.getAbsolutePath();
                            m20561d(absolutePath);
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e("Statistics_NaviStatHelper", "getHistoryStateListFromLocal->删除异常文件:" + absolutePath);
                            }
                        }
                    }
                }
            } else if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Statistics_NaviStatHelper", "getHistoryStateListFromLocal->files == null");
                return map;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public boolean m20571a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return m20575b(arrayList, str2);
    }

    /* JADX INFO: renamed from: a */
    public String m20566a() {
        return C7285q0.m38240j().m38245b() + "/Statistics";
    }

    /* JADX INFO: renamed from: c */
    private boolean m20559c(List<InterfaceC7339m> list, String str) {
        boolean z10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics_NaviStatHelper", "pushStatisticsToService->");
        }
        if (list != null && list.size() != 0) {
            this.f21948d = 0;
            ArrayList<InterfaceC7339m> arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            m20570a(arrayList2, str);
            arrayList2.add(new C7336j("isSession", "0"));
            m20569a(this.f21946b);
            List<InterfaceC7339m> list2 = this.f21946b;
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            arrayList.addAll(arrayList2);
            arrayList.addAll(list);
            C7331e c7331e = new C7331e();
            c7331e.f35023a = false;
            HashMap<String, String> mapM38542a = C7329c.m38542a(arrayList);
            LogUtil.m37974e("Statistics_NaviStatHelper", "pushStatisticsToService-> postMethodParams=" + mapM38542a);
            LogUtil.m37974e("Statistics_NaviStatHelper", "STAT_URL = " + C7326b.m38528d().m38534b("NaviStat"));
            C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("NaviStat"), mapM38542a, new a(), c7331e);
            int i10 = this.f21948d;
            if ((i10 == 200 || i10 == -1) && (z10 = LogUtil.LOGGABLE) && z10) {
                StringBuilder sb2 = new StringBuilder("重要统计项上传成功");
                for (InterfaceC7339m interfaceC7339m : arrayList) {
                    sb2.append(interfaceC7339m.mo38582a());
                    sb2.append(SystemInfoUtil.COLON);
                    sb2.append(interfaceC7339m.mo38583b());
                    sb2.append(" ");
                }
                LogUtil.m37974e("Statistics_NaviStatHelper", sb2.toString());
            }
            int i11 = this.f21948d;
            if (i11 == 200 || i11 == -1) {
                m20565f(list);
            }
            int i12 = this.f21948d;
            return i12 == 200 || i12 == -1;
        }
        LogUtil.m37974e("Statistics_NaviStatHelper", "push params is null");
        return false;
    }

    /* JADX INFO: renamed from: c */
    private int m20558c() {
        return C4666b.m20968F();
    }

    /* JADX INFO: renamed from: c */
    public boolean m20577c(List<String> list) {
        if (!this.f21947c) {
            m20572b();
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList.set(i10, m20563e((String) arrayList.get(i10)));
            arrayList2.add(new C7336j("item" + String.valueOf(i10), (String) arrayList.get(i10)));
        }
        return m20564e(arrayList2);
    }
}
