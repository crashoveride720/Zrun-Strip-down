package com.baidu.mapframework.nirvana.monitor;

import android.os.Looper;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
class Record {

    /* JADX INFO: renamed from: a */
    private RecordType f20170a;

    /* JADX INFO: renamed from: b */
    private Object f20171b;

    /* JADX INFO: renamed from: c */
    private Module f20172c;

    /* JADX INFO: renamed from: d */
    private ScheduleConfig f20173d;

    /* JADX INFO: renamed from: f */
    private long f20175f;

    /* JADX INFO: renamed from: g */
    private long f20176g;

    /* JADX INFO: renamed from: h */
    private String f20177h;

    /* JADX INFO: renamed from: i */
    private boolean f20178i;

    /* JADX INFO: renamed from: e */
    private long f20174e = System.currentTimeMillis();

    /* JADX INFO: renamed from: j */
    private Throwable f20179j = new Throwable();

    public enum State {
        WAITING,
        RUNNING,
        FINISH
    }

    public Record(RecordType recordType, Object obj, Module module, ScheduleConfig scheduleConfig) {
        this.f20170a = recordType;
        this.f20171b = obj;
        this.f20172c = module;
        this.f20173d = scheduleConfig;
    }

    /* JADX INFO: renamed from: f */
    private boolean m17427f() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: a */
    public long m17428a() {
        return this.f20176g - this.f20175f;
    }

    /* JADX INFO: renamed from: b */
    public State m17429b() {
        if (this.f20175f == 0) {
            return State.WAITING;
        }
        return this.f20176g == 0 ? State.RUNNING : State.FINISH;
    }

    /* JADX INFO: renamed from: c */
    public long m17430c() {
        return this.f20175f - this.f20174e;
    }

    /* JADX INFO: renamed from: d */
    public void m17431d() {
        this.f20175f = System.currentTimeMillis();
        this.f20177h = Thread.currentThread().getName();
        this.f20178i = m17427f();
    }

    /* JADX INFO: renamed from: e */
    public void m17432e() {
        this.f20176g = System.currentTimeMillis();
    }

    public Module getModule() {
        return this.f20172c;
    }

    public Throwable getTrace() {
        return this.f20179j;
    }

    public RecordType getType() {
        return this.f20170a;
    }

    public String toString() {
        return "Record{, module=" + this.f20172c + ", type=" + this.f20170a + ", task=" + this.f20171b.toString() + ", state=" + m17429b() + ", cost=" + m17428a() + ", waiting=" + m17430c() + ", threadInfo=" + this.f20177h + ", isUIThread=" + this.f20178i + ", createTime=" + new Date(this.f20174e) + ", startTime=" + new Date(this.f20175f) + ", endTime=" + new Date(this.f20176g) + ", config=" + this.f20173d + '}';
    }
}
