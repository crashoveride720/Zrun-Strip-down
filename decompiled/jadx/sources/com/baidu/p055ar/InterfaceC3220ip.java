package com.baidu.p055ar;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.ip */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3220ip {
    boolean isAllowPerformanceEvent(String str);

    void onEvent(String str, String str2);

    void onEvent(String str, Map<String, String> map);

    void onEventDebounce(String str, long j10, String str2);

    void onEventDebounce(String str, long j10, Map<String, String> map);

    void onEventEnd(String str);

    void onEventStart(String str);

    void onEventStatus(String str, String str2, boolean z10);

    void onPerformance(String str, Map<String, String> map);

    void onPerformance(String str, JSONObject jSONObject);

    void pause();

    void release();

    void resume();

    void setPubParam(String str, String str2);

    void setPubParams(Map<String, String> map);
}
