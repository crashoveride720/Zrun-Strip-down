package com.baidu.p055ar;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.baidu.p055ar.record.EncoderParams;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.hx */
/* JADX INFO: loaded from: classes.dex */
public class C3199hx extends AbstractC3195ht {
    private static final String TAG = "hx";

    /* JADX INFO: renamed from: xC */
    private Surface f15158xC;

    @Override // com.baidu.p055ar.AbstractC3195ht
    /* JADX INFO: renamed from: N */
    public /* bridge */ /* synthetic */ void mo14055N(boolean z10) {
        super.mo14055N(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m14078a(EncoderParams encoderParams, C3197hv c3197hv) {
        boolean z10;
        if (encoderParams == null || c3197hv == null) {
            z10 = false;
        } else {
            this.f15148xu = c3197hv;
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(encoderParams.getVideoCodec(), encoderParams.getVideoWidth(), encoderParams.getVideoHeight());
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            mediaFormatCreateVideoFormat.setInteger("bitrate", encoderParams.getVideoBitrate());
            mediaFormatCreateVideoFormat.setInteger("frame-rate", encoderParams.getVideoFrameRate());
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", encoderParams.getVideoIFrameInterval());
            try {
                MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(encoderParams.getVideoCodec());
                this.f15149xv = mediaCodecCreateEncoderByType;
                z10 = true;
                mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                this.f15158xC = this.f15149xv.createInputSurface();
                this.f15152xy = true;
            } catch (Exception e10) {
                e10.printStackTrace();
                z10 = false;
            }
        }
        InterfaceC3196hu interfaceC3196hu = this.f15151xx;
        if (interfaceC3196hu != null) {
            interfaceC3196hu.mo14068a(z10, this.f15158xC);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3195ht
    /* JADX INFO: renamed from: fE */
    public void mo14059fE() {
        if (this.f15153xz == 0) {
            this.f15153xz = this.f15150xw.presentationTimeUs;
        }
        this.f15150xw.presentationTimeUs -= this.f15153xz;
        C3264kf.m14459c(TAG, "syncTimestamp mVideoEncoder = " + this.f15150xw.size + "|" + this.f15150xw.presentationTimeUs);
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
