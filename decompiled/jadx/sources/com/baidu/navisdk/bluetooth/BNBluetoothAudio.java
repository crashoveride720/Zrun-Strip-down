package com.baidu.navisdk.bluetooth;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: loaded from: classes2.dex */
public class BNBluetoothAudio {

    /* JADX INFO: renamed from: g */
    private static final String f21661g = C4518b.f21686h;

    /* JADX INFO: renamed from: a */
    private final AudioManager f21662a;

    /* JADX INFO: renamed from: b */
    private final Context f21663b;

    /* JADX INFO: renamed from: c */
    private boolean f21664c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4516g f21665d;

    /* JADX INFO: renamed from: e */
    private final BroadcastReceiver f21666e = new BroadcastReceiver() { // from class: com.baidu.navisdk.bluetooth.BNBluetoothAudio.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
            LogUtil.m37974e(BNBluetoothAudio.f21661g, "openSCO onReceive state = " + intExtra);
            if (1 == intExtra) {
                if (Build.VERSION.SDK_INT >= 30) {
                    BNBluetoothAudio.this.f21662a.setSpeakerphoneOn(false);
                }
                BNBluetoothAudio.this.f21662a.setBluetoothScoOn(true);
                boolean zEquals = Build.MODEL.equals("e1810c_v75_gwdz1");
                BNBluetoothAudio bNBluetoothAudio = BNBluetoothAudio.this;
                if (zEquals) {
                    bNBluetoothAudio.f21662a.setMode(2);
                } else {
                    bNBluetoothAudio.f21662a.setMode(3);
                }
                C4666b.m21077k(3);
                BNBluetoothAudio.this.m19904c(1);
                C7418c.m39119a().mo18733a((AbstractCallableC7422g) BNBluetoothAudio.this.f21667f, true);
                try {
                    BNBluetoothAudio.this.f21663b.unregisterReceiver(BNBluetoothAudio.this.f21666e);
                } catch (IllegalArgumentException e10) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(BNBluetoothAudio.f21661g, e10.getMessage());
                    }
                }
            }
        }
    };

    /* JADX INFO: renamed from: f */
    private final AbstractC7421f f21667f = new C4511b("open_sco_timeout", null);

    /* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.BNBluetoothAudio$a */
    public class C4510a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21672a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4510a(String str, String str2, int i10) {
            super(str, str2);
            this.f21672a = i10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            int i10 = this.f21672a;
            if (i10 == 1) {
                BNBluetoothAudio.this.m19908e();
                return null;
            }
            BNBluetoothAudio bNBluetoothAudio = BNBluetoothAudio.this;
            if (i10 == 2) {
                bNBluetoothAudio.m19911f();
                return null;
            }
            bNBluetoothAudio.m19907d();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.BNBluetoothAudio$b */
    public class C4511b extends AbstractC7421f<String, String> {
        public C4511b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "startBluetoothSco timeout");
            }
            BNBluetoothAudio.this.m19900b(1);
            try {
                TipTool.onCreateToastDialog(BNBluetoothAudio.this.f21663b, "蓝牙电话声道设置失败", true);
                BNBluetoothAudio.this.f21663b.unregisterReceiver(BNBluetoothAudio.this.f21666e);
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.BNBluetoothAudio$c */
    public class C4512c extends AbstractC7421f<String, String> {
        public C4512c(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            BNBluetoothAudio.this.m19917i();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.BNBluetoothAudio$d */
    public class C4513d extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21676a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4513d(String str, String str2, int i10) {
            super(str, str2);
            this.f21676a = i10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (BNBluetoothAudio.this.f21665d != null) {
                BNBluetoothAudio.this.f21665d.mo19921a(this.f21676a);
                BNBluetoothAudio.this.f21665d = null;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.BNBluetoothAudio$e */
    public class C4514e extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21678a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f21679b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4514e(String str, String str2, int i10, int i11) {
            super(str, str2);
            this.f21678a = i10;
            this.f21679b = i11;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (BNBluetoothAudio.this.f21665d != null) {
                BNBluetoothAudio.this.f21665d.mo19922a(this.f21678a, this.f21679b);
                BNBluetoothAudio.this.f21665d = null;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.BNBluetoothAudio$f */
    public class C4515f extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21681a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4515f(String str, String str2, int i10) {
            super(str, str2);
            this.f21681a = i10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (BNBluetoothAudio.this.f21665d != null) {
                BNBluetoothAudio.this.f21665d.mo19922a(this.f21681a, 0);
                BNBluetoothAudio.this.f21665d = null;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.BNBluetoothAudio$g */
    public interface InterfaceC4516g {
        /* JADX INFO: renamed from: a */
        void mo19921a(int i10);

        /* JADX INFO: renamed from: a */
        void mo19922a(int i10, int i11);
    }

    public BNBluetoothAudio(Context context) {
        this.f21663b = context;
        this.f21662a = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
    }

    /* JADX INFO: renamed from: a */
    private void m19893a(final int i10) {
        final boolean zM19913g = m19913g();
        if (!zM19913g) {
            m19899a(true);
            this.f21664c = false;
            m19895a(2000L);
        }
        this.f21662a.stopBluetoothSco();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.baidu.navisdk.bluetooth.BNBluetoothAudio.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                LogUtil.m37974e(C4518b.f21686h, "closeSCO onReceive state = " + intExtra);
                if (intExtra == 0 || !BNBluetoothAudio.this.f21662a.isBluetoothScoOn()) {
                    BNBluetoothAudio.this.f21662a.setBluetoothScoOn(false);
                    BNBluetoothAudio.this.f21662a.setMode(i10);
                    C4666b.m21077k(3);
                    if (!BNBluetoothAudio.this.f21662a.isSpeakerphoneOn()) {
                        BNBluetoothAudio.this.f21662a.setSpeakerphoneOn(true);
                    }
                    boolean z10 = zM19913g;
                    if (!z10) {
                        BNBluetoothAudio.this.m19899a(z10);
                    }
                    int i11 = i10;
                    BNBluetoothAudio bNBluetoothAudio = BNBluetoothAudio.this;
                    if (i11 == 0) {
                        bNBluetoothAudio.m19904c(0);
                    } else {
                        bNBluetoothAudio.m19904c(2);
                    }
                    try {
                        BNBluetoothAudio.this.f21663b.unregisterReceiver(this);
                    } catch (IllegalArgumentException e10) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e(BNBluetoothAudio.f21661g, e10.getMessage());
                        }
                    }
                }
            }
        };
        int i11 = Build.VERSION.SDK_INT;
        Context context = this.f21663b;
        if (i11 >= 33) {
            context.registerReceiver(broadcastReceiver, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"), 4);
        } else {
            context.registerReceiver(broadcastReceiver, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19904c(int i10) {
        C7418c.m39119a().mo18732a((AbstractC7421f) new C4513d("modeSwitchSuccess", null, i10), new C7420e(99, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m19907d() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f21661g, "changeToDefault ");
        }
        C4666b.m21077k(3);
        if (this.f21662a.isBluetoothScoOn()) {
            m19893a(0);
            return;
        }
        this.f21662a.setMode(0);
        if (!this.f21662a.isSpeakerphoneOn()) {
            this.f21662a.setSpeakerphoneOn(true);
        }
        m19904c(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m19908e() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f21661g, "changeToSCO ");
        }
        if (this.f21662a.isBluetoothScoOn()) {
            m19904c(1);
        } else if (this.f21662a.isBluetoothScoAvailableOffCall()) {
            LogUtil.m37974e(f21661g, "openSCO startBluetoothSco");
            m19915h();
        } else {
            m19900b(1);
            LogUtil.m37974e(f21661g, "openSCO not support BluetoothScoAvailableOffCall");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m19911f() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f21661g, "changeToSpeaker isSupportBluetoothSpeaker " + C4517a.m19925a());
        }
        if (!C4517a.m19925a()) {
            m19900b(2);
            return;
        }
        if (this.f21662a.isBluetoothScoOn()) {
            m19893a(3);
            return;
        }
        this.f21662a.setMode(3);
        if (this.f21662a.getMode() != 3) {
            m19900b(2);
            return;
        }
        if (!this.f21662a.isSpeakerphoneOn()) {
            this.f21662a.setSpeakerphoneOn(true);
        }
        C4666b.m21077k(3);
        m19904c(2);
    }

    /* JADX INFO: renamed from: g */
    private boolean m19913g() {
        return this.f21662a.isStreamMute(3);
    }

    /* JADX INFO: renamed from: h */
    private void m19915h() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f21661g, "openSCO ");
        }
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f21663b;
        if (i10 >= 33) {
            context.registerReceiver(this.f21666e, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"), 4);
        } else {
            context.registerReceiver(this.f21666e, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
        }
        this.f21662a.startBluetoothSco();
        C7418c.m39119a().mo39125b(this.f21667f, new C7420e(2, 0), 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m19917i() {
        if (this.f21664c) {
            return;
        }
        this.f21664c = true;
        m19899a(false);
    }

    /* JADX INFO: renamed from: b */
    public void m19920b() {
        LogUtil.m37974e(f21661g, "resetAudio");
        C4666b.m21077k(3);
        AudioManager audioManager = this.f21662a;
        if (audioManager != null) {
            audioManager.setMode(0);
            if (this.f21662a.isSpeakerphoneOn()) {
                return;
            }
            this.f21662a.setSpeakerphoneOn(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m19900b(int i10) {
        C7418c.m39119a().mo18732a((AbstractC7421f) new C4515f("modeSwitchFail", null, i10), new C7420e(99, 0));
    }

    /* JADX INFO: renamed from: a */
    public void m19918a(int i10, InterfaceC4516g interfaceC4516g) {
        this.f21665d = interfaceC4516g;
        if (m19919a()) {
            m19894a(i10, 1);
        } else {
            C7418c.m39119a().mo39126c(new C4510a("BNBluetoothAudio-setPlayMode", null, i10), new C7420e(99, 0));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m19919a() {
        return C7261e0.m38057f(this.f21663b);
    }

    /* JADX INFO: renamed from: a */
    private void m19895a(long j10) {
        C7418c.m39119a().mo39124a(new C4512c("BNBluetoothAudio-setPlayMode", null), new C7420e(99, 0), j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19899a(boolean z10) {
        AudioManager audioManager = this.f21662a;
        if (z10) {
            audioManager.adjustStreamVolume(3, -100, 8);
        } else {
            audioManager.adjustStreamVolume(3, 1, 8);
            this.f21662a.adjustStreamVolume(3, 100, 8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19894a(int i10, int i11) {
        C7418c.m39119a().mo18732a((AbstractC7421f) new C4514e("modeSwitchFail", null, i10, i11), new C7420e(99, 0));
    }
}
