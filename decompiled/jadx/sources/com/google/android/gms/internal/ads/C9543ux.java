package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ux */
/* JADX INFO: loaded from: classes4.dex */
public final class C9543ux {

    /* JADX INFO: renamed from: a */
    public ByteArrayOutputStream f58216a = new ByteArrayOutputStream(4096);

    /* JADX INFO: renamed from: b */
    public Base64OutputStream f58217b = new Base64OutputStream(this.f58216a, 10);

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        try {
            this.f58217b.close();
        } catch (IOException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("HashManager: Unable to convert to Base64.", e10);
        }
        try {
            try {
                this.f58216a.close();
                string = this.f58216a.toString();
            } catch (IOException e11) {
                int i11 = C21183m1.f102850b;
                C0195o.m905d("HashManager: Unable to convert to Base64.", e11);
                string = "";
            }
            return string;
        } finally {
            this.f58216a = null;
            this.f58217b = null;
        }
    }
}
