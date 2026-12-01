package com.baidu.tts.database;

import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: loaded from: classes3.dex */
public enum SpeechModelTable$Field {
    ID("id", "integer primary key"),
    TEXT_DATA_ID("text_data_id", "integer"),
    SPEECH_DATA_ID("speech_data_id", "integer"),
    SPEECH_EXT_DATA_ID("speech_ext_data_id", "integer"),
    TAC_SUBGAN_SPEAKER_ATTR("tac_subgan_speaker_attr", "varchar(256)"),
    NAME("name", "varchar(256) not null default unnamed"),
    VERSION_MIN("version_min", "integer"),
    VERSION_MAX("version_max", "integer"),
    LANGUAGE(C11807bt.f67003N, "varchar(20)"),
    GENDER("gender", "varchar(20)"),
    SPEAKER(TtsStatsUploadBag.KEY_SPEAKER, "varchar(256)"),
    DOMAIN("domain", "varchar(50)"),
    QUALITY("quality", "varchar(50)");


    /* JADX INFO: renamed from: a */
    public final String f38725a;

    /* JADX INFO: renamed from: b */
    public final String f38726b;

    SpeechModelTable$Field(String str, String str2) {
        this.f38725a = str;
        this.f38726b = str2;
    }

    public String getColumnName() {
        return this.f38725a;
    }

    public String getDataType() {
        return this.f38726b;
    }
}
