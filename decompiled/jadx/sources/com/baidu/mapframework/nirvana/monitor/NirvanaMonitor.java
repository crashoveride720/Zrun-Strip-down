package com.baidu.mapframework.nirvana.monitor;

import com.baidu.mapframework.nirvana.Utils;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class NirvanaMonitor {
    public static final String TAG = "NirvanaMonitor";

    /* JADX INFO: renamed from: a */
    private boolean f20166a;

    /* JADX INFO: renamed from: b */
    private HashMap<Integer, Record> f20167b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private HashMap<Integer, Record> f20168c = new HashMap<>();

    public NirvanaMonitor(boolean z10) {
        this.f20166a = z10;
    }

    /* JADX INFO: renamed from: a */
    private void m17422a(Record record, long j10) {
        if (record.m17428a() <= j10) {
            Utils.logi(TAG, record.getType() + ": " + record);
            return;
        }
        String str = TAG;
        Utils.loge(str, record.getType() + ": " + record);
        Utils.loge(str, record.getType() + " module: " + record.getModule());
        Utils.loge(str, record.getType() + " cost: " + record.m17428a());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(record.getType());
        sb2.append(" trace: ");
        Utils.loge(str, sb2.toString(), record.getTrace());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m17424b() {
        String str = TAG;
        Utils.logi(str, "-----------                      -----------");
        Utils.logi(str, "----------- nirvana status begin -----------");
        Utils.logi(str, "waiting task:");
        Iterator<Record> it = this.f20167b.values().iterator();
        while (it.hasNext()) {
            m17421a(it.next());
        }
        Utils.logi(TAG, "running task:");
        Iterator<Record> it2 = this.f20168c.values().iterator();
        while (it2.hasNext()) {
            m17421a(it2.next());
        }
        String str2 = TAG;
        Utils.logi(str2, "----------- nirvana status end -----------");
        Utils.logi(str2, "-----------                    -----------");
    }

    public boolean isEnable() {
        return this.f20166a;
    }

    public synchronized void markFinish(Object obj) {
        if (this.f20166a) {
            Record record = this.f20168c.get(Integer.valueOf(obj.hashCode()));
            if (record != null) {
                this.f20168c.remove(Integer.valueOf(obj.hashCode()));
                record.m17432e();
                m17421a(record);
            }
        }
    }

    public synchronized void markRunning(Object obj) {
        if (this.f20166a) {
            Record record = this.f20167b.get(Integer.valueOf(obj.hashCode()));
            if (record != null) {
                this.f20167b.remove(Integer.valueOf(obj.hashCode()));
                record.m17431d();
                this.f20168c.put(Integer.valueOf(obj.hashCode()), record);
            }
        }
    }

    public synchronized void markSubmit(RecordType recordType, Object obj, Module module, ScheduleConfig scheduleConfig) {
        if (this.f20166a) {
            this.f20167b.put(Integer.valueOf(obj.hashCode()), new Record(recordType, obj, module, scheduleConfig));
        }
    }

    public synchronized void setEnable(boolean z10) {
        if (this.f20166a != z10) {
            this.f20166a = z10;
            this.f20167b.clear();
            this.f20168c.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17421a(Record record) {
        if (record.getType() == RecordType.LOOPER) {
            m17422a(record, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m17420a() {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.baidu.mapframework.nirvana.monitor.NirvanaMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException unused) {
                }
                if (!NirvanaMonitor.this.f20167b.isEmpty() || !NirvanaMonitor.this.f20168c.isEmpty()) {
                    NirvanaMonitor.this.m17424b();
                }
                NirvanaMonitor.this.m17420a();
            }
        });
    }
}
