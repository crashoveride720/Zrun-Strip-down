package com.google.android.gms.internal.ads;

import com.baidu.p057b.p065d.C3573d;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.i9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9073i9 {

    /* JADX INFO: renamed from: a */
    public final ByteArrayOutputStream f49792a;

    /* JADX INFO: renamed from: b */
    public final DataOutputStream f49793b;

    public C9073i9() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f49792a = byteArrayOutputStream;
        this.f49793b = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: b */
    public static void m50651b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m50652a(C9035h9 c9035h9) {
        ByteArrayOutputStream byteArrayOutputStream = this.f49792a;
        byteArrayOutputStream.reset();
        try {
            DataOutputStream dataOutputStream = this.f49793b;
            m50651b(dataOutputStream, c9035h9.f49161a);
            m50651b(dataOutputStream, c9035h9.f49162b);
            dataOutputStream.writeLong(c9035h9.f49163c);
            dataOutputStream.writeLong(c9035h9.f49164d);
            dataOutputStream.write(c9035h9.f49165e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }
}
