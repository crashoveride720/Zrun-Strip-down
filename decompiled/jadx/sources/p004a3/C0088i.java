package p004a3;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import java.util.Objects;
import p567q2.C17550b;
import p593r2.C17976d;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0088i {

    /* JADX INFO: renamed from: a */
    public final Context f281a;

    /* JADX INFO: renamed from: b */
    public final f f282b;

    /* JADX INFO: renamed from: c */
    public final Handler f283c;

    /* JADX INFO: renamed from: d */
    public final c f284d;

    /* JADX INFO: renamed from: e */
    public final BroadcastReceiver f285e;

    /* JADX INFO: renamed from: f */
    public final d f286f;

    /* JADX INFO: renamed from: g */
    public C0079e f287g;

    /* JADX INFO: renamed from: h */
    public C0090j f288h;

    /* JADX INFO: renamed from: i */
    public C17550b f289i;

    /* JADX INFO: renamed from: j */
    public boolean f290j;

    /* JADX INFO: renamed from: a3.i$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m406a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            C17976d.m87642c(context).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        /* JADX INFO: renamed from: b */
        public static void m407b(Context context, AudioDeviceCallback audioDeviceCallback) {
            C17976d.m87642c(context).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    /* JADX INFO: renamed from: a3.i$c */
    public final class c extends AudioDeviceCallback {
        public c() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            C0088i c0088i = C0088i.this;
            c0088i.m400f(C0079e.m364f(c0088i.f281a, C0088i.this.f289i, C0088i.this.f288h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (C18643w0.m90442q(audioDeviceInfoArr, C0088i.this.f288h)) {
                C0088i.this.f288h = null;
            }
            C0088i c0088i = C0088i.this;
            c0088i.m400f(C0079e.m364f(c0088i.f281a, C0088i.this.f289i, C0088i.this.f288h));
        }
    }

    /* JADX INFO: renamed from: a3.i$d */
    public final class d extends ContentObserver {

        /* JADX INFO: renamed from: a */
        public final ContentResolver f292a;

        /* JADX INFO: renamed from: b */
        public final Uri f293b;

        public d(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f292a = contentResolver;
            this.f293b = uri;
        }

        /* JADX INFO: renamed from: a */
        public void m408a() {
            this.f292a.registerContentObserver(this.f293b, false, this);
        }

        /* JADX INFO: renamed from: b */
        public void m409b() {
            this.f292a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            C0088i c0088i = C0088i.this;
            c0088i.m400f(C0079e.m364f(c0088i.f281a, C0088i.this.f289i, C0088i.this.f288h));
        }
    }

    /* JADX INFO: renamed from: a3.i$e */
    public final class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            C0088i c0088i = C0088i.this;
            c0088i.m400f(C0079e.m363e(context, intent, c0088i.f289i, C0088i.this.f288h));
        }
    }

    /* JADX INFO: renamed from: a3.i$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo410a(C0079e c0079e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0088i(Context context, f fVar, C17550b c17550b, C0090j c0090j) {
        Context applicationContext = context.getApplicationContext();
        this.f281a = applicationContext;
        this.f282b = (f) C18598a.m90016e(fVar);
        this.f289i = c17550b;
        this.f288h = c0090j;
        Handler handlerM90350A = C18643w0.m90350A();
        this.f283c = handlerM90350A;
        this.f284d = new c();
        this.f285e = new e();
        Uri uriM366i = C0079e.m366i();
        this.f286f = uriM366i != null ? new d(handlerM90350A, applicationContext.getContentResolver(), uriM366i) : null;
    }

    /* JADX INFO: renamed from: f */
    public final void m400f(C0079e c0079e) {
        if (!this.f290j || c0079e.equals(this.f287g)) {
            return;
        }
        this.f287g = c0079e;
        this.f282b.mo410a(c0079e);
    }

    /* JADX INFO: renamed from: g */
    public void m401g(C0079e c0079e) {
        m400f(c0079e);
    }

    /* JADX INFO: renamed from: h */
    public C0079e m402h() {
        if (this.f290j) {
            return (C0079e) C18598a.m90016e(this.f287g);
        }
        this.f290j = true;
        d dVar = this.f286f;
        if (dVar != null) {
            dVar.m408a();
        }
        c cVar = this.f284d;
        if (cVar != null) {
            b.m406a(this.f281a, cVar, this.f283c);
        }
        C0079e c0079eM363e = C0079e.m363e(this.f281a, this.f281a.registerReceiver(this.f285e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f283c), this.f289i, this.f288h);
        this.f287g = c0079eM363e;
        return c0079eM363e;
    }

    /* JADX INFO: renamed from: i */
    public void m403i(C17550b c17550b) {
        this.f289i = c17550b;
        m400f(C0079e.m364f(this.f281a, c17550b, this.f288h));
    }

    /* JADX INFO: renamed from: j */
    public void m404j(AudioDeviceInfo audioDeviceInfo) {
        C0090j c0090j = this.f288h;
        if (Objects.equals(audioDeviceInfo, c0090j == null ? null : c0090j.f296a)) {
            return;
        }
        C0090j c0090j2 = audioDeviceInfo != null ? new C0090j(audioDeviceInfo) : null;
        this.f288h = c0090j2;
        m400f(C0079e.m364f(this.f281a, this.f289i, c0090j2));
    }

    /* JADX INFO: renamed from: k */
    public void m405k() {
        if (this.f290j) {
            this.f287g = null;
            c cVar = this.f284d;
            if (cVar != null) {
                b.m407b(this.f281a, cVar);
            }
            this.f281a.unregisterReceiver(this.f285e);
            d dVar = this.f286f;
            if (dVar != null) {
                dVar.m409b();
            }
            this.f290j = false;
        }
    }
}
