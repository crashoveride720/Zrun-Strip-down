package com.baidu.p051a;

import android.util.LruCache;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.a.f */
/* JADX INFO: loaded from: classes.dex */
class C2890f {

    /* JADX INFO: renamed from: a */
    private final String f13629a;

    /* JADX INFO: renamed from: b */
    private final LruCache<String, a> f13630b = new LruCache<>(((int) Runtime.getRuntime().maxMemory()) / 16);

    /* JADX INFO: renamed from: c */
    private boolean f13631c;

    public C2890f(String str, boolean z10) {
        this.f13631c = false;
        this.f13629a = str;
        this.f13631c = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m12662a(String str, a aVar) {
        ArrayList<String> arrayListM12669b = aVar.m12669b();
        ArrayList<String> arrayListM12672c = aVar.m12672c();
        if ((arrayListM12669b == null || arrayListM12669b.isEmpty()) && (arrayListM12672c == null || arrayListM12672c.isEmpty())) {
            return;
        }
        this.f13630b.put(str, aVar);
        C2894j.m12725a("Set entry to %s cache, host(%s), ipv4List(%s), ipv6List(%s), ttl(%d)", this.f13629a, str, arrayListM12669b != null ? arrayListM12669b.toString() : null, arrayListM12672c != null ? arrayListM12672c.toString() : null, Long.valueOf(aVar.m12673d()));
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<String> m12664b() {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = this.f13630b.snapshot().keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.baidu.a.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private ArrayList<String> f13632a;

        /* JADX INFO: renamed from: b */
        private ArrayList<String> f13633b;

        /* JADX INFO: renamed from: c */
        private long f13634c;

        /* JADX INFO: renamed from: d */
        private long f13635d;

        /* JADX INFO: renamed from: a */
        public boolean m12668a() {
            return m12674e() + this.f13634c < System.currentTimeMillis() / 1000;
        }

        /* JADX INFO: renamed from: b */
        public ArrayList<String> m12669b() {
            return this.f13632a;
        }

        /* JADX INFO: renamed from: c */
        public ArrayList<String> m12672c() {
            return this.f13633b;
        }

        /* JADX INFO: renamed from: d */
        public long m12673d() {
            return this.f13634c;
        }

        /* JADX INFO: renamed from: e */
        public long m12674e() {
            return this.f13635d;
        }

        /* JADX INFO: renamed from: b */
        public void m12670b(long j10) {
            this.f13635d = j10;
        }

        /* JADX INFO: renamed from: b */
        public void m12671b(ArrayList<String> arrayList) {
            this.f13633b = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public void m12667a(ArrayList<String> arrayList) {
            this.f13632a = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public void m12666a(long j10) {
            this.f13634c = j10;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m12665b(String str) {
        a aVarM12660a = m12660a(str);
        if (aVarM12660a == null || !aVarM12660a.m12668a()) {
            return;
        }
        this.f13630b.remove(str);
        C2894j.m12725a("Remove expired entry from %s cache, host(%s)", this.f13629a, str);
    }

    /* JADX INFO: renamed from: a */
    public void m12661a() {
        this.f13630b.evictAll();
        C2894j.m12725a("Clear %s cache", this.f13629a);
    }

    /* JADX INFO: renamed from: a */
    public a m12660a(String str) {
        a aVar = this.f13630b.get(str);
        if (aVar == null || !aVar.m12668a() || !this.f13631c) {
            return aVar;
        }
        this.f13630b.remove(str);
        C2894j.m12725a("Remove expired entry from %s cache while reading, host(%s)", this.f13629a, str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m12663a(boolean z10) {
        this.f13631c = z10;
    }
}
