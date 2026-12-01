package com.jieli.jl_filebrowse.bean;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Folder extends File {
    private final transient List<File> files;
    private boolean isLoadFinish;

    public Folder(Folder folder, boolean z10, int i10, short s10, String str, byte b10) {
        super(folder, false, z10, i10, s10, str, b10);
        this.files = new ArrayList();
        this.isLoadFinish = false;
    }

    public void addChild(List<File> list, boolean z10) {
        if (z10) {
            this.files.clear();
        }
        if (list == null) {
            return;
        }
        boolean z11 = false;
        for (File file : list) {
            if (!this.files.contains(file)) {
                this.files.add(file);
                z11 = true;
            }
        }
        if (z11) {
            Collections.sort(this.files, new Comparator() { // from class: com.jieli.jl_filebrowse.bean.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Integer.compare(((File) obj).getFileNum(), ((File) obj2).getFileNum());
                }
            });
        }
    }

    public void clean() {
        for (File file : this.files) {
            if (file.isFolder()) {
                ((Folder) file).clean();
            }
        }
        this.files.clear();
        setLoadFinished(false);
    }

    public Folder findFolderByName(String str) {
        if (str != null && str.length() != 0) {
            for (File file : this.files) {
                if (str.equals(file.getName()) && file.isFolder()) {
                    return (Folder) file;
                }
            }
        }
        return null;
    }

    public int getChildCount() {
        return this.files.size();
    }

    public File getChildFile(int i10, boolean z10) {
        File childFile;
        for (File file : this.files) {
            if (file.getFileStruct().getCluster() == i10) {
                return file;
            }
            if (z10 && file.isFolder() && (childFile = ((Folder) file).getChildFile(i10, true)) != null) {
                return childFile;
            }
        }
        return null;
    }

    public List<FileStruct> getChildFileStructs() {
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = this.files.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getFileStruct());
        }
        return arrayList;
    }

    @Override // com.jieli.jl_filebrowse.bean.File
    public List<Integer> getClusterArray() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(getCluster()));
        for (Folder parent = getParent(); parent != null; parent = parent.getParent()) {
            int cluster = parent.getCluster();
            if (arrayList.contains(Integer.valueOf(cluster))) {
                break;
            }
            arrayList.add(Integer.valueOf(cluster));
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public int getStartIndex() {
        return this.files.size() + 1;
    }

    public boolean isEndElement(FileStruct fileStruct) {
        if (fileStruct != null && !this.files.isEmpty() && this.isLoadFinish) {
            List<File> list = this.files;
            if (list.get(list.size() - 1).getCluster() == fileStruct.getCluster()) {
                return true;
            }
        }
        return false;
    }

    public boolean isLoadFinished(boolean z10) {
        return this.isLoadFinish;
    }

    public boolean isRootFolder() {
        return isFolder() && getCluster() == 0 && File.ROOT_DIR_NAME.equals(getName());
    }

    public boolean removeChild(File file) {
        if (file == null) {
            return false;
        }
        return this.files.remove(file);
    }

    public void setLoadFinished(boolean z10) {
        this.isLoadFinish = z10;
    }

    @Override // com.jieli.jl_filebrowse.bean.File, com.jieli.jl_filebrowse.bean.FileStruct
    public String toString() {
        return "Folder{parent=" + getParent() + ",\n level=" + getLevel() + ", isUnicode=" + isUnicode() + ", cluster=" + getCluster() + ", devIndex=" + ((int) getDevIndex()) + ", name=\"" + getName() + "\", path=\"" + getPathString() + "\", isLoadFinish=" + this.isLoadFinish + '}';
    }

    public boolean removeChild(int i10) {
        return removeChild(getChildFile(i10));
    }

    public Folder(Folder folder, FileStruct fileStruct) throws NullPointerException {
        super(folder, fileStruct);
        this.files = new ArrayList();
        this.isLoadFinish = false;
    }

    public Folder(Folder folder) {
        super(folder);
        this.files = new ArrayList();
        this.isLoadFinish = false;
    }

    public File getChildFile(int i10) {
        return getChildFile(i10, false);
    }

    public void addChild(List<File> list) {
        addChild(list, false);
    }

    public void addChild(File file) {
        if (file == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(file);
        addChild(arrayList, false);
    }
}
