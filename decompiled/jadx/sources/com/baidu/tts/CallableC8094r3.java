package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.model.Conditions;
import com.baidu.tts.client.model.ModelBags;
import com.baidu.tts.client.model.ModelInfo;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.SqlTool;
import com.baidu.tts.tools.StringTool;
import com.umeng.analytics.pro.C11807bt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.baidu.tts.r3 */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC8094r3 implements Callable<ModelBags> {

    /* JADX INFO: renamed from: a */
    public Conditions f39210a;

    /* JADX INFO: renamed from: b */
    public C8009e1 f39211b;

    /* JADX INFO: renamed from: c */
    public C8065m3 f39212c;

    /* JADX INFO: renamed from: d */
    public boolean f39213d;

    public CallableC8094r3(C8009e1 c8009e1, Conditions conditions, C8065m3 c8065m3, boolean z10) {
        this.f39210a = conditions;
        this.f39211b = c8009e1;
        this.f39212c = c8065m3;
        this.f39213d = z10;
    }

    @Override // java.util.concurrent.Callable
    public ModelBags call() throws Exception {
        String[] strArr;
        String str;
        List<Map<String, String>> listM42894a;
        C8009e1 c8009e1 = this.f39211b;
        Conditions conditions = this.f39210a;
        c8009e1.getClass();
        String version = conditions.getVersion();
        if (StringTool.isEmpty(version)) {
            strArr = null;
            str = null;
        } else {
            strArr = new String[]{version, version};
            str = "version_min <= ? and version_max >= ?";
        }
        String[] domainArray = conditions.getDomainArray();
        String[] languageArray = conditions.getLanguageArray();
        String[] qualityArray = conditions.getQualityArray();
        String[] genderArray = conditions.getGenderArray();
        String[] speakerArray = conditions.getSpeakerArray();
        String[] modelIdsArray = conditions.getModelIdsArray();
        String strBuildConditions = SqlTool.buildConditions("and", str, SqlTool.buildInCondition("domain", domainArray), SqlTool.buildInCondition(C11807bt.f67003N, languageArray), SqlTool.buildInCondition("quality", qualityArray), SqlTool.buildInCondition("gender", genderArray), SqlTool.buildInCondition(TtsStatsUploadBag.KEY_SPEAKER, speakerArray), SqlTool.buildInCondition("id", modelIdsArray));
        if (StringTool.isEmpty(strBuildConditions)) {
            listM42894a = null;
        } else {
            listM42894a = c8009e1.m42894a("select * from speechModel where " + strBuildConditions, DataTool.connect(strArr, domainArray, languageArray, qualityArray, genderArray, speakerArray, modelIdsArray));
        }
        ModelBags modelBags = new ModelBags();
        modelBags.setList(listM42894a);
        if (this.f39213d) {
            Iterator<ModelInfo> it = modelBags.getModelInfos().iterator();
            while (it.hasNext()) {
                if (!this.f39212c.m43001b(it.next().getServerId())) {
                    it.remove();
                }
            }
        }
        LoggerProxy.m42870d("GetLocalModelsWork", "GetLocalModels " + modelBags.toJson().toString() + ", condition " + this.f39210a.getJSONConditions().toString());
        return modelBags;
    }
}
