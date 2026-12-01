package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class o60 {

    /* JADX INFO: renamed from: a */
    public static final n50 f53690a = n50.m53277b("gads:dynamite_load:fail:sample_rate", 10000);

    /* JADX INFO: renamed from: b */
    public static final n50 f53691b = n50.m53276a("gads:report_dynamite_crash_in_background_thread", false);

    /* JADX INFO: renamed from: c */
    public static final n50 f53692c = new n50("gads:public_beta:traffic_multiplier", "1.0", 4);

    /* JADX INFO: renamed from: d */
    public static final n50 f53693d = new n50("gads:sdk_crash_report_class_prefix", "com.google.", 4);

    /* JADX INFO: renamed from: e */
    public static final n50 f53694e;

    /* JADX INFO: renamed from: f */
    public static final n50 f53695f;

    static {
        n50.m53276a("gads:sdk_crash_report_enabled", false);
        f53694e = n50.m53276a("gads:sdk_crash_report_full_stacktrace", false);
        f53695f = n50.m53278c("gads:trapped_exception_sample_rate", 0.01d);
    }
}
