package com.jieli.jl_filebrowse.bean;

/* JADX INFO: loaded from: classes4.dex */
public class FileChangeInfo {
    private final int cluster;
    private final int devHandle;
    private final String filePath;

    /* JADX INFO: renamed from: op */
    private final int f64877op;

    public FileChangeInfo(int i10, int i11, int i12, String str) {
        this.devHandle = i10;
        this.f64877op = i11;
        this.cluster = i12;
        this.filePath = str;
    }

    public int getCluster() {
        return this.cluster;
    }

    public final int getDevHandle() {
        return this.devHandle;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getOp() {
        return this.f64877op;
    }

    public String toString() {
        return "FileChangeInfo{devHandle=" + this.devHandle + ", op=" + this.f64877op + ", cluster=" + this.cluster + ", filePath='" + this.filePath + "'}";
    }
}
