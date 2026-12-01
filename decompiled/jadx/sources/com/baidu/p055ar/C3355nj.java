package com.baidu.p055ar;

import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11869f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.nj */
/* JADX INFO: loaded from: classes.dex */
public class C3355nj {

    /* JADX INFO: renamed from: com.baidu.ar.nj$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo14800a(boolean z10, String str, String str2, float[] fArr, String str3);
    }

    /* JADX INFO: renamed from: com.baidu.ar.nj$b */
    public interface b {
        void onUploadProtobufResult(byte[] bArr, boolean z10);
    }

    /* JADX INFO: renamed from: e */
    private String m14794e(Map<String, Object> map) {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : map.keySet()) {
            if ((map.get(str2) instanceof Float) || (map.get(str2) instanceof Double)) {
                NumberFormat numberInstance = NumberFormat.getNumberInstance();
                numberInstance.setMaximumFractionDigits(5);
                numberInstance.setRoundingMode(RoundingMode.HALF_DOWN);
                str = new DecimalFormat("0.00000").format(Double.parseDouble(numberInstance.format(map.get(str2))));
                stringBuffer.append(str);
            } else {
                boolean z10 = map.get(str2) instanceof Boolean;
                Object obj = map.get(str2);
                if (z10) {
                    str = ((Boolean) obj).booleanValue() ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG;
                    stringBuffer.append(str);
                } else {
                    stringBuffer.append(obj);
                }
            }
        }
        stringBuffer.append("313d1d593314c7bff96422b0f29432d9c50a");
        return C3274kp.m14506cp(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: ig */
    private TreeMap<String, Object> m14795ig() {
        return new TreeMap<>(new Comparator<String>() { // from class: com.baidu.ar.nj.4
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                return str.compareTo(str2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m14797a(double[] dArr, String str, int i10, int i11, final a aVar) {
        double d10;
        double d11;
        if (aVar == null) {
            return;
        }
        String strM14550hx = C3281kw.m14550hx();
        long jCurrentTimeMillis = System.currentTimeMillis();
        TreeMap<String, Object> treeMapM14795ig = m14795ig();
        if (dArr == null) {
            d11 = 0.0d;
            d10 = 0.0d;
        } else {
            d10 = dArr[0];
            d11 = dArr[1];
        }
        treeMapM14795ig.put("lat", Double.valueOf(d10));
        treeMapM14795ig.put(C11869f.f67377D, Double.valueOf(d11));
        treeMapM14795ig.put("frame_width", String.valueOf(i10));
        treeMapM14795ig.put("frame_height", String.valueOf(i11));
        treeMapM14795ig.put("phonetype", "Android_" + Build.MODEL);
        treeMapM14795ig.put("timestamp", Long.valueOf(jCurrentTimeMillis));
        treeMapM14795ig.put("version", String.valueOf(C3265kg.getVersionCode()));
        if (!TextUtils.isEmpty(str)) {
            treeMapM14795ig.put("building_id", str);
        }
        treeMapM14795ig.put("userid", TextUtils.isEmpty(C3340mv.m14731iB()) ? "default" : C3340mv.m14731iB());
        treeMapM14795ig.put(HttpConstants.SIGN, m14794e(treeMapM14795ig).toUpperCase());
        C3354ni.m14788a(strM14550hx, new JSONObject(treeMapM14795ig), new InterfaceC3120fa() { // from class: com.baidu.ar.nj.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                try {
                    C3355nj.this.m14793a(iHttpResponse.getContent(), aVar);
                } catch (Exception e10) {
                    e10.printStackTrace();
                    aVar.mo14800a(false, "ar inner exception", null, null, null);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                aVar.mo14800a(false, null, null, null, null);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m14798b(byte[] bArr, final b bVar) {
        C3354ni.m14789a(C3281kw.m14548hv(), bArr, new InterfaceC3120fa() { // from class: com.baidu.ar.nj.3
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) throws Throwable {
                C3355nj.this.m14790a(iHttpResponse, bVar, false);
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                bVar.onUploadProtobufResult(null, false);
            }
        });
    }

    /* JADX INFO: renamed from: iQ */
    public void m14799iQ() {
        C3354ni.release();
    }

    /* JADX INFO: renamed from: a */
    public void m14796a(byte[] bArr, final b bVar) {
        if (bVar == null) {
            return;
        }
        C3354ni.m14789a(C3281kw.m14551hy(), bArr, new InterfaceC3120fa() { // from class: com.baidu.ar.nj.2
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) throws Throwable {
                C3355nj.this.m14790a(iHttpResponse, bVar, true);
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                bVar.onUploadProtobufResult(null, true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0058 A[Catch: IOException -> 0x003c, TRY_ENTER, TryCatch #5 {IOException -> 0x003c, blocks: (B:21:0x0035, B:37:0x0058, B:39:0x005d), top: B:53:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x005d A[Catch: IOException -> 0x003c, TRY_LEAVE, TryCatch #5 {IOException -> 0x003c, blocks: (B:21:0x0035, B:37:0x0058, B:39:0x005d), top: B:53:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x006b A[Catch: IOException -> 0x0067, TRY_LEAVE, TryCatch #0 {IOException -> 0x0067, blocks: (B:42:0x0063, B:46:0x006b), top: B:50:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0041: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:25:0x0041 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.baidu.ar.ihttp.IHttpResponse] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.InputStream] */
    /* JADX INFO: renamed from: a */
    public void m14790a(IHttpResponse iHttpResponse, b bVar, boolean z10) throws Throwable {
        Throwable th2;
        IOException e10;
        ?? r10;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        ?? r11;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            try {
                try {
                    iHttpResponse = iHttpResponse.getStream();
                    try {
                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i10 = iHttpResponse.read(bArr);
                                if (i10 == -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream2.write(bArr, 0, i10);
                                }
                            }
                            byte[] byteArray = byteArrayOutputStream2.toByteArray();
                            byteArrayOutputStream2.close();
                            iHttpResponse.close();
                            if (byteArray == null || byteArray.length <= 0) {
                                bVar.onUploadProtobufResult(null, z10);
                            } else {
                                bVar.onUploadProtobufResult(byteArray, z10);
                            }
                            byteArrayOutputStream2.close();
                            iHttpResponse.close();
                        } catch (IOException e11) {
                            e10 = e11;
                            r11 = iHttpResponse;
                            e10.printStackTrace();
                            bVar.onUploadProtobufResult(null, z10);
                            if (byteArrayOutputStream2 != null) {
                                byteArrayOutputStream2.close();
                            }
                            if (r11 != 0) {
                                r11.close();
                            }
                        }
                    } catch (IOException e12) {
                        e10 = e12;
                        r10 = iHttpResponse;
                        byteArrayOutputStream2 = null;
                        r11 = r10;
                        e10.printStackTrace();
                        bVar.onUploadProtobufResult(null, z10);
                        if (byteArrayOutputStream2 != null) {
                            byteArrayOutputStream2.close();
                        }
                        if (r11 != 0) {
                            r11.close();
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (byteArrayOutputStream3 != null) {
                            try {
                                byteArrayOutputStream3.close();
                                if (iHttpResponse != 0) {
                                    iHttpResponse.close();
                                }
                            } catch (IOException e13) {
                                e13.printStackTrace();
                                throw th2;
                            }
                        } else if (iHttpResponse != 0) {
                            iHttpResponse.close();
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    byteArrayOutputStream3 = byteArrayOutputStream;
                }
            } catch (IOException e14) {
                e10 = e14;
                r10 = 0;
            } catch (Throwable th5) {
                th2 = th5;
                iHttpResponse = 0;
            }
        } catch (IOException e15) {
            e15.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m14793a(String str, a aVar) throws JSONException {
        float[] fArr;
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("err_code") && jSONObject.getInt("err_code") != 0) {
                aVar.mo14800a(false, jSONObject.getString("err_msg"), null, null, null);
                return true;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            String str2 = (String) jSONObject2.get("session_id");
            if (jSONObject2.has(PixelReadParams.DEFAULT_FILTER_ID)) {
                String[] strArrSplit = jSONObject2.getString(PixelReadParams.DEFAULT_FILTER_ID).split(SystemInfoUtil.COMMA);
                float[] fArr2 = new float[strArrSplit.length];
                for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                    fArr2[i10] = Float.parseFloat(strArrSplit[i10]);
                }
                fArr = fArr2;
            } else {
                fArr = null;
            }
            String string = jSONObject2.has("conf") ? jSONObject2.getString("conf") : null;
            if (!TextUtils.isEmpty(str2)) {
                aVar.mo14800a(true, "success", str2, fArr, string);
                return true;
            }
            aVar.mo14800a(false, null, null, null, null);
        }
        return false;
    }
}
