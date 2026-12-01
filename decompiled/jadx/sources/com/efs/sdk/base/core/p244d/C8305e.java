package com.efs.sdk.base.core.p244d;

import android.text.TextUtils;
import com.baidu.tts.client.SpeechSynthesizer;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p240b.InterfaceC8271d;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p245a.C8315d;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.efs.sdk.base.core.d.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C8305e implements InterfaceC8271d {
    @Override // com.efs.sdk.base.core.p240b.InterfaceC8271d
    /* JADX INFO: renamed from: a */
    public final HttpResponse mo43928a(LogDto logDto, boolean z10) {
        try {
            C8303c c8303c = C8306f.a.f40205a.f40201a;
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String strMd5 = EncodeUtil.md5(c8303c.f40194b + c8303c.f40195c + strValueOf + "AppChk#2014");
            StringBuilder sb2 = new StringBuilder();
            String str = c8303c.f40193a;
            if (str.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP)) {
                sb2.append(str);
                sb2.append("?chk=");
            } else {
                sb2.append(str);
                sb2.append("?chk=");
            }
            sb2.append(strMd5.substring(strMd5.length() - 8));
            sb2.append("&vno=");
            sb2.append(strValueOf);
            sb2.append("&uuid=");
            sb2.append(c8303c.f40195c);
            sb2.append("&app=");
            sb2.append(c8303c.f40194b);
            sb2.append("&zip=gzip");
            String string = sb2.toString();
            int length = 0;
            byte[] data = new byte[0];
            if (logDto.getLogBodyType() == 0) {
                data = logDto.getData();
                length = data.length;
            } else if (1 == logDto.getLogBodyType()) {
                data = FileUtil.read(logDto.getFile().getPath());
                length = data.length;
            }
            HashMap map = new HashMap();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Content-Length", String.valueOf(length));
            C8315d c8315dM44063a = new C8315d(string).m44063a(map);
            c8315dM44063a.f40244a.f40238c = data;
            HttpResponse httpResponseM44059b = c8315dM44063a.m44060a().m44059b();
            m44012a(httpResponseM44059b);
            if (!httpResponseM44059b.succ) {
                Log.m44029i("efs.base", "wa upload fail, resp is " + httpResponseM44059b.toString());
                return httpResponseM44059b;
            }
            Log.m44029i("efs.base", "wa upload succ, " + httpResponseM44059b.toString());
            FileUtil.delete(logDto.getFile());
            return httpResponseM44059b;
        } catch (Throwable th2) {
            HttpResponse httpResponse = 0 == 0 ? new HttpResponse() : null;
            Log.m44026e("efs.wa.send", "get file size error", th2);
            return httpResponse;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m44012a(HttpResponse httpResponse) {
        if (httpResponse == null || TextUtils.isEmpty(httpResponse.data)) {
            return;
        }
        for (String str : httpResponse.data.split("`")) {
            String[] strArrSplit = str.split("=");
            if (strArrSplit.length >= 2) {
                if (strArrSplit[0].equalsIgnoreCase("retcode")) {
                    httpResponse.setBizCode(strArrSplit[1]);
                } else {
                    ((Map) httpResponse.extra).put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
    }
}
