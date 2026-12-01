package com.jieli.watchtool.data.bean;

/* JADX INFO: loaded from: classes4.dex */
public class WatchOpData {
    public static final int OP_CREATE_FILE = 1;
    public static final int OP_DELETE_FILE = 2;
    public static final int OP_REPLACE_FILE = 3;
    public static final int OP_RESTORE_SYS = 255;
    public static final int STATE_END = 3;
    public static final int STATE_PROGRESS = 2;
    public static final int STATE_START = 1;
    private String filePath;

    /* JADX INFO: renamed from: op */
    private int f65798op;
    private float progress;
    private int result;
    private int state;

    public String getFilePath() {
        return this.filePath;
    }

    public int getOp() {
        return this.f65798op;
    }

    public float getProgress() {
        return this.progress;
    }

    public int getResult() {
        return this.result;
    }

    public int getState() {
        return this.state;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public void setOp(int i10) {
        this.f65798op = i10;
    }

    public void setProgress(float f10) {
        this.progress = f10;
    }

    public void setResult(int i10) {
        this.result = i10;
    }

    public void setState(int i10) {
        this.state = i10;
    }

    public String toString() {
        return "WatchOpData{state=" + this.state + ", op=" + this.f65798op + ", filePath='" + this.filePath + "', progress=" + this.progress + ", result=" + this.result + '}';
    }
}
