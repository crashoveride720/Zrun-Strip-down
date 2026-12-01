package com.baidu.p051a;

import android.content.Context;
import android.content.IntentFilter;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: com.baidu.a.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2884a {

    /* JADX INFO: renamed from: a */
    private static volatile C2884a f13579a;

    /* JADX INFO: renamed from: f */
    private C2887c f13584f;

    /* JADX INFO: renamed from: g */
    private final Context f13585g;

    /* JADX INFO: renamed from: i */
    private long f13587i;

    /* JADX INFO: renamed from: j */
    private long f13588j;

    /* JADX INFO: renamed from: k */
    private int f13589k;

    /* JADX INFO: renamed from: b */
    private final C2891g f13580b = C2891g.m12677a();

    /* JADX INFO: renamed from: c */
    private final C2889e f13581c = C2889e.m12657a();

    /* JADX INFO: renamed from: d */
    private final C2890f f13582d = new C2890f("DNS", true);

    /* JADX INFO: renamed from: e */
    private final C2890f f13583e = new C2890f("HTTPDNS", false);

    /* JADX INFO: renamed from: h */
    private a f13586h = a.POLICY_TOLERANT;

    /* JADX INFO: renamed from: com.baidu.a.a$a */
    public enum a {
        POLICY_AGGRESSIVE,
        POLICY_TOLERANT,
        POLICY_STRICT
    }

    private C2884a(Context context) {
        this.f13585g = context;
        m12609f();
        this.f13584f.m12641a();
        this.f13588j = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: f */
    private void m12609f() {
        this.f13584f = new C2887c();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.f13585g.registerReceiver(this.f13584f, intentFilter);
    }

    /* JADX INFO: renamed from: a */
    public C2886b m12610a(String str, boolean z10) {
        if (C2888d.m12648a(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            return new C2886b(C2886b.b.RESOLVE_NONEED, C2886b.a.BDHttpDnsResolveOK, arrayList, null);
        }
        if (C2888d.m12650b(str)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(str.replaceAll("[\\[\\]]", ""));
            return new C2886b(C2886b.b.RESOLVE_NONEED, C2886b.a.BDHttpDnsResolveOK, null, arrayList2);
        }
        C2886b.b bVar = C2886b.b.RESOLVE_NONE;
        C2890f.a aVarM12660a = this.f13583e.m12660a(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<String> arrayList3 = new ArrayList<>();
        if (m12607a(jCurrentTimeMillis)) {
            if (aVarM12660a == null) {
                arrayList3.add(str);
            } else if (aVarM12660a.m12668a()) {
                this.f13580b.m12705a(str);
            }
            if (m12608b(jCurrentTimeMillis)) {
                arrayList3.addAll(this.f13580b.m12711c());
            }
            this.f13580b.m12707a(arrayList3, new C2893i(this.f13585g));
        } else {
            C2894j.m12725a("please wait a moment to send request for %s, until preResolve finished or has passed 1000ms ", str);
        }
        if (aVarM12660a != null) {
            C2886b.b bVar2 = aVarM12660a.m12668a() ? C2886b.b.RESOLVE_FROM_HTTPDNS_EXPIRED_CACHE : C2886b.b.RESOLVE_FROM_HTTPDNS_CACHE;
            C2894j.m12725a("Sync resolve successful, host(%s) ipv4List(%s) ipv6List(%s) resolveType(%s)", str, aVarM12660a.m12669b() != null ? aVarM12660a.m12669b().toString() : null, aVarM12660a.m12672c() != null ? aVarM12660a.m12672c().toString() : null, bVar2.toString());
            return new C2886b(bVar2, C2886b.a.BDHttpDnsResolveOK, aVarM12660a.m12669b(), aVarM12660a.m12672c());
        }
        if (aVarM12660a == null && z10) {
            C2894j.m12725a("Sync resolve failed, host(%s), find no httpdns cache entry and cacheOnly is true", str);
            return new C2886b(bVar, C2886b.a.BDHttpDnsResolveErrorCacheMiss, null, null);
        }
        C2890f.a aVarM12660a2 = this.f13582d.m12660a(str);
        if (aVarM12660a2 != null) {
            C2886b.b bVar3 = C2886b.b.RESOLVE_FROM_DNS_CACHE;
            C2894j.m12725a("Sync resolve successful, host(%s) ipv4List(%s) ipv6List(%s) resolveType(%s)", str, aVarM12660a2.m12669b() != null ? aVarM12660a2.m12669b().toString() : null, aVarM12660a2.m12672c() != null ? aVarM12660a2.m12672c().toString() : null, bVar3.toString());
            return new C2886b(bVar3, C2886b.a.BDHttpDnsResolveOK, aVarM12660a2.m12669b(), aVarM12660a2.m12672c());
        }
        C2886b c2886bM12659a = this.f13581c.m12659a(str);
        if (c2886bM12659a.m12631b() != C2886b.a.BDHttpDnsResolveOK) {
            C2894j.m12725a("Sync resolve failed, host(%s), dns resolve failed", str);
            return c2886bM12659a;
        }
        C2890f.a aVar = new C2890f.a();
        aVar.m12666a(60L);
        aVar.m12670b(System.currentTimeMillis() / 1000);
        aVar.m12667a(c2886bM12659a.m12632c());
        aVar.m12671b(c2886bM12659a.m12633d());
        this.f13582d.m12662a(str, aVar);
        C2894j.m12725a("Sync resolve successful, host(%s) ipList(%s) ipv6List(%s) resolveType(%s)", str, aVar.m12669b() != null ? aVar.m12669b().toString() : null, aVar.m12672c() != null ? aVar.m12672c().toString() : null, c2886bM12659a.m12630a().toString());
        return c2886bM12659a;
    }

    /* JADX INFO: renamed from: b */
    public void m12618b(String str) {
        int length = str.length();
        if (length > 64 || length < 8) {
            C2896l.m12728a("secret length(", str.length(), ") check failed");
            return;
        }
        this.f13580b.m12714d(str);
        String strSubstring = str.substring(0, 3);
        for (int i10 = 0; i10 < length - 6; i10++) {
            strSubstring = strSubstring + String.valueOf('*');
        }
        C2894j.m12725a("Set secret to %s", strSubstring.concat(str.substring(length - 3)));
    }

    /* JADX INFO: renamed from: c */
    public a m12619c() {
        return this.f13586h;
    }

    /* JADX INFO: renamed from: d */
    public C2891g m12620d() {
        return this.f13580b;
    }

    /* JADX INFO: renamed from: e */
    public int m12621e() {
        return this.f13589k;
    }

    /* JADX INFO: renamed from: b */
    public C2890f m12617b() {
        return this.f13582d;
    }

    /* JADX INFO: renamed from: b */
    private boolean m12608b(long j10) {
        if (j10 - this.f13588j <= 60000) {
            return false;
        }
        this.f13588j = j10;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static C2884a m12606a(Context context) {
        if (f13579a == null) {
            synchronized (C2884a.class) {
                try {
                    if (f13579a == null) {
                        f13579a = new C2884a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13579a;
    }

    /* JADX INFO: renamed from: a */
    public C2890f m12611a() {
        return this.f13583e;
    }

    /* JADX INFO: renamed from: a */
    public void m12612a(a aVar) {
        this.f13586h = aVar;
        this.f13583e.m12663a(aVar == a.POLICY_STRICT);
        C2894j.m12725a("Set cache policy to %s", aVar.name());
    }

    /* JADX INFO: renamed from: a */
    public void m12613a(String str) {
        if (str.length() > 64) {
            C2896l.m12728a("accountID length(", str.length(), ") is bigger than 64");
        } else {
            this.f13580b.m12712c(str);
            C2894j.m12725a("Set account id to %s", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12614a(ArrayList<String> arrayList) {
        if (arrayList.size() <= 0) {
            C2894j.m12725a("Set pre resolve hosts error, get empty hosts", new Object[0]);
            return;
        }
        ArrayList arrayList2 = new ArrayList(new HashSet(arrayList));
        int iM12713d = this.f13580b.m12713d();
        if (arrayList2.size() > iM12713d) {
            C2894j.m12725a("The current number of hosts is %d, and the max supported size is %s.Please reduce it to %s or less.", Integer.valueOf(arrayList2.size()), Integer.valueOf(iM12713d), Integer.valueOf(iM12713d));
            return;
        }
        int i10 = this.f13589k + 1;
        this.f13589k = i10;
        if (i10 > 1) {
            C2894j.m12725a("You have already set PreResolveHosts, it is best to set it only once.", new Object[0]);
        }
        this.f13587i = System.currentTimeMillis();
        String str = "";
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            str = str + ((String) arrayList2.get(i11)) + SystemInfoUtil.COMMA;
        }
        if (str.isEmpty()) {
            return;
        }
        String strSubstring = str.substring(0, str.length() - 1);
        C2894j.m12725a("Set pre resolve hosts: %s", strSubstring);
        this.f13580b.m12706a(strSubstring, C2891g.d.DNLIST_HOSTS, new C2893i(this.f13585g));
    }

    /* JADX INFO: renamed from: a */
    public void m12615a(boolean z10) {
        this.f13580b.m12708a(z10);
        C2894j.m12725a("Set https enabled to %b", Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: a */
    public void m12616a(boolean z10, boolean z11) {
        this.f13584f.m12642a(z10);
        this.f13584f.m12643b(z11);
        C2894j.m12725a("Set network change policy, clearCache(%b), httpDnsPrefetch(%b)", Boolean.valueOf(z10), Boolean.valueOf(z11));
    }

    /* JADX INFO: renamed from: a */
    private boolean m12607a(long j10) {
        return this.f13580b.m12716f() || j10 - this.f13587i > 1000;
    }
}
