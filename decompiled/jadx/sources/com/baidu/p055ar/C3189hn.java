package com.baidu.p055ar;

import android.content.Context;
import android.view.Surface;
import com.baidu.p055ar.arplay.core.engine.rotate.Orientation;
import com.baidu.p055ar.arplay.core.engine.rotate.OrientationManager;
import com.baidu.p055ar.arrender.FrameRenderListener;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.audio.AudioParams;
import com.baidu.p055ar.audio.EasyAudioCallback;
import com.baidu.p055ar.audio.IEasyAudio;
import com.baidu.p055ar.bean.RotationType;
import com.baidu.p055ar.bean.Watermark;
import com.baidu.p055ar.record.EncoderParams;
import com.baidu.p055ar.record.IRecord;
import com.baidu.p055ar.record.MovieRecorderCallback;
import com.baidu.p055ar.record.RecordCallback;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.hn */
/* JADX INFO: loaded from: classes.dex */
public class C3189hn implements FrameRenderListener, IRecord {
    private static final String TAG = "hn";

    /* JADX INFO: renamed from: ay */
    private DuMixOutput f15109ay;

    /* JADX INFO: renamed from: bY */
    private Watermark f15110bY;

    /* JADX INFO: renamed from: kK */
    private AudioParams f15111kK;
    private Context mContext;

    /* JADX INFO: renamed from: rm */
    private IARRenderer f15112rm;

    /* JADX INFO: renamed from: wA */
    private InterfaceC3190ho f15113wA;

    /* JADX INFO: renamed from: wB */
    private EncoderParams f15114wB;

    /* JADX INFO: renamed from: wC */
    private MovieRecorderCallback f15115wC;

    /* JADX INFO: renamed from: wD */
    private IEasyAudio f15116wD;

    /* JADX INFO: renamed from: wE */
    private EasyAudioCallback f15117wE;

    /* JADX INFO: renamed from: wH */
    private long f15120wH;

    /* JADX INFO: renamed from: wz */
    private RecordCallback f15122wz;
    private int mWindowWidth = 0;
    private int mWindowHeight = 0;

    /* JADX INFO: renamed from: wF */
    private boolean f15118wF = false;

    /* JADX INFO: renamed from: wG */
    private boolean f15119wG = false;

    /* JADX INFO: renamed from: wI */
    private long f15121wI = 0;

    /* JADX INFO: renamed from: com.baidu.ar.hn$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation;

        static {
            int[] iArr = new int[Orientation.values().length];
            $SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation = iArr;
            try {
                iArr[Orientation.LANDSCAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation[Orientation.LANDSCAPE_REVERSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation[Orientation.PORTRAIT_REVERSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C3189hn(Context context, IARRenderer iARRenderer) {
        this.mContext = context;
        this.f15112rm = iARRenderer;
    }

    /* JADX INFO: renamed from: a */
    private void m14005a(EncoderParams encoderParams, AudioParams audioParams) {
        int videoWidth = encoderParams.getVideoWidth();
        int videoHeight = encoderParams.getVideoHeight();
        if (this.mWindowWidth > 0 && this.mWindowHeight > 0) {
            EncoderParams encoderParams2 = this.f15114wB;
            if (videoHeight > videoWidth) {
                videoHeight = (encoderParams2.getVideoWidth() * this.mWindowHeight) / this.mWindowWidth;
            } else {
                videoWidth = (encoderParams2.getVideoHeight() * this.mWindowHeight) / this.mWindowWidth;
            }
        }
        Orientation globalOrientation = OrientationManager.getGlobalOrientation();
        if (globalOrientation == Orientation.LANDSCAPE || globalOrientation == Orientation.LANDSCAPE_REVERSE) {
            int i10 = videoHeight;
            videoHeight = videoWidth;
            videoWidth = i10;
        }
        if (videoWidth % 2 == 1) {
            videoWidth++;
        }
        if (videoHeight % 2 == 1) {
            videoHeight++;
        }
        encoderParams.setVideoWidth(videoWidth);
        encoderParams.setVideoHeight(videoHeight);
        encoderParams.setAudioSampleRate(audioParams.getSampleRate());
        encoderParams.setAudioFrameSize(audioParams.getFrameSize());
    }

