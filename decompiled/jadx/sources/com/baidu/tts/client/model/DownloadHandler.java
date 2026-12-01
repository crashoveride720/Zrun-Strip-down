package com.baidu.tts.client.model;

import com.baidu.tts.C7982a2;
import com.baidu.tts.C8003d2;
import com.baidu.tts.C8010e2;
import com.baidu.tts.C8063m1;
import com.baidu.tts.C8065m3;
import com.baidu.tts.C8069n1;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.StringTool;
import java.util.UUID;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadHandler {
    public static final int DOWNLOAD_SUCCESS = 0;

    /* JADX INFO: renamed from: a */
    public C8069n1 f38591a;

    /* JADX INFO: renamed from: b */
    public Future<C8063m1> f38592b;

    /* JADX INFO: renamed from: c */
    public TtsError f38593c;

    /* JADX INFO: renamed from: f */
    public C8065m3 f38596f;

    /* JADX INFO: renamed from: d */
    public C7982a2 f38594d = C7982a2.m42838a();

    /* JADX INFO: renamed from: e */
    public volatile boolean f38595e = false;

    /* JADX INFO: renamed from: g */
    public RecordData f38597g = null;

    /* JADX INFO: renamed from: h */
    public String f38598h = UUID.randomUUID().toString();

    public DownloadHandler(C8065m3 c8065m3) {
        this.f38596f = c8065m3;
    }

    public C8069n1 getDownloadParams() {
        return this.f38591a;
    }

    public int getErrorCode(TtsError ttsError) {
        if (ttsError != null) {
            return ttsError.getDetailCode();
        }
        return 0;
    }

    public String getErrorMessage(TtsError ttsError) {
        if (ttsError != null) {
            return ttsError.getDetailMessage();
        }
        return null;
    }

    public String getModelId() {
        return this.f38591a.f39028a;
    }

    public TtsError getTtsError() {
        return this.f38593c;
    }

    public synchronized void reset() {
        LoggerProxy.m42870d("DownloadHandler", "reset");
        this.f38595e = false;
    }

    public void setCheckFuture(Future<C8063m1> future) {
        this.f38592b = future;
    }

    public void setDownloadParams(C8069n1 c8069n1) {
        this.f38591a = c8069n1;
    }

    public void setTtsError(TtsError ttsError) {
        this.f38593c = ttsError;
    }

    public synchronized void stop() {
        C8003d2 c8003d2;
        try {
            LoggerProxy.m42870d("DownloadHandler", "stop");
            this.f38595e = true;
            Future<C8063m1> future = this.f38592b;
            if (future != null) {
                future.cancel(true);
                this.f38592b = null;
            }
            C8010e2 c8010e2 = this.f38594d.f38508a;
            c8010e2.getClass();
            String modelId = getModelId();
            try {
                c8003d2 = new C8003d2(modelId);
                C8003d2 c8003d2PutIfAbsent = c8010e2.f38754a.putIfAbsent(modelId, c8003d2);
                if (c8003d2PutIfAbsent != null) {
                    c8003d2 = c8003d2PutIfAbsent;
                }
            } catch (Exception unused) {
                c8003d2 = null;
            }
            c8003d2.m42881a(this);
            this.f38591a.f39029b = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void updateFinish(String str, TtsError ttsError) {
        setTtsError(ttsError);
        int errorCode = getErrorCode();
        if (Statistics.isStatistics) {
            this.f38597g.setEndInfo(this.f38598h, str, errorCode, System.currentTimeMillis() + "");
        }
        OnDownloadListener onDownloadListener = this.f38591a.f39029b;
        if (onDownloadListener != null) {
            synchronized (this) {
                try {
                    if (!this.f38595e) {
                        onDownloadListener.onFinish(str, errorCode);
                        this.f38591a.f39029b = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (this) {
            try {
                if (Statistics.isStatistics) {
                    this.f38597g.setEndInfo(this.f38598h, str, errorCode, System.currentTimeMillis() + "");
                }
                if (Statistics.isStatistics) {
                    LoggerProxy.m42870d("DownloadHandler", " statistics ret=" + new Statistics(this.f38596f.f39022a).start());
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void updateProgress(C8003d2 c8003d2) {
        long jM42839a = c8003d2.f38680f.m42839a(c8003d2.f38676b) + c8003d2.f38680f.m42839a(c8003d2.f38677c) + (!StringTool.isEmpty(c8003d2.f38678d) ? c8003d2.f38680f.m42839a(c8003d2.f38678d) : 0L);
        c8003d2.m42884b();
        long j10 = c8003d2.f38679e;
        String str = c8003d2.f38675a;
        OnDownloadListener onDownloadListener = this.f38591a.f39029b;
        if (onDownloadListener != null) {
            synchronized (this) {
                try {
                    if (!this.f38595e) {
                        onDownloadListener.onProgress(str, jM42839a, j10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void updateStart(C8003d2 c8003d2) {
        String str = c8003d2.f38675a;
        this.f38597g = new RecordData(this.f38596f);
        synchronized (this) {
            try {
                if (Statistics.isStatistics) {
                    this.f38597g.setStartInfo(this.f38598h, str, System.currentTimeMillis() + "");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        OnDownloadListener onDownloadListener = this.f38591a.f39029b;
        if (onDownloadListener != null) {
            synchronized (this) {
                try {
                    if (!this.f38595e) {
                        onDownloadListener.onStart(str);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public int getErrorCode() {
        return getErrorCode(this.f38593c);
    }

    public String getErrorMessage() {
        return getErrorMessage(this.f38593c);
    }

    public void reset(C8069n1 c8069n1) {
        setDownloadParams(c8069n1);
        reset();
    }

    public void updateFinish(C8003d2 c8003d2, TtsError ttsError) {
        updateFinish(c8003d2.f38675a, ttsError);
    }
}
