package com.efs.sdk.base.core.util.p245a;

import com.efs.sdk.base.core.util.concurrent.InterfaceC8319b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.efs.sdk.base.core.util.a.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C8315d {

    /* JADX INFO: renamed from: a */
    public C8313b f40244a;

    /* JADX INFO: renamed from: b */
    private List<InterfaceC8319b<HttpResponse>> f40245b;

    public C8315d(String str) {
        C8313b c8313b = new C8313b();
        this.f40244a = c8313b;
        c8313b.f40236a = str;
    }

    /* JADX INFO: renamed from: a */
    public final C8314c m44060a() {
        C8314c c8314c = new C8314c(this.f40244a);
        List<InterfaceC8319b<HttpResponse>> list = this.f40245b;
        if (list != null && list.size() > 0) {
            c8314c.m44069a(this.f40245b);
        }
        List<InterfaceC8319b<HttpResponse>> httpListenerList = HttpEnv.getInstance().getHttpListenerList();
        if (httpListenerList != null && httpListenerList.size() > 0) {
            c8314c.m44069a(httpListenerList);
        }
        return c8314c;
    }

    /* JADX INFO: renamed from: a */
    public final C8315d m44062a(String str, String str2) {
        C8313b c8313b = this.f40244a;
        if (c8313b.f40241f == null) {
            c8313b.f40241f = new HashMap(5);
        }
        this.f40244a.f40241f.put(str, str2);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C8315d m44061a(AbsHttpListener absHttpListener) {
        if (this.f40245b == null) {
            this.f40245b = new ArrayList(5);
        }
        this.f40245b.add(absHttpListener);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C8315d m44063a(Map<String, String> map) {
        this.f40244a.f40237b = map;
        return this;
    }
}
