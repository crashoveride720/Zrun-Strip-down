package com.baidu.tts;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.tools.ConfigTool;

/* JADX INFO: renamed from: com.baidu.tts.r0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8091r0 extends AbstractC8050k0 {
    public C8091r0(C8080p0 c8080p0) {
        super(c8080p0);
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42963a(C8133x4 c8133x4) {
        create();
        if (this.f38934a.f38908d != this) {
            this.f38934a.mo42963a(c8133x4);
        }
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8039i3
    public TtsError create() {
        C8080p0 c8080p0 = this.f38934a;
        C8103t0 c8103t0 = (C8103t0) c8080p0.f39071f;
        c8103t0.f39219a = new C8074o0(c8080p0);
        C8103t0.a aVar = c8103t0.f39238c;
        int i10 = aVar.f39248c;
        c8103t0.f39247l = i10;
        int i11 = aVar.f39249d;
        int i12 = aVar.f39250e;
        int i13 = aVar.f39234a;
        int i14 = aVar.f39251f;
        int i15 = aVar.f39254i;
        int i16 = aVar.f39255j;
        int iM43030a = c8103t0.m43030a(i10, i11, i12);
        int i17 = ConfigTool.sPlayStreamType;
        if (i17 == 2 || i17 != 1) {
            c8103t0.f39237b = new AudioTrack(new AudioAttributes.Builder().setUsage(i15).setContentType(i16).build(), new AudioFormat.Builder().setSampleRate(i10).setEncoding(i12).setChannelMask(i11).build(), iM43030a, i14, 0);
        } else {
            c8103t0.f39237b = new AudioTrack(i13, i10, i11, i12, iM43030a, i14);
        }
        C8103t0.a aVar2 = c8103t0.f39238c;
        c8103t0.f39237b.setStereoVolume(aVar2.f39252g, aVar2.f39253h);
        C8080p0 c8080p1 = this.f38934a;
        c8080p1.f38908d = c8080p1.f39073h;
        return null;
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42961a() {
        create();
        if (this.f38934a.f38908d != this) {
            this.f38934a.mo42961a();
        }
    }
}
