package com.efs.sdk.base.core.model;

import p490n6.C16412h0;

/* JADX INFO: renamed from: com.efs.sdk.base.core.model.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8308a {

    /* JADX INFO: renamed from: a */
    String f40215a;

    /* JADX INFO: renamed from: b */
    byte f40216b;

    /* JADX INFO: renamed from: c */
    int f40217c = 0;

    /* JADX INFO: renamed from: d */
    String f40218d = "none";

    /* JADX INFO: renamed from: e */
    int f40219e = 1;

    /* JADX INFO: renamed from: f */
    long f40220f = 0;

    /* JADX INFO: renamed from: g */
    int f40221g = 1;

    /* JADX INFO: renamed from: h */
    String f40222h = "";

    /* JADX INFO: renamed from: i */
    String f40223i = "";

    /* JADX INFO: renamed from: j */
    long f40224j = 0;

    /* JADX INFO: renamed from: k */
    long f40225k = 0;

    public C8308a(String str, byte b10) {
        this.f40216b = (byte) 2;
        this.f40215a = str;
        if (b10 <= 0 || 3 < b10) {
            C16412h0.m82600a("log protocol flag invalid : ".concat(String.valueOf((int) b10)));
            throw null;
        }
        this.f40216b = b10;
    }
}
