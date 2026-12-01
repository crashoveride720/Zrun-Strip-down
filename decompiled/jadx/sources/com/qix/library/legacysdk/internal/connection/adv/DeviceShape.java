package com.qix.library.legacysdk.internal.connection.adv;

/* JADX INFO: loaded from: classes3.dex */
public enum DeviceShape {
    SQUARE((byte) 108, "方形"),
    CIRCLE((byte) 109, "圆形");

    private final String displayName;
    private final byte shapeTag;

    DeviceShape(byte b10, String str) {
        this.shapeTag = b10;
        this.displayName = str;
    }

    public static DeviceShape fromShapeTag(byte b10) {
        for (DeviceShape deviceShape : values()) {
            if (deviceShape.shapeTag == b10) {
                return deviceShape;
            }
        }
        return SQUARE;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public byte getShapeTag() {
        return this.shapeTag;
    }
}
