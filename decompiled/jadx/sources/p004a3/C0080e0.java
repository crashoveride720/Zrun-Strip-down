package p004a3;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
import androidx.media3.common.C1072a;
import p567q2.C17549a0;
import p567q2.C17550b;
import p593r2.C17976d;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0080e0 implements C0103p0.d {

    /* JADX INFO: renamed from: a */
    public final Context f272a;

    /* JADX INFO: renamed from: b */
    public Boolean f273b;

    /* JADX INFO: renamed from: a3.e0$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C0092k m381a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? C0092k.f297d : new C0092k.b().m417e(true).m419g(z10).m416d();
        }
    }

    /* JADX INFO: renamed from: a3.e0$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static C0092k m382a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return C0092k.f297d;
            }
            return new C0092k.b().m417e(true).m418f(Build.VERSION.SDK_INT > 32 && playbackOffloadSupport == 2).m419g(z10).m416d();
        }
    }

    public C0080e0(Context context) {
        this.f272a = context == null ? null : context.getApplicationContext();
    }

    @Override // p004a3.C0103p0.d
    /* JADX INFO: renamed from: a */
    public C0092k mo379a(C1072a c1072a, C17550b c17550b) {
        C18598a.m90016e(c1072a);
        C18598a.m90016e(c17550b);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || c1072a.f4680H == -1) {
            return C0092k.f297d;
        }
        boolean zM380b = m380b(this.f272a);
        int iM85616e = C17549a0.m85616e((String) C18598a.m90016e(c1072a.f4704o), c1072a.f4700k);
        if (iM85616e == 0 || i10 < C18643w0.m90366I(iM85616e)) {
            return C0092k.f297d;
        }
        int iM90370K = C18643w0.m90370K(c1072a.f4679G);
        if (iM90370K == 0) {
            return C0092k.f297d;
        }
        try {
            AudioFormat audioFormatM90368J = C18643w0.m90368J(c1072a.f4680H, iM90370K, iM85616e);
            return i10 >= 31 ? b.m382a(audioFormatM90368J, c17550b.m85629a().f89418a, zM380b) : a.m381a(audioFormatM90368J, c17550b.m85629a().f89418a, zM380b);
        } catch (IllegalArgumentException unused) {
            return C0092k.f297d;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m380b(Context context) {
        Boolean bool = this.f273b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            String parameters = C17976d.m87642c(context).getParameters("offloadVariableRateSupported");
            this.f273b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        } else {
            this.f273b = Boolean.FALSE;
        }
        return this.f273b.booleanValue();
    }
}
