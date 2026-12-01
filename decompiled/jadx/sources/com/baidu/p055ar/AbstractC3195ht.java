package com.baidu.p055ar;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.ht */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3195ht {
    private static final String TAG = "ht";

    /* JADX INFO: renamed from: xu */
    protected C3197hv f15148xu;

    /* JADX INFO: renamed from: xv */
    protected MediaCodec f15149xv;

    /* JADX INFO: renamed from: xx */
    protected InterfaceC3196hu f15151xx;

    /* JADX INFO: renamed from: xy */
    protected boolean f15152xy;

    /* JADX INFO: renamed from: xs */
    private int f15146xs = -1;

    /* JADX INFO: renamed from: xt */
    private boolean f15147xt = false;

    /* JADX INFO: renamed from: xz */
    protected long f15153xz = 0;

    /* JADX INFO: renamed from: xw */
    protected MediaCodec.BufferInfo f15150xw = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: O */
    private void m14063O(boolean z10) {
        ByteBuffer[] outputBuffers;
        int iDequeueOutputBuffer;
        String str;
        C3264kf.m14459c(TAG, "drainEncoder endOfStream = " + z10);
        try {
            outputBuffers = this.f15149xv.getOutputBuffers();
        } catch (Exception e10) {
            e10.printStackTrace();
            outputBuffers = null;
        }
        if (outputBuffers == null) {
            return;
        }
        while (true) {
            try {
                iDequeueOutputBuffer = this.f15149xv.dequeueOutputBuffer(this.f15150xw, 10000L);
            } catch (Exception e11) {
                e11.printStackTrace();
                iDequeueOutputBuffer = 0;
            }
            String str2 = TAG;
            C3264kf.m14459c(str2, "drainEncoder encoderStatus = " + iDequeueOutputBuffer);
            if (iDequeueOutputBuffer == -1) {
                if (!z10) {
                    return;
                } else {
                    C3264kf.m14459c(str2, "no output available, spinning to await EOS");
                }
            } else if (iDequeueOutputBuffer == -3) {
                outputBuffers = this.f15149xv.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                if (this.f15148xu.m14072fI()) {
                    str = "format changed twice!!!!";
                    C3264kf.m14458b(str2, str);
                    return;
                }
                MediaFormat outputFormat = this.f15149xv.getOutputFormat();
                C3264kf.m14459c(str2, "encoder output format changed: " + outputFormat);
                this.f15146xs = this.f15148xu.m14069a(outputFormat);
                this.f15147xt = true;
                InterfaceC3196hu interfaceC3196hu = this.f15151xx;
                if (interfaceC3196hu != null) {
                    interfaceC3196hu.mo14066J(true);
                }
                if (this.f15152xy) {
                    this.f15148xu.m14073fJ();
                }
            } else if (iDequeueOutputBuffer < 0) {
                C3264kf.m14467v(str2, "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
            } else {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                if (byteBuffer == null) {
                    throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                }
                if ((this.f15150xw.flags & 2) != 0) {
                    C3264kf.m14459c(str2, "ignoring BUFFER_FLAG_CODEC_CONFIG");
                    this.f15150xw.size = 0;
                }
                if (this.f15150xw.size != 0) {
                    if (this.f15148xu.m14072fI()) {
                        byteBuffer.position(this.f15150xw.offset);
                        MediaCodec.BufferInfo bufferInfo = this.f15150xw;
                        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        mo14059fE();
                        C3264kf.m14459c(str2, "drainEncoder writeSampleData mBufferInfo = " + this.f15150xw.presentationTimeUs + "&& size = " + this.f15150xw.size);
                        this.f15148xu.m14070a(this.f15146xs, byteBuffer, this.f15150xw);
                    } else {
                        C3264kf.m14459c(str2, "drainEncoder wait for mMuxer start !!!");
                    }
                }
                this.f15149xv.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((this.f15150xw.flags & 4) != 0) {
                    if (!z10) {
                        str = "reached end of stream unexpectedly";
                        C3264kf.m14458b(str2, str);
                        return;
                    }
                    if (this.f15152xy) {
                        this.f15148xu.m14074fK();
                    }
                    InterfaceC3196hu interfaceC3196hu2 = this.f15151xx;
                    if (interfaceC3196hu2 != null) {
                        interfaceC3196hu2.mo14067K(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public void mo14055N(boolean z10) {
        C3264kf.m14459c(TAG, "drainSurface endOfStream = " + z10);
        if (z10) {
            C3197hv c3197hv = this.f15148xu;
            if (c3197hv == null || !c3197hv.m14072fI()) {
                InterfaceC3196hu interfaceC3196hu = this.f15151xx;
                if (interfaceC3196hu != null) {
                    interfaceC3196hu.mo14067K(true);
                    return;
                }
                return;
            }
            this.f15149xv.signalEndOfInputStream();
        }
        m14063O(z10);
    }

    /* JADX INFO: renamed from: a */
    public void mo14058a(boolean z10, ByteBuffer byteBuffer, int i10, long j10) {
        MediaCodec mediaCodec = this.f15149xv;
        if (mediaCodec != null) {
            int iDequeueInputBuffer = -1;
            if (!this.f15147xt || this.f15146xs != -1) {
                try {
                    iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                int i11 = iDequeueInputBuffer;
                if (i11 < 0) {
                    C3264kf.m14459c(TAG, "drainBuffer encode input buffer not available");
                } else if (z10) {
                    C3264kf.m14459c(TAG, "drainBuffer sending EOS to drainBufferEncoder");
                    this.f15149xv.queueInputBuffer(i11, 0, 0, 0L, 4);
                } else {
                    if (!m14064a(i11, byteBuffer, i10, j10)) {
                        return;
                    }
                    MediaCodec mediaCodec2 = this.f15149xv;
                    MediaCodec.BufferInfo bufferInfo = this.f15150xw;
                    mediaCodec2.queueInputBuffer(i11, bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, 0);
                }
                m14063O(z10);
            }
        }
    }

    /* JADX INFO: renamed from: fE */
    public abstract void mo14059fE();

    /* JADX INFO: renamed from: fF */
    public void mo14060fF() {
        this.f15149xv.release();
        this.f15149xv = null;
        this.f15148xu = null;
    }

    /* JADX INFO: renamed from: fG */
    public void mo14061fG() {
        C3264kf.m14459c(TAG, "stopEncoder !!!");
        MediaCodec mediaCodec = this.f15149xv;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: fH */
    public void mo14062fH() {
        boolean z10;
        C3264kf.m14459c(TAG, "startEncoder !!!");
        MediaCodec mediaCodec = this.f15149xv;
        if (mediaCodec != null) {
            try {
                mediaCodec.start();
            } catch (Exception e10) {
                e10.printStackTrace();
                z10 = false;
            }
        }
        z10 = true;
        InterfaceC3196hu interfaceC3196hu = this.f15151xx;
        if (interfaceC3196hu != null) {
            interfaceC3196hu.mo14065I(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo14056a(InterfaceC3196hu interfaceC3196hu) {
        this.f15151xx = interfaceC3196hu;
    }

    /* JADX INFO: renamed from: a */
    private boolean m14064a(int i10, ByteBuffer byteBuffer, int i11, long j10) {
        ByteBuffer byteBuffer2 = this.f15149xv.getInputBuffers()[i10];
        if (byteBuffer2.capacity() < byteBuffer.capacity()) {
            return false;
        }
        byteBuffer2.position(0);
        byteBuffer2.put(byteBuffer);
        byteBuffer2.flip();
        MediaCodec.BufferInfo bufferInfo = this.f15150xw;
        bufferInfo.offset = 0;
        bufferInfo.size = i11;
        bufferInfo.presentationTimeUs = j10 / 1000;
        return true;
    }
}
