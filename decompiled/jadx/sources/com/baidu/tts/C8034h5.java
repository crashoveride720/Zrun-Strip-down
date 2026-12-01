package com.baidu.tts;

import android.content.Context;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.database.FsFileInfoTable;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import com.baidu.tts.tools.CommonUtility;
import com.baidu.tts.tools.GetCUID;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.h5 */
/* JADX INFO: loaded from: classes3.dex */
public class C8034h5 {

    /* JADX INFO: renamed from: a */
    public Context f38864a;

    /* JADX INFO: renamed from: b */
    public C8065m3 f38865b;

    /* JADX INFO: renamed from: c */
    public FutureTask<Integer> f38866c;

    /* JADX INFO: renamed from: d */
    public int f38867d = 0;

    /* JADX INFO: renamed from: e */
    public int f38868e = 0;

    /* JADX INFO: renamed from: f */
    public ExecutorService f38869f = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.baidu.tts.h5$a */
    public class a implements Callable<Integer> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public Integer call() throws Exception {
            String strUrlEncoded;
            C7984a4 c7984a4 = new C7984a4();
            EnumC8137y2 enumC8137y2 = EnumC8137y2.STATISTICS_MODELLOAD_SERVER;
            String str = enumC8137y2.f39466a;
            String strM43053b = enumC8137y2.m43053b();
            String strM43052a = enumC8137y2.m43052a();
            HashMap map = new HashMap();
            map.put("Host", strM43052a);
            c7984a4.f38518f = map;
            HashMap map2 = new HashMap();
            JSONObject jSONObject = new JSONObject();
            ArrayList arrayList = (ArrayList) ((HashMap) C8034h5.this.f38865b.m43002c()).get("listId");
            if (arrayList.size() != 0) {
                C8034h5.this.f38867d = ((Integer) arrayList.get(0)).intValue();
                C8034h5.this.f38868e = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            }
            JSONArray jSONArray = new JSONArray((Collection) ((HashMap) C8034h5.this.f38865b.m43002c()).get("list"));
            try {
                jSONObject.put("deviceInfo", FsFileInfoTable.m42888a(C8034h5.this.f38864a));
                Context context = C8034h5.this.f38864a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("Cuid", GetCUID.getCUID(context));
                    jSONObject2.put("AppPackageName", context.getPackageName());
                    jSONObject2.put("SDKVersion", "3.2.7.163009b");
                    jSONObject2.put("soInfo", EmbeddedSynthesizerEngine.bdTTSGetEngineParam());
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                jSONObject.put("appinfo", jSONObject2.toString());
                jSONObject.put("methodinfo", jSONArray);
                LoggerProxy.m42870d("UploadStatistics", "StatisticsData= " + jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            map2.put("d", jSONObject.toString());
            try {
                strUrlEncoded = CommonUtility.urlEncoded(map2);
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
                strUrlEncoded = null;
            }
            C8041i5 c8041i5 = new C8041i5();
            c7984a4.m42843a(strM43053b, strUrlEncoded, "POST", c8041i5);
            int i10 = c8041i5.f38899b;
            C8034h5.this.f38869f.submit(new RunnableC8027g5(this, i10));
            if (i10 == 0) {
                C7998c4.m42861a().m42865a(str, strM43053b);
            }
            return Integer.valueOf(i10);
        }
    }

    public C8034h5(Context context) {
        this.f38864a = context;
        this.f38865b = new C8065m3(context);
    }
}
