package p640tb;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import com.jieli.component.audio.AudioConfig;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;
import p679vb.C19292e;

/* JADX INFO: renamed from: tb.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C18765d {

    /* JADX INFO: renamed from: a */
    public final AudioManager f95300a;

    /* JADX INFO: renamed from: b */
    public final a f95301b;

    /* JADX INFO: renamed from: c */
    public b f95302c;

    /* JADX INFO: renamed from: d */
    public C19292e f95303d;

    /* JADX INFO: renamed from: f */
    public int f95305f;

    /* JADX INFO: renamed from: h */
    public AudioFocusRequest f95307h;

    /* JADX INFO: renamed from: i */
    public boolean f95308i;

    /* JADX INFO: renamed from: g */
    public float f95306g = 1.0f;

    /* JADX INFO: renamed from: e */
    public int f95304e = 0;

    /* JADX INFO: renamed from: tb.d$a */
    public class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a */
        public final Handler f95309a;

        public a(Handler handler) {
            this.f95309a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            this.f95309a.post(new Runnable() { // from class: tb.c
                @Override // java.lang.Runnable
                public final void run() {
                    C18765d.this.m91041h(i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: tb.d$b */
    public interface b {
        /* JADX INFO: renamed from: q */
        void mo91052q(float f10);

        /* JADX INFO: renamed from: r */
        void mo91053r(int i10);
    }

    public C18765d(Context context, Handler handler, b bVar) {
        this.f95300a = (AudioManager) C15678a.m80393e((AudioManager) context.getApplicationContext().getSystemService(AudioConfig.DIR_AUDIO));
        this.f95302c = bVar;
        this.f95301b = new a(handler);
    }

    /* JADX INFO: renamed from: e */
    public static int m91035e(C19292e c19292e) {
        if (c19292e == null) {
            return 0;
        }
        int i10 = c19292e.f97468c;
        switch (i10) {
            case 0:
                C15710s.m80717i("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (c19292e.f97466a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Unidentified audio usage: ");
                sb2.append(i10);
                C15710s.m80717i("AudioFocusManager", sb2.toString());
                return 0;
            case 16:
                return C15703m0.f83822a >= 19 ? 4 : 2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m91036a() {
        this.f95300a.abandonAudioFocus(this.f95301b);
    }

    /* JADX INFO: renamed from: b */
    public final void m91037b() {
        if (this.f95304e == 0) {
            return;
        }
        if (C15703m0.f83822a >= 26) {
            m91038c();
        } else {
            m91036a();
        }
        m91047n(0);
    }

    /* JADX INFO: renamed from: c */
    public final void m91038c() {
        AudioFocusRequest audioFocusRequest = this.f95307h;
        if (audioFocusRequest != null) {
            this.f95300a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m91039f(int i10) {
        b bVar = this.f95302c;
        if (bVar != null) {
            bVar.mo91053r(i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public float m91040g() {
        return this.f95306g;
    }

    /* JADX INFO: renamed from: h */
    public final void m91041h(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !m91050q()) {
                m91047n(3);
                return;
            } else {
                m91039f(0);
                m91047n(2);
                return;
            }
        }
        if (i10 == -1) {
            m91039f(-1);
            m91037b();
        } else if (i10 == 1) {
            m91047n(1);
            m91039f(1);
        } else {
            StringBuilder sb2 = new StringBuilder(38);
            sb2.append("Unknown focus change type: ");
            sb2.append(i10);
            C15710s.m80717i("AudioFocusManager", sb2.toString());
        }
    }

    /* JADX INFO: renamed from: i */
    public void m91042i() {
        this.f95302c = null;
        m91037b();
    }

    /* JADX INFO: renamed from: j */
    public final int m91043j() {
        if (this.f95304e == 1) {
            return 1;
        }
        if ((C15703m0.f83822a >= 26 ? m91045l() : m91044k()) == 1) {
            m91047n(1);
            return 1;
        }
        m91047n(0);
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public final int m91044k() {
        return this.f95300a.requestAudioFocus(this.f95301b, C15703m0.m80617a0(((C19292e) C15678a.m80393e(this.f95303d)).f97468c), this.f95305f);
    }

    /* JADX INFO: renamed from: l */
    public final int m91045l() {
        AudioFocusRequest audioFocusRequest = this.f95307h;
        if (audioFocusRequest == null || this.f95308i) {
            this.f95307h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f95305f) : new AudioFocusRequest.Builder(this.f95307h)).setAudioAttributes(((C19292e) C15678a.m80393e(this.f95303d)).m93201b()).setWillPauseWhenDucked(m91050q()).setOnAudioFocusChangeListener(this.f95301b).build();
            this.f95308i = false;
        }
        return this.f95300a.requestAudioFocus(this.f95307h);
    }

    /* JADX INFO: renamed from: m */
    public void m91046m(C19292e c19292e) {
        if (C15703m0.m80620c(this.f95303d, c19292e)) {
            return;
        }
        this.f95303d = c19292e;
        int iM91035e = m91035e(c19292e);
        this.f95305f = iM91035e;
        boolean z10 = true;
        if (iM91035e != 1 && iM91035e != 0) {
            z10 = false;
        }
        C15678a.m80390b(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* JADX INFO: renamed from: n */
    public final void m91047n(int i10) {
        if (this.f95304e == i10) {
            return;
        }
        this.f95304e = i10;
        float f10 = i10 == 3 ? 0.2f : 1.0f;
        if (this.f95306g == f10) {
            return;
        }
        this.f95306g = f10;
        b bVar = this.f95302c;
        if (bVar != null) {
            bVar.mo91052q(f10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m91048o(int i10) {
        return i10 == 1 || this.f95305f != 1;
    }

    /* JADX INFO: renamed from: p */
    public int m91049p(boolean z10, int i10) {
        if (m91048o(i10)) {
            m91037b();
            return z10 ? 1 : -1;
        }
        if (z10) {
            return m91043j();
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m91050q() {
        C19292e c19292e = this.f95303d;
        return c19292e != null && c19292e.f97466a == 1;
    }
}
