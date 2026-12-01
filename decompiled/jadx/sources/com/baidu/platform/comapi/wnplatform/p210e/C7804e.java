package com.baidu.platform.comapi.wnplatform.p210e;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.platform.comapi.wnplatform.p210e.p211f.C7805a;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.e.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7804e {

    /* JADX INFO: renamed from: a */
    private String f38045a;

    /* JADX INFO: renamed from: b */
    private HashMap<String, String> f38046b = new LinkedHashMap(32);

    /* JADX INFO: renamed from: c */
    private HashMap<String, String> f38047c = new LinkedHashMap(32);

    /* JADX INFO: renamed from: d */
    private int f38048d = -1;

    /* JADX INFO: renamed from: e */
    private boolean f38049e = true;

    /* JADX INFO: renamed from: f */
    private b f38050f = b.GET;

    /* JADX INFO: renamed from: g */
    private a f38051g = a.PROTOBUF;

    /* JADX INFO: renamed from: h */
    private int f38052h = -1;

    /* JADX INFO: renamed from: i */
    private boolean f38053i = true;

    /* JADX INFO: renamed from: j */
    private boolean f38054j = true;

    /* JADX INFO: renamed from: k */
    private boolean f38055k = true;

    /* JADX INFO: renamed from: l */
    private boolean f38056l = false;

    /* JADX INFO: renamed from: m */
    private boolean f38057m = false;

    /* JADX INFO: renamed from: n */
    private boolean f38058n = false;

    /* JADX INFO: renamed from: o */
    private int f38059o;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.e.e$a */
    public enum a {
        PROTOBUF("pb"),
        JSON(BodyData.TYPE_JSON),
        UNKNOWN(NetworkUtil.NETWORK_CLASS_UNKNOWN);


        /* JADX INFO: renamed from: e */
        private String f38064e;

        a(String str) {
            this.f38064e = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f38064e;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.e.e$b */
    public enum b {
        GET("get"),
        POST("post");


        /* JADX INFO: renamed from: d */
        private String f38068d;

        b(String str) {
            this.f38068d = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f38068d;
        }
    }

    public C7804e() {
        this.f38045a = "";
        this.f38045a = "https://newclient.map.baidu.com/client/phpui2/";
    }

    /* JADX INFO: renamed from: a */
    public C7804e m42029a(String str, int i10) {
        return m42030a(str, String.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public C7804e m42033b(int i10) {
        this.f38048d = i10;
        return this;
    }

    public String toString() {
        C7805a c7805a = new C7805a();
        c7805a.m42047f();
        int iIndexOf = this.f38045a.indexOf(63);
        if (iIndexOf != -1) {
            String[] strArrSplit = this.f38045a.substring(iIndexOf + 1).split("&");
            if (strArrSplit != null) {
                int length = strArrSplit.length;
                for (int i10 = 0; i10 < length; i10++) {
                    int iIndexOf2 = strArrSplit[i10].indexOf(61);
                    if (iIndexOf2 != -1) {
                        m42030a(strArrSplit[i10].substring(0, iIndexOf2), strArrSplit[i10].substring(iIndexOf2 + 1));
                    }
                }
            }
            this.f38045a = this.f38045a.substring(0, iIndexOf);
        }
        c7805a.m42042a("domain").m42044b(this.f38045a);
        if (this.f38057m) {
            c7805a.m42042a("OFFLINE_SEARCH").m42039a(1);
        }
        if (this.f38046b.size() > 0 || (this.f38050f == b.GET && this.f38047c.size() > 0)) {
            c7805a.m42042a("uri_param").m42047f();
            for (Map.Entry<String, String> entry : this.f38046b.entrySet()) {
                c7805a.m42042a(entry.getKey()).m42044b(entry.getValue());
            }
            if (this.f38050f == b.GET && this.f38047c.size() > 0) {
                for (Map.Entry<String, String> entry2 : this.f38047c.entrySet()) {
                    c7805a.m42042a(entry2.getKey()).m42044b(entry2.getValue());
                }
            }
            c7805a.m42045d();
        }
        if (this.f38050f == b.POST && this.f38047c.size() > 0) {
            c7805a.m42042a("query_param").m42047f();
            for (Map.Entry<String, String> entry3 : this.f38047c.entrySet()) {
                c7805a.m42042a(entry3.getKey()).m42044b(entry3.getValue());
            }
            c7805a.m42045d();
        }
        c7805a.m42042a("ext_param").m42047f();
        c7805a.m42042a("data_format").m42041a(this.f38051g);
        c7805a.m42042a("b_cache").m42043a(this.f38049e);
        c7805a.m42042a("method").m42041a(this.f38050f);
        c7805a.m42042a("businessid").m42039a(this.f38059o);
        c7805a.m42042a("b_user_param").m42043a(this.f38053i);
        c7805a.m42042a("b_sign").m42043a(this.f38054j);
        c7805a.m42042a("b_encode").m42043a(this.f38055k);
        c7805a.m42045d();
        c7805a.m42045d();
        return c7805a.toString();
    }

    /* JADX INFO: renamed from: b */
    public void m42034b(boolean z10) {
        this.f38056l = z10;
    }

    /* JADX INFO: renamed from: a */
    public C7804e m42030a(String str, String str2) {
        this.f38046b.put(str, str2);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7804e m42031a(boolean z10) {
        this.f38049e = z10;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7804e m42027a(a aVar) {
        if (aVar == null) {
            return this;
        }
        this.f38051g = aVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7804e m42028a(b bVar) {
        if (bVar == null) {
            return this;
        }
        this.f38050f = bVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m42032a(int i10) {
        this.f38059o = i10;
    }
}
