package com.baidu.navisdk.skyeye;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.debug.C4653b;
import com.baidu.navisdk.debug.C4654c;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.skyeye.log.C6443a;
import com.baidu.navisdk.skyeye.log.C6444b;
import com.baidu.navisdk.skyeye.util.C6446a;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ZipUtils;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.nplatform.comjni.engine.JNIEngine;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import com.umeng.analytics.pro.C11807bt;
import java.io.File;
import java.io.FilenameFilter;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipOutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.skyeye.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6435c {

    /* JADX INFO: renamed from: f */
    public int f29722f;

    /* JADX INFO: renamed from: a */
    private boolean f29717a = false;

    /* JADX INFO: renamed from: b */
    private boolean f29718b = true;

    /* JADX INFO: renamed from: c */
    public boolean f29719c = false;

    /* JADX INFO: renamed from: d */
    public volatile boolean f29720d = false;

    /* JADX INFO: renamed from: e */
    public int f29721e = 0;

    /* JADX INFO: renamed from: g */
    public String f29723g = null;

    /* JADX INFO: renamed from: h */
    public String f29724h = null;

    /* JADX INFO: renamed from: i */
    public String f29725i = null;

    /* JADX INFO: renamed from: j */
    private final ArrayList f29726j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private final ArrayList<String> f29727k = new ArrayList<>();

    /* JADX INFO: renamed from: l */
    private String f29728l = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.c$b */
    public class b implements FilenameFilter {
        public b(C6435c c6435c) {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return !TextUtils.isEmpty(str) && str.startsWith("eyespy_");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.c$c */
    public class c implements FilenameFilter {
        public c(C6435c c6435c) {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith("coreLog");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31387a(File file, ArrayList<String> arrayList, boolean z10) throws UnsupportedEncodingException {
        C7331e c7331e = new C7331e();
        c7331e.f35023a = true;
        c7331e.f35024b = "datafile";
        c7331e.f35025c = file;
        StringBuffer stringBuffer = new StringBuffer("buildtime=");
        HashMap<String, String> map = new HashMap<>();
        map.put("buildtime", C7261e0.m38051c());
        stringBuffer.append(URLEncoder.encode(C7261e0.m38051c(), DataUtil.UTF8));
        map.put("content", TextUtils.isEmpty(this.f29723g) ? "" : this.f29723g);
        stringBuffer.append("&content=");
        stringBuffer.append(URLEncoder.encode(TextUtils.isEmpty(this.f29723g) ? "" : this.f29723g, DataUtil.UTF8));
        map.put("cuid", C7261e0.m38054e());
        stringBuffer.append("&cuid=");
        stringBuffer.append(URLEncoder.encode(C7261e0.m38054e(), DataUtil.UTF8));
        map.put("file_type", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        stringBuffer.append("&file_type=");
        stringBuffer.append(URLEncoder.encode(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, DataUtil.UTF8));
        map.put("ignoreLogin", "1");
        stringBuffer.append("&ignoreLogin=");
        stringBuffer.append(URLEncoder.encode("1", DataUtil.UTF8));
        map.put("mb", "" + VDeviceAPI.getPhoneType());
        stringBuffer.append("&mb=");
        stringBuffer.append(URLEncoder.encode(VDeviceAPI.getPhoneType(), DataUtil.UTF8));
        map.put(C11807bt.f67116x, "0");
        stringBuffer.append("&os=");
        stringBuffer.append(URLEncoder.encode("0", DataUtil.UTF8));
        String str = "";
        for (String str2 : this.f29727k) {
            str = TextUtils.isEmpty(str) ? str2 : str + ";" + str2;
        }
        map.put("pic", str);
        stringBuffer.append("&pic=");
        stringBuffer.append(URLEncoder.encode(str, DataUtil.UTF8));
        map.put("problem_id", "" + this.f29721e);
        stringBuffer.append("&problem_id=");
        stringBuffer.append(URLEncoder.encode("" + this.f29721e, DataUtil.UTF8));
        map.put(StatisticConstants.SCREENSHOT, TextUtils.isEmpty(this.f29725i) ? "" : this.f29725i);
        stringBuffer.append("&screenshot=");
        stringBuffer.append(URLEncoder.encode(TextUtils.isEmpty(this.f29725i) ? "" : this.f29725i, DataUtil.UTF8));
        map.put("source", "" + this.f29721e);
        stringBuffer.append("&source=");
        stringBuffer.append(URLEncoder.encode("" + this.f29721e, DataUtil.UTF8));
        if (C4820j.m21713h()) {
            map.put("sv", C4820j.m21707b());
            stringBuffer.append("&sv=");
            stringBuffer.append(URLEncoder.encode(C4820j.m21707b(), DataUtil.UTF8));
        } else {
            map.put("sv", C7261e0.m38065k());
            stringBuffer.append("&sv=");
            stringBuffer.append(URLEncoder.encode(C7261e0.m38065k(), DataUtil.UTF8));
        }
        C7325a.m38525a(map);
        map.put(HttpConstants.SIGN, C7302z.m38345b("skyeye" + C7329c.m38541a(map) + "b428c8dad16d0bc031b4d7ef4e7bec80").toLowerCase());
        C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("SkyEyePostLog"), map, new d(file, arrayList), c7331e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m31396b(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            File file = new File(it.next());
            try {
                if (file.getName().contains("netUrlLog")) {
                    JNIEngine.removeUrlLog();
                } else {
                    file.delete();
                }
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38108a("", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m31398g() {
        this.f29726j.clear();
        this.f29727k.clear();
        this.f29719c = false;
        this.f29723g = null;
        this.f29724h = null;
        this.f29725i = null;
    }

    /* JADX INFO: renamed from: h */
    private boolean m31399h() {
        int i10 = C5044f.m23195c().f24119c.f24325y;
        if (i10 < 0) {
            i10 = -1;
        }
        return (i10 & this.f29721e) != 0;
    }

    /* JADX INFO: renamed from: c */
    public String[] m31404c() {
        List<String> keyFileList = SDKDebugFileUtil.getKeyFileList(SDKDebugFileUtil.getSdkLogFilePath(), SDKDebugFileUtil.NORMAL_ALL_LOG);
        String engineNetLogPath = SDKDebugFileUtil.getEngineNetLogPath();
        if (new File(engineNetLogPath).exists()) {
            keyFileList.add(engineNetLogPath);
        }
        String[] strArr = new String[keyFileList.size()];
        keyFileList.toArray(strArr);
        return strArr;
    }

    /* JADX INFO: renamed from: d */
    public void m31405d() {
        this.f29717a = C5044f.m23195c().f24119c.f24324x;
    }

    /* JADX INFO: renamed from: e */
    public boolean m31406e() {
        return this.f29717a;
    }

    /* JADX INFO: renamed from: f */
    public void m31407f() {
        this.f29717a = false;
        m31389a(false);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.c$a */
    public class a extends AbstractC7333g {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0033  */
        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            boolean z10;
            LogUtil.m37974e("BNEyeSpyPaperModel", "postUserStatus().ok statusCode=" + i10 + ", s=" + str);
            if (i10 == 200) {
                try {
                    if (new JSONObject(str).optInt("errno", -1) == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } else {
                z10 = false;
            }
            C6435c.this.f29718b = z10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("BNEyeSpyPaperModel", "postUserStatus().err statusCode=" + i10 + ", s=" + str);
            C6435c.this.f29718b = false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.c$e */
    public class e extends AbstractC7333g {
        public e() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            LogUtil.m37974e("BNEyeSpyPaperModel", "responseString:" + str);
            if (i10 == 200) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.optInt("err_no", -1) == 0) {
                        C6435c.this.f29728l = jSONObject.optJSONObject("result").optString("url");
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("BNEyeSpyPaperModel", "responseString:" + str);
        }
    }

    /* JADX INFO: renamed from: b */
    private int m31394b(int i10, C6443a c6443a) {
        if (i10 != 64 && !m31390a(i10)) {
            return 10;
        }
        boolean zM38018e = C7257c0.m38018e(C4665a.m20958c().m20959a());
        C6444b c6444b = c6443a == null ? null : c6443a.f29744i;
        if (c6444b == null) {
            return 10;
        }
        if (zM38018e) {
            return c6444b.f29746b;
        }
        return c6444b.f29747c;
    }

    /* JADX INFO: renamed from: b */
    private String[] m31397b(C6444b c6444b) {
        long jM31411b;
        long j10;
        long jM31409a;
        if (c6444b != null) {
            jM31411b = c6444b.m31411b();
            jM31409a = c6444b.m31409a();
            if (C7257c0.m38018e(C4665a.m20958c().m20959a())) {
                j10 = (((long) c6444b.f29746b) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 10;
            } else {
                j10 = (((long) c6444b.f29747c) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 10;
            }
        } else {
            jM31411b = -1;
            j10 = 10485760;
            jM31409a = -1;
        }
        String[] strArrM20876b = C4653b.m20865k().m20876b(jM31411b, jM31409a);
        if (strArrM20876b == null) {
            return null;
        }
        return C4654c.m20883a(strArrM20876b, j10);
    }

    /* JADX INFO: renamed from: b */
    public void m31403b() {
        this.f29726j.clear();
    }

    /* JADX INFO: renamed from: b */
    private String m31395b(String str) {
        this.f29728l = null;
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        c7331e.f35024b = "pic";
        c7331e.f35025c = new File(str);
        C7328b.m38537a().mo18694b("https://appnavi.baidu.com/mop/uploadpic?", new HashMap<>(), new e(), c7331e);
        if (TextUtils.isEmpty(this.f29728l)) {
            return null;
        }
        return this.f29728l;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.c$d */
    public class d extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ File f29730a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f29731b;

        public d(File file, ArrayList arrayList) {
            this.f29730a = file;
            this.f29731b = arrayList;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNEyeSpyPaperModel", "uploadFile onSuccess:" + str);
            }
            if (C6435c.this.f29721e == 64) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "上报成功");
            }
            File file = this.f29730a;
            if (file != null && file.exists()) {
                try {
                    this.f29730a.delete();
                } catch (Exception e10) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.printException("", e10);
                    }
                }
            }
            C6435c.this.m31396b((ArrayList<String>) this.f29731b);
            C6435c.this.f29720d = false;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNEyeSpyPaperModel", "uploadFile onFailure :" + str);
            }
            if (C6435c.this.f29721e == 64) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "上报失败");
            }
            File file = this.f29730a;
            if (file != null && file.exists()) {
                try {
                    this.f29730a.delete();
                } catch (Exception e10) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.printException("", e10);
                    }
                }
            }
            C6435c.this.f29720d = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31400a() {
        if (m31406e() && this.f29718b) {
            return;
        }
        this.f29717a = true;
        m31389a(true);
    }

    /* JADX INFO: renamed from: a */
    private void m31389a(boolean z10) {
        String str = "1";
        try {
            StringBuffer stringBuffer = new StringBuffer("bduss=");
            HashMap<String, String> map = new HashMap<>();
            map.put("bduss", "");
            stringBuffer.append(URLEncoder.encode("", DataUtil.UTF8));
            map.put("cuid", C7261e0.m38054e());
            stringBuffer.append("&cuid=");
            stringBuffer.append(URLEncoder.encode(C7261e0.m38054e(), DataUtil.UTF8));
            map.put("ignoreLogin", "1");
            stringBuffer.append("&ignoreLogin=");
            stringBuffer.append(URLEncoder.encode("1", DataUtil.UTF8));
            map.put("option", z10 ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            stringBuffer.append("&option=");
            if (!z10) {
                str = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            }
            URLEncoder.encode(str, DataUtil.UTF8);
            map.put(C11807bt.f67116x, "0");
            URLEncoder.encode("0", DataUtil.UTF8);
            map.put("osv", VDeviceAPI.getOsVersion());
            URLEncoder.encode(VDeviceAPI.getOsVersion(), DataUtil.UTF8);
            if (C4820j.m21713h()) {
                map.put("sv", C4820j.m21707b());
                URLEncoder.encode(C4820j.m21707b(), DataUtil.UTF8);
            } else {
                map.put("sv", C7261e0.m38065k());
                URLEncoder.encode(C7261e0.m38065k(), DataUtil.UTF8);
            }
            C7325a.m38525a(map);
            String str2 = "skyeye" + C7329c.m38541a(map) + "b428c8dad16d0bc031b4d7ef4e7bec80";
            map.put(HttpConstants.SIGN, C7302z.m38345b(str2).toLowerCase());
            LogUtil.m37974e("BNEyeSpyPaperModel", "postUserStatus().ok signStr=".concat(str2));
            C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("SkyEyeUser"), map, new a(), null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31401a(C6443a c6443a) {
        if (!m31399h()) {
            LogUtil.m37974e("BNEyeSpyPaperModel", "uploadLogFile return switcher is off");
            return;
        }
        this.f29720d = true;
        if (this.f29721e == 64) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "正在上报");
        }
        ArrayList<String> arrayListM31385a = m31385a(this.f29721e, c6443a);
        if (arrayListM31385a.isEmpty()) {
            return;
        }
        int iM31394b = m31394b(this.f29721e, c6443a);
        File fileM31383a = m31383a(arrayListM31385a, iM31394b);
        try {
            if (m31392a(fileM31383a, iM31394b)) {
                fileM31383a.delete();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNEyeSpyPaperModel", "uploadLogFile size is to large delete ");
                }
                this.f29720d = false;
                return;
            }
            try {
                m31402a(this.f29726j);
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("", e10);
                }
            }
            try {
                m31387a(fileM31383a, arrayListM31385a, false);
            } catch (Exception e11) {
                LogUtil.m37974e("BNEyeSpyPaperModel", "uploadLogFile Exception : " + e11.getMessage());
                this.f29720d = false;
            }
            m31398g();
        } catch (Exception e12) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("", e12);
            }
            fileM31383a.delete();
            this.f29720d = false;
        }
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<String> m31385a(int i10, C6443a c6443a) {
        String[] list;
        String[] strArr;
        C6444b c6444b = c6443a == null ? null : c6443a.f29744i;
        ArrayList<String> arrayList = new ArrayList<>();
        int i11 = 0;
        if (i10 == 2048) {
            String[] strArrM31404c = m31404c();
            if (strArrM31404c != null) {
                int length = strArrM31404c.length;
                while (i11 < length) {
                    arrayList.add(strArrM31404c[i11]);
                    i11++;
                }
            }
        } else {
            int i12 = this.f29721e;
            if (i12 == 1 || i12 == 2) {
                new C6446a().m31440b();
            }
            if (m31390a(i10) && c6444b != null && (c6444b.f29753i & 8) != 0 && (strArr = c6444b.f29751g) != null) {
                Collections.addAll(arrayList, strArr);
            }
            String initLogPath = DefaultJniNavControl.sInstance.getInitLogPath(0);
            if (!TextUtils.isEmpty(initLogPath)) {
                arrayList.add(initLogPath);
            }
            String initLogPath2 = DefaultJniNavControl.sInstance.getInitLogPath(1);
            if (!TextUtils.isEmpty(initLogPath2)) {
                arrayList.add(initLogPath2);
            }
            String strM20879d = C4653b.m20865k().m20879d();
            File file = TextUtils.isEmpty(strM20879d) ? null : new File(strM20879d);
            if (file != null && file.exists() && (list = file.list(new b(this))) != null) {
                int length2 = list.length;
                while (i11 < length2) {
                    arrayList.add(strM20879d + File.separator + list[i11]);
                    i11++;
                }
            }
            if (i10 == 64 || (m31390a(i10) && c6444b != null && (c6444b.f29753i & 4) != 0)) {
                C4653b.m20865k().m20881f();
                String[] strArrM31393a = m31393a(c6444b);
                if (strArrM31393a != null) {
                    Collections.addAll(arrayList, strArrM31393a);
                }
            }
            if (i10 != 64 && (!m31390a(i10) || c6444b == null || (c6444b.f29753i & 2) == 0)) {
                File fileM20880e = C4653b.m20865k().m20880e();
                String path = fileM20880e != null ? fileM20880e.getPath() : null;
                if (!TextUtils.isEmpty(path)) {
                    arrayList.add(path);
                    return arrayList;
                }
            } else {
                String[] strArrM31397b = m31397b(c6444b);
                if (strArrM31397b != null) {
                    Collections.addAll(arrayList, strArrM31397b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private String[] m31393a(C6444b c6444b) {
        long jM31411b;
        long j10;
        long jM31409a;
        long j11;
        if (c6444b != null) {
            jM31411b = c6444b.m31411b();
            jM31409a = c6444b.m31409a();
            if (C7257c0.m38018e(C4665a.m20958c().m20959a())) {
                j11 = (((long) c6444b.f29746b) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 10;
            } else {
                j11 = (((long) c6444b.f29747c) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 10;
            }
            j10 = j11 * 8;
        } else {
            jM31411b = -1;
            j10 = 10485760;
            jM31409a = -1;
        }
        String[] strArrM20873a = C4653b.m20865k().m20873a(jM31411b, jM31409a);
        if (strArrM20873a == null) {
            return null;
        }
        return C4654c.m20883a(strArrM20873a, j10);
    }

    /* JADX INFO: renamed from: a */
    private void m31388a(String str) {
        File[] fileArrListFiles = new File(str).listFiles(new c(this));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                try {
                    file.delete();
                } catch (Exception e10) {
                    if (EnumC7268i.EYE_SPY.m38117c()) {
                        EnumC7268i.EYE_SPY.m38115c("delOldUploadZipFile err :" + e10);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private File m31383a(ArrayList<String> arrayList, int i10) {
        String str = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String strM20879d = C4653b.m20865k().m20879d();
        m31388a(strM20879d);
        File file = new File(strM20879d, "coreLog" + str + OTAManager.OTA_ZIP_SUFFIX);
        ZipOutputStream zipOutputStream = null;
        try {
            file.getParentFile().mkdirs();
            zipOutputStream = ZipUtils.getZipOutputStream(file);
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                File file2 = new File(it.next());
                if (file2.exists()) {
                    EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
                    if (enumC7268i.m38114b()) {
                        enumC7268i.m38113b("BNEyeSpyPaperModel", "ZipUtils path:" + file2.getPath());
                    }
                    try {
                        if (!m31392a(file2, 10)) {
                            ZipUtils.zip(file2, zipOutputStream, file2.getName());
                        }
                        long length = (file.length() / 1024) / 1024;
                        if (enumC7268i.m38114b()) {
                            enumC7268i.m38113b("BNEyeSpyPaperModel", "ZipUtils tmpSize:" + length);
                        }
                        if (length > i10) {
                            break;
                        }
                    } catch (Exception e10) {
                        EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
                        if (enumC7268i2.m38123e()) {
                            enumC7268i2.m38127g("zipAllFile Exception:" + e10.getMessage());
                        }
                    }
                }
            }
        } catch (Exception e11) {
            EnumC7268i enumC7268i3 = EnumC7268i.EYE_SPY;
            if (enumC7268i3.m38123e()) {
                enumC7268i3.m38127g("zipAllFile getZipOutputStream Exception :" + e11.getMessage());
            }
        } finally {
            ZipUtils.closeStrem(zipOutputStream);
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    private boolean m31390a(int i10) {
        return i10 == 128 || i10 == 1024 || i10 == 512;
    }

    /* JADX INFO: renamed from: a */
    public void m31402a(ArrayList arrayList) {
        this.f29727k.clear();
        this.f29725i = null;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strM31395b = m31395b((String) arrayList.get(i10));
            if (strM31395b != null) {
                this.f29727k.add(strM31395b);
            }
        }
        if (this.f29719c) {
            LogUtil.m37974e("BNEyeSpyPaperModel", "isScreenShoting wait 1s");
            try {
                Thread.sleep(1000L);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        String str = this.f29724h;
        if (str != null) {
            this.f29725i = m31395b(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m31392a(File file, int i10) {
        return file.length() > ((long) i10) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }
}
