package p022b0;

import android.content.Context;
import p742y.C20295f1;

/* JADX INFO: renamed from: b0.e3 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1362e3 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1362e3 f6294a = new a();

    /* JADX INFO: renamed from: b0.e3$a */
    public class a implements InterfaceC1362e3 {
        @Override // p022b0.InterfaceC1362e3
        /* JADX INFO: renamed from: a */
        public InterfaceC1420t0 mo7273a(b bVar, int i10) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b0.e3$b */
    public enum b {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* JADX INFO: renamed from: b0.e3$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC1362e3 mo7275a(Context context) throws C20295f1;
    }

    /* JADX INFO: renamed from: a */
    InterfaceC1420t0 mo7273a(b bVar, int i10);
}
