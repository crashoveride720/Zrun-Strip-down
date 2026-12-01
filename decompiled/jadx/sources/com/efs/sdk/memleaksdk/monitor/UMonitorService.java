package com.efs.sdk.memleaksdk.monitor;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Pair;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC8369av;
import com.efs.sdk.memleaksdk.monitor.internal.C8348aa;
import com.efs.sdk.memleaksdk.monitor.internal.C8355ah;
import com.efs.sdk.memleaksdk.monitor.internal.C8359al;
import com.efs.sdk.memleaksdk.monitor.internal.C8365ar;
import com.efs.sdk.memleaksdk.monitor.internal.C8367at;
import com.efs.sdk.memleaksdk.monitor.internal.C8372ay;
import com.efs.sdk.memleaksdk.monitor.internal.C8382bg;
import com.efs.sdk.memleaksdk.monitor.internal.C8384bi;
import com.efs.sdk.memleaksdk.monitor.internal.C8386bk;
import com.efs.sdk.memleaksdk.monitor.internal.C8394bs;
import com.efs.sdk.memleaksdk.monitor.internal.C8436e;
import com.efs.sdk.memleaksdk.monitor.internal.C8438g;
import com.efs.sdk.memleaksdk.monitor.internal.C8457z;
import com.efs.sdk.memleaksdk.monitor.internal.EnumC8358ak;
import com.efs.sdk.memleaksdk.monitor.internal.EnumC8378bc;
import com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8368au;
import com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8391bp;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class UMonitorService extends IntentService {
    private static final String ACTIVITY_CLASS_NAME = "android.app.Activity";
    private static final String ANDROIDX_FRAGMENT_CLASS_NAME = "androidx.fragment.app.Fragment";
    private static final String CURRENT_PAGE = "CURRENT_PAGE";
    private static final String DESTROYED_FIELD_NAME = "mDestroyed";

    /* JADX INFO: renamed from: FD */
    private static final String f40317FD = "FD";
    private static final String FINISHED_FIELD_NAME = "mFinished";
    private static final String FRAGMENT_MANAGER_FIELD_NAME = "mFragmentManager";
    private static final String FRAGMENT_MCALLED_FIELD_NAME = "mCalled";
    public static final String HPROF_FILE = "HPROF_FILE";
    public static final String JSON_FILE = "JSON_FILE";
    private static final String MANUFACTURE = "MANUFACTURE";
    private static final String MODEL = "MODEL";
    private static final String NATIVE_FRAGMENT_CLASS_NAME = "android.app.Fragment";
    private static final String REASON = "REASON";
    public static final String RESULT_RECEIVER = "RESULT_RECEIVER";
    public static final String ROOT_PATH = "ROOT_PATH";
    private static final String SDK = "SDK";
    private static final String SUPPORT_FRAGMENT_CLASS_NAME = "androidx.fragment.app.Fragment";
    private static final String TAG = "UMonitor.Service";
    private static final String THREAD = "THREAD";
    private static final String TIME = "TIME";
    private static final String USAGE_TIME = "USAGE_TIME";
    private InterfaceC8368au mHeapGraph;
    private final C8348aa mLeakModel;
    private final Map<Long, String> mLeakReasonTable;
    private final Set<Long> mLeakingObjectIds;

    public UMonitorService() {
        super("UMonitorService");
        this.mLeakModel = new C8348aa();
        this.mLeakingObjectIds = new HashSet();
        this.mLeakReasonTable = new HashMap();
    }

    private void buildIndex(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C8438g.m44643b(TAG, "start analyze");
        HashSet hashSet = new HashSet();
        hashSet.add(EnumC8378bc.ROOT_JNI_GLOBAL);
        hashSet.add(EnumC8378bc.ROOT_JNI_LOCAL);
        hashSet.add(EnumC8378bc.ROOT_NATIVE_STACK);
        hashSet.add(EnumC8378bc.ROOT_STICKY_CLASS);
        hashSet.add(EnumC8378bc.ROOT_THREAD_BLOCK);
        hashSet.add(EnumC8378bc.ROOT_THREAD_OBJECT);
        this.mHeapGraph = C8372ay.f40629a.m44327a(new File(str), (C8394bs) null, hashSet);
    }

    private void buildJson(Intent intent) throws Throwable {
        if (intent == null) {
            return;
        }
        final C8348aa.c cVar = new C8348aa.c();
        this.mLeakModel.f40327a = cVar;
        cVar.f40341a = intent.getStringExtra(THREAD);
        cVar.f40342b = intent.getStringExtra(f40317FD);
        cVar.f40345e = intent.getStringExtra(SDK);
        cVar.f40346f = intent.getStringExtra(MANUFACTURE);
        cVar.f40347g = intent.getStringExtra(MODEL);
        cVar.f40350j = intent.getStringExtra(USAGE_TIME);
        cVar.f40349i = intent.getStringExtra(CURRENT_PAGE);
        cVar.f40351k = intent.getStringExtra(TIME);
        cVar.f40352l = intent.getStringExtra(REASON);
        File fileM44624a = C8436e.m44624a(C8436e.m44635e());
        C8436e.m44626a(fileM44624a, new C8436e.a() { // from class: com.efs.sdk.memleaksdk.monitor.UMonitorService.1
            @Override // com.efs.sdk.memleaksdk.monitor.internal.C8436e.a
            /* JADX INFO: renamed from: a */
            public boolean mo44112a(String str) {
                cVar.f40344d.add(str);
                return true;
            }
        });
        fileM44624a.delete();
        File fileM44624a2 = C8436e.m44624a(C8436e.m44634d());
        C8436e.m44626a(fileM44624a2, new C8436e.a() { // from class: com.efs.sdk.memleaksdk.monitor.UMonitorService.2
            @Override // com.efs.sdk.memleaksdk.monitor.internal.C8436e.a
            /* JADX INFO: renamed from: a */
            public boolean mo44112a(String str) {
                cVar.f40343c.add(str);
                return true;
            }
        });
        fileM44624a2.delete();
    }

    private void fillJsonFile(String str) throws Throwable {
        try {
            C8436e.m44627a(new File(str), this.mLeakModel.m44117b().toString());
        } catch (Exception e10) {
            C8438g.m44644b(TAG, "json write failed", e10);
        }
    }

    private void filterLeakingObjects() {
        C8367at c8367atM44282b;
        C8367at c8367atM44282b2;
        Boolean boolM44301a;
        C8367at c8367atM44282b3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C8438g.m44643b(TAG, "filterLeakingObjects " + Thread.currentThread());
        InterfaceC8368au interfaceC8368au = this.mHeapGraph;
        if (interfaceC8368au == null) {
            return;
        }
        AbstractC8369av.b bVarMo44247a = interfaceC8368au.mo44247a(ACTIVITY_CLASS_NAME);
        AbstractC8369av.b bVarMo44247a2 = this.mHeapGraph.mo44247a("androidx.fragment.app.Fragment");
        if (bVarMo44247a2 == null && (bVarMo44247a2 = this.mHeapGraph.mo44247a(NATIVE_FRAGMENT_CLASS_NAME)) == null) {
            bVarMo44247a2 = this.mHeapGraph.mo44247a("androidx.fragment.app.Fragment");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (AbstractC8369av.c cVar : this.mHeapGraph.mo44254e()) {
            if (!cVar.m44284f()) {
                long j10 = cVar.f40603c.f40982a;
                Pair pairCreate = (Pair) linkedHashMap.get(Long.valueOf(j10));
                if (pairCreate == null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<AbstractC8369av.b> it = cVar.m44287i().m44269k().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                    pairCreate = Pair.create(Long.valueOf(arrayList.size() >= 2 ? ((AbstractC8369av.b) arrayList.get(arrayList.size() - 2)).mo44255a() : 0L), Long.valueOf(arrayList.size() >= 5 ? ((AbstractC8369av.b) arrayList.get(arrayList.size() - 5)).mo44255a() : 0L));
                    linkedHashMap.put(Long.valueOf(j10), pairCreate);
                }
                if (bVarMo44247a != null && bVarMo44247a.mo44255a() == ((Long) pairCreate.second).longValue()) {
                    C8367at c8367atM44282b4 = cVar.m44282b(ACTIVITY_CLASS_NAME, DESTROYED_FIELD_NAME);
                    if (c8367atM44282b4 != null && (c8367atM44282b3 = cVar.m44282b(ACTIVITY_CLASS_NAME, FINISHED_FIELD_NAME)) != null) {
                        Boolean boolM44301a2 = c8367atM44282b4.f40591c.m44301a();
                        Boolean boolM44301a3 = c8367atM44282b3.f40591c.m44301a();
                        Boolean bool = Boolean.TRUE;
                        if (boolM44301a2 == bool || boolM44301a3 == bool) {
                            updateClassObjectCounterMap(linkedHashMap2, j10, true);
                            C8438g.m44643b(TAG, "activity name : " + cVar.m44286h() + " mDestroyed:" + boolM44301a2 + " mFinished:" + boolM44301a3 + " objectId:" + (cVar.mo44255a() & 4294967295L));
                            this.mLeakingObjectIds.add(Long.valueOf(cVar.mo44255a()));
                            this.mLeakReasonTable.put(Long.valueOf(cVar.mo44255a()), "Activity Leak");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(cVar.m44286h());
                            sb2.append(" objectId:");
                            sb2.append(cVar.mo44255a());
                            C8438g.m44643b(TAG, sb2.toString());
                        }
                    }
                } else if (bVarMo44247a2 != null && bVarMo44247a2.mo44255a() == ((Long) pairCreate.first).longValue() && (c8367atM44282b = cVar.m44282b(bVarMo44247a2.m44264f(), FRAGMENT_MANAGER_FIELD_NAME)) != null && c8367atM44282b.f40591c.m44306f() != null && (c8367atM44282b2 = cVar.m44282b(bVarMo44247a2.m44264f(), FRAGMENT_MCALLED_FIELD_NAME)) != null && (boolM44301a = c8367atM44282b2.f40591c.m44301a()) != null) {
                    updateClassObjectCounterMap(linkedHashMap2, j10, boolM44301a.booleanValue());
                    C8438g.m44643b(TAG, "fragment name:" + cVar.m44286h() + " isLeak:" + boolM44301a);
                    if (boolM44301a.booleanValue()) {
                        this.mLeakingObjectIds.add(Long.valueOf(cVar.mo44255a()));
                        this.mLeakReasonTable.put(Long.valueOf(cVar.mo44255a()), "Fragment Leak");
                        C8438g.m44643b(TAG, cVar.m44286h() + " objectId:" + cVar.mo44255a());
                    }
                }
                jCurrentTimeMillis = jCurrentTimeMillis;
            }
        }
        long j11 = jCurrentTimeMillis;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            C8348aa.a aVar = new C8348aa.a();
            AbstractC8369av.b bVarM44258d = this.mHeapGraph.mo44248a(((Long) entry.getKey()).longValue()).m44258d();
            if (bVarM44258d != null) {
                aVar.f40330a = bVarM44258d.m44264f();
            }
            aVar.f40331b = ((C8345a) entry.getValue()).f40323a + "";
            this.mLeakModel.f40329c.add(aVar);
            C8438g.m44643b(TAG, String.format(Locale.US, "class: %s, leak count:%s", aVar.f40330a, aVar.f40331b));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C8348aa.c cVar2 = this.mLeakModel.f40327a;
        if (cVar2 != null) {
            cVar2.f40355o = ((jCurrentTimeMillis2 - j11) / 1000.0f) + "";
        }
        C8438g.m44643b(TAG, "filter leaking objects cost: " + ((jCurrentTimeMillis2 - j11) / 1000.0f) + "s");
    }

    private void findPathsToGcRoot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C8365ar.c cVarM44239a = new C8365ar(new InterfaceC8391bp() { // from class: com.efs.sdk.memleaksdk.monitor.UMonitorService.3
            @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8391bp
            /* JADX INFO: renamed from: a */
            public void mo44113a(InterfaceC8391bp.b bVar) {
                C8438g.m44643b(UMonitorService.TAG, "heap analysis start: " + bVar.name());
            }
        }).m44239a(new C8365ar.a(this.mHeapGraph, EnumC8358ak.m44138b(), true, new ArrayList()), this.mLeakingObjectIds);
        C8438g.m44643b(TAG, "size: " + cVarM44239a.f40570a.size());
        for (C8359al c8359al : cVarM44239a.f40570a) {
            C8438g.m44643b(TAG, c8359al.m44220b() + ", signature:" + c8359al.mo44219a() + ", trace size:" + c8359al.mo44221c().size());
            List<C8382bg> listMo44221c = c8359al.mo44221c();
            if (!listMo44221c.isEmpty()) {
                C8382bg c8382bg = listMo44221c.get(0);
                String str = c8382bg.f40767a.f40781j;
                C8384bi c8384bi = c8382bg.f40769c;
                Set<String> set = c8384bi.f40788c;
                c8382bg.f40769c.m44412a(String.valueOf(this.mLeakReasonTable.get(Long.valueOf(c8384bi.f40786a))));
                C8438g.m44643b(TAG, str + ", class:" + c8382bg.f40769c.f40787b + ", type:" + c8382bg.f40769c.m44413b() + ", labels:" + set + ", reason:" + c8382bg.f40769c.f40790e + ", objId:" + (c8382bg.f40769c.f40786a & 4294967295L));
                C8348aa.b bVar = new C8348aa.b();
                bVar.f40335c = str;
                C8384bi c8384bi2 = c8382bg.f40769c;
                bVar.f40336d = c8384bi2.f40787b;
                bVar.f40334b = c8384bi2.f40790e;
                bVar.f40337e = c8359al.mo44219a();
                StringBuilder sb2 = new StringBuilder("signature origin: \n");
                sb2.append(c8359al.mo44221c().get(0).toString());
                C8438g.m44643b(TAG, sb2.toString());
                bVar.f40333a = Integer.valueOf(c8359al.mo44221c().size());
                this.mLeakModel.f40328b.add(bVar);
                for (C8386bk c8386bk : c8382bg.f40768b) {
                    String str2 = c8386bk.f40804a.f40787b;
                    String strM44416b = c8386bk.m44416b();
                    C8348aa.b.a aVar = new C8348aa.b.a();
                    if (strM44416b.startsWith("[")) {
                        aVar.f40340a = "array " + str2 + ".[" + c8386bk.f40804a.f40792g + "]";
                    } else {
                        aVar.f40340a = str2 + "." + strM44416b;
                    }
                    C8438g.m44641a(TAG, "\t" + aVar.f40340a);
                    bVar.f40339g.add(aVar);
                }
                C8348aa.b.a aVar2 = new C8348aa.b.a();
                aVar2.f40340a = c8382bg.f40769c.f40787b;
                bVar.f40338f = c8382bg.f40769c.f40791f + "";
                bVar.f40339g.add(aVar2);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C8348aa.c cVar = this.mLeakModel.f40327a;
        if (cVar != null) {
            cVar.f40356p = ((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0f) + "";
        }
        C8438g.m44643b(TAG, "find paths to GcRoot cost: " + ((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0f) + "s");
    }

    public static void startAnalysisService(Context context, String str, String str2, C8457z c8457z, UMonitorHeapResult.InterfaceC8341a interfaceC8341a) {
        try {
            C8438g.m44643b(TAG, "startService");
            UMonitorHeapResult uMonitorHeapResult = new UMonitorHeapResult();
            uMonitorHeapResult.m44109a(interfaceC8341a);
            Intent intent = new Intent(context, (Class<?>) UMonitorService.class);
            intent.putExtra(HPROF_FILE, str);
            intent.putExtra(JSON_FILE, str2);
            intent.putExtra(ROOT_PATH, C8436e.m44623a().getPath());
            intent.putExtra(RESULT_RECEIVER, uMonitorHeapResult);
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles();
            intent.putExtra(f40317FD, String.valueOf(fileArrListFiles != null ? fileArrListFiles.length : 0));
            intent.putExtra(THREAD, String.valueOf(C8355ah.f40368e.f40383a));
            intent.putExtra(MANUFACTURE, Build.MANUFACTURER);
            intent.putExtra(SDK, String.valueOf(Build.VERSION.SDK_INT));
            intent.putExtra(MODEL, Build.MODEL);
            intent.putExtra(TIME, new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(new Date()));
            String str3 = c8457z.f41178a;
            if (str3 != null) {
                intent.putExtra(REASON, str3);
            }
            String str4 = c8457z.f41180c;
            if (str4 != null) {
                intent.putExtra(CURRENT_PAGE, str4);
            }
            String str5 = c8457z.f41179b;
            if (str5 != null) {
                intent.putExtra(USAGE_TIME, str5);
            }
            context.startService(intent);
        } catch (Throwable th2) {
            C8438g.m44644b(TAG, "startAnalysisService", th2);
        }
    }

    private C8345a updateClassObjectCounterMap(Map<Long, C8345a> map, long j10, boolean z10) {
        C8345a c8345a = map.get(Long.valueOf(j10));
        if (c8345a == null) {
            c8345a = new C8345a((byte) 0);
            map.put(Long.valueOf(j10), c8345a);
        }
        c8345a.f40323a++;
        if (z10) {
            c8345a.f40324b++;
        }
        return c8345a;
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        ResultReceiver resultReceiver = (ResultReceiver) intent.getParcelableExtra(RESULT_RECEIVER);
        try {
            String stringExtra = intent.getStringExtra(HPROF_FILE);
            String stringExtra2 = intent.getStringExtra(JSON_FILE);
            C8436e.m44628a(intent.getStringExtra(ROOT_PATH));
            buildIndex(stringExtra);
            buildJson(intent);
            filterLeakingObjects();
            findPathsToGcRoot();
            if (this.mLeakModel.m44116a()) {
                fillJsonFile(stringExtra2);
                if (resultReceiver != null) {
                    resultReceiver.send(1001, null);
                }
            } else {
                C8438g.m44643b(TAG, "not found leak");
                if (resultReceiver != null) {
                    resultReceiver.send(1003, null);
                }
            }
        } catch (Throwable th2) {
            C8438g.m44644b(TAG, "onHandleIntent", th2);
            if (resultReceiver != null) {
                try {
                    resultReceiver.send(1002, null);
                } catch (Throwable th3) {
                    C8438g.m44644b(TAG, "send result failed", th3);
                }
            }
        }
        System.exit(0);
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.UMonitorService$a */
    public static final class C8345a {

        /* JADX INFO: renamed from: a */
        int f40323a;

        /* JADX INFO: renamed from: b */
        int f40324b;

        private C8345a() {
        }

        public /* synthetic */ C8345a(byte b10) {
            this();
        }
    }
}
