package com.jieli.jl_rcsp.model.device;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultAlarmBell {
    private int index;
    private String name;
    private boolean selected;

    public DefaultAlarmBell(int i10, String str, boolean z10) {
        this.name = str;
        this.index = i10;
        this.selected = z10;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSelected(boolean z10) {
        this.selected = z10;
    }

    public String toString() {
        return "DefaultAlarmBell{name='" + this.name + "', index=" + this.index + ", selected=" + this.selected + '}';
    }

    public DefaultAlarmBell() {
    }
}
