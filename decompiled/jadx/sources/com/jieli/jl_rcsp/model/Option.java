package com.jieli.jl_rcsp.model;

/* JADX INFO: loaded from: classes4.dex */
public class Option {
    private int cmdTimeout = 2000;
    private boolean isMultiDevice;

    public static Option createOption() {
        return new Option().setMultiDevice(false);
    }

    public int getCmdTimeout() {
        return this.cmdTimeout;
    }

    public boolean isMultiDevice() {
        return this.isMultiDevice;
    }

    public Option setCmdTimeout(int i10) {
        this.cmdTimeout = i10;
        return this;
    }

    public Option setMultiDevice(boolean z10) {
        this.isMultiDevice = z10;
        return this;
    }

    public String toString() {
        return "Option{isMultiDevice=" + this.isMultiDevice + ", cmdTimeout=" + this.cmdTimeout + '}';
    }
}
