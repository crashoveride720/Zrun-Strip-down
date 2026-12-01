package p745y2;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import p416jg.C14898u;
import p416jg.InterfaceC14897t;
import p567q2.C17550b;
import p593r2.C17973a;
import p593r2.C17976d;
import p631t2.C18598a;
import p631t2.C18642w;

/* JADX INFO: renamed from: y2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C20422h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14897t<AudioManager> f100651a;

    /* JADX INFO: renamed from: b */
    public final Handler f100652b;

    /* JADX INFO: renamed from: c */
    public a f100653c;

    /* JADX INFO: renamed from: d */
    public C17550b f100654d;

    /* JADX INFO: renamed from: f */
    public int f100656f;

    /* JADX INFO: renamed from: h */
    public C17973a f100658h;

    /* JADX INFO: renamed from: i */
    public boolean f100659i;

    /* JADX INFO: renamed from: g */
    public float f100657g = 1.0f;

    /* JADX INFO: renamed from: e */
    public int f100655e = 0;

    /* JADX INFO: renamed from: y2.h$a */
    public interface a {
        /* JADX INFO: renamed from: q */
        void mo96413q(float f10);

        /* JADX INFO: renamed from: r */
        void mo96414r(int i10);
    }

    public C20422h(final Context context, Looper looper, a aVar) {
        this.f100651a = C14898u.m77322a(new InterfaceC14897t() { // from class: y2.g
            @Override // p416jg.InterfaceC14897t
            public final Object get() {
                return C17976d.m87642c(context);
            }
        });
        this.f100653c = aVar;
        this.f100652b = new Handler(looper);
    }

    /* JADX INFO: renamed from: d */
    public static int m96400d(C17550b c17550b) {
        if (c17550b == null) {
            return 0;
        }
        switch (c17550b.f89413c) {
            case 0:
                C18642w.m90344i("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                if (c17550b.f89411a == 1) {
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
                C18642w.m90344i("AudioFocusManager", "Unidentified audio usage: " + c17550b.f89413c);
                return 0;
            case 16:
                return 4;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m96401c() {
        int i10 = this.f100655e;
        if (i10 == 1 || i10 == 0 || this.f100658h == null) {
            return;
        }
        C17976d.m87641b(this.f100651a.get(), this.f100658h);
    }

    /* JADX INFO: renamed from: e */
    public final void m96402e(int i10) {
        a aVar = this.f100653c;
        if (aVar != null) {
            aVar.mo96414r(i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public float m96403f() {
        return this.f100657g;
    }

    /* JADX INFO: renamed from: g */
    public final void m96404g(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !m96412o()) {
                m96409l(4);
                return;
            } else {
                m96402e(0);
                m96409l(3);
                return;
            }
        }
        if (i10 == -1) {
            m96402e(-1);
            m96401c();
            m96409l(1);
        } else if (i10 == 1) {
            m96409l(2);
            m96402e(1);
        } else {
            C18642w.m90344i("AudioFocusManager", "Unknown focus change type: " + i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m96405h() {
        this.f100653c = null;
        m96401c();
        m96409l(0);
    }

    /* JADX INFO: renamed from: i */
    public final int m96406i() {
        if (this.f100655e == 2) {
            return 1;
        }
        if (m96407j() == 1) {
            m96409l(2);
            return 1;
        }
        m96409l(1);
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final int m96407j() {
        C17973a c17973a = this.f100658h;
        if (c17973a == null || this.f100659i) {
            this.f100658h = (c17973a == null ? new C17973a.b(this.f100656f) : c17973a.m87628a()).m87636b((C17550b) C18598a.m90016e(this.f100654d)).m87638d(m96412o()).m87637c(new AudioManager.OnAudioFocusChangeListener() { // from class: y2.f
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i10) {
                    this.f100638a.m96404g(i10);
                }
            }, this.f100652b).m87635a();
            this.f100659i = false;
        }
        return C17976d.m87647h(this.f100651a.get(), this.f100658h);
    }

    /* JADX INFO: renamed from: k */
    public void m96408k(C17550b c17550b) {
        if (Objects.equals(this.f100654d, c17550b)) {
            return;
        }
        this.f100654d = c17550b;
        int iM96400d = m96400d(c17550b);
        this.f100656f = iM96400d;
        boolean z10 = true;
        if (iM96400d != 1 && iM96400d != 0) {
            z10 = false;
        }
        C18598a.m90013b(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* JADX INFO: renamed from: l */
    public final void m96409l(int i10) {
        if (this.f100655e == i10) {
            return;
        }
        this.f100655e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f100657g == f10) {
            return;
        }
        this.f100657g = f10;
        a aVar = this.f100653c;
        if (aVar != null) {
            aVar.mo96413q(f10);
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m96410m(int i10) {
        return i10 != 1 && this.f100656f == 1;
    }

    /* JADX INFO: renamed from: n */
    public int m96411n(boolean z10, int i10) {
        if (!m96410m(i10)) {
            m96401c();
            m96409l(0);
            return 1;
        }
        if (z10) {
            return m96406i();
        }
        int i11 = this.f100655e;
        if (i11 != 1) {
            return i11 != 3 ? 1 : 0;
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m96412o() {
        C17550b c17550b = this.f100654d;
        return c17550b != null && c17550b.f89411a == 1;
    }
}
