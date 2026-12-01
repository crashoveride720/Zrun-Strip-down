package com.baidu.p055ar;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.baidu.p055ar.record.EncoderParams;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.hs */
/* JADX INFO: loaded from: classes.dex */
public class C3194hs extends AbstractC3195ht {
    private static final String TAG = "hs";

    /* JADX INFO: renamed from: xr */
    private long f15145xr = 0;

    @Override // com.baidu.p055ar.AbstractC3195ht
    /* JADX INFO: renamed from: N */
    public /* bridge */ /* synthetic */ void mo14055N(boolean z10) {
        super.mo14055N(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m14057a(EncoderParams encoderParams, C3197hv c3197hv) {
        boolean z10 = false;
        if (encoderParams != null && c3197hv != null) {
            this.f15148xu = c3197hv;
            MediaFormat mediaFormat = new MediaFormat();
            mediaFormat.setString("mime", encoderParams.getAudioCodec());
            mediaFormat.setInteger("aac-profile", 2);
            mediaFormat.setInteger("sample-rate", encoderParams.getAudioSampleRate());
            mediaFormat.setInteger("channel-count", encoderParams.getAudioChannel());
            mediaFormat.setInteger("bitrate", encoderParams.getAudioBitrate());
            mediaFormat.setInteger("max-input-size", encoderParams.getAudioFrameSize());
            try {
                MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(encoderParams.getAudioCodec());
                this.f15149xv = mediaCodecCreateEncoderByType;
                mediaCodecCreateEncoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
                if (encoderParams.isVideoIncluded()) {
                    this.f15152xy = false;
                } else {
                    this.f15152xy = true;
                }
                z10 = true;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        InterfaceC3196hu interfaceC3196hu = this.f15151xx;
        if (interfaceC3196hu != null) {
            interfaceC3196hu.mo14068a(z10, null);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3195ht
    /* JADX INFO: renamed from: fE */
    public void mo14059fE() {
        if (this.f15153xz == 0) {
            this.f15153xz = this.f15150xw.presentationTimeUs;
        }
        MediaCodec.BufferInfo bufferInfo = this.f15150xw;
        long j10 = bufferInfo.presentationTimeUs - this.f15153xz;
        bufferInfo.presentationTimeUs = j10;
        long j11 = this.f15145xr;
        if (j10 < j11) {
            long j12 = j11 + 10000;
            this.f15145xr = j12;
            bufferInfo.presentationTimeUs = j12;
        }
        this.f15145xr = bufferInfo.presentationTimeUs;
        C3264kf.m14459c(TAG, "syncTimestamp mAudioEncoder = " + this.f15150xw.size + "|" + this.f15150xw.presentationTimeUs);
    }

    @Override // com.baidu.p055ar.AbstractC3195ht
    /* JADX INFO: renamed from: fF */
    public /* bridge */ /* synthetic */ void mo14060fF() {
        super.mo14060fF();
    }

    @Override // com.baidu.p055ar.AbstractC3195ht
    /* JADX INFO: renamed from: fG */
    public /* bridge */ /* synthetic */ void mo14061fG() {
        super.mo14061fG();
    }

    @Override // com.baidu.p055ar.AbstractC3195ht
    /* JADX INFO: renamed from: fH */
    public /* bridge */ /* synthetic */ void mo14062fH() {
        super.mo14062fH();
    }

    @Override // com.baidu.p055ar.AbstractC3195ht
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo14056a(InterfaceC3196hu interfaceC3196hu) {
        super.mo14056a(interfaceC3196hu);
    }

    @Override // com.baidu.p055ar.AbstractC3195ht
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo14058a(boolean z10, ByteBuffer byteBuffer, int i10, long j10) {
        super.mo14058a(z10, byteBuffer, i10, j10);
    }
}
