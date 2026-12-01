package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class nf0 {

    /* JADX INFO: renamed from: a */
    public static final kf0 f53311a = new lf0();

    /* JADX INFO: renamed from: b */
    public static final if0 f53312b = new if0() { // from class: com.google.android.gms.internal.ads.mf0
        @Override // com.google.android.gms.internal.ads.if0
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo50706a(JSONObject jSONObject) {
            return new ByteArrayInputStream(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
        }
    };
}
