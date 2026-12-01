package com.artillery.wechat.helper;

import com.artillery.wechat.model.AudioJson2TextBody;
import com.p259uc.crashsdk.export.LogType;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Locale;
import jo.C15099c;
import jo.C15110n;
import kotlin.jvm.internal.C15526s;
import p443ko.C15489c;
import p490n6.C16412h0;
import p614rp.C18229i;
import p614rp.C18230i0;
import p687vo.C19601a;
import p687vo.C19605c;
import p687vo.C19606c0;
import p765yn.C20792l;

/* JADX INFO: renamed from: com.artillery.wechat.helper.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2784i0 {

    /* JADX INFO: renamed from: a */
    public static final C2784i0 f13388a = new C2784i0();

    /* JADX INFO: renamed from: a */
    public final byte[] m12266a(byte[] bArr) {
        if (bArr.length >= 44 && m12267b(bArr)) {
            int i10 = 8;
            int i11 = 4;
            if (C15526s.m79938b(new String(bArr, 8, 4, C19605c.f98126f), "WAVE")) {
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                if (m12263a(byteBufferOrder, 4) != ((long) bArr.length) - ((long) 8)) {
                    C16412h0.m82600a("WAV 长度与文件头不一致");
                    return null;
                }
                int i12 = 12;
                boolean z10 = false;
                byte[] bArrM97624k = null;
                while (i12 < bArr.length) {
                    if (bArr.length - i12 < i10) {
                        C16412h0.m82600a("WAV 块头不完整");
                        return null;
                    }
                    String str = new String(bArr, i12, i11, C19605c.f98126f);
                    long jM12263a = m12263a(byteBufferOrder, i12 + 4);
                    int i13 = i12 + 8;
                    long j10 = ((long) i13) + jM12263a;
                    long j11 = (jM12263a % ((long) 2)) + j10;
                    boolean z11 = z10;
                    if (j11 > bArr.length) {
                        C16412h0.m82600a("WAV 块数据不完整");
                        return null;
                    }
                    if (!C15526s.m79938b(str, "fmt ")) {
                        if (C15526s.m79938b(str, "data")) {
                            if (bArrM97624k != null || jM12263a > 1920000) {
                                C16412h0.m82600a("WAV 数据块重复或超过 60 秒");
                                return null;
                            }
                            bArrM97624k = C20792l.m97624k(bArr, i13, (int) j10);
                        }
                        z10 = z11;
                    } else {
                        if (z11 || jM12263a < 16) {
                            C16412h0.m82600a("WAV 格式块无效");
                            return null;
                        }
                        if (byteBufferOrder.getShort(i13) != 1 || byteBufferOrder.getShort(i12 + 10) != 1 || byteBufferOrder.getInt(i12 + 12) != 16000 || byteBufferOrder.getInt(i12 + 16) != 32000 || byteBufferOrder.getShort(i12 + 20) != 2 || byteBufferOrder.getShort(i12 + 22) != 16) {
                            C16412h0.m82600a("平台语音识别要求 WAV 为 16kHz、16-bit PCM、单声道");
                            return null;
                        }
                        z10 = true;
                    }
                    i12 = (int) j11;
                    i10 = 8;
                    i11 = 4;
                }
                if (z10 && bArrM97624k != null) {
                    return m12268c(bArrM97624k);
                }
                C16412h0.m82600a("WAV 缺少格式块或音频数据");
                return null;
            }
        }
        C16412h0.m82600a("WAV 文件头无效");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12267b(byte[] bArr) {
        return bArr.length >= 4 && C15526s.m79938b(new String(bArr, 0, 4, C19605c.f98126f), "RIFF");
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m12268c(byte[] bArr) {
        bArr.getClass();
        if (bArr.length == 0 || bArr.length % 2 != 0) {
            C16412h0.m82600a("16-bit PCM 必须包含完整采样且不能为空");
            return null;
        }
        if (bArr.length > 1920000) {
            C16412h0.m82600a("语音时长不能超过 60 秒");
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(bArr.length + 44).order(ByteOrder.LITTLE_ENDIAN);
        Charset charset = C19605c.f98126f;
        byte[] bytes = "RIFF".getBytes(charset);
        bytes.getClass();
        byteBufferOrder.put(bytes);
        byteBufferOrder.putInt(bArr.length + 36);
        byte[] bytes2 = "WAVEfmt ".getBytes(charset);
        bytes2.getClass();
        byteBufferOrder.put(bytes2);
        byteBufferOrder.putInt(16);
        byteBufferOrder.putShort((short) 1);
        byteBufferOrder.putShort((short) 1);
        byteBufferOrder.putInt(16000);
        byteBufferOrder.putInt(LogType.UNEXP_KNOWN_REASON);
        byteBufferOrder.putShort((short) 2);
        byteBufferOrder.putShort((short) 16);
        byte[] bytes3 = "data".getBytes(charset);
        bytes3.getClass();
        byteBufferOrder.put(bytes3);
        byteBufferOrder.putInt(bArr.length);
        byteBufferOrder.put(bArr);
        byte[] bArrArray = byteBufferOrder.array();
        bArrArray.getClass();
        return bArrArray;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX INFO: renamed from: a */
    public final String m12265a(File file) {
        byte[] bArrM12266a;
        file.getClass();
        if (file.isFile()) {
            long length = file.length();
            if (1 <= length && length < 2097153) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 >= 0) {
                            if (byteArrayOutputStream.size() + i10 <= 2097152) {
                                byteArrayOutputStream.write(bArr, 0, i10);
                            } else {
                                throw new IllegalArgumentException("语音文件超过 2 MiB");
                            }
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            C15099c.m78093a(fileInputStream, null);
                            if (C19606c0.m93815H(C15110n.m78133x(file), "wav", true)) {
                                byteArray.getClass();
                                bArrM12266a = m12266a(byteArray);
                            } else {
                                byteArray.getClass();
                                if (!m12267b(byteArray)) {
                                    if (!C19606c0.m93815H(C15110n.m78133x(file), "pcm", true)) {
                                        C18229i.m88596a("平台语音识别仅支持 .pcm 或 WAV 文件，不支持 ", C15110n.m78133x(file));
                                        return null;
                                    }
                                    bArrM12266a = m12268c(byteArray);
                                } else {
                                    byteArray.getClass();
                                    bArrM12266a = m12266a(byteArray);
                                }
                            }
                            return C15489c.m79856l(C15489c.f83299f, bArrM12266a, 0, 0, 6, null);
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(fileInputStream, th2);
                        throw th3;
                    }
                }
            }
        }
        C16412h0.m82600a("语音文件不存在、为空或超过 2 MiB");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final String m12264a(AudioJson2TextBody audioJson2TextBody) {
        audioJson2TextBody.getClass();
        if (audioJson2TextBody.speech.length() <= 2927276) {
            String lowerCase = audioJson2TextBody.format.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!C15526s.m79938b(lowerCase, "pcm") && !C15526s.m79938b(lowerCase, "wav")) {
                C18230i0.m88597a("平台语音识别仅支持 PCM 或 WAV 输入，不支持 ", audioJson2TextBody.format);
                return null;
            }
            if (audioJson2TextBody.rate == 16000 && audioJson2TextBody.channel == 1) {
                if (!C19606c0.m93828U(audioJson2TextBody.speech, "data:", false, 2, null)) {
                    C15489c.a aVar = C15489c.f83299f;
                    String str = audioJson2TextBody.speech;
                    StringBuilder sb2 = new StringBuilder();
                    for (int i10 = 0; i10 < str.length(); i10++) {
                        char cCharAt = str.charAt(i10);
                        if (!C19601a.m93796c(cCharAt)) {
                            sb2.append(cCharAt);
                        }
                    }
                    byte[] bArrM79854g = C15489c.m79854g(aVar, sb2.toString(), 0, 0, 6, null);
                    if (bArrM79854g.length <= 2097152) {
                        return C15489c.m79856l(C15489c.f83299f, C15526s.m79938b(lowerCase, "pcm") ? m12268c(bArrM79854g) : m12266a(bArrM79854g), 0, 0, 6, null);
                    }
                    C16412h0.m82600a("语音数据过大");
                    return null;
                }
                C16412h0.m82600a("语音 Base64 不应携带 data: 前缀");
                return null;
            }
            C16412h0.m82600a("平台语音识别要求 16kHz、16-bit PCM、单声道");
            return null;
        }
        C16412h0.m82600a("语音 Base64 数据过大");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static final long m12263a(ByteBuffer byteBuffer, int i10) {
        return ((long) byteBuffer.getInt(i10)) & 4294967295L;
    }
}
