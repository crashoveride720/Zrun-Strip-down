package com.baidu.p051a;

import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.base.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.a.g */
/* JADX INFO: loaded from: classes.dex */
final class C2891g {

    /* JADX INFO: renamed from: a */
    private static volatile C2891g f13636a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f13637b = true;

    /* JADX INFO: renamed from: g */
    private static c f13638g;

    /* JADX INFO: renamed from: d */
    private String f13640d;

    /* JADX INFO: renamed from: f */
    private String f13642f;

    /* JADX INFO: renamed from: q */
    private int f13652q;

    /* JADX INFO: renamed from: r */
    private int f13653r;

    /* JADX INFO: renamed from: c */
    private String f13639c = "180.76.76.200";

    /* JADX INFO: renamed from: e */
    private String f13641e = "[240c:4006::6666]";

    /* JADX INFO: renamed from: h */
    private boolean f13643h = true;

    /* JADX INFO: renamed from: i */
    private long f13644i = 0;

    /* JADX INFO: renamed from: l */
    private final Object f13647l = new Object();

    /* JADX INFO: renamed from: m */
    private ArrayList<String> f13648m = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    private String f13649n = "";

    /* JADX INFO: renamed from: o */
    private String f13650o = "";

    /* JADX INFO: renamed from: p */
    private boolean f13651p = false;

    /* JADX INFO: renamed from: s */
    private int f13654s = 10;

    /* JADX INFO: renamed from: k */
    private final Object f13646k = new Object();

    /* JADX INFO: renamed from: j */
    private final HashSet<String> f13645j = new HashSet<>();

