package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Build;
import android.os.SystemClock;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.efs.sdk.memleaksdk.monitor.UMonitorConfigJava;
import com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult;
import com.efs.sdk.memleaksdk.monitor.UMonitorReporter;
import com.efs.sdk.memleaksdk.monitor.UMonitorService;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.y */
/* JADX INFO: loaded from: classes3.dex */
public class C8456y extends AbstractCallableC8402c<UMonitorConfigJava> {

    /* JADX INFO: renamed from: b */
    public static final C8456y f41160b = new C8456y();

    /* JADX INFO: renamed from: e */
    private long f41163e;

    /* JADX INFO: renamed from: g */
    private volatile boolean f41165g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f41166h;

    /* JADX INFO: renamed from: i */
    private volatile boolean f41167i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f41168j;

    /* JADX INFO: renamed from: c */
    private final List<AbstractC8352ae> f41161c = Arrays.asList(new C8350ac(), new C8354ag(), new C8349ab(), new C8353af(), new C8351ad());

    /* JADX INFO: renamed from: d */
    private final List<String> f41162d = new ArrayList();

    /* JADX INFO: renamed from: f */
    private final List<Runnable> f41164f = new ArrayList();

    private C8456y() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m44714a(final File file, final File file2, final String str) {
        if (file.length() == 0) {
            file.delete();
            C8438g.m44643b(UMonitor.TAG, "hprof file size 0");
        } else {
            if (!C8437f.m44637a().m44640c()) {
                C8438g.m44646d(UMonitor.TAG, "try start service, but not foreground");
                this.f41164f.add(new Runnable() { // from class: com.efs.sdk.memleaksdk.monitor.internal.y.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C8456y.this.m44714a(file, file2, str);
                    }
                });
                return;
            }
            C8439h.m44650b();
            C8457z c8457z = new C8457z();
            c8457z.f41178a = str;
            c8457z.f41180c = C8437f.m44637a().m44639b();
            c8457z.f41179b = String.valueOf((SystemClock.elapsedRealtime() - this.f41163e) / 1000);
            UMonitorService.startAnalysisService(UMonitor.getContext(), file.getPath(), file2.getPath(), c8457z, new UMonitorHeapResult.InterfaceC8341a() { // from class: com.efs.sdk.memleaksdk.monitor.internal.y.4
                @Override // com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult.InterfaceC8341a
                /* JADX INFO: renamed from: a */
                public void mo44110a() {
                    C8438g.m44643b(UMonitor.TAG, "heap analysis found leak, do upload");
                    UMonitorReporter reporter = ((UMonitorConfigJava) C8456y.this.m44338a()).getReporter();
                    if (reporter == null) {
                        return;
                    }
                    try {
                        reporter.onJavaHeap(new File(C8436e.m44632c(), file.getName()), new JSONObject(C8436e.m44631b(file2)));
                        file.delete();
                        file2.delete();
                    } catch (Throwable th2) {
                        C8438g.m44644b(UMonitor.TAG, "startService result failed", th2);
                    }
                }

                @Override // com.efs.sdk.memleaksdk.monitor.UMonitorHeapResult.InterfaceC8341a
                /* JADX INFO: renamed from: b */
                public void mo44111b() {
                    C8438g.m44646d(UMonitor.TAG, "heap analysis end, file delete");
                    file.delete();
                    file2.delete();
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m44718f() {
        if (m44338a().isDebugMode()) {
            return false;
        }
        int iM44647a = C8439h.m44647a();
        C8438g.m44643b(UMonitor.TAG, "sp getAnalysisTimes: " + iM44647a);
        boolean z10 = iM44647a > m44338a().getAnalysisMaxTimesPerVersion();
        if (z10) {
            C8438g.m44646d(UMonitor.TAG, "current version is out of max analysis times");
        }
        return z10;
    }

    /* JADX INFO: renamed from: g */
    private boolean m44719g() {
        if (m44338a().isDebugMode()) {
            return false;
        }
        long jM44651c = C8439h.m44651c();
        C8438g.m44643b(UMonitor.TAG, "sp getFirstAnalysisTime: " + jM44651c);
        boolean z10 = System.currentTimeMillis() - jM44651c > ((long) m44338a().getAnalysisPeriodPerVersion());
        if (z10) {
            C8438g.m44646d(UMonitor.TAG, "current version is out of max analysis period!");
        }
        return z10;
    }

    /* JADX INFO: renamed from: h */
    private AbstractCallableC8402c.a m44720h() throws Throwable {
        C8355ah.m44130a();
        this.f41162d.clear();
        for (AbstractC8352ae abstractC8352ae : this.f41161c) {
            if (abstractC8352ae.mo44123b()) {
                this.f41162d.add(abstractC8352ae.mo44125d());
            }
        }
        if (this.f41162d.isEmpty() || !m44338a().getEnableHprofDumpAnalysis()) {
            return AbstractCallableC8402c.a.Continue;
        }
        if (m44719g() || m44718f()) {
            C8438g.m44646d(UMonitor.TAG, "trigger, but exec analysis times or period!");
        } else {
            C8429d.m44577a(new Runnable() { // from class: com.efs.sdk.memleaksdk.monitor.internal.y.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C8438g.m44643b(UMonitor.TAG, "reason: " + C8456y.this.f41162d);
                        C8456y.this.m44723k();
                    } catch (Throwable th2) {
                        C8438g.m44644b(UMonitor.TAG, "startAnalysisService", th2);
                    }
                }
            }, 0L);
        }
        return AbstractCallableC8402c.a.Terminate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m44721i() {
        if (this.f41168j) {
            return;
        }
        this.f41168j = true;
        File[] fileArrListFiles = C8436e.m44632c().listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.exists() && !file.isDirectory()) {
                if (!file.getName().startsWith(UMUtils.getAppVersionName(UMonitor.getContext()))) {
                    file.delete();
                } else if (!file.getName().endsWith(".hprof")) {
                    file.delete();
                } else if (!new File(C8436e.m44629b(), file.getName()).exists()) {
                    file.delete();
                }
            }
        }
        m44722j();
    }

    /* JADX INFO: renamed from: j */
    private void m44722j() {
        File[] fileArrListFiles = C8436e.m44629b().listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.exists() && !file.isDirectory()) {
                if (!file.getName().startsWith(UMUtils.getAppVersionName(UMonitor.getContext()))) {
                    C8438g.m44643b(UMonitor.TAG, "delete other version file: " + file.getName());
                    file.delete();
                } else if (!file.getName().endsWith(".hprof")) {
                    File file2 = new File(file.getPath().replace(".hprof", ".json"));
                    if (file2.exists()) {
                        C8438g.m44643b(UMonitor.TAG, "json file is exist, skip analysis");
                        file2.delete();
                        file.delete();
                    } else {
                        try {
                            file2.createNewFile();
                        } catch (Exception unused) {
                        }
                        m44714a(file, file2, "re-analysis");
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m44723k() {
        try {
            C8438g.m44643b(UMonitor.TAG, "dump and analysis");
            if (!C8436e.m44636f()) {
                C8438g.m44646d(UMonitor.TAG, "available space not enough");
                return;
            }
            if (this.f41167i) {
                return;
            }
            this.f41167i = true;
            Date date = new Date();
            File fileM44630b = C8436e.m44630b(date);
            File fileM44625a = C8436e.m44625a(date);
            if (fileM44625a.exists()) {
                fileM44625a.delete();
            }
            fileM44625a.createNewFile();
            fileM44625a.setWritable(true);
            fileM44625a.setReadable(true);
            File fileM44633c = C8436e.m44633c(date);
            if (fileM44633c.exists()) {
                fileM44633c.delete();
            }
            fileM44633c.createNewFile();
            fileM44633c.setWritable(true);
            fileM44633c.setReadable(true);
            C8442k.a.f41130a.m44657a(fileM44625a.getPath(), fileM44633c.getPath());
            C8438g.m44643b(UMonitor.TAG, "end hprof dump");
            Thread.sleep(2000L);
            C8438g.m44643b(UMonitor.TAG, "start hprof analysis");
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = this.f41162d.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(SystemInfoUtil.COMMA);
            }
            sb2.setLength(sb2.length() - 1);
            m44714a(fileM44625a, fileM44630b, sb2.toString());
        } catch (Throwable th2) {
            C8438g.m44642a(UMonitor.TAG, "dump and analysis failed", th2);
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractCallableC8402c
    /* JADX INFO: renamed from: b */
    public long mo44429b() {
        return m44338a().getLoopInterval();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractCallableC8402c
    /* JADX INFO: renamed from: c */
    public void mo44430c() {
        if (this.f40651a && UMUtils.isMainProgress(UMonitor.getContext())) {
            super.mo44430c();
            C8438g.m44643b(UMonitor.TAG, "stopLoop()");
            this.f41165g = false;
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractCallableC8402c.a call() {
        if (!UMonitor.isNotSupport()) {
            return this.f41167i ? AbstractCallableC8402c.a.Terminate : m44720h();
        }
        C8438g.m44645c(UMonitor.TAG, "not supported! android sdk version: " + Build.VERSION.SDK_INT);
        return AbstractCallableC8402c.a.Terminate;
    }

    /* JADX INFO: renamed from: e */
    public final void m44726e() {
        if (!C8437f.m44637a().m44640c()) {
            this.f41166h = this.f41165g;
            C8438g.m44643b(UMonitor.TAG, StyleAttr.NAME_BACKGROUND);
            mo44430c();
            return;
        }
        C8438g.m44643b(UMonitor.TAG, "foreground");
        if (!this.f41167i && this.f41166h) {
            mo44428a(0L);
        }
        Iterator<Runnable> it = this.f41164f.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.f41164f.clear();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.C8374b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo44339a(UMonitorConfigJava uMonitorConfigJava) {
        super.mo44339a(uMonitorConfigJava);
        this.f41163e = SystemClock.elapsedRealtime();
        C8439h.m44649a(UMonitor.getContext());
        C8436e.m44628a(new File(UMonitor.getContext().getFilesDir(), "u_monitor").getPath());
        Iterator<AbstractC8352ae> it = this.f41161c.iterator();
        while (it.hasNext()) {
            it.next().mo44339a(uMonitorConfigJava);
        }
        C8438g.m44643b(UMonitor.TAG, "init");
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractCallableC8402c
    /* JADX INFO: renamed from: a */
    public void mo44428a(long j10) {
        if (this.f40651a && UMUtils.isMainProgress(UMonitor.getContext())) {
            C8438g.m44643b(UMonitor.TAG, "startLoop");
            if (this.f41165g) {
                return;
            }
            this.f41165g = true;
            super.mo44428a(j10);
            C8429d.m44577a(new Runnable() { // from class: com.efs.sdk.memleaksdk.monitor.internal.y.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C8456y.this.m44721i();
                    } catch (Throwable th2) {
                        C8438g.m44644b(UMonitor.TAG, "startLoop task", th2);
                    }
                }
            }, j10);
        }
    }
}
