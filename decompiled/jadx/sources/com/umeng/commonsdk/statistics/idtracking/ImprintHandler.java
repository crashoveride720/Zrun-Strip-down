package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11826ck;
import com.umeng.analytics.pro.C11832cq;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.InterfaceC11981d;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.umeng.commonsdk.statistics.proto.C11991d;
import com.umeng.commonsdk.statistics.proto.C11992e;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class ImprintHandler implements FileLockCallback {

    /* JADX INFO: renamed from: a */
    private static final String f68267a = "ImprintHandler";

    /* JADX INFO: renamed from: k */
    private static Context f68274k = null;

    /* JADX INFO: renamed from: l */
    private static FileLockUtil f68275l = null;

    /* JADX INFO: renamed from: m */
    private static final int f68276m = 0;

    /* JADX INFO: renamed from: n */
    private static final int f68277n = 1;

    /* JADX INFO: renamed from: e */
    private InterfaceC11981d f68280e;

    /* JADX INFO: renamed from: h */
    private C11964a f68281h = new C11964a();

    /* JADX INFO: renamed from: i */
    private C11991d f68282i = null;

    /* JADX INFO: renamed from: b */
    private static Object f68268b = new Object();

    /* JADX INFO: renamed from: c */
    private static final String f68269c = C11791bd.m64668b().m64671b(C11791bd.f66930c);

    /* JADX INFO: renamed from: d */
    private static final byte[] f68270d = "pbl0".getBytes();

    /* JADX INFO: renamed from: f */
    private static Map<String, ArrayList<UMImprintChangeCallback>> f68271f = new HashMap();

    /* JADX INFO: renamed from: g */
    private static Object f68272g = new Object();

    /* JADX INFO: renamed from: j */
    private static ImprintHandler f68273j = null;

    /* JADX INFO: renamed from: o */
    private static Map<String, UMImprintPreProcessCallback> f68278o = new HashMap();

    /* JADX INFO: renamed from: p */
    private static Object f68279p = new Object();

    private ImprintHandler(Context context) {
        f68274k = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    private C11991d m65646a(C11991d c11991d, C11991d c11991d2, Map<String, String> map) {
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        ArrayList<UMImprintChangeCallback> arrayList;
        if (c11991d2 == null) {
            return c11991d;
        }
        Map<String, C11992e> mapM65855c = c11991d.m65855c();
        for (Map.Entry<String, C11992e> entry : c11991d2.m65855c().entrySet()) {
            int i10 = 0;
            if (entry.getValue().m65891d()) {
                String key = entry.getKey();
                String str = entry.getValue().f68433a;
                synchronized (f68279p) {
                    try {
                        if (!TextUtils.isEmpty(key) && f68278o.containsKey(key) && (uMImprintPreProcessCallback = f68278o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str)) {
                            i10 = 1;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (i10 == 0) {
                    mapM65855c.put(entry.getKey(), entry.getValue());
                    synchronized (f68272g) {
                        try {
                            if (!TextUtils.isEmpty(key) && f68271f.containsKey(key) && f68271f.get(key) != null) {
                                map.put(key, str);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } else {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> merge: [" + key + "] should be ignored.");
                }
            } else {
                String key2 = entry.getKey();
                synchronized (f68272g) {
                    try {
                        if (!TextUtils.isEmpty(key2) && f68271f.containsKey(key2) && (arrayList = f68271f.get(key2)) != null) {
                            while (i10 < arrayList.size()) {
                                arrayList.get(i10).onImprintValueChanged(key2, null);
                                i10++;
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                mapM65855c.remove(key2);
                this.f68281h.m65667a(key2);
            }
        }
        c11991d.m65847a(c11991d2.m65859f());
        c11991d.m65848a(m65655a(c11991d));
        return c11991d;
    }

    /* JADX INFO: renamed from: c */
    private boolean m65651c(C11991d c11991d) {
        if (!c11991d.m65862i().equals(m65655a(c11991d))) {
            return false;
        }
        for (C11992e c11992e : c11991d.m65855c().values()) {
            String strM65895h = c11992e.m65895h();
            if (!TextUtils.isEmpty(strM65895h)) {
                byte[] bArrReverseHexString = DataHelper.reverseHexString(strM65895h);
                byte[] bArrM65659a = m65659a(c11992e);
                for (int i10 = 0; i10 < 4; i10++) {
                    if (bArrReverseHexString[i10] != bArrM65659a[i10]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private C11991d m65653e(C11991d c11991d) {
        ArrayList<UMImprintChangeCallback> arrayList;
        boolean z10;
        ArrayList<UMImprintChangeCallback> arrayList2;
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        Map<String, C11992e> mapM65855c = c11991d.m65855c();
        ArrayList<String> arrayList3 = new ArrayList(mapM65855c.size() / 2);
        Iterator<Map.Entry<String, C11992e>> it = mapM65855c.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, C11992e> next = it.next();
            if (next.getValue().m65891d()) {
                String key = next.getKey();
                String str = next.getValue().f68433a;
                synchronized (f68279p) {
                    try {
                        z10 = !TextUtils.isEmpty(key) && f68278o.containsKey(key) && (uMImprintPreProcessCallback = f68278o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z10) {
                    arrayList3.add(key);
                }
                synchronized (f68272g) {
                    try {
                        if (!TextUtils.isEmpty(key) && f68271f.containsKey(key) && (arrayList2 = f68271f.get(key)) != null) {
                            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                                arrayList2.get(i10).onImprintValueChanged(key, str);
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            } else {
                arrayList3.add(next.getKey());
            }
        }
        for (String str2 : arrayList3) {
            synchronized (f68272g) {
                try {
                    if (!TextUtils.isEmpty(str2) && f68271f.containsKey(str2) && (arrayList = f68271f.get(str2)) != null) {
                        for (int i11 = 0; i11 < arrayList.size(); i11++) {
                            arrayList.get(i11).onImprintValueChanged(str2, null);
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            mapM65855c.remove(str2);
        }
        return c11991d;
    }

    public static synchronized ImprintHandler getImprintService(Context context) {
        try {
            if (f68273j == null) {
                f68273j = new ImprintHandler(context);
                f68275l = new FileLockUtil();
                f68275l.doFileOperateion(new File(f68274k.getFilesDir(), f68269c), f68273j, 0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f68273j;
    }

    /* JADX INFO: renamed from: b */
    public void m65661b(C11991d c11991d) {
        boolean zM65649a;
        if (c11991d == null) {
            if (AnalyticsConstants.UM_DEBUG) {
                UMRTLog.m65378d(UMRTLog.RTLOG_TAG, "Imprint is null");
                return;
            }
            return;
        }
        if (!m65651c(c11991d)) {
            if (AnalyticsConstants.UM_DEBUG) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "Imprint is not valid");
                return;
            }
            return;
        }
        String str = AnalyticsConstants.f68222OS;
        HashMap map = new HashMap();
        synchronized (this) {
            try {
                C11991d c11991d2 = this.f68282i;
                C11991d c11991dM65652d = m65652d(c11991d);
                String strM65862i = null;
                String strM65862i2 = c11991d2 == null ? null : c11991d2.m65862i();
                C11991d c11991dM65653e = c11991d2 == null ? m65653e(c11991dM65652d) : m65646a(c11991d2, c11991dM65652d, map);
                this.f68282i = c11991dM65653e;
                if (c11991dM65653e != null) {
                    strM65862i = c11991dM65653e.m65862i();
                }
                zM65649a = m65649a(strM65862i2, strM65862i);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C11991d c11991d3 = this.f68282i;
        if (c11991d3 != null && !zM65649a) {
            this.f68281h.m65666a(c11991d3);
            InterfaceC11981d interfaceC11981d = this.f68280e;
            if (interfaceC11981d != null) {
                interfaceC11981d.onImprintChanged(this.f68281h);
            }
        }
        if (map.size() > 0) {
            synchronized (f68272g) {
                try {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(key) && f68271f.containsKey(key)) {
                            ULog.m65603i("--->>> target imprint key is: " + key + "; value is: " + value);
                            ArrayList<UMImprintChangeCallback> arrayList = f68271f.get(key);
                            if (arrayList != null) {
                                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                    arrayList.get(i10).onImprintValueChanged(key, value);
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m65663d() {
        if (this.f68282i == null || f68275l == null) {
            return;
        }
        File file = new File(f68274k.getFilesDir(), f68269c);
        if (!file.exists()) {
            try {
                try {
                    file.createNewFile();
                } catch (IOException e10) {
                    UMCrashManager.reportCrash(f68274k, e10);
                }
            } catch (IOException unused) {
                file.createNewFile();
            }
        }
        f68275l.doFileOperateion(file, f68273j, 1);
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i10) {
        if (i10 == 0) {
            f68273j.m65654e();
        } else if (i10 == 1) {
            f68273j.m65647a(file);
        }
        return true;
    }

    public void registImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        m65648a(str, uMImprintChangeCallback);
    }

    public void registPreProcessCallback(String str, UMImprintPreProcessCallback uMImprintPreProcessCallback) {
        if (TextUtils.isEmpty(str) || uMImprintPreProcessCallback == null) {
            return;
        }
        synchronized (f68279p) {
            try {
                if (f68278o.containsKey(str)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> key : " + str + " PreProcesser has registed!");
                } else {
                    f68278o.put(str, uMImprintPreProcessCallback);
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> registPreProcessCallback: key : " + str + " regist success.");
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(f68274k, th2);
            }
        }
    }

    public void unregistImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        m65650b(str, uMImprintChangeCallback);
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a */
    public static class C11964a {

        /* JADX INFO: renamed from: a */
        private Map<String, String> f68283a = new HashMap();

        public C11964a(C11991d c11991d) {
            m65666a(c11991d);
        }

        /* JADX INFO: renamed from: b */
        private synchronized void m65664b(C11991d c11991d) {
            C11992e c11992e;
            if (c11991d != null) {
                try {
                    if (c11991d.m65858e()) {
                        Map<String, C11992e> mapM65855c = c11991d.m65855c();
                        for (String str : mapM65855c.keySet()) {
                            if (!TextUtils.isEmpty(str) && (c11992e = mapM65855c.get(str)) != null) {
                                String strM65887b = c11992e.m65887b();
                                if (TextUtils.isEmpty(strM65887b)) {
                                    continue;
                                } else {
                                    this.f68283a.put(str, strM65887b);
                                    if (AnalyticsConstants.UM_DEBUG) {
                                        Log.i(ImprintHandler.f68267a, "imKey is " + str + ", imValue is " + strM65887b);
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public synchronized String m65665a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f68283a.size() > 0) {
                String str3 = this.f68283a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }

        public C11964a() {
        }

        /* JADX INFO: renamed from: a */
        public void m65666a(C11991d c11991d) {
            if (c11991d == null) {
                return;
            }
            m65664b(c11991d);
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m65667a(String str) {
            Map<String, String> map = this.f68283a;
            if (map != null && map.size() > 0 && !TextUtils.isEmpty(str) && this.f68283a.containsKey(str)) {
                this.f68283a.remove(str);
            }
        }
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str, Object obj) {
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    private C11991d m65652d(C11991d c11991d) {
        Map<String, C11992e> mapM65855c = c11991d.m65855c();
        if (mapM65855c.containsKey(C11807bt.f67098f)) {
            mapM65855c.remove(C11807bt.f67098f);
            this.f68281h.m65667a(C11807bt.f67098f);
            c11991d.m65847a(c11991d.m65859f());
            c11991d.m65848a(m65655a(c11991d));
        }
        return c11991d;
    }

    /* JADX INFO: renamed from: c */
    public C11964a m65662c() {
        return this.f68281h;
    }

    /* JADX INFO: renamed from: b */
    private static void m65650b(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        synchronized (f68272g) {
            try {
                if (f68271f.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f68271f.get(str);
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        ULog.m65603i("--->>> removeCallback: before remove: callbacks size is: " + size);
                        for (int i10 = 0; i10 < size; i10++) {
                            if (uMImprintChangeCallback == arrayList.get(i10)) {
                                ULog.m65603i("--->>> removeCallback: remove index " + i10);
                                arrayList.remove(i10);
                                break;
                            }
                        }
                        ULog.m65603i("--->>> removeCallback: after remove: callbacks size is: " + arrayList.size());
                        if (arrayList.size() == 0) {
                            ULog.m65603i("--->>> removeCallback: remove key from map: key = " + str);
                            f68271f.remove(str);
                        }
                    }
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(f68274k, th2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized C11991d m65660b() {
        return this.f68282i;
    }

    /* JADX INFO: renamed from: e */
    private void m65654e() {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th2;
        File filesDir = f68274k.getFilesDir();
        String str = f68269c;
        File file = new File(filesDir, str);
        synchronized (f68268b) {
            if (file.exists()) {
                byte[] streamToByteArray = null;
                try {
                    fileInputStreamOpenFileInput = f68274k.openFileInput(str);
                    try {
                        try {
                            streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput);
                        } catch (Exception e10) {
                            e = e10;
                            e.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        HelperUtils.safeClose(fileInputStreamOpenFileInput);
                        throw th2;
                    }
                } catch (Exception e11) {
                    e = e11;
                    fileInputStreamOpenFileInput = null;
                } catch (Throwable th4) {
                    fileInputStreamOpenFileInput = null;
                    th2 = th4;
                    HelperUtils.safeClose(fileInputStreamOpenFileInput);
                    throw th2;
                }
                HelperUtils.safeClose(fileInputStreamOpenFileInput);
                if (streamToByteArray != null) {
                    try {
                        C11991d c11991d = new C11991d();
                        new C11826ck().m64893a(c11991d, streamToByteArray);
                        this.f68282i = c11991d;
                        this.f68281h.m65666a(c11991d);
                        this.f68282i = m65652d(this.f68282i);
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65657a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (f68279p) {
            try {
                if (!f68278o.containsKey(str)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: can't find [" + str + "], pls regist first.");
                } else {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: unregist [" + str + "] success.");
                    f68271f.remove(str);
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(f68274k, th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65656a(InterfaceC11981d interfaceC11981d) {
        this.f68280e = interfaceC11981d;
    }

    /* JADX INFO: renamed from: a */
    public String m65655a(C11991d c11991d) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : new TreeMap(c11991d.m65855c()).entrySet()) {
            sb2.append((String) entry.getKey());
            if (((C11992e) entry.getValue()).m65891d()) {
                sb2.append(((C11992e) entry.getValue()).m65887b());
            }
        }
        sb2.append(c11991d.f68415b);
        return HelperUtils.MD5(sb2.toString()).toLowerCase(Locale.US);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m65659a(C11992e c11992e) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(null);
        byteBufferAllocate.putLong(c11992e.m65892e());
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArr = f68270d;
        byte[] bArr2 = new byte[4];
        for (int i10 = 0; i10 < 4; i10++) {
            bArr2[i10] = (byte) (bArrArray[i10] ^ bArr[i10]);
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m65658a() {
        try {
            synchronized (this) {
                try {
                    C11991d c11991d = this.f68282i;
                    if (c11991d == null) {
                        return null;
                    }
                    if (c11991d.m65852b() <= 0) {
                        return null;
                    }
                    return new C11832cq().m64905a(this.f68282i);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            UMCrashManager.reportCrash(f68274k, th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m65649a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    /* JADX INFO: renamed from: a */
    private static void m65648a(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        synchronized (f68272g) {
            try {
                int i10 = 0;
                if (f68271f.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f68271f.get(str);
                    int size = arrayList.size();
                    ULog.m65603i("--->>> addCallback: before add: callbacks size is: " + size);
                    while (i10 < size) {
                        if (uMImprintChangeCallback == arrayList.get(i10)) {
                            ULog.m65603i("--->>> addCallback: callback has exist, just exit");
                            return;
                        }
                        i10++;
                    }
                    arrayList.add(uMImprintChangeCallback);
                    ULog.m65603i("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
                } else {
                    ArrayList<UMImprintChangeCallback> arrayList2 = new ArrayList<>();
                    int size2 = arrayList2.size();
                    ULog.m65603i("--->>> addCallback: before add: callbacks size is: " + size2);
                    while (i10 < size2) {
                        if (uMImprintChangeCallback == arrayList2.get(i10)) {
                            ULog.m65603i("--->>> addCallback: callback has exist, just exit");
                            return;
                        }
                        i10++;
                    }
                    arrayList2.add(uMImprintChangeCallback);
                    ULog.m65603i("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                    f68271f.put(str, arrayList2);
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(f68274k, th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65647a(File file) {
        if (this.f68282i == null) {
            return;
        }
        try {
            synchronized (f68268b) {
                try {
                    byte[] bArrM64905a = new C11832cq().m64905a(this.f68282i);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(bArrM64905a);
                        fileOutputStream.flush();
                        HelperUtils.safeClose(fileOutputStream);
                    } catch (Throwable th2) {
                        HelperUtils.safeClose(fileOutputStream);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
