package p720x4;

import com.baidu.mapapi.UIMsg;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.zijun.voicelib.common.VoiceErrorCode;
import kg.AbstractC15401w;
import p567q2.C17581q0;
import p593r2.InterfaceC17979g;
import p631t2.InterfaceC18614i;

/* JADX INFO: renamed from: x4.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20013q1 extends Exception {

    /* JADX INFO: renamed from: d */
    public static final AbstractC15401w<String, Integer> f99332d = new AbstractC15401w.a().mo79352f("ERROR_CODE_FAILED_RUNTIME_CHECK", 1001).mo79352f("ERROR_CODE_IO_UNSPECIFIED", 2000).mo79352f("ERROR_CODE_IO_NETWORK_CONNECTION_FAILED", 2001).mo79352f("ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT", 2002).mo79352f("ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE", Integer.valueOf(VoiceErrorCode.ASR_RECOGNITION_FAILED)).mo79352f("ERROR_CODE_IO_BAD_HTTP_STATUS", 2004).mo79352f("ERROR_CODE_IO_FILE_NOT_FOUND", 2005).mo79352f("ERROR_CODE_IO_NO_PERMISSION", Integer.valueOf(UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND)).mo79352f("ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED", Integer.valueOf(UIMsg.m_AppUI.MSG_APP_VERSION_NAV_MODULE)).mo79352f("ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE", 2008).mo79352f("ERROR_CODE_DECODER_INIT_FAILED", 3001).mo79352f("ERROR_CODE_DECODING_FAILED", 3002).mo79352f("ERROR_CODE_DECODING_FORMAT_UNSUPPORTED", 3003).mo79352f("ERROR_CODE_ENCODER_INIT_FAILED", 4001).mo79352f("ERROR_CODE_ENCODING_FAILED", 4002).mo79352f("ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED", 4003).mo79352f("ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED", 5001).mo79352f("ERROR_CODE_AUDIO_PROCESSING_FAILED", Integer.valueOf(ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS)).mo79352f("ERROR_CODE_MUXING_FAILED", Integer.valueOf(ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE)).mo79352f("ERROR_CODE_MUXING_TIMEOUT", 7002).mo79352f("ERROR_CODE_MUXING_APPEND", 7003).mo79349c();

    /* JADX INFO: renamed from: a */
    public final int f99333a;

    /* JADX INFO: renamed from: b */
    public final long f99334b;

    /* JADX INFO: renamed from: c */
    public final a f99335c;

    /* JADX INFO: renamed from: x4.q1$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f99336a;

        /* JADX INFO: renamed from: b */
        public final boolean f99337b;

        /* JADX INFO: renamed from: c */
        public final boolean f99338c;

        /* JADX INFO: renamed from: d */
        public final String f99339d;

        public a(String str, boolean z10, boolean z11, String str2) {
            this.f99336a = str;
            this.f99337b = z10;
            this.f99338c = z11;
            this.f99339d = str2;
        }

        public String toString() {
            return "CodecInfo{type=" + (this.f99337b ? "Video" : "Audio").concat(this.f99338c ? "Decoder" : "Encoder") + ", configurationFormat=" + this.f99336a + ", name=" + this.f99339d + '}';
        }
    }

    public C20013q1(String str, Throwable th2, int i10, a aVar) {
        super(str, th2);
        this.f99333a = i10;
        this.f99334b = InterfaceC18614i.f94451a.mo90077a();
        this.f99335c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static C20013q1 m95009a(Throwable th2, int i10) {
        return new C20013q1("Asset loader error", th2, i10);
    }

    /* JADX INFO: renamed from: b */
    public static C20013q1 m95010b(InterfaceC17979g.b bVar, String str) {
        return new C20013q1("Audio error: " + str + ", audioFormat=" + bVar.f92271a, bVar, ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS);
    }

    /* JADX INFO: renamed from: c */
    public static C20013q1 m95011c(Throwable th2, int i10, a aVar) {
        return new C20013q1("Codec exception: " + aVar, th2, i10, aVar);
    }

    /* JADX INFO: renamed from: d */
    public static C20013q1 m95012d(Throwable th2, int i10) {
        return new C20013q1("Muxer error", th2, i10);
    }

    /* JADX INFO: renamed from: e */
    public static C20013q1 m95013e(Exception exc) {
        return exc instanceof RuntimeException ? new C20013q1("Unexpected runtime error", exc, 1001) : new C20013q1("Unexpected error", exc, 1000);
    }

    /* JADX INFO: renamed from: f */
    public static C20013q1 m95014f(C17581q0 c17581q0) {
        return new C20013q1("Video frame processing error", c17581q0, 5001);
    }

    public C20013q1(String str, Throwable th2, int i10) {
        this(str, th2, i10, null);
    }
}
