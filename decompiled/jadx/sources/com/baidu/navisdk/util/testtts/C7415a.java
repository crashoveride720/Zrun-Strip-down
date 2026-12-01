package com.baidu.navisdk.util.testtts;

import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.testtts.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7415a {

    /* JADX INFO: renamed from: j */
    public static final String f35574j = "a";

    /* JADX INFO: renamed from: k */
    private static C7415a f35575k;

    /* JADX INFO: renamed from: l */
    private static Object f35576l = new Object();

    /* JADX INFO: renamed from: m */
    public static final String[] f35577m = {"tts_const.txt", "tts_var.txt", "tts_var_poi.txt", "tts_var_road.txt", "tts_var_dist.txt"};

    /* JADX INFO: renamed from: a */
    private boolean f35578a = false;

    /* JADX INFO: renamed from: b */
    private boolean f35579b = false;

    /* JADX INFO: renamed from: c */
    private List<String> f35580c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private List<String> f35581d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private List<String> f35582e = new ArrayList();

    /* JADX INFO: renamed from: f */
    private List<String> f35583f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private List<String> f35584g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private List<String> f35585h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private Handler f35586i = new a("TTSTC");

    /* JADX INFO: renamed from: com.baidu.navisdk.util.testtts.a$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10;
            C7415a.m39105a("what=" + message.what + ", arg1=" + message.arg1 + ", stop=" + C7415a.this.f35579b);
            if (C7415a.this.f35579b) {
                return;
            }
            if (1 != TTSPlayerControl.getTTSState()) {
                Message messageObtainMessage = C7415a.this.f35586i.obtainMessage(message.what);
                messageObtainMessage.what = message.what;
                messageObtainMessage.arg1 = message.arg1;
                C7415a.this.f35586i.sendMessageDelayed(messageObtainMessage, 1000L);
                return;
            }
            int i11 = message.what;
            if (100 == i11) {
                int i12 = message.arg1;
                if (i12 < 0 || i12 >= C7415a.this.f35585h.size()) {
                    return;
                }
                TTSPlayerControl.playTTS((String) C7415a.this.f35585h.get(message.arg1), 1);
                C7415a.m39105a("play=" + ((String) C7415a.this.f35585h.get(message.arg1)));
                if (message.arg1 + 1 < C7415a.this.f35585h.size()) {
                    Message messageObtainMessage2 = C7415a.this.f35586i.obtainMessage(100);
                    messageObtainMessage2.what = 100;
                    messageObtainMessage2.arg1 = message.arg1 + 1;
                    C7415a.this.f35586i.sendMessageDelayed(messageObtainMessage2, 1000L);
                    return;
                }
                return;
            }
            if (i11 != 0 || (i10 = message.arg1) < 0 || i10 >= C7415a.this.f35580c.size()) {
                return;
            }
            TTSPlayerControl.playTTS((String) C7415a.this.f35580c.get(message.arg1), 1);
            int i13 = message.arg1 + 1;
            int size = C7415a.this.f35580c.size();
            C7415a c7415a = C7415a.this;
            if (i13 < size) {
                Message messageObtainMessage3 = c7415a.f35586i.obtainMessage(0);
                messageObtainMessage3.what = 0;
                messageObtainMessage3.arg1 = message.arg1 + 1;
                C7415a.this.f35586i.sendMessageDelayed(messageObtainMessage3, 1000L);
                return;
            }
            Message messageObtainMessage4 = c7415a.f35586i.obtainMessage(1);
            messageObtainMessage4.what = 1;
            messageObtainMessage4.arg1 = 0;
            C7415a.this.f35586i.sendMessageDelayed(messageObtainMessage4, 1000L);
        }
    }

    private C7415a() {
    }

    /* JADX INFO: renamed from: a */
    private void m39104a(int i10, String str) {
        if (i10 < 0 || i10 > 4 || str == null || str.length() == 0) {
            return;
        }
        if (i10 == 0) {
            this.f35580c.add(str);
            return;
        }
        if (i10 == 1) {
            this.f35581d.add(str);
            return;
        }
        if (i10 == 2) {
            this.f35582e.add(str);
        } else if (i10 == 3) {
            this.f35583f.add(str);
        } else {
            if (i10 != 4) {
                return;
            }
            this.f35584g.add(str);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m39109c() {
        this.f35585h.clear();
        this.f35585h.addAll(this.f35580c);
        for (int i10 = 0; i10 < this.f35581d.size(); i10++) {
            for (int i11 = 0; i11 < this.f35582e.size(); i11++) {
                for (int i12 = 0; i12 < this.f35583f.size(); i12++) {
                    for (int i13 = 0; i13 < this.f35584g.size(); i13++) {
                        String strReplaceAll = this.f35581d.get(i10).replaceAll("poi", this.f35582e.get(i11)).replaceAll("road", this.f35583f.get(i12)).replaceAll("dist", this.f35584g.get(i13));
                        if (!this.f35585h.contains(strReplaceAll)) {
                            m39105a("generatePlayTexts() newS=" + strReplaceAll);
                            this.f35585h.add(strReplaceAll);
                        }
                    }
                }
            }
        }
        this.f35585h.add("tts测试模式已经完成");
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static C7415a m39110d() {
        if (f35575k == null) {
            synchronized (f35576l) {
                try {
                    if (f35575k == null) {
                        f35575k = new C7415a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35575k;
    }

    /* JADX INFO: renamed from: e */
    private static void m39112e() {
        File file = new File(C7285q0.m38240j().m38247c() + "/log/tts");
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: f */
    private boolean m39113f() {
        int i10 = 0;
        while (true) {
            String[] strArr = f35577m;
            if (i10 >= strArr.length) {
                return true;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(C7285q0.m38240j().m38247c() + "/log/tts" + File.separator + strArr[i10]);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    m39105a("loadTXT=" + line);
                    m39104a(i10, line);
                }
                fileInputStream.close();
                bufferedReader.close();
                m39105a("success to load txt file. txt=" + f35577m[i10]);
                i10++;
            } catch (Exception unused) {
                m39105a("failed to load txt file. txt=" + f35577m[i10]);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m39114g() {
        Message messageObtainMessage = this.f35586i.obtainMessage(100);
        messageObtainMessage.what = 100;
        messageObtainMessage.arg1 = 0;
        this.f35586i.sendMessageDelayed(messageObtainMessage, 1000L);
    }

    /* JADX INFO: renamed from: b */
    public boolean m39116b() {
        if (!this.f35578a) {
            return false;
        }
        this.f35579b = false;
        m39114g();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m39115a() {
        if (this.f35578a) {
            return;
        }
        m39112e();
        boolean zM39113f = m39113f();
        this.f35578a = zM39113f;
        this.f35578a = zM39113f & m39109c();
    }

    /* JADX INFO: renamed from: a */
    public static void m39105a(String str) {
        LogUtil.m37974e(f35574j, str);
    }
}
