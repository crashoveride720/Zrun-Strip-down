package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
public final class et5 {

    /* JADX INFO: renamed from: a */
    public final AudioTrack f47126a;

    /* JADX INFO: renamed from: b */
    public final at5 f47127b;

    /* JADX INFO: renamed from: c */
    public final Handler f47128c;

    /* JADX INFO: renamed from: d */
    public AudioRouting.OnRoutingChangedListener f47129d;

    public /* synthetic */ et5(AudioTrack audioTrack, at5 at5Var, byte[] bArr) {
        this.f47126a = audioTrack;
        this.f47127b = at5Var;
        Handler handlerM52683D = m93.m52683D(null);
        this.f47128c = handlerM52683D;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: com.google.android.gms.internal.ads.dt5
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final /* synthetic */ void onRoutingChanged(AudioRouting audioRouting) {
                this.f46174a.m48857a(audioRouting);
            }
        };
        this.f47129d = onRoutingChangedListener;
        audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, handlerM52683D);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m48857a(final AudioRouting audioRouting) {
        if (this.f47129d == null) {
            return;
        }
        si1.m55700a().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.bt5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f44727a.m48858b(audioRouting);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m48858b(AudioRouting audioRouting) {
        final AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.f47128c.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ct5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f45533a.m48859c(routedDevice);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m48859c(AudioDeviceInfo audioDeviceInfo) {
        if (this.f47129d == null) {
            return;
        }
        ut5 ut5Var = ((tt5) this.f47127b).f57385a;
        if (ut5Var.m56715j() != null) {
            ut5Var.m56715j().m57537c(audioDeviceInfo);
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m48860d() {
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = this.f47129d;
        onRoutingChangedListener.getClass();
        this.f47126a.removeOnRoutingChangedListener(onRoutingChangedListener);
        this.f47129d = null;
    }
}
