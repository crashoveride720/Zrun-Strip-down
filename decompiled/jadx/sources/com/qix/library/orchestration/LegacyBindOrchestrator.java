package com.qix.library.orchestration;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.qix.library.bean.BindResponse;
import com.qix.library.bean.ResponseState;
import com.qix.library.bean.SportModeReturn;
import com.qix.library.command.CommandCode;
import com.qix.library.utils.ALog;
import com.qix.library.utils.TypeConversion;
import java.util.ArrayDeque;
import java.util.Deque;
import p352gj.InterfaceC14007b0;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyBindOrchestrator {
    static final long BIND_TIMEOUT_MS = 30000;
    static final long FALLBACK_MS = 5000;
    static final int REQUEST_DATA_MASK = 191;
    private static final String TAG = "[LegacyBindOrchestrator]";
    private final BindRequestEnv env;
    private InterfaceC14007b0.a fallbackTask;
    private final OrchestratorHooks hooks;
    private BindResponse lastResponse;
    private final BindListener listener;
    private final Deque<Slot> queue;
    private volatile BindQueueCustomizer queueCustomizer;
    private final InterfaceC14007b0 scheduler;
    private int sendLength;
    private final CommandSender sender;
    private State state;
    private volatile int synchRealDataMask;
    private InterfaceC14007b0.a timeoutTask;

    public enum Hook {
        WEATHER,
        JL_EVENT,
        PAY_AUTHORIZE
    }

    public static final class Slot {
        final InitCommand command;
        final Hook hook;

        private Slot(InitCommand initCommand, Hook hook) {
            this.command = initCommand;
            this.hook = hook;
        }

        public static Slot command(InitCommand initCommand) {
            return new Slot(initCommand, null);
        }

        public static Slot hook(Hook hook) {
            return new Slot(null, hook);
        }
    }

    public enum State {
        IDLE,
        BINDING,
        SYNCING
    }

    public LegacyBindOrchestrator(CommandSender commandSender, InterfaceC14007b0 interfaceC14007b0, BindListener bindListener, OrchestratorHooks orchestratorHooks, BindRequestEnv bindRequestEnv) {
        this.queue = new ArrayDeque();
        this.state = State.IDLE;
        this.synchRealDataMask = 127;
        if (commandSender == null || interfaceC14007b0 == null || bindListener == null || orchestratorHooks == null || bindRequestEnv == null) {
            C16412h0.m82600a("sender/scheduler/listener/hooks/env 均不得为 null");
            throw null;
        }
        this.sender = commandSender;
        this.scheduler = interfaceC14007b0;
        this.listener = bindListener;
        this.hooks = orchestratorHooks;
        this.env = bindRequestEnv;
    }

    private void armFallback() {
        cancelFallback();
        this.fallbackTask = this.scheduler.mo73937a(new Runnable() { // from class: com.qix.library.orchestration.LegacyBindOrchestrator.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (LegacyBindOrchestrator.this) {
                    ALog.m63851e(LegacyBindOrchestrator.TAG, "run: 无返回同步下一条");
                    LegacyBindOrchestrator.this.fallbackTask = null;
                    LegacyBindOrchestrator.this.nextCommand();
                }
            }
        }, FALLBACK_MS);
    }

    public static byte[] buildBindRequestFrame(BindRequestEnv bindRequestEnv) {
        byte[] bArr = new byte[13];
        bArr[0] = (byte) (((bindRequestEnv.languageCode() << 1) | (bindRequestEnv.hourSystem() << 2)) & 255);
        byte[] bArrLongToBytes = TypeConversion.longToBytes(bindRequestEnv.deviceId());
        System.arraycopy(bArrLongToBytes, 0, bArr, 1, bArrLongToBytes.length);
        System.arraycopy(bArrLongToBytes, 0, bArr, 7, bArrLongToBytes.length);
        byte[] bArr2 = new byte[14];
        bArr2[0] = CommandCode.COMMAND_REQ_BIND;
        System.arraycopy(bArr, 0, bArr2, 1, 13);
        return bArr2;
    }

    private void buildQueue(BindResponse bindResponse) {
        this.queue.clear();
        BindQueueCustomizer bindQueueCustomizer = this.queueCustomizer;
        if (bindQueueCustomizer != null) {
            if (bindQueueCustomizer.buildQueue(bindResponse, new QueueSink() { // from class: com.qix.library.orchestration.LegacyBindOrchestrator.2
                @Override // com.qix.library.orchestration.QueueSink
                public void offer(InitCommand initCommand) {
                    LegacyBindOrchestrator.this.queue.offer(Slot.command(initCommand));
                }
            })) {
                return;
            } else {
                this.queue.clear();
            }
        }
        int functionConfig = bindResponse.getFunctionConfig();
        int functionConfig1 = bindResponse.getFunctionConfig1();
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.SET_TIME)));
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.SET_LANGUAGE)));
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_HOUR_SYSTEM)));
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_RAISE_HAND)));
        if ((functionConfig & 512) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_METRIC_SYSTEM)));
        }
        if ((536870912 & functionConfig) != 0) {
            this.hooks.onAlipayRequested();
        }
        boolean zPactVersionAtLeast28 = pactVersionAtLeast28(bindResponse.getPactVersion());
        Deque<Slot> deque = this.queue;
        if (zPactVersionAtLeast28) {
            deque.offer(Slot.command(InitCommand.m63783of(InitCommand.Kind.REQUEST_DATA_EX, ((functionConfig1 >> 11) & 1) | (((functionConfig1 >> 12) & 1) << 1) | (((functionConfig1 >> 13) & 1) << 2))));
        } else {
            deque.offer(Slot.command(InitCommand.m63783of(InitCommand.Kind.REQUEST_DATA, REQUEST_DATA_MASK)));
        }
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_USER_INFO)));
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_SPORT_GOAL)));
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_DEVICE_FUNCTION)));
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_NOTIFY_SWITCH)));
        if ((functionConfig & BmLocated.ALIGN_RIGHT) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_SPORT_MODE)));
        }
        if ((functionConfig & 128) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_DRINK_ENABLE)));
        }
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_ALARM_CLOCK)));
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_SEDENTARY)));
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_DISTURB)));
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_HR_DETECT)));
        if ((functionConfig & BmLocated.ALIGN_LEFT) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_HR_ALERT)));
        }
        if ((268435456 & functionConfig) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_BP_DETECT)));
        }
        if ((134217728 & functionConfig) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_QR_CODE_INFO)));
        }
        if ((524288 & functionConfig) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_TEMP_DETECT)));
        }
        if ((131072 & functionConfig) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_DORMANT)));
        }
        this.queue.offer(Slot.command(InitCommand.m63783of(InitCommand.Kind.SET_SYNCH_REAL_DATA, this.synchRealDataMask)));
        this.queue.offer(Slot.command(InitCommand.m63783of(InitCommand.Kind.REQUEST_SPORT_DATA, 15)));
        if ((functionConfig & 32) != 0) {
            this.queue.offer(Slot.hook(Hook.WEATHER));
        }
        if ((functionConfig1 & 2) != 0 || (functionConfig1 & 4) != 0 || (functionConfig1 & 8) != 0 || (functionConfig1 & 16) != 0 || (functionConfig1 & 32) != 0 || (functionConfig1 & 256) != 0 || (functionConfig1 & 512) != 0 || (functionConfig1 & 1024) != 0) {
            this.queue.offer(Slot.hook(Hook.JL_EVENT));
        }
        if ((functionConfig1 & 64) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_ALARM_RING_NUMBER)));
        }
        if ((functionConfig1 & 1024) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.AI_DIAL_STYLE)));
        }
        if ((functionConfig1 & BmLocated.ALIGN_LEFT) != 0) {
            this.queue.offer(Slot.hook(Hook.PAY_AUTHORIZE));
        }
        if ((8388608 & functionConfig1) != 0) {
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.NOTIFY_EXPAND)));
            this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.NOTIFY_SWITCH_STATE)));
        }
        this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_SUPPORT_QR_CODE)));
    }

    private void cancelFallback() {
        InterfaceC14007b0.a aVar = this.fallbackTask;
        if (aVar != null) {
            aVar.cancel();
            this.fallbackTask = null;
        }
    }

    private void cancelTimeout() {
        InterfaceC14007b0.a aVar = this.timeoutTask;
        if (aVar != null) {
            aVar.cancel();
            this.timeoutTask = null;
        }
    }

    private void fireHook(Hook hook) {
        int iOrdinal = hook.ordinal();
        if (iOrdinal == 0) {
            this.hooks.onWeatherRequested();
        } else if (iOrdinal == 1) {
            this.hooks.onJlEvent();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.hooks.onPayAuthorize();
        }
    }

    private static boolean isTableA(byte b10) {
        return b10 == 2 || b10 == 22 || b10 == 43 || b10 == 45 || b10 == 52 || b10 == 53;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0025 A[FALL_THROUGH, RETURN] */
    private static boolean isTableB(byte b10) {
        if (b10 != 0 && b10 != 1 && b10 != 3 && b10 != 4 && b10 != 5 && b10 != 8 && b10 != 52 && b10 != 64) {
            switch (b10) {
                default:
                    switch (b10) {
                        default:
                            switch (b10) {
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                    break;
                                default:
                                    return false;
                            }
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                            return true;
                    }
                case 10:
                case 11:
                case 12:
                    return true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nextCommand() {
        Slot slotPoll = this.queue.poll();
        if (slotPoll != null) {
            InitCommand initCommand = slotPoll.command;
            if (initCommand != null) {
                this.sender.execute(initCommand);
            } else {
                fireHook(slotPoll.hook);
            }
        }
        this.listener.onBindProgress(this.sendLength - this.queue.size(), this.sendLength);
        if (this.queue.isEmpty() && this.state == State.SYNCING) {
            this.state = State.IDLE;
            this.listener.onBindSuccess(this.lastResponse);
            ALog.m63850d(TAG, "nextCommand: 队列排空，初始化完成");
        }
    }

    private static boolean pactVersionAtLeast28(String str) {
        int i10;
        if (str == null || str.isEmpty()) {
            i10 = 0;
        } else {
            try {
                i10 = Integer.parseInt(str.replaceAll("\\.", ""));
            } catch (NumberFormatException unused) {
                ALog.m63851e(TAG, "Abnormal parameter.");
                i10 = 0;
            }
        }
        return i10 >= 28;
    }

    public synchronized void onBindResponse(BindResponse bindResponse) {
        if (bindResponse == null) {
            return;
        }
        try {
            if (bindResponse.getState() == 0) {
                cancelTimeout();
                ALog.m63850d(TAG, "onBindResponse: state=0 serial=" + bindResponse.getSerialNumber() + " -> " + this.hooks.fixFirmwareVersion(bindResponse) + ", response=" + bindResponse);
                this.hooks.onAiCapability(bindResponse);
                if ((bindResponse.getFunctionConfig() & Integer.MIN_VALUE) != 0) {
                    this.hooks.onCtkdRequired();
                }
                this.listener.onBindConfirmed(bindResponse);
                buildQueue(bindResponse);
                this.lastResponse = bindResponse;
                this.sendLength = this.queue.size();
                this.state = State.SYNCING;
                nextCommand();
            } else if (bindResponse.getState() == 1) {
                cancelTimeout();
                cancelFallback();
                this.queue.clear();
                this.state = State.IDLE;
                this.listener.onUnbindRequested();
                ALog.m63850d(TAG, "onBindResponse: state=1 设备请求解绑，清场外置");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void onDisconnected() {
        cancelTimeout();
        cancelFallback();
        this.queue.clear();
        this.state = State.IDLE;
        ALog.m63850d(TAG, "onDisconnected: 队列复位，状态回 IDLE");
    }

    public synchronized void onQueueData(byte b10, Object obj) {
        try {
            if (this.queue.isEmpty()) {
                return;
            }
            if (b10 == 30) {
                if ((obj instanceof SportModeReturn) && ((SportModeReturn) obj).isMoreSports()) {
                    this.queue.offer(Slot.command(InitCommand.m63782of(InitCommand.Kind.GET_SPORT_MODE_SUPPORT_STEPS)));
                }
                nextCommand();
            } else if (b10 == 33 && (obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
                nextCommand();
            }
            armFallback();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void onResponseState(byte b10, Object obj) {
        try {
            if (this.queue.isEmpty()) {
                return;
            }
            if (b10 == -1) {
                if ((obj instanceof ResponseState) && isTableA(((ResponseState) obj).getType())) {
                    nextCommand();
                }
            } else if (isTableB(b10)) {
                nextCommand();
            }
            armFallback();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void requestBind() {
        this.sender.send(buildBindRequestFrame(this.env));
        cancelTimeout();
        this.timeoutTask = this.scheduler.mo73937a(new Runnable() { // from class: com.qix.library.orchestration.LegacyBindOrchestrator.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (LegacyBindOrchestrator.this) {
                    ALog.m63854w(LegacyBindOrchestrator.TAG, "绑定响应超时（30s 无 0x61）");
                    LegacyBindOrchestrator.this.state = State.IDLE;
                    LegacyBindOrchestrator.this.queue.clear();
                    LegacyBindOrchestrator.this.listener.onBindTimeout();
                    LegacyBindOrchestrator.this.sender.disconnect();
                }
            }
        }, BIND_TIMEOUT_MS);
        this.state = State.BINDING;
        ALog.m63850d(TAG, "requestBind: 0x60 已发出，30s 超时挂起");
    }

    public void setQueueCustomizer(BindQueueCustomizer bindQueueCustomizer) {
        this.queueCustomizer = bindQueueCustomizer;
    }

    public void setSynchRealDataMask(int i10) {
        this.synchRealDataMask = i10;
    }

    public synchronized State state() {
        return this.state;
    }

    public LegacyBindOrchestrator(CommandSender commandSender, InterfaceC14007b0 interfaceC14007b0, BindListener bindListener, OrchestratorHooks orchestratorHooks) {
        this(commandSender, interfaceC14007b0, bindListener, orchestratorHooks, BindRequestEnv.systemDefault());
    }
}
