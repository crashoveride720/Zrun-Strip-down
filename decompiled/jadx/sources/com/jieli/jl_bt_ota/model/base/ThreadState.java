package com.jieli.jl_bt_ota.model.base;

/* JADX INFO: loaded from: classes4.dex */
public class ThreadState {
    public static final int STATE_END = 0;
    public static final int STATE_START = 1;

    /* JADX INFO: renamed from: id */
    private final long f64595id;
    private final String name;
    private int state;

    public ThreadState(long j10, String str) {
        this.f64595id = j10;
        this.name = str;
    }

    public long getId() {
        return this.f64595id;
    }

    public String getName() {
        return this.name;
    }

    public int getState() {
        return this.state;
    }

    public ThreadState setState(int i10) {
        this.state = i10;
        return this;
    }

    public String toString() {
        return "ThreadState{id=" + this.f64595id + ", name='" + this.name + "', state=" + this.state + '}';
    }
}
