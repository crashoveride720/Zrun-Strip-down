package com.baidu.platform.comapi.logstatistics;

import com.baidu.p055ar.auth.FeatureCodes;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class LogUsrActStatistics extends C7614a {

    /* JADX INFO: renamed from: com.baidu.platform.comapi.logstatistics.LogUsrActStatistics$b */
    public static class C7613b {

        /* JADX INFO: renamed from: a */
        private static final LogUsrActStatistics f36724a = new LogUsrActStatistics();
    }

    public static LogUsrActStatistics getInstance() {
        return C7613b.f36724a;
    }

    public void addLogWithLowLevel(String str, String str2, String str3, Map<String, Object> map) {
        LogStatistics.getInstance().m40669a(FeatureCodes.FACE, 1, appendLogTag(str, str2, str3), map);
    }

    private LogUsrActStatistics() {
    }
}
