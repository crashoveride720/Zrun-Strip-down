package com.theeasiestway.opus;

import android.util.Log;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class Opus {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "CodecOpus";

    static {
        try {
            System.loadLibrary("easyopus");
        } catch (Exception e10) {
            Log.e(TAG, "Couldn't load opus library: " + e10);
        }
    }

    private final native byte[] decode(byte[] bArr, int i10, int i11);

    private final native short[] decode(short[] sArr, int i10, int i11);

    public static /* synthetic */ byte[] decode$default(Opus opus, byte[] bArr, Constants.FrameSize frameSize, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return opus.decode(bArr, frameSize, i10);
    }

    private final native int decoderInit(int i10, int i11);

    private final native byte[] encode(byte[] bArr, int i10);

    private final native short[] encode(short[] sArr, int i10);

    private final native int encoderInit(int i10, int i11, int i12);

    private final native int encoderSetBitrate(int i10);

    private final native int encoderSetComplexity(int i10);

    public final native byte[] convert(short[] sArr);

    public final native short[] convert(byte[] bArr);

    public final byte[] decode(byte[] bArr, Constants.FrameSize frameSize, int i10) {
        bArr.getClass();
        frameSize.getClass();
        return decode(bArr, frameSize.getV(), i10);
    }

    public final int decoderInit(Constants.SampleRate sampleRate, Constants.Channels channels) {
        sampleRate.getClass();
        channels.getClass();
        return decoderInit(sampleRate.getV(), channels.getV());
    }

    public final native void decoderRelease();

    public final byte[] encode(byte[] bArr, Constants.FrameSize frameSize) {
        bArr.getClass();
        frameSize.getClass();
        return encode(bArr, frameSize.getV());
    }

    public final int encoderInit(Constants.SampleRate sampleRate, Constants.Channels channels, Constants.Application application) {
        sampleRate.getClass();
        channels.getClass();
        application.getClass();
        return encoderInit(sampleRate.getV(), channels.getV(), application.getV());
    }

    public final native void encoderRelease();

    public final int encoderSetBitrate(Constants.Bitrate bitrate) {
        bitrate.getClass();
        return encoderSetBitrate(bitrate.getV());
    }

    public final int encoderSetComplexity(Constants.Complexity complexity) {
        complexity.getClass();
        return encoderSetComplexity(complexity.getV());
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final String getTAG() {
            return Opus.TAG;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ short[] decode$default(Opus opus, short[] sArr, Constants.FrameSize frameSize, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return opus.decode(sArr, frameSize, i10);
    }

    public final short[] decode(short[] sArr, Constants.FrameSize frameSize, int i10) {
        sArr.getClass();
        frameSize.getClass();
        return decode(sArr, frameSize.getV(), i10);
    }

    public final short[] encode(short[] sArr, Constants.FrameSize frameSize) {
        sArr.getClass();
        frameSize.getClass();
        return encode(sArr, frameSize.getV());
    }
}
