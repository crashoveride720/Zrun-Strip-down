package com.baidu.p057b.p059b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.b.b.c */
/* JADX INFO: loaded from: classes.dex */
public class C3537c {

    /* JADX INFO: renamed from: a */
    private a f16308a;

    /* JADX INFO: renamed from: b */
    private Map f16309b = new HashMap();

    /* JADX INFO: renamed from: com.baidu.b.b.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        List mo15240a();
    }

    public C3537c(a aVar) {
        this.f16308a = aVar;
        for (AbstractC3535a abstractC3535a : aVar.mo15240a()) {
            this.f16309b.put(abstractC3535a.m15304a(), abstractC3535a);
        }
    }

    /* JADX INFO: renamed from: a */
    public List m15318a() {
        return new ArrayList(this.f16309b.values());
    }
}
