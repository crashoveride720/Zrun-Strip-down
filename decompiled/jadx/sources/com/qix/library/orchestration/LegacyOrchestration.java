package com.qix.library.orchestration;

import android.content.Context;
import com.qix.library.bean.BindResponse;
import com.qix.library.bean.ResponseState;
import com.qix.library.sdk.BTBluetoothManager;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.sdk.HIDBondUtils;
import com.qix.library.utils.ALog;
import com.qix.library.utils.AppUtil;
import com.umeng.analytics.pro.C11807bt;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p352gj.C14006b;
import p352gj.C14014i;
import p352gj.C14022q;
import p352gj.C14028w;
import p352gj.C14030y;
import p352gj.EnumC14012g;
import p352gj.EnumC14027v;
import p352gj.EnumC14031z;
import p352gj.InterfaceC14004a;
import p352gj.InterfaceC14007b0;
import p352gj.InterfaceC14011f;
import p352gj.InterfaceC14013h;
import p352gj.InterfaceC14015j;
import p352gj.InterfaceC14018m;
import p352gj.InterfaceC14019n;
import p352gj.InterfaceC14024s;
import p352gj.InterfaceC14026u;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public final class LegacyOrchestration implements InterfaceC14011f, InterfaceC14019n, C14006b.f {
    static final long BIND_CHAIN_DELAY_MS = 2000;
    static final long CTKD_TICK_PERIOD_MS = 10000;
    private static final byte SUBTYPE_UNBIND_RESPONSE = 98;
    private static final String TAG = "[LegacyOrchestration]";
    static final int TRANSPORT_LE = 2;
    private static final byte TYPE_BIND_RESPONSE = 97;
    private static final byte TYPE_RESPONSE_STATE = -1;
    private static final byte TYPE_SPORT_MODE = 30;
    private static final byte TYPE_SYNC_STATE = 33;
    private static volatile LegacyOrchestration activeInstance;
    private final Context appContext;
    private final InterfaceC14024s archive;
    private final BindListener bindListener;
    private final LegacyBindOrchestrator bindOrchestrator;
    private final CommandSender commandSender;
    private final LegacyOrchestrationConfig config;
    private final C14014i ctkdHelper;
    private InterfaceC14007b0.a ctkdPeriodicTask;
    private final C14028w facade;
    private final InterfaceC14018m hidBondExecutor;
    private final C14006b monitor;
    private InterfaceC14007b0.a pendingBindChain;
    private final C14022q reconnectManager;
    private final InterfaceC14007b0 scheduler;
    private final InterfaceC14026u sf01Engine;
    private boolean active = true;
    private final CopyOnWriteArrayList<ConnectCall> connectLog = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: com.qix.library.orchestration.LegacyOrchestration$3 */
    public static /* synthetic */ class C116803 {
        static final /* synthetic */ int[] $SwitchMap$com$qix$library$orchestration$InitCommand$Kind;

        static {
            int[] iArr = new int[InitCommand.Kind.values().length];
            $SwitchMap$com$qix$library$orchestration$InitCommand$Kind = iArr;
            try {
                iArr[InitCommand.Kind.SET_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.SET_LANGUAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_HOUR_SYSTEM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_RAISE_HAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_METRIC_SYSTEM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.REQUEST_DATA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.REQUEST_DATA_EX.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_USER_INFO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_SPORT_GOAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_DEVICE_FUNCTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_NOTIFY_SWITCH.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_SPORT_MODE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_DRINK_ENABLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_ALARM_CLOCK.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_SEDENTARY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_DISTURB.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_HR_DETECT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_HR_ALERT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_BP_DETECT.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_QR_CODE_INFO.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_TEMP_DETECT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_DORMANT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.SET_SYNCH_REAL_DATA.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.REQUEST_SPORT_DATA.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_ALARM_RING_NUMBER.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.AI_DIAL_STYLE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.NOTIFY_EXPAND.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.NOTIFY_SWITCH_STATE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_SUPPORT_QR_CODE.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_SPORT_MODE_SUPPORT_STEPS.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_BLOOD_OXYGEN.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_CUSTOM_THEME.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_PUSH_DIAL_CONFIG.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_THEME_DATA.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_MULTI_MASSIVE_DIAL_INFO.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.GET_PICTURE_SIZE.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.REQ_BADGE_INFO.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$com$qix$library$orchestration$InitCommand$Kind[InitCommand.Kind.REQ_BADGE_CONFIG.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
        }
    }

    public final class BtCommandSender implements CommandSender {
        private BtCommandSender() {
        }

        @Override // com.qix.library.orchestration.CommandSender
        public void disconnect() {
            BTBluetoothManager.getInstance().disconnect();
        }

        @Override // com.qix.library.orchestration.CommandSender
        public void execute(InitCommand initCommand) {
            LegacyOrchestration.this.executeInit(initCommand);
        }

        @Override // com.qix.library.orchestration.CommandSender
        public void send(byte[] bArr) {
            if (bArr == null || bArr.length < 1) {
                ALog.m63854w(LegacyOrchestration.TAG, "send: 非法帧，忽略");
            } else {
                BTCommandManager.getInstance().sendCommandData(bArr[0], Arrays.copyOfRange(bArr, 1, bArr.length), true, false);
            }
        }
    }

    public final class BtLinkState implements InterfaceC14004a {
        private BtLinkState() {
        }

        @Override // p352gj.InterfaceC14004a
        public /* bridge */ /* synthetic */ String currentConnectedMac() {
            return super.currentConnectedMac();
        }

        @Override // p352gj.InterfaceC14004a
        public boolean isConnected() {
            return BTBluetoothManager.getInstance().getConnectionState() == 2;
        }
    }

    public static final class ConnectCall {
        final String mac;
        final long windowMs;

        public ConnectCall(String str, long j10) {
            this.mac = str;
            this.windowMs = j10;
        }
    }

    public final class CtkdCallbacksAdapter implements InterfaceC14015j {
        private CtkdCallbacksAdapter() {
        }

        @Override // p352gj.InterfaceC14015j
        public void onDeviceUnavailable() {
            LegacyOrchestration.this.commandSender.disconnect();
        }
    }

    public final class HidBondExecutorAdapter implements InterfaceC14018m {
        private HidBondExecutorAdapter() {
        }

        @Override // p352gj.InterfaceC14018m
        public boolean createBond(int i10) {
            return HIDBondUtils.createBond(LegacyOrchestration.this.appContext, BTBluetoothManager.getInstance().getDevice(), i10);
        }

        @Override // p352gj.InterfaceC14018m
        public int pairConnectedState() {
            String strMo73943c = LegacyOrchestration.this.config.getStore().mo73943c();
            return HIDBondUtils.pairConnectedState(LegacyOrchestration.this.appContext, strMo73943c == null ? null : strMo73943c.trim());
        }
    }

    public final class HookBridge implements OrchestratorHooks {
        private HookBridge() {
        }

        @Override // com.qix.library.orchestration.OrchestratorHooks
        public int fixFirmwareVersion(BindResponse bindResponse) {
            return LegacyOrchestration.this.config.getHooks().fixFirmwareVersion(bindResponse);
        }

        @Override // com.qix.library.orchestration.OrchestratorHooks
        public void onAiCapability(BindResponse bindResponse) {
            LegacyOrchestration.this.config.getHooks().onAiCapability(bindResponse);
        }

        @Override // com.qix.library.orchestration.OrchestratorHooks
        public void onAlipayRequested() {
            LegacyOrchestration.this.config.getHooks().onAlipayRequested();
        }

        @Override // com.qix.library.orchestration.OrchestratorHooks
        public void onCtkdRequired() {
            LegacyOrchestration.this.ctkdHelper.m73953a();
        }

        @Override // com.qix.library.orchestration.OrchestratorHooks
        public void onJlEvent() {
            LegacyOrchestration.this.config.getHooks().onJlEvent();
        }

        @Override // com.qix.library.orchestration.OrchestratorHooks
        public void onPayAuthorize() {
            LegacyOrchestration.this.config.getHooks().onPayAuthorize();
        }

        @Override // com.qix.library.orchestration.OrchestratorHooks
        public void onWeatherRequested() {
            LegacyOrchestration.this.config.getHooks().onWeatherRequested();
        }
    }

    public final class ReconnectConnector implements InterfaceC14013h {
        private ReconnectConnector() {
        }

        @Override // p352gj.InterfaceC14013h
        public void connect(String str, long j10) {
            if (LegacyOrchestration.this.appContext != null && !AppUtil.checkHasConnectPermission(LegacyOrchestration.this.appContext)) {
                ALog.m63854w(LegacyOrchestration.TAG, "connect: 无 BLUETOOTH_CONNECT 权限，跳过重连");
                return;
            }
            if (LegacyOrchestration.this.isLegacyOrchestrationTarget(str)) {
                LegacyOrchestration.this.connectLog.add(new ConnectCall(str == null ? "" : str.trim().toLowerCase(Locale.US), j10));
                LegacyOrchestration.this.facade.m73995e(str, EnumC14031z.AUTO);
            } else {
                ALog.m63850d(LegacyOrchestration.TAG, "connect: 非旧协议编排目标（SF01 档案/已绑定非匹配），跳过 mac=" + str);
            }
        }
    }

    public LegacyOrchestration(C14028w c14028w, InterfaceC14026u interfaceC14026u, InterfaceC14024s interfaceC14024s, LegacyOrchestrationConfig legacyOrchestrationConfig) {
        this.facade = c14028w;
        this.sf01Engine = interfaceC14026u;
        this.archive = interfaceC14024s;
        this.config = legacyOrchestrationConfig;
        Context applicationContext = legacyOrchestrationConfig.getContext() == null ? null : legacyOrchestrationConfig.getContext().getApplicationContext();
        this.appContext = applicationContext;
        this.bindListener = legacyOrchestrationConfig.getBindListener();
        CommandSender commandSender = legacyOrchestrationConfig.getCommandSender() != null ? legacyOrchestrationConfig.getCommandSender() : new BtCommandSender();
        this.commandSender = commandSender;
        InterfaceC14018m hidBondExecutor = legacyOrchestrationConfig.getHidBondExecutor() != null ? legacyOrchestrationConfig.getHidBondExecutor() : new HidBondExecutorAdapter();
        this.hidBondExecutor = hidBondExecutor;
        InterfaceC14007b0 scheduler = legacyOrchestrationConfig.getScheduler() != null ? legacyOrchestrationConfig.getScheduler() : new C14022q.d();
        this.scheduler = scheduler;
        BindRequestEnv bindRequestEnv = legacyOrchestrationConfig.getBindRequestEnv() != null ? legacyOrchestrationConfig.getBindRequestEnv() : applicationContext != null ? BindRequestEnv.android(applicationContext) : BindRequestEnv.systemDefault();
        InterfaceC14004a linkState = legacyOrchestrationConfig.getLinkState() != null ? legacyOrchestrationConfig.getLinkState() : new BtLinkState();
        this.ctkdHelper = new C14014i(hidBondExecutor, legacyOrchestrationConfig.getBondReader(), new CtkdCallbacksAdapter());
        C14022q c14022q = new C14022q(legacyOrchestrationConfig.getStore(), scheduler, new ReconnectConnector(), legacyOrchestrationConfig.getReconnectConfig() != null ? legacyOrchestrationConfig.getReconnectConfig() : new C14030y());
        this.reconnectManager = c14022q;
        LegacyBindOrchestrator legacyBindOrchestrator = new LegacyBindOrchestrator(commandSender, scheduler, legacyOrchestrationConfig.getBindListener(), new HookBridge(), bindRequestEnv);
        this.bindOrchestrator = legacyBindOrchestrator;
        legacyBindOrchestrator.setSynchRealDataMask(legacyOrchestrationConfig.getSynchRealDataMask());
        if (legacyOrchestrationConfig.getQueueCustomizer() != null) {
            legacyBindOrchestrator.setQueueCustomizer(legacyOrchestrationConfig.getQueueCustomizer());
        }
        C14006b c14006b = new C14006b(this, legacyOrchestrationConfig.getBondReader(), linkState, scheduler, legacyOrchestrationConfig.getStore());
        this.monitor = c14006b;
        if (applicationContext != null) {
            c14006b.m73932j(applicationContext);
        } else {
            ALog.m63854w(TAG, "assemble: context 为空（测试缝），跳过广播注册");
        }
        c14022q.m73980w();
        runCtkdTick();
        this.ctkdPeriodicTask = scheduler.mo73938b(new Runnable() { // from class: com.qix.library.orchestration.LegacyOrchestration.1
            @Override // java.lang.Runnable
            public void run() {
                LegacyOrchestration.this.runCtkdTick();
            }
        }, CTKD_TICK_PERIOD_MS);
        ALog.m63852i(TAG, "assemble: 编排域装配完成（T2 重连/T3 广播/T4 绑定/T5 CTKD）");
    }

    public static synchronized LegacyOrchestration activeForTest() {
        return activeInstance;
    }

    public static synchronized boolean disable(C14028w c14028w) {
        if (activeInstance == null) {
            ALog.m63854w(TAG, "disable: 编排域未激活，幂等返回 false");
            return false;
        }
        LegacyOrchestration legacyOrchestration = activeInstance;
        c14028w.m74005q(legacyOrchestration);
        c14028w.m74006r(legacyOrchestration);
        activeInstance = null;
        legacyOrchestration.shutdown();
        ALog.m63852i(TAG, "disable: 编排域已退役（广播/兜底/CTKD/绑定编排全撤）");
        return true;
    }

    public static synchronized boolean enable(C14028w c14028w, LegacyOrchestrationConfig legacyOrchestrationConfig) {
        if (activeInstance != null) {
            ALog.m63854w(TAG, "enable: 编排域已激活，拒绝重复 enable（幂等）");
            return false;
        }
        if (legacyOrchestrationConfig == null) {
            ALog.m63854w(TAG, "enable: null config, ignored");
            return false;
        }
        if (c14028w != null && c14028w.m73996f(EnumC14027v.LEGACY) != null) {
            validateConfig(legacyOrchestrationConfig);
            LegacyOrchestration legacyOrchestration = new LegacyOrchestration(c14028w, c14028w.m73996f(EnumC14027v.SF01), c14028w.m73994d(), legacyOrchestrationConfig);
            activeInstance = legacyOrchestration;
            c14028w.m74000l(legacyOrchestration);
            c14028w.m74002n(legacyOrchestration);
            ALog.m63852i(TAG, "enable: 编排域已激活（T2 重连/T3 广播/T4 绑定/T5 CTKD）");
            return true;
        }
        ALog.m63854w(TAG, "enable: facade 未 init 或未注册旧栈引擎, ignored");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeInit(InitCommand initCommand) {
        switch (C116803.$SwitchMap$com$qix$library$orchestration$InitCommand$Kind[initCommand.getKind().ordinal()]) {
            case 1:
                BTCommandManager.getInstance().command_a2d_setTime();
                break;
            case 2:
                BTCommandManager.getInstance().command_a2d_setLanguage(resolveLanguageCode(Locale.getDefault()));
                break;
            case 3:
                BTCommandManager.getInstance().command_a2d_getHourSystem();
                break;
            case 4:
                BTCommandManager.getInstance().command_a2d_getRaiseHand();
                break;
            case 5:
                BTCommandManager.getInstance().command_a2d_getMetricSystem();
                break;
            case 6:
                BTCommandManager.getInstance().command_a2d_requestData(initCommand.getArg());
                break;
            case 7:
                BTCommandManager.getInstance().command_a2d_requestData(191, initCommand.getArg());
                break;
            case 8:
                BTCommandManager.getInstance().command_a2d_getUserInfo();
                break;
            case 9:
                BTCommandManager.getInstance().command_a2d_getSportGoal();
                break;
            case 10:
                BTCommandManager.getInstance().command_a2d_getDeviceFunction();
                break;
            case 11:
                BTCommandManager.getInstance().command_a2d_getNotifySwitch();
                break;
            case 12:
                BTCommandManager.getInstance().command_a2d_getSportMode();
                break;
            case 13:
                BTCommandManager.getInstance().command_a2d_getDrinkEnable();
                break;
            case 14:
                BTCommandManager.getInstance().command_a2d_getAlarmClock();
                break;
            case 15:
                BTCommandManager.getInstance().command_a2d_getSedentary();
                break;
            case 16:
                BTCommandManager.getInstance().command_a2d_getDisturb();
                break;
            case 17:
                BTCommandManager.getInstance().command_a2d_getHRDetect();
                break;
            case 18:
                BTCommandManager.getInstance().command_a2d_getHRAlert();
                break;
            case 19:
                BTCommandManager.getInstance().command_a2d_getBloodPressureDetect();
                break;
            case 20:
                BTCommandManager.getInstance().command_a2d_getQRCodeInfo();
                break;
            case 21:
                BTCommandManager.getInstance().command_a2d_getTempDetect();
                break;
            case 22:
                BTCommandManager.getInstance().command_a2d_getDormant();
                break;
            case 23:
                BTCommandManager.getInstance().command_a2d_setSynchRealData(initCommand.getArg());
                break;
            case 24:
                BTCommandManager.getInstance().command_a2d_requestSportData(initCommand.getArg());
                break;
            case 25:
                BTCommandManager.getInstance().command_a2d_getAlarmRingNumber();
                break;
            case 26:
                BTCommandManager.getInstance().command_a2d_send_AiDial_Style((byte) (this.config.getAiDialStyleSupplier() != null ? this.config.getAiDialStyleSupplier().getAsInt() : 0));
                break;
            case 27:
                BTCommandManager.getInstance().command_a2d_notify_expand();
                break;
            case 28:
                BTCommandManager.getInstance().command_a2d_notify_switch_state();
                break;
            case 29:
                BTCommandManager.getInstance().command_a2d_getSupportQrCode();
                break;
            case 30:
                BTCommandManager.getInstance().command_a2d_getSportModeSupportSteps();
                break;
            case 31:
                BTCommandManager.getInstance().command_a2d_getBloodOxygenDetect();
                break;
            case 32:
                BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                break;
            case 33:
                BTCommandManager.getInstance().command_a2d_getPushDialInfo();
                break;
            case 34:
                BTCommandManager.getInstance().command_a2d_getThemeData();
                break;
            case 35:
                BTCommandManager.getInstance().command_a2d_getMassiveDialInfo();
                break;
            case 36:
                BTCommandManager.getInstance().command_a2d_getPictureSize();
                break;
            case 37:
                BTCommandManager.getInstance().command_a2d_req_badge_info();
                break;
            case 38:
                BTCommandManager.getInstance().command_a2d_req_badge_config();
                break;
            default:
                ALog.m63854w(TAG, "execute: 未知命令 " + initCommand.getKind());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLegacyOrchestrationTarget(String str) {
        if (str == null) {
            return false;
        }
        InterfaceC14024s interfaceC14024s = this.archive;
        if ((interfaceC14024s == null ? null : interfaceC14024s.mo73985a(str)) == EnumC14027v.SF01) {
            return false;
        }
        if (this.config.getStore().mo73941a()) {
            return normalizedBoundMac().equals(str.trim().toLowerCase(Locale.US));
        }
        return true;
    }

    private String normalizedBoundMac() {
        String strMo73943c = this.config.getStore().mo73943c();
        return strMo73943c == null ? "" : strMo73943c.trim().toLowerCase(Locale.US);
    }

    public static synchronized void resetForTest() {
        activeInstance = null;
    }

    public static int resolveLanguageCode(Locale locale) {
        String language = locale == null ? "" : locale.getLanguage();
        String country = locale != null ? locale.getCountry() : "";
        if (language.equals("zh")) {
            return country.equals("CN") ? 0 : 2;
        }
        if (language.equals("ja")) {
            return 3;
        }
        if (language.equals("ko")) {
            return 4;
        }
        if (language.equals("th")) {
            return 5;
        }
        if (language.equals("fr")) {
            return 6;
        }
        if (language.equals("de")) {
            return 7;
        }
        if (language.equals("ru")) {
            return 8;
        }
        if (language.equals("ar")) {
            return 9;
        }
        if (language.equals("it")) {
            return 10;
        }
        if (language.equals(C11807bt.f67022aF)) {
            return 11;
        }
        if (language.equals("el")) {
            return 12;
        }
        if (language.equals("pt")) {
            return 13;
        }
        if (language.equals("tr")) {
            return 14;
        }
        if (language.equals("nl")) {
            return 15;
        }
        if (language.equals("fa")) {
            return 16;
        }
        if (language.equals("iw")) {
            return 17;
        }
        if (language.equals("es")) {
            return 18;
        }
        if (language.equals("hi")) {
            return 19;
        }
        if (language.equals("vi")) {
            return 20;
        }
        if (language.equals("ms")) {
            return 21;
        }
        if (language.equals("cs")) {
            return 22;
        }
        if (language.equals("sk")) {
            return 23;
        }
        if (language.equals("in")) {
            return 24;
        }
        if (language.equals("my")) {
            return 25;
        }
        if (language.equals("bg")) {
            return 26;
        }
        return language.equals("uk") ? 27 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runBindChain() {
        if (!this.config.getBondReader().mo73940b()) {
            this.bindOrchestrator.requestBind();
            return;
        }
        if (!this.config.getBondReader().mo73939a()) {
            ALog.m63854w(TAG, "bindChain: BluetoothDevice is null");
            this.commandSender.disconnect();
            return;
        }
        int iPairConnectedState = this.hidBondExecutor.pairConnectedState();
        ALog.m63852i(TAG, "bindChain: pairConnectedState = " + iPairConnectedState);
        if (iPairConnectedState == 2) {
            this.bindOrchestrator.requestBind();
        } else {
            this.hidBondExecutor.createBond(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runCtkdTick() {
        if (this.active && this.config.getBondReader().mo73939a()) {
            this.ctkdHelper.m73953a();
        }
    }

    private void scheduleBindChain() {
        if (this.pendingBindChain != null) {
            ALog.m63850d(TAG, "绑定链挂起中，幂等忽略");
        } else {
            this.pendingBindChain = this.scheduler.mo73937a(new Runnable() { // from class: com.qix.library.orchestration.LegacyOrchestration.2
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (LegacyOrchestration.this) {
                        LegacyOrchestration.this.pendingBindChain = null;
                        LegacyOrchestration.this.runBindChain();
                    }
                }
            }, BIND_CHAIN_DELAY_MS);
        }
    }

    private static void validateConfig(LegacyOrchestrationConfig legacyOrchestrationConfig) {
        if (legacyOrchestrationConfig.getStore() == null || legacyOrchestrationConfig.getBondReader() == null || legacyOrchestrationConfig.getHooks() == null || legacyOrchestrationConfig.getBindListener() == null) {
            C16412h0.m82600a("store/bondReader/hooks/bindListener 均不得为 null（必填，无 SDK 默认）");
        } else if (legacyOrchestrationConfig.getContext() == null) {
            if (legacyOrchestrationConfig.getCommandSender() == null || legacyOrchestrationConfig.getHidBondExecutor() == null) {
                C16412h0.m82600a("context 为空（测试缝）时 commandSender/hidBondExecutor 必须注入（默认适配器构建需要 Context）");
            }
        }
    }

    public synchronized LegacyBindOrchestrator bindOrchestrator() {
        return this.bindOrchestrator;
    }

    public CopyOnWriteArrayList<ConnectCall> connectorCalls() {
        return this.connectLog;
    }

    public synchronized C14014i ctkdHelper() {
        return this.ctkdHelper;
    }

    public synchronized C14006b monitor() {
        return this.monitor;
    }

    @Override // p352gj.C14006b.f
    public synchronized void onAclConnected() {
        if (this.active) {
            this.reconnectManager.m73978u();
        }
    }

    @Override // p352gj.C14006b.f
    public synchronized void onAclDisconnected() {
        if (this.active) {
            this.commandSender.disconnect();
        }
    }

    @Override // p352gj.C14006b.f
    public synchronized void onBluetoothOn() {
        if (this.active) {
            this.reconnectManager.m73977t();
        }
    }

    @Override // p352gj.C14006b.f
    public synchronized void onBondBonded() {
        try {
            if (this.active) {
                String strNormalizedBoundMac = normalizedBoundMac();
                if (strNormalizedBoundMac.isEmpty()) {
                    return;
                }
                InterfaceC14024s interfaceC14024s = this.archive;
                if ((interfaceC14024s == null ? null : interfaceC14024s.mo73985a(strNormalizedBoundMac)) == EnumC14027v.SF01) {
                    this.sf01Engine.disconnect(strNormalizedBoundMac);
                }
                if (this.config.getBondReader().mo73940b()) {
                    this.bindOrchestrator.requestBind();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p352gj.C14006b.f
    public synchronized void onBondRemoved() {
        if (this.active) {
            this.commandSender.disconnect();
        }
    }

    @Override // p352gj.InterfaceC14011f
    public synchronized void onConnectionStateChanged(String str, EnumC14012g enumC14012g) {
        try {
            if (this.active && str != null && enumC14012g != null && isLegacyOrchestrationTarget(str)) {
                if (enumC14012g == EnumC14012g.CONNECTED) {
                    this.reconnectManager.m73982y();
                    scheduleBindChain();
                } else if (enumC14012g == EnumC14012g.DISCONNECTED) {
                    this.bindOrchestrator.onDisconnected();
                    this.reconnectManager.m73978u();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p352gj.InterfaceC14019n
    public synchronized void onReceiveData(byte b10, Object obj) {
        if (this.active) {
            if (b10 != 97) {
                if (b10 == 30 || b10 == 33) {
                    this.bindOrchestrator.onQueueData(b10, obj);
                } else {
                    this.bindOrchestrator.onResponseState(b10, obj);
                }
                if (b10 == -1 && (obj instanceof ResponseState) && ((ResponseState) obj).getType() == 98) {
                    this.bindOrchestrator.onDisconnected();
                    this.bindListener.onUnbindRequested();
                }
                return;
            }
            this.ctkdHelper.m73954b();
            if (obj instanceof BindResponse) {
                BindResponse bindResponse = (BindResponse) obj;
                if (bindResponse.getState() == 0 && !this.config.getBondReader().mo73939a()) {
                    ALog.m63854w(TAG, "0x61 state==0 但 BluetoothDevice is null，断连不建队（A deviceConfirmBind L117-118）");
                    this.bindOrchestrator.onDisconnected();
                    this.commandSender.disconnect();
                } else {
                    this.bindOrchestrator.onBindResponse(bindResponse);
                    if (bindResponse.getState() == 0) {
                        this.reconnectManager.m73980w();
                    }
                }
            }
        }
    }

    public synchronized C14022q reconnectManager() {
        return this.reconnectManager;
    }

    public void shutdown() {
        synchronized (this) {
            try {
                if (this.active) {
                    this.active = false;
                    InterfaceC14007b0.a aVar = this.pendingBindChain;
                    this.pendingBindChain = null;
                    InterfaceC14007b0.a aVar2 = this.ctkdPeriodicTask;
                    this.ctkdPeriodicTask = null;
                    if (aVar != null) {
                        aVar.cancel();
                    }
                    if (aVar2 != null) {
                        aVar2.cancel();
                    }
                    this.reconnectManager.m73982y();
                    this.bindOrchestrator.onDisconnected();
                    this.monitor.m73934l();
                    ALog.m63852i(TAG, "shutdown: 编排域已退役（绑定链/CTKD 周期/兜底重连/绑定超时/广播全撤，零链路副作用）");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
