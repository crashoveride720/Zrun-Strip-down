package com.baidu.navisdk.util.statistic.userop;

import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.engineupload.data.C4663a;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4692h;
import com.baidu.navisdk.framework.interfaces.InterfaceC4712p;
import com.baidu.navisdk.interfaces.InterfaceC4819a;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.C7394g;
import com.baidu.p055ar.C3050d0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11807bt;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.userop.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7411b extends AbstractC4595f implements InterfaceC4819a {

    /* JADX INFO: renamed from: w */
    private static C7411b f35551w;

    /* JADX INFO: renamed from: j */
    private String f35552j;

    /* JADX INFO: renamed from: k */
    private long f35553k;

    /* JADX INFO: renamed from: l */
    private long f35554l;

    /* JADX INFO: renamed from: m */
    private StringBuffer f35555m;

    /* JADX INFO: renamed from: n */
    private Map<String, C7410a> f35556n;

    /* JADX INFO: renamed from: o */
    private int f35557o;

    /* JADX INFO: renamed from: p */
    private int f35558p;

    /* JADX INFO: renamed from: q */
    private int f35559q;

    /* JADX INFO: renamed from: r */
    private int f35560r;

    /* JADX INFO: renamed from: s */
    private int f35561s;

    /* JADX INFO: renamed from: t */
    private String f35562t;

    /* JADX INFO: renamed from: u */
    private int f35563u;

    /* JADX INFO: renamed from: v */
    private C7282p.b f35564v;

    public C7411b(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35552j = null;
        this.f35553k = -1L;
        this.f35554l = -1L;
        this.f35555m = new StringBuffer();
        this.f35556n = new HashMap();
        this.f35558p = 1;
        this.f35559q = 0;
        this.f35560r = 0;
        this.f35561s = 0;
        this.f35562t = null;
        this.f35563u = 0;
        this.f35564v = new a();
        C7282p.m38198d().m38201a(this.f35564v);
    }

    /* JADX INFO: renamed from: b */
    private void m39075b(String str, String str2, String str3, String str4) {
        if (m39078g(str)) {
            if (str2 != null) {
                if (str2.trim().equals(C11807bt.f67018aB)) {
                    str2 = "";
                } else if (str2.trim().equals("b")) {
                    str3 = "";
                    str2 = null;
                } else if (str2.trim().equals(C11807bt.f67028aL)) {
                    str4 = "";
                    str2 = null;
                    str3 = null;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("-");
            sb2.append(jCurrentTimeMillis);
            boolean z10 = true;
            if (str2 != null || str3 != null || str4 != null) {
                if (str2 != null) {
                    sb2.append("-a");
                    if (str2.length() > 0) {
                        sb2.append(str2.replaceAll("[-|:]", " "));
                    }
                    z10 = false;
                }
                if (str3 != null) {
                    sb2.append(z10 ? "-" : "|");
                    sb2.append("b");
                    if (str3.length() > 0) {
                        sb2.append(str3.replaceAll("[-|:]", " "));
                    }
                    z10 = false;
                }
                if (str4 != null) {
                    sb2.append(z10 ? "-" : "|");
                    sb2.append(C11807bt.f67028aL);
                    if (str4.length() > 0) {
                        sb2.append(str4.replaceAll("[-|:]", " "));
                    }
                    z10 = false;
                }
            }
            sb2.append(z10 ? "-" : "|");
            sb2.append("p");
            sb2.append((this.f35560r * 256) + (this.f35559q * 16) + this.f35558p + (this.f35561s * 128));
            C4663a.m20952b().m20954a(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    private String m39077f(String str) {
        return (str == null || str.length() == 0) ? str : str.replaceAll("[-:\\|]", "~");
    }

    /* JADX INFO: renamed from: g */
    private boolean m39078g(String str) {
        return TextUtils.equals("13.2.0", str) || TextUtils.equals("13.1.0", str) || TextUtils.equals("2.a.a", str) || TextUtils.equals("d.1.3.1", str) || TextUtils.equals("8.0.3.1499", str) || TextUtils.equals("8.0.2.1498", str);
    }

    /* JADX INFO: renamed from: h */
    private String m39079h(String str) {
        String str2 = "";
        if (!C7283p0.m38228d(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = jSONObject.getJSONObject("ActParam");
                String strOptString = jSONObject2.optString("lj", "");
                InterfaceC4712p interfaceC4712pM21163m = C4678c.m21147p().m21163m();
                if (interfaceC4712pM21163m != null && interfaceC4712pM21163m.mo21189a0()) {
                    str2 = ":1.k-0";
                    interfaceC4712pM21163m.mo21194n(false);
                }
                String strConcat = str2.concat(":1.j-0");
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Statistics-UserOP", "performLoadCacheOPs() loadOP=" + jSONObject2.toString() + ", tmp=" + strConcat);
                }
                if (!strOptString.contains(strConcat)) {
                    jSONObject2.put("lj", strOptString.concat(strConcat));
                }
                if (jSONObject2.isNull("ssid")) {
                    jSONObject2.put("ssid", this.f35552j);
                }
                jSONObject.put("ActParam", jSONObject2);
                return jSONObject.toString();
            } catch (JSONException e10) {
                EnumC7268i enumC7268i = EnumC7268i.STATISTICS;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("Statistics-UserOP", "rebuildHistoryUserOp: " + str);
                    e10.printStackTrace();
                    LogUtil.printExceptionStack(e10);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: o */
    private void m39080o() {
        int i10;
        String str = this.f35562t;
        if (str == null || (i10 = this.f35563u) <= 0) {
            return;
        }
        m39074a(str, i10);
        this.f35562t = null;
        this.f35563u = 0;
    }

    /* JADX INFO: renamed from: p */
    private void m39081p() {
        if (TextUtils.isEmpty(this.f35552j) || m20610g().containsKey("ssid")) {
            return;
        }
        m20605c("ssid", this.f35552j);
        m20596a(true);
    }

    /* JADX INFO: renamed from: q */
    private void m39082q() {
        int iM20529g = m20599b().m20529g();
        if (this.f35557o + 100 > iM20529g || ((this.f35554l > 0 && SystemClock.elapsedRealtime() - this.f35554l > 21600000) || (this.f35557o > 0 && SystemClock.elapsedRealtime() - this.f35553k > 60000))) {
            LogUtil.m37974e("Statistics-UserOP", "checkEnd() end, mOPsTotalSize=" + this.f35557o + "100,maxUserOpContentSize=" + iM20529g);
            m39094n();
        }
    }

    /* JADX INFO: renamed from: r */
    public static C7411b m39083r() {
        if (f35551w == null) {
            synchronized (C7411b.class) {
                try {
                    if (f35551w == null) {
                        f35551w = new C7411b(C4591b.m20535f());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35551w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m39084s() {
        LogUtil.m37974e("Statistics-UserOP", "uploadHistoryOps()");
        if (C4665a.m20958c().m20959a() == null) {
            m39071a(1000L);
            return;
        }
        String str = m20609f().mo20547b() + "/userOp";
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            m39073a(file);
            m20609f().mo20551c(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39087a(String str, String str2, String str3, String str4) {
        long jElapsedRealtime;
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 != null) {
            if (str2.trim().equals(C11807bt.f67018aB)) {
                str2 = "";
            } else if (str2.trim().equals("b")) {
                str3 = "";
                str2 = null;
            } else if (str2.trim().equals(C11807bt.f67028aL)) {
                str4 = "";
                str2 = null;
                str3 = null;
            }
        }
        m39082q();
        m39080o();
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f35553k <= 0) {
            this.f35553k = SystemClock.elapsedRealtime();
            jElapsedRealtime = System.currentTimeMillis() / 1000;
        } else {
            jElapsedRealtime = ((SystemClock.elapsedRealtime() - this.f35553k) / 1000) + 1;
            stringBuffer.append(SystemInfoUtil.COLON);
        }
        stringBuffer.append(str);
        stringBuffer.append("-");
        stringBuffer.append(String.valueOf(jElapsedRealtime));
        boolean z10 = true;
        if (str2 != null || str3 != null || str4 != null) {
            if (str2 != null) {
                str2 = m39077f(str2);
                stringBuffer.append("-a");
                if (str2.length() > 0) {
                    stringBuffer.append(str2);
                }
                z10 = false;
            }
            if (str3 != null) {
                str3 = m39077f(str3);
                stringBuffer.append(z10 ? "-" : "|");
                stringBuffer.append("b");
                if (str3.length() > 0) {
                    stringBuffer.append(str3);
                }
                z10 = false;
            }
            if (str4 != null) {
                str4 = m39077f(str4);
                stringBuffer.append(z10 ? "-" : "|");
                stringBuffer.append(C11807bt.f67028aL);
                if (str4.length() > 0) {
                    stringBuffer.append(str4);
                }
                z10 = false;
            }
        }
        stringBuffer.append(z10 ? "-" : "|");
        stringBuffer.append("p");
        stringBuffer.append((this.f35560r * 256) + (this.f35559q * 16) + this.f35558p + (this.f35561s * 128));
        this.f35554l = SystemClock.elapsedRealtime();
        String string = stringBuffer.toString();
        this.f35555m.append(string);
        this.f35557o += string.length();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("UserOP", "add() ops=" + string + ", mOPsTotalSize=" + this.f35557o);
        }
        try {
            m39076e("lj", this.f35555m.toString());
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37975f("Statistics-UserOP", "ex=" + e10.getMessage());
            }
        }
        m39081p();
        m39075b(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: c */
    public void m39090c(String str) {
        if (str == null) {
            return;
        }
        String str2 = this.f35562t;
        if (str2 == null) {
            this.f35562t = str;
            this.f35563u = 1;
        } else {
            if (str2.equals(str)) {
                this.f35563u++;
                return;
            }
            m39074a(this.f35562t, this.f35563u);
            this.f35562t = str;
            this.f35563u = 1;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m39092d(String str) {
        this.f35552j = str;
        m39081p();
    }

    /* JADX INFO: renamed from: e */
    public boolean m39093e(String str) {
        if (str == null || str.length() <= 0 || !this.f35556n.containsKey(str)) {
            return false;
        }
        C7410a c7410a = this.f35556n.get(str);
        if (c7410a != null) {
            m39087a(str, c7410a.f35548b, c7410a.f35549c, c7410a.f35550d);
            return true;
        }
        this.f35556n.remove(str);
        return false;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: l */
    public void mo20615l() {
        super.mo20615l();
        this.f35553k = -1L;
        this.f35554l = -1L;
        this.f35555m = new StringBuffer();
        this.f35557o = 0;
    }

    /* JADX INFO: renamed from: n */
    public synchronized boolean m39094n() {
        try {
            m20605c("lj", this.f35555m.toString());
            m20605c("ssid", this.f35552j);
            C7394g.m38980d().m38982a();
            String strM38984b = C7394g.m38980d().m38984b();
            if (strM38984b != null) {
                m20605c("rg", strM38984b);
            }
            new C7412c(super.m20610g()).m39095a();
            InterfaceC4692h interfaceC4692hM21153c = C4678c.m21147p().m21153c();
            if (interfaceC4692hM21153c != null && interfaceC4692hM21153c.mo21181O()) {
                SDKDebugFileUtil.get(SDKDebugFileUtil.USEROP_FILENAME).add(this.f35555m.toString());
            }
            super.m20614k();
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m39091d(int i10) {
        this.f35561s = i10;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50008";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.userop.b$a */
    public class a extends C7282p.b {
        public a() {
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20556a(Message message) {
            if (message.what != 1) {
                return;
            }
            C7411b.this.m39084s();
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: b */
        public String mo22646b() {
            return "Statistics-UserOP";
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20555a() {
            m38206a(1);
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: c */
    public String mo20603c() {
        return "userOp/50008";
    }

    /* JADX INFO: renamed from: e */
    private void m39076e(String str, String str2) {
        m20605c(str, str2);
        m20596a(false);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-UserOP";
    }

    /* JADX INFO: renamed from: b */
    public void m39089b(String str) {
        m39087a(str, null, null, null);
    }

    /* JADX INFO: renamed from: b */
    public String m39088b(String str, String str2, String str3) {
        return !C7283p0.m38228d(str) ? str.replaceAll(str2, str3) : str;
    }

    /* JADX INFO: renamed from: a */
    public void m39085a(int i10, int i11) {
        boolean z10 = LogUtil.LOGGABLE;
        if (z10 && i10 != 1 && i10 != 2 && i10 != 3) {
            C3050d0.m13405a("UserOPController setVehicle value(%d) is exception", new Object[]{Integer.valueOf(i10)});
            return;
        }
        if (z10) {
            LogUtil.m37974e("Statistics-UserOP", "setVehicleAndScene() --> vehicle = " + i10 + ", scene = " + i11);
        }
        this.f35558p = i10;
        this.f35559q = i11;
    }

    @Override // com.baidu.navisdk.interfaces.InterfaceC4819a
    /* JADX INFO: renamed from: a */
    public void mo21702a(String str, String str2) {
        m39087a(str, str2, null, null);
    }

    /* JADX INFO: renamed from: a */
    public void m39086a(String str, String str2, String str3) {
        m39087a(str, str2, str3, null);
    }

    /* JADX INFO: renamed from: a */
    private void m39071a(long j10) {
        C7282p.m38198d().m38200a(1);
        C7282p.m38198d().m38202a(1, 0, 0, null, j10);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047 A[Catch: Exception -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x005c, blocks: (B:15:0x003c, B:17:0x0047), top: B:25:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:25:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0047, please report this as an issue */
    /* JADX INFO: renamed from: a */
    private void m39073a(File file) {
        String absolutePath;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile() && file2.length() < 512000) {
                String strM39079h = m39079h(C7294v.m38317d(file2.getAbsolutePath()));
                if (!C7283p0.m38228d(strM39079h)) {
                    C7294v.m38314b(file2.getAbsolutePath(), strM39079h);
                } else {
                    absolutePath = file2.getAbsolutePath();
                    C7294v.m38312a(absolutePath);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("Statistics-UserOP", "handleHistoryUserOpFile->删除异常文件:" + absolutePath);
                    }
                }
            } else {
                try {
                    absolutePath = file2.getAbsolutePath();
                    C7294v.m38312a(absolutePath);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("Statistics-UserOP", "handleHistoryUserOpFile->删除异常文件:" + absolutePath);
                    }
                } catch (Exception e10) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.printException("Statistics-UserOP", e10);
                        e10.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m39074a(String str, int i10) {
        this.f35562t = null;
        this.f35563u = 0;
        if ("3.ka".equals(str)) {
            mo21702a("3.k", String.valueOf(i10));
        } else if ("3.kb".equals(str)) {
            m39087a("3.k", null, String.valueOf(i10), null);
        } else {
            mo21702a(str, String.valueOf(i10));
        }
    }
}
