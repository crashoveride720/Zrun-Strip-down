package p640tb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import com.jieli.component.audio.AudioConfig;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: tb.g3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18784g3 {

    /* JADX INFO: renamed from: a */
    public final Context f95369a;

    /* JADX INFO: renamed from: b */
    public final Handler f95370b;

    /* JADX INFO: renamed from: c */
    public final b f95371c;

    /* JADX INFO: renamed from: d */
    public final AudioManager f95372d;

    /* JADX INFO: renamed from: e */
    public c f95373e;

    /* JADX INFO: renamed from: f */
    public int f95374f;

    /* JADX INFO: renamed from: g */
    public int f95375g;

    /* JADX INFO: renamed from: h */
    public boolean f95376h;

    /* JADX INFO: renamed from: tb.g3$b */
    public interface b {
        /* JADX INFO: renamed from: p */
        void mo91147p(int i10);

        /* JADX INFO: renamed from: w */
        void mo91148w(int i10, boolean z10);
    }

    /* JADX INFO: renamed from: tb.g3$c */
    public final class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = C18784g3.this.f95370b;
            final C18784g3 c18784g3 = C18784g3.this;
            handler.post(new Runnable() { // from class: tb.h3
                @Override // java.lang.Runnable
                public final void run() {
                    c18784g3.m91146i();
                }
            });
        }
    }

    public C18784g3(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f95369a = applicationContext;
        this.f95370b = handler;
        this.f95371c = bVar;
        AudioManager audioManager = (AudioManager) C15678a.m80396h((AudioManager) applicationContext.getSystemService(AudioConfig.DIR_AUDIO));
        this.f95372d = audioManager;
        this.f95374f = 3;
        this.f95375g = m91141f(audioManager, 3);
        this.f95376h = m91140e(audioManager, this.f95374f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f95373e = cVar;
        } catch (RuntimeException e10) {
            C15710s.m80718j("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m91140e(AudioManager audioManager, int i10) {
        if (C15703m0.f83822a >= 23) {
            return audioManager.isStreamMute(i10);
        }
        return m91141f(audioManager, i10) == 0;
    }

    /* JADX INFO: renamed from: f */
    public static int m91141f(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append("Could not retrieve stream volume for stream type ");
            sb2.append(i10);
            C15710s.m80718j("StreamVolumeManager", sb2.toString(), e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m91142c() {
        return this.f95372d.getStreamMaxVolume(this.f95374f);
    }

    /* JADX INFO: renamed from: d */
    public int m91143d() {
        if (C15703m0.f83822a >= 28) {
            return this.f95372d.getStreamMinVolume(this.f95374f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public void m91144g() {
        c cVar = this.f95373e;
        if (cVar != null) {
            try {
                this.f95369a.unregisterReceiver(cVar);
            } catch (RuntimeException e10) {
                C15710s.m80718j("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            this.f95373e = null;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m91145h(int i10) {
        if (this.f95374f == i10) {
            return;
        }
        this.f95374f = i10;
        m91146i();
        this.f95371c.mo91147p(i10);
    }

    /* JADX INFO: renamed from: i */
    public final void m91146i() {
        int iM91141f = m91141f(this.f95372d, this.f95374f);
        boolean zM91140e = m91140e(this.f95372d, this.f95374f);
        if (this.f95375g == iM91141f && this.f95376h == zM91140e) {
            return;
        }
        this.f95375g = iM91141f;
        this.f95376h = zM91140e;
        this.f95371c.mo91148w(iM91141f, zM91140e);
    }
}
