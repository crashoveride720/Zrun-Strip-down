package p719x3;

import com.baidu.p057b.p065d.C3573d;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: x3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C19936c {

    /* JADX INFO: renamed from: a */
    public final ByteArrayOutputStream f98842a;

    /* JADX INFO: renamed from: b */
    public final DataOutputStream f98843b;

    public C19936c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f98842a = byteArrayOutputStream;
        this.f98843b = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: b */
    public static void m94566b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m94567a(C19934a c19934a) {
        this.f98842a.reset();
        try {
            m94566b(this.f98843b, c19934a.f98836a);
            String str = c19934a.f98837b;
            if (str == null) {
                str = "";
            }
            m94566b(this.f98843b, str);
            this.f98843b.writeLong(c19934a.f98838c);
            this.f98843b.writeLong(c19934a.f98839d);
            this.f98843b.write(c19934a.f98840e);
            this.f98843b.flush();
            return this.f98842a.toByteArray();
        } catch (IOException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }
}
