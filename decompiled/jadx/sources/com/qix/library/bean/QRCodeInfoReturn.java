package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class QRCodeInfoReturn {
    private boolean alipayPay;
    private int alipayPayHeight;
    private int alipayPayWidth;
    private boolean healthy;
    private int healthyHeight;
    private int healthyWidth;
    private boolean wechatCard;
    private int wechatCardHeight;
    private int wechatCardWidth;
    private boolean wechatPay;
    private int wechatPayHeight;
    private int wechatPayWidth;

    public int getAlipayPayHeight() {
        return this.alipayPayHeight;
    }

    public int getAlipayPayWidth() {
        return this.alipayPayWidth;
    }

    public int getHealthyHeight() {
        return this.healthyHeight;
    }

    public int getHealthyWidth() {
        return this.healthyWidth;
    }

    public int getWechatCardHeight() {
        return this.wechatCardHeight;
    }

    public int getWechatCardWidth() {
        return this.wechatCardWidth;
    }

    public int getWechatPayHeight() {
        return this.wechatPayHeight;
    }

    public int getWechatPayWidth() {
        return this.wechatPayWidth;
    }

    public boolean isAlipayPay() {
        return this.alipayPay;
    }

    public boolean isHealthy() {
        return this.healthy;
    }

    public boolean isWechatCard() {
        return this.wechatCard;
    }

    public boolean isWechatPay() {
        return this.wechatPay;
    }

    public void setAlipayPay(boolean z10) {
        this.alipayPay = z10;
    }

    public void setAlipayPayHeight(int i10) {
        this.alipayPayHeight = i10;
    }

    public void setAlipayPayWidth(int i10) {
        this.alipayPayWidth = i10;
    }

    public void setHealthy(boolean z10) {
        this.healthy = z10;
    }

    public void setHealthyHeight(int i10) {
        this.healthyHeight = i10;
    }

    public void setHealthyWidth(int i10) {
        this.healthyWidth = i10;
    }

    public void setWechatCard(boolean z10) {
        this.wechatCard = z10;
    }

    public void setWechatCardHeight(int i10) {
        this.wechatCardHeight = i10;
    }

    public void setWechatCardWidth(int i10) {
        this.wechatCardWidth = i10;
    }

    public void setWechatPay(boolean z10) {
        this.wechatPay = z10;
    }

    public void setWechatPayHeight(int i10) {
        this.wechatPayHeight = i10;
    }

    public void setWechatPayWidth(int i10) {
        this.wechatPayWidth = i10;
    }

    public String toString() {
        return "QRCodeInfoReturn{wechatCard=" + this.wechatCard + ", wechatPay=" + this.wechatPay + ", alipayPay=" + this.alipayPay + ", healthy=" + this.healthy + ", wechatCardHeight=" + this.wechatCardHeight + ", wechatCardWidth=" + this.wechatCardWidth + ", wechatPayHeight=" + this.wechatPayHeight + ", wechatPayWidth=" + this.wechatPayWidth + ", alipayPayHeight=" + this.alipayPayHeight + ", alipayPayWidth=" + this.alipayPayWidth + ", healthyHeight=" + this.healthyHeight + ", healthyWidth=" + this.healthyWidth + '}';
    }
}
