package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.EnumC8205g;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p365h9.C14188c;
import p365h9.C14192g;
import p477m8.C15923e;
import p477m8.EnumC15919a;
import p624s8.C18424h;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.j */
/* JADX INFO: loaded from: classes3.dex */
public class C8223j implements InterfaceC8217d<InputStream> {

    /* JADX INFO: renamed from: g */
    public static final b f39871g = new a();

    /* JADX INFO: renamed from: a */
    public final C18424h f39872a;

    /* JADX INFO: renamed from: b */
    public final int f39873b;

    /* JADX INFO: renamed from: c */
    public final b f39874c;

    /* JADX INFO: renamed from: d */
    public HttpURLConnection f39875d;

    /* JADX INFO: renamed from: e */
    public InputStream f39876e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f39877f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.j$a */
    public static class a implements b {
        @Override // com.bumptech.glide.load.data.C8223j.b
        /* JADX INFO: renamed from: a */
        public HttpURLConnection mo43710a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.j$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        HttpURLConnection mo43710a(URL url) throws IOException;
    }

    public C8223j(C18424h c18424h, int i10, b bVar) {
        this.f39872a = c18424h;
        this.f39873b = i10;
        this.f39874c = bVar;
    }

    /* JADX INFO: renamed from: f */
    public static int m43704f(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e10);
            return -1;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m43705h(int i10) {
        return i10 / 100 == 2;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m43706i(int i10) {
        return i10 / 100 == 3;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: a */
    public Class<InputStream> mo43683a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: b */
    public void mo43688b() {
        InputStream inputStream = this.f39876e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f39875d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f39875d = null;
    }

    /* JADX INFO: renamed from: c */
    public final HttpURLConnection m43707c(URL url, Map<String, String> map) throws C15923e {
        try {
            HttpURLConnection httpURLConnectionMo43710a = this.f39874c.mo43710a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionMo43710a.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionMo43710a.setConnectTimeout(this.f39873b);
            httpURLConnectionMo43710a.setReadTimeout(this.f39873b);
            httpURLConnectionMo43710a.setUseCaches(false);
            httpURLConnectionMo43710a.setDoInput(true);
            httpURLConnectionMo43710a.setInstanceFollowRedirects(false);
            return httpURLConnectionMo43710a;
        } catch (IOException e10) {
            throw new C15923e("URL.openConnection threw", 0, e10);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    public void cancel() {
        this.f39877f = true;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: d */
    public EnumC15919a mo43690d() {
        return EnumC15919a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: e */
    public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super InputStream> aVar) {
        long jM74640b = C14192g.m74640b();
        try {
            aVar.mo43697f(m43709j(this.f39872a.m89414f(), 0, null, this.f39872a.m89411c()));
        } catch (IOException e10) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e10);
            }
            aVar.mo43696c(e10);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + C14192g.m74639a(jM74640b));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final InputStream m43708g(HttpURLConnection httpURLConnection) throws C15923e {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f39876e = C14188c.m74630d(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f39876e = httpURLConnection.getInputStream();
            }
            return this.f39876e;
        } catch (IOException e10) {
            throw new C15923e("Failed to obtain InputStream", m43704f(httpURLConnection), e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public final InputStream m43709j(URL url, int i10, URL url2, Map<String, String> map) throws C15923e {
        if (i10 >= 5) {
            throw new C15923e("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new C15923e("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionM43707c = m43707c(url, map);
        this.f39875d = httpURLConnectionM43707c;
        try {
            httpURLConnectionM43707c.connect();
            this.f39876e = this.f39875d.getInputStream();
            if (this.f39877f) {
                return null;
            }
            int iM43704f = m43704f(this.f39875d);
            if (m43705h(iM43704f)) {
                return m43708g(this.f39875d);
            }
            if (!m43706i(iM43704f)) {
                if (iM43704f == -1) {
                    throw new C15923e(iM43704f);
                }
                try {
                    throw new C15923e(this.f39875d.getResponseMessage(), iM43704f);
                } catch (IOException e10) {
                    throw new C15923e("Failed to get a response message", iM43704f, e10);
                }
            }
            String headerField = this.f39875d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new C15923e("Received empty or null redirect url", iM43704f);
            }
            try {
                URL url3 = new URL(url, headerField);
                mo43688b();
                return m43709j(url3, i10 + 1, url, map);
            } catch (MalformedURLException e11) {
                throw new C15923e("Bad redirect url: " + headerField, iM43704f, e11);
            }
        } catch (IOException e12) {
            throw new C15923e("Failed to connect or obtain data", m43704f(this.f39875d), e12);
        }
    }

    public C8223j(C18424h c18424h, int i10) {
        this(c18424h, i10, f39871g);
    }
}
