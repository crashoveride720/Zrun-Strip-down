package com.qix.library.orchestration;

/* JADX INFO: loaded from: classes3.dex */
public final class InitCommand {
    private final int arg;
    private final Kind kind;

    public enum Kind {
        SET_TIME,
        SET_LANGUAGE,
        GET_HOUR_SYSTEM,
        GET_RAISE_HAND,
        GET_METRIC_SYSTEM,
        REQUEST_DATA,
        REQUEST_DATA_EX,
        GET_USER_INFO,
        GET_SPORT_GOAL,
        GET_DEVICE_FUNCTION,
        GET_NOTIFY_SWITCH,
        GET_SPORT_MODE,
        GET_DRINK_ENABLE,
        GET_ALARM_CLOCK,
        GET_SEDENTARY,
        GET_DISTURB,
        GET_HR_DETECT,
        GET_HR_ALERT,
        GET_BP_DETECT,
        GET_QR_CODE_INFO,
        GET_TEMP_DETECT,
        GET_DORMANT,
        SET_SYNCH_REAL_DATA,
        REQUEST_SPORT_DATA,
        GET_ALARM_RING_NUMBER,
        AI_DIAL_STYLE,
        NOTIFY_EXPAND,
        NOTIFY_SWITCH_STATE,
        GET_SUPPORT_QR_CODE,
        GET_SPORT_MODE_SUPPORT_STEPS,
        GET_BLOOD_OXYGEN,
        GET_CUSTOM_THEME,
        GET_PUSH_DIAL_CONFIG,
        GET_THEME_DATA,
        GET_MULTI_MASSIVE_DIAL_INFO,
        GET_PICTURE_SIZE,
        REQ_BADGE_INFO,
        REQ_BADGE_CONFIG
    }

    private InitCommand(Kind kind, int i10) {
        this.kind = kind;
        this.arg = i10;
    }

    /* JADX INFO: renamed from: of */
    public static InitCommand m63782of(Kind kind) {
        return new InitCommand(kind, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InitCommand)) {
            return false;
        }
        InitCommand initCommand = (InitCommand) obj;
        return this.kind == initCommand.kind && this.arg == initCommand.arg;
    }

    public int getArg() {
        return this.arg;
    }

    public Kind getKind() {
        return this.kind;
    }

    public int hashCode() {
        return (this.kind.ordinal() * 31) + this.arg;
    }

    public String toString() {
        return "InitCommand{" + this.kind + ", arg=" + this.arg + '}';
    }

    /* JADX INFO: renamed from: of */
    public static InitCommand m63783of(Kind kind, int i10) {
        return new InitCommand(kind, i10);
    }
}
