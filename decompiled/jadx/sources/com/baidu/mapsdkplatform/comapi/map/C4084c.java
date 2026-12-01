package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.mapsdkplatform.comapi.commonutils.p085b.C4080c;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4084c {

    /* JADX INFO: renamed from: a */
    private static final String f20424a = "c";

    /* JADX INFO: renamed from: b */
    private AsyncHttpClient f20425b;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.c$a */
    public class a extends HttpClient.ProtoResultCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f20426a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f20427b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ c f20428c;

        public a(Context context, String str, c cVar) {
            this.f20426a = context;
            this.f20427b = str;
            this.f20428c = cVar;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            String strM17713a = C4084c.this.m17713a(this.f20426a, this.f20427b);
            if (!C4084c.this.m17731b(strM17713a)) {
                strM17713a = null;
            }
            c cVar = this.f20428c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), strM17713a);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("CustomMap failed error = " + httpStateError.ordinal());
            }
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            C4084c.this.m17719a(this.f20426a, str, this.f20427b, this.f20428c);
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("CustomMap result = " + str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.c$c */
    public interface c {
        void onCustomMapStyleLoadFailed(int i10, String str, String str2);

        void onCustomMapStyleLoadSuccess(boolean z10, String str);

        void onPreLoadLastCustomMapStyle(String str);
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.c$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private static final C4084c f20436a = new C4084c(null);
    }

    private C4084c() {
        this.f20425b = new AsyncHttpClient();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m17725a(Context context, File file, String str) throws Throwable {
        if (file == null || context == null) {
            return false;
        }
        ZipFile zipFile = null;
        try {
            try {
                try {
                    ZipFile zipFile2 = new ZipFile(file.getAbsoluteFile());
                    try {
                        ZipEntry entry = zipFile2.getEntry(str + ".sty");
                        if (entry == null) {
                            try {
                                zipFile2.close();
                                return false;
                            } catch (IOException e10) {
                                Log.e(f20424a, "Close zipFile failed", e10);
                                return false;
                            }
                        }
                        boolean zM17728a = m17728a(zipFile2.getInputStream(entry), new FileOutputStream(new File(m17713a(context, str))));
                        file.delete();
                        try {
                            zipFile2.close();
                            return zM17728a;
                        } catch (IOException e11) {
                            Log.e(f20424a, "Close zipFile failed", e11);
                            return zM17728a;
                        }
                    } catch (FileNotFoundException e12) {
                        e = e12;
                        zipFile = zipFile2;
                        Log.e(f20424a, "unzip style file FileNotFoundException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (IOException e13) {
                        e = e13;
                        zipFile = zipFile2;
                        Log.e(f20424a, "unzip style file IOException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (IllegalStateException e14) {
                        e = e14;
                        zipFile = zipFile2;
                        Log.e(f20424a, "unzip style file IllegalStateException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (NullPointerException e15) {
                        e = e15;
                        zipFile = zipFile2;
                        Log.e(f20424a, "unzip style file NullPointerException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (SecurityException e16) {
                        e = e16;
                        zipFile = zipFile2;
                        Log.e(f20424a, "unzip style file SecurityException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (ZipException e17) {
                        e = e17;
                        zipFile = zipFile2;
                        Log.e(f20424a, "unzip style file ZipException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (Exception unused) {
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException e18) {
                                Log.e(f20424a, "Close zipFile failed", e18);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e19) {
                    Log.e(f20424a, "Close zipFile failed", e19);
                    return false;
                }
            } catch (FileNotFoundException e20) {
                e = e20;
            } catch (IOException e21) {
                e = e21;
            } catch (IllegalStateException e22) {
                e = e22;
            } catch (NullPointerException e23) {
                e = e23;
            } catch (SecurityException e24) {
                e = e24;
            } catch (ZipException e25) {
                e = e25;
            } catch (Exception unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: b */
    private String m17729b(Context context, String str) {
        if (!m17731b(m17713a(context, str))) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray(m17712a(context));
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String strOptString = ((JSONObject) jSONArray.opt(i10)).optString(str);
                if (!TextUtils.isEmpty(strOptString)) {
                    return strOptString;
                }
            }
        } catch (JSONException unused) {
        }
        return "";
    }

    public /* synthetic */ C4084c(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: b */
    private void m17730b(Context context, String str, String str2, c cVar) {
        this.f20425b.get(str, new a(context, str2, cVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m17731b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.c$b */
    public class b implements C4080c.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f20430a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f20431b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ c f20432c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f20433d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f20434e;

        public b(Context context, String str, c cVar, String str2, String str3) {
            this.f20430a = context;
            this.f20431b = str;
            this.f20432c = cVar;
            this.f20433d = str2;
            this.f20434e = str3;
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p085b.C4080c.d
        /* JADX INFO: renamed from: a */
        public void mo17533a(File file) throws Throwable {
            boolean zM17725a = C4084c.this.m17725a(this.f20430a, file, this.f20431b);
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("CustomMap loadStyleFile success ret = " + zM17725a);
            }
            if (zM17725a) {
                C4084c.this.m17718a(this.f20430a, this.f20431b, this.f20433d);
                if (this.f20432c != null) {
                    this.f20432c.onCustomMapStyleLoadSuccess(true, C4084c.this.m17731b(this.f20434e) ? this.f20434e : null);
                    return;
                }
                return;
            }
            c cVar = this.f20432c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "UnZipStyleFile onFailed", null);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p085b.C4080c.d
        /* JADX INFO: renamed from: a */
        public void mo17532a() {
            c cVar = this.f20432c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "loadStyleFile onFailed", null);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                C4077a.m17512a().m17515a("CustomMap loadStyleFile failed");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4084c m17711a() {
        return d.f20436a;
    }

    /* JADX INFO: renamed from: a */
    public void m17732a(Context context, String str, c cVar) {
        m17721a(context, str, true, cVar);
    }

    /* JADX INFO: renamed from: a */
    private void m17721a(Context context, String str, boolean z10, c cVar) {
        String strM17713a = m17713a(context, str);
        if (!m17731b(strM17713a)) {
            strM17713a = null;
        }
        if (cVar != null) {
            cVar.onPreLoadLastCustomMapStyle(strM17713a);
        }
        if (!NetworkUtil.isNetworkAvailable(context)) {
            if (cVar != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.NETWORK_ERROR;
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), strM17713a);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM17714a = m17714a(context, str, z10);
        if (TextUtils.isEmpty(strM17714a)) {
            Log.e(f20424a, "build request url failed");
        } else {
            m17730b(context, strM17714a, str, cVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m17714a(Context context, String str, boolean z10) {
        if (context == null) {
            return "";
        }
        String strM17729b = m17729b(context, str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("style_id", str);
        if (z10) {
            linkedHashMap.put("type", "publish");
        } else {
            linkedHashMap.put("type", "edit");
        }
        linkedHashMap.put("md5", strM17729b);
        linkedHashMap.put("token", SyncSysInfo.getAuthToken());
        String str2 = m17717a(linkedHashMap) + SyncSysInfo.getPhoneInfo();
        return m17716a("api.map.baidu.com/sdkproxy/v2/lbs_androidsdk/custom/v2/getjsonstyle") + "?" + (str2 + "&sign=" + AppMD5.getSignMD5String(str2));
    }

    /* JADX INFO: renamed from: a */
    private String m17717a(Map<String, String> map) {
        if (map.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (String str : map.keySet()) {
            String strEncodeUrlParamsValue = AppMD5.encodeUrlParamsValue(map.get(str));
            if (i10 == 0) {
                sb2.append(str);
                sb2.append("=");
                sb2.append(strEncodeUrlParamsValue);
            } else {
                sb2.append("&");
                sb2.append(str);
                sb2.append("=");
                sb2.append(strEncodeUrlParamsValue);
            }
            i10++;
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m17716a(String str) {
        if (HttpClient.isHttpsEnable) {
            return BNWebViewClient.URL_HTTPS_PREFIX + str;
        }
        return BNWebViewClient.URL_HTTP_PREFIX + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m17719a(Context context, String str, String str2, c cVar) {
        String strM17713a = m17713a(context, str2);
        String str3 = m17731b(strM17713a) ? strM17713a : null;
        if (TextUtils.isEmpty(str)) {
            if (cVar != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.SERVER_ERROR;
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), str3);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("message");
            if (!m17724a(iOptInt, strM17713a)) {
                if (cVar != null) {
                    cVar.onCustomMapStyleLoadSuccess(false, str3);
                }
            } else {
                if (iOptInt != 0) {
                    if (cVar != null) {
                        cVar.onCustomMapStyleLoadFailed(iOptInt, strOptString, str3);
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                    m17720a(context, jSONObjectOptJSONObject.optString("pb_url", ""), str2, jSONObjectOptJSONObject.optString("md5", ""), cVar);
                } else if (cVar != null) {
                    cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.SERVER_ERROR.ordinal(), "custom style data is null", str3);
                }
            }
        } catch (JSONException unused) {
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "parse response result failed", str3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m17724a(int i10, String str) {
        return (103 == i10 && m17731b(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m17713a(Context context, String str) {
        if (context == null) {
            return null;
        }
        return context.getFilesDir().getAbsolutePath() + File.separator + "sc_sty_" + str + ".sty";
    }

    /* JADX INFO: renamed from: a */
    private void m17720a(Context context, String str, String str2, String str3, c cVar) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        String strM17716a = m17716a(str);
        String strM17713a = m17713a(context, str2);
        new C4080c().m17529a(strM17716a, context.getFilesDir().getAbsolutePath(), str2 + OTAManager.OTA_ZIP_SUFFIX, 2, new b(context, str2, cVar, str3, strM17713a));
    }

    /* JADX INFO: renamed from: a */
    private String m17712a(Context context) throws Throwable {
        BufferedReader bufferedReader = null;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        if (!file.exists()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            sb2.append(line);
                        } else {
                            try {
                                break;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                    } catch (IOException e11) {
                        e = e11;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        return "";
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
                return sb2.toString();
            } catch (IOException e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m17718a(Context context, String str, String str2) throws Throwable {
        JSONArray jSONArray;
        if (context == null) {
            return;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        String strM17712a = m17712a(context);
        PrintWriter printWriter = null;
        try {
            try {
                if (TextUtils.isEmpty(strM17712a)) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(strM17712a);
                }
                int length = jSONArray.length();
                if (length == 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, str2);
                    jSONArray.put(jSONObject);
                } else {
                    int i10 = 0;
                    JSONObject jSONObject2 = null;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        }
                        jSONObject2 = (JSONObject) jSONArray.opt(i10);
                        if (jSONObject2 != null && jSONObject2.has(str)) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 != -1 && jSONObject2 != null) {
                        jSONObject2.put(str, str2);
                        jSONArray.put(i10, jSONObject2);
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(str, str2);
                        jSONArray.put(jSONObject3);
                    }
                }
                PrintWriter printWriter2 = new PrintWriter(new FileWriter(file.getAbsoluteFile()));
                try {
                    printWriter2.write(jSONArray.toString());
                    printWriter2.close();
                } catch (Exception e10) {
                    e = e10;
                    printWriter = printWriter2;
                    e.printStackTrace();
                    if (printWriter != null) {
                        printWriter.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    printWriter = printWriter2;
                    if (printWriter != null) {
                        printWriter.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m17728a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException, NullPointerException {
        if (inputStream == null || fileOutputStream == null) {
            return false;
        }
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i10);
            } catch (Throwable th2) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    Log.e(f20424a, "Close InputStream error", e10);
                }
                try {
                    fileOutputStream.close();
                    throw th2;
                } catch (IOException e11) {
                    Log.e(f20424a, "Close OutputStream error", e11);
                    throw th2;
                }
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e12) {
            Log.e(f20424a, "Close InputStream error", e12);
        }
        try {
            fileOutputStream.close();
            return true;
        } catch (IOException e13) {
            Log.e(f20424a, "Close OutputStream error", e13);
            return true;
        }
    }
}
