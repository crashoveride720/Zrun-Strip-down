package com.baidu.location.p070b;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p071c.C3712b;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p075e.AbstractC3744f;
import com.baidu.location.p075e.C3738b;
import com.baidu.location.p075e.C3742d;
import com.baidu.location.p075e.C3745g;
import com.baidu.location.p075e.C3746h;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.UIMsg;
import com.iflytek.sparkchain.utils.DataUtil;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.i */
/* JADX INFO: loaded from: classes2.dex */
public class C3656i {

    /* JADX INFO: renamed from: f */
    public static String f17113f = "0";

    /* JADX INFO: renamed from: j */
    private static C3656i f17114j;

    /* JADX INFO: renamed from: I */
    private Handler f17123I;

    /* JADX INFO: renamed from: k */
    private int f17137k = 1;

    /* JADX INFO: renamed from: l */
    private double f17138l = 0.699999988079071d;

    /* JADX INFO: renamed from: m */
    private String f17139m = "3G|4G";

    /* JADX INFO: renamed from: n */
    private int f17140n = 1;

    /* JADX INFO: renamed from: o */
    private int f17141o = 307200;

    /* JADX INFO: renamed from: p */
    private int f17142p = 15;

    /* JADX INFO: renamed from: q */
    private int f17143q = 1;

    /* JADX INFO: renamed from: r */
    private double f17144r = 3.5d;

    /* JADX INFO: renamed from: s */
    private double f17145s = 3.0d;

    /* JADX INFO: renamed from: t */
    private double f17146t = 0.5d;

    /* JADX INFO: renamed from: u */
    private int f17147u = 300;

    /* JADX INFO: renamed from: v */
    private int f17148v = 60;

    /* JADX INFO: renamed from: w */
    private int f17149w = 0;

    /* JADX INFO: renamed from: x */
    private int f17150x = 60;

    /* JADX INFO: renamed from: y */
    private int f17151y = 0;

    /* JADX INFO: renamed from: z */
    private long f17152z = 0;

    /* JADX INFO: renamed from: A */
    private b f17115A = null;

    /* JADX INFO: renamed from: B */
    private boolean f17116B = false;

    /* JADX INFO: renamed from: C */
    private boolean f17117C = false;

    /* JADX INFO: renamed from: D */
    private int f17118D = 0;

    /* JADX INFO: renamed from: E */
    private float f17119E = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: F */
    private float f17120F = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: G */
    private long f17121G = 0;

    /* JADX INFO: renamed from: H */
    private int f17122H = 500;

    /* JADX INFO: renamed from: a */
    long f17129a = 0;

    /* JADX INFO: renamed from: b */
    Location f17130b = null;

    /* JADX INFO: renamed from: c */
    Location f17131c = null;

    /* JADX INFO: renamed from: d */
    StringBuilder f17132d = null;

    /* JADX INFO: renamed from: e */
    long f17133e = 0;

    /* JADX INFO: renamed from: J */
    private byte[] f17124J = new byte[4];

    /* JADX INFO: renamed from: K */
    private byte[] f17125K = null;

    /* JADX INFO: renamed from: L */
    private int f17126L = 0;

    /* JADX INFO: renamed from: M */
    private List<Byte> f17127M = null;

    /* JADX INFO: renamed from: N */
    private boolean f17128N = false;

    /* JADX INFO: renamed from: g */
    int f17134g = 0;

    /* JADX INFO: renamed from: h */
    double f17135h = 116.22345545d;

    /* JADX INFO: renamed from: i */
    double f17136i = 40.245667323d;

    /* JADX INFO: renamed from: com.baidu.location.b.i$a */
    public static class a implements HostnameVerifier {

        /* JADX INFO: renamed from: a */
        private URL f17156a;

        public a(URL url) {
            this.f17156a = url;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f17156a.getHost().equals(str);
        }
    }

