package com.baidu.navisdk.adapter.impl.locallimit;

import com.baidu.navisdk.adapter.impl.locallimit.bean.C4301c;
import com.baidu.navisdk.adapter.impl.locallimit.bean.C4303e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.locallimit.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4309f {

    /* JADX INFO: renamed from: a */
    public List<String> f21214a = null;

    /* JADX INFO: renamed from: b */
    public List<String> f21215b = null;

    /* JADX INFO: renamed from: c */
    public C4301c f21216c = null;

    /* JADX INFO: renamed from: d */
    public List<C4303e> f21217d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public Map<String, C4301c> f21218e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public boolean m19084a() {
        List<String> list = this.f21215b;
        return list != null && list.size() > 0;
    }
}
