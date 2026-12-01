package p456ld;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import md.C15954c;

/* JADX INFO: renamed from: ld.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C15713v {
    /* JADX INFO: renamed from: a */
    public static void m80723a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m80724b(MediaFormat mediaFormat, C15954c c15954c) {
        if (c15954c != null) {
            m80726d(mediaFormat, "color-transfer", c15954c.f84496c);
            m80726d(mediaFormat, "color-standard", c15954c.f84494a);
            m80726d(mediaFormat, "color-range", c15954c.f84495b);
            m80723a(mediaFormat, "hdr-static-info", c15954c.f84497d);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m80725c(MediaFormat mediaFormat, String str, float f10) {
        if (f10 != -1.0f) {
            mediaFormat.setFloat(str, f10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m80726d(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m80727e(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            StringBuilder sb2 = new StringBuilder(15);
            sb2.append("csd-");
            sb2.append(i10);
            mediaFormat.setByteBuffer(sb2.toString(), ByteBuffer.wrap(list.get(i10)));
        }
    }
}