    /* JADX INFO: renamed from: fg */
    private void m14015fg() {
        Watermark watermark;
        RotationType rotationType;
        Orientation globalOrientation = OrientationManager.getGlobalOrientation();
        Watermark watermark2 = this.f15110bY;
        if (watermark2 != null) {
            if (globalOrientation == Orientation.LANDSCAPE) {
                watermark2.setCoordinateType(Watermark.CoordinateType.RIGHT_BOTTOM);
                watermark = this.f15110bY;
                rotationType = RotationType.ROTATE_270;
            } else if (globalOrientation == Orientation.LANDSCAPE_REVERSE) {
                watermark2.setCoordinateType(Watermark.CoordinateType.LEFT_TOP);
                watermark = this.f15110bY;
                rotationType = RotationType.ROTATE_90;
            } else if (globalOrientation == Orientation.PORTRAIT_REVERSE) {
                watermark2.setCoordinateType(Watermark.CoordinateType.RIGHT_TOP);
                watermark = this.f15110bY;
                rotationType = RotationType.ROTATE_180;
            } else {
                watermark2.setCoordinateType(Watermark.CoordinateType.LEFT_BOTTOM);
                watermark = this.f15110bY;
                rotationType = RotationType.ROTATE_0;
            }
            watermark.setRotationType(rotationType);
        }
    }

    /* JADX INFO: renamed from: fh */
    private void m14016fh() {
        if (this.f15111kK == null) {
            this.f15111kK = new AudioParams();
        }
        if (this.f15117wE == null) {
            this.f15117wE = new EasyAudioCallback() { // from class: com.baidu.ar.hn.1
                @Override // com.baidu.p055ar.audio.EasyAudioCallback
                public void onAudioFrameAvailable(ByteBuffer byteBuffer, int i10, long j10) {
                    C3189hn.this.m14006a(byteBuffer, i10);
                }

                @Override // com.baidu.p055ar.audio.EasyAudioCallback
                public void onAudioStart(boolean z10, AudioParams audioParams) {
                    C3264kf.m14459c(C3189hn.TAG, "onAudioStart result = " + z10);
                    C3189hn.this.m14007a(z10, audioParams);
                }

                @Override // com.baidu.p055ar.audio.EasyAudioCallback
                public void onAudioStop(boolean z10) {
                    C3264kf.m14459c(C3189hn.TAG, "onAudioStop result = " + z10);
                }
            };
        }
        if (this.f15116wD == null) {
            this.f15116wD = C2967b.m13076e();
        }
    }

