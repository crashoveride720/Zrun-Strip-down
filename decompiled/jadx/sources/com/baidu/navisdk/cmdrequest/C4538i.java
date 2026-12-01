package com.baidu.navisdk.cmdrequest;

import android.os.Handler;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4538i {

    /* JADX INFO: renamed from: a */
    public String f21744a;

    /* JADX INFO: renamed from: b */
    public Class<? extends AbstractC4525a> f21745b;

    /* JADX INFO: renamed from: c */
    public int f21746c;

    /* JADX INFO: renamed from: d */
    public HashMap<String, Object> f21747d;

    /* JADX INFO: renamed from: e */
    public Handler f21748e;

    /* JADX INFO: renamed from: f */
    public boolean f21749f;

    /* JADX INFO: renamed from: g */
    public int f21750g;

    /* JADX INFO: renamed from: h */
    public int f21751h;

    /* JADX INFO: renamed from: i */
    public int f21752i;

    /* JADX INFO: renamed from: j */
    public int f21753j;

    /* JADX INFO: renamed from: k */
    public String f21754k;

    /* JADX INFO: renamed from: l */
    public C4526b.d f21755l;

    /* JADX INFO: renamed from: m */
    public Object f21756m;

    public C4538i(String str, int i10, Handler handler, int i11, int i12) {
        this.f21747d = new HashMap<>();
        this.f21749f = false;
        this.f21752i = 1;
        this.f21753j = 0;
        this.f21744a = str;
        this.f21746c = i10;
        this.f21748e = handler;
        this.f21750g = i11;
        this.f21751h = i12;
        if (handler != null) {
            this.f21754k = handler.getClass().getName();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20100a(Object obj) {
        this.f21756m = obj;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReqData{mCmd='");
        sb2.append(this.f21744a);
        sb2.append("', mHandleClass=");
        sb2.append(this.f21745b);
        sb2.append(", mSubSystem=");
        sb2.append(this.f21746c);
        sb2.append(", mTag='");
        sb2.append(this.f21754k);
        sb2.append(", mHandler='");
        sb2.append(this.f21748e);
        sb2.append(", mHandlerMsgWhat=");
        sb2.append(this.f21750g);
        sb2.append(", mTimeout=");
        sb2.append(this.f21751h);
        sb2.append(", mRetryTimes=");
        sb2.append(this.f21752i);
        sb2.append(", mRetryIntervals=");
        sb2.append(this.f21753j);
        sb2.append(", mParams=");
        HashMap<String, Object> map = this.f21747d;
        sb2.append(map == null ? "null" : map.toString());
        sb2.append("'}");
        return sb2.toString();
    }

    public C4538i() {
        this.f21747d = new HashMap<>();
        this.f21749f = false;
        this.f21751h = 500000;
        this.f21752i = 1;
        this.f21753j = 0;
    }

    public C4538i(Class<? extends AbstractC4525a> cls, int i10, Handler handler, int i11, int i12) {
        this.f21747d = new HashMap<>();
        this.f21749f = false;
        this.f21752i = 1;
        this.f21753j = 0;
        this.f21745b = cls;
        this.f21746c = i10;
        this.f21748e = handler;
        this.f21750g = i11;
        this.f21751h = i12;
        if (handler != null) {
            this.f21754k = handler.getClass().getName();
        }
    }
}
