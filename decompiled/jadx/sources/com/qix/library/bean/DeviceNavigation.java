package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceNavigation {
    private int navigationMode;
    private int navigationOrientation;
    private int navigationState;
    private String navigationText;
    private int navigationType;
    private int residueDis;
    private int residueTime;
    private int type;

    public static class Builder {
        private int navigationMode;
        private int navigationOrientation;
        private int navigationState;
        private String navigationText;
        private int navigationType;
        private int residueDis;
        private int residueTime;
        private int type;

        public DeviceNavigation build() {
            return new DeviceNavigation(this);
        }

        public Builder setNavigationMode(int i10) {
            this.type = 5;
            this.navigationMode = i10;
            return this;
        }

        public Builder setNavigationOrientation(int i10) {
            this.type = 1;
            this.navigationOrientation = i10;
            return this;
        }

        public Builder setNavigationState(int i10) {
            this.type = 0;
            this.navigationState = i10;
            return this;
        }

        public Builder setNavigationText(String str) {
            this.type = 4;
            this.navigationText = str;
            return this;
        }

        public Builder setNavigationType(int i10) {
            this.type = 6;
            this.navigationType = i10;
            return this;
        }

        public Builder setResidueDis(int i10) {
            this.type = 2;
            this.residueDis = i10;
            return this;
        }

        public Builder setResidueTime(int i10) {
            this.type = 3;
            this.residueTime = i10;
            return this;
        }
    }

    private DeviceNavigation(Builder builder) {
        this.type = builder.type;
        this.navigationState = builder.navigationState;
        this.navigationOrientation = builder.navigationOrientation;
        this.residueDis = builder.residueDis;
        this.residueTime = builder.residueTime;
        this.navigationText = builder.navigationText;
        this.navigationMode = builder.navigationMode;
        this.navigationType = builder.navigationType;
    }

    public int getNavigationMode() {
        return this.navigationMode;
    }

    public int getNavigationOrientation() {
        return this.navigationOrientation;
    }

    public int getNavigationState() {
        return this.navigationState;
    }

    public String getNavigationText() {
        return this.navigationText;
    }

    public int getNavigationType() {
        return this.navigationType;
    }

    public int getResidueDis() {
        return this.residueDis;
    }

    public int getResidueTime() {
        return this.residueTime;
    }

    public int getType() {
        return this.type;
    }

    public String toString() {
        return "DeviceNavigation{type=" + this.type + ", navigationState=" + this.navigationState + ", navigationOrientation=" + this.navigationOrientation + ", residueDis=" + this.residueDis + ", residueTime=" + this.residueTime + ", navigationText='" + this.navigationText + "', navigationMode=" + this.navigationMode + ", navigationType=" + this.navigationType + '}';
    }
}