    private C3656i() {
        this.f17123I = null;
        this.f17123I = new Handler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m15884a(File file, String str) {
        String string = UUID.randomUUID().toString();
        try {
            HttpsURLConnection.setDefaultSSLSocketFactory(C3746h.m16500k());
            URL url = new URL(str);
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
            httpsURLConnection.setReadTimeout(10000);
            httpsURLConnection.setConnectTimeout(10000);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty("Charset", DataUtil.UTF8);
            httpsURLConnection.setHostnameVerifier(new a(url));
            httpsURLConnection.setRequestProperty("connection", NavigationLuaField.NAVI_LUA_NPC_CLOSE);
            httpsURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + string);
            if (file == null || !file.exists()) {
                return "0";
            }
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            StringBuffer stringBuffer = new StringBuffer(HttpClient.ENDFLAG);
            stringBuffer.append(string);
            stringBuffer.append("\r\n");
            stringBuffer.append("Content-Disposition: form-data; name=\"location_dat\"; filename=\"" + file.getName() + "\"\r\n");
            stringBuffer.append("Content-Type: application/octet-stream; charset=utf-8\r\n\r\n");
            dataOutputStream.write(stringBuffer.toString().getBytes());
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 == -1) {
                    break;
                }
                dataOutputStream.write(bArr, 0, i10);
            }
            fileInputStream.close();
            dataOutputStream.write("\r\n".getBytes());
            dataOutputStream.write((HttpClient.ENDFLAG + string + HttpClient.ENDFLAG + "\r\n").getBytes());
            dataOutputStream.flush();
            dataOutputStream.close();
            int responseCode = httpsURLConnection.getResponseCode();
            outputStream.close();
            httpsURLConnection.disconnect();
            int i11 = this.f17151y + UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
            this.f17151y = i11;
            m15894c(i11);
            return responseCode == 200 ? "1" : "0";
        } catch (MalformedURLException | IOException unused) {
            return "0";
        } catch (Exception e10) {
            e10.printStackTrace();
            return "0";
        }
    }

    /* JADX INFO: renamed from: b */
    private String m15890b(String str) {
        Calendar calendar = Calendar.getInstance();
        return String.format(str, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    /* JADX INFO: renamed from: c */
    private void m15896c(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("on")) {
                    this.f17137k = jSONObject.getInt("on");
                }
                if (jSONObject.has("bash")) {
                    this.f17138l = jSONObject.getDouble("bash");
                }
                if (jSONObject.has("net")) {
                    this.f17139m = jSONObject.getString("net");
                }
                if (jSONObject.has("tcon")) {
                    this.f17140n = jSONObject.getInt("tcon");
                }
                if (jSONObject.has("tcsh")) {
                    this.f17141o = jSONObject.getInt("tcsh");
                }
                if (jSONObject.has("per")) {
                    this.f17142p = jSONObject.getInt("per");
                }
                if (jSONObject.has("chdron")) {
                    this.f17143q = jSONObject.getInt("chdron");
                }
                if (jSONObject.has("spsh")) {
                    this.f17144r = jSONObject.getDouble("spsh");
                }
                if (jSONObject.has("acsh")) {
                    this.f17145s = jSONObject.getDouble("acsh");
                }
                if (jSONObject.has("stspsh")) {
                    this.f17146t = jSONObject.getDouble("stspsh");
                }
                if (jSONObject.has("drstsh")) {
                    this.f17147u = jSONObject.getInt("drstsh");
                }
                if (jSONObject.has("stper")) {
                    this.f17148v = jSONObject.getInt("stper");
                }
                if (jSONObject.has("nondron")) {
                    this.f17149w = jSONObject.getInt("nondron");
                }
                if (jSONObject.has("nondrper")) {
                    this.f17150x = jSONObject.getInt("nondrper");
                }
                if (jSONObject.has("uptime")) {
                    this.f17152z = jSONObject.getLong("uptime");
                }
                m15908k();
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m15899d(String str) {
        try {
            File file = new File(C3745g.f17792a + "/grtcf.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                int i10 = randomAccessFile.readInt();
                randomAccessFile.seek(8L);
                int i11 = randomAccessFile.readInt();
                if (i11 < 4096) {
                    byte[] bArr = new byte[i11];
                    randomAccessFile.read(bArr, 0, i11);
                    String str2 = new String(bArr);
                    if (str2.contains(m15890b("%d_%02d_%02d")) && str2.contains(SystemInfoUtil.COLON)) {
                        try {
                            String[] strArrSplit = str2.split(SystemInfoUtil.COLON);
                            if (strArrSplit.length > 1) {
                                this.f17151y = Integer.valueOf(strArrSplit[1]).intValue();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                for (int i12 = 1; i12 <= i10; i12++) {
                    randomAccessFile.seek(i12 * 2048);
                    int i13 = randomAccessFile.readInt();
                    if (i13 <= 4096) {
                        byte[] bArr2 = new byte[i13];
                        randomAccessFile.read(bArr2, 0, i13);
                        String str3 = new String(bArr2);
                        if (str != null && str3.contains(str)) {
                            m15896c(str3);
                            break;
                        }
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00fe A[PHI: r2
      0x00fe: PHI (r2v26 byte) = (r2v18 byte), (r2v30 byte) binds: [B:36:0x011e, B:30:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: e */
    private void m15900e(Location location) {
        byte bearing;
        if (location == null) {
            return;
        }
        int longitude = (int) ((location.getLongitude() - this.f17130b.getLongitude()) * 1000000.0d);
        int latitude = (int) ((location.getLatitude() - this.f17130b.getLatitude()) * 1000000.0d);
        int i10 = !location.hasBearing() ? 1 : 0;
        int i11 = !location.hasSpeed() ? 1 : 0;
        char c10 = longitude > 0 ? (char) 0 : (char) 1;
        int iAbs = Math.abs(longitude);
        char c11 = latitude > 0 ? (char) 0 : (char) 1;
        int iAbs2 = Math.abs(latitude);
        if (this.f17126L > 1) {
            this.f17131c = this.f17130b;
        }
        this.f17130b = location;
        if (this.f17131c != null && location.getTime() > this.f17131c.getTime() && this.f17130b.getTime() - this.f17131c.getTime() < 5000) {
            long time = this.f17130b.getTime() - this.f17131c.getTime();
            float[] fArr = new float[2];
            Location.distanceBetween(this.f17130b.getAltitude(), this.f17130b.getLongitude(), this.f17131c.getLatitude(), this.f17131c.getLongitude(), fArr);
            double speed = ((fArr[0] - (this.f17131c.getSpeed() * time)) * 2.0f) / (time * time);
            if (speed > this.f17120F) {
                this.f17120F = (float) speed;
            }
        }
        this.f17127M.add(Byte.valueOf((byte) (iAbs & 255)));
        this.f17127M.add(Byte.valueOf((byte) ((iAbs & 65280) >> 8)));
        this.f17127M.add(Byte.valueOf((byte) (iAbs2 & 255)));
        this.f17127M.add(Byte.valueOf((byte) ((iAbs2 & 65280) >> 8)));
        if (i10 > 0) {
            bearing = c11 > 0 ? (byte) 96 : CommandCode.COMMAND_SET_REAL_SYNCH;
            if (c10 > 0) {
                bearing = (byte) (bearing | (-128));
            }
        } else {
            bearing = (byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & BTConstants.NOTIFY_TYPE_OTHER);
            if (c11 > 0) {
                bearing = (byte) (bearing | CommandCode.COMMAND_SET_NOTIFY);
            }
            if (c10 > 0) {
                bearing = (byte) (bearing | (-128));
            }
        }
        this.f17127M.add(Byte.valueOf(bearing));
        if (i11 > 0) {
            this.f17127M.add((byte) -128);
        } else {
            this.f17127M.add(Byte.valueOf((byte) (((byte) (((int) ((((double) location.getSpeed()) * 3.6d) / 4.0d)) & 255)) & 127)));
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m15903f() {
        if (this.f17116B) {
            boolean z10 = this.f17117C;
            float f10 = this.f17119E;
            if (!z10) {
                if (f10 < this.f17146t) {
                    this.f17117C = true;
                    this.f17118D = this.f17142p;
                }
                return true;
            }
            if (f10 >= this.f17146t) {
                this.f17118D = 0;
                this.f17117C = false;
                return true;
            }
            int i10 = this.f17118D + this.f17142p;
            this.f17118D = i10;
            if (i10 <= this.f17147u || System.currentTimeMillis() - this.f17121G > this.f17148v * 1000) {
                return true;
            }
        } else {
            if (this.f17119E >= this.f17144r || this.f17120F >= this.f17145s) {
                this.f17116B = true;
                return true;
            }
            if (this.f17149w == 1 && System.currentTimeMillis() - this.f17121G > this.f17150x * 1000) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private void m15904g() {
        this.f17127M = null;
        this.f17133e = 0L;
        this.f17126L = 0;
        this.f17130b = null;
        this.f17131c = null;
        this.f17119E = LlmConfig.TEMPERATURE_MIN;
        this.f17120F = LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: h */
    private void m15905h() {
        if (this.f17133e == 0 || System.currentTimeMillis() - this.f17133e < this.f17142p * 1000) {
            return;
        }
        if (ServiceC3747f.getServiceContext().getSharedPreferences("loc_navi_mode", 4).getBoolean("is_navi_on", false)) {
            m15904g();
            return;
        }
        if (this.f17140n == 1 && !m15903f()) {
            m15904g();
            return;
        }
        if (C3738b.f17688e.equals("com.ubercab.driver")) {
            if (m15902e()) {
                m15904g();
                return;
            }
        } else if (!m15887a(C3738b.f17688e, ServiceC3747f.getServiceContext())) {
            m15904g();
            return;
        }
        List<Byte> list = this.f17127M;
        if (list != null) {
            try {
                int size = list.size();
                this.f17127M.set(0, Byte.valueOf((byte) (size & 255)));
                this.f17127M.set(1, Byte.valueOf((byte) ((65280 & size) >> 8)));
                this.f17127M.set(3, Byte.valueOf((byte) (this.f17126L & 255)));
                byte[] bArr = new byte[size];
                for (int i10 = 0; i10 < size; i10++) {
                    bArr[i10] = this.f17127M.get(i10).byteValue();
                }
                File file = new File(C3746h.m16495h(), "baidu/tempdata");
                if (!file.exists()) {
                    file.mkdirs();
                }
                if (file.exists()) {
                    File file2 = new File(file, "intime.dat");
                    if (file2.exists()) {
                        file2.delete();
                    }
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                        bufferedOutputStream.write(bArr);
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        new Thread() { // from class: com.baidu.location.b.i.2
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                C3656i.this.m15884a(new File(C3746h.m16495h() + "/baidu/tempdata", "intime.dat"), "https://itsdata.map.baidu.com/long-conn-gps/sdk.php");
                            }
                        }.start();
                    } catch (Exception unused) {
                    }
                }
                m15904g();
                this.f17121G = System.currentTimeMillis();
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m15906i() {
        this.f17127M.add((byte) 0);
        this.f17127M.add((byte) 0);
        this.f17127M.add(Byte.valueOf(f17113f.equals("0") ? CommandCode.COMMAND_TEST_GET_RAM : (byte) -66));
        this.f17127M.add((byte) 0);
        this.f17127M.add(Byte.valueOf(this.f17124J[0]));
        this.f17127M.add(Byte.valueOf(this.f17124J[1]));
        this.f17127M.add(Byte.valueOf(this.f17124J[2]));
        this.f17127M.add(Byte.valueOf(this.f17124J[3]));
        int length = this.f17125K.length;
        this.f17127M.add(Byte.valueOf((byte) ((length + 1) & 255)));
        for (int i10 = 0; i10 < length; i10++) {
            this.f17127M.add(Byte.valueOf(this.f17125K[i10]));
        }
    }

    /* JADX INFO: renamed from: j */
    private void m15907j() {
        if (System.currentTimeMillis() - this.f17152z > 86400000) {
            if (this.f17115A == null) {
                this.f17115A = new b();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(C3738b.m16430a().m16432a(false));
            stringBuffer.append(C3649b.m15771a().m15785c());
            stringBuffer.append("&cnloc=");
            stringBuffer.append(C3659l.m15931a().m15936b());
            this.f17115A.m15911a(stringBuffer.toString());
        }
        m15908k();
    }

    /* JADX INFO: renamed from: k */
    private void m15908k() {
    }

    /* JADX INFO: renamed from: b */
    public void m15910b() {
        if (this.f17128N) {
            this.f17128N = false;
            m15904g();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m15891b(int i10) {
        byte[] bArrM15888a = m15888a(i10);
        for (int i11 = 0; i11 < 4; i11++) {
            this.f17127M.add(Byte.valueOf(bArrM15888a[i11]));
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.i$b */
    public class b extends AbstractC3744f {

        /* JADX INFO: renamed from: a */
        String f17157a = null;

        public b() {
            this.f17767el = new HashMap();
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15756a(boolean z10) {
            String str;
            if (z10 && (str = this.f17765ej) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put("prod", C3738b.f17688e);
                    jSONObject.put("uptime", System.currentTimeMillis());
                    C3656i.this.m15901e(jSONObject.toString());
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.f17767el;
            if (map != null) {
                map.clear();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m15911a(String str) {
            this.f17157a = str;
            m16460b(C3742d.f17748t);
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15754a() {
            this.f17763eh = C3742d.f17748t;
            String strEncode = Jni.encode(this.f17157a);
            this.f17157a = null;
            this.f17767el.put("q", strEncode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m15892b(Location location) {
        m15895c(location);
        m15905h();
    }

    /* JADX INFO: renamed from: d */
    private void m15898d(Location location) {
        this.f17133e = System.currentTimeMillis();
        m15891b((int) (location.getTime() / 1000));
        m15891b((int) (location.getLongitude() * 1000000.0d));
        m15891b((int) (location.getLatitude() * 1000000.0d));
        int i10 = !location.hasBearing() ? 1 : 0;
        int i11 = !location.hasSpeed() ? 1 : 0;
        if (i10 > 0) {
            this.f17127M.add(Byte.valueOf(CommandCode.COMMAND_SET_REAL_SYNCH));
        } else {
            this.f17127M.add(Byte.valueOf((byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & CommandCode.COMMAND_SEND_NAVIGATION)));
        }
        if (i11 > 0) {
            this.f17127M.add((byte) -128);
        } else {
            this.f17127M.add(Byte.valueOf((byte) (((byte) (((int) ((((double) location.getSpeed()) * 3.6d) / 4.0d)) & 255)) & 127)));
        }
        this.f17130b = location;
    }

    /* JADX INFO: renamed from: d */
    private void m15897d() {
        String[] strArrSplit = "9.6.4.3".split("\\.");
        int length = strArrSplit.length;
        byte[] bArr = this.f17124J;
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        if (length >= 4) {
            length = 4;
        }
        for (int i10 = 0; i10 < length; i10++) {
            try {
                this.f17124J[i10] = (byte) (Integer.valueOf(strArrSplit[i10]).intValue() & 255);
            } catch (Exception unused) {
            }
        }
        this.f17125K = m15889a(C3738b.f17688e + SystemInfoUtil.COLON + C3738b.m16430a().f17698c);
    }

    /* JADX INFO: renamed from: c */
    private void m15894c(int i10) {
        if (i10 == 0) {
            return;
        }
        try {
            File file = new File(C3745g.f17792a + "/grtcf.dat");
            if (!file.exists()) {
                File file2 = new File(C3745g.f17792a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                randomAccessFile.writeInt(0);
                randomAccessFile.seek(8L);
                byte[] bytes = "1980_01_01:0".getBytes();
                randomAccessFile.writeInt(bytes.length);
                randomAccessFile.write(bytes);
                randomAccessFile.seek(200L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.seek(800L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(8L);
            byte[] bytes2 = (m15890b("%d_%02d_%02d") + SystemInfoUtil.COLON + i10).getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m15895c(Location location) {
        if (System.currentTimeMillis() - this.f17129a < this.f17122H || location == null) {
            return;
        }
        if (location.hasSpeed() && location.getSpeed() > this.f17119E) {
            this.f17119E = location.getSpeed();
        }
        try {
            if (this.f17127M == null) {
                this.f17127M = new ArrayList();
                m15906i();
                m15898d(location);
            } else {
                m15900e(location);
            }
        } catch (Exception unused) {
        }
        this.f17126L++;
    }

    /* JADX INFO: renamed from: c */
    private void m15893c() {
        if (this.f17128N) {
            return;
        }
        this.f17128N = true;
        m15899d(C3738b.f17688e);
        m15907j();
        m15897d();
    }

    /* JADX INFO: renamed from: a */
    public static C3656i m15882a() {
        if (f17114j == null) {
            f17114j = new C3656i();
        }
        return f17114j;
    }

    /* JADX INFO: renamed from: a */
    public void m15909a(final Location location) {
        if (!this.f17128N) {
            m15893c();
        }
        if (this.f17137k == 1 && this.f17139m.contains(C3712b.m16220a(C3718f.m16318a().m16357g()))) {
            if (this.f17140n != 1 || this.f17151y <= this.f17141o) {
                this.f17123I.post(new Runnable() { // from class: com.baidu.location.b.i.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C3656i.this.m15892b(location);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m15887a(String str, Context context) {
        return true;
    }

    /* JADX INFO: renamed from: a */
    private byte[] m15888a(int i10) {
        return new byte[]{(byte) (i10 & 255), (byte) ((65280 & i10) >> 8), (byte) ((16711680 & i10) >> 16), (byte) ((i10 & (-16777216)) >> 24)};
    }

    /* JADX INFO: renamed from: a */
    private byte[] m15889a(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes();
        byte bNextInt = (byte) new SecureRandom().nextInt(255);
        byte bNextInt2 = (byte) new SecureRandom().nextInt(255);
        byte[] bArr = new byte[bytes.length + 2];
        int length = bytes.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            bArr[i11] = (byte) (bytes[i10] ^ bNextInt);
            i10++;
            i11++;
        }
        bArr[i11] = bNextInt;
        bArr[i11 + 1] = bNextInt2;
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m15901e(String str) {
        try {
            File file = new File(C3745g.f17792a + "/grtcf.dat");
            if (!file.exists()) {
                File file2 = new File(C3745g.f17792a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                randomAccessFile.writeInt(0);
                randomAccessFile.seek(8L);
                byte[] bytes = "1980_01_01:0".getBytes();
                randomAccessFile.writeInt(bytes.length);
                randomAccessFile.write(bytes);
                randomAccessFile.seek(200L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.seek(800L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(2L);
            int i10 = randomAccessFile2.readInt();
            int i11 = 1;
            while (i11 <= i10) {
                randomAccessFile2.seek(i11 * 2048);
                int i12 = randomAccessFile2.readInt();
                byte[] bArr = new byte[i12];
                randomAccessFile2.read(bArr, 0, i12);
                if (new String(bArr).contains(C3738b.f17688e)) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= i10) {
                randomAccessFile2.seek(2L);
                randomAccessFile2.writeInt(i11);
            }
            randomAccessFile2.seek(i11 * 2048);
            byte[] bytes2 = str.getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b A[Catch: Exception -> 0x005e, TRY_LEAVE, TryCatch #2 {Exception -> 0x005e, blocks: (B:25:0x0056, B:27:0x005b), top: B:35:0x0056 }] */
    /* JADX INFO: renamed from: e */
    private boolean m15902e() throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        FileLock fileLockTryLock = null;
        fileChannel = null;
        RandomAccessFile randomAccessFile2 = null;
        boolean z10 = false;
        try {
            try {
                File file = new File(C3746h.m16491f() + File.separator + "gflk.dat");
                if (!file.exists()) {
                    file.createNewFile();
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    try {
                        fileLockTryLock = channel.tryLock();
                    } catch (Exception unused) {
                        z10 = true;
                    } catch (Throwable th2) {
                        th = th2;
                        fileChannel = channel;
                        if (fileChannel != null) {
                            try {
                                fileChannel.close();
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                            } catch (Exception unused2) {
                                throw th;
                            }
                        } else if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        throw th;
                    }
                    if (fileLockTryLock != null) {
                        fileLockTryLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    randomAccessFile.close();
                } catch (Exception unused3) {
                    randomAccessFile2 = randomAccessFile;
                    if (randomAccessFile2 != null) {
                        randomAccessFile2.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception unused4) {
            }
        } catch (Exception unused5) {
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = null;
        }
        return z10;
    }
}
