package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.bean.DuMixARConfig;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11869f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Comparator;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.lt */
/* JADX INFO: loaded from: classes.dex */
public class C3308lt implements InterfaceC3305lq {

    /* JADX INFO: renamed from: EW */
    private InterfaceC3310lv f15658EW;

    /* JADX INFO: renamed from: EX */
    private InterfaceC3517z f15659EX;

    /* JADX INFO: renamed from: nN */
    private HandlerThread f15660nN;

    /* JADX INFO: renamed from: nO */
    private Handler f15661nO;

    /* JADX INFO: renamed from: com.baidu.ar.lt$a */
    public static class a extends Handler {

        /* JADX INFO: renamed from: EZ */
        private InterfaceC3305lq f15664EZ;

        public a(Looper looper, InterfaceC3305lq interfaceC3305lq) {
            super(looper);
            this.f15664EZ = interfaceC3305lq;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f15664EZ.handleMessage(message);
        }
    }

    public C3308lt() {
        HandlerThread handlerThread = new HandlerThread("VpasController");
        this.f15660nN = handlerThread;
        handlerThread.start();
        this.f15661nO = new a(this.f15660nN.getLooper(), this);
    }

    /* JADX INFO: renamed from: cw */
    private void m14653cw(String str) {
        C3309lu.m14659a(C3281kw.m14547hu(), m14654cx(str), new InterfaceC3120fa() { // from class: com.baidu.ar.lt.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                try {
                    String content = iHttpResponse.getContent();
                    if (TextUtils.isEmpty(content)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(content);
                    if (jSONObject.getInt("err_code") != 0) {
                        jSONObject.getString("err_msg");
                        if (C3308lt.this.f15658EW != null) {
                            C3308lt.this.f15658EW.mo14642a(false, null);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    String str2 = (String) jSONObject2.get("session_id");
                    if (jSONObject2.has("srt")) {
                        JSONObject jSONObject3 = new JSONObject(jSONObject2.getString("srt"));
                        if (jSONObject3.has("scale")) {
                            double d10 = jSONObject3.getDouble("scale");
                            if (C3308lt.this.f15658EW != null) {
                                C3308lt.this.f15658EW.mo14643f((float) d10);
                            }
                        }
                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                            JSONArray jSONArray = jSONObject3.getJSONArray(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
                            float[] fArr = new float[jSONArray.length()];
                            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                fArr[i10] = (float) jSONArray.getDouble(i10);
                                Log.e(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, fArr[i10] + "");
                            }
                            if (C3308lt.this.f15658EW != null) {
                                C3308lt.this.f15658EW.mo14648m(fArr);
                            }
                        }
                        if (jSONObject3.has("translation")) {
                            JSONArray jSONArray2 = jSONObject3.getJSONArray("translation");
                            float[] fArr2 = new float[jSONArray2.length()];
                            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                                fArr2[i11] = (float) jSONArray2.getDouble(i11);
                                Log.e("translation", fArr2[i11] + "");
                            }
                            if (C3308lt.this.f15658EW != null) {
                                C3308lt.this.f15658EW.mo14649n(fArr2);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(str2) && C3308lt.this.f15658EW != null) {
                        C3308lt.this.f15658EW.mo14642a(false, null);
                    }
                    if (C3308lt.this.f15658EW != null) {
                        C3308lt.this.f15658EW.mo14642a(true, str2);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    if (C3308lt.this.f15658EW != null) {
                        C3308lt.this.f15658EW.mo14642a(false, null);
                    }
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
            }
        });
    }

    /* JADX INFO: renamed from: cx */
    private JSONObject m14654cx(String str) {
        double d10;
        double d11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TreeMap treeMapM14655ig = m14655ig();
        InterfaceC3517z interfaceC3517z = this.f15659EX;
        if (interfaceC3517z == null || interfaceC3517z.mo14668az() == null) {
            d10 = 0.0d;
            d11 = 0.0d;
        } else {
            d10 = this.f15659EX.mo14668az()[0];
            d11 = this.f15659EX.mo14668az()[1];
        }
        treeMapM14655ig.put("lat", Double.valueOf(d10));
        treeMapM14655ig.put(C11869f.f67377D, Double.valueOf(d11));
        treeMapM14655ig.put("timestamp", Long.valueOf(jCurrentTimeMillis));
        treeMapM14655ig.put("ar_key", Long.valueOf(Long.parseLong(str)));
        treeMapM14655ig.put(HttpConstants.HTTP_APP_ID, Integer.valueOf(Integer.parseInt(DuMixARConfig.getAipAppId())));
        String strM14661d = C3311lw.m14661d(treeMapM14655ig);
        treeMapM14655ig.put(HttpConstants.SIGN, strM14661d.toUpperCase());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("lat", d10);
            jSONObject.put(C11869f.f67377D, d11);
            jSONObject.put("timestamp", jCurrentTimeMillis);
            jSONObject.put("ar_key", Long.parseLong(str));
            jSONObject.put(HttpConstants.HTTP_APP_ID, Integer.parseInt(DuMixARConfig.getAipAppId()));
            jSONObject.put(HttpConstants.SIGN, strM14661d.toUpperCase());
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ig */
    private static TreeMap m14655ig() {
        return new TreeMap(new Comparator<String>() { // from class: com.baidu.ar.lt.2
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                return str.compareTo(str2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m14656a(InterfaceC3310lv interfaceC3310lv, InterfaceC3517z interfaceC3517z) {
        this.f15658EW = interfaceC3310lv;
        this.f15659EX = interfaceC3517z;
    }

    /* JADX INFO: renamed from: cv */
    public void m14657cv(String str) {
        Handler handler = this.f15661nO;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1001, str));
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3305lq
    public void handleMessage(Message message) {
        Object obj;
        int i10 = message.what;
        if (i10 != 1001) {
            if (i10 == 1002 && (obj = message.obj) != null) {
                m14658q((byte[]) obj);
                return;
            }
            return;
        }
        Object obj2 = message.obj;
        if (obj2 != null) {
            m14653cw((String) obj2);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m14658q(byte[] bArr) {
        C3309lu.m14660b(new InterfaceC3120fa() { // from class: com.baidu.ar.lt.3
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                try {
                    if (C3308lt.this.f15658EW == null) {
                        return;
                    }
                    InputStream stream = iHttpResponse.getStream();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int i10 = stream.read(bArr2);
                        if (i10 == -1) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            stream.close();
                            C3308lt.this.f15658EW.mo14650o(byteArray);
                            return;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i10);
                    }
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                Log.e("response trackFrame err", "" + httpException.getMessage());
            }
        }, bArr);
    }
}
