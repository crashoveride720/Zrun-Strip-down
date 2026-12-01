package com.qix.library.orchestration;

/* JADX INFO: loaded from: classes3.dex */
public interface CommandSender {
    void disconnect();

    void execute(InitCommand initCommand);

    void send(byte[] bArr);
}
