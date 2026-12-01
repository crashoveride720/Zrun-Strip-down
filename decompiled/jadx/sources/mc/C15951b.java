package mc;

import com.baidu.p057b.p065d.C3573d;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: mc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C15951b {

    /* JADX INFO: renamed from: a */
    public final ByteArrayOutputStream f84485a;

    /* JADX INFO: renamed from: b */
    public final DataOutputStream f84486b;

    public C15951b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f84485a = byteArrayOutputStream;
        this.f84486b = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: b */
    public static void m81461b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m81462a(EventMessage eventMessage) {
        this.f84485a.reset();
        try {
            m81461b(this.f84486b, eventMessage.schemeIdUri);
            String str = eventMessage.value;
            if (str == null) {
                str = "";
            }
            m81461b(this.f84486b, str);
            this.f84486b.writeLong(eventMessage.durationMs);
            this.f84486b.writeLong(eventMessage.f41875id);
            this.f84486b.write(eventMessage.messageData);
            this.f84486b.flush();
            return this.f84485a.toByteArray();
        } catch (IOException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }
}
