package com.baidu.p055ar;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.baidu.p055ar.arplay.core.engine.ARPScriptEnvironment;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.obr.OBRConfig;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.gm */
/* JADX INFO: loaded from: classes.dex */
public class C3161gm {

    /* JADX INFO: renamed from: F */
    private final C3140fs f15023F;
    private String mBaseUrl;
    private Context mContext;
    private String mDirectory;

    /* JADX INFO: renamed from: sB */
    InterfaceC3141ft f15024sB;

    /* JADX INFO: renamed from: uZ */
    private OBRConfig f15026uZ;

    /* JADX INFO: renamed from: vb */
    private int f15028vb = 0;

    /* JADX INFO: renamed from: vc */
    private long f15029vc = 0;

    /* JADX INFO: renamed from: vd */
    private HashMap<String, Long> f15030vd = new HashMap<>();

    /* JADX INFO: renamed from: ve */
    private InterfaceC3157gi f15031ve = new InterfaceC3157gi() { // from class: com.baidu.ar.gm.2
        @Override // com.baidu.p055ar.InterfaceC3157gi
        /* JADX INFO: renamed from: aP */
        public void mo13839aP(String str) {
            String str2 = C3161gm.this.mDirectory + C3161gm.this.m13874aU(str);
            C3161gm.this.m13873aT("OBRDownloader download success result : " + str);
            if (C3161gm.this.f15027va != null) {
                C3161gm.this.f15027va.mo13834aN(str);
            }
            if (C3161gm.this.f15030vd.get(str) != null) {
                C3161gm.this.f15030vd.put(str, Long.valueOf(System.currentTimeMillis() - ((Long) C3161gm.this.f15030vd.get(str)).longValue()));
            }
            C3161gm.this.m13872a("response_obr_path", "obr_path", str2, str);
        }

        @Override // com.baidu.p055ar.InterfaceC3157gi
        /* JADX INFO: renamed from: aQ */
        public void mo13840aQ(String str) {
            String str2 = C3161gm.this.mDirectory + C3161gm.this.m13874aU(str);
            C3161gm.this.m13873aT("OBRDownloader download failed result : " + str);
            C3161gm.this.m13872a("response_obr_failure", "obr_failure", str2, str);
        }
    };

    /* JADX INFO: renamed from: uY */
    private InterfaceC3156gh f15025uY = C3160gl.m13866eJ();

    /* JADX INFO: renamed from: va */
    private InterfaceC3155gg f15027va = C3160gl.m13867eK();

