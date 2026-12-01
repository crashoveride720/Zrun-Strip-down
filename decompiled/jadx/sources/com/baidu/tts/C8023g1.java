package com.baidu.tts;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.baidu.tts.client.model.ModelFileBags;
import com.baidu.tts.client.model.ModelFileInfo;

/* JADX INFO: renamed from: com.baidu.tts.g1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8023g1 implements C8051k1.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ModelFileBags f38836a;

    public C8023g1(ModelFileBags modelFileBags) {
        this.f38836a = modelFileBags;
    }

    @Override // com.baidu.tts.C8051k1.a
    /* JADX INFO: renamed from: a */
    public boolean mo42925a(SQLiteDatabase sQLiteDatabase) {
        try {
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("insert into modelFile (id, length, md5, name, absPath) values (?, ?, ?, ?, ?)");
            for (ModelFileInfo modelFileInfo : this.f38836a.getModelFileInfos()) {
                String serverid = modelFileInfo.getServerid();
                String length = modelFileInfo.getLength();
                String md5 = modelFileInfo.getMd5();
                String name = modelFileInfo.getName();
                String absPath = modelFileInfo.getAbsPath();
                sQLiteStatementCompileStatement.bindString(1, serverid);
                sQLiteStatementCompileStatement.bindString(2, length);
                sQLiteStatementCompileStatement.bindString(3, md5);
                sQLiteStatementCompileStatement.bindString(4, name);
                sQLiteStatementCompileStatement.bindString(5, absPath);
                sQLiteStatementCompileStatement.executeInsert();
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
