package com.google.android.gms.internal.ads;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class sq5 extends AudioDeviceCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ wq5 f56552a;

    public /* synthetic */ sq5(wq5 wq5Var, byte[] bArr) {
        Objects.requireNonNull(wq5Var);
        this.f56552a = wq5Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.f56552a.m57543i();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        String str = m93.f52494a;
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            wq5 wq5Var = this.f56552a;
            if (Objects.equals(audioDeviceInfo, wq5Var.m57544j())) {
                wq5Var.m57545k(null);
                break;
            }
        }
        this.f56552a.m57543i();
    }
}
