package com.baidu.mapframework.nirvana.schedule;

/* JADX INFO: loaded from: classes2.dex */
public class DataTaskType implements TaskType {

    /* JADX INFO: renamed from: a */
    private final Purpose f20186a;

    public enum Purpose {
        UPDATE_DATA,
        DOWNLOAD,
        STATISTICS
    }

    private DataTaskType(Purpose purpose) {
        this.f20186a = purpose;
    }

    public static DataTaskType forDownload() {
        return new DataTaskType(Purpose.DOWNLOAD);
    }

    public static DataTaskType forStatictics() {
        return new DataTaskType(Purpose.STATISTICS);
    }

    public static DataTaskType forUpdateData() {
        return new DataTaskType(Purpose.UPDATE_DATA);
    }

    public String toString() {
        return "DataTaskType{purpose=" + this.f20186a + '}';
    }
}
