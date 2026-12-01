package com.baidu.platform.comapi.logstatistics;

import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.base.logstatistics.NALogStatistics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class LogStatistics {

    /* JADX INFO: renamed from: a */
    private NALogStatistics f36721a;

    /* JADX INFO: renamed from: b */
    private ArrayList<InterfaceC7616c> f36722b;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.logstatistics.LogStatistics$b */
    public static class C7611b {

        /* JADX INFO: renamed from: a */
        private static final LogStatistics f36723a = new LogStatistics();
    }

    private LogStatistics() {
        this.f36721a = null;
        this.f36722b = new ArrayList<>();
        m40667b();
    }

    /* JADX INFO: renamed from: b */
    private boolean m40667b() {
        if (this.f36721a != null) {
            return true;
        }
        this.f36721a = new NALogStatistics();
        return true;
    }

    public static LogStatistics getInstance() {
        return C7611b.f36723a;
    }

    public static void onAddLog(int i10, int i11, String str, String str2) {
        getInstance().m40671a(new C7615b(i10, i11, str, str2));
    }

    /* JADX INFO: renamed from: a */
    public void m40669a(int i10, int i11, String str, Map<String, Object> map) {
        String json;
        if (map == null || map.size() <= 0) {
            json = null;
        } else {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.object();
            for (String str2 : map.keySet()) {
                Object obj = map.get(str2);
                if (obj != null) {
                    jsonBuilder.key(str2).value(obj);
                }
            }
            jsonBuilder.endObject();
            json = jsonBuilder.getJson();
        }
        m40670a(i10, i11, str, json);
    }

    /* JADX INFO: renamed from: a */
    public void m40668a() {
        NALogStatistics nALogStatistics = this.f36721a;
        if (nALogStatistics != null) {
            nALogStatistics.dispose();
            this.f36721a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40670a(int i10, int i11, String str, String str2) {
        if (this.f36721a == null) {
            return false;
        }
        if (JNIInitializer.isDebug() || JNIInitializer.isBaseLineRelease()) {
            m40671a(new C7615b(i10, i11, str, str2));
        }
        return this.f36721a.m42466a(i10, i11, SysOSUtil.getInstance().getNetType(), str, str2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40671a(C7615b c7615b) {
        ArrayList<InterfaceC7616c> arrayList = this.f36722b;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<InterfaceC7616c> it = this.f36722b.iterator();
        while (it.hasNext()) {
            it.next().m40674a(c7615b);
        }
        return false;
    }
}
