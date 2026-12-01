package p593r2;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Objects;
import p567q2.C17550b;
import p614rp.C18248r0;
import p631t2.C18598a;

/* JADX INFO: renamed from: r2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17973a {

    /* JADX INFO: renamed from: a */
    public final int f92244a;

    /* JADX INFO: renamed from: b */
    public final AudioManager.OnAudioFocusChangeListener f92245b;

    /* JADX INFO: renamed from: c */
    public final Handler f92246c;

    /* JADX INFO: renamed from: d */
    public final C17550b f92247d;

    /* JADX INFO: renamed from: e */
    public final boolean f92248e;

    /* JADX INFO: renamed from: f */
    public final Object f92249f;

    public C17973a(int i10, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, C17550b c17550b, boolean z10) {
        this.f92244a = i10;
        this.f92246c = handler;
        this.f92247d = c17550b;
        this.f92248e = z10;
        this.f92245b = onAudioFocusChangeListener;
        this.f92249f = new AudioFocusRequest.Builder(i10).setAudioAttributes(c17550b.m85629a().f89418a).setWillPauseWhenDucked(z10).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
    }

    /* JADX INFO: renamed from: a */
    public b m87628a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public C17550b m87629b() {
        return this.f92247d;
    }

    /* JADX INFO: renamed from: c */
    public AudioFocusRequest m87630c() {
        return (AudioFocusRequest) C18598a.m90016e(this.f92249f);
    }

    /* JADX INFO: renamed from: d */
    public Handler m87631d() {
        return this.f92246c;
    }

    /* JADX INFO: renamed from: e */
    public int m87632e() {
        return this.f92244a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17973a)) {
            return false;
        }
        C17973a c17973a = (C17973a) obj;
        return this.f92244a == c17973a.f92244a && this.f92248e == c17973a.f92248e && Objects.equals(this.f92245b, c17973a.f92245b) && Objects.equals(this.f92246c, c17973a.f92246c) && Objects.equals(this.f92247d, c17973a.f92247d);
    }

    /* JADX INFO: renamed from: f */
    public AudioManager.OnAudioFocusChangeListener m87633f() {
        return this.f92245b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m87634g() {
        return this.f92248e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f92244a), this.f92245b, this.f92246c, this.f92247d, Boolean.valueOf(this.f92248e));
    }

    /* JADX INFO: renamed from: r2.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f92250a;

        /* JADX INFO: renamed from: b */
        public AudioManager.OnAudioFocusChangeListener f92251b;

        /* JADX INFO: renamed from: c */
        public Handler f92252c;

        /* JADX INFO: renamed from: d */
        public C17550b f92253d;

        /* JADX INFO: renamed from: e */
        public boolean f92254e;

        public b(C17973a c17973a) {
            this.f92250a = c17973a.m87632e();
            this.f92251b = c17973a.m87633f();
            this.f92252c = c17973a.m87631d();
            this.f92253d = c17973a.m87629b();
            this.f92254e = c17973a.m87634g();
        }

        /* JADX INFO: renamed from: a */
        public C17973a m87635a() {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f92251b;
            if (onAudioFocusChangeListener != null) {
                return new C17973a(this.f92250a, onAudioFocusChangeListener, (Handler) C18598a.m90016e(this.f92252c), this.f92253d, this.f92254e);
            }
            C18248r0.m88772a("Can't build an AudioFocusRequestCompat instance without a listener");
            return null;
        }

        /* JADX INFO: renamed from: b */
        public b m87636b(C17550b c17550b) {
            C18598a.m90016e(c17550b);
            this.f92253d = c17550b;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m87637c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            C18598a.m90016e(onAudioFocusChangeListener);
            C18598a.m90016e(handler);
            this.f92251b = onAudioFocusChangeListener;
            this.f92252c = handler;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m87638d(boolean z10) {
            this.f92254e = z10;
            return this;
        }

        public b(int i10) {
            this.f92253d = C17550b.f89404h;
            this.f92250a = i10;
        }
    }
}
