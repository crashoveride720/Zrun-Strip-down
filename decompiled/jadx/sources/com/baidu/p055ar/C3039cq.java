package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.IHttpResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.cq */
/* JADX INFO: loaded from: classes.dex */
public class C3039cq implements InterfaceC3040cr {

    /* JADX INFO: renamed from: nN */
    private HandlerThread f14544nN;

    /* JADX INFO: renamed from: nO */
    private Handler f14545nO;

    /* JADX INFO: renamed from: nP */
    private a f14546nP;

    /* JADX INFO: renamed from: com.baidu.ar.cq$a */
    public interface a {
        void onRequestLibraryResult(String str);

        void onResourceRequest(C3038cp c3038cp);

        void onResourceResponse(byte[] bArr);
    }

    /* JADX INFO: renamed from: com.baidu.ar.cq$b */
    public static class b extends Handler {

        /* JADX INFO: renamed from: nR */
        private InterfaceC3040cr f14549nR;

        public b(Looper looper, InterfaceC3040cr interfaceC3040cr) {
            super(looper);
            this.f14549nR = interfaceC3040cr;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f14549nR.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.cq$c */
    public class c {

        /* JADX INFO: renamed from: nS */
        String f14551nS;

        /* JADX INFO: renamed from: nT */
        HashMap<String, String> f14552nT;

        /* JADX INFO: renamed from: nU */
        byte[] f14553nU;

        public c(String str, HashMap<String, String> map, byte[] bArr) {
            this.f14551nS = str;
            this.f14552nT = map;
            this.f14553nU = bArr;
        }
    }

    public C3039cq() {
        m13362cG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX INFO: renamed from: S */
    public void m13357S(String str) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("err_num")) {
            if (jSONObject.getInt("err_num") == 0 && jSONObject.has("data")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                if (jSONObject2.has("cloud_recognize")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("cloud_recognize");
                    if (jSONObject3.has("url")) {
                        string = jSONObject3.getString("url");
                    } else {
                        string = null;
                    }
                } else {
                    string = null;
                }
            } else {
                string = null;
            }
            m13358T(string);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m13358T(String str) {
        a aVar = this.f14546nP;
        if (aVar != null) {
            aVar.onRequestLibraryResult(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[Catch: JSONException -> 0x003e, TryCatch #0 {JSONException -> 0x003e, blocks: (B:9:0x002e, B:11:0x0039, B:17:0x004b, B:18:0x004e, B:20:0x0054, B:24:0x0063, B:25:0x0066, B:27:0x006c, B:29:0x007a, B:31:0x0089, B:32:0x0090, B:34:0x0096, B:35:0x009d, B:37:0x00a3, B:38:0x00aa, B:40:0x00af, B:21:0x0059, B:23:0x005f, B:14:0x0041, B:16:0x0047), top: B:47:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[Catch: JSONException -> 0x003e, TryCatch #0 {JSONException -> 0x003e, blocks: (B:9:0x002e, B:11:0x0039, B:17:0x004b, B:18:0x004e, B:20:0x0054, B:24:0x0063, B:25:0x0066, B:27:0x006c, B:29:0x007a, B:31:0x0089, B:32:0x0090, B:34:0x0096, B:35:0x009d, B:37:0x00a3, B:38:0x00aa, B:40:0x00af, B:21:0x0059, B:23:0x005f, B:14:0x0041, B:16:0x0047), top: B:47:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005f A[Catch: JSONException -> 0x003e, TryCatch #0 {JSONException -> 0x003e, blocks: (B:9:0x002e, B:11:0x0039, B:17:0x004b, B:18:0x004e, B:20:0x0054, B:24:0x0063, B:25:0x0066, B:27:0x006c, B:29:0x007a, B:31:0x0089, B:32:0x0090, B:34:0x0096, B:35:0x009d, B:37:0x00a3, B:38:0x00aa, B:40:0x00af, B:21:0x0059, B:23:0x005f, B:14:0x0041, B:16:0x0047), top: B:47:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0066 A[Catch: JSONException -> 0x003e, TryCatch #0 {JSONException -> 0x003e, blocks: (B:9:0x002e, B:11:0x0039, B:17:0x004b, B:18:0x004e, B:20:0x0054, B:24:0x0063, B:25:0x0066, B:27:0x006c, B:29:0x007a, B:31:0x0089, B:32:0x0090, B:34:0x0096, B:35:0x009d, B:37:0x00a3, B:38:0x00aa, B:40:0x00af, B:21:0x0059, B:23:0x005f, B:14:0x0041, B:16:0x0047), top: B:47:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: JSONException -> 0x003e, TryCatch #0 {JSONException -> 0x003e, blocks: (B:9:0x002e, B:11:0x0039, B:17:0x004b, B:18:0x004e, B:20:0x0054, B:24:0x0063, B:25:0x0066, B:27:0x006c, B:29:0x007a, B:31:0x0089, B:32:0x0090, B:34:0x0096, B:35:0x009d, B:37:0x00a3, B:38:0x00aa, B:40:0x00af, B:21:0x0059, B:23:0x005f, B:14:0x0041, B:16:0x0047), top: B:47:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[Catch: JSONException -> 0x003e, TryCatch #0 {JSONException -> 0x003e, blocks: (B:9:0x002e, B:11:0x0039, B:17:0x004b, B:18:0x004e, B:20:0x0054, B:24:0x0063, B:25:0x0066, B:27:0x006c, B:29:0x007a, B:31:0x0089, B:32:0x0090, B:34:0x0096, B:35:0x009d, B:37:0x00a3, B:38:0x00aa, B:40:0x00af, B:21:0x0059, B:23:0x005f, B:14:0x0041, B:16:0x0047), top: B:47:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[Catch: JSONException -> 0x003e, TryCatch #0 {JSONException -> 0x003e, blocks: (B:9:0x002e, B:11:0x0039, B:17:0x004b, B:18:0x004e, B:20:0x0054, B:24:0x0063, B:25:0x0066, B:27:0x006c, B:29:0x007a, B:31:0x0089, B:32:0x0090, B:34:0x0096, B:35:0x009d, B:37:0x00a3, B:38:0x00aa, B:40:0x00af, B:21:0x0059, B:23:0x005f, B:14:0x0041, B:16:0x0047), top: B:47:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3 A[Catch: JSONException -> 0x003e, TryCatch #0 {JSONException -> 0x003e, blocks: (B:9:0x002e, B:11:0x0039, B:17:0x004b, B:18:0x004e, B:20:0x0054, B:24:0x0063, B:25:0x0066, B:27:0x006c, B:29:0x007a, B:31:0x0089, B:32:0x0090, B:34:0x0096, B:35:0x009d, B:37:0x00a3, B:38:0x00aa, B:40:0x00af, B:21:0x0059, B:23:0x005f, B:14:0x0041, B:16:0x0047), top: B:47:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    private void m13361b(String str, HashMap<String, String> map, byte[] bArr) {
        a aVar;
        int i10;
        String string;
        JSONObject jSONObject;
        C3041cs c3041cs;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM13348a = C3035cm.m13348a(str, map, bArr);
        if (TextUtils.isEmpty(strM13348a)) {
            a aVar2 = this.f14546nP;
            if (aVar2 != null) {
                aVar2.onResourceRequest(null);
                return;
            }
            return;
        }
        C3038cp c3038cp = new C3038cp();
        try {
            JSONObject jSONObject2 = new JSONObject(strM13348a);
            if (!jSONObject2.has("errorNum")) {
                if (jSONObject2.has("err_code")) {
                    i10 = jSONObject2.getInt("err_code");
                } else {
                    if (!jSONObject2.has("errorMsg")) {
                        string = jSONObject2.getString("errorMsg");
                    } else if (jSONObject2.has("err_msg")) {
                        string = jSONObject2.getString("err_msg");
                    } else if (jSONObject2.has("data") && !TextUtils.isEmpty(jSONObject2.get("data").toString())) {
                        jSONObject = jSONObject2.getJSONObject("data");
                        c3041cs = new C3041cs();
                        if (jSONObject.has("ar_key")) {
                            c3041cs.setArKey(jSONObject.getString("ar_key"));
                        }
                        if (jSONObject.has("ar_type")) {
                            c3041cs.m13368U(jSONObject.getString("ar_type"));
                        }
                        if (jSONObject.has("image_md5")) {
                            c3041cs.m13369V(jSONObject.getString("image_md5"));
                        }
                        c3038cp.m13353a(c3041cs);
                        Log.e("qatest", "云端识图: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    }
                    c3038cp.setMessage(string);
                    if (jSONObject2.has("data")) {
                        jSONObject = jSONObject2.getJSONObject("data");
                        c3041cs = new C3041cs();
                        if (jSONObject.has("ar_key")) {
                            c3041cs.setArKey(jSONObject.getString("ar_key"));
                        }
                        if (jSONObject.has("ar_type")) {
                            c3041cs.m13368U(jSONObject.getString("ar_type"));
                        }
                        if (jSONObject.has("image_md5")) {
                            c3041cs.m13369V(jSONObject.getString("image_md5"));
                        }
                        c3038cp.m13353a(c3041cs);
                        Log.e("qatest", "云端识图: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    }
                }
                aVar = this.f14546nP;
                if (aVar != null) {
                    aVar.onResourceRequest(c3038cp);
                }
            }
            i10 = jSONObject2.getInt("errorNum");
            c3038cp.m13356r(i10);
            if (!jSONObject2.has("errorMsg")) {
                if (jSONObject2.has("err_msg")) {
                    string = jSONObject2.getString("err_msg");
                } else if (jSONObject2.has("data")) {
                    jSONObject = jSONObject2.getJSONObject("data");
                    c3041cs = new C3041cs();
                    if (jSONObject.has("ar_key")) {
                        c3041cs.setArKey(jSONObject.getString("ar_key"));
                    }
                    if (jSONObject.has("ar_type")) {
                        c3041cs.m13368U(jSONObject.getString("ar_type"));
                    }
                    if (jSONObject.has("image_md5")) {
                        c3041cs.m13369V(jSONObject.getString("image_md5"));
                    }
                    c3038cp.m13353a(c3041cs);
                    Log.e("qatest", "云端识图: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
                aVar = this.f14546nP;
                if (aVar != null) {
                    aVar.onResourceRequest(c3038cp);
                }
            }
            string = jSONObject2.getString("errorMsg");
            c3038cp.setMessage(string);
            if (jSONObject2.has("data")) {
                jSONObject = jSONObject2.getJSONObject("data");
                c3041cs = new C3041cs();
                if (jSONObject.has("ar_key")) {
                    c3041cs.setArKey(jSONObject.getString("ar_key"));
                }
                if (jSONObject.has("ar_type")) {
                    c3041cs.m13368U(jSONObject.getString("ar_type"));
                }
                if (jSONObject.has("image_md5")) {
                    c3041cs.m13369V(jSONObject.getString("image_md5"));
                }
                c3038cp.m13353a(c3041cs);
                Log.e("qatest", "云端识图: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        aVar = this.f14546nP;
        if (aVar != null) {
            aVar.onResourceRequest(c3038cp);
        }
    }

    /* JADX INFO: renamed from: cG */
    private void m13362cG() {
        if (isRunning()) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("CloudSearchThread");
        this.f14544nN = handlerThread;
        handlerThread.start();
        this.f14545nO = new b(this.f14544nN.getLooper(), this);
    }

    /* JADX INFO: renamed from: cI */
    private void m13363cI() {
        C3035cm.m13349a(new InterfaceC3120fa() { // from class: com.baidu.ar.cq.2
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                try {
                    String content = iHttpResponse.getContent();
                    if (TextUtils.isEmpty(content)) {
                        return;
                    }
                    C3039cq.this.m13357S(content);
                } catch (IOException | JSONException e10) {
                    e10.printStackTrace();
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                if (C3039cq.this.f14546nP != null) {
                    C3039cq.this.f14546nP.onRequestLibraryResult(null);
                }
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private void m13364e(byte[] bArr) {
        C3035cm.m13350a(new InterfaceC3120fa() { // from class: com.baidu.ar.cq.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                try {
                    InputStream stream = iHttpResponse.getStream();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int i10 = stream.read(bArr2);
                        if (i10 == -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr2, 0, i10);
                        }
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    stream.close();
                    if (C3039cq.this.f14546nP != null) {
                        C3039cq.this.f14546nP.onResourceResponse(byteArray);
                    }
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                if (C3039cq.this.f14546nP != null) {
                    C3039cq.this.f14546nP.onResourceResponse(null);
                }
            }
        }, bArr);
    }

    private boolean isRunning() {
        HandlerThread handlerThread = this.f14544nN;
        return handlerThread != null && handlerThread.isAlive();
    }

    /* JADX INFO: renamed from: cH */
    public void m13366cH() {
        Handler handler = this.f14545nO;
        if (handler != null) {
            handler.removeMessages(1007);
            Handler handler2 = this.f14545nO;
            handler2.sendMessage(handler2.obtainMessage(1009));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m13367d(byte[] bArr) {
        Handler handler = this.f14545nO;
        if (handler != null) {
            handler.removeMessages(1007);
            c cVar = new c(C3281kw.m14536hB(), null, bArr);
            Handler handler2 = this.f14545nO;
            handler2.sendMessage(handler2.obtainMessage(1008, cVar));
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3040cr
    public void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 1001) {
            c cVar = (c) message.obj;
            m13361b(cVar.f14551nS, cVar.f14552nT, cVar.f14553nU);
        } else if (i10 == 1008) {
            m13364e(((c) message.obj).f14553nU);
        } else {
            if (i10 != 1009) {
                return;
            }
            m13363cI();
        }
    }

    public void release() {
        HandlerThread handlerThread = this.f14544nN;
        if (handlerThread != null) {
            handlerThread.getLooper().quit();
        }
        this.f14546nP = null;
        this.f14544nN = null;
        this.f14545nO = null;
    }

    /* JADX INFO: renamed from: a */
    public void m13365a(a aVar) {
        this.f14546nP = aVar;
    }
}
