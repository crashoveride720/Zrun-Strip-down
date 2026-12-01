package com.baidu.location.p070b;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.util.Base64;
import com.baidu.location.BDLocation;
import com.baidu.location.p075e.C3746h;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.baidu.location.b.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3652e {

    /* JADX INFO: renamed from: a */
    private SharedPreferences f17061a = null;

    /* JADX INFO: renamed from: b */
    private boolean f17062b = false;

    /* JADX INFO: renamed from: c */
    private Deque<String> f17063c = new LinkedList();

    /* JADX INFO: renamed from: d */
    private Deque<String> f17064d = new LinkedList();

    /* JADX INFO: renamed from: e */
    private Deque<String> f17065e = new LinkedList();

    /* JADX INFO: renamed from: f */
    private int f17066f = 5;

    /* JADX INFO: renamed from: g */
    private int f17067g = 5;

    /* JADX INFO: renamed from: h */
    private int f17068h = 1;

    /* JADX INFO: renamed from: i */
    private int f17069i = 1;

    /* JADX INFO: renamed from: com.baidu.location.b.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C3652e f17070a = new C3652e();
    }

    /* JADX INFO: renamed from: b */
    private String m15829b(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(SystemInfoUtil.COMMA);
                int i10 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 3) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(SystemInfoUtil.COMMA);
                    if (i10 == 0) {
                        sb2.append(strPeekFirst);
                    } else {
                        if (strArrSplit2.length == 3) {
                            try {
                                sb2.append((int) ((Double.parseDouble(strArrSplit[0]) - Double.parseDouble(strArrSplit2[0])) * Math.pow(10.0d, 6.0d)));
                                sb2.append(SystemInfoUtil.COMMA);
                                sb2.append((int) ((Double.parseDouble(strArrSplit[1]) - Double.parseDouble(strArrSplit2[1])) * Math.pow(10.0d, 6.0d)));
                                sb2.append(SystemInfoUtil.COMMA);
                                sb2.append(Long.parseLong(strArrSplit[2]) - Long.parseLong(strArrSplit2[2]));
                            } catch (Exception unused) {
                            }
                        }
                        i10++;
                    }
                    if (i10 != deque.size() - 1) {
                        sb2.append("|");
                    }
                    i10++;
                }
            } catch (Exception unused2) {
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x010e A[Catch: Exception -> 0x0118, TRY_LEAVE, TryCatch #1 {Exception -> 0x0118, blocks: (B:9:0x0019, B:10:0x0023, B:12:0x0029, B:15:0x0035, B:17:0x003c, B:29:0x0105, B:31:0x010e, B:19:0x0044), top: B:42:0x0019 }] */
    /* JADX INFO: renamed from: c */
    private String m15831c(Deque<String> deque) {
        int i10;
        int i11;
        int i12;
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(SystemInfoUtil.COMMA);
                char c10 = 0;
                int i13 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 7) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(SystemInfoUtil.COMMA);
                    if (i13 == 0) {
                        sb2.append(strPeekFirst);
                    } else if (strArrSplit2.length != 7) {
                        i13++;
                    } else {
                        try {
                            sb2.append(Integer.parseInt(strArrSplit[c10]) - Integer.parseInt(strArrSplit2[c10]));
                            sb2.append(SystemInfoUtil.COMMA);
                            sb2.append(Integer.parseInt(strArrSplit[1]) - Integer.parseInt(strArrSplit2[1]));
                            sb2.append(SystemInfoUtil.COMMA);
                            sb2.append(new BigDecimal(strArrSplit[2]).subtract(new BigDecimal(strArrSplit2[2])));
                            sb2.append(SystemInfoUtil.COMMA);
                            sb2.append(Long.parseLong(strArrSplit[3]) - Long.parseLong(strArrSplit2[3]));
                            sb2.append(SystemInfoUtil.COMMA);
                            sb2.append(new BigDecimal(strArrSplit[4]).subtract(new BigDecimal(strArrSplit2[4])));
                            sb2.append(SystemInfoUtil.COMMA);
                            double dDoubleValue = new BigDecimal(strArrSplit[5]).subtract(new BigDecimal(strArrSplit2[5])).doubleValue();
                            double dDoubleValue2 = new BigDecimal(strArrSplit[6]).subtract(new BigDecimal(strArrSplit2[6])).doubleValue();
                            i11 = 1;
                            try {
                                i10 = i13;
                                try {
                                    sb2.append((int) (dDoubleValue * Math.pow(10.0d, 6.0d)));
                                    sb2.append(SystemInfoUtil.COMMA);
                                    sb2.append((int) (dDoubleValue2 * Math.pow(10.0d, 6.0d)));
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                i10 = i13;
                            }
                        } catch (Exception unused3) {
                            i10 = i13;
                            i11 = 1;
                        }
                        i12 = i10;
                        if (i12 != deque.size() - i11) {
                            sb2.append("|");
                        }
                        i13 = i12 + 1;
                        c10 = 0;
                    }
                    i10 = i13;
                    i11 = 1;
                    i12 = i10;
                    if (i12 != deque.size() - i11) {
                        sb2.append("|");
                    }
                    i13 = i12 + 1;
                    c10 = 0;
                }
            } catch (Exception unused4) {
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m15833a(BDLocation bDLocation, String str, Location location) {
        Deque<String> deque;
        String str2;
        if (bDLocation != null) {
            if ("gcj02".equals(str)) {
                String networkLocationType = bDLocation.getNetworkLocationType();
                int locType = bDLocation.getLocType();
                if (locType == 61 || locType == 161) {
                    if (networkLocationType == null) {
                        networkLocationType = "null";
                    }
                    try {
                        if (!networkLocationType.contains("wf") || this.f17068h != 1) {
                            if (networkLocationType.contains("cl") && this.f17068h == 1) {
                                this.f17063c.offerFirst(bDLocation.getLongitude() + SystemInfoUtil.COMMA + bDLocation.getLatitude() + SystemInfoUtil.COMMA + C3746h.m16483c(bDLocation.getTime()));
                                deque = this.f17063c;
                                str2 = "cl";
                            } else if (locType == 61 && this.f17069i == 1 && location != null) {
                                int radius = (int) bDLocation.getRadius();
                                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                                DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
                                DecimalFormat decimalFormat3 = new DecimalFormat("0.000000");
                                this.f17065e.offerFirst(bDLocation.getSatelliteNumber() + SystemInfoUtil.COMMA + radius + SystemInfoUtil.COMMA + decimalFormat.format(bDLocation.getAltitude()) + SystemInfoUtil.COMMA + C3746h.m16483c(bDLocation.getTime()) + SystemInfoUtil.COMMA + decimalFormat2.format(bDLocation.getSpeed()) + SystemInfoUtil.COMMA + decimalFormat3.format(location.getLongitude()) + SystemInfoUtil.COMMA + decimalFormat3.format(location.getLatitude()));
                                m15827a(this.f17065e);
                            }
                        }
                        this.f17064d.offerFirst(bDLocation.getLongitude() + SystemInfoUtil.COMMA + bDLocation.getLatitude() + SystemInfoUtil.COMMA + C3746h.m16483c(bDLocation.getTime()));
                        deque = this.f17064d;
                        str2 = "wf";
                        m15828a(deque, str2);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m15834b() {
        return m15825a(this.f17069i, this.f17068h);
    }

    /* JADX INFO: renamed from: b */
    private void m15830b(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    /* JADX INFO: renamed from: c */
    public synchronized String m15835c() {
        return m15825a(this.f17069i, this.f17068h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX INFO: renamed from: a */
    private String m15825a(int i10, int i11) {
        String str;
        if (i10 == 1) {
            String strM15831c = m15831c(this.f17065e);
            if ("".equals(strM15831c)) {
                str = "";
            } else {
                str = "&ll_pre=" + strM15831c;
            }
        } else {
            str = "";
        }
        if (i11 != 1) {
            return str;
        }
        String strM15829b = m15829b(this.f17063c);
        if (!"".equals(strM15829b)) {
            str = str + "&cl_pre=" + strM15829b;
        }
        String strM15829b2 = m15829b(this.f17064d);
        if ("".equals(strM15829b2)) {
            return str;
        }
        return str + "&wf_pre=" + strM15829b2;
    }

    /* JADX INFO: renamed from: a */
    public void m15832a(Context context) {
        if (this.f17061a == null) {
            this.f17061a = C3666s.m16034a().m16037b(context);
        }
        SharedPreferences sharedPreferences = this.f17061a;
        if (sharedPreferences == null || this.f17062b) {
            return;
        }
        try {
            String string = sharedPreferences.getString("cl_pre", "");
            String string2 = this.f17061a.getString("wf_pre", "");
            String string3 = this.f17061a.getString("ll_pre", "");
            m15826a(string, this.f17063c);
            m15826a(string2, this.f17064d);
            m15830b(string3, this.f17065e);
        } catch (Exception unused) {
        }
        this.f17062b = true;
    }

    /* JADX INFO: renamed from: a */
    public static C3652e m15824a() {
        return a.f17070a;
    }

    /* JADX INFO: renamed from: a */
    private void m15826a(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    /* JADX INFO: renamed from: a */
    private void m15827a(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f17067g) {
            deque.pollLast();
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            sb2.append(it.next());
            if (i10 != deque.size() - 1) {
                sb2.append("|");
            }
            i10++;
        }
        try {
            String str = new String(Base64.encode(sb2.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f17061a.edit();
            editorEdit.putString("ll_pre", str);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15828a(Deque<String> deque, String str) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f17066f) {
            deque.pollLast();
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            sb2.append(it.next());
            if (i10 != deque.size() - 1) {
                sb2.append("|");
            }
            i10++;
        }
        try {
            String str2 = new String(Base64.encode(sb2.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f17061a.edit();
            editorEdit.putString(str + "_pre", str2);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
