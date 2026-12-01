package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class yb2 implements h93 {

    /* JADX INFO: renamed from: e */
    public static final Pattern f60179e = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);

    /* JADX INFO: renamed from: a */
    public final String f60180a;

    /* JADX INFO: renamed from: b */
    public final xa3 f60181b;

    /* JADX INFO: renamed from: c */
    public final hb3 f60182c;

    /* JADX INFO: renamed from: d */
    public final iy0 f60183d;

    public yb2(String str, hb3 hb3Var, xa3 xa3Var, iy0 iy0Var) {
        this.f60180a = str;
        this.f60182c = hb3Var;
        this.f60181b = xa3Var;
        this.f60183d = iy0Var;
    }

    @Override // com.google.android.gms.internal.ads.h93
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo48183a(Object obj) throws Exception {
        g72 g72Var;
        String strJoin;
        byte[] bArr;
        JSONObject jSONObjectM57319a;
        String strConcat;
        wb2 wb2Var = (wb2) obj;
        int iOptInt = wb2Var.m57319a().optInt("http_timeout_millis", 60000);
        cm0 cm0VarM57320b = wb2Var.m57320b();
        if (cm0VarM57320b.m47843a() != -2) {
            if (cm0VarM57320b.m47843a() == 1) {
                if (cm0VarM57320b.m47844b() != null) {
                    strJoin = TextUtils.join(", ", cm0VarM57320b.m47844b());
                    int i10 = C21183m1.f102850b;
                    C0195o.m904c(strJoin);
                } else {
                    strJoin = "";
                }
                g72Var = new g72(2, "Error building request URL: ".concat(String.valueOf(strJoin)));
            } else {
                g72Var = new g72(1);
            }
            hb3 hb3Var = this.f60182c;
            xa3 xa3Var = this.f60181b;
            xa3Var.mo48169b(g72Var);
            xa3Var.mo48168a(false);
            hb3Var.m50289a(xa3Var);
            throw g72Var;
        }
        HashMap map = new HashMap();
        if (wb2Var.m57320b().m47849g()) {
            String str = this.f60180a;
            if (!TextUtils.isEmpty(str)) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43488I1)).booleanValue()) {
                    if (TextUtils.isEmpty(str)) {
                        strConcat = "";
                    } else {
                        Matcher matcher = f60179e.matcher(str);
                        strConcat = "";
                        while (matcher.find()) {
                            String strGroup = matcher.group(1);
                            if (strGroup != null) {
                                Locale locale = Locale.ROOT;
                                if (strGroup.toLowerCase(locale).startsWith("id=") || strGroup.toLowerCase(locale).startsWith("ide=")) {
                                    if (!TextUtils.isEmpty(strConcat)) {
                                        strConcat = strConcat.concat("; ");
                                    }
                                    strConcat = strConcat.concat(strGroup);
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strConcat)) {
                        map.put("Cookie", strConcat);
                    }
                } else {
                    map.put("Cookie", str);
                }
            }
        }
        if (wb2Var.m57320b().m47848f() && (jSONObjectM57319a = wb2Var.m57319a()) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObjectM57319a.optJSONObject("pii");
            if (jSONObjectOptJSONObject != null) {
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos", ""))) {
                    map.put("x-afma-drt-cookie", jSONObjectOptJSONObject.optString("doritos", ""));
                }
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos_v2", ""))) {
                    map.put("x-afma-drt-v2-cookie", jSONObjectOptJSONObject.optString("doritos_v2", ""));
                }
            } else {
                C21183m1.m98902k("DSID signal does not exist.");
            }
        }
        if (((Boolean) p50.f54222a.m53280e()).booleanValue()) {
            iy0 iy0Var = this.f60183d;
            iy0Var.m50971a();
            String strM50972b = iy0Var.m50972b();
            if (!TextUtils.isEmpty(strM50972b)) {
                map.put((String) C19327a0.m93451c().m58502d(b40.f44216xa), strM50972b);
            }
        }
        byte[] byteArray = new byte[0];
        if (TextUtils.isEmpty(wb2Var.m57320b().m47846d())) {
            bArr = byteArray;
        } else {
            byte[] bytes = wb2Var.m57320b().m47846d().getBytes(StandardCharsets.UTF_8);
            if (wb2Var.m57320b().m47855m()) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bytes);
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            gZIPOutputStream.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (IOException e10) {
                    C21183m1.m98903l("gzip compression failed, sending uncompressed.", e10);
                    C19070s.m92446l().m57511l(e10, "PrepareRequestFunction.apply");
                    byteArray = null;
                }
                if (byteArray != null) {
                    map.put("Content-Encoding", Constants.CP_GZIP);
                    bArr = byteArray;
                }
            }
            bArr = bytes;
        }
        String strM47854l = !TextUtils.isEmpty(wb2Var.m57320b().m47854l()) ? wb2Var.m57320b().m47854l() : "";
        hb3 hb3Var2 = this.f60182c;
        xa3 xa3Var2 = this.f60181b;
        xa3Var2.mo48168a(true);
        hb3Var2.m50289a(xa3Var2);
        return new sb2(wb2Var.m57320b().m47847e(), iOptInt, map, bArr, strM47854l, wb2Var.m57320b().m47848f());
    }
}
