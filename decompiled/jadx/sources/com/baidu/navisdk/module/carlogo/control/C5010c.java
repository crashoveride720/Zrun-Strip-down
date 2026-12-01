package com.baidu.navisdk.module.carlogo.control;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.module.carlogo.C5007a;
import com.baidu.navisdk.module.carlogo.datas.C5012a;
import com.baidu.navisdk.module.carlogo.datas.C5013b;
import com.baidu.navisdk.module.carlogo.datas.C5014c;
import com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5016a;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ZipUtils;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p055ar.C2923a0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5010c {

    /* JADX INFO: renamed from: a */
    private ArrayList<C5014c> f23927a;

    /* JADX INFO: renamed from: b */
    private InterfaceC5016a f23928b;

    /* JADX INFO: renamed from: c */
    private boolean f23929c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5022e f23930d;

    /* JADX INFO: renamed from: e */
    private ConcurrentHashMap<String, C5013b> f23931e;

    /* JADX INFO: renamed from: f */
    private final Object f23932f;

    /* JADX INFO: renamed from: g */
    private ConcurrentHashMap<String, C5013b> f23933g;

    /* JADX INFO: renamed from: h */
    private final Object f23934h;

    /* JADX INFO: renamed from: i */
    private int f23935i;

    /* JADX INFO: renamed from: j */
    private AbstractC7421f f23936j;

    /* JADX INFO: renamed from: k */
    private InterfaceC5021d f23937k;

    /* JADX INFO: renamed from: l */
    private boolean f23938l;

    /* JADX INFO: renamed from: m */
    private int f23939m;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.c$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C5010c.this.f23930d != null) {
                C5010c.this.f23930d.mo22952a(null);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.c$b */
    public class b implements InterfaceC5022e {
        public b() {
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e
        /* JADX INFO: renamed from: a */
        public void mo22952a(String str) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "request3DList.onSuccess responseStr = " + str);
            }
            boolean zM22984c = C5010c.this.m22984c(str);
            C5010c.this.f23929c = false;
            if (C5010c.this.f23930d != null) {
                C5010c c5010c = C5010c.this;
                if (zM22984c) {
                    c5010c.f23930d.mo22952a(null);
                } else {
                    c5010c.f23930d.onFailed();
                }
            }
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e
        public void onFailed() {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "request3DList.onFailed: ");
            }
            C5010c.this.f23929c = false;
            if (C5010c.this.f23930d != null) {
                C5010c.this.f23930d.onFailed();
            }
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e
        public void onStart() {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "request3DList.onStart: ");
            }
            if (C5010c.this.f23930d != null) {
                C5010c.this.f23930d.onStart();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.c$d */
    public class d extends AbstractC7421f<String, String> {
        public d(String str, String str2) {
            super(str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5013b c5013b;
            C5013b c5013b2;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "mainThread download zip failed.execute: ");
            }
            C5010c.this.m22971a(2, (String) this.inData);
            if (C5010c.this.f23933g != null) {
                c5013b = (C5013b) C5010c.this.f23933g.remove(this.inData);
                if (enumC7268i.m38120d()) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "mainThread download zip failed.execute otherRequest: " + c5013b);
                }
                if (c5013b != null) {
                    c5013b.f23975b.mo22940a((String) this.inData);
                }
            } else {
                c5013b = null;
            }
            if (C5010c.this.f23931e != null && (c5013b2 = (C5013b) C5010c.this.f23931e.remove(this.inData)) != null && !c5013b2.equals(c5013b)) {
                c5013b2.f23975b.mo22940a((String) this.inData);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.c$e */
    public class e extends AbstractC7421f<Boolean, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23946a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f23947b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Boolean bool, String str2, String str3) {
            super(str, bool);
            this.f23946a = str2;
            this.f23947b = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5013b c5013b;
            boolean zBooleanValue = ((Boolean) this.inData).booleanValue();
            C5010c c5010c = C5010c.this;
            if (zBooleanValue) {
                c5010c.m22969a(this.f23946a, this.f23947b);
            } else {
                c5010c.m22971a(2, this.f23946a);
            }
            if (C5010c.this.f23933g != null) {
                c5013b = (C5013b) C5010c.this.f23933g.remove(this.f23946a);
                if (EnumC7268i.PRO_NAV.m38120d()) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "mainThread zip onSuccess.execute otherRequest: " + c5013b);
                }
                if (c5013b != null) {
                    boolean zBooleanValue2 = ((Boolean) this.inData).booleanValue();
                    InterfaceC5021d interfaceC5021d = c5013b.f23975b;
                    if (zBooleanValue2) {
                        interfaceC5021d.mo22941a(this.f23946a, this.f23947b);
                    } else {
                        interfaceC5021d.mo22940a(this.f23946a);
                    }
                }
            } else {
                c5013b = null;
            }
            if (C5010c.this.f23931e != null) {
                C5013b c5013b2 = (C5013b) C5010c.this.f23931e.remove(this.f23946a);
                if (EnumC7268i.PRO_NAV.m38120d()) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "mainThread zip onSuccess.execute: " + this.inData);
                }
                if (c5013b2 != null && !c5013b2.equals(c5013b)) {
                    boolean zBooleanValue3 = ((Boolean) this.inData).booleanValue();
                    InterfaceC5021d interfaceC5021d2 = c5013b2.f23975b;
                    if (zBooleanValue3) {
                        interfaceC5021d2.mo22941a(this.f23946a, this.f23947b);
                    } else {
                        interfaceC5021d2.mo22940a(this.f23946a);
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.c$f */
    public class f extends AbstractC7421f<Integer, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23949a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f23950b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Integer num, String str2, int i10) {
            super(str, num);
            this.f23949a = str2;
            this.f23950b = i10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5013b c5013b;
            C5013b c5013b2;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "mainThread zip onProgress.execute: " + this.inData);
            }
            if (C5010c.this.f23933g != null) {
                c5013b = (C5013b) C5010c.this.f23933g.get(this.f23949a);
                if (enumC7268i.m38120d()) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "mainThread zip onProgress.execute otherRequest: " + c5013b);
                }
                if (c5013b != null && c5013b.f23974a) {
                    c5013b.f23975b.mo22938a(this.f23950b, this.f23949a);
                }
            } else {
                c5013b = null;
            }
            if (C5010c.this.f23931e != null && (c5013b2 = (C5013b) C5010c.this.f23931e.get(this.f23949a)) != null && c5013b2.f23974a && !c5013b2.equals(c5013b)) {
                c5013b2.f23975b.mo22938a(((Integer) this.inData).intValue(), this.f23949a);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.c$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        private static C5010c f23952a = new C5010c(null);
    }

    private C5010c() {
        this.f23929c = false;
        this.f23932f = new Object();
        this.f23934h = new Object();
        this.f23935i = -1;
        this.f23938l = false;
        this.f23939m = -1;
        this.f23928b = new C5009b();
    }

    /* JADX INFO: renamed from: a */
    private void m22968a(File file, String str, boolean z10) throws IOException {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "unzip " + file + " " + str + SystemInfoUtil.COMMA + z10);
        }
        if (file == null || TextUtils.isEmpty(str)) {
            if (enumC7268i.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "unzipPart : path or partName is null");
            }
            C2923a0.m12816a("unzipPart : path or partName is null");
            return;
        }
        ZipFile zipFile = new ZipFile(file);
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (!zipEntryNextElement.isDirectory() && !zipEntryNextElement.getName().contains("../")) {
                String name = zipEntryNextElement.getName();
                if (!name.contains("__MACOSX") && !name.contains(".DS_Store")) {
                    if (z10 && name.contains(WatchConstant.FAT_FS_ROOT)) {
                        String[] strArrSplit = name.split(WatchConstant.FAT_FS_ROOT);
                        name = strArrSplit[strArrSplit.length - 1];
                    }
                    if (!name.startsWith(".")) {
                        ZipUtils.writeToFile(new File(str, name), zipFile.getInputStream(zipEntryNextElement));
                    }
                }
            }
        }
        zipFile.close();
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length == 1 && fileArrListFiles[0].isDirectory() && C7294v.m38313a(fileArrListFiles[0].getAbsolutePath(), str)) {
            try {
                C7294v.m38311a(fileArrListFiles[0]);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m22976b(int i10, String str) {
        ConcurrentHashMap<String, C5013b> concurrentHashMap = this.f23931e;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "handlerDownloadZipProgress mAllDownloadZipRequestMap == null OR empty ");
                return;
            }
            return;
        }
        C5013b c5013b = this.f23931e.get(str);
        if (c5013b == null) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "handlerDownloadZipProgress request == null");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "handlerDownloadZipProgress: " + c5013b + "; progress:" + i10);
        }
        if (c5013b.f23974a) {
            if (i10 - c5013b.f23976c >= 9 || i10 >= 100) {
                c5013b.f23976c = i10;
                C7418c.m39119a().mo18732a((AbstractC7421f) new f("download3DZipProgress", Integer.valueOf(i10), str, i10), new C7420e(2, 0));
            } else if (enumC7268i.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "handlerDownloadZipProgress progress - request.currentProgress < 7");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m22984c(String str) {
        ArrayList<C5014c> arrayList;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "parse3DListData: " + str);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("errno", -1);
            if (iOptInt != 0) {
                if (enumC7268i.m38120d()) {
                    LogUtil.m37974e("BN3DDataManager", "parse3DListData errno:" + iOptInt + ", errmsg:" + jSONObject.optString("errmsg", ""));
                }
                return false;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                if (enumC7268i.m38120d()) {
                    LogUtil.m37974e("BN3DDataManager", "parse3DListData dataJson == null");
                }
                return false;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
            if (jSONArrayOptJSONArray == null) {
                if (enumC7268i.m38120d()) {
                    LogUtil.m37974e("BN3DDataManager", "parse3DListData listJson == null");
                }
                return false;
            }
            int length = jSONArrayOptJSONArray.length();
            ArrayList<C5014c> arrayList2 = this.f23927a;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                this.f23927a = new ArrayList<>(length);
            }
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                if (jSONObject2 != null) {
                    C5014c c5014c = new C5014c();
                    if (c5014c.m23024a(jSONObject2, false) && c5014c.m23036d() && (arrayList = this.f23927a) != null) {
                        arrayList.add(c5014c);
                        if (c5014c.f23987f) {
                            this.f23935i = c5014c.f23982a;
                        }
                    }
                }
            }
            ArrayList<C5014c> arrayList3 = this.f23927a;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (!EnumC7268i.PRO_NAV.m38120d()) {
                    return true;
                }
                LogUtil.m37974e("BN3DDataManager", "parse3DListData: " + Arrays.toString(this.f23927a.toArray()));
                return true;
            }
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "parse3DListData end m3DModelList is empty ");
            }
            return false;
        } catch (JSONException e10) {
            e10.printStackTrace();
            LogUtil.printCallStack();
            LogUtil.m37974e("BN3DDataManager", "parse3DListData: " + e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private String m22985d(int i10) {
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "getFilePathSaveKey: " + i10);
        }
        return String.format(Locale.getDefault(), "bn_3d_carlogo_path_%d", Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: e */
    private void m22987e() {
        if (this.f23933g == null) {
            synchronized (this.f23934h) {
                try {
                    if (this.f23933g == null) {
                        this.f23933g = new ConcurrentHashMap<>(2);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m22988f() {
        if (this.f23936j != null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f23936j, true);
            this.f23936j = null;
        }
        this.f23930d = null;
        ConcurrentHashMap<String, C5013b> concurrentHashMap = this.f23931e;
        if (concurrentHashMap != null) {
            if (concurrentHashMap.isEmpty()) {
                this.f23931e = null;
                return;
            }
            if (this.f23937k == null) {
                this.f23937k = new g(this);
            }
            Iterator<String> it = this.f23931e.keySet().iterator();
            while (it.hasNext()) {
                C5013b c5013b = this.f23931e.get(it.next());
                if (c5013b != null) {
                    c5013b.f23975b = this.f23937k;
                    c5013b.f23974a = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.c$g */
    public class g implements InterfaceC5021d {
        public g(C5010c c5010c) {
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22940a(String str) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "removeAllDownloadListener.onFailed: " + str);
            }
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22941a(String str, String str2) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "removeAllDownloadListener.onSuccess: " + str);
            }
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22938a(int i10, String str) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "removeAllDownloadListener.onProgress: " + str);
            }
        }
    }

    public /* synthetic */ C5010c(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.c$c */
    public class c implements InterfaceC5021d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23942a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f23943b;

        public c(int i10, boolean z10) {
            this.f23942a = i10;
            this.f23943b = z10;
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22941a(String str, String str2) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "downloadZipFile.onSuccess: " + str + ", filePath:" + str2);
            }
            C5010c.this.m22970a(str, str2, this.f23942a, this.f23943b);
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22940a(String str) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "downloadZipFile.onFailure: " + str);
            }
            C5010c.this.m22978b(str);
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22938a(int i10, String str) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "downloadZipFile.onProgress: " + i10 + ", url:" + str);
            }
            C5010c.this.m22976b(i10, str);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m22986d() {
        if (this.f23931e == null) {
            ArrayList<C5014c> arrayList = this.f23927a;
            int size = arrayList != null ? arrayList.size() : 8;
            synchronized (this.f23932f) {
                try {
                    if (this.f23931e == null) {
                        this.f23931e = new ConcurrentHashMap<>(size);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23003b(int i10, String str, InterfaceC5021d interfaceC5021d, boolean z10, int i11) {
        m22993a(i10, str, interfaceC5021d, z10, i11, true);
    }

    /* JADX INFO: renamed from: b */
    public void m23004b(int i10, String str, InterfaceC5021d interfaceC5021d, boolean z10, int i11, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "downloadZipFromOthers id:" + i10 + ", url:" + str + SystemInfoUtil.COMMA + z11);
        }
        String strM22923d = C5007a.m22923d(str, "");
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BN3DDataManager", "downloadZipFromOthers:" + strM22923d);
        }
        if (TextUtils.isEmpty(strM22923d)) {
            m22993a(i10, str, interfaceC5021d, z10, i11, z11);
        } else if (interfaceC5021d != null) {
            interfaceC5021d.mo22941a(str, strM22923d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m22978b(String str) {
        C7418c.m39119a().mo18732a((AbstractC7421f) new d("download3DZipFile.failed", str), new C7420e(2, 0));
    }

    /* JADX INFO: renamed from: b */
    public int m23001b() {
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "getCurrentPosition mCurrentSelectedCarLogoId: " + this.f23935i);
        }
        ArrayList<C5014c> arrayList = this.f23927a;
        if (arrayList == null || arrayList.isEmpty() || this.f23935i < 0) {
            return 0;
        }
        for (int i10 = 0; i10 < this.f23927a.size(); i10++) {
            C5014c c5014c = this.f23927a.get(i10);
            if (c5014c != null && c5014c.f23982a == this.f23935i) {
                return i10;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public void m23002b(int i10) {
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "setCurrentCarLogoId mCurrentSelectedCarLogoId:" + this.f23935i + ", id:" + i10);
        }
        this.f23935i = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m22996a(InterfaceC5022e interfaceC5022e, int i10) {
        ArrayList<C5014c> arrayList;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "request3DList: " + i10 + ", lastVehicle:" + this.f23939m);
        }
        if (this.f23939m != i10 && (arrayList = this.f23927a) != null) {
            arrayList.clear();
        }
        this.f23939m = i10;
        this.f23930d = interfaceC5022e;
        if (this.f23929c) {
            if (enumC7268i.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "request3DList 正在加载中");
                return;
            }
            return;
        }
        ArrayList<C5014c> arrayList2 = this.f23927a;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            InterfaceC5022e interfaceC5022e2 = this.f23930d;
            if (interfaceC5022e2 != null) {
                interfaceC5022e2.onStart();
            }
            this.f23936j = new a("request3DList-".concat(C5010c.class.getSimpleName()), null);
            C7418c.m39119a().mo39124a(this.f23936j, new C7420e(99, 0), 1000L);
            return;
        }
        this.f23929c = true;
        this.f23928b.mo22962a(C7326b.m38528d().m38534b("carLogo3DList"), new b(), i10);
    }

    /* JADX INFO: renamed from: a */
    public void m22992a(int i10, String str, InterfaceC5021d interfaceC5021d, boolean z10, int i11) {
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "downloadZipFileFrom3DPanel id:" + i10 + ", url:" + str);
        }
        m22972a(i10, str, new C5013b(z10, i11, interfaceC5021d, str), true);
    }

    /* JADX INFO: renamed from: a */
    public void m22993a(int i10, String str, InterfaceC5021d interfaceC5021d, boolean z10, int i11, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "downloadZipFromOthers id:" + i10 + ", url:" + str + SystemInfoUtil.COMMA + z11);
        }
        m22987e();
        this.f23933g.put(str, new C5013b(z10, i11, interfaceC5021d, str));
        boolean zM22972a = m22972a(i10, str, new C5013b(z10, i11, interfaceC5021d, str), z11);
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "downloadZipFromOthers: " + zM22972a);
        }
        if (zM22972a) {
            return;
        }
        this.f23933g.remove(str);
    }

    /* JADX INFO: renamed from: a */
    private boolean m22972a(int i10, String str, C5013b c5013b, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "downloadZipFile id:" + i10 + ", url:" + str);
        }
        if (TextUtils.isEmpty(str)) {
            if (c5013b != null) {
                c5013b.f23975b.mo22940a(str);
            }
            return false;
        }
        String strM22917a = C5007a.m22917a(str, "");
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "downloadZipFile createCacheFilePath:" + strM22917a);
        }
        if (TextUtils.isEmpty(strM22917a)) {
            if (c5013b != null) {
                c5013b.f23975b.mo22940a(str);
            }
            return false;
        }
        m22986d();
        boolean zContainsKey = this.f23931e.containsKey(str);
        ConcurrentHashMap<String, C5013b> concurrentHashMap = this.f23931e;
        if (zContainsKey) {
            concurrentHashMap.put(str, c5013b);
            return true;
        }
        concurrentHashMap.put(str, c5013b);
        m22971a(3, str);
        this.f23928b.mo22961a(str, new c(i10, z10), strM22917a);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22970a(String str, String str2, int i10, boolean z10) {
        boolean z11;
        ConcurrentHashMap<String, C5013b> concurrentHashMap = this.f23931e;
        if ((concurrentHashMap != null ? concurrentHashMap.get(str) : null) == null) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "onSuccess fileListener == null, url: " + str);
            }
            try {
                C7294v.m38315b(str2);
                return;
            } catch (Exception e10) {
                e10.printStackTrace();
                LogUtil.printCallStack();
                return;
            }
        }
        m22982c(i10);
        String strM22921b = C5007a.m22921b(str2, "");
        try {
            m22968a(new File(str2), strM22921b, z10);
            z11 = true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            LogUtil.printCallStack();
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "asyncDownload3DZipFile unzip exception:" + th2);
            }
            z11 = false;
        }
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "downloadZipFile onSuccess isUnzipSuccess: " + z11);
        }
        if (!z11) {
            try {
                C7294v.m38315b(strM22921b);
            } catch (IOException e11) {
                e11.printStackTrace();
                if (EnumC7268i.PRO_NAV.m38120d()) {
                    LogUtil.m37974e("BN3DDataManager", "asyncDownload3DZipFile delete file failed");
                }
            }
        } else {
            m22983c(i10, strM22921b);
        }
        EnumC7268i.PRO_NAV.m38120d();
        try {
            C7294v.m38315b(str2);
        } catch (Exception e12) {
            e12.printStackTrace();
            LogUtil.printCallStack();
        }
        C7418c.m39119a().mo18732a((AbstractC7421f) new e("download3dZipSuccess", Boolean.valueOf(z11), str, strM22921b), new C7420e(2, 0));
    }

    /* JADX INFO: renamed from: c */
    public static C5010c m22980c() {
        return h.f23952a;
    }

    /* JADX INFO: renamed from: c */
    private void m22982c(int i10) {
        String str = BNSettingManager.get3DCarLogoFilePath(m22985d(i10), null);
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "deleteOldFile: " + i10 + ", oldPath:" + str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C7294v.m38315b(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "deleteOldFile: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m22983c(int i10, String str) {
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "saveCarLogoFilePath: " + i10 + ", filePath:" + str);
        }
        BNSettingManager.set3DCarLogoFilePath(m22985d(i10), str);
    }

    /* JADX INFO: renamed from: a */
    public boolean m23000a(C5014c c5014c) {
        boolean zMo22963a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "cancelDownload: " + c5014c);
        }
        if (c5014c == null || c5014c.m23027g()) {
            return false;
        }
        InterfaceC5016a interfaceC5016a = this.f23928b;
        if (interfaceC5016a != null) {
            c5014c.f23980p = 4;
            zMo22963a = interfaceC5016a.mo22963a(c5014c.f23990i, null);
        } else {
            zMo22963a = false;
        }
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "cancelDownload result: " + zMo22963a);
        }
        if (zMo22963a) {
            ConcurrentHashMap<String, C5013b> concurrentHashMap = this.f23931e;
            if (concurrentHashMap != null) {
                concurrentHashMap.remove(c5014c.f23990i);
            }
            ConcurrentHashMap<String, C5013b> concurrentHashMap2 = this.f23933g;
            if (concurrentHashMap2 != null) {
                concurrentHashMap2.remove(c5014c.f23990i);
            }
            String strM22923d = C5007a.m22923d(c5014c.f23990i, "");
            if (!TextUtils.isEmpty(strM22923d)) {
                try {
                    C7294v.m38315b(strM22923d);
                } catch (Exception e10) {
                    e10.printStackTrace();
                    if (EnumC7268i.PRO_NAV.m38120d()) {
                        LogUtil.m37974e("BN3DDataManager", "cancelDownload del file exception: " + e10.toString());
                    }
                }
                if (EnumC7268i.PRO_NAV.m38120d()) {
                    LogUtil.m37974e("BN3DDataManager", "cancelDownload del file success: ");
                }
            }
            c5014c.f23981q = 0;
            c5014c.f23980p = 2;
            return zMo22963a;
        }
        if (c5014c.f23980p == 4) {
            c5014c.f23980p = 3;
        }
        return zMo22963a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22969a(String str, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "update3DModel url: " + str + ", unzipFilePath:" + str2);
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        ArrayList<C5014c> arrayList = this.f23927a;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (enumC7268i.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "update3DModel: " + Arrays.toString(this.f23927a.toArray()));
            }
            for (C5014c c5014c : this.f23927a) {
                if (c5014c != null && str.equals(c5014c.f23990i)) {
                    c5014c.f23980p = 1;
                    c5014c.f23979o = str2;
                    c5014c.m23030j();
                    return;
                }
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "update3DModel m3DModelList is empty: ");
        }
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C5014c> m22991a() {
        return this.f23927a;
    }

    /* JADX INFO: renamed from: a */
    public C5014c m22989a(int i10) {
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "get3DModelById: " + i10);
        }
        ArrayList<C5014c> arrayList = this.f23927a;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (C5014c c5014c : this.f23927a) {
                if (c5014c != null && c5014c.f23982a == i10) {
                    return c5014c;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C5014c m22990a(String str) {
        ArrayList<C5014c> arrayList;
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "get3DModelByZipUrl: " + str);
        }
        if (!TextUtils.isEmpty(str) && (arrayList = this.f23927a) != null && !arrayList.isEmpty()) {
            for (C5014c c5014c : this.f23927a) {
                if (c5014c != null && str.equals(c5014c.f23990i)) {
                    return c5014c;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22999a(C5012a c5012a, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "changeColorUserClick: " + c5012a + ", id:" + i10);
        }
        ArrayList<C5014c> arrayList = this.f23927a;
        if (arrayList == null || arrayList.isEmpty()) {
            if (enumC7268i.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "changeColorUserClick m3DModelList == null ");
            }
            return false;
        }
        if (c5012a == null) {
            if (enumC7268i.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "changeColorUserClick gifModel == null");
            }
            return false;
        }
        for (C5014c c5014c : this.f23927a) {
            if (c5014c.f23982a == i10) {
                c5014c.f23978n = c5012a.f23971c;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m22994a(C5014c c5014c, Context context) {
        InterfaceC5016a interfaceC5016a;
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "setUsedColorAndCarLogoToServer: " + c5014c);
        }
        if (c5014c == null) {
            return;
        }
        ArrayList<C5014c> arrayList = this.f23927a;
        if (arrayList != null) {
            for (C5014c c5014c2 : arrayList) {
                if (c5014c2 != null) {
                    if (c5014c2.f23982a == c5014c.f23982a) {
                        c5014c2.f23978n = c5014c.f23978n;
                        c5014c2.f23988g = c5014c.m23026f();
                        c5014c2.f23987f = true;
                    } else if (c5014c2.f23987f) {
                        c5014c2.f23987f = false;
                        c5014c2.f23988g = null;
                    }
                }
            }
        }
        if (C7259d0.m38034b(context) && (interfaceC5016a = this.f23928b) != null) {
            interfaceC5016a.mo22959a(C7326b.m38528d().m38534b("carLogoSet"), c5014c.f23982a, c5014c.m23026f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m22971a(int i10, String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "changeDownloadStatus: " + i10 + ", url:" + str);
        }
        ArrayList<C5014c> arrayList = this.f23927a;
        if (arrayList == null) {
            if (enumC7268i.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "changeDownloadStatus: m3DModelList == null");
            }
            return false;
        }
        for (C5014c c5014c : arrayList) {
            if (c5014c != null && str.equals(c5014c.f23990i)) {
                c5014c.f23980p = i10;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m22995a(InterfaceC5021d interfaceC5021d, boolean z10) {
        C5013b c5013b;
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "recoverPanelDownloadListener: " + interfaceC5021d);
        }
        ConcurrentHashMap<String, C5013b> concurrentHashMap = this.f23931e;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return;
        }
        for (String str : this.f23931e.keySet()) {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("BN3DDataManager", "recoverPanelDownloadListener: key:" + str);
            }
            if (m22971a(3, str) && (c5013b = this.f23931e.get(str)) != null) {
                c5013b.f23975b = interfaceC5021d;
                c5013b.f23974a = z10;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m22998a(Context context) {
        boolean z10 = (this.f23938l || C7257c0.m38015b(context, 1)) ? false : true;
        if (z10) {
            this.f23938l = true;
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public void m22997a(boolean z10) {
        this.f23929c = false;
        this.f23930d = null;
        this.f23939m = -1;
        this.f23935i = -1;
        ArrayList<C5014c> arrayList = this.f23927a;
        if (arrayList != null) {
            arrayList.clear();
            this.f23927a = null;
        }
        m22988f();
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("BN3DDataManager", "onDestroy: " + z10);
        }
    }
}
