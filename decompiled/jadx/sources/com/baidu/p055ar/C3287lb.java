package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.lb */
/* JADX INFO: loaded from: classes.dex */
public class C3287lb {

    /* JADX INFO: renamed from: DL */
    private int f15586DL;

    /* JADX INFO: renamed from: DM */
    private String f15587DM;

    /* JADX INFO: renamed from: DO */
    private int f15589DO;

    /* JADX INFO: renamed from: DP */
    private String f15590DP;

    /* JADX INFO: renamed from: id */
    private String f15592id;

    /* JADX INFO: renamed from: DN */
    private int f15588DN = 1000;

    /* JADX INFO: renamed from: DQ */
    private boolean f15591DQ = true;

    /* JADX INFO: renamed from: X */
    public void m14572X(int i10) {
        this.f15586DL = i10;
    }

    /* JADX INFO: renamed from: Y */
    public void m14573Y(int i10) {
        this.f15588DN = i10;
    }

    /* JADX INFO: renamed from: Z */
    public void m14574Z(int i10) {
        this.f15589DO = i10;
    }

    /* JADX INFO: renamed from: ag */
    public void m14575ag(boolean z10) {
        this.f15591DQ = z10;
    }

    /* JADX INFO: renamed from: ct */
    public void m14576ct(String str) {
        this.f15587DM = str;
    }

    /* JADX INFO: renamed from: cu */
    public void m14577cu(String str) {
        this.f15590DP = str;
    }

    public String getId() {
        return this.f15592id;
    }

    /* JADX INFO: renamed from: hH */
    public int m14578hH() {
        return this.f15586DL;
    }

    /* JADX INFO: renamed from: hI */
    public String m14579hI() {
        return this.f15587DM;
    }

    /* JADX INFO: renamed from: hJ */
    public int m14580hJ() {
        return this.f15588DN;
    }

    /* JADX INFO: renamed from: hK */
    public int m14581hK() {
        return this.f15589DO;
    }

    /* JADX INFO: renamed from: hL */
    public boolean m14582hL() {
        return this.f15591DQ;
    }

    public void setId(String str) {
        this.f15592id = str;
    }

    public String toString() {
        return "SlamModel{id='" + this.f15592id + "', placeType=" + this.f15586DL + ", position='" + this.f15587DM + "', distance=" + this.f15588DN + ", pitchAngle=" + this.f15589DO + ", rotation='" + this.f15590DP + "', mImmediatelyPlaceModel=" + this.f15591DQ + '}';
    }
}
