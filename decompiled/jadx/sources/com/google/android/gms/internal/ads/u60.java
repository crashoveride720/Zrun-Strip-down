package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class u60 {

    /* JADX INFO: renamed from: a */
    public static final n50 f57787a = n50.m53276a("gads:trustless_token_for_decagon:enabled", true);

    /* JADX INFO: renamed from: b */
    public static final n50 f57788b;

    static {
        n50.m53276a("gads:invalidate_token_at_refresh_start", true);
        n50.m53276a("gms:expose_token_for_gma:enabled", true);
        n50.m53276a("gads:referesh_rate_limit", false);
        f57788b = n50.m53277b("gads:timeout_for_trustless_token:millis", 2000L);
        n50.m53276a("gads:token_anonymization:enabled", true);
        n50.m53277b("gads:cached_token:ttl_millis", 10800000L);
    }
}
