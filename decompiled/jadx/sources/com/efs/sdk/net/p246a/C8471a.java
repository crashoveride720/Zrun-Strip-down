package com.efs.sdk.net.p246a;

import java.util.HashMap;

/* JADX INFO: renamed from: com.efs.sdk.net.a.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8471a {

    /* JADX INFO: renamed from: c */
    private static C8471a f41262c;

    /* JADX INFO: renamed from: a */
    private HashMap<String, C8482c> f41263a;

    /* JADX INFO: renamed from: b */
    private HashMap<String, C8483d> f41264b;

    private C8471a() {
        m44761b();
    }

    /* JADX INFO: renamed from: b */
    private void m44761b() {
        if (this.f41263a == null) {
            this.f41263a = new HashMap<>();
        }
        this.f41263a.clear();
    }

    /* JADX INFO: renamed from: a */
    public final C8482c m44762a(String str) {
        if (this.f41263a == null) {
            m44761b();
        }
        C8482c c8482c = this.f41263a.get(str);
        if (c8482c != null) {
            return c8482c;
        }
        C8482c c8482c2 = new C8482c();
        c8482c2.f41286a = str;
        c8482c2.f41287b = System.currentTimeMillis();
        this.f41263a.put(str, c8482c2);
        return c8482c2;
    }

    /* JADX INFO: renamed from: c */
    public final C8483d m44764c(String str) {
        if (this.f41264b == null) {
            this.f41264b = new HashMap<>();
        }
        if (this.f41264b.containsKey(str)) {
            return this.f41264b.get(str);
        }
        C8483d c8483d = new C8483d();
        c8483d.f41325A = str;
        c8483d.f41328D = System.currentTimeMillis();
        this.f41264b.put(str, c8483d);
        return c8483d;
    }

    /* JADX INFO: renamed from: d */
    public final void m44765d(String str) {
        HashMap<String, C8483d> map = this.f41264b;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.f41264b.remove(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m44763b(String str) {
        HashMap<String, C8482c> map = this.f41263a;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.f41263a.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public static C8471a m44760a() {
        if (f41262c == null) {
            f41262c = new C8471a();
        }
        return f41262c;
    }
}