    /* JADX INFO: renamed from: com.baidu.a.g$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo12717a(int i10, d dVar, Map<String, e> map, String str);
    }

    /* JADX INFO: renamed from: com.baidu.a.g$c */
    public class c implements HostnameVerifier {
        private c() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify("httpdns.baidubce.com", sSLSession);
        }
    }

    /* JADX INFO: renamed from: com.baidu.a.g$d */
    public enum d {
        DNLIST_HOSTS,
        TAG_OF_HOSTS
    }

    /* JADX INFO: renamed from: com.baidu.a.g$e */
    public class e {

        /* JADX INFO: renamed from: b */
        private final ArrayList<String> f13666b;

        /* JADX INFO: renamed from: c */
        private final ArrayList<String> f13667c;

        /* JADX INFO: renamed from: d */
        private final long f13668d;

        public e(ArrayList<String> arrayList, ArrayList<String> arrayList2, long j10) {
            this.f13666b = arrayList;
            this.f13667c = arrayList2;
            this.f13668d = j10;
        }

        /* JADX INFO: renamed from: a */
        public ArrayList<String> m12722a() {
            return this.f13666b;
        }

        /* JADX INFO: renamed from: b */
        public ArrayList<String> m12723b() {
            return this.f13667c;
        }

        /* JADX INFO: renamed from: c */
        public long m12724c() {
            return this.f13668d;
        }
    }

    private C2891g() {
        f13638g = new c();
    }

    /* JADX INFO: renamed from: b */
    private String m12688b(String str, String str2, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString("msg");
        } catch (JSONException e10) {
            e10.printStackTrace();
            C2894j.m12725a("Httpdns request failed, host(%s), response has no msg in %s ", str2, str);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Map m12703a(String str, String str2) {
        ArrayList<String> arrayListM12684a;
        ArrayList<String> arrayListM12684a2;
        C2891g c2891g = this;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("serverip")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("serverip");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ipv4");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    c2891g.f13640d = jSONArrayOptJSONArray.optString(0);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("ipv6");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    c2891g.f13642f = "[" + jSONArrayOptJSONArray2.optString(0) + "]";
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 == null) {
                C2894j.m12725a("Httpdns request failed, hostsOrTag(%s), response has empty data", str2);
                return null;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("ipv4");
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("ipv6");
                long jM12676a = c2891g.m12676a(next, jSONObjectOptJSONObject4, jSONObjectOptJSONObject5);
                if (jM12676a < 0) {
                    map.put(next, null);
                } else {
                    String strM12688b = c2891g.m12688b("ipv4Obj", next, jSONObjectOptJSONObject4);
                    String strM12688b2 = c2891g.m12688b("ipv6Obj", next, jSONObjectOptJSONObject5);
                    if (strM12688b == null || strM12688b.isEmpty()) {
                        C2894j.m12725a("Host(%s) ipv4Msg(%s), will deprecated the ipv4List result", next, strM12688b);
                        arrayListM12684a = null;
                    } else {
                        arrayListM12684a = c2891g.m12684a("ipv4Obj", next, jSONObjectOptJSONObject4);
                    }
                    if (strM12688b2 == null || strM12688b2.isEmpty()) {
                        C2894j.m12725a("Host(%s) ipv6Msg(%s), will deprecated the ipv6List result", next, strM12688b2);
                        arrayListM12684a2 = null;
                    } else {
                        arrayListM12684a2 = c2891g.m12684a("ipv6Obj", next, jSONObjectOptJSONObject5);
                    }
                    if ((arrayListM12684a == null || arrayListM12684a.isEmpty()) && (arrayListM12684a2 == null || arrayListM12684a2.isEmpty())) {
                        C2894j.m12725a("Httpdns request failed, host(%s), response has no valid ip", next);
                        map.put(next, null);
                    } else {
                        map.put(next, c2891g.new e(arrayListM12684a, arrayListM12684a2, jM12676a));
                    }
                    c2891g = this;
                }
            }
            return map;
        } catch (JSONException e10) {
            e10.printStackTrace();
            C2894j.m12725a("Httpdns request failed, hostsOrTag(%s), response parse data json error", str2);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m12714d(String str) {
        String strM12654f = C2888d.m12654f(str);
        this.f13650o = strM12654f;
        if (strM12654f == null) {
            this.f13650o = str;
            f13637b = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public String m12715e() {
        boolean z10 = f13637b;
        String str = this.f13650o;
        return !z10 ? str : C2888d.m12655g(str);
    }

    /* JADX INFO: renamed from: c */
    public ArrayList m12711c() {
        return this.f13648m;
    }

    /* JADX INFO: renamed from: f */
    public boolean m12716f() {
        return this.f13651p;
    }

    /* JADX INFO: renamed from: c */
    public void m12712c(String str) {
        this.f13649n = str;
    }

    /* JADX INFO: renamed from: d */
    public int m12713d() {
        return this.f13654s;
    }

    /* JADX INFO: renamed from: b */
    public void m12709b() {
        this.f13652q = 0;
        this.f13653r = 0;
        this.f13640d = null;
        this.f13642f = null;
    }

    /* JADX INFO: renamed from: b */
    public void m12710b(boolean z10) {
        this.f13651p = z10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12690b(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0039 A[RETURN] */
    /* JADX INFO: renamed from: a */
    private long m12676a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        long j10;
        if (jSONObject != null) {
            try {
                j10 = jSONObject.getLong("ttl");
            } catch (JSONException e10) {
                e10.printStackTrace();
                C2894j.m12725a("Httpdns request failed, host(%s), response has no ttl, will use defaults ttl(60s)", str);
                return -1L;
            }
        } else {
            j10 = -1;
        }
        long j11 = jSONObject2 != null ? jSONObject2.getLong("ttl") : -1L;
        if (j10 > 0 && j11 > 0) {
            if (j10 < j11) {
                return j10;
            }
            return j11;
        }
        if (j10 <= 0) {
            if (j11 > 0) {
                return j11;
            }
            return -1L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: a */
    public static C2891g m12677a() {
        if (f13636a == null) {
            synchronized (C2891g.class) {
                try {
                    if (f13636a == null) {
                        f13636a = new C2891g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13636a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m12681a(InputStream inputStream, HttpURLConnection httpURLConnection) {
        String contentEncoding = httpURLConnection.getContentEncoding();
        if (contentEncoding != null) {
            try {
                if (contentEncoding.contains(Constants.CP_GZIP)) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int contentLength = httpURLConnection.getContentLength();
                    if (contentLength <= 0) {
                        contentLength = 1024;
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i10 = inputStream.read(bArr);
                            if (-1 == i10) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i10);
                        }
                    } else {
                        byte[] bArr2 = new byte[contentLength];
                        inputStream.read(bArr2);
                        byteArrayOutputStream.write(bArr2, 0, contentLength);
                    }
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    return m12683a(byteArrayOutputStream.toByteArray(), contentLength);
                }
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
                return null;
            } catch (IOException e11) {
                e11.printStackTrace();
                return null;
            }
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb2.toString();
            }
            sb2.append(line);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m12682a(String str, long j10) {
        return C2888d.m12653e(String.format("%s-%s-%d", str, m12715e(), Long.valueOf(j10)));
    }

    /* JADX INFO: renamed from: a */
    private String m12683a(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr), i10);
            do {
                int i11 = gZIPInputStream.read(bArr2, 0, i10);
                byteArrayOutputStream.write(bArr2, 0, i11);
                if (i11 == -1) {
                    break;
                }
            } while (!m12690b(byteArrayOutputStream.toString()));
            gZIPInputStream.close();
            return byteArrayOutputStream.toString();
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<String> m12684a(String str, String str2, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ip");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            C2894j.m12725a("Httpdns request warning, host(%s), response has no ip field in %s", str2, str);
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            String strOptString = jSONArrayOptJSONArray.optString(i10);
            if (strOptString == null || strOptString.isEmpty()) {
                C2894j.m12725a("Httpdns request warning, host(%s), response of data get ip error in %s", str2, str);
            } else if (C2888d.m12648a(strOptString) || C2888d.m12650b(strOptString)) {
                arrayList.add(strOptString);
            } else {
                C2894j.m12725a("Httpdns request warning, host(%s), response of data get invalid ip(%s) in %s", str2, strOptString, str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public Map m12704a(String str, String str2, d dVar) {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("isMsgOK", bool);
        map.put("isSignExpired", bool);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("msg");
            if (strOptString == null || strOptString.isEmpty()) {
                C2894j.m12725a("Httpdns request failed for %s(%s), response lack of msg", dVar.toString(), str2);
                return map;
            }
            if (!"SignatureExpired".equals(strOptString)) {
                if ("ok".equals(strOptString)) {
                    map.put("isMsgOK", Boolean.TRUE);
                    return map;
                }
                C2894j.m12725a("Httpdns request failed for %s(%s), response msg(%s) is not ok", dVar.toString(), str2, strOptString);
                return map;
            }
            int iOptInt = jSONObject.optInt("timestamp");
            if (iOptInt == 0) {
                C2894j.m12725a("Httpdns request failed for %s(%s), response get invalid timestamp", dVar.toString(), str2);
                return map;
            }
            this.f13644i = ((long) iOptInt) - (System.currentTimeMillis() / 1000);
            map.put("isSignExpired", Boolean.TRUE);
            return map;
        } catch (JSONException e10) {
            e10.printStackTrace();
            C2894j.m12725a("Httpdns request failed for %s(%s), response parse json error", dVar.toString(), str2);
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m12686a(Boolean bool) {
        try {
            if (bool.booleanValue()) {
                if (C2887c.m12635b()) {
                    int i10 = this.f13652q + 1;
                    this.f13652q = i10;
                    C2894j.m12725a("requestV4IDCFailNum: %s", Integer.valueOf(i10));
                } else if (C2887c.m12636c()) {
                    int i11 = this.f13653r + 1;
                    this.f13653r = i11;
                    C2894j.m12725a("requestV6IDCFailNum: %s", Integer.valueOf(i11));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12705a(String str) {
        synchronized (this.f13647l) {
            try {
                if (!this.f13648m.contains(str)) {
                    this.f13648m.add(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12706a(String str, d dVar, a aVar) {
        if (str == null || str.isEmpty()) {
            return;
        }
        synchronized (this.f13646k) {
            try {
                if (dVar.equals(d.DNLIST_HOSTS)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(Arrays.asList(str.split(SystemInfoUtil.COMMA)));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (this.f13645j.contains(str2)) {
                            C2894j.m12725a("Httpdns request request for host(%s) is in processing，will exclude it.", str2);
                            it.remove();
                        } else {
                            this.f13645j.add(str2);
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        sb2.append((String) arrayList.get(i10));
                        sb2.append(SystemInfoUtil.COMMA);
                    }
                    str = sb2.toString().replaceAll("^,*|,*$", "");
                }
                if (str != null && !str.isEmpty()) {
                    try {
                        C2895k.m12726a().m12727b().execute(new b(str, dVar, aVar));
                    } catch (RejectedExecutionException e10) {
                        e10.printStackTrace();
                        C2894j.m12725a("Httpdns request failed, host(%s), async tasks has exceed the maximum thread limit.", str);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12707a(ArrayList<String> arrayList, a aVar) {
        ArrayList arrayList2 = new ArrayList(new HashSet(arrayList));
        int i10 = 0;
        int i11 = 0;
        while (i10 < arrayList2.size()) {
            String str = "";
            int i12 = 0;
            while (true) {
                int i13 = this.f13654s;
                if (i12 >= i13 || (i10 = i12 + (i13 * i11)) >= arrayList2.size()) {
                    break;
                }
                str = str + ((String) arrayList2.get(i10)) + SystemInfoUtil.COMMA;
                i12++;
            }
            i11++;
            if (!str.isEmpty()) {
                String strSubstring = str.substring(0, str.length() - 1);
                C2894j.m12725a("Hosts for httpdns request is (%s) ", strSubstring);
                m12706a(strSubstring, d.DNLIST_HOSTS, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12708a(boolean z10) {
        this.f13643h = z10;
    }

    /* JADX INFO: renamed from: com.baidu.a.g$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: c */
        private String f13657c;

        /* JADX INFO: renamed from: d */
        private d f13658d;

        /* JADX INFO: renamed from: e */
        private a f13659e;

        /* JADX INFO: renamed from: a */
        public boolean f13655a = false;

        /* JADX INFO: renamed from: f */
        private boolean f13660f = false;

        public b(String str, d dVar, a aVar) {
            this.f13657c = str;
            this.f13658d = dVar;
            this.f13659e = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:53:0x014a  */
        /* JADX WARN: Code duplicated, block: B:55:0x014e  */
        /* JADX WARN: Code duplicated, block: B:57:0x0154  */
        /* JADX WARN: Code duplicated, block: B:58:0x015b  */
        /* JADX WARN: Code duplicated, block: B:60:0x0161  */
        /* JADX WARN: Code duplicated, block: B:63:0x0194 A[PHI: r1 r5
          0x0194: PHI (r1v7 java.net.HttpURLConnection) = (r1v25 java.net.HttpURLConnection), (r1v26 java.net.HttpURLConnection), (r1v27 java.net.HttpURLConnection) binds: [B:62:0x0192, B:68:0x01c7, B:70:0x01f2] A[DONT_GENERATE, DONT_INLINE]
          0x0194: PHI (r5v6 java.lang.Boolean) = (r5v47 java.lang.Boolean), (r5v48 java.lang.Boolean), (r5v49 java.lang.Boolean) binds: [B:62:0x0192, B:68:0x01c7, B:70:0x01f2] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:77:0x0208  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Boolean, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Type inference failed for: r1v24 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r5v25 */
        /* JADX WARN: Type inference failed for: r5v27, types: [com.baidu.a.g] */
        /* JADX WARN: Type inference failed for: r5v34 */
        /* JADX WARN: Type inference failed for: r5v35 */
        /* JADX WARN: Type inference failed for: r5v36 */
        /* JADX WARN: Type inference failed for: r5v37 */
        /* JADX WARN: Type inference failed for: r5v38 */
        /* JADX WARN: Type inference failed for: r5v39 */
        /* JADX WARN: Type inference failed for: r5v40 */
        /* JADX WARN: Type inference failed for: r5v41 */
        /* JADX WARN: Type inference failed for: r5v42 */
        /* JADX WARN: Type inference failed for: r5v43 */
        /* JADX WARN: Type inference failed for: r5v44 */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: a */
        private void m12721a(String str) {
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnection2;
            HttpURLConnection httpURLConnection3;
            Boolean bool;
            HttpURLConnection httpURLConnection4;
            ?? r10;
            HttpURLConnection httpURLConnection5;
            d dVar;
            a aVar;
            ?? r11;
            ?? r12;
            ?? r13;
            Map<String, e> map = new HashMap<>();
            ?? r14 = Boolean.TRUE;
            try {
                try {
                    URL url = new URL(str);
                    if (C2891g.this.f13643h) {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                        httpsURLConnection.setRequestProperty("Host", "httpdns.baidubce.com");
                        httpsURLConnection.setHostnameVerifier(C2891g.f13638g);
                        httpURLConnection5 = httpsURLConnection;
                    } else {
                        httpURLConnection5 = (HttpURLConnection) url.openConnection();
                    }
                    try {
                        httpURLConnection5.setRequestMethod("GET");
                        httpURLConnection5.setReadTimeout(30000);
                        httpURLConnection5.setConnectTimeout(30000);
                        httpURLConnection5.setRequestProperty("connection", "Keep-Alive");
                        httpURLConnection5.setRequestProperty("Accept-Encoding", "gzip, deflate");
                        httpURLConnection5.connect();
                        int responseCode = httpURLConnection5.getResponseCode();
                        InputStream errorStream = responseCode >= 400 ? httpURLConnection5.getErrorStream() : httpURLConnection5.getInputStream();
                        if (errorStream != null) {
                            String strM12681a = C2891g.this.m12681a(errorStream, httpURLConnection5);
                            C2894j.m12725a("Response data is : %s", strM12681a);
                            if (strM12681a == null) {
                                Boolean bool2 = Boolean.FALSE;
                                C2891g.this.m12686a(Boolean.valueOf(this.f13660f));
                                C2894j.m12725a("Httpdns request failed for %s(%s), get empty response data", this.f13658d.toString(), this.f13657c);
                                this.f13659e.mo12717a(-1, this.f13658d, null, this.f13657c);
                                httpURLConnection5.disconnect();
                                return;
                            }
                            Map mapM12704a = C2891g.this.m12704a(strM12681a, this.f13657c, this.f13658d);
                            if (mapM12704a.get("isSignExpired").equals(r14)) {
                                this.f13655a = true;
                                httpURLConnection5.disconnect();
                                if (this.f13660f) {
                                    if (C2887c.m12635b()) {
                                        C2891g.this.f13652q = 0;
                                        return;
                                    } else {
                                        if (C2887c.m12636c()) {
                                            C2891g.this.f13653r = 0;
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            if (mapM12704a.get("isMsgOK").equals(r14) && responseCode == 200) {
                                ?? r15 = C2891g.this;
                                map = r15.m12703a(strM12681a, this.f13657c);
                                r13 = r14;
                                r12 = r15;
                            } else {
                                a aVar2 = this.f13659e;
                                dVar = this.f13658d;
                                r11 = r14;
                                aVar = aVar2;
                            }
                            httpURLConnection5.disconnect();
                            r10 = r12;
                            if (r13.booleanValue()) {
                                r10 = r12;
                                if (this.f13660f) {
                                    if (C2887c.m12635b()) {
                                        C2891g.this.f13652q = 0;
                                        r10 = r12;
                                    } else {
                                        r10 = r12;
                                        if (C2887c.m12636c()) {
                                            C2891g.this.f13653r = 0;
                                            r10 = r12;
                                        }
                                    }
                                }
                            }
                            if (map != null || map.isEmpty()) {
                                a aVar3 = this.f13659e;
                                d dVar2 = this.f13658d;
                                String str2 = this.f13657c;
                                aVar3.mo12717a(-1, dVar2, null, str2);
                                r14 = str2;
                            } else {
                                a aVar4 = this.f13659e;
                                d dVar3 = this.f13658d;
                                aVar4.mo12717a(0, dVar3, map, this.f13657c);
                                r14 = dVar3;
                            }
                        }
                        Boolean bool3 = Boolean.FALSE;
                        C2891g.this.m12686a(Boolean.valueOf(this.f13660f));
                        C2894j.m12725a("Httpdns request failed for %s(%s), get null response stream", this.f13658d.toString(), this.f13657c);
                        a aVar5 = this.f13659e;
                        dVar = this.f13658d;
                        r11 = bool3;
                        aVar = aVar5;
                        aVar.mo12717a(-1, dVar, null, this.f13657c);
                        r13 = r11;
                        r12 = aVar;
                        httpURLConnection5.disconnect();
                        r10 = r12;
                        if (r13.booleanValue()) {
                            r10 = r12;
                            if (this.f13660f) {
                                if (C2887c.m12635b()) {
                                    C2891g.this.f13652q = 0;
                                    r10 = r12;
                                } else {
                                    r10 = r12;
                                    if (C2887c.m12636c()) {
                                        C2891g.this.f13653r = 0;
                                        r10 = r12;
                                    }
                                }
                            }
                        }
                    } catch (IOException e10) {
                        httpURLConnection3 = httpURLConnection5;
                        e = e10;
                        e.printStackTrace();
                        Boolean bool4 = Boolean.FALSE;
                        C2891g.this.m12686a(Boolean.valueOf(this.f13660f));
                        C2894j.m12725a("Httpdns request failed for %s(%s), caught network IOException", this.f13658d.toString(), this.f13657c);
                        this.f13659e.mo12717a(-1, this.f13658d, null, this.f13657c);
                        r10 = bool4;
                        httpURLConnection4 = httpURLConnection3;
                        bool = bool4;
                        if (httpURLConnection3 != null) {
                            httpURLConnection4.disconnect();
                            r10 = bool;
                        }
                    } catch (ArrayIndexOutOfBoundsException e11) {
                        httpURLConnection2 = httpURLConnection5;
                        e = e11;
                        e.printStackTrace();
                        Boolean bool5 = Boolean.FALSE;
                        C2891g.this.m12686a(Boolean.valueOf(this.f13660f));
                        C2894j.m12725a("Httpdns request failed for %s(%s), caught ArrayIndexOutOfBoundsException", this.f13658d.toString(), this.f13657c);
                        this.f13659e.mo12717a(-1, this.f13658d, null, this.f13657c);
                        r10 = bool5;
                        if (httpURLConnection2 != null) {
                            httpURLConnection4 = httpURLConnection2;
                            bool = bool5;
                            httpURLConnection4.disconnect();
                            r10 = bool;
                        }
                    } catch (Throwable th2) {
                        httpURLConnection = httpURLConnection5;
                        th = th2;
                        th.printStackTrace();
                        Boolean bool6 = Boolean.FALSE;
                        C2891g.this.m12686a(Boolean.valueOf(this.f13660f));
                        C2894j.m12725a("Httpdns request failed for %s(%s), caught Exception", this.f13658d.toString(), this.f13657c);
                        this.f13659e.mo12717a(-1, this.f13658d, null, this.f13657c);
                        r10 = bool6;
                        httpURLConnection4 = httpURLConnection;
                        bool = bool6;
                        if (httpURLConnection != null) {
                            httpURLConnection4.disconnect();
                            r10 = bool;
                        }
                    }
                } catch (Throwable th3) {
                    if (r14 != 0) {
                        r14.disconnect();
                    }
                    if (r10.booleanValue() && this.f13660f) {
                        if (C2887c.m12635b()) {
                            C2891g.this.f13652q = 0;
                        } else if (C2887c.m12636c()) {
                            C2891g.this.f13653r = 0;
                        }
                    }
                    throw th3;
                }
            } catch (IOException e12) {
                e = e12;
                httpURLConnection3 = null;
            } catch (ArrayIndexOutOfBoundsException e13) {
                e = e13;
                httpURLConnection2 = null;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
            }
            if (map != null) {
                a aVar6 = this.f13659e;
                d dVar4 = this.f13658d;
                String str3 = this.f13657c;
                aVar6.mo12717a(-1, dVar4, null, str3);
                r14 = str3;
            } else {
                a aVar7 = this.f13659e;
                d dVar5 = this.f13658d;
                String str4 = this.f13657c;
                aVar7.mo12717a(-1, dVar5, null, str4);
                r14 = str4;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            m12720a();
            if (this.f13655a) {
                C2894j.m12725a("Retry for %s(%s).", this.f13658d.toString(), this.f13657c);
                m12720a();
            }
            synchronized (C2891g.this.f13646k) {
                try {
                    if (!this.f13658d.equals(d.TAG_OF_HOSTS)) {
                        for (String str : this.f13657c.split(SystemInfoUtil.COMMA)) {
                            C2891g.this.f13645j.remove(str);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            synchronized (C2891g.this.f13647l) {
                try {
                    if (this.f13658d.equals(d.DNLIST_HOSTS)) {
                        for (String str2 : this.f13657c.split(SystemInfoUtil.COMMA)) {
                            C2891g.this.f13648m.remove(str2);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private String m12719a(String str, d dVar) {
            String strM12718a;
            String str2;
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + 300 + C2891g.this.f13644i;
            String strM12682a = C2891g.this.m12682a(str, jCurrentTimeMillis);
            if (strM12682a == null) {
                return null;
            }
            if (C2887c.m12635b()) {
                strM12718a = m12718a(C2891g.this.f13640d, C2891g.this.f13652q);
                if (strM12718a == null) {
                    strM12718a = C2891g.this.f13639c;
                    this.f13660f = false;
                    C2894j.m12725a("Using BGPServerIp(%s)", C2891g.this.f13639c);
                }
                str2 = C2887c.m12636c() ? "dual_stack" : "ipv4";
            } else {
                if (!C2887c.m12636c()) {
                    return null;
                }
                strM12718a = m12718a(C2891g.this.f13642f, C2891g.this.f13653r);
                if (strM12718a == null) {
                    strM12718a = C2891g.this.f13641e;
                    this.f13660f = false;
                    C2894j.m12725a("Using BGPServerIp(%s)", C2891g.this.f13641e);
                }
                str2 = "ipv6";
            }
            String str3 = str2;
            String str4 = strM12718a;
            boolean zEquals = dVar.equals(d.TAG_OF_HOSTS);
            C2891g c2891g = C2891g.this;
            String str5 = zEquals ? String.format("%s/v4/resolve?account_id=%s&tag=%s&sign=%s&t=%d&sdk_ver=%s&os_type=%s&alt_server_ip=true&type=%s", str4, c2891g.f13649n, str, strM12682a, Long.valueOf(jCurrentTimeMillis), "1.3", HttpConstants.OS_TYPE_VALUE, str3) : String.format("%s/v4/resolve?account_id=%s&dn=%s&sign=%s&t=%d&sdk_ver=%s&os_type=%s&alt_server_ip=true&type=%s", str4, c2891g.f13649n, str, strM12682a, Long.valueOf(jCurrentTimeMillis), "1.3", HttpConstants.OS_TYPE_VALUE, str3);
            return C2891g.this.f13643h ? String.format("https://%s", str5) : String.format("http://%s", str5);
        }

        /* JADX INFO: renamed from: a */
        private void m12720a() {
            String strM12719a = m12719a(this.f13657c, this.f13658d);
            C2894j.m12725a("Request url is :%s", strM12719a);
            if (strM12719a != null) {
                m12721a(strM12719a);
            } else {
                this.f13659e.mo12717a(-1, this.f13658d, null, this.f13657c);
                C2894j.m12725a("Httpdns request failed for  %s(%s), get url error", this.f13658d.toString(), this.f13657c);
            }
        }

        /* JADX INFO: renamed from: a */
        private String m12718a(String str, int i10) {
            if (str == null || i10 >= 3) {
                return null;
            }
            this.f13660f = true;
            C2894j.m12725a("Using IDCServerIP(%s)", str);
            return str;
        }
    }
}
