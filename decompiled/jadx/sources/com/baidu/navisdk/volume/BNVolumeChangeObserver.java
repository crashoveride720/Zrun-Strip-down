package com.baidu.navisdk.volume;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import com.baidu.p057b.C3582i;
import com.jieli.component.audio.AudioConfig;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes3.dex */
public final class BNVolumeChangeObserver {

    /* JADX INFO: renamed from: a */
    private final Context f35630a;

    /* JADX INFO: renamed from: b */
    private InterfaceC7441b f35631b;

    /* JADX INFO: renamed from: c */
    private VolumeReceiver f35632c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f35633d;

    public static final class VolumeReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private final WeakReference<BNVolumeChangeObserver> f35634a;

        public VolumeReceiver(BNVolumeChangeObserver bNVolumeChangeObserver) {
            bNVolumeChangeObserver.getClass();
            this.f35634a = new WeakReference<>(bNVolumeChangeObserver);
        }

        /* JADX INFO: renamed from: a */
        private final boolean m39168a(Intent intent) {
            return intent.getAction() != null && C15526s.m79938b(intent.getAction(), "android.media.VOLUME_CHANGED_ACTION") && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BNVolumeChangeObserver bNVolumeChangeObserver;
            context.getClass();
            intent.getClass();
            WeakReference<BNVolumeChangeObserver> weakReference = this.f35634a;
            if (weakReference == null || (bNVolumeChangeObserver = weakReference.get()) == null || bNVolumeChangeObserver.f35631b == null || !m39168a(intent)) {
                return;
            }
            InterfaceC7441b interfaceC7441b = bNVolumeChangeObserver.f35631b;
            interfaceC7441b.getClass();
            interfaceC7441b.mo28598a(bNVolumeChangeObserver.m39164a());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.volume.BNVolumeChangeObserver$b */
    public interface InterfaceC7441b {
        /* JADX INFO: renamed from: a */
        void mo28598a(int i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.volume.BNVolumeChangeObserver$c */
    public static final class C7442c extends AbstractC15528u implements InterfaceC16556a<AudioManager> {
        public C7442c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final AudioManager invoke() {
            Object systemService = BNVolumeChangeObserver.this.f35630a.getSystemService(AudioConfig.DIR_AUDIO);
            if (systemService != null) {
                return (AudioManager) systemService;
            }
            C3582i.m15514a("null cannot be cast to non-null type android.media.AudioManager");
            return null;
        }
    }

    static {
        new C7440a(null);
    }

    public BNVolumeChangeObserver(Context context) {
        context.getClass();
        this.f35630a = context;
        this.f35633d = C20228j.m95603a(new C7442c());
    }

    /* JADX INFO: renamed from: c */
    private final AudioManager m39163c() {
        return (AudioManager) this.f35633d.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m39165a(InterfaceC7441b interfaceC7441b) {
        m39167b(interfaceC7441b);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        VolumeReceiver volumeReceiver = new VolumeReceiver(this);
        this.f35632c = volumeReceiver;
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f35630a;
        if (i10 >= 33) {
            context.registerReceiver(volumeReceiver, intentFilter, 4);
        } else {
            context.registerReceiver(volumeReceiver, intentFilter);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m39166b() {
        VolumeReceiver volumeReceiver = this.f35632c;
        if (volumeReceiver != null) {
            try {
                this.f35630a.unregisterReceiver(volumeReceiver);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        this.f35631b = null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.volume.BNVolumeChangeObserver$a */
    public static final class C7440a {
        public /* synthetic */ C7440a(C15509j c15509j) {
            this();
        }

        private C7440a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m39167b(InterfaceC7441b interfaceC7441b) {
        this.f35631b = interfaceC7441b;
    }

    /* JADX INFO: renamed from: a */
    public final int m39164a() {
        return m39163c().getStreamVolume(3);
    }
}
