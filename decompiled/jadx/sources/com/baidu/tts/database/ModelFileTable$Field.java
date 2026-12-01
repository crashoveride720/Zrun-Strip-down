package com.baidu.tts.database;

/* JADX INFO: loaded from: classes3.dex */
public enum ModelFileTable$Field {
    ID("id", "integer primary key"),
    LENGTH("length", "bigint"),
    MD5("md5", "varchar(32)"),
    NAME("name", "varchar(256) not null default unnamed"),
    ABS_PATH("absPath", "varchar");


    /* JADX INFO: renamed from: a */
    public final String f38709a;

    /* JADX INFO: renamed from: b */
    public final String f38710b;

    ModelFileTable$Field(String str, String str2) {
        this.f38709a = str;
        this.f38710b = str2;
    }

    public String getColumnName() {
        return this.f38709a;
    }

    public String getDataType() {
        return this.f38710b;
    }
}
