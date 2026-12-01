package com.baidu.navcore.http.client;

import com.baidu.navcore.http.C4237a;
import com.baidu.navcore.http.C4243d;
import com.baidu.navcore.http.handler.AbstractC4246a;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: com.baidu.navcore.http.client.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4241b {

    /* JADX INFO: renamed from: com.baidu.navcore.http.client.b$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f20950a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4243d f20951b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC4246a f20952c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, C4243d c4243d, AbstractC4246a abstractC4246a) {
            super(str, str2);
            this.f20950a = str3;
            this.f20951b = c4243d;
            this.f20952c = abstractC4246a;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4241b.this.m18712a(this.f20950a, "GET", this.f20951b, this.f20952c);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navcore.http.client.b$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f20954a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4243d f20955b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC4246a f20956c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, String str3, C4243d c4243d, AbstractC4246a abstractC4246a) {
            super(str, str2);
            this.f20954a = str3;
            this.f20955b = c4243d;
            this.f20956c = abstractC4246a;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4241b.this.m18712a(this.f20954a, "POST", this.f20955b, this.f20956c);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18712a(String str, String str2, C4243d c4243d, AbstractC4246a abstractC4246a) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ("GET".equals(str2) ? new URL(m18710a(str, c4243d)) : new URL(str)).openConnection();
            httpURLConnection.setRequestMethod(str2);
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.connect();
            if ("POST".equals(str2)) {
                httpURLConnection.getOutputStream().write(c4243d.m18723b().trim().getBytes());
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 300) {
                InputStream inputStream = httpURLConnection.getInputStream();
                C4237a c4237a = new C4237a(httpURLConnection.getContent().toString().length());
                byte[] bArr = new byte[4096];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    } else {
                        c4237a.m18685a(bArr, 0, i10);
                    }
                }
                abstractC4246a.m18738b(responseCode, c4237a.m18686a());
                inputStream.close();
            } else {
                abstractC4246a.m18739b(responseCode, null, null);
            }
            httpURLConnection.disconnect();
        } catch (IOException e10) {
            abstractC4246a.m18739b(-1, null, e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18713b(String str, C4243d c4243d, AbstractC4246a abstractC4246a) {
        C7418c.m39119a().mo39126c(new b("NavAsyncHttpClient", null, str, c4243d, abstractC4246a), new C7420e(203, 0));
    }

    /* JADX INFO: renamed from: a */
    public void m18711a(String str, C4243d c4243d, AbstractC4246a abstractC4246a) {
        C7418c.m39119a().mo39126c(new a("NavAsyncHttpClient", null, str, c4243d, abstractC4246a), new C7420e(203, 0));
    }

    /* JADX INFO: renamed from: a */
    private String m18710a(String str, C4243d c4243d) {
        if (str == null) {
            return null;
        }
        if (c4243d == null) {
            return str;
        }
        String strTrim = c4243d.m18723b().trim();
        if ("".equals(strTrim)) {
            return str;
        }
        if ("?".equals(strTrim)) {
            return str;
        }
        return str.concat(str.contains("?") ? "&" : "?") + strTrim;
    }
}
