package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class HealthDetect {
    private boolean enable;
    private Type type = Type.HEART_RATE;

    public enum Type {
        HEART_RATE(1),
        BLOOD_PRESSURE(2),
        BLOOD_OXYGEN(3),
        FATIGUE(4),
        ANXIETY(5),
        HRV(6),
        ARTERIOSCLEROSIS(7),
        STRESS(8);

        private final int value;

        Type(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Type{value=" + this.value + '}';
        }
    }

    public Type getType() {
        return this.type;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String toString() {
        return "HealthDetect{enable=" + this.enable + ", type=" + this.type + '}';
    }
}
