package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
public interface AgentCallbacks {
    void onAgentError(AgentError agentError, Object obj);

    void onAgentEvent(AgentEvent agentEvent, Object obj);

    void onAgentResult(AgentResult agentResult, Object obj);
}
