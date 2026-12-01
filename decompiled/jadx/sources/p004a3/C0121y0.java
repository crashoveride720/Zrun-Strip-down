package p004a3;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioTrack;
import android.os.Build;
import p567q2.C17550b;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.y0 */
/* JADX INFO: loaded from: classes.dex */
public class C0121y0 implements C0103p0.f {
    @Override // p004a3.C0103p0.f
    /* JADX INFO: renamed from: b */
    public final AudioTrack mo504b(InterfaceC0122z.a aVar, C17550b c17550b, int i10, Context context) {
        return m593c(aVar, c17550b, i10, context);
    }

    /* JADX INFO: renamed from: c */
    public final AudioTrack m593c(InterfaceC0122z.a aVar, C17550b c17550b, int i10, Context context) {
        AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(m595e(c17550b, aVar.f480d)).setAudioFormat(C18643w0.m90368J(aVar.f478b, aVar.f479c, aVar.f477a)).setTransferMode(1).setBufferSizeInBytes(aVar.f482f).setSessionId(i10);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            m597g(sessionId, aVar.f481e);
        }
        if (i11 >= 34 && context != null) {
            sessionId.setContext(context);
        }
        return m594d(sessionId).build();
    }

    /* JADX INFO: renamed from: d */
    public AudioTrack.Builder m594d(AudioTrack.Builder builder) {
        return builder;
    }

    /* JADX INFO: renamed from: e */
    public final AudioAttributes m595e(C17550b c17550b, boolean z10) {
        return z10 ? m596f() : c17550b.m85629a().f89418a;
    }

    /* JADX INFO: renamed from: f */
    public final AudioAttributes m596f() {
        return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
    }

    /* JADX INFO: renamed from: g */
    public final void m597g(AudioTrack.Builder builder, boolean z10) {
        builder.setOffloadedPlayback(z10);
    }
}
