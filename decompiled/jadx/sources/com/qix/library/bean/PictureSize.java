package com.qix.library.bean;

import com.baidu.platform.comapi.UIMsg;

/* JADX INFO: loaded from: classes3.dex */
public class PictureSize {
    private int dialHigh;
    private int dialShrinkHigh;
    private int dialShrinkWide;
    private int dialWide;
    private int mapHigh;
    private int mapWide;
    private int albumWide = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
    private int albumHigh = 496;
    private int albumShrinkWide = 128;
    private int albumShrinkHigh = 160;
    private int previewWide = 128;
    private int previewHigh = 128;

    public int getAlbumHigh() {
        return this.albumHigh;
    }

    public int getAlbumShrinkHigh() {
        return this.albumShrinkHigh;
    }

    public int getAlbumShrinkWide() {
        return this.albumShrinkWide;
    }

    public int getAlbumWide() {
        return this.albumWide;
    }

    public int getDialHigh() {
        return this.dialHigh;
    }

    public int getDialShrinkHigh() {
        return this.dialShrinkHigh;
    }

    public int getDialShrinkWide() {
        return this.dialShrinkWide;
    }

    public int getDialWide() {
        return this.dialWide;
    }

    public int getMapHigh() {
        return this.mapHigh;
    }

    public int getMapWide() {
        return this.mapWide;
    }

    public int getPreviewHigh() {
        return this.previewHigh;
    }

    public int getPreviewWide() {
        return this.previewWide;
    }

    public void setAlbumHigh(int i10) {
        this.albumHigh = i10;
    }

    public void setAlbumShrinkHigh(int i10) {
        this.albumShrinkHigh = i10;
    }

    public void setAlbumShrinkWide(int i10) {
        this.albumShrinkWide = i10;
    }

    public void setAlbumWide(int i10) {
        this.albumWide = i10;
    }

    public void setDialHigh(int i10) {
        this.dialHigh = i10;
    }

    public void setDialShrinkHigh(int i10) {
        this.dialShrinkHigh = i10;
    }

    public void setDialShrinkWide(int i10) {
        this.dialShrinkWide = i10;
    }

    public void setDialWide(int i10) {
        this.dialWide = i10;
    }

    public void setMapHigh(int i10) {
        this.mapHigh = i10;
    }

    public void setMapWide(int i10) {
        this.mapWide = i10;
    }

    public void setPreviewHigh(int i10) {
        this.previewHigh = i10;
    }

    public void setPreviewWide(int i10) {
        this.previewWide = i10;
    }

    public String toString() {
        return "PictureSize{albumWide=" + this.albumWide + ", albumHigh=" + this.albumHigh + ", albumShrinkWide=" + this.albumShrinkWide + ", albumShrinkHigh=" + this.albumShrinkHigh + ", dialWide=" + this.dialWide + ", dialHigh=" + this.dialHigh + ", dialShrinkWide=" + this.dialShrinkWide + ", dialShrinkHigh=" + this.dialShrinkHigh + ", mapWide=" + this.mapWide + ", mapHigh=" + this.mapHigh + ", previewWide=" + this.previewWide + ", previewHigh=" + this.previewHigh + '}';
    }
}
