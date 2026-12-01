package p421jl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import com.qix.library.utils.OtaConstant;
import com.zijun.zrun.MyApp;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: jl.i4 */
/* JADX INFO: loaded from: classes5.dex */
public class C14980i4 {

    /* JADX INFO: renamed from: jl.i4$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C14980i4 f81276a = new C14980i4();
    }

    /* JADX INFO: renamed from: e */
    public static C14980i4 m77502e() {
        return a.f81276a;
    }

    /* JADX INFO: renamed from: a */
    public final long m77503a(long j10) {
        return ((j10 / 2) * 1000000) / OtaConstant.SCAN_TIMEOUT;
    }

    /* JADX INFO: renamed from: b */
    public void m77504b(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppVoiceManager", "deleteTempOggFile: error " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public String m77505c(String str, String str2, String str3) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            C14997m.m77532b("WhatsAppVoiceManager", "downloadMedia: chatJid or messageId is empty");
            return null;
        }
        File file = new File(m77507f(), "whatsapp_media_" + System.currentTimeMillis() + str3);
        if (C15066z3.m77936p1().m78029i1(str, str2, file.getAbsolutePath())) {
            C14997m.m77533c("WhatsAppVoiceManager", "downloadMedia: success -> " + file.getAbsolutePath());
            return file.getAbsolutePath();
        }
        C14997m.m77532b("WhatsAppVoiceManager", "downloadMedia: failed, chat=" + str + ", msgId=" + str2);
        file.delete();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0128 A[Catch: all -> 0x00df, Exception -> 0x00e3, TryCatch #18 {Exception -> 0x00e3, blocks: (B:31:0x00be, B:33:0x00c4, B:48:0x011f, B:51:0x0128, B:52:0x0137, B:53:0x013e, B:55:0x0141, B:57:0x0147, B:59:0x014d, B:60:0x014f, B:63:0x0155, B:64:0x0166, B:65:0x016d, B:66:0x016e, B:70:0x0177, B:71:0x017e, B:72:0x0185, B:38:0x00e6, B:44:0x010a, B:45:0x0113, B:75:0x0194), top: B:150:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:54:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0141 A[Catch: all -> 0x00df, Exception -> 0x00e3, TryCatch #18 {Exception -> 0x00e3, blocks: (B:31:0x00be, B:33:0x00c4, B:48:0x011f, B:51:0x0128, B:52:0x0137, B:53:0x013e, B:55:0x0141, B:57:0x0147, B:59:0x014d, B:60:0x014f, B:63:0x0155, B:64:0x0166, B:65:0x016d, B:66:0x016e, B:70:0x0177, B:71:0x017e, B:72:0x0185, B:38:0x00e6, B:44:0x010a, B:45:0x0113, B:75:0x0194), top: B:150:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0147 A[Catch: all -> 0x00df, Exception -> 0x00e3, TryCatch #18 {Exception -> 0x00e3, blocks: (B:31:0x00be, B:33:0x00c4, B:48:0x011f, B:51:0x0128, B:52:0x0137, B:53:0x013e, B:55:0x0141, B:57:0x0147, B:59:0x014d, B:60:0x014f, B:63:0x0155, B:64:0x0166, B:65:0x016d, B:66:0x016e, B:70:0x0177, B:71:0x017e, B:72:0x0185, B:38:0x00e6, B:44:0x010a, B:45:0x0113, B:75:0x0194), top: B:150:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:59:0x014d A[Catch: all -> 0x00df, Exception -> 0x00e3, TryCatch #18 {Exception -> 0x00e3, blocks: (B:31:0x00be, B:33:0x00c4, B:48:0x011f, B:51:0x0128, B:52:0x0137, B:53:0x013e, B:55:0x0141, B:57:0x0147, B:59:0x014d, B:60:0x014f, B:63:0x0155, B:64:0x0166, B:65:0x016d, B:66:0x016e, B:70:0x0177, B:71:0x017e, B:72:0x0185, B:38:0x00e6, B:44:0x010a, B:45:0x0113, B:75:0x0194), top: B:150:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0155 A[Catch: all -> 0x00df, Exception -> 0x00e3, TryCatch #18 {Exception -> 0x00e3, blocks: (B:31:0x00be, B:33:0x00c4, B:48:0x011f, B:51:0x0128, B:52:0x0137, B:53:0x013e, B:55:0x0141, B:57:0x0147, B:59:0x014d, B:60:0x014f, B:63:0x0155, B:64:0x0166, B:65:0x016d, B:66:0x016e, B:70:0x0177, B:71:0x017e, B:72:0x0185, B:38:0x00e6, B:44:0x010a, B:45:0x0113, B:75:0x0194), top: B:150:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0174  */
    /* JADX WARN: Code duplicated, block: B:69:0x0176  */
    /* JADX WARN: Code duplicated, block: B:73:0x0186  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: d */
    public String m77506d(String str) throws Throwable {
        MediaMuxer mediaMuxer;
        ?? r11;
        String str2;
        ?? r10;
        ?? r12;
        char c10;
        ?? r13;
        int i10;
        long j10;
        ?? r14;
        int iDequeueOutputBuffer;
        ByteBuffer outputBuffer;
        ?? r15;
        ?? r16 = 0;
        String str3 = null;
        if (Build.VERSION.SDK_INT < 29) {
            C14997m.m77532b("WhatsAppVoiceManager", "encodePcmToOgg: need Android 10+ (MediaMuxer OGG)");
            return null;
        }
        if (str == null || str.isEmpty()) {
            C14997m.m77532b("WhatsAppVoiceManager", "encodePcmToOgg: pcm path is empty");
            return null;
        }
        File file = new File(str);
        if (file.exists()) {
            long j11 = 0;
            if (file.length() != 0) {
                String absolutePath = new File(m77507f(), "whatsapp_reply_" + System.currentTimeMillis() + ".ogg").getAbsolutePath();
                try {
                    MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/opus", 16000, 1);
                    mediaFormatCreateAudioFormat.setInteger("bitrate", 24000);
                    ?? CreateEncoderByType = MediaCodec.createEncoderByType("audio/opus");
                    try {
                        CreateEncoderByType.configure(mediaFormatCreateAudioFormat, null, null, 1);
                        CreateEncoderByType.start();
                        char c11 = 4;
                        mediaMuxer = new MediaMuxer(absolutePath, 4);
                        try {
                            ?? fileInputStream = new FileInputStream(file);
                            try {
                                try {
                                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                    int i11 = 3840;
                                    byte[] bArr = new byte[3840];
                                    int i12 = -1;
                                    ?? r17 = 0;
                                    int i13 = -1;
                                    ?? r18 = 0;
                                    boolean z10 = false;
                                    boolean z11 = false;
                                    while (r18 == 0) {
                                        str2 = str3;
                                        if (z10) {
                                            c10 = c11;
                                        } else {
                                            c10 = c11;
                                            try {
                                                int iDequeueInputBuffer = CreateEncoderByType.dequeueInputBuffer(10000L);
                                                if (iDequeueInputBuffer >= 0) {
                                                    ByteBuffer inputBuffer = CreateEncoderByType.getInputBuffer(iDequeueInputBuffer);
                                                    if (inputBuffer == null) {
                                                        throw new Exception("无法获取编码输入缓冲区");
                                                    }
                                                    inputBuffer.clear();
                                                    int i14 = fileInputStream.read(bArr, r17, Math.min(inputBuffer.remaining(), i11));
                                                    int i15 = i13;
                                                    try {
                                                        try {
                                                            long jM77503a = m77503a(j11);
                                                            if (i14 == i12) {
                                                                r14 = r17 == true ? 1 : 0;
                                                                i12 = i12;
                                                                i10 = i15;
                                                                bArr = bArr;
                                                                CreateEncoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, jM77503a, 4);
                                                                j10 = 10000;
                                                                z10 = true;
                                                            } else {
                                                                ?? r19 = r17;
                                                                inputBuffer.put(bArr, r19 == true ? 1 : 0, i14);
                                                                i10 = i15;
                                                                CreateEncoderByType.queueInputBuffer(iDequeueInputBuffer, 0, i14, jM77503a, 0);
                                                                j11 += (long) i14;
                                                                r13 = r19;
                                                            }
                                                            iDequeueOutputBuffer = CreateEncoderByType.dequeueOutputBuffer(bufferInfo, j10);
                                                            if (iDequeueOutputBuffer == -2) {
                                                                if (z11) {
                                                                    throw new Exception("编码格式重复变化");
                                                                }
                                                                int iAddTrack = mediaMuxer.addTrack(CreateEncoderByType.getOutputFormat());
                                                                mediaMuxer.start();
                                                                i13 = iAddTrack;
                                                                z11 = true;
                                                            } else if (iDequeueOutputBuffer >= 0) {
                                                                outputBuffer = CreateEncoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                                                if (outputBuffer == null) {
                                                                    throw new Exception("无法获取编码输出缓冲区");
                                                                }
                                                                if ((bufferInfo.flags & 2) != 0) {
                                                                    bufferInfo.size = r14;
                                                                }
                                                                if (bufferInfo.size > 0) {
                                                                    if (!z11) {
                                                                        throw new Exception("OGG 封装器尚未启动");
                                                                    }
                                                                    outputBuffer.position(bufferInfo.offset);
                                                                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                                                    mediaMuxer.writeSampleData(i10, outputBuffer, bufferInfo);
                                                                }
                                                                if ((bufferInfo.flags & 4) != 0) {
                                                                    r15 = 1;
                                                                } else {
                                                                    r15 = r14;
                                                                }
                                                                CreateEncoderByType.releaseOutputBuffer(iDequeueOutputBuffer, r14);
                                                                i13 = i10;
                                                                r18 = r15;
                                                            } else {
                                                                i13 = i10;
                                                            }
                                                            r17 = r14;
                                                            bArr = bArr;
                                                            str3 = str2;
                                                            c11 = c10;
                                                            i12 = i12;
                                                            i11 = 3840;
                                                            r18 = r18;
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            r10 = fileInputStream;
                                                            r12 = CreateEncoderByType;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        r16 = fileInputStream;
                                                        r11 = CreateEncoderByType;
                                                        if (r16 != 0) {
                                                            try {
                                                                r16.close();
                                                            } catch (Exception unused) {
                                                            }
                                                        }
                                                        if (r11 != 0) {
                                                            try {
                                                                r11.stop();
                                                            } catch (Exception unused2) {
                                                            }
                                                            r11.release();
                                                        }
                                                        if (mediaMuxer == null) {
                                                            throw th;
                                                        }
                                                        try {
                                                            mediaMuxer.stop();
                                                        } catch (Exception unused3) {
                                                        }
                                                        mediaMuxer.release();
                                                        throw th;
                                                    }
                                                    C14997m.m77532b("WhatsAppVoiceManager", "encodePcmToOgg: error " + e.getMessage());
                                                    new File(absolutePath).delete();
                                                    if (r10 != 0) {
                                                        try {
                                                            r10.close();
                                                        } catch (Exception unused4) {
                                                        }
                                                    }
                                                    if (r12 != 0) {
                                                        try {
                                                            r12.stop();
                                                        } catch (Exception unused5) {
                                                        }
                                                        r12.release();
                                                    }
                                                    if (mediaMuxer != null) {
                                                        try {
                                                            mediaMuxer.stop();
                                                        } catch (Exception unused6) {
                                                        }
                                                        mediaMuxer.release();
                                                    }
                                                    return str2;
                                                }
                                                j10 = 10000;
                                                r14 = r13;
                                                iDequeueOutputBuffer = CreateEncoderByType.dequeueOutputBuffer(bufferInfo, j10);
                                                if (iDequeueOutputBuffer == -2) {
                                                    if (z11) {
                                                        throw new Exception("编码格式重复变化");
                                                    }
                                                    int iAddTrack2 = mediaMuxer.addTrack(CreateEncoderByType.getOutputFormat());
                                                    mediaMuxer.start();
                                                    i13 = iAddTrack2;
                                                    z11 = true;
                                                } else if (iDequeueOutputBuffer >= 0) {
                                                    outputBuffer = CreateEncoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                                    if (outputBuffer == null) {
                                                        throw new Exception("无法获取编码输出缓冲区");
                                                    }
                                                    if ((bufferInfo.flags & 2) != 0) {
                                                        bufferInfo.size = r14;
                                                    }
                                                    if (bufferInfo.size > 0) {
                                                        if (!z11) {
                                                            throw new Exception("OGG 封装器尚未启动");
                                                        }
                                                        outputBuffer.position(bufferInfo.offset);
                                                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                                        mediaMuxer.writeSampleData(i10, outputBuffer, bufferInfo);
                                                    }
                                                    if ((bufferInfo.flags & 4) != 0) {
                                                        r15 = 1;
                                                    } else {
                                                        r15 = r14;
                                                    }
                                                    CreateEncoderByType.releaseOutputBuffer(iDequeueOutputBuffer, r14);
                                                    i13 = i10;
                                                    r18 = r15;
                                                } else {
                                                    i13 = i10;
                                                }
                                                r17 = r14;
                                                bArr = bArr;
                                                str3 = str2;
                                                c11 = c10;
                                                i12 = i12;
                                                i11 = 3840;
                                                r18 = r18;
                                            } catch (Exception e11) {
                                                e = e11;
                                                r10 = fileInputStream;
                                                r12 = CreateEncoderByType;
                                            }
                                        }
                                        r13 = r17;
                                        i10 = i13;
                                        j10 = 10000;
                                        r14 = r13;
                                        iDequeueOutputBuffer = CreateEncoderByType.dequeueOutputBuffer(bufferInfo, j10);
                                        if (iDequeueOutputBuffer == -2) {
                                            if (z11) {
                                                throw new Exception("编码格式重复变化");
                                            }
                                            int iAddTrack3 = mediaMuxer.addTrack(CreateEncoderByType.getOutputFormat());
                                            mediaMuxer.start();
                                            i13 = iAddTrack3;
                                            z11 = true;
                                        } else if (iDequeueOutputBuffer >= 0) {
                                            outputBuffer = CreateEncoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                            if (outputBuffer == null) {
                                                throw new Exception("无法获取编码输出缓冲区");
                                            }
                                            if ((bufferInfo.flags & 2) != 0) {
                                                bufferInfo.size = r14;
                                            }
                                            if (bufferInfo.size > 0) {
                                                if (!z11) {
                                                    throw new Exception("OGG 封装器尚未启动");
                                                }
                                                outputBuffer.position(bufferInfo.offset);
                                                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                                mediaMuxer.writeSampleData(i10, outputBuffer, bufferInfo);
                                            }
                                            if ((bufferInfo.flags & 4) != 0) {
                                                r15 = 1;
                                            } else {
                                                r15 = r14;
                                            }
                                            CreateEncoderByType.releaseOutputBuffer(iDequeueOutputBuffer, r14);
                                            i13 = i10;
                                            r18 = r15;
                                        } else {
                                            i13 = i10;
                                        }
                                        r17 = r14;
                                        bArr = bArr;
                                        str3 = str2;
                                        c11 = c10;
                                        i12 = i12;
                                        i11 = 3840;
                                        r18 = r18;
                                    }
                                    C14997m.m77533c("WhatsAppVoiceManager", "encodePcmToOgg: success -> " + absolutePath);
                                    try {
                                        fileInputStream.close();
                                    } catch (Exception unused7) {
                                    }
                                    try {
                                        CreateEncoderByType.stop();
                                    } catch (Exception unused8) {
                                    }
                                    CreateEncoderByType.release();
                                    try {
                                        mediaMuxer.stop();
                                    } catch (Exception unused9) {
                                    }
                                    mediaMuxer.release();
                                    return absolutePath;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                str2 = null;
                                r10 = fileInputStream;
                                r12 = CreateEncoderByType;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            str2 = null;
                            r10 = 0;
                            r12 = CreateEncoderByType;
                        } catch (Throwable th4) {
                            th = th4;
                            r11 = CreateEncoderByType;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        str2 = null;
                        mediaMuxer = null;
                        r10 = 0;
                        r12 = CreateEncoderByType;
                    } catch (Throwable th5) {
                        th = th5;
                        mediaMuxer = null;
                        r16 = 0;
                        r11 = CreateEncoderByType;
                    }
                } catch (Exception e15) {
                    e = e15;
                    str2 = null;
                    mediaMuxer = null;
                    r10 = 0;
                    r12 = 0;
                } catch (Throwable th6) {
                    th = th6;
                    mediaMuxer = null;
                    r16 = 0;
                    r11 = 0;
                }
            }
        }
        C14997m.m77532b("WhatsAppVoiceManager", "encodePcmToOgg: pcm file not exists or empty: ".concat(str));
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final File m77507f() {
        File file = new File(MyApp.f69527f.m66896a().getFilesDir(), "whatsapp_media");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public C14980i4() {
    }
}
