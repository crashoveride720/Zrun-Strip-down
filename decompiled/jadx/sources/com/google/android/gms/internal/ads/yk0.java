package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class yk0 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f60318a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ al0 f60319b;

    public yk0(al0 al0Var, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f60318a = uncaughtExceptionHandler;
        Objects.requireNonNull(al0Var);
        this.f60319b = al0Var;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        try {
            try {
                this.f60319b.m46332i(thread, th2);
            } finally {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f60318a;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th2);
                }
            }
        } catch (Throwable unused) {
            C0195o.m904c("AdMob exception reporter failed reporting the exception.");
        }
        if (this.f60318a != null) {
        }
    }
}