    /* JADX INFO: renamed from: fi */
    private void m14017fi() {
        if (this.f15114wB == null) {
            this.f15114wB = new EncoderParams();
        }
        if (this.f15115wC == null) {
            this.f15115wC = new MovieRecorderCallback() { // from class: com.baidu.ar.hn.2
                @Override // com.baidu.p055ar.record.MovieRecorderCallback
                public void onRecorderComplete(boolean z10, String str) {
                    C3264kf.m14459c(C3189hn.TAG, "onRecorderComplete result = " + z10);
                    C3189hn.this.f15118wF = false;
                    if (C3189hn.this.f15122wz != null) {
                        C3189hn.this.f15122wz.onRecorderComplete(z10, str);
                        C3189hn.this.f15122wz = null;
                    }
                }

                @Override // com.baidu.p055ar.record.MovieRecorderCallback
                public void onRecorderError(int i10) {
                    C3264kf.m14458b(C3189hn.TAG, "onRecorderError error = " + i10);
                }

                @Override // com.baidu.p055ar.record.MovieRecorderCallback
                public void onRecorderInit(Surface surface) {
                    if (C3189hn.this.f15114wB == null) {
                        return;
                    }
                    C3264kf.m14459c(C3189hn.TAG, "onRecorderInit inputSurface = " + surface.hashCode());
                    C3189hn c3189hn = C3189hn.this;
                    c3189hn.f15109ay = new DuMixOutput(surface, c3189hn.f15114wB.getVideoWidth(), C3189hn.this.f15114wB.getVideoHeight());
                    C3189hn.this.f15109ay.setRotationType(C3189hn.this.m14018fj());
                    C3189hn.this.f15109ay.setWatermark(C3189hn.this.f15110bY);
                    if (C3189hn.this.f15112rm == null || C3189hn.this.f15114wB == null) {
                        return;
                    }
                    C3189hn.this.f15112rm.addOutputSurface(C3189hn.this.f15109ay);
                }

                @Override // com.baidu.p055ar.record.MovieRecorderCallback
                public void onRecorderProcess(int i10) {
                    C3264kf.m14459c(C3189hn.TAG, "onRecorderProcess process = " + i10);
                    C3189hn c3189hn = C3189hn.this;
                    if (i10 > 100) {
                        c3189hn.stopRecord();
                    } else if (c3189hn.f15122wz != null) {
                        C3189hn.this.f15122wz.onRecorderProcess(i10);
                    }
                }

                @Override // com.baidu.p055ar.record.MovieRecorderCallback
                public void onRecorderStart(boolean z10) {
                    C3264kf.m14459c(C3189hn.TAG, "onRecorderStart result = " + z10);
                    C3189hn.this.f15118wF = z10;
                    if (C3189hn.this.f15122wz != null) {
                        C3189hn.this.f15122wz.onRecorderStart(z10);
                    }
                }
            };
        }
        if (this.f15113wA == null) {
            this.f15113wA = C2967b.m13075d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fj */
    public RotationType m14018fj() {
        RotationType rotationType = RotationType.ROTATE_0;
        int i10 = AnonymousClass3.$SwitchMap$com$baidu$ar$arplay$core$engine$rotate$Orientation[OrientationManager.getGlobalOrientation().ordinal()];
        if (i10 == 1) {
            return RotationType.ROTATE_90;
        }
        if (i10 != 2) {
            return i10 != 3 ? rotationType : RotationType.ROTATE_180;
        }
        return RotationType.ROTATE_270;
    }

    /* JADX INFO: renamed from: l */
    public void m14019l(int i10, int i11) {
        this.mWindowWidth = i10;
        this.mWindowHeight = i11;
    }

    @Override // com.baidu.p055ar.arrender.FrameRenderListener
    public void onRenderFinished(long j10) {
        if (this.f15113wA == null || this.f15119wG) {
            return;
        }
        this.f15113wA.onVideoFrameAvailable(System.nanoTime() - this.f15121wI);
    }

    @Override // com.baidu.p055ar.arrender.FrameRenderListener
    public void onRenderStarted(long j10) {
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void pauseRecord() {
        if (!this.f15118wF || this.f15119wG) {
            return;
        }
        this.f15119wG = true;
        this.f15120wH = System.nanoTime();
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void resumeRecord() {
        if (this.f15118wF && this.f15119wG) {
            this.f15119wG = false;
            this.f15121wI += System.nanoTime() - this.f15120wH;
        }
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void setRecordWatermark(Watermark watermark) {
        this.f15110bY = watermark;
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void startRecord(String str, long j10, RecordCallback recordCallback) {
        m14016fh();
        m14017fi();
        this.f15122wz = recordCallback;
        EncoderParams encoderParams = this.f15114wB;
        if (encoderParams != null) {
            encoderParams.setOutputFile(str);
            this.f15114wB.setOutputTotalMs(j10);
        }
        IEasyAudio iEasyAudio = this.f15116wD;
        if (iEasyAudio != null) {
            iEasyAudio.startAudio(this.f15111kK, this.f15117wE);
        }
        IARRenderer iARRenderer = this.f15112rm;
        if (iARRenderer != null) {
            iARRenderer.addFrameRenderListener(this);
        }
    }

    @Override // com.baidu.p055ar.record.IRecord
    public synchronized void stopRecord() {
        try {
            IEasyAudio iEasyAudio = this.f15116wD;
            if (iEasyAudio != null) {
                iEasyAudio.stopAudio(this.f15117wE);
                this.f15116wD = null;
            }
            this.f15111kK = null;
            this.f15117wE = null;
            InterfaceC3190ho interfaceC3190ho = this.f15113wA;
            if (interfaceC3190ho != null) {
                interfaceC3190ho.stopRecorder();
                this.f15113wA = null;
            }
            this.f15114wB = null;
            this.f15115wC = null;
            IARRenderer iARRenderer = this.f15112rm;
            if (iARRenderer != null) {
                iARRenderer.removeOutputSurface(this.f15109ay);
                this.f15112rm.removeFrameRenderListener(this);
            }
            this.f15109ay = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m14006a(ByteBuffer byteBuffer, int i10) {
        long jNanoTime = System.nanoTime() - this.f15121wI;
        InterfaceC3190ho interfaceC3190ho = this.f15113wA;
        if (interfaceC3190ho != null && byteBuffer != null && i10 > 0 && !this.f15119wG) {
            interfaceC3190ho.onAudioFrameAvailable(byteBuffer, i10, jNanoTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m14007a(boolean z10, AudioParams audioParams) {
        this.f15114wB.setAudioIncluded(z10);
        if (this.f15113wA != null) {
            m14005a(this.f15114wB, audioParams);
            m14015fg();
            this.f15113wA.startRecorder(this.mContext, this.f15114wB, this.f15115wC);
        }
    }
}
