package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public abstract class aa3 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceFutureC16850n f42648d = jf4.m51318a(null);

    /* JADX INFO: renamed from: a */
    public final tf4 f42649a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f42650b;

    /* JADX INFO: renamed from: c */
    public final ba3 f42651c;

    public aa3(tf4 tf4Var, ScheduledExecutorService scheduledExecutorService, ba3 ba3Var) {
        this.f42649a = tf4Var;
        this.f42650b = scheduledExecutorService;
        this.f42651c = ba3Var;
    }

    /* JADX INFO: renamed from: a */
    public final z93 m46128a(Object obj, InterfaceFutureC16850n interfaceFutureC16850n) {
        return new z93(this, obj, null, interfaceFutureC16850n, Collections.singletonList(interfaceFutureC16850n), interfaceFutureC16850n, null);
    }

    /* JADX INFO: renamed from: b */
    public final r93 m46129b(Object obj, InterfaceFutureC16850n... interfaceFutureC16850nArr) {
        return new r93(this, obj, Arrays.asList(interfaceFutureC16850nArr), null);
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo46130c(Object obj);

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ tf4 m46131e() {
        return this.f42649a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScheduledExecutorService m46132f() {
        return this.f42650b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ba3 m46133g() {
        return this.f42651c;
    }
}
