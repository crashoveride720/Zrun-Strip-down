package com.baidu.navisdk.util.statistic.core;

import android.content.Context;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.base.MsgField;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Properties;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.core.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7388a extends AbstractC4595f {

    /* JADX INFO: renamed from: n */
    private static volatile C7388a f35418n;

    /* JADX INFO: renamed from: j */
    private Properties f35419j;

    /* JADX INFO: renamed from: k */
    private ArrayList<String> f35420k;

    /* JADX INFO: renamed from: l */
    private int f35421l;

    /* JADX INFO: renamed from: m */
    private int f35422m;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.core.a$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RoutePlanNode f35423a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoutePlanNode f35424b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f35425c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f35426d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f35427e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f35428f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ int f35429g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, RoutePlanNode routePlanNode, RoutePlanNode routePlanNode2, String str3, String str4, String str5, int i10, int i11) {
            super(str, str2);
            this.f35423a = routePlanNode;
            this.f35424b = routePlanNode2;
            this.f35425c = str3;
            this.f35426d = str4;
            this.f35427e = str5;
            this.f35428f = i10;
            this.f35429g = i11;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() throws Throwable {
            try {
                String strM38952b = C7388a.this.m38952b(this.f35423a);
                String strM38952b2 = C7388a.this.m38952b(this.f35424b);
                String strM38946a = C7388a.this.m38946a(this.f35423a);
                String strM38946a2 = C7388a.this.m38946a(this.f35424b);
                C7388a.this.m38951a(strM38952b, strM38952b2, strM38946a, strM38946a2, this.f35425c, this.f35426d, this.f35427e);
                Context contextM20959a = C4665a.m20958c().m20959a();
                boolean zM38017d = contextM20959a == null ? true : C7257c0.m38017d(contextM20959a);
                int i10 = (this.f35428f * 16) + this.f35429g;
                int i11 = 3;
                while (i11 > 0) {
                    if (zM38017d) {
                        if (C7388a.this.m38945a(strM38952b, strM38952b2, strM38946a, strM38946a2, this.f35425c, this.f35426d, this.f35427e, i10 + "") == 200) {
                            LogUtil.m37974e(AbstractCallableC7422g.TAG, "NETWORK_NORMAL,Send Statistics Success! ");
                            return null;
                        }
                    }
                    i11--;
                    if (i11 > 0) {
                        LogUtil.m37974e(AbstractCallableC7422g.TAG, "NETWORK ERROR, try again! ");
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
                if (MapItem.KEY_IS_MAP_ITEM.equals(this.f35425c)) {
                    C7388a.this.m38956b("navi_enter_offline_navi");
                } else if ("edog".equals(this.f35425c)) {
                    C7388a.this.m38956b("navi_enter_edog");
                } else if ("yaw".equals(this.f35425c)) {
                    C7388a.this.m38956b("navi_enter_yaw");
                } else if ("route_plan".equals(this.f35425c)) {
                    C7388a.this.m38956b("navi_enter_route_plan");
                } else if ("download".equals(this.f35425c)) {
                    C7388a.this.m38956b("navi_enter_download");
                } else if ("settings".equals(this.f35425c)) {
                    C7388a.this.m38956b("navi_enter_settings");
                }
                C7388a.this.m38958c(strM38952b + " " + strM38952b2 + " " + strM38946a + " " + strM38946a2 + " " + this.f35425c + " " + this.f35426d + " " + this.f35427e + " " + i10);
                return null;
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.core.a$c */
    public class c extends AbstractC7421f<String, String> {
        public c(String str, String str2) {
            super(str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.io.BufferedReader] */
        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() throws Throwable {
            Throwable th2;
            ?? r10;
            BufferedReader bufferedReader;
            String message;
            ArrayList arrayList;
            try {
                if (C7388a.this.f35420k == null) {
                    C7388a c7388a = C7388a.this;
                    arrayList = new ArrayList();
                    c7388a.f35420k = arrayList;
                }
                try {
                    try {
                        bufferedReader = new BufferedReader(new FileReader(C7388a.this.m38961o()));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    try {
                                        bufferedReader.close();
                                        break;
                                    } catch (IOException e10) {
                                        if (LogUtil.LOGGABLE) {
                                            message = e10.getMessage();
                                            LogUtil.m37974e(AbstractCallableC7422g.TAG, message);
                                        }
                                    }
                                } else {
                                    if ("".equals(line)) {
                                        try {
                                            bufferedReader.close();
                                            return null;
                                        } catch (IOException e11) {
                                            if (LogUtil.LOGGABLE) {
                                                LogUtil.m37974e(AbstractCallableC7422g.TAG, e11.getMessage());
                                            }
                                            return null;
                                        }
                                    }
                                    C7388a.this.f35420k.add(line);
                                }
                            } catch (FileNotFoundException e12) {
                                e = e12;
                                if (LogUtil.LOGGABLE) {
                                    LogUtil.m37974e(AbstractCallableC7422g.TAG, e.getMessage());
                                }
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e13) {
                                        if (LogUtil.LOGGABLE) {
                                            message = e13.getMessage();
                                            LogUtil.m37974e(AbstractCallableC7422g.TAG, message);
                                        }
                                    }
                                }
                            } catch (IOException e14) {
                                e = e14;
                                if (LogUtil.LOGGABLE) {
                                    LogUtil.m37974e(AbstractCallableC7422g.TAG, e.getMessage());
                                }
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e15) {
                                        if (LogUtil.LOGGABLE) {
                                            message = e15.getMessage();
                                            LogUtil.m37974e(AbstractCallableC7422g.TAG, message);
                                        }
                                    }
                                }
                            }
                            return null;
                        }
                    } catch (FileNotFoundException e16) {
                        e = e16;
                        bufferedReader = null;
                    } catch (IOException e17) {
                        e = e17;
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        r10 = 0;
                        if (r10 == 0) {
                            throw th2;
                        }
                        try {
                            r10.close();
                            throw th2;
                        } catch (IOException e18) {
                            if (!LogUtil.LOGGABLE) {
                                throw th2;
                            }
                            LogUtil.m37974e(AbstractCallableC7422g.TAG, e18.getMessage());
                            throw th2;
                        }
                    }
                    if (C7388a.this.f35420k == null) {
                        return null;
                    }
                    C7388a.this.m38960n();
                    for (int i10 = 0; i10 < C7388a.this.f35420k.size(); i10++) {
                        String[] strArrSplit = ((String) C7388a.this.f35420k.get(i10)).split(" ");
                        if (strArrSplit.length == 8) {
                            int i11 = 3;
                            while (true) {
                                C7388a c7388a2 = C7388a.this;
                                if (i11 <= 0) {
                                    c7388a2.m38958c((String) c7388a2.f35420k.get(i10));
                                    break;
                                }
                                if (c7388a2.m38945a(strArrSplit[0], strArrSplit[1], strArrSplit[2], strArrSplit[3], strArrSplit[4], strArrSplit[5], strArrSplit[6], strArrSplit[7]) == 200) {
                                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "NETWORK_NORMAL,Send Statistics Success! ");
                                    break;
                                }
                                i11--;
                                if (i11 > 0) {
                                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "NETWORK ERROR, try again! ");
                                    try {
                                        Thread.sleep(1000L);
                                    } catch (InterruptedException unused) {
                                    }
                                }
                            }
                        }
                    }
                    return null;
                } catch (Throwable th4) {
                    th2 = th4;
                    r10 = arrayList;
                }
            } catch (Exception unused2) {
            }
        }
    }

    public C7388a(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35419j = new Properties();
        this.f35420k = null;
        this.f35421l = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m38945a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        String str9 = C7261e0.f34691a;
        String str10 = C7261e0.f34692b;
        String strM38065k = C7261e0.m38065k();
        String strM38054e = C7261e0.m38054e();
        String strM38052d = C7261e0.m38052d();
        this.f35421l = 0;
        try {
            String str11 = C7389b.f35433a + "&mode=" + URLEncoder.encode("driving", "UTF-8") + "&da_src=" + URLEncoder.encode(str7, "UTF-8") + "&mb=" + URLEncoder.encode(str9, "UTF-8") + "&os=" + URLEncoder.encode(str10, "UTF-8") + "&sv=" + URLEncoder.encode(strM38065k, "UTF-8") + "&cuid=" + URLEncoder.encode(strM38054e, "UTF-8") + "&channel=" + URLEncoder.encode(strM38052d, "UTF-8") + "&ctm=" + URLEncoder.encode(String.valueOf(System.currentTimeMillis()), "UTF-8") + "&navi_city=" + URLEncoder.encode(String.valueOf(C4666b.m21085p()), "UTF-8") + "&sn=" + URLEncoder.encode(str, "UTF-8") + "&en=" + URLEncoder.encode(str2, "UTF-8") + "&sc=" + URLEncoder.encode(str3, "UTF-8") + "&ec=" + URLEncoder.encode(str4, "UTF-8") + "&nav_act=" + URLEncoder.encode(str5, "UTF-8") + "&nav_net=" + URLEncoder.encode(str6, "UTF-8") + "&nav_enter=" + URLEncoder.encode(str7, "UTF-8") + "&trip=" + URLEncoder.encode(str8, "UTF-8");
            LogUtil.m37974e("Statistics-BNCoreStat", "URL:".concat(str11));
            URLEncoder.encode(str5, "UTF-8");
            URLEncoder.encode(str8, "UTF-8");
            C7331e c7331e = new C7331e();
            c7331e.f35023a = false;
            C7328b.m38537a().mo18692a(str11, null, new b(), c7331e);
            LogUtil.m37974e("Statistics-BNCoreStat", str11 + " HttpHead 服务器返回状态ret:" + this.f35421l);
        } catch (Throwable th2) {
            if (LogUtil.LOGGABLE) {
                th2.printStackTrace();
            }
        }
        return this.f35421l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public String m38952b(RoutePlanNode routePlanNode) {
        if (routePlanNode == null || routePlanNode.getGeoPoint() == null) {
            return "-1,-1";
        }
        return String.valueOf(routePlanNode.getLongitudeE6()) + SystemInfoUtil.COMMA + String.valueOf(routePlanNode.getLatitudeE6());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m38958c(String str) throws Throwable {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-BNCoreStat", "writeDataOfflineStatLogToFile() s=" + str);
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(m38961o(), true);
                try {
                    fileOutputStream2.write(str.getBytes(DataUtil.UTF8));
                    fileOutputStream2.write(System.getProperty("line.separator").getBytes());
                    fileOutputStream2.flush();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e10) {
                        e = e10;
                        if (!LogUtil.LOGGABLE) {
                            return;
                        }
                        LogUtil.m37974e("navSDK", e.getMessage());
                    }
                } catch (Exception e11) {
                    e = e11;
                    fileOutputStream = fileOutputStream2;
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("Statistics-BNCoreStat", e.getMessage());
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e12) {
                            e = e12;
                            if (!LogUtil.LOGGABLE) {
                                return;
                            }
                            LogUtil.m37974e("navSDK", e.getMessage());
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e13) {
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e("navSDK", e13.getMessage());
                            }
                        }
                    }
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m38960n() throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(m38961o(), false);
                try {
                    fileOutputStream2.write("".getBytes(DataUtil.UTF8));
                    fileOutputStream2.flush();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e10) {
                        e = e10;
                        if (!LogUtil.LOGGABLE) {
                            return;
                        }
                        LogUtil.m37974e("Statistics-BNCoreStat", e.getMessage());
                    }
                } catch (Exception e11) {
                    e = e11;
                    fileOutputStream = fileOutputStream2;
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("Statistics-BNCoreStat", e.getMessage());
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e12) {
                            e = e12;
                            if (!LogUtil.LOGGABLE) {
                                return;
                            }
                            LogUtil.m37974e("Statistics-BNCoreStat", e.getMessage());
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e13) {
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e("Statistics-BNCoreStat", e13.getMessage());
                            }
                        }
                    }
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public File m38961o() {
        return new File(C7285q0.m38240j().m38247c() + "/offlineStatLog.txt");
    }

    /* JADX INFO: renamed from: p */
    public static C7388a m38962p() {
        if (f35418n == null) {
            synchronized (C7388a.class) {
                try {
                    if (f35418n == null) {
                        try {
                            f35418n = new C7388a(C4591b.m20535f());
                            LogUtil.m37974e("Statistics-BNCoreStat", "kkkkk inited");
                            if (LogUtil.LOGGABLE) {
                                f35418n.m38964r();
                            }
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e("Statistics-BNCoreStat", "onCreateView.network=" + C7257c0.m38017d(C4665a.m20958c().m20959a()));
                            }
                            if (f35418n != null && C7257c0.m38017d(C4665a.m20958c().m20959a()) && f35418n.m38963q()) {
                                f35418n.m38966t();
                            }
                        } catch (Throwable th2) {
                            if (LogUtil.LOGGABLE) {
                                th2.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return f35418n;
    }

    /* JADX INFO: renamed from: q */
    private boolean m38963q() {
        File fileM38961o = m38961o();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-BNCoreStat", "isExistOfflineStatLogFile() e=" + fileM38961o.exists());
        }
        return fileM38961o.exists();
    }

    /* JADX INFO: renamed from: r */
    private void m38964r() throws Throwable {
        String strM38245b;
        if (!m38965s() || (strM38245b = C7285q0.m38240j().m38245b()) == null || strM38245b.length() <= 0) {
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(strM38245b + File.separator + "navi_simple.log");
                try {
                    this.f35419j.load(fileInputStream2);
                    try {
                        fileInputStream2.close();
                    } catch (IOException e10) {
                        e = e10;
                        if (!LogUtil.LOGGABLE) {
                            return;
                        }
                        e.printStackTrace();
                    }
                } catch (Exception e11) {
                    e = e11;
                    fileInputStream = fileInputStream2;
                    if (LogUtil.LOGGABLE) {
                        e.printStackTrace();
                    }
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e12) {
                            e = e12;
                            if (!LogUtil.LOGGABLE) {
                                return;
                            }
                            e.printStackTrace();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e13) {
                            if (LogUtil.LOGGABLE) {
                                e13.printStackTrace();
                            }
                        }
                    }
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: s */
    private boolean m38965s() {
        String strM38245b = C7285q0.m38240j().m38245b();
        if (strM38245b != null && strM38245b.length() > 0) {
            File file = new File(strM38245b + File.separator + "navi_simple.log");
            if (file.exists()) {
                return true;
            }
            try {
                return file.createNewFile();
            } catch (IOException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private void m38966t() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-BNCoreStat", "uploadOfflineStatLog() ");
        }
        C7418c.m39119a().mo39126c(new c("CarNavi-uploadOfflineStatLog", null), new C7420e(202, 0));
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return this.f35422m + "";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-BNCoreStat";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.core.a$b */
    public class b extends AbstractC7333g {
        public b() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            C7388a.this.f35421l = i10;
            LogUtil.m37974e("Statistics-BNCoreStat", " HttpHead 服务器返回状态failed:" + C7388a.this.f35421l);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            C7388a.this.f35421l = i10;
            LogUtil.m37974e("Statistics-BNCoreStat", " HttpHead 服务器返回状态ok:" + C7388a.this.f35421l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m38956b(String str) {
        LogUtil.m37974e("Statistics-BNCoreStat", "UserdataCollect behaviour:" + str);
        C4666b.m21038c(str);
    }

    /* JADX INFO: renamed from: a */
    public void m38967a(RoutePlanNode routePlanNode, RoutePlanNode routePlanNode2, String str, String str2, String str3, int i10) {
        m38968a(routePlanNode, routePlanNode2, str, str2, str3, i10, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m38968a(RoutePlanNode routePlanNode, RoutePlanNode routePlanNode2, String str, String str2, String str3, int i10, int i11) {
        try {
            C7418c.m39119a().mo39126c(new a("sendNaviStatistics", null, routePlanNode, routePlanNode2, str, str2, str3, i11, i10), new C7420e(202, 0));
        } catch (Throwable th2) {
            if (LogUtil.LOGGABLE) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m38946a(RoutePlanNode routePlanNode) {
        return routePlanNode != null ? String.valueOf(routePlanNode.mDistrictID) : "-1";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38951a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (MapItem.KEY_IS_MAP_ITEM.equals(str5)) {
            this.f35422m = MsgField.MSG_SESSION_INVALID;
        } else if ("edog".equals(str5)) {
            this.f35422m = MsgField.MSG_HIDE_UI_BTN;
        } else if ("yaw".equals(str5)) {
            this.f35422m = MsgField.MSG_VPS_STATISTIC;
        } else if ("route_plan".equals(str5)) {
            this.f35422m = MsgField.MSG_MARKER_CREATE_SESSION_BEGIN;
        } else if ("download".equals(str5)) {
            this.f35422m = MsgField.MSG_MARKER_CREATE_SESSION_END;
        } else if ("settings".equals(str5)) {
            this.f35422m = MsgField.MSG_MARKER_CREATE_SESSION_FAIL;
        }
        m20605c("sn", str);
        m20605c("en", str2);
        m20605c("sc", str3);
        m20605c("ec", str4);
        m20605c("nav_act", str5);
        m20605c("nav_net", str6);
        m20605c("nav_enter", str7);
        m20605c("mode", "driving");
        m20605c("da_src", str7);
        m20605c("ctm", String.valueOf(System.currentTimeMillis()));
        m20605c("navi_city", String.valueOf(C4666b.m21085p()));
        LogUtil.m37974e("Statistics-BNCoreStat", "BNCoreStat-onEvent->id=" + mo20606d() + "naviAction " + str5 + " eventId " + this.f35422m + " naviNet " + str6 + " naviEnter " + str7);
        super.m20614k();
    }
}