    public C3161gm(Context context, C3140fs c3140fs, OBRConfig oBRConfig) {
        this.mBaseUrl = null;
        this.mContext = context;
        this.f15023F = c3140fs;
        m13880eM();
        if (oBRConfig != null) {
            this.f15026uZ = oBRConfig;
            this.mBaseUrl = oBRConfig.getBaseUrl();
            this.mDirectory = oBRConfig.getDirectory();
            InterfaceC3156gh interfaceC3156gh = this.f15025uY;
            if (interfaceC3156gh != null) {
                interfaceC3156gh.mo13838h(context);
                if (oBRConfig.isLogEnable()) {
                    C3264kf.m14459c("OBRModule", "OBRDownloader open Success");
                }
                try {
                    this.f15027va.mo13831a(oBRConfig.getBaseUrl(), oBRConfig.getDirectory(), oBRConfig.getMaxSize());
                    if (oBRConfig.isLogEnable()) {
                        C3264kf.m14459c("OBRModule", "OBRCache open Success");
                        this.f15025uY.setDebug(true);
                        this.f15027va.setDebug(true);
                    }
                } catch (Exception e10) {
                    if (oBRConfig.isLogEnable()) {
                        C3264kf.m14459c("OBRModule", "OBRCache open failed : " + e10.getMessage());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aT */
    public void m13873aT(String str) {
        OBRConfig oBRConfig = this.f15026uZ;
        if (oBRConfig == null || !oBRConfig.isLogEnable()) {
            return;
        }
        C3264kf.m14459c("OBRModule", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aU */
    public String m13874aU(String str) {
        Uri uri = Uri.parse(str);
        uri.getScheme();
        uri.getAuthority();
        return uri.getPath();
    }

    /* JADX INFO: renamed from: aV */
    private boolean m13875aV(String str) {
        if (this.f15027va.mo13833aM(str)) {
            String strM13876aW = m13876aW(str);
            if (!TextUtils.isEmpty(strM13876aW)) {
                return m13882p(strM13876aW, str);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: aW */
    private String m13876aW(String str) {
        if (this.f15026uZ == null || this.mBaseUrl == null) {
            return str;
        }
        return this.mBaseUrl + str;
    }

    /* JADX INFO: renamed from: eM */
    private void m13880eM() {
        InterfaceC3141ft interfaceC3141ft = new InterfaceC3141ft() { // from class: com.baidu.ar.gm.1
            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: a */
            public void mo13283a(int i10, int i11, HashMap<String, Object> map) {
                if (i10 == 8200) {
                    C3161gm.this.m13873aT("OBRModule receive msg : 8200");
                    C3161gm.this.m13881l(map);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: q */
            public List<Integer> mo13284q() {
                return Arrays.asList(8200);
            }
        };
        this.f15024sB = interfaceC3141ft;
        C3140fs c3140fs = this.f15023F;
        if (c3140fs != null) {
            c3140fs.m13746c(interfaceC3141ft);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m13881l(HashMap<String, Object> map) {
        if (map != null) {
            String str = (String) map.get("event_name");
            m13873aT("OBRModule receive msg : " + str);
            HashMap map2 = (HashMap) map.get("event_data");
            if (map2 != null) {
                if (!TextUtils.equals(str, "engine_request_download")) {
                    TextUtils.equals(str, "engine_request_json");
                    return;
                }
                String str2 = (String) map2.get("url");
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                if (TextUtils.isEmpty(str2)) {
                    m13873aT("obr empty url received form engine");
                    return;
                }
                if (str2.startsWith("icon")) {
                    return;
                }
                m13873aT("OBRModule receive download msg : ".concat(str2));
                if (this.f15030vd.keySet().size() == 0) {
                    this.f15029vc = System.currentTimeMillis();
                }
                this.f15030vd.put(str2, Long.valueOf(System.currentTimeMillis()));
                m13883a(str2, this.f15031ve);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m13882p(String str, String str2) {
        try {
            IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
            if (iHttpRequestNewRequest == null) {
                return false;
            }
            return this.f15027va.mo13836o(iHttpRequestNewRequest.setUrl(str).setMethod("HEAD").execute().getHeader("Last-Modified"), str2);
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13883a(String str, InterfaceC3157gi interfaceC3157gi) {
        String strM13874aU = m13874aU(str);
        InterfaceC3155gg interfaceC3155gg = this.f15027va;
        if (interfaceC3155gg == null || this.f15025uY == null) {
            return;
        }
        if (!interfaceC3155gg.mo13832aL(strM13874aU)) {
            this.f15025uY.mo13837a(str, this.mDirectory + strM13874aU, interfaceC3157gi);
            return;
        }
        m13873aT("OBRModule download check file exist");
        if (!m13875aV(str)) {
            m13873aT("OBRModule download check file is fresh");
            interfaceC3157gi.mo13839aP(str);
            return;
        }
        m13873aT("OBRModule download check file is expired");
        this.f15027va.mo13835aO(str);
        this.f15025uY.mo13837a(str, this.mDirectory + strM13874aU, interfaceC3157gi);
    }

    /* JADX INFO: renamed from: eL */
    public void m13884eL() {
        HashMap map = new HashMap();
        map.put("gesture_scroll", "interaction_obr_move");
        map.put("gesture_two_finger_scroll", "interaction_obr_rotate");
        map.put("gesture_two_finger_rotate", "interaction_obr_rotate");
        map.put("gesture_two_finger_pinch", "interaction_obr_scale_down");
        map.put("gesture_two_finger_unpinch", "interaction_obr_scale_up");
        HashMap map2 = new HashMap();
        map2.put("continuous_mapping", map);
        ARPScriptEnvironment.getInstance().setSharedEnvironmentKV("interactioninfo", map2);
    }

    public void pause() {
        InterfaceC3156gh interfaceC3156gh = this.f15025uY;
        if (interfaceC3156gh != null) {
            interfaceC3156gh.pause();
        }
    }

    public void release() {
        C3160gl.release();
        this.f15026uZ = null;
        this.f15025uY = null;
        this.f15027va = null;
        this.mContext = null;
    }

    public void resume() {
        InterfaceC3156gh interfaceC3156gh = this.f15025uY;
        if (interfaceC3156gh != null) {
            interfaceC3156gh.resume();
        }
    }

    public void setDownloadComplete() {
        int i10 = 0;
        long j10 = 0;
        for (String str : this.f15030vd.keySet()) {
            i10++;
            long jLongValue = this.f15030vd.get(str).longValue();
            j10 += jLongValue;
            long j11 = jLongValue / 1000;
            m13873aT("下载（" + str + "）所需时间：" + ((int) ((j11 / 60) % 60)) + SystemInfoUtil.COLON + ((int) (j11 % 60)) + "." + (jLongValue % 1000));
        }
        long j12 = j10 / ((long) i10);
        long j13 = j12 / 1000;
        m13873aT("下载（" + i10 + "）个模型所需平均时间：" + ((int) ((j13 / 60) % 60)) + SystemInfoUtil.COLON + ((int) (j13 % 60)) + "." + (j12 % 1000));
        if (this.f15029vc != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f15029vc;
            long j14 = jCurrentTimeMillis / 1000;
            m13873aT("下载（" + i10 + "）个模型总共需要时间：" + ((int) ((j14 / 60) % 60)) + SystemInfoUtil.COLON + ((int) (j14 % 60)) + "." + (jCurrentTimeMillis % 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13872a(String str, String str2, String str3, String str4) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", str);
        HashMap map2 = new HashMap();
        map2.put(str2, str3);
        map2.put("url", m13876aW(str4));
        map.put("event_data", map2);
        m13873aT("OBRModule send message to engine : " + map.toString());
        this.f15023F.m13745b(ARPMessageType.MSG_TYPE_SDK_TO_OBR, map);
    }
}
