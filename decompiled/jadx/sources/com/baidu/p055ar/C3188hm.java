package com.baidu.p055ar;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.ARConfigKey;
import com.baidu.p055ar.ihttp.Downloader;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.recg.ImgRecognitionClient;
import com.baidu.p055ar.recg.RecognitionResult;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.hm */
/* JADX INFO: loaded from: classes.dex */
public class C3188hm implements InterfaceC3182hg {
    private static final String TAG = "hm";

    /* JADX INFO: renamed from: wu */
    private static volatile boolean f15096wu = false;

    /* JADX INFO: renamed from: wv */
    private static volatile boolean f15097wv = false;

    /* JADX INFO: renamed from: nN */
    private HandlerThread f15098nN;

    /* JADX INFO: renamed from: nO */
    private Handler f15099nO;

    /* JADX INFO: renamed from: ws */
    private InterfaceC3187hl f15100ws;

    /* JADX INFO: renamed from: wt */
    private List<C3186hk> f15101wt;

    /* JADX INFO: renamed from: com.baidu.ar.hm$a */
    public class a {

        /* JADX INFO: renamed from: wf */
        C3184hi f15102wf;

        /* JADX INFO: renamed from: ww */
        String f15103ww;

        public a(C3184hi c3184hi, String str) {
            this.f15102wf = c3184hi;
            this.f15103ww = str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.hm$b */
    public static class b extends Handler {

        /* JADX INFO: renamed from: wy */
        private InterfaceC3182hg f15105wy;

        public b(Looper looper, InterfaceC3182hg interfaceC3182hg) {
            super(looper);
            this.f15105wy = interfaceC3182hg;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f15105wy.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.hm$c */
    public class c {

        /* JADX INFO: renamed from: nS */
        String f15106nS;

        /* JADX INFO: renamed from: nT */
        HashMap<String, Object> f15107nT;

        public c(String str, HashMap<String, Object> map) {
            this.f15106nS = str;
            this.f15107nT = map;
        }
    }

    public C3188hm() {
        m13988cG();
    }

    /* JADX INFO: renamed from: F */
    private static void m13980F(boolean z10) {
        f15097wv = z10;
    }

    /* JADX INFO: renamed from: a */
    private boolean m13981a(File file, File file2) throws Throwable {
        C3271km.m14476a(new File(file.toString() + "/fea"));
        boolean zM14555b = C3282kx.m14555b(file2, file);
        if (!zM14555b) {
            C3264kf.m14458b(TAG, "handleDownloadResource unzip failed");
        }
        return zM14555b;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[EDGE_INSN: B:23:0x0067->B:24:0x006b BREAK  A[LOOP:0: B:18:0x0047->B:34:?]] */
    /* JADX INFO: renamed from: b */
    private void m13982b(int i10, int i11, byte[] bArr) {
        RecognitionResult recognitionResultRecogniseImage;
        String arKey;
        boolean z10;
        String strM13976cJ;
        List<C3186hk> list;
        if (f15096wu) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                recognitionResultRecogniseImage = ImgRecognitionClient.recogniseImage(bArr, i10, i11);
            } catch (Throwable unused) {
                recognitionResultRecogniseImage = null;
            }
            Log.e("qatest", "本地识图: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            if (recognitionResultRecogniseImage != null && (list = this.f15101wt) != null && list.size() > 0) {
                String str = recognitionResultRecogniseImage.fileName;
                if (!TextUtils.isEmpty(str)) {
                    Iterator<C3186hk> it = this.f15101wt.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            arKey = "";
                            z10 = false;
                            strM13976cJ = "";
                            break;
                        } else {
                            C3186hk next = it.next();
                            if (str.equals(next.m13977fd())) {
                                arKey = next.getArKey();
                                strM13976cJ = next.m13976cJ();
                                z10 = true;
                                break;
                            }
                        }
                    }
                } else {
                    arKey = "";
                    z10 = false;
                    strM13976cJ = "";
                    break;
                }
            } else {
                arKey = "";
                z10 = false;
                strM13976cJ = "";
                break;
            }
            if (this.f15100ws == null || f15097wv) {
                return;
            }
            this.f15100ws.onYuvImageSearch(z10, arKey, strM13976cJ);
        }
    }

