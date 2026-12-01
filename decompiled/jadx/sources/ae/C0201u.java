package ae;

import android.content.Context;
import android.net.TrafficStats;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.dm3;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p680vd.C19327a0;
import p680vd.C19466x;
import se.C18465d;

/* JADX INFO: renamed from: ae.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C0201u implements InterfaceC0185e {

    /* JADX INFO: renamed from: a */
    public final Context f797a;

    /* JADX INFO: renamed from: b */
    public final String f798b;

    /* JADX INFO: renamed from: c */
    public String f799c;

    public C0201u(Context context, String str) {
        this.f797a = context;
        this.f798b = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m918a() {
        return this.f799c;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC0200t m919b(String str, Map map) {
        EnumC0200t enumC0200t = EnumC0200t.PERMANENT_FAILURE;
        if (str != null) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43900g)).booleanValue() || !str.isEmpty()) {
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue() || !C19466x.m93626e()) {
                    try {
                        try {
                            if (C18465d.m89626a()) {
                                TrafficStats.setThreadStatsTag(BNMapObserver.EventMapView.EVENT_CLICKED_POPUP_LAYER);
                            }
                            StringBuilder sb2 = new StringBuilder(str.length() + 13);
                            sb2.append("Pinging URL: ");
                            sb2.append(str);
                            C0195o.m902a(sb2.toString());
                            URL urlM920c = m920c(str);
                            int i10 = dm3.f46057a;
                            HttpURLConnection httpURLConnection = (HttpURLConnection) urlM920c.openConnection();
                            try {
                                C19466x.m93622a();
                                String str2 = this.f798b;
                                httpURLConnection.setConnectTimeout(60000);
                                httpURLConnection.setInstanceFollowRedirects(true);
                                httpURLConnection.setReadTimeout(60000);
                                if (str2 != null) {
                                    httpURLConnection.setRequestProperty("User-Agent", str2);
                                }
                                httpURLConnection.setUseCaches(false);
                                if (map != null) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                    }
                                }
                                C0192l c0192l = new C0192l(null);
                                c0192l.m885a(httpURLConnection, null);
                                int responseCode = httpURLConnection.getResponseCode();
                                c0192l.m887c(httpURLConnection, responseCode);
                                if (responseCode < 200 || responseCode >= 300) {
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(responseCode).length() + 54 + str.length());
                                    sb3.append("Received non-success response code ");
                                    sb3.append(responseCode);
                                    sb3.append(" from pinging URL: ");
                                    sb3.append(str);
                                    C0195o.m907f(sb3.toString());
                                    if (responseCode == 502) {
                                        enumC0200t = EnumC0200t.RETRIABLE_FAILURE;
                                    }
                                } else {
                                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43999l9)).booleanValue()) {
                                        this.f799c = httpURLConnection.getHeaderField("X-Afma-Ad-Event-Value");
                                    }
                                    enumC0200t = EnumC0200t.SUCCESS;
                                }
                                httpURLConnection.disconnect();
                                if (!C18465d.m89626a()) {
                                    return enumC0200t;
                                }
                            } catch (Throwable th2) {
                                httpURLConnection.disconnect();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            if (C18465d.m89626a()) {
                                TrafficStats.clearThreadStatsTag();
                            }
                            throw th3;
                        }
                    } catch (IOException e10) {
                        e = e10;
                        String message = e.getMessage();
                        StringBuilder sb4 = new StringBuilder(str.length() + 27 + String.valueOf(message).length());
                        sb4.append("Error while pinging URL: ");
                        sb4.append(str);
                        sb4.append(". ");
                        sb4.append(message);
                        C0195o.m907f(sb4.toString());
                        enumC0200t = EnumC0200t.RETRIABLE_FAILURE;
                        if (C18465d.m89626a()) {
                        }
                        return enumC0200t;
                    } catch (IndexOutOfBoundsException e11) {
                        e = e11;
                        m922e(str, e);
                        if (C18465d.m89626a()) {
                        }
                        return enumC0200t;
                    } catch (RuntimeException e12) {
                        e = e12;
                        String message2 = e.getMessage();
                        StringBuilder sb5 = new StringBuilder(str.length() + 27 + String.valueOf(message2).length());
                        sb5.append("Error while pinging URL: ");
                        sb5.append(str);
                        sb5.append(". ");
                        sb5.append(message2);
                        C0195o.m907f(sb5.toString());
                        enumC0200t = EnumC0200t.RETRIABLE_FAILURE;
                        if (C18465d.m89626a()) {
                        }
                        return enumC0200t;
                    } catch (MalformedURLException e13) {
                        e = e13;
                        m922e(str, e);
                        if (C18465d.m89626a()) {
                        }
                        return enumC0200t;
                    }
                    TrafficStats.clearThreadStatsTag();
                    return enumC0200t;
                }
            }
        }
        return enumC0200t;
    }

    /* JADX INFO: renamed from: c */
    public final URL m920c(String str) throws MalformedURLException {
        URL urlM921d = null;
        try {
            urlM921d = new URI(str).toURL();
        } catch (IllegalArgumentException e10) {
            e = e10;
            m922e(str, e);
        } catch (MalformedURLException e11) {
            e = e11;
            m922e(str, e);
        } catch (URISyntaxException e12) {
            m922e(str, e12);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43882f)).booleanValue()) {
                urlM921d = m921d(str);
            }
        }
        if (urlM921d != null) {
            return urlM921d;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 47);
        sb2.append("Falling back to direct new URL(\"");
        sb2.append(str);
        sb2.append("\") constructor.");
        C0195o.m902a(sb2.toString());
        return new URL(str);
    }

    /* JADX INFO: renamed from: d */
    public final URL m921d(String str) {
        URL url;
        try {
            C0195o.m902a("Attempting to parse components, encode, and reconstruct URI.");
            URL url2 = new URL(str);
            URI uri = new URI(url2.getProtocol(), url2.getUserInfo(), url2.getHost(), url2.getPort(), url2.getPath(), url2.getQuery(), url2.getRef());
            url = uri.toURL();
            try {
                String string = uri.toString();
                StringBuilder sb2 = new StringBuilder(str.length() + 114 + string.length());
                sb2.append("Successfully constructed URL after component encoding via new URI(parts).toURL() for original: \"");
                sb2.append(str);
                sb2.append("\" -> encoded URI: ");
                sb2.append(string);
                C0195o.m902a(sb2.toString());
                return url;
            } catch (IllegalArgumentException e10) {
                e = e10;
                m922e(str, e);
                return url;
            } catch (MalformedURLException e11) {
                e = e11;
                m922e(str, e);
                return url;
            } catch (URISyntaxException e12) {
                e = e12;
                m922e(str, e);
                return url;
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException e13) {
            e = e13;
            url = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m922e(String str, Throwable th2) {
        String message = th2.getMessage();
        StringBuilder sb2 = new StringBuilder(str.length() + 32 + String.valueOf(message).length());
        sb2.append("Error while parsing ping URL: ");
        sb2.append(str);
        sb2.append(". ");
        sb2.append(message);
        C0195o.m907f(sb2.toString());
        al0.m46323c(this.f797a).mo46330a(th2, "HttpUrlPinger.pingUrl", ((Integer) C19327a0.m93451c().m58502d(b40.f43450Fe)).intValue() / 100.0f);
    }

    @Override // ae.InterfaceC0185e
    /* JADX INFO: renamed from: h */
    public final EnumC0200t mo845h(String str) {
        return m919b(str, null);
    }
}
