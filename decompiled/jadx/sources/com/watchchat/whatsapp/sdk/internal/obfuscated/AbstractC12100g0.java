package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.SystemClock;
import android.view.Surface;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p015ak.C0315s1;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.g0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12100g0 {
    /* JADX INFO: renamed from: a */
    public static C12098f0 m66516a(File file) throws Throwable {
        MediaFormat trackFormat;
        long j10;
        int iDequeueInputBuffer;
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaCodec mediaCodec = null;
        try {
            mediaExtractor.setDataSource(file.getAbsolutePath());
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= mediaExtractor.getTrackCount()) {
                    trackFormat = null;
                    break;
                }
                trackFormat = mediaExtractor.getTrackFormat(i11);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("audio/")) {
                    mediaExtractor.selectTrack(i11);
                    break;
                }
                i11++;
            }
            if (trackFormat == null) {
                throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "selected file has no supported audio track");
            }
            if (trackFormat.containsKey("durationUs") && trackFormat.getLong("durationUs") > 120000000) {
                throw new WaException(WaErrorCode.MEDIA_TOO_LARGE, "voice conversion is limited to two minutes");
            }
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
            try {
                mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                mediaCodecCreateDecoderByType.start();
                int integer = trackFormat.getInteger("sample-rate");
                int integer2 = trackFormat.getInteger("channel-count");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                long jElapsedRealtime = SystemClock.elapsedRealtime() + 120000;
                boolean z10 = false;
                boolean z11 = false;
                while (!z10) {
                    if (SystemClock.elapsedRealtime() > jElapsedRealtime) {
                        throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "audio decoding timed out");
                    }
                    if (z11 || (iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L)) < 0) {
                        j10 = 10000;
                    } else {
                        ByteBuffer inputBuffer = mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                        if (inputBuffer == null) {
                            throw new IOException("decoder input unavailable");
                        }
                        inputBuffer.clear();
                        int sampleData = mediaExtractor.readSampleData(inputBuffer, i10);
                        if (sampleData < 0) {
                            j10 = 10000;
                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                            z11 = true;
                        } else {
                            j10 = 10000;
                            mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, Math.max(0L, mediaExtractor.getSampleTime()), 0);
                            mediaExtractor.advance();
                        }
                    }
                    int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, j10);
                    if (iDequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = mediaCodecCreateDecoderByType.getOutputFormat();
                        if (byteArrayOutputStream.size() != 0) {
                            throw new IOException("audio format changed midstream");
                        }
                        int integer3 = outputFormat.getInteger("sample-rate");
                        int integer4 = outputFormat.getInteger("channel-count");
                        if (outputFormat.containsKey("pcm-encoding") && outputFormat.getInteger("pcm-encoding") != 2) {
                            throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "device returned unsupported PCM encoding");
                        }
                        integer = integer3;
                        integer2 = integer4;
                    } else if (iDequeueOutputBuffer >= 0) {
                        if (bufferInfo.size <= 0) {
                            byteArrayOutputStream = byteArrayOutputStream;
                        } else {
                            if (byteArrayOutputStream.size() + bufferInfo.size > 25165824) {
                                throw new WaException(WaErrorCode.MEDIA_TOO_LARGE, "decoded audio exceeds the conversion limit");
                            }
                            ByteBuffer outputBuffer = mediaCodecCreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                            if (outputBuffer == null) {
                                throw new IOException("decoder output unavailable");
                            }
                            outputBuffer.position(bufferInfo.offset);
                            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                            byte[] bArr = new byte[bufferInfo.size];
                            outputBuffer.get(bArr);
                            byteArrayOutputStream = byteArrayOutputStream;
                            byteArrayOutputStream.write(bArr);
                        }
                        z10 = (bufferInfo.flags & 4) != 0;
                        mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        i10 = 0;
                    }
                    byteArrayOutputStream = byteArrayOutputStream;
                    i10 = 0;
                }
                if (byteArrayOutputStream.size() == 0 || integer <= 0 || integer2 < 1 || integer2 > 2) {
                    throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "audio track could not be decoded to mono or stereo PCM");
                }
                C12098f0 c12098f0 = new C12098f0(byteArrayOutputStream.toByteArray(), integer, integer2);
                try {
                    mediaCodecCreateDecoderByType.stop();
                } catch (RuntimeException unused) {
                }
                mediaCodecCreateDecoderByType.release();
                mediaExtractor.release();
                return c12098f0;
            } catch (Throwable th2) {
                th = th2;
                mediaCodec = mediaCodecCreateDecoderByType;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (RuntimeException unused2) {
                    }
                    mediaCodec.release();
                }
                mediaExtractor.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m66520b(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        fileInputStream.close();
                        return byteArray;
                    }
                    if (byteArrayOutputStream.size() + i10 > 16777216) {
                        throw new WaException(WaErrorCode.MEDIA_TOO_LARGE, "converted voice exceeds the limit");
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            try {
                fileInputStream.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66517a(File file, byte[] bArr) throws Throwable {
        long j10;
        int iDequeueInputBuffer;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/opus", 48000, 1);
        mediaFormatCreateAudioFormat.setInteger("bitrate", 24000);
        boolean z10 = false;
        String strFindEncoderForFormat = new MediaCodecList(0).findEncoderForFormat(mediaFormatCreateAudioFormat);
        if (strFindEncoderForFormat == null) {
            C0315s1.m1252a(WaErrorCode.UNSUPPORTED_MEDIA, "this device has no Opus encoder");
            return;
        }
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(strFindEncoderForFormat);
        MediaMuxer mediaMuxer = null;
        try {
            mediaCodecCreateByCodecName.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            mediaCodecCreateByCodecName.start();
            char c10 = 4;
            MediaMuxer mediaMuxer2 = new MediaMuxer(file.getAbsolutePath(), 4);
            try {
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                long jElapsedRealtime = SystemClock.elapsedRealtime() + 120000;
                boolean z11 = false;
                boolean z12 = false;
                boolean z13 = false;
                int iAddTrack = -1;
                int i10 = 0;
                while (!z11) {
                    try {
                        if (SystemClock.elapsedRealtime() > jElapsedRealtime) {
                            throw new WaException(WaErrorCode.UNSUPPORTED_MEDIA, "audio encoding timed out");
                        }
                        if (z13 || (iDequeueInputBuffer = mediaCodecCreateByCodecName.dequeueInputBuffer(10000L)) < 0) {
                            j10 = 10000;
                            i10 = i10;
                        } else {
                            ByteBuffer inputBuffer = mediaCodecCreateByCodecName.getInputBuffer(iDequeueInputBuffer);
                            if (inputBuffer == null) {
                                throw new IOException("encoder input unavailable");
                            }
                            inputBuffer.clear();
                            if (i10 >= bArr.length) {
                                j10 = 10000;
                                mediaCodecCreateByCodecName.queueInputBuffer(iDequeueInputBuffer, 0, 0, (((long) (bArr.length / 2)) * 1000000) / 48000, 4);
                                i10 = i10;
                                z13 = true;
                            } else {
                                int i11 = i10;
                                j10 = 10000;
                                int iMin = Math.min(ScreenUtil.DEFAULT_HEIGHT, Math.min(inputBuffer.capacity(), bArr.length - i11));
                                inputBuffer.put(bArr, i11, iMin);
                                mediaCodecCreateByCodecName.queueInputBuffer(iDequeueInputBuffer, 0, iMin, (((long) (i11 / 2)) * 1000000) / 48000, 0);
                                i10 = i11 + iMin;
                            }
                        }
                        int iDequeueOutputBuffer = mediaCodecCreateByCodecName.dequeueOutputBuffer(bufferInfo, j10);
                        if (iDequeueOutputBuffer == -2) {
                            if (z12) {
                                throw new IOException("encoder format changed twice");
                            }
                            iAddTrack = mediaMuxer2.addTrack(mediaCodecCreateByCodecName.getOutputFormat());
                            mediaMuxer2.start();
                            z12 = true;
                        } else if (iDequeueOutputBuffer >= 0) {
                            if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                                if (!z12) {
                                    throw new IOException("Opus output before Ogg track");
                                }
                                ByteBuffer outputBuffer = mediaCodecCreateByCodecName.getOutputBuffer(iDequeueOutputBuffer);
                                if (outputBuffer == null) {
                                    throw new IOException("encoder output unavailable");
                                }
                                outputBuffer.position(bufferInfo.offset);
                                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                mediaMuxer2.writeSampleData(iAddTrack, outputBuffer, bufferInfo);
                            }
                            z11 = (bufferInfo.flags & 4) != 0;
                            mediaCodecCreateByCodecName.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z10 = z12;
                        mediaMuxer = mediaMuxer2;
                        if (mediaMuxer != null) {
                            if (z10) {
                                try {
                                    mediaMuxer.stop();
                                } catch (RuntimeException unused) {
                                }
                            }
                            mediaMuxer.release();
                        }
                        try {
                            mediaCodecCreateByCodecName.stop();
                        } catch (RuntimeException unused2) {
                        }
                        mediaCodecCreateByCodecName.release();
                        throw th;
                    }
                }
                if (!z12) {
                    throw new IOException("Ogg track was not created");
                }
                mediaMuxer2.stop();
                mediaMuxer2.release();
                try {
                    mediaCodecCreateByCodecName.stop();
                } catch (RuntimeException unused3) {
                }
                mediaCodecCreateByCodecName.release();
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66518a(byte[] bArr) {
        if (bArr != null && bArr.length >= 24 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
            for (int i10 = 0; i10 + 8 <= Math.min(bArr.length, 1024); i10++) {
                if (bArr[i10] == 79 && bArr[i10 + 1] == 112 && bArr[i10 + 2] == 117 && bArr[i10 + 3] == 115 && bArr[i10 + 4] == 72 && bArr[i10 + 5] == 101 && bArr[i10 + 6] == 97 && bArr[i10 + 7] == 100) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m66519a(C12098f0 c12098f0) {
        byte[] bArr = c12098f0.f69097a;
        int length = bArr.length / (c12098f0.f69099c * 2);
        long j10 = (((long) length) * 48000) / ((long) c12098f0.f69098b);
        if (j10 <= 0 || j10 > 5760000) {
            C0315s1.m1252a(WaErrorCode.MEDIA_TOO_LARGE, "voice conversion is limited to two minutes");
            return null;
        }
        byte[] bArr2 = new byte[((int) j10) * 2];
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        for (int i10 = 0; i10 < j10; i10++) {
            double d10 = (((double) i10) * ((double) c12098f0.f69098b)) / 48000.0d;
            int i11 = length - 1;
            int iMin = Math.min(i11, (int) d10);
            int iMin2 = Math.min(i11, iMin + 1);
            double d11 = d10 - ((double) iMin);
            int i12 = c12098f0.f69099c;
            int i13 = iMin * i12 * 2;
            int i14 = byteBufferOrder.getShort(i13);
            if (i12 != 1) {
                i14 = (byteBufferOrder.getShort(i13 + 2) + i14) / 2;
            }
            int i15 = c12098f0.f69099c;
            int i16 = iMin2 * i15 * 2;
            int i17 = byteBufferOrder.getShort(i16);
            if (i15 != 1) {
                i17 = (byteBufferOrder.getShort(i16 + 2) + i17) / 2;
            }
            short sRound = (short) Math.round((((double) (i17 - i14)) * d11) + ((double) i14));
            int i18 = i10 * 2;
            bArr2[i18] = (byte) sRound;
            bArr2[i18 + 1] = (byte) (sRound >>> 8);
        }
        return bArr2;
    }
}
