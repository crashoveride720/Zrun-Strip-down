package com.baidu.tts.client.model;

import android.content.Context;
import com.baidu.tts.C8011e3;
import com.baidu.tts.C8065m3;
import com.baidu.tts.C8069n1;
import com.baidu.tts.C8075o1;
import com.baidu.tts.C8075o1.a;
import com.baidu.tts.C8081p1;
import com.baidu.tts.CallableC8077o3;
import com.baidu.tts.CallableC8089q3;
import com.baidu.tts.CallableC8106t3;
import com.baidu.tts.CallableC8118v3;
import com.baidu.tts.EnumC8088q2;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.StringTool;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ModelManager {

    /* JADX INFO: renamed from: a */
    public C8065m3 f38627a;
    public Context mContext;

    public ModelManager(Context context) {
        this.f38627a = new C8065m3(context);
        this.mContext = context;
        C8011e3.m42903e().setContext(context);
    }

    /* JADX INFO: renamed from: a */
    public final Conditions m42875a(AvailableConditions availableConditions) {
        Conditions conditions = new Conditions();
        LibEngineParams engineParams = getEngineParams();
        conditions.setVersion(engineParams.getVersion());
        conditions.setDomains(engineParams.getDomain());
        conditions.setLanguages(engineParams.getLanguage());
        conditions.setQualitys(engineParams.getQuality());
        if (availableConditions != null) {
            conditions.setSpeakers(availableConditions.getSpeakers());
            conditions.setGenders(availableConditions.getGenders());
        }
        return conditions;
    }

    public String checkModelsUpdate(Set<String> set) {
        int i10;
        C8065m3 c8065m3 = this.f38627a;
        c8065m3.getClass();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        if (set == null || set.size() == 0 || set.isEmpty()) {
            return "params error";
        }
        try {
            Iterator<String> it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Conditions conditions = new Conditions();
                conditions.appendId(next);
                ModelBags modelBags = c8065m3.m42995a(conditions, false).get();
                JSONArray json = modelBags.toJson();
                if (modelBags.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    if (Pattern.compile("^[0-9]+$").matcher(next).find()) {
                        jSONObject.put("id", Integer.valueOf(next));
                        jSONObject.put("needUpdate", 2);
                        jSONArray.put(jSONObject);
                    } else {
                        LoggerProxy.m42871e("GetServerModelsWork", "params error id " + next + " is not int");
                    }
                } else {
                    jSONArray2.put(json.get(0));
                }
            }
            if (jSONArray2.length() != 0) {
                c8065m3.f39025d.getClass();
                BasicHandler basicHandler = new BasicHandler(new FutureTask(new CallableC8077o3(jSONArray2)));
                basicHandler.start();
                String str = (String) basicHandler.get();
                if (str.equals("")) {
                    LoggerProxy.m42870d("GetServerModelsWork", "servers return result is empty");
                } else {
                    JSONArray jSONArray3 = new JSONArray(str);
                    for (i10 = 0; i10 < jSONArray3.length(); i10++) {
                        jSONArray.put(jSONArray3.get(i10));
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return jSONArray.toString();
    }

    public DownloadHandler download(String str, OnDownloadListener onDownloadListener) {
        DownloadHandler downloadHandler;
        C8075o1.a aVar;
        ExecutorService executorService;
        C8069n1 c8069n1 = new C8069n1();
        c8069n1.f39028a = str;
        c8069n1.f39029b = onDownloadListener;
        C8081p1 c8081p1 = this.f38627a.f39026e;
        c8081p1.getClass();
        if (StringTool.isEmpty(c8069n1.f39028a)) {
            return null;
        }
        String str2 = c8069n1.f39028a;
        synchronized (c8081p1) {
            try {
                downloadHandler = c8081p1.f39079b.get(str2);
                if (downloadHandler == null) {
                    downloadHandler = new DownloadHandler(c8081p1.f39080c);
                    c8081p1.f39079b.put(str2, downloadHandler);
                }
            } catch (Exception unused) {
                downloadHandler = null;
            }
        }
        if (downloadHandler == null) {
            return null;
        }
        downloadHandler.reset(c8069n1);
        C8075o1 c8075o1 = c8081p1.f39078a;
        synchronized (c8075o1) {
            LoggerProxy.m42870d("Downloader", "download handler=" + downloadHandler);
            aVar = c8075o1.new a(downloadHandler);
            synchronized (c8075o1) {
                try {
                    if (c8075o1.f39058d == null) {
                        c8075o1.f39058d = Executors.newSingleThreadExecutor();
                    }
                    executorService = c8075o1.f39058d;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return downloadHandler;
        }
        downloadHandler.setCheckFuture(executorService.submit(aVar));
        return downloadHandler;
    }

    public LibEngineParams getEngineParams() {
        this.f38627a.f39025d.getClass();
        return new LibEngineParams(EmbeddedSynthesizerEngine.bdTTSGetEngineParam());
    }

    public BasicHandler<ModelFileBags> getLocalModelFileInfos(Set<String> set) {
        BasicHandler<ModelFileBags> basicHandler = new BasicHandler<>(new FutureTask(new CallableC8089q3(this.f38627a.f39025d.f39310a.f39023b, set)));
        basicHandler.start();
        return basicHandler;
    }

    public BasicHandler<ModelBags> getLocalModels(Conditions conditions) {
        return this.f38627a.m42995a(conditions, false);
    }

    public BasicHandler<ModelBags> getLocalModelsAvailable(AvailableConditions availableConditions) {
        return this.f38627a.m42995a(m42875a(availableConditions), true);
    }

    public BasicHandler<ModelBags> getServerDefaultModels() {
        this.f38627a.f39025d.getClass();
        BasicHandler<ModelBags> basicHandler = new BasicHandler<>(new FutureTask(new CallableC8106t3()));
        basicHandler.start();
        return basicHandler;
    }

    public BasicHandler<ModelFileBags> getServerModelFileInfos(Set<String> set) {
        return this.f38627a.m42996a(set);
    }

    public BasicHandler<ModelBags> getServerModels(Conditions conditions) {
        this.f38627a.f39025d.getClass();
        BasicHandler<ModelBags> basicHandler = new BasicHandler<>(new FutureTask(new CallableC8118v3(conditions)));
        basicHandler.start();
        return basicHandler;
    }

    public BasicHandler<ModelBags> getServerModelsAvailable(AvailableConditions availableConditions) {
        return getServerModels(m42875a(availableConditions));
    }

    public String getSpeechExtModelFileAbsPath(String str) {
        C8065m3 c8065m3 = this.f38627a;
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        return c8065m3.m42997a("speech_ext_data_id", str);
    }

    public String getSpeechModelFileAbsPath(String str) {
        C8065m3 c8065m3 = this.f38627a;
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        return c8065m3.m42997a("speech_data_id", str);
    }

    public String getTacSubganSpeakerAttr(String str) {
        C8065m3 c8065m3 = this.f38627a;
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        Map<String, String> mapM42895a = c8065m3.f39023b.m42895a(str);
        if (mapM42895a == null || mapM42895a.isEmpty()) {
            return null;
        }
        return DataTool.getMapValue(mapM42895a, "tac_subgan_speaker_attr");
    }

    public String getTextModelFileAbsPath(String str) {
        C8065m3 c8065m3 = this.f38627a;
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        return c8065m3.m42997a("text_data_id", str);
    }

    public boolean isModelFileValid(String str) {
        return this.f38627a.m42999a(str);
    }

    public boolean isModelValid(String str) {
        return this.f38627a.m43001b(str);
    }

    public int stop() {
        C8081p1 c8081p1 = this.f38627a.f39026e;
        Iterator<DownloadHandler> it = c8081p1.f39079b.values().iterator();
        while (it.hasNext()) {
            it.next().stop();
        }
        c8081p1.f39078a.stop();
        return 0;
    }
}
