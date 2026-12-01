package com.baidu.mapapi.bikenavi.model;

/* JADX INFO: loaded from: classes2.dex */
public class BikeSimpleMapInfo {
    private int distToNextGP;
    private String nextRouteName;
    private boolean nextStepTurnMsg;
    private int paragraphLength;

    public int getDistToNextGP() {
        return this.distToNextGP;
    }

    public String getNextRouteName() {
        return this.nextRouteName;
    }

    public int getParagraphLength() {
        return this.paragraphLength;
    }

    public boolean isNextStepTurnMsg() {
        return this.nextStepTurnMsg;
    }

    public void setDistToNextGP(int i10) {
        this.distToNextGP = i10;
    }

    public void setNextRouteName(String str) {
        this.nextRouteName = str;
    }

    public void setNextStepTurnMsg(boolean z10) {
        this.nextStepTurnMsg = z10;
    }

    public void setParagraphLength(int i10) {
        this.paragraphLength = i10;
    }
}