    /* JADX INFO: renamed from: br */
    private void m13983br(String str) {
        boolean z10 = false;
        try {
            File file = new File(str);
            if (file.exists()) {
                List<C3186hk> listM13984bs = m13984bs(C3271km.m14487h(file));
                this.f15101wt = listM13984bs;
                if (listM13984bs != null && listM13984bs.size() > 0) {
                    z10 = true;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        InterfaceC3187hl interfaceC3187hl = this.f15100ws;
        if (interfaceC3187hl != null) {
            interfaceC3187hl.onFeatureJsonParse(z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0070 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0082 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x008f A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x009c A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0104 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0111 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0120 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0135 A[Catch: JSONException -> 0x0040, TryCatch #0 {JSONException -> 0x0040, blocks: (B:5:0x0028, B:7:0x0030, B:9:0x0036, B:14:0x004b, B:17:0x0057, B:19:0x005f, B:21:0x0070, B:23:0x007c, B:25:0x0082, B:26:0x0089, B:28:0x008f, B:29:0x0096, B:31:0x009c, B:32:0x00a3, B:34:0x00a9, B:35:0x00b0, B:37:0x00b6, B:38:0x00bd, B:40:0x00c3, B:41:0x00ca, B:43:0x00d0, B:44:0x00d7, B:46:0x00dd, B:47:0x00e4, B:49:0x00ea, B:50:0x00f1, B:52:0x00f7, B:53:0x00fe, B:55:0x0104, B:56:0x010b, B:58:0x0111, B:59:0x0118, B:61:0x0120, B:64:0x012f, B:66:0x0135, B:67:0x013c, B:13:0x0045), top: B:73:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: bs */
    private List<C3186hk> m13984bs(String str) {
        String str2;
        JSONArray jSONArray;
        ArrayList arrayList;
        int i10;
        ArrayList arrayList2;
        JSONObject jSONObject;
        C3186hk c3186hk;
        String str3;
        String str4;
        String str5 = "imageUrl";
        String str6 = "onlineStatus";
        if (str != null) {
            str2 = "imageMd5";
            try {
                if (str.contains("success") && str.contains("feaList")) {
                    jSONArray = new JSONObject(str).getJSONArray("feaList");
                }
                arrayList = new ArrayList();
                if (jSONArray.length() > 0) {
                    return arrayList;
                }
                i10 = 0;
                while (true) {
                    arrayList2 = arrayList;
                    if (i10 < jSONArray.length()) {
                        return arrayList2;
                    }
                    jSONObject = jSONArray.getJSONObject(i10);
                    JSONArray jSONArray2 = jSONArray;
                    c3186hk = new C3186hk();
                    if (jSONObject.has("arFileName")) {
                        c3186hk.m13963be(jSONObject.getString("arFileName"));
                    }
                    if (jSONObject.has(ARConfigKey.OLD_AR_KEY)) {
                        c3186hk.setArKey(jSONObject.getString(ARConfigKey.OLD_AR_KEY));
                    }
                    if (jSONObject.has("arType")) {
                        c3186hk.m13962U(jSONObject.getString("arType"));
                    }
                    if (jSONObject.has("contentId")) {
                        c3186hk.m13964bf(jSONObject.getString("contentId"));
                    }
                    if (jSONObject.has("contentTitle")) {
                        c3186hk.m13965bg(jSONObject.getString("contentTitle"));
                    }
                    if (jSONObject.has("contentVersionId")) {
                        c3186hk.m13966bh(jSONObject.getString("contentVersionId"));
                    }
                    if (jSONObject.has("createUser")) {
                        c3186hk.m13967bi(jSONObject.getString("createUser"));
                    }
                    if (jSONObject.has(C11807bt.f67116x)) {
                        c3186hk.m13968bj(jSONObject.getString(C11807bt.f67116x));
                    }
                    if (jSONObject.has("sdkMax")) {
                        c3186hk.m13969bk(jSONObject.getString("sdkMax"));
                    }
                    if (jSONObject.has("sdkMin")) {
                        c3186hk.m13970bl(jSONObject.getString("sdkMin"));
                    }
                    if (jSONObject.has(MapItem.KEY_CLICK_TAG)) {
                        c3186hk.m13971bm(jSONObject.getString(MapItem.KEY_CLICK_TAG));
                    }
                    if (jSONObject.has("arId")) {
                        c3186hk.m13972bn(jSONObject.getString("arId"));
                    }
                    if (jSONObject.has(str5)) {
                        c3186hk.m13973bo(jSONObject.getString(str5));
                    }
                    str3 = str2;
                    if (jSONObject.has(str3)) {
                        c3186hk.m13974bp(jSONObject.getString(str3));
                    }
                    str4 = str6;
                    if (jSONObject.has(str4)) {
                        c3186hk.m13975bq(jSONObject.getString(str4));
                    }
                    arrayList = arrayList2;
                    arrayList.add(c3186hk);
                    str6 = str4;
                    str5 = str5;
                    str2 = str3;
                    i10++;
                    jSONArray = jSONArray2;
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                return null;
            }
        } else {
            str2 = "imageMd5";
        }
        jSONArray = new JSONArray(str);
        arrayList = new ArrayList();
        if (jSONArray.length() > 0) {
            return arrayList;
        }
        i10 = 0;
        while (true) {
            arrayList2 = arrayList;
            if (i10 < jSONArray.length()) {
                return arrayList2;
            }
            jSONObject = jSONArray.getJSONObject(i10);
            JSONArray jSONArray3 = jSONArray;
            c3186hk = new C3186hk();
            if (jSONObject.has("arFileName")) {
                c3186hk.m13963be(jSONObject.getString("arFileName"));
            }
            if (jSONObject.has(ARConfigKey.OLD_AR_KEY)) {
                c3186hk.setArKey(jSONObject.getString(ARConfigKey.OLD_AR_KEY));
            }
            if (jSONObject.has("arType")) {
                c3186hk.m13962U(jSONObject.getString("arType"));
            }
            if (jSONObject.has("contentId")) {
                c3186hk.m13964bf(jSONObject.getString("contentId"));
            }
            if (jSONObject.has("contentTitle")) {
                c3186hk.m13965bg(jSONObject.getString("contentTitle"));
            }
            if (jSONObject.has("contentVersionId")) {
                c3186hk.m13966bh(jSONObject.getString("contentVersionId"));
            }
            if (jSONObject.has("createUser")) {
                c3186hk.m13967bi(jSONObject.getString("createUser"));
            }
            if (jSONObject.has(C11807bt.f67116x)) {
                c3186hk.m13968bj(jSONObject.getString(C11807bt.f67116x));
            }
            if (jSONObject.has("sdkMax")) {
                c3186hk.m13969bk(jSONObject.getString("sdkMax"));
            }
            if (jSONObject.has("sdkMin")) {
                c3186hk.m13970bl(jSONObject.getString("sdkMin"));
            }
            if (jSONObject.has(MapItem.KEY_CLICK_TAG)) {
                c3186hk.m13971bm(jSONObject.getString(MapItem.KEY_CLICK_TAG));
            }
            if (jSONObject.has("arId")) {
                c3186hk.m13972bn(jSONObject.getString("arId"));
            }
            if (jSONObject.has(str5)) {
                c3186hk.m13973bo(jSONObject.getString(str5));
            }
            str3 = str2;
            if (jSONObject.has(str3)) {
                c3186hk.m13974bp(jSONObject.getString(str3));
            }
            str4 = str6;
            if (jSONObject.has(str4)) {
                c3186hk.m13975bq(jSONObject.getString(str4));
            }
            arrayList = arrayList2;
            arrayList.add(c3186hk);
            str6 = str4;
            str5 = str5;
            str2 = str3;
            i10++;
            jSONArray = jSONArray3;
        }
    }

    /* JADX INFO: renamed from: bt */
    private void m13985bt(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            f15096wu = true;
            InterfaceC3187hl interfaceC3187hl = this.f15100ws;
            if (interfaceC3187hl != null) {
                interfaceC3187hl.onFeatureFilesInit(true);
            }
        } catch (Throwable unused) {
            InterfaceC3187hl interfaceC3187hl2 = this.f15100ws;
            if (interfaceC3187hl2 != null) {
                interfaceC3187hl2.onFeatureFilesInit(false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a5 A[Catch: JSONException -> 0x0075, TryCatch #0 {JSONException -> 0x0075, blocks: (B:12:0x0060, B:14:0x006d, B:24:0x0084, B:25:0x0087, B:27:0x008d, B:31:0x009c, B:32:0x009f, B:34:0x00a5, B:36:0x00b4, B:37:0x00bb, B:39:0x00c1, B:40:0x00c8, B:42:0x00ce, B:43:0x00d5, B:28:0x0092, B:30:0x0098, B:19:0x0077, B:21:0x007d), top: B:50:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4 A[Catch: JSONException -> 0x0075, TryCatch #0 {JSONException -> 0x0075, blocks: (B:12:0x0060, B:14:0x006d, B:24:0x0084, B:25:0x0087, B:27:0x008d, B:31:0x009c, B:32:0x009f, B:34:0x00a5, B:36:0x00b4, B:37:0x00bb, B:39:0x00c1, B:40:0x00c8, B:42:0x00ce, B:43:0x00d5, B:28:0x0092, B:30:0x0098, B:19:0x0077, B:21:0x007d), top: B:50:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1 A[Catch: JSONException -> 0x0075, TryCatch #0 {JSONException -> 0x0075, blocks: (B:12:0x0060, B:14:0x006d, B:24:0x0084, B:25:0x0087, B:27:0x008d, B:31:0x009c, B:32:0x009f, B:34:0x00a5, B:36:0x00b4, B:37:0x00bb, B:39:0x00c1, B:40:0x00c8, B:42:0x00ce, B:43:0x00d5, B:28:0x0092, B:30:0x0098, B:19:0x0077, B:21:0x007d), top: B:50:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[Catch: JSONException -> 0x0075, TryCatch #0 {JSONException -> 0x0075, blocks: (B:12:0x0060, B:14:0x006d, B:24:0x0084, B:25:0x0087, B:27:0x008d, B:31:0x009c, B:32:0x009f, B:34:0x00a5, B:36:0x00b4, B:37:0x00bb, B:39:0x00c1, B:40:0x00c8, B:42:0x00ce, B:43:0x00d5, B:28:0x0092, B:30:0x0098, B:19:0x0077, B:21:0x007d), top: B:50:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    private void m13987c(String str, HashMap<String, Object> map) {
        InterfaceC3187hl interfaceC3187hl;
        String string;
        JSONObject jSONObject;
        C3184hi c3184hi;
        StringBuilder sb2 = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                sb2.append((Object) entry.getKey());
                sb2.append("=");
                sb2.append(entry.getValue());
                sb2.append("&");
            }
            sb2.deleteCharAt(sb2.lastIndexOf("&"));
        }
        String strM14497w = C3272kn.m14497w(str, sb2.toString());
        C3185hj c3185hj = new C3185hj();
        if (TextUtils.isEmpty(strM14497w)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strM14497w);
            boolean z10 = false;
            if (!jSONObject2.has("errorNum")) {
                if (jSONObject2.has("err_code")) {
                    if (jSONObject2.getInt("err_code") == 0) {
                        z10 = true;
                    }
                    c3185hj.m13942E(z10);
                }
                interfaceC3187hl = this.f15100ws;
                if (interfaceC3187hl != null) {
                    interfaceC3187hl.onResourceRequest(c3185hj);
                }
            }
            if (jSONObject2.getInt("errorNum") == 0) {
                z10 = true;
            }
            c3185hj.m13942E(z10);
            if (!jSONObject2.has("errorMsg")) {
                if (jSONObject2.has("err_msg")) {
                    string = jSONObject2.getString("err_msg");
                } else if (jSONObject2.has("data")) {
                    jSONObject = jSONObject2.getJSONObject("data");
                    c3184hi = new C3184hi();
                    if (jSONObject.has("url")) {
                        c3184hi.m13938bb(jSONObject.getString("url"));
                    }
                    if (jSONObject.has("ar_code_url")) {
                        c3184hi.m13937ba(jSONObject.getString("ar_code_url"));
                    }
                    if (jSONObject.has("md5")) {
                        c3184hi.m13939bc(jSONObject.getString("md5"));
                    }
                    c3185hj.m13943a(c3184hi);
                }
                interfaceC3187hl = this.f15100ws;
                if (interfaceC3187hl != null) {
                    interfaceC3187hl.onResourceRequest(c3185hj);
                }
            }
            string = jSONObject2.getString("errorMsg");
            c3185hj.m13944bd(string);
            if (jSONObject2.has("data")) {
                jSONObject = jSONObject2.getJSONObject("data");
                c3184hi = new C3184hi();
                if (jSONObject.has("url")) {
                    c3184hi.m13938bb(jSONObject.getString("url"));
                }
                if (jSONObject.has("ar_code_url")) {
                    c3184hi.m13937ba(jSONObject.getString("ar_code_url"));
                }
                if (jSONObject.has("md5")) {
                    c3184hi.m13939bc(jSONObject.getString("md5"));
                }
                c3185hj.m13943a(c3184hi);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        interfaceC3187hl = this.f15100ws;
        if (interfaceC3187hl != null) {
            interfaceC3187hl.onResourceRequest(c3185hj);
        }
    }

    /* JADX INFO: renamed from: cG */
    private void m13988cG() {
        if (isRunning()) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("FeatureSearchThread");
        this.f15098nN = handlerThread;
        handlerThread.start();
        this.f15099nO = new b(this.f15098nN.getLooper(), this);
    }

    /* JADX INFO: renamed from: cb */
    private void m13989cb() {
        HandlerThread handlerThread = this.f15098nN;
        if (handlerThread != null) {
            handlerThread.getLooper().quit();
        }
        InterfaceC3187hl interfaceC3187hl = this.f15100ws;
        if (interfaceC3187hl != null) {
            interfaceC3187hl.onThreadQuit();
            this.f15100ws = null;
        }
        this.f15098nN = null;
        this.f15099nO = null;
    }

    /* JADX INFO: renamed from: d */
    private void m13990d(C3184hi c3184hi, String str) {
        boolean zM13981a;
        File fileM13992r = m13992r(str, c3184hi.m13940eZ().substring(c3184hi.m13940eZ().lastIndexOf(WatchConstant.FAT_FS_ROOT)));
        C3271km.m14485f(fileM13992r);
        try {
            new Downloader(c3184hi.m13940eZ()).download(fileM13992r.getAbsolutePath(), null);
            zM13981a = true;
        } catch (HttpException | IOException e10) {
            e10.printStackTrace();
            zM13981a = false;
        }
        if (zM13981a) {
            try {
                String strM14509o = C3274kp.m14509o(fileM13992r);
                boolean z10 = !TextUtils.isEmpty(strM14509o) && strM14509o.equals(c3184hi.m13941fa());
                if (!z10) {
                    try {
                        C3271km.m14485f(fileM13992r);
                        C3264kf.m14458b(TAG, "handleDownloadResource md5 failed");
                    } catch (Exception e11) {
                        boolean z11 = z10;
                        e = e11;
                        zM13981a = z11;
                        e.printStackTrace();
                    }
                }
                zM13981a = z10;
            } catch (Exception e12) {
                e = e12;
            }
        }
        if (zM13981a && !(zM13981a = m13981a(fileM13992r.getParentFile(), fileM13992r))) {
            C3264kf.m14458b(TAG, "handleDownloadResource unzip failed");
        }
        InterfaceC3187hl interfaceC3187hl = this.f15100ws;
        if (interfaceC3187hl != null) {
            interfaceC3187hl.onResourceDownload(zM13981a, c3184hi.m13941fa());
        }
    }

    /* JADX INFO: renamed from: ff */
    private void m13991ff() {
        List<C3186hk> list = this.f15101wt;
        if (list != null) {
            list.clear();
            this.f15101wt = null;
        }
        f15096wu = false;
        InterfaceC3187hl interfaceC3187hl = this.f15100ws;
        if (interfaceC3187hl != null) {
            interfaceC3187hl.onFeaturesClear(true);
        }
    }

    private boolean isRunning() {
        HandlerThread handlerThread = this.f15098nN;
        return handlerThread != null && handlerThread.isAlive();
    }

    /* JADX INFO: renamed from: r */
    private File m13992r(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(str + str2);
    }

    /* JADX INFO: renamed from: fe */
    public void m13998fe() {
        m13980F(true);
        Handler handler = this.f15099nO;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1005));
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3182hg
    public void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        switch (message.what) {
            case 1001:
                c cVar = (c) message.obj;
                m13987c(cVar.f15106nS, cVar.f15107nT);
                break;
            case 1002:
                a aVar = (a) message.obj;
                m13990d(aVar.f15102wf, aVar.f15103ww);
                break;
            case 1003:
                m13983br((String) message.obj);
                break;
            case 1004:
                m13985bt((String) message.obj);
                break;
            case 1005:
                m13991ff();
                break;
            case 1006:
                m13982b(message.arg1, message.arg2, (byte[]) message.obj);
                break;
            case 1007:
                m13989cb();
                break;
            case 1008:
                a aVar2 = (a) message.obj;
                m13986c(aVar2.f15102wf, aVar2.f15103ww);
                break;
        }
    }

    public void onDetected(C3173gy c3173gy) {
        AbstractC3058dc abstractC3058dc;
        String arKey;
        String strM13976cJ;
        List<C3186hk> list;
        if (c3173gy == null || c3173gy.m13905eR() == null) {
            return;
        }
        boolean z10 = true;
        if (c3173gy.m13905eR().size() >= 1 && (abstractC3058dc = c3173gy.m13905eR().get(0)) != null && (abstractC3058dc instanceof C3181hf)) {
            String fileName = ((C3181hf) abstractC3058dc).m13933eW().getFileName();
            if (!TextUtils.isEmpty(fileName) && (list = this.f15101wt) != null) {
                Iterator<C3186hk> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arKey = "";
                        z10 = false;
                        strM13976cJ = "";
                        break;
                    } else {
                        C3186hk next = it.next();
                        if (fileName.equals(next.m13977fd())) {
                            arKey = next.getArKey();
                            strM13976cJ = next.m13976cJ();
                            break;
                        }
                    }
                }
            } else {
                arKey = "";
                z10 = false;
                strM13976cJ = "";
                break;
            }
            if (this.f15100ws == null || f15097wv) {
                return;
            }
            this.f15100ws.onYuvImageSearch(z10, arKey, strM13976cJ);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m13999q(String str, String str2) {
        m13980F(false);
        Handler handler = this.f15099nO;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1003, str));
            Handler handler2 = this.f15099nO;
            handler2.sendMessage(handler2.obtainMessage(1004, str2));
        }
    }

    public void quit() {
        Handler handler = this.f15099nO;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1007));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13994a(C3184hi c3184hi, String str) {
        if (this.f15099nO != null) {
            a aVar = new a(c3184hi, str);
            Handler handler = this.f15099nO;
            handler.sendMessage(handler.obtainMessage(1002, aVar));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13995a(InterfaceC3187hl interfaceC3187hl) {
        this.f15100ws = interfaceC3187hl;
    }

    /* JADX INFO: renamed from: a */
    public void m13993a(int i10, int i11, byte[] bArr) {
        Handler handler = this.f15099nO;
        if (handler != null) {
            handler.removeMessages(1006);
            Handler handler2 = this.f15099nO;
            handler2.sendMessage(handler2.obtainMessage(1006, i10, i11, bArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13996b(C3184hi c3184hi, String str) {
        if (this.f15099nO != null) {
            a aVar = new a(c3184hi, str);
            Handler handler = this.f15099nO;
            handler.sendMessage(handler.obtainMessage(1008, aVar));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13997b(String str, HashMap<String, Object> map) {
        Handler handler = this.f15099nO;
        if (handler != null) {
            handler.removeMessages(1007);
            c cVar = new c(str, map);
            Handler handler2 = this.f15099nO;
            handler2.sendMessage(handler2.obtainMessage(1001, cVar));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m13986c(C3184hi c3184hi, String str) {
        File fileM13992r = m13992r(str, c3184hi.m13940eZ().substring(c3184hi.m13940eZ().lastIndexOf(WatchConstant.FAT_FS_ROOT)));
        boolean zM13981a = (!fileM13992r.exists() || fileM13992r.length() <= 0) ? false : m13981a(fileM13992r.getParentFile(), fileM13992r);
        InterfaceC3187hl interfaceC3187hl = this.f15100ws;
        if (interfaceC3187hl != null) {
            interfaceC3187hl.onFeatureFilesUnzip(zM13981a);
        }
    }
}
