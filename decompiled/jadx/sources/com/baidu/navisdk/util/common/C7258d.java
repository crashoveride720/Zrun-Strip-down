package com.baidu.navisdk.util.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioManager;
import android.os.Message;
import android.provider.Settings;
import com.baidu.navisdk.bluetooth.C4518b;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.listener.C7354a;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7258d {

    /* JADX INFO: renamed from: f */
    public static final String f34679f = "d";

    /* JADX INFO: renamed from: g */
    public static boolean f34680g = false;

    /* JADX INFO: renamed from: h */
    public static boolean f34681h = false;

    /* JADX INFO: renamed from: i */
    public static boolean f34682i = false;

    /* JADX INFO: renamed from: a */
    private AudioManager f34683a;

    /* JADX INFO: renamed from: b */
    private Context f34684b;

    /* JADX INFO: renamed from: c */
    private boolean f34685c = false;

    /* JADX INFO: renamed from: d */
    private int f34686d = 3;

    /* JADX INFO: renamed from: e */
    @SuppressLint({"HandlerLeak"})
    private final HandlerC7426a f34687e = new a(f34679f);

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.d$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.arg1;
            int i11 = message.what;
            if (i11 != 5556) {
                switch (i11) {
                    case 1001:
                        LogUtil.m37974e(C7258d.f34679f, "mHander MSG_TYPE_OPEN_BT_SCO");
                        break;
                    case 1002:
                        LogUtil.m37974e(C7258d.f34679f, "mHander MSG_TYPE_CLOSE_BT_SCO");
                        break;
                    case 1003:
                        LogUtil.m37974e(C7258d.f34679f, "mHander MSG_TYPE_REFRESH_BLUETOOTH_MODE");
                        int bluetoothChannelMode = BNCommSettingManager.getInstance().getBluetoothChannelMode();
                        if (bluetoothChannelMode != 0) {
                            C4518b.m19928i().m19932a(bluetoothChannelMode);
                            if (C7258d.this.f34686d > 0) {
                                sendEmptyMessageDelayed(1003, 2000L);
                                C7258d.m38028e(C7258d.this);
                            }
                        }
                        try {
                            int streamVolume = ((AudioManager) C7258d.this.f34684b.getSystemService(AudioConfig.DIR_AUDIO)).getStreamVolume(3);
                            InterfaceC4733n interfaceC4733nM38000n = C7255b0.m38000n();
                            if (interfaceC4733nM38000n != null) {
                                interfaceC4733nM38000n.mo21343a(streamVolume <= 0);
                            }
                        } catch (Exception e10) {
                            LogUtil.m37974e(C7258d.f34679f, "AudioUtil getStreamVolume Exception: " + e10.getMessage());
                            return;
                        }
                        break;
                }
                return;
            }
            if (i10 == 1) {
                LogUtil.m37974e(C7258d.f34679f, "CALL_STATE_RINGING");
                C7258d.f34681h = true;
                if (C7258d.f34680g) {
                    C7258d.this.f34687e.removeMessages(1001);
                    C7258d.this.f34687e.removeMessages(1002);
                    C7258d.this.f34687e.removeMessages(1003);
                    if (C7258d.this.f34683a != null && C7258d.this.f34684b != null && C7258d.this.m38031a()) {
                        C7258d.f34682i = true;
                    }
                    C7258d.this.f34687e.sendEmptyMessage(1002);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                LogUtil.m37974e(C7258d.f34679f, "CALL_STATE_IDLE");
                if (C7258d.f34681h) {
                    C7258d.this.f34686d = 3;
                    C7258d.this.f34687e.sendEmptyMessageDelayed(1003, 1000L);
                }
                if (BNCommSettingManager.getInstance().isPlayVoiceWhenCalling()) {
                    C4666b.m21077k(3);
                }
                C7258d.f34681h = false;
                return;
            }
            LogUtil.m37974e(C7258d.f34679f, "CALL_STATE_OFFHOOK");
            C7258d.f34681h = true;
            if (C7258d.f34680g) {
                C7258d.this.f34687e.removeMessages(1001);
                C7258d.this.f34687e.removeMessages(1002);
                if (C7258d.this.f34683a != null && C7258d.this.f34684b != null && C7258d.this.m38031a()) {
                    C7258d.f34682i = true;
                }
                C7258d.this.f34687e.sendEmptyMessageDelayed(1002, 2000L);
            }
            if (BNCommSettingManager.getInstance().isPlayVoiceWhenCalling()) {
                C4666b.m21077k(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.d$b */
    public class b implements AudioManager.OnAudioFocusChangeListener {
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
        }
    }

    static {
        new b();
    }

    public C7258d(Context context) {
        m38030a(context);
    }

    /* JADX INFO: renamed from: c */
    private void m38025c() {
        LogUtil.m37974e(f34679f, "handleOpenSCOFail");
        TipTool.onCreateToastDialog(this.f34684b, JarUtils.getResources().getString(C4662R.string.nsdk_string_blue_tooth_open_sco_fail));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m38027d() {
        if (!C7261e0.m38066l()) {
            return false;
        }
        try {
            return Settings.System.getInt(C4665a.m20958c().m20959a().getContentResolver(), "volume_panel_mute_enable") == 1;
        } catch (Exception e10) {
            LogUtil.m37974e(f34679f, "isSmartisanPanelMute exception:" + e10.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m38028e(C7258d c7258d) {
        int i10 = c7258d.f34686d;
        c7258d.f34686d = i10 - 1;
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public void m38030a(Context context) {
        this.f34683a = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        this.f34684b = context;
        LogUtil.m37974e(f34679f, "initAudioUtils mAudioManager = " + this.f34683a + ", mContext = " + this.f34684b + ", sIsPhoneUsing = " + f34681h);
        C7354a.m38622a(this.f34687e);
    }

    /* JADX INFO: renamed from: b */
    public void m38032b() {
        LogUtil.m37974e(f34679f, "unInitAudio");
        this.f34687e.removeMessages(1001);
        this.f34687e.removeMessages(1002);
        this.f34687e.removeMessages(1003);
        C7354a.m38626b(this.f34687e);
        this.f34683a = null;
        this.f34684b = null;
    }

    /* JADX INFO: renamed from: c */
    public static int m38023c(Context context) {
        if (context != null) {
            try {
                return m38021b(context).getStreamVolume(3);
            } catch (Exception unused) {
            }
        }
        return 11;
    }

    /* JADX INFO: renamed from: b */
    public static AudioManager m38021b(Context context) {
        return (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m38031a() {
        return this.f34685c;
    }

    /* JADX INFO: renamed from: a */
    public void m38029a(int i10) {
        LogUtil.m37974e(f34679f, "openSCO fromType = " + i10);
        if (this.f34683a == null || this.f34684b == null || f34681h) {
            m38025c();
        }
    }
}
