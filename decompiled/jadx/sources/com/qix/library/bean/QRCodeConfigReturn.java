package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class QRCodeConfigReturn {
    private boolean isSupportBC;
    private boolean isSupportWallet;
    private int supportBC;
    private int supportWallet;

    public int getSupportBC() {
        return this.supportBC;
    }

    public int getSupportWallet() {
        return this.supportWallet;
    }

    public boolean isSupportBC() {
        return this.isSupportBC;
    }

    public boolean isSupportWallet() {
        return this.isSupportWallet;
    }

    public void setSupportBC(boolean z10) {
        this.isSupportBC = z10;
    }

    public void setSupportWallet(boolean z10) {
        this.isSupportWallet = z10;
    }

    public String toString() {
        return "QRCodeConfigReturn{isSupportBC=" + this.isSupportBC + ", supportBC=" + this.supportBC + ", isSupportWallet=" + this.isSupportWallet + ", supportWallet=" + this.supportWallet + '}';
    }

    public void setSupportBC(int i10) {
        this.supportBC = i10;
    }

    public void setSupportWallet(int i10) {
        this.supportWallet = i10;
    }
}
