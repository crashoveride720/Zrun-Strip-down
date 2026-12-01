package p789zl;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import jo.C15099c;
import p467lq.C15836a;
import p687vo.C19605c;
import p739xn.C20221e0;

/* JADX INFO: renamed from: zl.v0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21322v0 {

    /* JADX INFO: renamed from: a */
    public static final C21322v0 f103262a = new C21322v0();

    /* JADX INFO: renamed from: a */
    public final String m99380a(long j10) {
        return "interpretation_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date(j10)) + ".wav";
    }

    /* JADX INFO: renamed from: b */
    public final File m99381b(Context context, String str) {
        context.getClass();
        if (str != null && str.length() != 0) {
            return new File(str);
        }
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        return new File(externalFilesDir, "interpretation");
    }

    /* JADX INFO: renamed from: c */
    public final String m99382c(Context context, byte[] bArr, String str, long j10) {
        context.getClass();
        bArr.getClass();
        if (bArr.length == 0) {
            C15836a.f84054a.m80962q("TtsAudioWavWriter").mo80959n("PCM 数据为空，取消保存", new Object[0]);
            return null;
        }
        File fileM99381b = m99381b(context, str);
        if (!fileM99381b.exists() && !fileM99381b.mkdirs()) {
            C15836a.f84054a.m80962q("TtsAudioWavWriter").mo80954b("创建保存目录失败: " + fileM99381b.getAbsolutePath(), new Object[0]);
            return null;
        }
        File file = new File(fileM99381b, m99380a(j10));
        try {
            m99383d(file, bArr, 16000, 1, 16);
            C15836a.f84054a.m80962q("TtsAudioWavWriter").mo80956h("TTS 音频已保存: " + file.getAbsolutePath() + " (" + bArr.length + " bytes)", new Object[0]);
            return file.getAbsolutePath();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("TtsAudioWavWriter").mo80955c(e10, "保存 TTS 音频失败", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m99383d(File file, byte[] bArr, int i10, int i11, int i12) throws IllegalAccessException, IOException, InvocationTargetException {
        int i13 = i12 / 8;
        int i14 = i10 * i11 * i13;
        int i15 = i13 * i11;
        int length = bArr.length;
        int i16 = length + 36;
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
            Charset charset = C19605c.f98122b;
            byte[] bytes = "RIFF".getBytes(charset);
            bytes.getClass();
            byteBufferOrder.put(bytes);
            byteBufferOrder.putInt(i16);
            byte[] bytes2 = "WAVE".getBytes(charset);
            bytes2.getClass();
            byteBufferOrder.put(bytes2);
            byte[] bytes3 = "fmt ".getBytes(charset);
            bytes3.getClass();
            byteBufferOrder.put(bytes3);
            byteBufferOrder.putInt(16);
            byteBufferOrder.putShort((short) 1);
            byteBufferOrder.putShort((short) i11);
            byteBufferOrder.putInt(i10);
            byteBufferOrder.putInt(i14);
            byteBufferOrder.putShort((short) i15);
            byteBufferOrder.putShort((short) i12);
            byte[] bytes4 = "data".getBytes(charset);
            bytes4.getClass();
            byteBufferOrder.put(bytes4);
            byteBufferOrder.putInt(length);
            fileOutputStream.write(byteBufferOrder.array());
            fileOutputStream.write(bArr);
            C20221e0 c20221e0 = C20221e0.f100007a;
            C15099c.m78093a(fileOutputStream, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(fileOutputStream, th2);
                throw th3;
            }
        }
    }
}
