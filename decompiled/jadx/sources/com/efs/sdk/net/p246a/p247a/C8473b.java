package com.efs.sdk.net.p246a.p247a;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.NetManager;
import com.efs.sdk.net.p246a.C8471a;
import com.efs.sdk.net.p246a.C8482c;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: renamed from: com.efs.sdk.net.a.a.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8473b {

    /* JADX INFO: renamed from: a */
    Map<String, Long> f41266a = new HashMap();

    /* JADX INFO: renamed from: a */
    private static ByteArrayOutputStream m44767a(InputStream inputStream, C8482c c8482c, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i10 = inputStream.read(bArr);
                if (i10 < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            } catch (IOException e10) {
                Log.m44025e("NetTrace-Interceptor", "parse and save body, e is ".concat(String.valueOf(e10)));
            }
        }
        byteArrayOutputStream.flush();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        BufferedReader bufferedReader = Constants.CP_GZIP.equals(str) ? new BufferedReader(new InputStreamReader(new GZIPInputStream(byteArrayInputStream))) : new BufferedReader(new InputStreamReader(byteArrayInputStream));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb2.append(line + '\n');
        }
        String string = sb2.toString();
        try {
            if (NetManager.getNetConfigManager().getNetResponseBodyCollectState() && string.getBytes().length < 10240 && (c8482c.f41295j.contains("application/json") || c8482c.f41295j.contains("application/x-www-form-urlencoded") || c8482c.f41295j.contains("text/plain"))) {
                c8482c.f41296k = string;
            }
        } catch (Throwable unused) {
        }
        c8482c.f41298m = string.getBytes().length;
        return byteArrayOutputStream;
    }

    /* JADX INFO: renamed from: a */
    public static InputStream m44768a(String str, String str2, String str3, InputStream inputStream) {
        Log.m44029i("NetTrace-Interceptor", "save interpret response stream");
        C8482c c8482cM44762a = C8471a.m44760a().m44762a(str);
        c8482cM44762a.f41295j = str2;
        if (str2 != null && (str2.contains(TextBundle.TEXT_ENTRY) || str2.contains(BodyData.TYPE_JSON))) {
            ByteArrayOutputStream byteArrayOutputStreamM44767a = m44767a(inputStream, c8482cM44762a, str3);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStreamM44767a.toByteArray());
            try {
                byteArrayOutputStreamM44767a.close();
                return byteArrayInputStream;
            } catch (IOException e10) {
                Log.m44025e("NetTrace-Interceptor", "save interpret response stream, e is ".concat(String.valueOf(e10)));
                return byteArrayInputStream;
            }
        }
        c8482cM44762a.f41298m = 0L;
        return inputStream;
    }

    /* JADX INFO: renamed from: a */
    public static long m44766a(InterfaceC8477f.b bVar) {
        try {
            byte[] bArrMo44750d = bVar.mo44750d();
            if (bArrMo44750d != null) {
                return bArrMo44750d.length;
            }
            return 0L;
        } catch (IOException | OutOfMemoryError e10) {
            e10.printStackTrace();
            return 0L;
        }
    }
}
