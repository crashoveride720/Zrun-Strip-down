package com.jieli.jl_filebrowse.bean;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RegFile extends File {
    public RegFile(Folder folder) {
        super(folder);
    }

    @Override // com.jieli.jl_filebrowse.bean.File
    public List<Integer> getClusterArray() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(getCluster()));
        return arrayList;
    }

    @Override // com.jieli.jl_filebrowse.bean.File, com.jieli.jl_filebrowse.bean.FileStruct
    public String toString() {
        return "RegFile{parent=" + getParent() + ",\n level=" + getLevel() + ", isUnicode=" + isUnicode() + ", cluster=" + getCluster() + ", devIndex=" + ((int) getDevIndex()) + ", fileNum=" + ((int) getFileNum()) + ", name=\"" + getName() + "\", path=\"" + getPathString() + "\"}";
    }

    public RegFile(Folder folder, FileStruct fileStruct) throws NullPointerException {
        super(folder, fileStruct);
    }

    public RegFile(Folder folder, boolean z10, boolean z11, int i10, short s10, String str, byte b10) {
        super(folder, z10, z11, i10, s10, str, b10);
    }
}
