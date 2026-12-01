package com.baidu.p055ar;

import android.content.Context;
import android.util.Pair;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.ar.ik */
/* JADX INFO: loaded from: classes.dex */
public class C3214ik implements C3224it.a {

    /* JADX INFO: renamed from: of */
    private WeakReference<Context> f15239of;

    /* JADX INFO: renamed from: yO */
    private C3216im f15241yO;

    /* JADX INFO: renamed from: yP */
    private String f15242yP;

    /* JADX INFO: renamed from: yQ */
    private String f15243yQ;

    /* JADX INFO: renamed from: yR */
    private String[][] f15244yR;

    /* JADX INFO: renamed from: yS */
    private Map<String, String> f15245yS;

    /* JADX INFO: renamed from: yV */
    private C3224it f15248yV;

    /* JADX INFO: renamed from: yN */
    private Map<String, C3213ij> f15240yN = new HashMap();

    /* JADX INFO: renamed from: yT */
    private long f15246yT = 0;

    /* JADX INFO: renamed from: yU */
    private long f15247yU = 0;

    public C3214ik(Context context, C3216im c3216im, String[][] strArr, Map<String, String> map, C3224it c3224it) {
        this.f15239of = new WeakReference<>(context);
        this.f15241yO = c3216im;
        this.f15244yR = strArr;
        this.f15245yS = map == null ? new HashMap<>() : map;
        this.f15248yV = c3224it;
        c3224it.m14213a(this);
    }

    /* JADX INFO: renamed from: a */
    private Pair<Long, Long> m14162a(long j10, long j11) {
        long j12;
        long j13;
        long j14 = this.f15246yT;
        if (j14 <= 0 || j10 > j14) {
            j12 = j11 - j10;
            j13 = 0;
        } else {
            long j15 = this.f15247yU;
            if (j15 <= 0 || j11 < j15) {
                j12 = j14 - j10;
                j13 = j11 - j14;
            } else {
                j12 = (j14 - j10) + (j15 - j11);
                j13 = j15 - j14;
            }
        }
        if (j12 < 0) {
            j12 = 0;
        }
        return new Pair<>(Long.valueOf(j12), Long.valueOf(j13 >= 0 ? j13 : 0L));
    }

