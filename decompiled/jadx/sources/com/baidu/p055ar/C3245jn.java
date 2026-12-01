package com.baidu.p055ar;

import com.baidu.p055ar.arplay.representation.Number3D;

/* JADX INFO: renamed from: com.baidu.ar.jn */
/* JADX INFO: loaded from: classes.dex */
public class C3245jn {

    /* JADX INFO: renamed from: AH */
    private String f15379AH;

    /* JADX INFO: renamed from: AI */
    private String f15380AI;

    /* JADX INFO: renamed from: AJ */
    private int f15381AJ;

    /* JADX INFO: renamed from: AK */
    private int f15382AK;

    /* JADX INFO: renamed from: AL */
    private Number3D f15383AL;

    /* JADX INFO: renamed from: cj */
    private int f15384cj;

    /* JADX INFO: renamed from: ck */
    private int f15385ck;
    private String mId;
    private String mName;

    /* JADX INFO: renamed from: O */
    public void m14278O(int i10) {
        this.f15381AJ = i10;
    }

    /* JADX INFO: renamed from: P */
    public void m14279P(int i10) {
        this.f15382AK = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m14280a(Number3D number3D) {
        this.f15383AL = number3D;
    }

    /* JADX INFO: renamed from: bT */
    public void m14281bT(String str) {
        this.f15380AI = str;
    }

    public String getPath() {
        return this.f15379AH;
    }

    /* JADX INFO: renamed from: gp */
    public String m14282gp() {
        return this.f15380AI;
    }

    public void setId(String str) {
        this.mId = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setPath(String str) {
        this.f15379AH = str;
    }

    public void setTargetHeight(int i10) {
        this.f15385ck = i10;
    }

    public void setTargetWidth(int i10) {
        this.f15384cj = i10;
    }
}
