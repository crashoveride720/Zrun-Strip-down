package com.kongzue.dialogx.util;

/* JADX INFO: loaded from: classes2.dex */
public class DialogXViewLoc {

    /* JADX INFO: renamed from: h */
    private float f65898h;

    /* JADX INFO: renamed from: w */
    private float f65899w;

    /* JADX INFO: renamed from: x */
    private float f65900x;

    /* JADX INFO: renamed from: y */
    private float f65901y;

    public float getH() {
        return this.f65898h;
    }

    public float getW() {
        return this.f65899w;
    }

    public float getX() {
        return this.f65900x;
    }

    public float getY() {
        return this.f65901y;
    }

    public boolean isSameLoc(int[] iArr) {
        if (iArr.length == 2) {
            return this.f65900x == ((float) iArr[0]) && this.f65901y == ((float) iArr[1]);
        }
        return iArr.length == 4 && this.f65900x == ((float) iArr[0]) && this.f65901y == ((float) iArr[1]) && this.f65899w == ((float) iArr[2]) && this.f65898h == ((float) iArr[3]);
    }

    public void set(int[] iArr) {
        if (iArr.length == 2) {
            this.f65900x = iArr[0];
            this.f65901y = iArr[1];
        }
        if (iArr.length == 4) {
            this.f65900x = iArr[0];
            this.f65901y = iArr[1];
            this.f65899w = iArr[2];
            this.f65898h = iArr[3];
        }
    }

    public DialogXViewLoc setH(float f10) {
        this.f65898h = f10;
        return this;
    }

    public DialogXViewLoc setW(float f10) {
        this.f65899w = f10;
        return this;
    }

    public DialogXViewLoc setX(float f10) {
        this.f65900x = f10;
        return this;
    }

    public DialogXViewLoc setY(float f10) {
        this.f65901y = f10;
        return this;
    }
}
