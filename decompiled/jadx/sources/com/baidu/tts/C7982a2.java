package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.DataTool;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.baidu.tts.a2 */
/* JADX INFO: loaded from: classes3.dex */
public class C7982a2 {

    /* JADX INFO: renamed from: c */
    public static volatile C7982a2 f38507c;

    /* JADX INFO: renamed from: a */
    public C8010e2 f38508a = C8010e2.m42900a();

    /* JADX INFO: renamed from: b */
    public C8009e1 f38509b;

    /* JADX INFO: renamed from: a */
    public void m42840a(String str, String str2) {
        C8010e2 c8010e2 = this.f38508a;
        C7996c2 c7996c2M42902b = c8010e2.m42902b(str);
        C7989b2 c7989b2M42901a = c7996c2M42902b != null ? c8010e2.m42901a(c7996c2M42902b.m42855a()) : null;
        if (c7989b2M42901a != null) {
            boolean zIsSetEmpty = DataTool.isSetEmpty(c7989b2M42901a.f38547h);
            LoggerProxy.m42870d("FsFileInfoFlyweight", "unregisterObserver 1isEmpty=" + zIsSetEmpty);
            if (zIsSetEmpty) {
                return;
            }
            c7989b2M42901a.f38547h.remove(str2);
            boolean zIsSetEmpty2 = DataTool.isSetEmpty(c7989b2M42901a.f38547h);
            LoggerProxy.m42870d("FsFileInfoFlyweight", "unregisterObserver 2isEmpty=" + zIsSetEmpty2);
            if (!zIsSetEmpty2 || c7989b2M42901a.f38546g == null) {
                return;
            }
            LoggerProxy.m42870d("FsFileInfoFlyweight", "unregisterObserver stop");
            C8116v1 c8116v1 = c7989b2M42901a.f38546g;
            c8116v1.getClass();
            LoggerProxy.m42870d("EngineDownloadHandler", "before stop");
            try {
                StringBuilder sb2 = new StringBuilder("stop fileId=");
                C7989b2 c7989b2 = c8116v1.f39293b.f39227a.f39256a;
                sb2.append(c7989b2 != null ? c7989b2.f38545f : null);
                LoggerProxy.m42870d("EngineDownloadHandler", sb2.toString());
            } catch (Exception unused) {
            }
            Future<Void> future = c8116v1.f39292a;
            if (future != null) {
                LoggerProxy.m42870d("EngineDownloadHandler", "unDone = " + future.cancel(true));
            }
            LoggerProxy.m42870d("EngineDownloadHandler", "after stop");
            c7989b2M42901a.f38546g = null;
            if (c7989b2M42901a.f38543d == 4 || c7989b2M42901a.f38543d == 5) {
                c7989b2M42901a.f38543d = 8;
                c7989b2M42901a.f38544e = 8;
                m42838a().f38509b.m42896a(c7989b2M42901a.f38540a, c7989b2M42901a.f38544e);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m42841b(String str) {
        C8010e2 c8010e2 = this.f38508a;
        C7996c2 c7996c2M42902b = c8010e2.m42902b(str);
        return (c7996c2M42902b != null ? c8010e2.m42901a(c7996c2M42902b.m42855a()) : null).f38543d;
    }

    /* JADX INFO: renamed from: c */
    public C8003d2 m42842c(String str) {
        C8010e2 c8010e2 = this.f38508a;
        c8010e2.getClass();
        try {
            C8003d2 c8003d2 = new C8003d2(str);
            C8003d2 c8003d2PutIfAbsent = c8010e2.f38754a.putIfAbsent(str, c8003d2);
            return c8003d2PutIfAbsent == null ? c8003d2 : c8003d2PutIfAbsent;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public long m42839a(String str) {
        C8010e2 c8010e2 = this.f38508a;
        C7996c2 c7996c2M42902b = c8010e2.m42902b(str);
        return (c7996c2M42902b != null ? c8010e2.m42901a(c7996c2M42902b.m42855a()) : null).f38541b;
    }

    /* JADX INFO: renamed from: a */
    public static C7982a2 m42838a() {
        if (f38507c == null) {
            synchronized (C7982a2.class) {
                try {
                    if (f38507c == null) {
                        f38507c = new C7982a2();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38507c;
    }
}
