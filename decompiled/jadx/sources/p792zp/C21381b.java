package p792zp;

import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.Closeable;
import java.io.IOException;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import p339fq.C13797b;
import p379hq.AbstractC14426j;
import p614rp.C18231j;

/* JADX INFO: renamed from: zp.b */
/* JADX INFO: loaded from: classes6.dex */
public class C21381b {

    /* JADX INFO: renamed from: a */
    public static String f103413a;

    /* JADX INFO: renamed from: a */
    public static ResponseBody m99592a(ResponseBody responseBody) throws IOException {
        C18231j c18231j = new C18231j();
        responseBody.source().mo88622Q(c18231j);
        return ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), c18231j);
    }

    /* JADX INFO: renamed from: b */
    public static void m99593b(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                Util.closeQuietly(closeable);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static CookieJar m99594c(OkHttpClient okHttpClient) {
        return okHttpClient.cookieJar();
    }

    /* JADX INFO: renamed from: d */
    public static String m99595d() {
        String str = f103413a;
        if (str != null) {
            return str;
        }
        try {
            try {
                byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                String str2 = (String) Util.class.getDeclaredField("userAgent").get(null);
                f103413a = str2;
                return str2;
            } catch (Throwable th2) {
                th2.printStackTrace();
                f103413a = "okhttp/x.x.x";
                return "okhttp/x.x.x";
            }
        } catch (Throwable unused) {
            Class<?> cls = Class.forName("okhttp3.internal.Version");
            try {
                String str3 = (String) cls.getDeclaredField("userAgent").get(null);
                f103413a = str3;
                return str3;
            } catch (Exception unused2) {
                String str4 = (String) cls.getDeclaredMethod("userAgent", null).invoke(null, null);
                f103413a = str4;
                return str4;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m99596e(Response response) {
        return !SpeechSynthesizer.PARAM_CLOSE_UPLOG.equals(response.request().header(AbstractC14426j.f79252a));
    }

    /* JADX INFO: renamed from: f */
    public static int m99597f(String str) {
        String[] strArrSplit = m99595d().split(WatchConstant.FAT_FS_ROOT);
        return m99601j(strArrSplit[strArrSplit.length - 1], str);
    }

    /* JADX INFO: renamed from: g */
    public static long m99598g(Response response) {
        return response.receivedResponseAtMillis();
    }

    /* JADX INFO: renamed from: h */
    public static Request m99599h(Response response) {
        return response.request();
    }

    /* JADX INFO: renamed from: i */
    public static ResponseBody m99600i(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        if (response.isSuccessful()) {
            return responseBodyBody;
        }
        try {
            throw new C13797b(response.newBuilder().body(m99592a(responseBodyBody)).build());
        } catch (Throwable th2) {
            responseBodyBody.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m99601j(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        int iCompareTo = 0;
        for (int i10 = 0; i10 < iMin; i10++) {
            String str3 = strArrSplit[i10];
            String str4 = strArrSplit2[i10];
            int length = str3.length() - str4.length();
            iCompareTo = length == 0 ? str3.compareTo(str4) : length;
            if (iCompareTo != 0) {
                break;
            }
        }
        return iCompareTo != 0 ? iCompareTo : strArrSplit.length - strArrSplit2.length;
    }
}