    /* JADX INFO: renamed from: b */
    private void m14163b(C3213ij... c3213ijArr) {
        synchronized (this.f15241yO) {
            try {
                this.f15241yO.m14185fX();
                for (C3213ij c3213ij : c3213ijArr) {
                    this.f15241yO.m14186k(c3213ij);
                }
                this.f15241yO.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: bH */
    private ArrayList<String> m14164bH(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        String[][] strArr = this.f15244yR;
        if (strArr != null && strArr.length > 0) {
            for (String[] strArr2 : strArr) {
                if (strArr2 != null && strArr2.length >= 2 && str.equals(strArr2[0])) {
                    for (int i10 = 1; i10 < strArr2.length; i10++) {
                        arrayList.add(strArr2[i10]);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: bI */
    private String m14165bI(String str) {
        String[][] strArr = this.f15244yR;
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        for (String[] strArr2 : strArr) {
            if (strArr2 != null && strArr2.length >= 2) {
                for (int i10 = 1; i10 < strArr2.length; i10++) {
                    if (str.equals(strArr2[i10])) {
                        return strArr2[0];
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private void m14166d(C3213ij c3213ij) {
        m14167f(c3213ij);
        if (c3213ij.m14155bE("event_label") || !this.f15245yS.containsKey(c3213ij.m14159fS())) {
            return;
        }
        c3213ij.m14150a("event_label", this.f15245yS.get(c3213ij.m14159fS()));
    }

    /* JADX INFO: renamed from: f */
    private void m14167f(C3213ij c3213ij) {
        c3213ij.m14150a("request_id", this.f15243yQ);
    }

    /* JADX INFO: renamed from: fV */
    private String m14168fV() {
        if (this.f15242yP == null) {
            Context context = this.f15239of.get();
            if (context == null) {
                return "";
            }
            UUID uuidM14471hg = new C3269kk(context).m14471hg();
            this.f15242yP = uuidM14471hg != null ? uuidM14471hg.toString() : "";
        }
        return this.f15242yP;
    }

    /* JADX INFO: renamed from: l */
    private void m14169l(long j10) {
        this.f15246yT = j10;
    }

    /* JADX INFO: renamed from: m */
    private void m14170m(long j10) {
        long j11 = this.f15246yT;
        if (j10 < j11) {
            j10 = j11;
        }
        this.f15247yU = j10;
    }

    @Override // com.baidu.p055ar.C3224it.a
    /* JADX INFO: renamed from: M */
    public void mo14171M(int i10) {
        if (i10 > 0) {
            synchronized (this.f15241yO) {
                this.f15241yO.notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m14172c(C3213ij c3213ij) {
        m14166d(c3213ij);
        m14163b(c3213ij);
    }

    /* JADX INFO: renamed from: e */
    public void m14173e(C3213ij c3213ij) {
        m14166d(c3213ij);
        synchronized (this.f15241yO) {
            try {
                this.f15241yO.m14185fX();
                String strM14159fS = c3213ij.m14159fS();
                long jLongValue = ((Number) c3213ij.m14153bC("_db_period")).longValue();
                ArrayList arrayList = new ArrayList();
                int size = this.f15241yO.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C3213ij c3213ij2 = this.f15241yO.get(i10);
                    if (strM14159fS.equals(c3213ij2.m14159fS()) && jLongValue == c3213ij2.m14154bD("_db_period") && c3213ij.getTimestamp() - c3213ij2.getTimestamp() < jLongValue) {
                        arrayList.add(Integer.valueOf(i10));
                    }
                }
                if (!arrayList.isEmpty()) {
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        int iIntValue = ((Integer) arrayList.get(size2)).intValue();
                        C3213ij c3213ij3 = this.f15241yO.get(iIntValue);
                        this.f15241yO.remove(iIntValue);
                        C3213ij.m14142a(c3213ij3);
                    }
                }
                this.f15241yO.m14186k(c3213ij);
                this.f15241yO.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: fW */
    public void m14174fW() {
        this.f15248yV.m14216gb();
    }

    /* JADX INFO: renamed from: g */
    public void m14175g(C3213ij c3213ij) {
        String strM14159fS = c3213ij.m14159fS();
        C3213ij c3213ij2 = this.f15240yN.get(strM14159fS);
        boolean zEquals = "1".equals(c3213ij.m14153bC("__stt"));
        if (c3213ij2 == null) {
            if (zEquals) {
                this.f15240yN.put(strM14159fS, c3213ij);
                C3213ij c3213ijClone = c3213ij.clone();
                c3213ijClone.m14151bA(strM14159fS);
                c3213ijClone.m14156bF("__stt");
                c3213ijClone.m14156bF("__falseev");
                m14172c(c3213ijClone);
                return;
            }
            return;
        }
        if (zEquals) {
            return;
        }
        String strM14152bB = c3213ij.m14152bB("__falseev");
        if (strM14152bB != null && !strM14152bB.isEmpty()) {
            C3213ij c3213ijClone2 = c3213ij.clone();
            c3213ijClone2.m14151bA(strM14152bB);
            c3213ijClone2.m14156bF("__stt");
            c3213ijClone2.m14156bF("__falseev");
            m14172c(c3213ijClone2);
        }
        this.f15240yN.remove(strM14159fS);
        C3213ij.m14142a(c3213ij2);
    }

    /* JADX INFO: renamed from: h */
    public void m14176h(C3213ij c3213ij) {
        String strM14159fS = c3213ij.m14159fS();
        ArrayList<String> arrayListM14164bH = m14164bH(strM14159fS);
        if (arrayListM14164bH.isEmpty()) {
            return;
        }
        m14172c(c3213ij.clone());
        for (String str : arrayListM14164bH) {
            this.f15240yN.put(strM14159fS + SystemInfoUtil.COLON + str, c3213ij);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m14178i(C3213ij c3213ij) {
        String strM14159fS = c3213ij.m14159fS();
        String strM14165bI = m14165bI(strM14159fS);
        if (strM14165bI == null || strM14165bI.isEmpty()) {
            return;
        }
        String str = strM14165bI + SystemInfoUtil.COLON + strM14159fS;
        C3213ij c3213ij2 = this.f15240yN.get(str);
        if (c3213ij2 != null) {
            Pair<Long, Long> pairM14162a = m14162a(c3213ij2.getTimestamp(), c3213ij.getTimestamp());
            c3213ij.m14150a("st", String.valueOf(c3213ij2.getTimestamp()));
            c3213ij.m14150a("duration", String.valueOf(((Long) pairM14162a.first).longValue()));
            c3213ij.m14150a("_pausedt", String.valueOf(((Long) pairM14162a.second).longValue()));
            m14172c(c3213ij);
            this.f15240yN.remove(str);
            C3213ij.m14142a(c3213ij2);
        }
    }

    public void init() {
        if (this.f15239of.get() == null) {
            return;
        }
        this.f15243yQ = C3274kp.m14505co(m14168fV() + String.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: j */
    public void m14179j(C3213ij c3213ij) {
        boolean zM14218n;
        m14167f(c3213ij);
        synchronized (this.f15248yV) {
            zM14218n = this.f15248yV.m14218n(c3213ij);
        }
        if (zM14218n) {
            return;
        }
        C3213ij.m14142a(c3213ij);
    }

    /* JADX INFO: renamed from: n */
    public void m14180n(long j10) {
        m14169l(j10);
        synchronized (this.f15241yO) {
            this.f15241yO.flush();
        }
        m14174fW();
    }

    public void onResume(long j10) {
        m14170m(j10);
    }

    /* JADX INFO: renamed from: h */
    public void m14177h(List<String> list) {
        this.f15248yV.m14217j(list);
    }
}
