package sk;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.location.LocationConst;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.component.audio.AudioConfig;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: sk.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C18510e {

    /* JADX INFO: renamed from: t */
    public static final b f94227t = new b(null);

    /* JADX INFO: renamed from: u */
    public static volatile C18510e f94228u;

    /* JADX INFO: renamed from: a */
    public final Context f94229a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20877n0 f94230b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f94231c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2058w<a> f94232d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2041k0<a> f94233e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC2058w<EnumC18512g> f94234f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2041k0<EnumC18512g> f94235g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC2058w<Boolean> f94236h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2041k0<Boolean> f94237i;

    /* JADX INFO: renamed from: j */
    public boolean f94238j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f94239k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC2058w<Boolean> f94240l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC2041k0<Boolean> f94241m;

    /* JADX INFO: renamed from: n */
    public AudioDeviceInfo f94242n;

    /* JADX INFO: renamed from: o */
    public BluetoothA2dp f94243o;

    /* JADX INFO: renamed from: p */
    public BluetoothHeadset f94244p;

    /* JADX INFO: renamed from: q */
    public boolean f94245q;

    /* JADX INFO: renamed from: r */
    public final d f94246r;

    /* JADX INFO: renamed from: s */
    public AudioDeviceCallback f94247s;

    /* JADX INFO: renamed from: sk.e$a */
    public enum a {
        CALL,
        MUSIC;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC13781a f94251d = C13782b.m73170a(m89827a());
    }

    /* JADX INFO: renamed from: sk.e$c */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f94252a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f94253b;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.CALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.MUSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f94252a = iArr;
            int[] iArr2 = new int[EnumC18512g.values().length];
            try {
                iArr2[EnumC18512g.EARPIECE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC18512g.SPEAKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC18512g.BLUETOOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC18512g.BLUETOOTH_SCO.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC18512g.WIRED_HEADSET.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f94253b = iArr2;
        }
    }

    /* JADX INFO: renamed from: sk.e$d */
    public static final class d extends BroadcastReceiver {
        public d() {
        }

        /* JADX INFO: renamed from: a */
        public static void m89829a(C18510e c18510e) {
            c18510e.m89813m();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent != null ? intent.getAction() : null;
            if (action != null) {
                switch (action.hashCode()) {
                    case -1692127708:
                        if (action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                            int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0);
                            if (intExtra == 0) {
                                C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("蓝牙 SCO 已断开", new Object[0]);
                                C18510e.this.f94240l.setValue(Boolean.FALSE);
                                C18510e.this.m89813m();
                                break;
                            } else if (intExtra == 1) {
                                C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("蓝牙 SCO 已连接", new Object[0]);
                                C18510e.this.f94240l.setValue(Boolean.TRUE);
                                C18510e.this.m89813m();
                                break;
                            } else if (intExtra == 2) {
                                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("蓝牙 SCO 连接中...", new Object[0]);
                                break;
                            }
                        }
                        break;
                    case -1676458352:
                        if (action.equals("android.intent.action.HEADSET_PLUG")) {
                            int intExtra2 = intent.getIntExtra(LocationConst.HDYawConst.KEY_HD_YAW_STATE, 0);
                            String stringExtra = intent.getStringExtra("name");
                            if (intExtra2 == 1) {
                                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("有线耳机已插入: " + stringExtra, new Object[0]);
                            } else {
                                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("有线耳机已拔出: " + stringExtra, new Object[0]);
                            }
                            C18510e.this.m89813m();
                            break;
                        }
                        break;
                    case -301431627:
                        if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                            BluetoothDevice bluetoothDevice = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("蓝牙设备 ACL 已连接: " + (bluetoothDevice != null ? bluetoothDevice.getName() : null), new Object[0]);
                            Handler handler = new Handler(Looper.getMainLooper());
                            final C18510e c18510e = C18510e.this;
                            handler.postDelayed(new Runnable() { // from class: sk.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C18510e.d.m89829a(c18510e);
                                }
                            }, 500L);
                            break;
                        }
                        break;
                    case 545516589:
                        if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                            int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                            BluetoothDevice bluetoothDevice2 = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            if (intExtra3 == 0) {
                                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("蓝牙 Headset 设备已断开: " + (bluetoothDevice2 != null ? bluetoothDevice2.getName() : null), new Object[0]);
                                C18510e.this.m89813m();
                                break;
                            } else if (intExtra3 == 2) {
                                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("蓝牙 Headset 设备已连接: " + (bluetoothDevice2 != null ? bluetoothDevice2.getName() : null), new Object[0]);
                                C18510e.this.m89813m();
                                break;
                            }
                        }
                        break;
                    case 1244161670:
                        if (action.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED")) {
                            int intExtra4 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                            BluetoothDevice bluetoothDevice3 = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            if (intExtra4 == 0) {
                                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("蓝牙 A2DP 设备已断开: " + (bluetoothDevice3 != null ? bluetoothDevice3.getName() : null), new Object[0]);
                                C18510e.this.m89813m();
                                break;
                            } else if (intExtra4 == 2) {
                                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("蓝牙 A2DP 设备已连接: " + (bluetoothDevice3 != null ? bluetoothDevice3.getName() : null), new Object[0]);
                                C18510e.this.m89813m();
                                break;
                            }
                        }
                        break;
                    case 1821585647:
                        if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                            BluetoothDevice bluetoothDevice4 = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("蓝牙设备 ACL 已断开: " + (bluetoothDevice4 != null ? bluetoothDevice4.getName() : null), new Object[0]);
                            C18510e.this.m89813m();
                            break;
                        }
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: sk.e$e */
    @InterfaceC13435f(m71960c = "com.zijun.oboelib.api.AudioOutputManager$checkProfileReady$1", m71961f = "AudioOutputManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f94255h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C18510e.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f94255h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C18510e.this.m89813m();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: sk.e$f */
    @InterfaceC13435f(m71960c = "com.zijun.oboelib.api.AudioOutputManager$enableBluetoothSco$1", m71961f = "AudioOutputManager.kt", m71962l = {807}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f94257h;

        /* JADX INFO: renamed from: i */
        public int f94258i;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C18510e.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0056  */
        /* JADX WARN: Code duplicated, block: B:20:0x0064  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003d -> B:16:0x0040). Please report as a decompilation issue!!! */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10;
            Object objM10689f = C2524c.m10689f();
            int i11 = this.f94258i;
            if (i11 == 0) {
                C20234p.m95621b(obj);
                i10 = 0;
                if (i10 < 10 || ((Boolean) C18510e.this.f94240l.getValue()).booleanValue()) {
                    if (((Boolean) C18510e.this.f94240l.getValue()).booleanValue()) {
                        C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("✅ 蓝牙 SCO 连接成功", new Object[0]);
                    } else {
                        C15836a.f84054a.m80962q("AudioOutputManager").mo80959n("⚠️ 蓝牙 SCO 连接超时（2秒），但仍继续使用", new Object[0]);
                    }
                    return C20221e0.f100007a;
                }
                this.f94257h = i10;
                this.f94258i = 1;
                if (C20917x0.m98062a(200L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i10 = this.f94257h;
                C20234p.m95621b(obj);
            }
            i10++;
            if (i10 < 10) {
            }
            if (((Boolean) C18510e.this.f94240l.getValue()).booleanValue()) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("✅ 蓝牙 SCO 连接成功", new Object[0]);
            } else {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80959n("⚠️ 蓝牙 SCO 连接超时（2秒），但仍继续使用", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: sk.e$g */
    public static final class g implements BluetoothProfile.ServiceListener {
        public g() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i10, BluetoothProfile bluetoothProfile) {
            bluetoothProfile.getClass();
            if (i10 == 2) {
                C18510e.this.f94243o = (BluetoothA2dp) bluetoothProfile;
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("✅ BluetoothA2dp Profile 已连接", new Object[0]);
                C18510e.this.m89812l();
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i10) {
            if (i10 == 2) {
                C18510e.this.f94243o = null;
                C18510e.this.f94245q = false;
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("BluetoothA2dp Profile 已断开", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: sk.e$h */
    public static final class h implements BluetoothProfile.ServiceListener {
        public h() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i10, BluetoothProfile bluetoothProfile) {
            bluetoothProfile.getClass();
            if (i10 == 1) {
                C18510e.this.f94244p = (BluetoothHeadset) bluetoothProfile;
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("✅ BluetoothHeadset Profile 已连接", new Object[0]);
                C18510e.this.m89812l();
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i10) {
            if (i10 == 1) {
                C18510e.this.f94244p = null;
                C18510e.this.f94245q = false;
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("BluetoothHeadset Profile 已断开", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: sk.e$i */
    public static final class i extends AudioDeviceCallback {
        public i() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            audioDeviceInfoArr.getClass();
            super.onAudioDevicesAdded(audioDeviceInfoArr);
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("音频设备已添加: " + audioDeviceInfoArr.length + " 个设备", new Object[0]);
            C18510e c18510e = C18510e.this;
            int length = audioDeviceInfoArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                AudioDeviceInfo audioDeviceInfo = audioDeviceInfoArr[i10];
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("  - " + c18510e.m89821u(audioDeviceInfo.getType()), new Object[0]);
            }
            C18510e.this.m89813m();
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            audioDeviceInfoArr.getClass();
            super.onAudioDevicesRemoved(audioDeviceInfoArr);
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("音频设备已移除: " + audioDeviceInfoArr.length + " 个设备", new Object[0]);
            C18510e c18510e = C18510e.this;
            int length = audioDeviceInfoArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                AudioDeviceInfo audioDeviceInfo = audioDeviceInfoArr[i10];
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("  - " + c18510e.m89821u(audioDeviceInfo.getType()), new Object[0]);
            }
            C18510e.this.m89813m();
        }
    }

    public C18510e(Context context) {
        this.f94229a = context;
        this.f94230b = C20881o0.m98017a(C20834e1.m97805c().mo6503f1(C20923y2.m98072b(null, 1, null)));
        this.f94231c = C20228j.m95603a(new InterfaceC16556a() { // from class: sk.d
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C18510e.m89791a(this.f94226a);
            }
        });
        InterfaceC2058w<a> interfaceC2058wM8759a = C2045m0.m8759a(a.MUSIC);
        this.f94232d = interfaceC2058wM8759a;
        this.f94233e = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<EnumC18512g> interfaceC2058wM8759a2 = C2045m0.m8759a(EnumC18512g.SPEAKER);
        this.f94234f = interfaceC2058wM8759a2;
        this.f94235g = C2030f.m8696b(interfaceC2058wM8759a2);
        Boolean bool = Boolean.FALSE;
        InterfaceC2058w<Boolean> interfaceC2058wM8759a3 = C2045m0.m8759a(bool);
        this.f94236h = interfaceC2058wM8759a3;
        this.f94237i = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a4 = C2045m0.m8759a(bool);
        this.f94240l = interfaceC2058wM8759a4;
        this.f94241m = C2030f.m8696b(interfaceC2058wM8759a4);
        this.f94246r = new d();
        C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("AudioOutputManager 初始化", new Object[0]);
        m89824x();
        m89813m();
        m89806F();
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m89789J(C18510e c18510e, EnumC18512g enumC18512g, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC18512g = null;
        }
        c18510e.m89809I(enumC18512g);
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ void m89790L(C18510e c18510e, EnumC18512g enumC18512g, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC18512g = null;
        }
        c18510e.m89810K(enumC18512g);
    }

    /* JADX INFO: renamed from: a */
    public static AudioManager m89791a(C18510e c18510e) {
        Object systemService = c18510e.f94229a.getSystemService(AudioConfig.DIR_AUDIO);
        systemService.getClass();
        return (AudioManager) systemService;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m89801A() {
        return this.f94239k;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x019b  */
    /* JADX INFO: renamed from: B */
    public final boolean m89802B(BluetoothDevice bluetoothDevice) {
        AudioDeviceInfo[] devices;
        int length;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String str;
        try {
            try {
                if (this.f94245q) {
                    BluetoothA2dp bluetoothA2dp = this.f94243o;
                    if (bluetoothA2dp == null) {
                        z12 = false;
                        break;
                    }
                    try {
                        List<BluetoothDevice> connectedDevices = bluetoothA2dp.getConnectedDevices();
                        connectedDevices.getClass();
                        List<BluetoothDevice> list = connectedDevices;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (C15526s.m79938b(((BluetoothDevice) it.next()).getAddress(), bluetoothDevice.getAddress())) {
                                        z12 = true;
                                        break;
                                    }
                                }
                            }
                        }
                    } catch (SecurityException unused) {
                        C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("A2DP 权限不足", new Object[0]);
                    }
                    z12 = false;
                    break;
                    BluetoothHeadset bluetoothHeadset = this.f94244p;
                    if (bluetoothHeadset == null) {
                        z13 = false;
                        break;
                    }
                    try {
                        List<BluetoothDevice> connectedDevices2 = bluetoothHeadset.getConnectedDevices();
                        connectedDevices2.getClass();
                        List<BluetoothDevice> list2 = connectedDevices2;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator<T> it2 = list2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (C15526s.m79938b(((BluetoothDevice) it2.next()).getAddress(), bluetoothDevice.getAddress())) {
                                        z13 = true;
                                        break;
                                    }
                                }
                            }
                        }
                    } catch (SecurityException unused2) {
                        C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("Headset 权限不足", new Object[0]);
                    }
                    z13 = false;
                    break;
                    if (!z12 && !z13) {
                        C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("BluetoothProfile 检测: " + bluetoothDevice.getName() + " 未连接", new Object[0]);
                        return false;
                    }
                    if (z12 && z13) {
                        str = "A2DP + Headset";
                    } else {
                        str = z12 ? "A2DP" : "Headset";
                    }
                    C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("✅ BluetoothProfile 检测: " + bluetoothDevice.getName() + " 已连接 (" + str + ")", new Object[0]);
                    return true;
                }
                try {
                    try {
                        Object objInvoke = bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null);
                        Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("反射检测: " + bluetoothDevice.getName() + " 已连接", new Object[0]);
                            return true;
                        }
                        while (true) {
                            if (i10 >= length) {
                                z10 = false;
                                break;
                            }
                            AudioDeviceInfo audioDeviceInfo = devices[i10];
                            if (audioDeviceInfo.getType() != 8 && audioDeviceInfo.getType() != 7) {
                                z11 = false;
                            } else if (C15526s.m79938b(audioDeviceInfo.getAddress(), bluetoothDevice.getAddress())) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                z10 = true;
                                break;
                            }
                            i10++;
                        }
                    } catch (Exception e10) {
                        C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("反射检测失败: " + e10.getMessage(), new Object[0]);
                    }
                    devices = m89818r().getDevices(2);
                    devices.getClass();
                    length = devices.length;
                    i10 = 0;
                    if (z10) {
                        C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("AudioDeviceInfo 检测: " + bluetoothDevice.getName() + " 已连接", new Object[0]);
                        return true;
                    }
                } catch (Exception e11) {
                    C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("AudioDeviceInfo 检测失败: " + e11.getMessage(), new Object[0]);
                }
                C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("所有检测方法均未发现 " + bluetoothDevice.getName() + " 连接", new Object[0]);
                return false;
            } catch (Exception e12) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80960o(e12, "检查设备连接状态异常: " + bluetoothDevice.getName(), new Object[0]);
            }
        } catch (SecurityException unused3) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80959n("检查设备连接状态失败：权限不足", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m89803C() {
        C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("手动刷新音频输出检测", new Object[0]);
        m89813m();
    }

    /* JADX INFO: renamed from: D */
    public final void m89804D() {
        try {
            Object systemService = this.f94229a.getSystemService(AudioConfig.DIR_AUDIO);
            systemService.getClass();
            i iVar = new i();
            this.f94247s = iVar;
            ((AudioManager) systemService).registerAudioDeviceCallback(iVar, null);
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("音频设备回调已注册（API 23+）", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "注册音频设备回调失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m89805E() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
            this.f94229a.registerReceiver(this.f94246r, intentFilter);
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("蓝牙广播接收器已注册（含 SCO 监听）", new Object[0]);
        } catch (SecurityException e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80960o(e10, "注册蓝牙广播接收器失败：权限不足", new Object[0]);
        } catch (Exception e11) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e11, "注册蓝牙广播接收器失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m89806F() {
        if (this.f94238j) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80959n("监听器已注册，跳过", new Object[0]);
            return;
        }
        try {
            m89805E();
            m89804D();
            this.f94238j = true;
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("所有监听器已注册", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "注册监听器失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m89807G(AudioDeviceInfo audioDeviceInfo) {
        try {
            if (audioDeviceInfo == null) {
                m89818r().clearCommunicationDevice();
                this.f94242n = null;
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("已清除通信设备", new Object[0]);
                return;
            }
            m89818r().setCommunicationDevice(audioDeviceInfo);
            this.f94242n = audioDeviceInfo;
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("已设置通信设备: " + ((Object) audioDeviceInfo.getProductName()), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "设置通信设备失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m89808H(boolean z10) {
        try {
            m89818r().setSpeakerphoneOn(z10);
            this.f94236h.setValue(Boolean.valueOf(z10));
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("扬声器已".concat(z10 ? "打开" : "关闭"), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "设置扬声器失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m89809I(EnumC18512g enumC18512g) {
        try {
            m89818r().setMode(3);
            this.f94232d.setValue(a.CALL);
            C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("✅ 已切换到通话模式", new Object[0]);
            if (enumC18512g != null) {
                m89811k(enumC18512g);
            } else {
                m89813m();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "切换到通话模式失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m89810K(EnumC18512g enumC18512g) {
        try {
            m89818r().setMode(0);
            this.f94232d.setValue(a.MUSIC);
            C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("✅ 已切换到音乐模式", new Object[0]);
            if (enumC18512g != null) {
                m89811k(enumC18512g);
            } else {
                m89813m();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "切换到音乐模式失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m89811k(EnumC18512g enumC18512g) {
        C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("应用输出模式配置: " + enumC18512g, new Object[0]);
        int i10 = c.f94253b[enumC18512g.ordinal()];
        if (i10 == 1) {
            m89808H(false);
            if (this.f94239k) {
                m89815o();
            }
        } else if (i10 == 2) {
            m89808H(true);
            if (this.f94239k) {
                m89815o();
            }
        } else if (i10 == 3 || i10 == 4) {
            m89808H(false);
            if (m89822v() && !this.f94239k) {
                m89816p();
            }
        } else if (i10 != 5) {
            C16666h.m83504a();
            return;
        } else {
            m89808H(false);
            if (this.f94239k) {
                m89815o();
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            m89807G(m89817q(enumC18512g));
        }
        this.f94234f.setValue(enumC18512g);
    }

    /* JADX INFO: renamed from: l */
    public final void m89812l() {
        if (this.f94243o == null || this.f94244p == null || this.f94245q) {
            return;
        }
        this.f94245q = true;
        C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("✅ BluetoothProfile 已就绪（A2DP + Headset）", new Object[0]);
        C20852i.m97865d(this.f94230b, null, null, new e(null), 3, null);
    }

    /* JADX INFO: renamed from: m */
    public final void m89813m() {
        try {
            EnumC18512g enumC18512gM89814n = m89814n();
            if (this.f94234f.getValue() == enumC18512gM89814n) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("音频输出模式未变化: " + enumC18512gM89814n, new Object[0]);
                return;
            }
            C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("✨ 音频输出模式切换: " + this.f94234f.getValue() + " → " + enumC18512gM89814n, new Object[0]);
            this.f94234f.setValue(enumC18512gM89814n);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "检测音频输出模式失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: n */
    public final EnumC18512g m89814n() {
        if (this.f94239k && this.f94240l.getValue().booleanValue()) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("检测到蓝牙 SCO 已连接，推荐使用蓝牙 SCO 输出", new Object[0]);
            return EnumC18512g.BLUETOOTH_SCO;
        }
        if (m89822v()) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("检测到蓝牙音频设备，推荐使用蓝牙音频输出", new Object[0]);
            return EnumC18512g.BLUETOOTH;
        }
        if (m89823w()) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("检测到有线耳机，推荐使用有线耳机输出", new Object[0]);
            return EnumC18512g.WIRED_HEADSET;
        }
        int i10 = c.f94252a[this.f94232d.getValue().ordinal()];
        if (i10 == 1) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("通话模式，使用听筒输出", new Object[0]);
            return EnumC18512g.EARPIECE;
        }
        if (i10 == 2) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("音乐模式，使用扬声器输出", new Object[0]);
            return EnumC18512g.SPEAKER;
        }
        C16666h.m83504a();
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final void m89815o() {
        try {
            if (!this.f94239k) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("蓝牙 SCO 未启动，跳过停止操作", new Object[0]);
                return;
            }
            m89818r().stopBluetoothSco();
            m89818r().setBluetoothScoOn(false);
            m89818r().setMode(0);
            this.f94239k = false;
            this.f94240l.setValue(Boolean.FALSE);
            C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("✅ 蓝牙 SCO 已停止", new Object[0]);
            m89813m();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "停止蓝牙 SCO 失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m89816p() {
        try {
            if (this.f94239k) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80959n("蓝牙 SCO 已经启动，跳过", new Object[0]);
                return true;
            }
            if (!m89822v()) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80959n("未检测到蓝牙音频设备，无法启动 SCO", new Object[0]);
                return false;
            }
            m89818r().setMode(3);
            m89818r().startBluetoothSco();
            m89818r().setBluetoothScoOn(true);
            this.f94239k = true;
            C15836a.f84054a.m80962q("AudioOutputManager").mo80956h("✅ 蓝牙 SCO 已启动（等待连接...）", new Object[0]);
            C20852i.m97865d(this.f94230b, null, null, new f(null), 3, null);
            return true;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "启动蓝牙 SCO 失败", new Object[0]);
            this.f94239k = false;
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    public final AudioDeviceInfo m89817q(EnumC18512g enumC18512g) {
        try {
            int i10 = c.f94253b[enumC18512g.ordinal()];
            int i11 = 1;
            if (i10 != 1) {
                if (i10 != 2) {
                    i11 = 3;
                    if (i10 == 3 || i10 == 4) {
                        i11 = 7;
                    } else if (i10 != 5) {
                        throw new C20230l();
                    }
                } else {
                    i11 = 2;
                }
            }
            AudioDeviceInfo[] devices = m89818r().getDevices(2);
            devices.getClass();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (audioDeviceInfo.getType() == i11) {
                    return audioDeviceInfo;
                }
            }
            return null;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80960o(e10, "查找首选设备失败: " + enumC18512g, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public final AudioManager m89818r() {
        return (AudioManager) this.f94231c.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC2041k0<EnumC18512g> m89819s() {
        return this.f94235g;
    }

    /* JADX INFO: renamed from: t */
    public final EnumC18512g m89820t() {
        return this.f94234f.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final String m89821u(int i10) {
        if (i10 == 1) {
            return "内置听筒";
        }
        if (i10 == 2) {
            return "内置扬声器";
        }
        if (i10 == 3) {
            return "有线耳机";
        }
        if (i10 == 4) {
            return "有线耳机（仅听筒）";
        }
        if (i10 == 7) {
            return "蓝牙 SCO";
        }
        if (i10 == 8) {
            return "蓝牙 A2DP";
        }
        if (i10 == 22) {
            return "USB 耳机";
        }
        return "未知设备 (type=" + i10 + ")";
    }

    /* JADX INFO: renamed from: v */
    public final boolean m89822v() {
        try {
            Object systemService = this.f94229a.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
            BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
            BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
            if (adapter == null) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("蓝牙适配器为空", new Object[0]);
                return false;
            }
            if (!adapter.isEnabled()) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("蓝牙未启用", new Object[0]);
                return false;
            }
            Set<BluetoothDevice> bondedDevices = adapter.getBondedDevices();
            if (bondedDevices != null && !bondedDevices.isEmpty()) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("检查 " + bondedDevices.size() + " 个已配对的蓝牙设备...", new Object[0]);
                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                    bluetoothDevice.getClass();
                    boolean zM89825y = m89825y(bluetoothDevice);
                    boolean zM89802B = m89802B(bluetoothDevice);
                    C15836a.a aVar = C15836a.f84054a;
                    aVar.m80962q("AudioOutputManager").mo80958m("设备: " + bluetoothDevice.getName() + ", 是音频设备: " + zM89825y + ", 已连接: " + zM89802B, new Object[0]);
                    if (zM89825y && zM89802B) {
                        aVar.m80962q("AudioOutputManager").mo80956h("✅ 找到已连接的蓝牙音频设备: " + bluetoothDevice.getName() + " (" + bluetoothDevice.getAddress() + ")", new Object[0]);
                        return true;
                    }
                }
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("未找到已连接的蓝牙音频设备", new Object[0]);
                return false;
            }
            C15836a.f84054a.m80962q("AudioOutputManager").mo80958m("没有已配对的蓝牙设备", new Object[0]);
            return false;
        } catch (SecurityException unused) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80959n("检查蓝牙设备时权限不足", new Object[0]);
            return false;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "检查蓝牙设备失败", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m89823w() {
        try {
            Object systemService = this.f94229a.getSystemService(AudioConfig.DIR_AUDIO);
            systemService.getClass();
            AudioDeviceInfo[] devices = ((AudioManager) systemService).getDevices(2);
            devices.getClass();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 22) {
                    return true;
                }
            }
            return false;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e10, "检查有线耳机失败", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m89824x() {
        try {
            Object systemService = this.f94229a.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
            BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
            BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
            if (adapter == null) {
                C15836a.f84054a.m80962q("AudioOutputManager").mo80959n("蓝牙适配器为空，无法初始化 BluetoothProfile", new Object[0]);
            } else {
                if (!adapter.isEnabled()) {
                    C15836a.f84054a.m80962q("AudioOutputManager").mo80959n("蓝牙未启用，无法初始化 BluetoothProfile", new Object[0]);
                    return;
                }
                adapter.getProfileProxy(this.f94229a, new g(), 2);
                adapter.getProfileProxy(this.f94229a, new h(), 1);
                C15836a.f84054a.m80962q("AudioOutputManager").mo80953a("BluetoothProfile 初始化已启动...", new Object[0]);
            }
        } catch (SecurityException e10) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80960o(e10, "初始化 BluetoothProfile 失败：权限不足", new Object[0]);
        } catch (Exception e11) {
            C15836a.f84054a.m80962q("AudioOutputManager").mo80955c(e11, "初始化 BluetoothProfile 失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m89825y(BluetoothDevice bluetoothDevice) {
        try {
            BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
            if (bluetoothClass != null) {
                int deviceClass = bluetoothClass.getDeviceClass();
                return deviceClass == 1048 || deviceClass == 1044 || deviceClass == 1056 || deviceClass == 1028 || deviceClass == 1032;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m89826z() {
        return m89822v();
    }

    /* JADX INFO: renamed from: sk.e$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C18510e m89828a(Context context) {
            C18510e c18510e;
            context.getClass();
            C18510e c18510e2 = C18510e.f94228u;
            if (c18510e2 != null) {
                return c18510e2;
            }
            synchronized (this) {
                c18510e = C18510e.f94228u;
                if (c18510e == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    c18510e = new C18510e(applicationContext, null);
                    C18510e.f94228u = c18510e;
                }
            }
            return c18510e;
        }

        public b() {
        }
    }

    public /* synthetic */ C18510e(Context context, C15509j c15509j) {
        this(context);
    }
}
