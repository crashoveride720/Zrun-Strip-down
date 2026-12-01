package com.google.android.gms.internal.ads;

import java.util.Objects;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class g65 {

    /* JADX INFO: renamed from: d */
    public static final g65 f48172d = new g65("", "", false);

    /* JADX INFO: renamed from: a */
    public final String f48173a;

    /* JADX INFO: renamed from: b */
    public final String f48174b;

    /* JADX INFO: renamed from: c */
    public final boolean f48175c;

    static {
        new g65("\n", "  ", true);
    }

    public g65(String str, String str2, boolean z10) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (!str.matches("[\r\n]*")) {
            C16412h0.m82600a("Only combinations of \\n and \\r are allowed in newline.");
            throw null;
        }
        if (!str2.matches("[ \t]*")) {
            C16412h0.m82600a("Only combinations of spaces and tabs are allowed in indent.");
            throw null;
        }
        this.f48173a = str;
        this.f48174b = str2;
        this.f48175c = z10;
    }

    /* JADX INFO: renamed from: a */
    public final String m49645a() {
        return this.f48173a;
    }

    /* JADX INFO: renamed from: b */
    public final String m49646b() {
        return this.f48174b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m49647c() {
        return this.f48175c;
    }
}
