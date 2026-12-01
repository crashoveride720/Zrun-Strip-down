package com.baidu.tts;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.baidu.tts.client.model.ModelBags;
import com.baidu.tts.client.model.ModelInfo;

/* JADX INFO: renamed from: com.baidu.tts.h1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8030h1 implements C8051k1.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ModelBags f38855a;

    public C8030h1(ModelBags modelBags) {
        this.f38855a = modelBags;
    }

    @Override // com.baidu.tts.C8051k1.a
    /* JADX INFO: renamed from: a */
    public boolean mo42925a(SQLiteDatabase sQLiteDatabase) {
        try {
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("insert into speechModel (name, version_min, version_max, language, gender, speaker, domain, quality, text_data_id, speech_data_id, speech_ext_data_id, tac_subgan_speaker_attr, id) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
            for (ModelInfo modelInfo : this.f38855a.getModelInfos()) {
                String name = modelInfo.getName();
                String versionMin = modelInfo.getVersionMin();
                String versionMax = modelInfo.getVersionMax();
                String language = modelInfo.getLanguage();
                String gender = modelInfo.getGender();
                String speaker = modelInfo.getSpeaker();
                String domain = modelInfo.getDomain();
                String quality = modelInfo.getQuality();
                String textDataId = modelInfo.getTextDataId();
                String speechDataId = modelInfo.getSpeechDataId();
                String speechExtDataId = modelInfo.getSpeechExtDataId();
                String tacSubganSpeakerAttr = modelInfo.getTacSubganSpeakerAttr();
                String serverId = modelInfo.getServerId();
                sQLiteStatementCompileStatement.bindString(1, name);
                sQLiteStatementCompileStatement.bindString(2, versionMin);
                sQLiteStatementCompileStatement.bindString(3, versionMax);
                sQLiteStatementCompileStatement.bindString(4, language);
                sQLiteStatementCompileStatement.bindString(5, gender);
                sQLiteStatementCompileStatement.bindString(6, speaker);
                sQLiteStatementCompileStatement.bindString(7, domain);
                sQLiteStatementCompileStatement.bindString(8, quality);
                sQLiteStatementCompileStatement.bindString(9, textDataId);
                sQLiteStatementCompileStatement.bindString(10, speechDataId);
                sQLiteStatementCompileStatement.bindString(11, speechExtDataId);
                sQLiteStatementCompileStatement.bindString(12, tacSubganSpeakerAttr);
                sQLiteStatementCompileStatement.bindString(13, serverId);
                sQLiteStatementCompileStatement.executeInsert();
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
