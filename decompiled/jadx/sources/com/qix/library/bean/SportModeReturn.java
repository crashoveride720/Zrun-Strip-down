package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class SportModeReturn {
    private boolean moreSports;
    private int sportGroup1;
    private int sportGroup2;
    private int sportGroup3;

    public int getSportGroup1() {
        return this.sportGroup1;
    }

    public int getSportGroup2() {
        return this.sportGroup2;
    }

    public int getSportGroup3() {
        return this.sportGroup3;
    }

    public boolean isMoreSports() {
        return this.moreSports;
    }

    public void setMoreSports(boolean z10) {
        this.moreSports = z10;
    }

    public void setSportGroup1(int i10) {
        this.sportGroup1 = i10;
    }

    public void setSportGroup2(int i10) {
        this.sportGroup2 = i10;
    }

    public void setSportGroup3(int i10) {
        this.sportGroup3 = i10;
    }

    public String toString() {
        return "SportModeReturn{moreSports=" + this.moreSports + ", sportGroup1=" + this.sportGroup1 + ", sportGroup2=" + this.sportGroup2 + ", sportGroup3=" + this.sportGroup3 + '}';
    }
}
