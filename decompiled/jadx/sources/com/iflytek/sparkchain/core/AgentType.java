package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
public enum AgentType implements Const {
    UNKNOWN_TYPE(-1),
    PLUGIN_AGENT(0),
    ZERO_SHOT_REACT(1);

    private final int value;

    AgentType(int i10) {
        this.value = i10;
    }

    public static AgentType valueOf(int i10) {
        if (i10 == 0) {
            return PLUGIN_AGENT;
        }
        if (i10 == 1) {
            return ZERO_SHOT_REACT;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.value;
    }
}
