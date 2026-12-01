package ae;

import android.util.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import se.C18464c;
import se.C18469h;
import se.InterfaceC18466e;

/* JADX INFO: renamed from: ae.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C0192l {

    /* JADX INFO: renamed from: c */
    public static boolean f779c = false;

    /* JADX INFO: renamed from: d */
    public static boolean f780d = false;

    /* JADX INFO: renamed from: a */
    public final List f783a;

    /* JADX INFO: renamed from: b */
    public static final Object f778b = new Object();

    /* JADX INFO: renamed from: e */
    public static final InterfaceC18466e f781e = C18469h.m89636c();

    /* JADX INFO: renamed from: f */
    public static final Set f782f = new HashSet(Arrays.asList(new String[0]));

    public C0192l(String str) {
        this.f783a = !m880j() ? new ArrayList() : Arrays.asList("network_request_".concat(String.valueOf(UUID.randomUUID().toString())));
    }

    /* JADX INFO: renamed from: g */
    public static void m877g() {
        synchronized (f778b) {
            f779c = false;
            f780d = false;
            C0195o.m907f("Ad debug logging enablement is out of date.");
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m878h(boolean z10) {
        synchronized (f778b) {
            f779c = true;
            f780d = z10;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m879i() {
        boolean z10;
        synchronized (f778b) {
            z10 = f779c;
        }
        return z10;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m880j() {
        boolean z10;
        synchronized (f778b) {
            try {
                z10 = false;
                if (f779c && f780d) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m881k(String str, String str2, Map map, byte[] bArr, JsonWriter jsonWriter) throws IOException {
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("uri").value(str);
        jsonWriter.name("verb").value(str2);
        jsonWriter.endObject();
        m883p(jsonWriter, map);
        if (bArr != null) {
            jsonWriter.name("body").value(C18464c.m89624a(bArr));
        }
        jsonWriter.endObject();
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m882l(int i10, Map map, JsonWriter jsonWriter) throws IOException {
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("code").value(i10);
        jsonWriter.endObject();
        m883p(jsonWriter, map);
        jsonWriter.endObject();
    }

    /* JADX INFO: renamed from: p */
    public static void m883p(JsonWriter jsonWriter, Map map) throws IOException {
        if (map == null) {
            return;
        }
        jsonWriter.name("headers").beginArray();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (!f782f.contains(str)) {
                if (!(entry.getValue() instanceof List)) {
                    if (!(entry.getValue() instanceof String)) {
                        C0195o.m904c("Connection headers should be either Map<String, String> or Map<String, List<String>>");
                        break;
                    }
                    jsonWriter.beginObject();
                    jsonWriter.name("name").value(str);
                    jsonWriter.name("value").value((String) entry.getValue());
                    jsonWriter.endObject();
                } else {
                    for (String str2 : (List) entry.getValue()) {
                        jsonWriter.beginObject();
                        jsonWriter.name("name").value(str);
                        jsonWriter.name("value").value(str2);
                        jsonWriter.endObject();
                    }
                }
            }
        }
        jsonWriter.endArray();
    }

    /* JADX INFO: renamed from: r */
    public static synchronized void m884r(String str) {
        try {
            C0195o.m906e("GMA Debug BEGIN");
            int i10 = 0;
            while (i10 < str.length()) {
                int i11 = i10 + 4000;
                C0195o.m906e("GMA Debug CONTENT ".concat(str.substring(i10, Math.min(i11, str.length()))));
                i10 = i11;
            }
            C0195o.m906e("GMA Debug FINISH");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m885a(HttpURLConnection httpURLConnection, byte[] bArr) {
        if (m880j()) {
            m891m(new String(httpURLConnection.getURL().toString()), new String(httpURLConnection.getRequestMethod()), httpURLConnection.getRequestProperties() == null ? null : new HashMap(httpURLConnection.getRequestProperties()), bArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m886b(String str, String str2, Map map, byte[] bArr) {
        if (m880j()) {
            m891m(str, "GET", map, bArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m887c(HttpURLConnection httpURLConnection, int i10) {
        if (m880j()) {
            String responseMessage = null;
            m892n(httpURLConnection.getHeaderFields() == null ? null : new HashMap(httpURLConnection.getHeaderFields()), i10);
            if (i10 < 200 || i10 >= 300) {
                try {
                    responseMessage = httpURLConnection.getResponseMessage();
                } catch (IOException e10) {
                    C0195o.m907f("Can not get error message from error HttpURLConnection\n".concat(String.valueOf(e10.getMessage())));
                }
                m893o(responseMessage);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m888d(Map map, int i10) {
        if (m880j()) {
            m892n(map, i10);
            if (i10 < 200 || i10 >= 300) {
                m893o(null);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m889e(String str) {
        if (m880j() && str != null) {
            m890f(str.getBytes());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m890f(final byte[] bArr) {
        m894q("onNetworkResponseBody", new InterfaceC0191k() { // from class: ae.h
            @Override // ae.InterfaceC0191k
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo876a(JsonWriter jsonWriter) throws IOException {
                Object obj = C0192l.f778b;
                jsonWriter.name("params").beginObject();
                byte[] bArr2 = bArr;
                int length = bArr2.length;
                String strM89624a = C18464c.m89624a(bArr2);
                if (length < 10000) {
                    jsonWriter.name("body").value(strM89624a);
                } else {
                    String strM861r = C0186f.m861r(strM89624a);
                    if (strM861r != null) {
                        jsonWriter.name("bodydigest").value(strM861r);
                    }
                }
                jsonWriter.name("bodylength").value(length);
                jsonWriter.endObject();
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final void m891m(final String str, final String str2, final Map map, final byte[] bArr) {
        m894q("onNetworkRequest", new InterfaceC0191k() { // from class: ae.j
            @Override // ae.InterfaceC0191k
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo876a(JsonWriter jsonWriter) throws IOException {
                C0192l.m881k(str, str2, map, bArr, jsonWriter);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public final void m892n(final Map map, final int i10) {
        m894q("onNetworkResponse", new InterfaceC0191k() { // from class: ae.g
            @Override // ae.InterfaceC0191k
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo876a(JsonWriter jsonWriter) throws IOException {
                C0192l.m882l(i10, map, jsonWriter);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final void m893o(final String str) {
        m894q("onNetworkRequestError", new InterfaceC0191k() { // from class: ae.i
            @Override // ae.InterfaceC0191k
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo876a(JsonWriter jsonWriter) throws IOException {
                Object obj = C0192l.f778b;
                jsonWriter.name("params").beginObject();
                String str2 = str;
                if (str2 != null) {
                    jsonWriter.name("error_description").value(str2);
                }
                jsonWriter.endObject();
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public final void m894q(String str, InterfaceC0191k interfaceC0191k) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            jsonWriter.beginObject();
            jsonWriter.name("timestamp").value(f781e.mo89628b());
            jsonWriter.name("event").value(str);
            jsonWriter.name("components").beginArray();
            Iterator it = this.f783a.iterator();
            while (it.hasNext()) {
                jsonWriter.value((String) it.next());
            }
            jsonWriter.endArray();
            interfaceC0191k.mo876a(jsonWriter);
            jsonWriter.endObject();
            jsonWriter.flush();
            jsonWriter.close();
        } catch (IOException e10) {
            C0195o.m905d("unable to log", e10);
        }
        m884r(stringWriter.toString());
    }

    public C0192l() {
        throw null;
    }
}
