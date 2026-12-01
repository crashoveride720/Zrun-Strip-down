package com.baidu.navisdk.util.drivertool;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.cmdrequest.InterfaceC4527c;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostDataFunc;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.p159ui.widget.debug.BNDebugModelDialog;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.drivertool.model.C7320a;
import com.baidu.navisdk.util.drivertool.view.DialogC7323b;
import com.baidu.navisdk.util.drivertool.view.DialogC7324c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7315b {

    /* JADX INFO: renamed from: J */
    private static C7315b f34886J;

    /* JADX INFO: renamed from: a */
    private h f34896a;

    /* JADX INFO: renamed from: b */
    private DialogC7323b f34897b;

    /* JADX INFO: renamed from: c */
    private DialogC7324c f34898c;

    /* JADX INFO: renamed from: f */
    private BNDebugModelDialog f34901f;

    /* JADX INFO: renamed from: r */
    public String f34913r;

    /* JADX INFO: renamed from: d */
    private C7320a f34899d = new C7320a();

    /* JADX INFO: renamed from: e */
    private final C7320a f34900e = new C7320a();

    /* JADX INFO: renamed from: g */
    public List<String> f34902g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public List<String> f34903h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public List<String> f34904i = new ArrayList();

    /* JADX INFO: renamed from: j */
    public List<String> f34905j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public List<String> f34906k = new ArrayList();

    /* JADX INFO: renamed from: l */
    public Map<String, String> f34907l = new HashMap();

    /* JADX INFO: renamed from: m */
    public Map<String, String> f34908m = new HashMap();

    /* JADX INFO: renamed from: n */
    public Map<String, String> f34909n = new HashMap();

    /* JADX INFO: renamed from: o */
    public Map<String, ArrayList<String>> f34910o = new HashMap();

    /* JADX INFO: renamed from: p */
    public String f34911p = null;

    /* JADX INFO: renamed from: q */
    public String f34912q = null;

    /* JADX INFO: renamed from: s */
    public String f34914s = "0";

    /* JADX INFO: renamed from: t */
    public String f34915t = "0";

    /* JADX INFO: renamed from: u */
    public String f34916u = null;

    /* JADX INFO: renamed from: v */
    public String f34917v = null;

    /* JADX INFO: renamed from: w */
    public Boolean f34918w = Boolean.FALSE;

    /* JADX INFO: renamed from: x */
    public String f34919x = null;

    /* JADX INFO: renamed from: y */
    private final List<String> f34920y = new ArrayList();

    /* JADX INFO: renamed from: z */
    private final List<String> f34921z = new ArrayList();

    /* JADX INFO: renamed from: A */
    private int f34887A = 0;

    /* JADX INFO: renamed from: B */
    public String f34888B = null;

    /* JADX INFO: renamed from: C */
    public boolean f34889C = false;

    /* JADX INFO: renamed from: D */
    public boolean f34890D = false;

    /* JADX INFO: renamed from: E */
    public boolean f34891E = false;

    /* JADX INFO: renamed from: F */
    public boolean f34892F = true;

    /* JADX INFO: renamed from: G */
    public boolean f34893G = false;

    /* JADX INFO: renamed from: H */
    public Handler f34894H = new a("DTM");

    /* JADX INFO: renamed from: I */
    private final k f34895I = new k();

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) throws Throwable {
            int i10 = message.what;
            int i11 = message.arg1;
            boolean z10 = i11 == 0;
            if (i10 == 1406) {
                if (z10) {
                    C7315b.this.m38459m();
                }
                LogUtil.m37974e("drivingTool", "ret is " + z10 + "TYPE_UPDATE_TASKLIST");
                return;
            }
            if (i10 == 1407) {
                C7315b c7315b = C7315b.this;
                if (z10) {
                    c7315b.m38458l();
                } else {
                    c7315b.m38447b(true);
                }
                LogUtil.m37974e("drivingTool", "ret is " + z10 + "TYPE_UPDATE_ROUTELIST");
                return;
            }
            if (i10 == 1408) {
                if (z10) {
                    C7315b.this.m38456j();
                    C7315b.this.m38457k();
                }
                LogUtil.m37974e("drivingTool", "ret is " + z10 + "TYPE_UPDATE_ISSUELIST");
                return;
            }
            if (i10 == 1409) {
                if (z10) {
                    DialogC7323b unused = C7315b.this.f34897b;
                }
                LogUtil.m37974e("drivingTool", "ret is " + z10 + "TYPE_UPDATE_PERSONRELIABLE");
                return;
            }
            if (i10 != 1410) {
                if (i10 == 1003) {
                    if (i11 == 0) {
                        C7315b.this.f34888B = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22471b().f23485e;
                        LogUtil.m37974e("drivingTool", "mName " + C7315b.this.f34888B);
                    } else {
                        C7315b.this.f34888B = "未知";
                    }
                    int i12 = Integer.parseInt(C7315b.this.f34899d.f34979e);
                    if (i12 == 3) {
                        C7318e.m38488l().m38504f();
                        return;
                    } else {
                        if (i12 == 2) {
                            C7319f.m38508c().m38510b();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            LogUtil.m37974e("drivingTool", "ret is " + z10 + "TYPE_UPLOAD_LOCALFILE");
            if (z10) {
                C4539j c4539j = (C4539j) message.obj;
                JSONObject jSONObject = (JSONObject) c4539j.f21758b;
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("errno");
                    C7317d.m38469a("asyn upload errno is " + strOptString);
                    if (strOptString != null && !strOptString.equals("0")) {
                        if (C7315b.this.f34898c == null) {
                            return;
                        }
                        C7315b.this.f34898c.m38522a("上传文件" + ((String) C7315b.this.f34921z.get(C7315b.this.f34887A)) + "失败");
                        throw null;
                    }
                }
                C7315b.this.m38406a((k) c4539j.f21757a.f21756m);
                C7317d.m38469a("上传文件" + ((String) C7315b.this.f34921z.get(C7315b.this.f34887A)) + "成功");
                if (C7315b.this.f34898c != null) {
                    C7315b.this.f34898c.m38523b("上传文件" + ((String) C7315b.this.f34921z.get(C7315b.this.f34887A)) + "成功");
                    throw null;
                }
            } else if (C7315b.this.f34898c != null) {
                C7315b.this.f34898c.m38522a("上传文件" + ((String) C7315b.this.f34921z.get(C7315b.this.f34887A)) + "失败");
                throw null;
            }
            C7315b.m38429e(C7315b.this);
            if (C7315b.this.f34887A < C7315b.this.f34921z.size()) {
                C7315b c7315b2 = C7315b.this;
                c7315b2.m38414a((String) c7315b2.f34920y.get(C7315b.this.f34887A), (String) C7315b.this.f34921z.get(C7315b.this.f34887A), C7315b.this.f34887A);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$b */
    public class b implements CmdGeneralHttpRequestFunc.InterfaceC4532b {
        public b() {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C7336j("ignoreLogin", "1"));
            return arrayList;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7317d.f34946a ? C7316c.f34939b : "https://10.99.23.21:8088/naviServerAdmin/getdttasklist";
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) {
            C7315b.this.m38422b(jSONObject);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$c */
    public class c implements CmdGeneralHttpRequestFunc.InterfaceC4532b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4538i f34924a;

        public c(C4538i c4538i) {
            this.f34924a = c4538i;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C7336j("task_id", C7315b.this.f34911p));
            C7315b.this.m38453g();
            arrayList.add(new C7336j("city_id", C7315b.this.f34916u));
            arrayList.add(new C7336j("create_new_flag", C7315b.this.f34914s));
            arrayList.add(new C7336j("ignoreLogin", "1"));
            LogUtil.m37974e("drivingTool", "asynPullRoadList getRequestParams= " + arrayList);
            return arrayList;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7317d.f34946a ? C7316c.f34940c : "https://10.99.23.21:8088/naviServerAdmin/getdtrouteid";
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) {
            j jVar = (j) this.f34924a.f21756m;
            C7315b.this.m38423b(jSONObject, jVar != null ? jVar.f34933a : null);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$d */
    public class d implements CmdGeneralHttpRequestFunc.InterfaceC4532b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4538i f34926a;

        public d(C4538i c4538i) {
            this.f34926a = c4538i;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C7336j("task_id", C7315b.this.f34911p));
            arrayList.add(new C7336j("route_id", C7315b.this.f34912q));
            arrayList.add(new C7336j("cuid", C7261e0.m38054e()));
            arrayList.add(new C7336j("create_new_flag", C7315b.this.f34915t));
            arrayList.add(new C7336j("ignoreLogin", "1"));
            LogUtil.m37974e("drivingTool", "asynPullIssueList getRequestParams= " + arrayList);
            return arrayList;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7317d.f34946a ? C7316c.f34941d : "https://10.99.23.21:8088/naviServerAdmin/getdtproblemid";
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) throws Throwable {
            i iVar = (i) this.f34926a.f21756m;
            C7315b.this.m38416a(jSONObject, iVar != null ? iVar.f34932a : null);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$e */
    public class e implements CmdGeneralHttpRequestFunc.InterfaceC4532b {
        public e() {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C7336j("task_id", C7315b.this.f34911p));
            arrayList.add(new C7336j("ignoreLogin", "1"));
            LogUtil.m37974e("drivingTool", "asynPullReliablePerson getRequestParams= " + arrayList);
            return arrayList;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7317d.f34946a ? C7316c.f34942e : "https://10.99.23.21:8088/naviServerAdmin/getdttaskdetailconfig";
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) {
            C7315b.this.m38415a(jSONObject);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$f */
    public class f implements CmdGeneralHttpPostDataFunc.InterfaceC4529a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f34929a;

        public f(String str) {
            this.f34929a = str;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostDataFunc.InterfaceC4529a
        /* JADX INFO: renamed from: a */
        public List<InterfaceC7339m> mo20074a() {
            ArrayList arrayList = new ArrayList();
            try {
                arrayList.add(new C7336j("ignoreLogin", "1"));
                arrayList.add(new C7336j("task_id", C7315b.this.f34900e.f34989a));
                arrayList.add(new C7336j("route_id", C7315b.this.f34900e.f34990b));
                if (TextUtils.isEmpty(C7315b.this.f34900e.f34978d)) {
                    arrayList.add(new C7336j("problem_id", C7315b.this.f34900e.f34978d));
                } else {
                    String[] strArrSplit = C7315b.this.f34900e.f34978d.trim().split("\\|");
                    String str = C7315b.this.f34900e.f34978d;
                    if (strArrSplit != null && strArrSplit.length > 0) {
                        str = strArrSplit[0];
                    }
                    arrayList.add(new C7336j("problem_id", str));
                }
                if (C7315b.this.m38426c(C7315b.this.f34900e.f34980f)) {
                    arrayList.add(new C7336j("problem_describe", URLEncoder.encode(C7315b.this.f34900e.f34980f, "UTF-8")));
                }
                if (C7315b.this.m38426c(C7315b.this.f34900e.f34981g)) {
                    arrayList.add(new C7336j("problem_type", C7315b.this.f34900e.f34981g));
                }
                if (C7315b.this.m38426c(C7315b.this.f34900e.f34982h)) {
                    arrayList.add(new C7336j("person_liable", C7315b.this.f34900e.f34982h));
                }
                if (C7315b.this.m38426c(C7315b.this.f34900e.f34983i)) {
                    arrayList.add(new C7336j("status", C7315b.this.f34900e.f34983i));
                }
                arrayList.add(new C7336j("extends_info", C7315b.this.f34900e.f34984j));
                arrayList.add(new C7336j("problem_poi", C7315b.this.f34900e.f34985k));
                arrayList.add(new C7336j("problem_time", C7315b.this.f34900e.f34986l));
                arrayList.add(new C7336j("cuid", C7315b.this.f34900e.f34991c));
                arrayList.add(new C7336j("session_id", C7315b.this.f34900e.f34988n));
                LogUtil.m37974e("drivingTool", "asynupload file prarams" + C7315b.this.f34900e.toString());
                C7317d.m38469a("asynupload file prarams" + this.f34929a + C7315b.this.f34900e.toString());
                return arrayList;
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
                return arrayList;
            }
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostDataFunc.InterfaceC4529a
        /* JADX INFO: renamed from: b */
        public String mo20075b() {
            if (String.valueOf(4).equals(C7315b.this.f34900e.f34979e)) {
                C7315b.this.f34900e.f34979e = String.valueOf(2);
            }
            C7315b c7315b = C7315b.this;
            return c7315b.m38428d(c7315b.f34900e.f34979e);
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostDataFunc.InterfaceC4529a
        /* JADX INFO: renamed from: c */
        public File mo20076c() {
            return C7317d.m38465a(this.f34929a, 480, 800);
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostDataFunc.InterfaceC4529a
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostDataFunc.InterfaceC4529a
        public String getUrl() {
            return C7317d.f34946a ? C7316c.f34943f : "https://10.99.23.21:8088/naviServerAdmin/submitdtrouteproblem";
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostDataFunc.InterfaceC4529a
        public boolean parseResponseJSON(JSONObject jSONObject) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$g */
    public class g implements DialogInterface.OnDismissListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            C7315b.m38433n().f34893G = false;
            C7315b.this.f34897b.m38520b(true);
            C7315b.m38433n().m38443a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        int m38460a();

        /* JADX INFO: renamed from: a */
        void m38461a(boolean z10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$k */
    public static class k {

        /* JADX INFO: renamed from: a */
        public String f34934a;

        /* JADX INFO: renamed from: b */
        public String f34935b;

        /* JADX INFO: renamed from: c */
        public String f34936c;
    }

    private C7315b() {
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private void m38413a(String str, String str2) throws Throwable {
        FileReader fileReader;
        Throwable th2;
        m38435p();
        File file = new File(str);
        if (file.exists()) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    fileReader = new FileReader(file);
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                        try {
                            ArrayList arrayList = new ArrayList();
                            while (true) {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                } else {
                                    arrayList.add(line);
                                }
                            }
                            if (arrayList.size() != 14 && arrayList.size() != 15) {
                                try {
                                    bufferedReader2.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                                try {
                                    fileReader.close();
                                    return;
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                    return;
                                }
                            }
                            this.f34900e.f34989a = (String) arrayList.get(0);
                            this.f34900e.f34990b = (String) arrayList.get(1);
                            this.f34900e.f34978d = (String) arrayList.get(2);
                            this.f34900e.f34979e = (String) arrayList.get(3);
                            this.f34900e.f34980f = (String) arrayList.get(4);
                            this.f34900e.f34981g = (String) arrayList.get(5);
                            this.f34900e.f34982h = (String) arrayList.get(6);
                            this.f34900e.f34983i = (String) arrayList.get(7);
                            this.f34900e.f34984j = (String) arrayList.get(8);
                            this.f34900e.f34985k = (String) arrayList.get(9);
                            this.f34900e.f34986l = (String) arrayList.get(10);
                            this.f34900e.f34987m = (String) arrayList.get(11);
                            this.f34900e.f34991c = (String) arrayList.get(12);
                            this.f34900e.f34988n = (String) arrayList.get(13);
                            LogUtil.m37974e("drivingTool", this.f34900e.toString());
                            try {
                                bufferedReader2.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                            fileReader.close();
                        } catch (Exception e13) {
                            e = e13;
                            bufferedReader = bufferedReader2;
                            try {
                                LogUtil.m37974e("drivingTool", e.toString());
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e14) {
                                        e14.printStackTrace();
                                    }
                                }
                                if (fileReader == null) {
                                } else {
                                    fileReader.close();
                                }
                            } catch (Throwable th3) {
                                bufferedReader2 = bufferedReader;
                                th2 = th3;
                                th = th2;
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e15) {
                                        e15.printStackTrace();
                                    }
                                }
                                if (fileReader == null) {
                                    throw th;
                                }
                                try {
                                    fileReader.close();
                                    throw th;
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            th = th2;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (fileReader == null) {
                                throw th;
                            }
                            fileReader.close();
                            throw th;
                        }
                    } catch (Exception e17) {
                        e = e17;
                    } catch (Throwable th5) {
                        th = th5;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (fileReader == null) {
                            throw th;
                        }
                        fileReader.close();
                        throw th;
                    }
                } catch (IOException e18) {
                    e18.printStackTrace();
                }
            } catch (Exception e19) {
                e = e19;
                fileReader = null;
            } catch (Throwable th6) {
                th = th6;
                fileReader = null;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static C7315b m38433n() {
        if (f34886J == null) {
            f34886J = new C7315b();
        }
        return f34886J;
    }

    /* JADX INFO: renamed from: o */
    private byte[] m38434o() {
        try {
            return System.getProperty("line.separator").getBytes(DataUtil.UTF8);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: p */
    private void m38435p() {
        C7320a c7320a = this.f34900e;
        c7320a.f34989a = null;
        c7320a.f34990b = null;
        c7320a.f34991c = null;
        c7320a.f34978d = null;
        c7320a.f34979e = null;
        c7320a.f34980f = null;
        c7320a.f34981g = null;
        c7320a.f34982h = null;
        c7320a.f34983i = null;
        c7320a.f34984j = null;
        c7320a.f34985k = null;
        c7320a.f34986l = null;
        c7320a.f34987m = null;
        c7320a.f34988n = null;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    private void m38436q() throws Throwable {
        FileReader fileReader;
        Throwable th2;
        File file = new File(C7317d.m38477d() + File.separator + "issue-store.dat");
        if (file.exists()) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    fileReader = new FileReader(file);
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                        try {
                            this.f34905j.clear();
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                String[] strArrSplit = line.split(SystemInfoUtil.COMMA);
                                this.f34899d.f34978d = strArrSplit[0];
                                for (String str : strArrSplit) {
                                    this.f34905j.add(str);
                                }
                            }
                            Message messageObtainMessage = this.f34894H.obtainMessage();
                            messageObtainMessage.what = 1408;
                            messageObtainMessage.arg1 = 0;
                            messageObtainMessage.sendToTarget();
                            try {
                                bufferedReader2.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                            fileReader.close();
                        } catch (Exception e11) {
                            e = e11;
                            bufferedReader = bufferedReader2;
                            try {
                                LogUtil.m37974e("drivingTool", e.toString());
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                if (fileReader != null) {
                                    fileReader.close();
                                }
                            } catch (Throwable th3) {
                                bufferedReader2 = bufferedReader;
                                th2 = th3;
                                BufferedReader bufferedReader3 = bufferedReader2;
                                th = th2;
                                bufferedReader = bufferedReader3;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                if (fileReader == null) {
                                    throw th;
                                }
                                try {
                                    fileReader.close();
                                    throw th;
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            BufferedReader bufferedReader4 = bufferedReader2;
                            th = th2;
                            bufferedReader = bufferedReader4;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (fileReader == null) {
                                throw th;
                            }
                            fileReader.close();
                            throw th;
                        }
                    } catch (Exception e15) {
                        e = e15;
                    } catch (Throwable th5) {
                        th = th5;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (fileReader == null) {
                            throw th;
                        }
                        fileReader.close();
                        throw th;
                    }
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            } catch (Exception e17) {
                e = e17;
                fileReader = null;
            } catch (Throwable th6) {
                th = th6;
                fileReader = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: r */
    private void m38437r() throws Throwable {
        FileReader fileReader;
        Throwable th2;
        File file = new File(C7317d.m38477d() + File.separator + "pm.dat");
        if (file.exists()) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    fileReader = new FileReader(file);
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                        try {
                            this.f34906k.clear();
                            this.f34909n.clear();
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                String[] strArrSplit = line.split(SystemInfoUtil.COMMA);
                                this.f34899d.f34982h = strArrSplit[1];
                                for (int i10 = 0; i10 < strArrSplit.length - 1; i10 += 2) {
                                    this.f34906k.add(strArrSplit[i10]);
                                    this.f34909n.put(strArrSplit[i10], strArrSplit[i10 + 1]);
                                }
                            }
                            Message messageObtainMessage = this.f34894H.obtainMessage();
                            messageObtainMessage.what = 1409;
                            messageObtainMessage.arg1 = 0;
                            messageObtainMessage.sendToTarget();
                            try {
                                bufferedReader2.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                            fileReader.close();
                        } catch (Exception e11) {
                            e = e11;
                            bufferedReader = bufferedReader2;
                            try {
                                LogUtil.m37974e("drivingTool", e.toString());
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                if (fileReader != null) {
                                    fileReader.close();
                                }
                            } catch (Throwable th3) {
                                bufferedReader2 = bufferedReader;
                                th2 = th3;
                                BufferedReader bufferedReader3 = bufferedReader2;
                                th = th2;
                                bufferedReader = bufferedReader3;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                if (fileReader == null) {
                                    throw th;
                                }
                                try {
                                    fileReader.close();
                                    throw th;
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            BufferedReader bufferedReader4 = bufferedReader2;
                            th = th2;
                            bufferedReader = bufferedReader4;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (fileReader == null) {
                                throw th;
                            }
                            fileReader.close();
                            throw th;
                        }
                    } catch (Exception e15) {
                        e = e15;
                    } catch (Throwable th5) {
                        th = th5;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (fileReader == null) {
                            throw th;
                        }
                        fileReader.close();
                        throw th;
                    }
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            } catch (Exception e17) {
                e = e17;
                fileReader = null;
            } catch (Throwable th6) {
                th = th6;
                fileReader = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: s */
    private void m38438s() throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(C7317d.m38477d() + File.separator + "issue-store.dat"));
                try {
                    List<String> list = this.f34905j;
                    if (list != null && list.size() > 0) {
                        for (String str : this.f34905j) {
                            Charset charset = StandardCharsets.UTF_8;
                            fileOutputStream2.write(str.getBytes(charset));
                            fileOutputStream2.write(SystemInfoUtil.COMMA.getBytes(charset));
                        }
                    }
                    fileOutputStream2.close();
                } catch (Exception e10) {
                    e = e10;
                    fileOutputStream = fileOutputStream2;
                    try {
                        LogUtil.m37974e("drivingTool", e.toString());
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th3) {
                        fileOutputStream2 = fileOutputStream;
                        th2 = th3;
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        } catch (Exception e13) {
            e = e13;
        } catch (Throwable th5) {
            th = th5;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38446b(int i10) throws Throwable {
        String strM38402a;
        if (i10 == 4) {
            strM38402a = C7314a.m38401c().m38402a();
        } else {
            strM38402a = C7317d.m38477d() + File.separator + this.f34917v + ".index";
        }
        File file = new File(strM38402a);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        m38412a(fileOutputStream2, this.f34911p);
                        m38412a(fileOutputStream2, this.f34912q);
                        m38412a(fileOutputStream2, this.f34899d.f34978d);
                        m38412a(fileOutputStream2, String.valueOf(i10));
                        m38412a(fileOutputStream2, this.f34899d.f34980f);
                        m38412a(fileOutputStream2, this.f34899d.f34981g);
                        m38412a(fileOutputStream2, this.f34899d.f34982h);
                        m38412a(fileOutputStream2, this.f34899d.f34983i);
                        m38412a(fileOutputStream2, this.f34899d.f34984j);
                        m38412a(fileOutputStream2, this.f34899d.f34985k);
                        m38412a(fileOutputStream2, this.f34899d.f34986l);
                        m38412a(fileOutputStream2, this.f34899d.f34987m);
                        m38412a(fileOutputStream2, C7261e0.m38054e());
                        m38412a(fileOutputStream2, this.f34899d.f34988n);
                        if (i10 == 4) {
                            m38412a(fileOutputStream2, C7314a.m38401c().f34885b);
                        }
                        fileOutputStream2.close();
                    } catch (Exception e10) {
                        e = e10;
                        fileOutputStream = fileOutputStream2;
                        LogUtil.m37974e("drivingTool", e.toString());
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            } catch (Exception e13) {
                e = e13;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m38449c(int i10) {
        ArrayList<String> arrayList;
        Map<String, ArrayList<String>> map = this.f34910o;
        if (map == null || map.size() <= 0 || (arrayList = this.f34910o.get(String.valueOf(i10))) == null || arrayList.size() <= 0) {
            return;
        }
        this.f34906k.clear();
        this.f34906k.add("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -");
        this.f34909n.clear();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String[] strArrSplit = it.next().split(SystemInfoUtil.COMMA);
            this.f34906k.add(strArrSplit[1]);
            this.f34909n.put(strArrSplit[1], strArrSplit[0]);
        }
        DialogC7323b dialogC7323b = this.f34897b;
        if (dialogC7323b != null) {
            dialogC7323b.m38521c();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m38450d() {
        C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, this.f34894H, 1406, 10000);
        CmdGeneralHttpRequestFunc.m20079a(c4538i, new b());
        C4526b.m20057a().m20064a(c4538i);
    }

    /* JADX INFO: renamed from: e */
    public boolean m38451e() {
        return this.f34889C && this.f34890D;
    }

    /* JADX INFO: renamed from: f */
    public void m38452f() {
        C7320a c7320a = this.f34899d;
        c7320a.f34978d = null;
        c7320a.f34980f = null;
        c7320a.f34981g = null;
        c7320a.f34982h = null;
        c7320a.f34983i = null;
    }

    /* JADX INFO: renamed from: g */
    public void m38453g() {
        h hVar = this.f34896a;
        if (hVar != null) {
            this.f34916u = String.valueOf(hVar.m38460a());
        }
    }

    /* JADX INFO: renamed from: h */
    public C7320a m38454h() {
        if (this.f34899d == null) {
            this.f34899d = new C7320a();
        }
        return this.f34899d;
    }

    /* JADX INFO: renamed from: i */
    public int m38455i() {
        List<String> list;
        String[] strArrSplit;
        Map<String, String> map = this.f34907l;
        if (map != null && map.size() > 0 && (list = this.f34902g) != null && list.size() > 0) {
            String lastDrivingInfo = BNSettingManager.getLastDrivingInfo();
            String key = null;
            String str = (lastDrivingInfo == null || (strArrSplit = lastDrivingInfo.split(SystemInfoUtil.COMMA)) == null || strArrSplit.length <= 0) ? null : strArrSplit[0];
            for (Map.Entry<String, String> entry : this.f34907l.entrySet()) {
                if (entry.getValue().equals(str)) {
                    key = entry.getKey();
                    break;
                }
            }
            if (key != null) {
                for (int i10 = 0; i10 < this.f34902g.size(); i10++) {
                    if (key.equals(this.f34902g.get(i10))) {
                        return i10;
                    }
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public void m38456j() {
        DialogC7323b dialogC7323b = this.f34897b;
        if (dialogC7323b != null) {
            dialogC7323b.m38517a();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m38457k() {
        DialogC7323b dialogC7323b;
        if (!m38433n().f34915t.equals("1") || (dialogC7323b = this.f34897b) == null) {
            return;
        }
        dialogC7323b.m38519b();
    }

    /* JADX INFO: renamed from: l */
    public void m38458l() {
        BNDebugModelDialog bNDebugModelDialog = this.f34901f;
        if (bNDebugModelDialog != null) {
            bNDebugModelDialog.updatRouteListView();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m38459m() {
        BNDebugModelDialog bNDebugModelDialog = this.f34901f;
        if (bNDebugModelDialog != null) {
            bNDebugModelDialog.updateTaskListView();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$l */
    public class l extends AsyncTask<String, String, String> {
        private l() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... strArr) {
            C7315b.this.m38421b(strArr[0]);
            return null;
        }

        public /* synthetic */ l(C7315b c7315b, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public String f34932a;

        private i() {
            this.f34932a = "0";
        }

        public /* synthetic */ i(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.b$j */
    public static class j {

        /* JADX INFO: renamed from: a */
        public String f34933a;

        private j() {
            this.f34933a = "0";
        }

        public /* synthetic */ j(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m38429e(C7315b c7315b) {
        int i10 = c7315b.f34887A + 1;
        c7315b.f34887A = i10;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public String m38428d(String str) {
        int i10 = Integer.parseInt(str);
        if (i10 == 3) {
            return "screen";
        }
        if (i10 == 2) {
            return "photo";
        }
        if (i10 == 1) {
            return "video";
        }
        if (i10 == 4) {
            return "screen";
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m38448c() {
        m38447b(false);
        C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, this.f34894H, 1407, 10000);
        j jVar = new j(null);
        jVar.f34933a = this.f34914s;
        c4538i.m20100a(jVar);
        CmdGeneralHttpRequestFunc.m20079a(c4538i, new c(c4538i));
        C4526b.m20057a().m20064a(c4538i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m38426c(String str) {
        return (str == null || str.equals("null")) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public void m38447b(boolean z10) {
        BNDebugModelDialog bNDebugModelDialog = this.f34901f;
        if (bNDebugModelDialog != null) {
            bNDebugModelDialog.setRouteSpinnerCLickable(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m38422b(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject == null) {
            return;
        }
        LogUtil.m37974e("drivingTool", "parseTaskListResult jsonObj= " + jSONObject);
        try {
            if (jSONObject.getInt("errno") != 0 || (jSONArray = jSONObject.getJSONArray("data")) == null) {
                return;
            }
            this.f34902g.clear();
            this.f34902g.add("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -");
            m38433n().f34907l.clear();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                String string = jSONObject2.getString("task_name");
                if (!this.f34902g.contains(string)) {
                    this.f34902g.add(string);
                    m38433n().f34907l.put(string, jSONObject2.getString("task_id"));
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m38423b(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return;
        }
        LogUtil.m37974e("drivingTool", "parseRoadList jsonObj= " + jSONObject);
        try {
            if (jSONObject.getInt("errno") == 0) {
                if (TextUtils.isEmpty(str)) {
                    str = this.f34914s;
                }
                if (str.equals("1")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    String string = jSONObject2.getString("route_name");
                    String string2 = jSONObject2.getString("route_id");
                    this.f34912q = string2;
                    this.f34903h.add(string);
                    this.f34904i.add(string);
                    this.f34908m.put(string, string2);
                    return;
                }
                if (str.equals("0")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("data");
                    this.f34903h.clear();
                    this.f34908m.clear();
                    if (!this.f34903h.contains("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -")) {
                        this.f34903h.add("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -");
                    }
                    this.f34914s = "0";
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                        String string3 = jSONObject3.getString("route_name");
                        this.f34903h.add(string3);
                        this.f34908m.put(string3, jSONObject3.getString("route_id"));
                    }
                }
            }
        } catch (Exception e10) {
            LogUtil.m37974e("drivingTool", e10.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38445b() throws Throwable {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a != null && C7257c0.m38017d(contextM20959a)) {
            C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, this.f34894H, 1409, 10000);
            CmdGeneralHttpRequestFunc.m20079a(c4538i, new e());
            C4526b.m20057a().m20064a(c4538i);
            return;
        }
        m38437r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m38421b(String str) {
        LogUtil.m37974e("drivingTool", "uploadLocalFile dataPath= " + str);
        C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPPOST_DATA_FUNC, 7, this.f34894H, 1410, 10000);
        k kVar = this.f34895I;
        kVar.f34934a = str;
        kVar.f34936c = this.f34900e.f34979e;
        c4538i.m20100a(kVar);
        CmdGeneralHttpPostDataFunc.m20073a(c4538i, new f(str));
        C4526b.m20057a().m20064a(c4538i);
    }

    /* JADX INFO: renamed from: a */
    public void m38442a(BNDebugModelDialog bNDebugModelDialog) {
        this.f34901f = bNDebugModelDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38406a(k kVar) {
        if (kVar == null) {
            return;
        }
        LogUtil.m37974e("drivingTool", "deleteLocalFile " + kVar.f34934a + "type= " + kVar.f34936c);
        String str = kVar.f34934a;
        String str2 = kVar.f34936c;
        int i10 = str2 != null ? Integer.parseInt(str2) : 0;
        if (i10 == 4) {
            new File(kVar.f34935b).delete();
        } else {
            C7317d.m38476c(i10);
            new File(str.substring(0, str.length() - 4).concat(".index")).delete();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38443a(boolean z10) {
        h hVar = this.f34896a;
        if (hVar != null) {
            hVar.m38461a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m38444a(String str) {
        List<String> list;
        if (this.f34915t.equals("0") || (list = this.f34905j) == null) {
            return false;
        }
        return list.get(list.size() - 1).equals(str);
    }

    /* JADX INFO: renamed from: a */
    public void m38440a() throws Throwable {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a != null && C7257c0.m38017d(contextM20959a)) {
            C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, this.f34894H, 1408, 10000);
            i iVar = new i(null);
            iVar.f34932a = this.f34915t;
            c4538i.f21756m = iVar;
            CmdGeneralHttpRequestFunc.m20079a(c4538i, new d(c4538i));
            C4526b.m20057a().m20064a(c4538i);
            return;
        }
        m38436q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38416a(JSONObject jSONObject, String str) throws Throwable {
        if (jSONObject == null) {
            return;
        }
        LogUtil.m37974e("drivingTool", "parseIssueList jsonObj = " + jSONObject);
        try {
            if (jSONObject.getInt("errno") == 0) {
                if (TextUtils.isEmpty(str)) {
                    str = this.f34915t;
                }
                if (str.equals("1")) {
                    String string = jSONObject.getString("data");
                    this.f34899d.f34978d = string;
                    this.f34905j.add(string);
                } else if (str.equals("0")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("data");
                    this.f34905j.clear();
                    this.f34905j.add("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -");
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        String string2 = jSONArray.getString(i10);
                        if (i10 == 0) {
                            this.f34899d.f34978d = string2;
                        }
                        this.f34905j.add(string2);
                    }
                }
                m38438s();
            }
        } catch (Exception e10) {
            LogUtil.m37974e("drivingTool", e10.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38415a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            LogUtil.m37974e("drivingTool", "parseReliblePerson jsonObj = " + jSONObject);
            if (jSONObject.getInt("errno") != 0 || (jSONObject2 = jSONObject.getJSONObject("data")) == null) {
                return;
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("person_liable");
            Iterator<String> itKeys = jSONObject3.keys();
            this.f34906k.clear();
            this.f34909n.clear();
            this.f34910o.clear();
            this.f34906k.add("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject4 = (JSONObject) jSONObject3.get(next);
                Iterator<String> itKeys2 = jSONObject4.keys();
                ArrayList<String> arrayList = new ArrayList<>();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    String str = (String) jSONObject4.get(next2);
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(next2);
                    stringBuffer.append(SystemInfoUtil.COMMA);
                    stringBuffer.append(str);
                    arrayList.add(stringBuffer.toString());
                }
                this.f34910o.put(next, arrayList);
            }
            LogUtil.m37974e("dingbin", this.f34910o.toString());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38414a(String str, String str2, int i10) throws Throwable {
        m38413a(str, str2);
        this.f34895I.f34935b = str;
        new l(this, null).execute(str2);
    }

    /* JADX INFO: renamed from: a */
    public void m38441a(Context context) {
        boolean zM38017d = C7257c0.m38017d(context);
        C5412c.m26021a(C7366h.m38715a(), zM38017d ? 1 : 0, 10000, this.f34894H);
    }

    /* JADX INFO: renamed from: a */
    private void m38412a(FileOutputStream fileOutputStream, String str) throws IOException {
        if (!TextUtils.isEmpty(str)) {
            fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
        } else {
            fileOutputStream.write("null".getBytes(StandardCharsets.UTF_8));
        }
        fileOutputStream.write(m38434o());
    }

    /* JADX INFO: renamed from: a */
    public DialogC7323b m38439a(int i10) {
        Activity activityM20961b = C4665a.m20958c().m20961b();
        if (activityM20961b == null) {
            return null;
        }
        if (i10 == 4) {
            C7314a.m38401c().f34884a.clear();
            m38433n().f34893G = true;
        } else {
            m38433n().f34893G = false;
        }
        DialogC7323b dialogC7323b = new DialogC7323b(activityM20961b, i10);
        this.f34897b = dialogC7323b;
        dialogC7323b.setOnDismissListener(new g());
        this.f34897b.setCanceledOnTouchOutside(false);
        return this.f34897b;
    }
}
