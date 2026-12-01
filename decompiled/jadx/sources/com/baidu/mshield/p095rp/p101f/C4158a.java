package com.baidu.mshield.p095rp.p101f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.artillery.ctc.uitls.TimeConstants;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p095rp.p096b.C4153a;
import com.baidu.mshield.p095rp.p097c.C4154a;
import com.baidu.mshield.p095rp.p098d.C4155a;
import com.baidu.mshield.p095rp.p098d.C4156b;
import com.baidu.mshield.p095rp.p099e.p100a.C4157a;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4163b;
import com.baidu.mshield.utility.C4166e;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.rp.f.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4158a {

    /* JADX INFO: renamed from: a */
    public static long f20713a;

    /* JADX INFO: renamed from: b */
    public a f20714b = new a(C4166e.m18230a());

    /* JADX INFO: renamed from: c */
    public C4159a f20715c;

    /* JADX INFO: renamed from: d */
    public Context f20716d;

    /* JADX INFO: renamed from: e */
    public C4157a f20717e;

    /* JADX INFO: renamed from: com.baidu.mshield.rp.f.a$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        C4158a.this.m18088f();
                        break;
                    case 1:
                        C4154a.m18050a(C4158a.this.f20716d).m18054a((C4155a) message.obj);
                        C4134a.m17967b("sj-trigger report f ACTION_REPORT_RECORD");
                        Message message2 = new Message();
                        message2.what = 10;
                        sendMessage(message2);
                        break;
                    case 2:
                        C4134a.m17967b("sj-trigger reportACTION_REPORT_DATA");
                        C4158a.this.m18077a();
                        C4158a.this.m18088f();
                        C4158a.this.m18082b(0, C4162a.m18190d(C4158a.this.f20716d));
                        break;
                    case 3:
                        C4153a c4153a = (C4153a) message.obj;
                        if (c4153a != null) {
                            C4158a.this.m18083b(c4153a);
                            break;
                        }
                        break;
                    case 4:
                        String strValueOf = String.valueOf(message.obj);
                        if (!TextUtils.isEmpty(strValueOf)) {
                            C4154a.m18050a(C4158a.this.f20716d).m18055a(C4146e.m18016a(strValueOf));
                        }
                        break;
                    case 5:
                        C4158a.this.m18077a();
                        C4158a.this.m18086d();
                        Message message3 = new Message();
                        message3.what = 10;
                        sendMessage(message3);
                        break;
                    case 6:
                        C4158a c4158a = C4158a.this;
                        c4158a.m18082b(1, C4162a.m18190d(c4158a.f20716d));
                        break;
                    case 7:
                        C4158a.this.m18088f();
                        C4158a c4158a2 = C4158a.this;
                        c4158a2.m18082b(1, C4162a.m18190d(c4158a2.f20716d));
                        break;
                    case 8:
                        C4158a c4158a3 = C4158a.this;
                        c4158a3.m18082b(3, C4162a.m18190d(c4158a3.f20716d));
                        break;
                    case 9:
                        C4158a.this.m18082b(0, 2);
                        break;
                    case 10:
                        int iM18190d = C4162a.m18190d(C4158a.this.f20716d);
                        if (2 == iM18190d) {
                            C4134a.m17967b("sj-trigger report wifi ");
                            if (C4154a.m18050a(C4158a.this.f20716d).m18057b() < C4159a.m18089a(C4158a.this.f20716d).m18131g()) {
                                List<C4155a> listM18056a = C4154a.m18050a(C4158a.this.f20716d).m18056a(true, iM18190d);
                                C4134a.m17967b("sj-trigger report Dela " + listM18056a.size());
                                if (listM18056a.size() > 0) {
                                    C4134a.m17967b("sj-trigger reportde condi");
                                    C4158a.this.m18082b(0, iM18190d);
                                }
                            } else {
                                C4134a.m17967b("sj-trigger reportrc condi");
                                C4158a.this.m18082b(0, iM18190d);
                            }
                        } else if (1 == iM18190d) {
                            C4134a.m17967b("sj-trigger reportde re");
                            C4158a.this.m18082b(4, iM18190d);
                        }
                        break;
                    case 11:
                        String strValueOf2 = String.valueOf(message.obj);
                        if (!C4158a.this.f20717e.m18066a(new JSONArray().put(C4162a.m18179a(C4158a.this.f20716d, new JSONObject(strValueOf2))).toString(), C4158a.this.m18075a(new JSONObject(strValueOf2)), "3")) {
                            C4162a.m18188b(C4158a.this.f20716d, strValueOf2);
                        }
                        break;
                }
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
            }
        }
    }

    public C4158a(Context context) {
        this.f20716d = context.getApplicationContext();
        this.f20715c = C4159a.m18089a(context);
        this.f20717e = new C4157a(this.f20716d);
    }

    /* JADX INFO: renamed from: a */
    public final void m18080a(List<C4155a> list, int i10, long j10) {
        try {
            int iM18097H = this.f20715c.m18097H();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i11 = 0;
            for (C4155a c4155a : list) {
                try {
                    String string = C4162a.m18179a(this.f20716d, new JSONObject(c4155a.f20702d)).toString();
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        int length = string.length() + i11;
                        if (length >= 1048576 * iM18097H) {
                            C4134a.m17967b("rp once over limit : maxOnece : " + iM18097H + " : " + length);
                            break;
                        }
                        arrayList.add(Integer.valueOf(c4155a.f20699a));
                        arrayList2.add(new C4156b(jSONObject, c4155a.f20708j, c4155a.f20699a));
                        i11 = length;
                    } catch (Throwable th2) {
                        C4162a.m18186a(th2);
                    }
                } catch (Throwable th3) {
                    C4162a.m18186a(th3);
                }
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList3 = new ArrayList();
            for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                C4156b c4156b = (C4156b) arrayList2.get(i12);
                if (c4156b != null) {
                    String strM18064c = c4156b.m18064c();
                    if (TextUtils.isEmpty(strM18064c)) {
                        jSONArray.put(c4156b.m18063b());
                        arrayList3.add(Integer.valueOf(c4156b.m18062a()));
                    } else {
                        if (map.containsKey(strM18064c)) {
                            JSONArray jSONArray2 = (JSONArray) map.get(strM18064c);
                            if (jSONArray2 == null) {
                                jSONArray2 = new JSONArray();
                            }
                            jSONArray2.put(c4156b.m18063b());
                            map.put(strM18064c, jSONArray2);
                        } else {
                            JSONArray jSONArray3 = new JSONArray();
                            jSONArray3.put(c4156b.m18063b());
                            map.put(strM18064c, jSONArray3);
                        }
                        ArrayList arrayList4 = (ArrayList) map2.get(strM18064c);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(Integer.valueOf(c4156b.m18062a()));
                        map2.put(strM18064c, arrayList4);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                if (this.f20717e.m18066a(jSONArray.toString(), null, "1")) {
                    C4154a.m18050a(this.f20716d).m18053a(arrayList3);
                } else {
                    f20713a = System.currentTimeMillis();
                    C4134a.m17967b("427 report fail,sFailTime = " + f20713a);
                }
            }
            if (map.size() > 0) {
                for (String str : map.keySet()) {
                    JSONArray jSONArray4 = (JSONArray) map.get(str);
                    if (jSONArray4 != null && jSONArray4.length() > 0) {
                        if (this.f20717e.m18066a(jSONArray4.toString(), str, SpeechSynthesizer.REQUEST_HTTP_DNS_ON)) {
                            C4154a.m18050a(this.f20716d).m18053a((List<Integer>) map2.get(str));
                        } else {
                            f20713a = System.currentTimeMillis();
                            C4134a.m17967b("441 report fail,sFailTime = " + f20713a);
                        }
                    }
                }
            }
            C4154a.m18050a(this.f20716d).m18051a();
            if (2 != i10) {
                this.f20715c.m18123d(((long) i11) + j10);
            }
        } catch (Throwable th4) {
            C4162a.m18186a(th4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18082b(int i10, int i11) {
        List<C4155a> listM18058b;
        try {
            if (i11 == 0) {
                C4134a.m17967b("sj-trigger EVENT_NETWORK_NONE ");
                return;
            }
            if (i10 == 1) {
                listM18058b = C4154a.m18050a(this.f20716d).m18060c();
                if (1 == i11) {
                    C4134a.m17967b("sj-trigger report 3g " + listM18058b.size());
                }
            } else if (i10 == 3) {
                listM18058b = C4154a.m18050a(this.f20716d).m18056a(false, i11);
            } else {
                Context context = this.f20716d;
                if (i10 == 4) {
                    List<C4155a> listM18056a = C4154a.m18050a(context).m18056a(true, i11);
                    C4134a.m17967b("sj-trigger report 3g to report " + listM18056a.size());
                    listM18058b = listM18056a;
                } else {
                    listM18058b = C4154a.m18050a(context).m18058b(i11);
                }
            }
            if (listM18058b != null && listM18058b.size() > 0) {
                long jM18120d = this.f20715c.m18120d();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jM18115c = this.f20715c.m18115c();
                int iM18093D = this.f20715c.m18093D();
                if (jM18115c == 0) {
                    this.f20715c.m18118c(jCurrentTimeMillis);
                    jM18115c = jCurrentTimeMillis;
                }
                C4134a.m17967b("begintime : " + jCurrentTimeMillis);
                C4134a.m17967b("last rp len : " + jM18120d);
                if (jCurrentTimeMillis - jM18115c < 86400000) {
                    if (i10 == 3) {
                        int iM18094E = this.f20715c.m18094E();
                        if (iM18094E >= 5) {
                            return;
                        } else {
                            this.f20715c.m18132g(iM18094E + 1);
                        }
                    }
                    if (jM18120d > iM18093D * 1048576) {
                        C4134a.m17967b("rp over limit : maxday :  : " + jM18120d);
                        return;
                    }
                } else {
                    this.f20715c.m18123d(0L);
                    this.f20715c.m18118c(jCurrentTimeMillis);
                    if (i10 == 3) {
                        this.f20715c.m18132g(0);
                    }
                }
                m18080a(listM18058b, i11, jM18120d);
                List<C4155a> listM18076a = m18076a(i10, i11);
                while (listM18076a != null && listM18076a.size() != 0) {
                    m18080a(listM18076a, i11, jM18120d);
                    if (!m18084b()) {
                        C4134a.m17967b("324 checkReportFail");
                        return;
                    }
                    listM18076a = m18076a(i10, i11);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m18085c() {
        this.f20717e.m18065a();
        this.f20715c.m18105a(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: d */
    public final void m18086d() {
        try {
            C4159a c4159aM18089a = C4159a.m18089a(this.f20716d);
            int iM18099J = c4159aM18089a.m18099J();
            C4134a.m17967b(" 2" + Integer.toString(iM18099J));
            long jCurrentTimeMillis = System.currentTimeMillis() - c4159aM18089a.m18096G();
            long j10 = iM18099J * TimeConstants.HOUR;
            Context context = this.f20716d;
            if (jCurrentTimeMillis < j10) {
                C4162a.m18180a(context, j10 - jCurrentTimeMillis);
                return;
            }
            C4163b.m18196a(context).m18204d();
            C4162a.m18180a(this.f20716d, j10);
            c4159aM18089a.m18113b(System.currentTimeMillis());
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m18087e() {
        Message message = new Message();
        message.what = 7;
        m18078a(message);
    }

    /* JADX INFO: renamed from: f */
    public final void m18088f() {
        try {
            List<C4153a> listM18158p = this.f20715c.m18158p();
            if (listM18158p == null) {
                return;
            }
            Iterator<C4153a> it = listM18158p.iterator();
            while (it.hasNext()) {
                m18079a(it.next());
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m18084b() {
        C4134a.m17967b("checkReportFail,sFailTime=" + f20713a);
        if (f20713a > 0) {
            if (System.currentTimeMillis() - f20713a < 300000) {
                C4134a.m17967b("checkReportFail:false");
                return false;
            }
            f20713a = 0L;
        }
        C4134a.m17967b("checkReportFail:true");
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m18083b(C4153a c4153a) {
        try {
            String strM18111b = this.f20715c.m18111b(c4153a.f20694e);
            C4155a c4155a = new C4155a();
            c4155a.f20700b = c4153a.f20694e;
            c4155a.f20705g = 0;
            c4155a.f20701c = 1;
            c4155a.f20703e = System.currentTimeMillis();
            c4155a.f20704f = 1;
            c4155a.f20702d = C4162a.m18177a(this.f20716d, c4153a, strM18111b, false).toString();
            C4154a.m18050a(this.f20716d).m18054a(c4155a);
            this.f20715c.m18108a(c4153a.f20694e, true);
            String strM18016a = C4146e.m18016a(C4162a.m18187b(this.f20716d).toString());
            if (C4154a.m18050a(this.f20716d).m18059b(strM18016a)) {
                c4155a.f20700b = "1067001";
                Context context = this.f20716d;
                c4155a.f20702d = C4162a.m18178a(context, c4153a.f20690a, c4153a.f20692c, "1067001", C4162a.m18187b(context).toString()).toString();
                C4154a.m18050a(this.f20716d).m18054a(c4155a);
                C4154a.m18050a(this.f20716d).m18055a(strM18016a);
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18081a(boolean z10) {
        Message message = new Message();
        message.what = 5;
        m18078a(message);
    }

    /* JADX INFO: renamed from: a */
    public void m18078a(Message message) {
        this.f20714b.sendMessage(message);
    }

    /* JADX INFO: renamed from: a */
    public final String m18075a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("Common_section");
            if (jSONObject2 != null && jSONObject2.has("12")) {
                return jSONObject2.optString("12", "");
            }
            return null;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18077a() {
        if (System.currentTimeMillis() - this.f20715c.m18091B() < 86400000) {
            return;
        }
        m18085c();
    }

    /* JADX INFO: renamed from: a */
    public final List<C4155a> m18076a(int i10, int i11) {
        if (i10 == 0 && i11 == 2) {
            return C4154a.m18050a(this.f20716d).m18058b(i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m18079a(C4153a c4153a) {
        try {
            String strM18172a = C4162a.m18172a();
            if ("4.2.6".equals(this.f20715c.m18092C())) {
                C4134a.m17967b("same version=4.2.6");
                if (this.f20715c.m18121d(c4153a.f20693d).equals(strM18172a)) {
                    C4134a.m17967b("same version has reported!");
                    return;
                }
                C4134a.m17967b("same version new report");
            } else {
                C4134a.m17967b("new version set=4.2.6");
                this.f20715c.m18154n("4.2.6");
            }
            String strM18111b = this.f20715c.m18111b(c4153a.f20693d);
            C4155a c4155a = new C4155a();
            c4155a.f20700b = c4153a.f20693d;
            c4155a.f20705g = 0;
            c4155a.f20701c = 2;
            c4155a.f20703e = System.currentTimeMillis();
            c4155a.f20704f = 1;
            c4155a.f20707i = 5;
            c4155a.f20702d = C4162a.m18177a(this.f20716d, c4153a, strM18111b, true).toString();
            C4154a.m18050a(this.f20716d).m18054a(c4155a);
            String strM18016a = C4146e.m18016a(C4162a.m18187b(this.f20716d).toString());
            if (C4154a.m18050a(this.f20716d).m18059b(strM18016a)) {
                c4155a.f20700b = "1067001";
                c4155a.f20707i = 0;
                Context context = this.f20716d;
                c4155a.f20702d = C4162a.m18178a(context, c4153a.f20690a, c4153a.f20692c, "1067001", C4162a.m18187b(context).toString()).toString();
                C4154a.m18050a(this.f20716d).m18054a(c4155a);
                C4154a.m18050a(this.f20716d).m18055a(strM18016a);
            }
            this.f20715c.m18119c(c4153a.f20693d, strM18172a);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }
}
