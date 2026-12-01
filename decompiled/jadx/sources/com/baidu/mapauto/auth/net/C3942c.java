package com.baidu.mapauto.auth.net;

import com.baidu.mapauto.auth.AuthCore;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.net.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3942c {

    /* JADX INFO: renamed from: a */
    public int f19949a;

    /* JADX INFO: renamed from: b */
    public String f19950b;

    /* JADX INFO: renamed from: c */
    public Map<String, Object> f19951c;

    /* JADX INFO: renamed from: d */
    public HostnameVerifier f19952d;

    public C3942c(String str, int i10, HashMap map, HostnameVerifier hostnameVerifier) {
        this.f19950b = str;
        this.f19949a = i10;
        this.f19951c = map;
        this.f19952d = hostnameVerifier;
    }

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.net.c$a */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public String f19954b;

        /* JADX INFO: renamed from: d */
        public HostnameVerifier f19956d;

        /* JADX INFO: renamed from: a */
        public int f19953a = 5000;

        /* JADX INFO: renamed from: c */
        public final HashMap f19955c = new HashMap();

        /* JADX INFO: renamed from: a */
        public final C3942c m17302a() {
            return new C3942c(this.f19954b, this.f19953a, this.f19955c, this.f19956d);
        }

        /* JADX INFO: renamed from: b */
        public final a m17303b() {
            this.f19954b = "https://api.map.baidu.com";
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m17304c() {
            this.f19953a = 10000;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m17305d() {
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m17301a(HashMap map) {
            this.f19955c.clear();
            this.f19955c.putAll(map);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m17300a(AuthCore.C3928a c3928a) {
            this.f19956d = c3928a;
            return this;
        }
    }
}
