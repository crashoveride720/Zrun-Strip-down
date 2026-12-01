package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.model.DownloadHandler;
import com.baidu.tts.tools.StringTool;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.baidu.tts.r1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8092r1 extends C8130x1 {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f39204h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C8098s1.a f39205i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8092r1(C8098s1.a aVar, File file, C8104t1 c8104t1, String str) {
        super(file, c8104t1);
        this.f39205i = aVar;
        this.f39204h = str;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0099  */
    /* JADX WARN: Code duplicated, block: B:19:0x009b  */
    @Override // com.baidu.tts.AbstractC8033h4
    /* JADX INFO: renamed from: a */
    public void mo42940a(int i10, Map<String, List<String>> map, File file) {
        boolean z10;
        CopyOnWriteArraySet<DownloadHandler> copyOnWriteArraySet;
        LoggerProxy.m42870d("DownloadEngine", "2isInterrupted=" + Thread.currentThread().isInterrupted() + "--fileId=" + this.f39204h);
        if (C8098s1.this.m42930b()) {
            LoggerProxy.m42870d("ModelFileResponseHandler", "onSuccess");
            C7989b2 c7989b2 = this.f39321g.f39256a;
            c7989b2.getClass();
            LoggerProxy.m42870d("FsFileInfoFlyweight", "onDownloadSuccess");
            c7989b2.f38543d = 7;
            c7989b2.f38544e = 7;
            C7982a2 c7982a2M42838a = C7982a2.m42838a();
            c7982a2M42838a.f38509b.m42896a(c7989b2.f38540a, c7989b2.f38544e);
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = c7989b2.f38547h;
            if (copyOnWriteArraySet2 != null) {
                for (String str : copyOnWriteArraySet2) {
                    C8003d2 c8003d2M42842c = c7982a2M42838a.m42842c(str);
                    int iM42841b = c8003d2M42842c.f38680f.m42841b(c8003d2M42842c.f38676b);
                    int iM42841b2 = c8003d2M42842c.f38680f.m42841b(c8003d2M42842c.f38677c);
                    if (!StringTool.isEmpty(c8003d2M42842c.f38678d)) {
                        int iM42841b3 = c8003d2M42842c.f38680f.m42841b(c8003d2M42842c.f38678d);
                        if (iM42841b == 7 && iM42841b2 == 7 && iM42841b3 == 7) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else if (iM42841b == 7 && iM42841b2 == 7) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    LoggerProxy.m42870d("ModelFlyweight", "onFileDownloadSuccess isAllFileDownloadSuccess=" + z10);
                    if (z10 && (copyOnWriteArraySet = c8003d2M42842c.f38681g) != null) {
                        for (DownloadHandler downloadHandler : copyOnWriteArraySet) {
                            downloadHandler.updateFinish(c8003d2M42842c, (TtsError) null);
                            c8003d2M42842c.m42881a(downloadHandler);
                        }
                    }
                    c7989b2.f38547h.remove(str);
                }
            }
        }
    }

    @Override // com.baidu.tts.AbstractC8033h4
    /* JADX INFO: renamed from: a */
    public void mo42941a(int i10, Map<String, List<String>> map, Throwable th2, File file) {
        String message;
        LoggerProxy.m42870d("DownloadEngine", "1isInterrupted=" + Thread.currentThread().isInterrupted());
        if (C8098s1.this.m42930b()) {
            if (th2 != null) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    message = th2.getMessage();
                } else {
                    message = cause.getMessage();
                }
            } else {
                message = null;
            }
            LoggerProxy.m42870d("ModelFileResponseHandler", "onFailure statuscode=" + i10 + "--msg=" + message);
            TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39339I0);
            ttsErrorM42860a.setCode(i10);
            ttsErrorM42860a.setMessage("download failure");
            ttsErrorM42860a.setThrowable(th2);
            this.f39321g.m43033a(ttsErrorM42860a);
        }
    }

    @Override // com.baidu.tts.AbstractC8033h4
    /* JADX INFO: renamed from: a */
    public void mo42942a(long j10, long j11) {
        LoggerProxy.m42870d("DownloadEngine", "onProgress fileId=" + this.f39204h + "--written=" + j10);
        if (C8098s1.this.m42930b()) {
            C7989b2 c7989b2 = this.f39321g.f39256a;
            c7989b2.getClass();
            C7982a2 c7982a2M42838a = C7982a2.m42838a();
            c7989b2.f38541b = j10;
            CopyOnWriteArraySet<String> copyOnWriteArraySet = c7989b2.f38547h;
            if (copyOnWriteArraySet != null) {
                Iterator<String> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    C8003d2 c8003d2M42842c = c7982a2M42838a.m42842c(it.next());
                    CopyOnWriteArraySet<DownloadHandler> copyOnWriteArraySet2 = c8003d2M42842c.f38681g;
                    if (copyOnWriteArraySet2 != null) {
                        Iterator<DownloadHandler> it2 = copyOnWriteArraySet2.iterator();
                        while (it2.hasNext()) {
                            it2.next().updateProgress(c8003d2M42842c);
                        }
                    }
                }
            }
        }
    }
}
