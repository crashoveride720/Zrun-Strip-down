package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public enum WeChatMsgType {
    TEXT((byte) 0),
    VOICE((byte) 1),
    IMAGE((byte) 2),
    TEXT_SEND((byte) 16),
    VOICE_SEND((byte) 17),
    IMAGE_SEND((byte) 18);

    private final byte value;

    WeChatMsgType(byte b10) {
        this.value = b10;
    }

    public byte getValue() {
        return this.value;
    }
}
