package com.google.android.gms.common.api;

/* JADX INFO: renamed from: com.google.android.gms.common.api.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8624b extends Exception {

    /* JADX INFO: renamed from: a */
    @Deprecated
    public final Status f42208a;

    public C8624b(Status status) {
        int statusCode = status.getStatusCode();
        String statusMessage = status.getStatusMessage() != null ? status.getStatusMessage() : "";
        StringBuilder sb2 = new StringBuilder(String.valueOf(statusCode).length() + 2 + String.valueOf(statusMessage).length());
        sb2.append(statusCode);
        sb2.append(": ");
        sb2.append(statusMessage);
        super(sb2.toString());
        this.f42208a = status;
    }

    /* JADX INFO: renamed from: a */
    public Status m45616a() {
        return this.f42208a;
    }

    /* JADX INFO: renamed from: b */
    public int m45617b() {
        return this.f42208a.getStatusCode();
    }
}
