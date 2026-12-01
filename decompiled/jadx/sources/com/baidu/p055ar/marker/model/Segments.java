package com.baidu.p055ar.marker.model;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Segments {

    /* JADX INFO: renamed from: uf */
    private Existance f15700uf;

    /* JADX INFO: renamed from: ug */
    private int f15701ug;

    /* JADX INFO: renamed from: uh */
    private List<double[]> f15702uh;

    public Existance getExistance() {
        return this.f15700uf;
    }

    public List<double[]> getPoints() {
        return this.f15702uh;
    }

    public int getPointsCount() {
        return this.f15701ug;
    }

    public void setExistance(Existance existance) {
        this.f15700uf = existance;
    }

    public void setPoints(List<double[]> list) {
        this.f15702uh = list;
    }

    public void setPointsCount(int i10) {
        this.f15701ug = i10;
    }

    public String toString() {
        return "Segments{existance=" + this.f15700uf.toString() + ", pointsCount=" + this.f15701ug + ", points=" + this.f15702uh + '}';
    }
}
