package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.List;
import p362h6.C14161g;
import p362h6.C14170p;
import p362h6.InterfaceC14162h;
import p362h6.InterfaceC14165k;
import p362h6.InterfaceC14171q;
import p362h6.InterfaceC14174t;
import p748y5.AbstractC20542j;
import p774z5.C21081i;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* JADX INFO: renamed from: g */
    public static final String f6138g = AbstractC20542j.m96938f("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX INFO: renamed from: a */
    public static String m6934a(C14170p c14170p, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", c14170p.f78223a, c14170p.f78225c, num, c14170p.f78224b.name(), str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static String m6935c(InterfaceC14165k interfaceC14165k, InterfaceC14174t interfaceC14174t, InterfaceC14162h interfaceC14162h, List<C14170p> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        for (C14170p c14170p : list) {
            C14161g c14161gMo74549a = interfaceC14162h.mo74549a(c14170p.f78223a);
            sb2.append(m6934a(c14170p, TextUtils.join(SystemInfoUtil.COMMA, interfaceC14165k.mo74554a(c14170p.f78223a)), c14161gMo74549a != null ? Integer.valueOf(c14161gMo74549a.f78201b) : null, TextUtils.join(SystemInfoUtil.COMMA, interfaceC14174t.mo74589a(c14170p.f78223a))));
        }
        return sb2.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.AbstractC1281a doWork() {
        WorkDatabase workDatabaseM98470o = C21081i.m98462k(getApplicationContext()).m98470o();
        InterfaceC14171q interfaceC14171qMo6857n = workDatabaseM98470o.mo6857n();
        InterfaceC14165k interfaceC14165kMo6855l = workDatabaseM98470o.mo6855l();
        InterfaceC14174t interfaceC14174tMo6858o = workDatabaseM98470o.mo6858o();
        InterfaceC14162h interfaceC14162hMo6854k = workDatabaseM98470o.mo6854k();
        List<C14170p> listMo74569c = interfaceC14171qMo6857n.mo74569c(System.currentTimeMillis() - 86400000);
        List<C14170p> listMo74583q = interfaceC14171qMo6857n.mo74583q();
        List<C14170p> listMo74577k = interfaceC14171qMo6857n.mo74577k(200);
        if (listMo74569c != null && !listMo74569c.isEmpty()) {
            AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
            String str = f6138g;
            abstractC20542jM96936c.mo96941d(str, "Recently completed work:\n\n", new Throwable[0]);
            AbstractC20542j.m96936c().mo96941d(str, m6935c(interfaceC14165kMo6855l, interfaceC14174tMo6858o, interfaceC14162hMo6854k, listMo74569c), new Throwable[0]);
        }
        if (listMo74583q != null && !listMo74583q.isEmpty()) {
            AbstractC20542j abstractC20542jM96936c2 = AbstractC20542j.m96936c();
            String str2 = f6138g;
            abstractC20542jM96936c2.mo96941d(str2, "Running work:\n\n", new Throwable[0]);
            AbstractC20542j.m96936c().mo96941d(str2, m6935c(interfaceC14165kMo6855l, interfaceC14174tMo6858o, interfaceC14162hMo6854k, listMo74583q), new Throwable[0]);
        }
        if (listMo74577k != null && !listMo74577k.isEmpty()) {
            AbstractC20542j abstractC20542jM96936c3 = AbstractC20542j.m96936c();
            String str3 = f6138g;
            abstractC20542jM96936c3.mo96941d(str3, "Enqueued work:\n\n", new Throwable[0]);
            AbstractC20542j.m96936c().mo96941d(str3, m6935c(interfaceC14165kMo6855l, interfaceC14174tMo6858o, interfaceC14162hMo6854k, listMo74577k), new Throwable[0]);
        }
        return ListenableWorker.AbstractC1281a.m6801c();
    }
}
