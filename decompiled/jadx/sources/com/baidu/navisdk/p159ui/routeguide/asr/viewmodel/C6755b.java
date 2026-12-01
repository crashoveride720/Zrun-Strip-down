package com.baidu.navisdk.p159ui.routeguide.asr.viewmodel;

import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C6755b {

    /* JADX INFO: renamed from: a */
    private final AbstractRunnableC7425b f31977a;

    /* JADX INFO: renamed from: b */
    private final long f31978b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f31979c;

    /* JADX INFO: renamed from: d */
    private AbstractRunnableC7425b f31980d;

    /* JADX INFO: renamed from: e */
    private final String f31981e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.b$a */
    public static final class a extends AbstractRunnableC7425b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (C6755b.this.f31979c) {
                C6755b.this.m33989a().run();
                C6755b.this.m33988d();
            }
        }
    }

    public C6755b(AbstractRunnableC7425b abstractRunnableC7425b, long j10) {
        abstractRunnableC7425b.getClass();
        this.f31977a = abstractRunnableC7425b;
        this.f31978b = j10;
        this.f31981e = abstractRunnableC7425b.getTaskName();
        this.f31980d = new a(abstractRunnableC7425b.getTaskName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m33988d() {
        EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f31981e, "loop");
        }
        C7424a.m39133a(this.f31980d, 10001, this.f31978b);
    }

    /* JADX INFO: renamed from: b */
    public final void m33990b() {
        EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f31981e, "start, isLooping = " + this.f31979c);
        }
        if (!this.f31979c) {
            C7424a.m39133a(this.f31980d, 10001, this.f31978b);
            this.f31979c = true;
        } else if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f31981e, "start, isLooping, return");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m33991c() {
        EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f31981e, "stop, isLooping = " + this.f31979c);
        }
        if (this.f31979c) {
            C7424a.m39130a(this.f31980d);
            this.f31979c = false;
        } else if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f31981e, "stop, noLooping, return");
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC7425b m33989a() {
        return this.f31977a;
    }
}
