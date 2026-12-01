package com.watchchat.whatsapp.sdk.internal.obfuscated;

import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.Q */
/* JADX INFO: loaded from: classes5.dex */
public final class C12078Q {

    /* JADX INFO: renamed from: a */
    public final String f69046a;

    /* JADX INFO: renamed from: b */
    public final long f69047b;

    /* JADX INFO: renamed from: c */
    public final String f69048c;

    public C12078Q(String str, String str2, long j10) {
        this.f69046a = str;
        this.f69047b = j10;
        this.f69048c = str2;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m66462a() {
        return ("{\"schema_version\":1,\"client_device_id\":\"" + this.f69046a + "\",\"created_at_ms\":" + this.f69047b + ",\"app_package\":\"" + this.f69048c + "\"}\n").getBytes(StandardCharsets.UTF_8);
    }
}
