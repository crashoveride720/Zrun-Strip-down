package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sx */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9468sx {

    /* JADX INFO: renamed from: a */
    public MessageDigest f56679a = null;

    /* JADX INFO: renamed from: b */
    public final Object f56680b = new Object();

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo47980a(String str);

    /* JADX INFO: renamed from: b */
    public final MessageDigest m55908b() {
        synchronized (this.f56680b) {
            MessageDigest messageDigest = this.f56679a;
            if (messageDigest != null) {
                return messageDigest;
            }
            for (int i10 = 0; i10 < 2; i10++) {
                try {
                    this.f56679a = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return this.f56679a;
        }
    }
}
