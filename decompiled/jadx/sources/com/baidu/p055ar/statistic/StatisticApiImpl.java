package com.baidu.p055ar.statistic;

import android.content.Context;
import android.os.AsyncTask;
import android.os.HandlerThread;
import com.baidu.p055ar.AsyncTaskC3225iu;
import com.baidu.p055ar.C3213ij;
import com.baidu.p055ar.C3214ik;
import com.baidu.p055ar.C3216im;
import com.baidu.p055ar.C3222ir;
import com.baidu.p055ar.C3223is;
import com.baidu.p055ar.C3224it;
import com.baidu.p055ar.C3226iv;
import com.baidu.p055ar.C3227iw;
import com.baidu.p055ar.C3230iz;
import com.baidu.p055ar.C3232ja;
import com.baidu.p055ar.HandlerC3215il;
import com.baidu.p055ar.InterfaceC3220ip;
import com.baidu.p055ar.RunnableC3221iq;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class StatisticApiImpl implements InterfaceC3220ip, AsyncTaskC3225iu.a {

    /* JADX INFO: renamed from: yO */
    private C3216im f16121yO;

    /* JADX INFO: renamed from: zv */
    private HandlerThread f16122zv;

    /* JADX INFO: renamed from: zw */
    private HandlerC3215il f16123zw;

    /* JADX INFO: renamed from: zx */
    private Thread f16124zx;

    /* JADX INFO: renamed from: zy */
    private RunnableC3221iq f16125zy;

    /* JADX INFO: renamed from: zz */
    private volatile C3224it f16126zz;

    public StatisticApiImpl(Context context, HandlerThread handlerThread) {
        this.f16121yO = new C3216im(context, "ar_stats_local.json", 100, 40);
        C3216im c3216im = new C3216im(context, "ar_stats_pfm_local.json", 200, 0);
        this.f16126zz = new C3224it(c3216im, 20, 200);
        m15152a(handlerThread, new C3214ik(context, this.f16121yO, C3230iz.f15293zA, C3232ja.m14233gd(), this.f16126zz));
        m15151a(context, c3216im);
        this.f16123zw.m14181b(1, null);
        m15153k(context);
    }

    /* JADX INFO: renamed from: a */
    private void m15151a(Context context, C3216im c3216im) {
        C3216im c3216im2 = this.f16121yO;
        this.f16125zy = new RunnableC3221iq(context, c3216im2, new C3222ir[]{new C3222ir(c3216im2, 1, new C3223is(), true), new C3226iv(c3216im, 20, new C3227iw(), false)});
        Thread thread = new Thread(this.f16125zy, "StatsLogSendThd");
        this.f16124zx = thread;
        thread.start();
    }

    /* JADX INFO: renamed from: k */
    private void m15153k(Context context) {
        new AsyncTaskC3225iu(this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, "");
    }

    public void doRelease() {
        synchronized (this) {
            try {
                HandlerThread handlerThread = this.f16122zv;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
                RunnableC3221iq runnableC3221iq = this.f16125zy;
                if (runnableC3221iq != null) {
                    runnableC3221iq.shutdown();
                }
                if (this.f16124zx != null) {
                    synchronized (this.f16121yO) {
                        try {
                            if (this.f16121yO.isEmpty()) {
                                this.f16124zx.interrupt();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        C3213ij.release();
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public boolean isAllowPerformanceEvent(String str) {
        return this.f16126zz.m14214bJ(str);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void onEvent(String str, String str2) {
        C3213ij c3213ijM14146bz = C3213ij.m14146bz(str);
        c3213ijM14146bz.m14150a("event_param", str2);
        this.f16123zw.m14181b(2, c3213ijM14146bz);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void onEventDebounce(String str, long j10, String str2) {
        C3213ij c3213ijM14146bz = C3213ij.m14146bz(str);
        c3213ijM14146bz.m14150a("_db_period", Long.valueOf(j10));
        c3213ijM14146bz.m14150a("event_param", str2);
        this.f16123zw.m14181b(6, c3213ijM14146bz);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void onEventEnd(String str) {
        this.f16123zw.m14181b(5, C3213ij.m14146bz(str));
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void onEventStart(String str) {
        this.f16123zw.m14181b(4, C3213ij.m14146bz(str));
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void onEventStatus(String str, String str2, boolean z10) {
        C3213ij c3213ijM14146bz = C3213ij.m14146bz(str);
        c3213ijM14146bz.m14150a("__stt", z10 ? "1" : "0");
        c3213ijM14146bz.m14150a("__falseev", str2);
        this.f16123zw.m14181b(3, c3213ijM14146bz);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void onPerformance(String str, JSONObject jSONObject) {
        synchronized (this.f16126zz) {
            try {
                if (this.f16126zz.m14214bJ(str)) {
                    C3213ij c3213ijM14146bz = C3213ij.m14146bz(str);
                    c3213ijM14146bz.m14150a("data", jSONObject);
                    this.f16123zw.m14181b(20, c3213ijM14146bz);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.baidu.p055ar.AsyncTaskC3225iu.a
    public void onPerformanceRequestFinished(List<String> list) {
        this.f16123zw.m14181b(21, list);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void pause() {
        this.f16123zw.m14181b(97, Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void release() {
        this.f16123zw.m14181b(99, this);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void resume() {
        this.f16123zw.m14181b(98, Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void setPubParam(String str, String str2) {
        this.f16123zw.setPubParam(str, str2);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void setPubParams(Map<String, String> map) {
        this.f16123zw.setPubParams(map);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void onEvent(String str, Map<String, String> map) {
        C3213ij c3213ijM14146bz = C3213ij.m14146bz(str);
        c3213ijM14146bz.m14157c(map);
        this.f16123zw.m14181b(2, c3213ijM14146bz);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void onEventDebounce(String str, long j10, Map<String, String> map) {
        C3213ij c3213ijM14146bz = C3213ij.m14146bz(str);
        c3213ijM14146bz.m14157c(map);
        c3213ijM14146bz.m14150a("_db_period", Long.valueOf(j10));
        this.f16123zw.m14181b(6, c3213ijM14146bz);
    }

    @Override // com.baidu.p055ar.InterfaceC3220ip
    public void onPerformance(String str, Map<String, String> map) {
        synchronized (this.f16126zz) {
            try {
                if (this.f16126zz.m14214bJ(str)) {
                    C3213ij c3213ijM14146bz = C3213ij.m14146bz(str);
                    c3213ijM14146bz.m14157c(map);
                    this.f16123zw.m14181b(20, c3213ijM14146bz);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15152a(HandlerThread handlerThread, C3214ik c3214ik) {
        HandlerThread handlerThread2;
        if (handlerThread != null) {
            this.f16122zv = handlerThread;
            if (handlerThread.getState() == Thread.State.NEW) {
                handlerThread2 = this.f16122zv;
            }
            this.f16123zw = new HandlerC3215il(this.f16122zv.getLooper(), c3214ik);
        }
        handlerThread2 = new HandlerThread("StatsEventThd", 10);
        this.f16122zv = handlerThread2;
        handlerThread2.start();
        this.f16123zw = new HandlerC3215il(this.f16122zv.getLooper(), c3214ik);
    }
}
