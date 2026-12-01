package com.baidu.mshield.utility;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.core.C4149b;
import com.baidu.mshield.p087ac.C4124F;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p089a.C4129d;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p092d.C4136b;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.qix.library.command.CommandCode;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.utility.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4165d {
    /* JADX INFO: renamed from: a */
    public static String m18223a(Context context, String str, String str2, boolean z10, boolean z11, boolean z12, String str3) throws Throwable {
        byte[] bytes;
        String strM17973a = "";
        if (!C4139a.m17997d(context)) {
            return "";
        }
        String[] strArrM18195i = C4162a.m18195i(context);
        String str4 = strArrM18195i[0];
        String str5 = strArrM18195i[1];
        String strValueOf = String.valueOf(new Date().getTime() / 1000);
        String strM18016a = C4146e.m18016a(str4 + strValueOf + str5);
        byte[] bArrM18035a = C4149b.m18035a();
        C4134a.m17967b("after get aesKey:".concat(new String(bArrM18035a)));
        C4134a.m17967b("after get aesKey:base64:" + Base64.encode(bArrM18035a, 0));
        if (TextUtils.isEmpty(str2)) {
            bytes = "".getBytes();
        } else {
            byte[] bArrM17942a = AbstractC4128c.m17942a(str2.getBytes());
            C4134a.m17967b("afterGzipPostBody,length=" + bArrM17942a.length);
            bytes = C4124F.getInstance().mo17927ae(bArrM17942a, bArrM18035a);
        }
        C4134a.m17967b("afterEncryptPostBody length=" + bytes.length + SystemInfoUtil.COMMA + new String(bytes));
        byte[] bytes2 = C4146e.m18016a(C4164c.m18212b(context)).getBytes();
        C4134a.m17967b("afterLoadRc4Key:".concat(new String(bytes2)));
        byte[] bArrMo17933re = C4124F.getInstance().mo17933re(bArrM18035a, bytes2);
        C4134a.m17967b("after ar:sKey length=" + bArrMo17933re.length);
        String strEncodeToString = Base64.encodeToString(bArrMo17933re, 0);
        C4134a.m17967b("after Base64:sKey=" + strEncodeToString);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("/250/");
        sb2.append(str4);
        sb2.append(WatchConstant.FAT_FS_ROOT);
        sb2.append(strValueOf);
        sb2.append(WatchConstant.FAT_FS_ROOT);
        sb2.append(strM18016a);
        if (!TextUtils.isEmpty(strEncodeToString)) {
            sb2.append("?skey=");
            sb2.append(URLEncoder.encode(strEncodeToString, DataUtil.UTF8));
        }
        C4134a.m17967b(sb2.toString());
        try {
            strM17973a = z12 ? new C4136b(context, null).m17973a(sb2.toString()) : new C4136b(context, null).m17975a(sb2.toString(), bytes);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
        C4134a.m17967b("r:" + strM17973a);
        if (z10 && TextUtils.isEmpty(strM17973a)) {
            m18225a(context);
            throw new NetworkErrorException("response is empty");
        }
        if (!z11) {
            return strM17973a;
        }
        JSONObject jSONObject = new JSONObject(strM17973a);
        String strOptString = jSONObject.optString("skey");
        C4134a.m17967b("base sKey from server:" + strOptString);
        byte[] bArrDecode = Base64.decode(strOptString, 0);
        C4134a.m17967b("after Base64 decode:server aeskey size=" + bArrDecode.length);
        byte[] bArrMo17932rd = C4124F.getInstance().mo17932rd(bArrDecode, bytes2);
        C4134a.m17967b("after dr aes key:size=".concat(new String(bArrMo17932rd)));
        String strOptString2 = jSONObject.optString("response");
        C4134a.m17967b("plugins:requestId:" + jSONObject.optString("request_id"));
        C4134a.m17967b("plugins:response Base64:" + strOptString2);
        byte[] bArrDecode2 = Base64.decode(strOptString2, 0);
        C4134a.m17967b("after Base64 decode:server aeskey size=" + bArrDecode2.length);
        byte[] bArrMo17926ad = C4124F.getInstance().mo17926ad(bArrDecode2, bArrMo17932rd);
        if (bArrDecode2.length > 0 && (bArrMo17926ad == null || bArrMo17926ad.length == 0)) {
            C4162a.m18193g(context);
            throw new NetworkErrorException("aes is fail");
        }
        String str6 = new String(bArrMo17926ad);
        C4134a.m17967b("sdk res:".concat(str6));
        return str6;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m18228b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m18229c(bArr, bArr2);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m18229c(byte[] bArr, byte[] bArr2) {
        byte[] bArrM18226a = m18226a(bArr2);
        byte[] bArr3 = new byte[bArr.length];
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < bArr.length; i12++) {
            i10 = (i10 + 1) & 255;
            byte b10 = bArrM18226a[i10];
            i11 = ((b10 & 255) + i11) & 255;
            bArrM18226a[i10] = bArrM18226a[i11];
            bArrM18226a[i11] = b10;
            byte b11 = (byte) (bArrM18226a[((bArrM18226a[i10] & 255) + (b10 & 255)) & 255] ^ bArr[i12]);
            bArr3[i12] = b11;
            bArr3[i12] = (byte) (b11 ^ CommandCode.COMMAND_SEND_HEALTH_DETECT);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    public static String m18221a(Context context, String str, String str2, boolean z10, boolean z11) throws Throwable {
        return m18223a(context, str, str2, z10, z11, false, "");
    }

    /* JADX INFO: renamed from: a */
    public static String m18222a(Context context, String str, String str2, boolean z10, boolean z11, String str3) throws Throwable {
        return m18223a(context, str, str2, z10, z11, false, str3);
    }

    /* JADX INFO: renamed from: a */
    public static String m18224a(Context context, String str, boolean z10, boolean z11) throws Throwable {
        return m18223a(context, str, "", z10, z11, true, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m18225a(Context context) {
        try {
            C4159a c4159aM18089a = C4159a.m18089a(context);
            if (System.currentTimeMillis() - c4159aM18089a.m18167y() > 86400000) {
                HashMap map = new HashMap();
                if (C4129d.m17947c(context)) {
                    map.put("0", Integer.valueOf(c4159aM18089a.m18090A() + 1));
                    map.put("1", Integer.valueOf(c4159aM18089a.m18168z()));
                } else {
                    map.put("0", Integer.valueOf(c4159aM18089a.m18090A()));
                    map.put("1", Integer.valueOf(c4159aM18089a.m18168z() + 1));
                }
                c4159aM18089a.m18122d(0);
                c4159aM18089a.m18126e(0);
                c4159aM18089a.m18140j();
                C4162a.m18183a(context, "1067112", map);
                return;
            }
            if (C4129d.m17947c(context)) {
                c4159aM18089a.m18117c(c4159aM18089a.m18090A() + 1);
            } else {
                c4159aM18089a.m18112b(c4159aM18089a.m18168z() + 1);
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m18227a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m18229c(bArr, bArr2);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m18226a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        for (int i10 = 0; i10 < 256; i10++) {
            bArr2[i10] = (byte) i10;
        }
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 256; i12++) {
            int i13 = bArr[length] & 255;
            byte b10 = bArr2[i12];
            i11 = (i13 + (b10 & 255) + i11) & 255;
            bArr2[i12] = bArr2[i11];
            bArr2[i11] = b10;
            length = (length + 1) % bArr.length;
        }
        return bArr2;
    }
}
