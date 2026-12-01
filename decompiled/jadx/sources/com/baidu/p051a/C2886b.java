package com.baidu.p051a;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.a.b */
/* JADX INFO: loaded from: classes.dex */
public class C2886b {

    /* JADX INFO: renamed from: a */
    private b f13602a;

    /* JADX INFO: renamed from: b */
    private final a f13603b;

    /* JADX INFO: renamed from: c */
    private ArrayList<String> f13604c;

    /* JADX INFO: renamed from: d */
    private ArrayList<String> f13605d;

    /* JADX INFO: renamed from: com.baidu.a.b$a */
    public enum a {
        BDHttpDnsResolveOK,
        BDHttpDnsInputError,
        BDHttpDnsResolveErrorCacheMiss,
        BDHttpDnsResolveErrorDnsResolve
    }

    /* JADX INFO: renamed from: com.baidu.a.b$b */
    public enum b {
        RESOLVE_NONE,
        RESOLVE_NONEED,
        RESOLVE_FROM_HTTPDNS_CACHE,
        RESOLVE_FROM_HTTPDNS_EXPIRED_CACHE,
        RESOLVE_FROM_DNS_CACHE,
        RESOLVE_FROM_DNS
    }

    public C2886b(b bVar, a aVar, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        b bVar2 = b.RESOLVE_NONE;
        this.f13602a = bVar;
        this.f13603b = aVar;
        this.f13604c = arrayList;
        this.f13605d = arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public b m12630a() {
        return this.f13602a;
    }

    /* JADX INFO: renamed from: b */
    public a m12631b() {
        return this.f13603b;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<String> m12632c() {
        return this.f13604c;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<String> m12633d() {
        return this.f13605d;
    }

    public C2886b(a aVar) {
        this.f13602a = b.RESOLVE_NONE;
        this.f13603b = aVar;
    }
}
