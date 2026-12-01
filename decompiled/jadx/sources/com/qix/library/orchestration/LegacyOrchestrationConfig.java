package com.qix.library.orchestration;

import android.content.Context;
import java.util.function.IntSupplier;
import p352gj.C14030y;
import p352gj.InterfaceC14004a;
import p352gj.InterfaceC14007b0;
import p352gj.InterfaceC14008c;
import p352gj.InterfaceC14009d;
import p352gj.InterfaceC14018m;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyOrchestrationConfig {
    private IntSupplier aiDialStyleSupplier;
    private BindListener bindListener;
    private BindRequestEnv bindRequestEnv;
    private InterfaceC14008c bondReader;
    private CommandSender commandSender;
    private Context context;
    private InterfaceC14018m hidBondExecutor;
    private OrchestratorHooks hooks;
    private InterfaceC14004a linkState;
    private BindQueueCustomizer queueCustomizer;
    private C14030y reconnectConfig;
    private InterfaceC14007b0 scheduler;
    private InterfaceC14009d store;
    private int synchRealDataMask = 127;

    public IntSupplier getAiDialStyleSupplier() {
        return this.aiDialStyleSupplier;
    }

    public BindListener getBindListener() {
        return this.bindListener;
    }

    public BindRequestEnv getBindRequestEnv() {
        return this.bindRequestEnv;
    }

    public InterfaceC14008c getBondReader() {
        return this.bondReader;
    }

    public CommandSender getCommandSender() {
        return this.commandSender;
    }

    public Context getContext() {
        return this.context;
    }

    public InterfaceC14018m getHidBondExecutor() {
        return this.hidBondExecutor;
    }

    public OrchestratorHooks getHooks() {
        return this.hooks;
    }

    public InterfaceC14004a getLinkState() {
        return this.linkState;
    }

    public BindQueueCustomizer getQueueCustomizer() {
        return this.queueCustomizer;
    }

    public C14030y getReconnectConfig() {
        return this.reconnectConfig;
    }

    public InterfaceC14007b0 getScheduler() {
        return this.scheduler;
    }

    public InterfaceC14009d getStore() {
        return this.store;
    }

    public int getSynchRealDataMask() {
        return this.synchRealDataMask;
    }

    public LegacyOrchestrationConfig setAiDialStyleSupplier(IntSupplier intSupplier) {
        this.aiDialStyleSupplier = intSupplier;
        return this;
    }

    public LegacyOrchestrationConfig setBindListener(BindListener bindListener) {
        this.bindListener = bindListener;
        return this;
    }

    public LegacyOrchestrationConfig setBindRequestEnv(BindRequestEnv bindRequestEnv) {
        this.bindRequestEnv = bindRequestEnv;
        return this;
    }

    public LegacyOrchestrationConfig setBondReader(InterfaceC14008c interfaceC14008c) {
        this.bondReader = interfaceC14008c;
        return this;
    }

    public LegacyOrchestrationConfig setCommandSender(CommandSender commandSender) {
        this.commandSender = commandSender;
        return this;
    }

    public LegacyOrchestrationConfig setContext(Context context) {
        this.context = context;
        return this;
    }

    public LegacyOrchestrationConfig setHidBondExecutor(InterfaceC14018m interfaceC14018m) {
        this.hidBondExecutor = interfaceC14018m;
        return this;
    }

    public LegacyOrchestrationConfig setHooks(OrchestratorHooks orchestratorHooks) {
        this.hooks = orchestratorHooks;
        return this;
    }

    public LegacyOrchestrationConfig setLinkState(InterfaceC14004a interfaceC14004a) {
        this.linkState = interfaceC14004a;
        return this;
    }

    public LegacyOrchestrationConfig setQueueCustomizer(BindQueueCustomizer bindQueueCustomizer) {
        this.queueCustomizer = bindQueueCustomizer;
        return this;
    }

    public LegacyOrchestrationConfig setReconnectConfig(C14030y c14030y) {
        this.reconnectConfig = c14030y;
        return this;
    }

    public LegacyOrchestrationConfig setScheduler(InterfaceC14007b0 interfaceC14007b0) {
        this.scheduler = interfaceC14007b0;
        return this;
    }

    public LegacyOrchestrationConfig setStore(InterfaceC14009d interfaceC14009d) {
        this.store = interfaceC14009d;
        return this;
    }

    public LegacyOrchestrationConfig setSynchRealDataMask(int i10) {
        this.synchRealDataMask = i10;
        return this;
    }
}
