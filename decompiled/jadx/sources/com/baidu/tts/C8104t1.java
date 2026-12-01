package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.model.DownloadHandler;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.baidu.tts.t1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8104t1 {

    /* JADX INFO: renamed from: a */
    public C7989b2 f39256a;

    /* JADX INFO: renamed from: a */
    public void m43033a(TtsError ttsError) {
        C7989b2 c7989b2 = this.f39256a;
        c7989b2.getClass();
        LoggerProxy.m42870d("FsFileInfoFlyweight", "onDownloadFailure");
        c7989b2.f38543d = 8;
        c7989b2.f38544e = 8;
        C7982a2 c7982a2M42838a = C7982a2.m42838a();
        c7982a2M42838a.f38509b.m42896a(c7989b2.f38540a, c7989b2.f38544e);
        CopyOnWriteArraySet<String> copyOnWriteArraySet = c7989b2.f38547h;
        if (copyOnWriteArraySet != null) {
            for (String str : copyOnWriteArraySet) {
                C8003d2 c8003d2M42842c = c7982a2M42838a.m42842c(str);
                c8003d2M42842c.getClass();
                LoggerProxy.m42870d("ModelFlyweight", "onFileDownloadFailure");
                CopyOnWriteArraySet<DownloadHandler> copyOnWriteArraySet2 = c8003d2M42842c.f38681g;
                if (copyOnWriteArraySet2 != null) {
                    for (DownloadHandler downloadHandler : copyOnWriteArraySet2) {
                        downloadHandler.updateFinish(c8003d2M42842c, ttsError);
                        c8003d2M42842c.m42881a(downloadHandler);
                    }
                }
                c7989b2.f38547h.remove(str);
            }
        }
    }
}
