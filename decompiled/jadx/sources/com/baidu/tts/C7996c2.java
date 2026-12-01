package com.baidu.tts;

import android.database.sqlite.SQLiteDatabase;
import com.baidu.tts.client.model.ModelFileBags;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.StringTool;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.tts.c2 */
/* JADX INFO: loaded from: classes3.dex */
public class C7996c2 {

    /* JADX INFO: renamed from: a */
    public String f38564a;

    /* JADX INFO: renamed from: b */
    public Map<String, String> f38565b = new HashMap();

    public C7996c2(String str) {
        this.f38564a = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42857a(C8009e1 c8009e1) {
        Map<String, String> mapM42899b = c8009e1.m42899b("select * from modelFile where id=?", new String[]{this.f38564a});
        this.f38565b = mapM42899b;
        if (DataTool.isMapEmpty(mapM42899b)) {
            return false;
        }
        Map<String, String> map = this.f38565b;
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        String str = map.get("absPath");
        if (!StringTool.isEmpty(str)) {
            C8010e2.m42900a().m42901a(str).f38545f = this.f38564a;
            return true;
        }
        String str2 = this.f38564a;
        c8009e1.f38751d.lock();
        try {
            SQLiteDatabase writableDatabase = c8009e1.f38749b.getWritableDatabase();
            try {
                try {
                    writableDatabase.delete("modelFile", "id=?", new String[]{str2});
                    writableDatabase.close();
                } catch (Exception unused) {
                    writableDatabase.close();
                }
                c8009e1.f38751d.unlock();
                return false;
            } catch (Throwable th2) {
                writableDatabase.close();
                throw th2;
            }
        } catch (Throwable th3) {
            c8009e1.f38751d.unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m42858b() {
        Map<String, String> map = this.f38565b;
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        return DataTool.getMapValue(map, "length");
    }

    /* JADX INFO: renamed from: a */
    public String m42855a() {
        Map<String, String> map = this.f38565b;
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        return DataTool.getMapValue(map, "absPath");
    }

    /* JADX INFO: renamed from: a */
    public void m42856a(ModelFileBags modelFileBags, C8009e1 c8009e1) {
        c8009e1.f38751d.lock();
        try {
            new C8051k1(c8009e1.f38749b.getWritableDatabase(), new C8023g1(modelFileBags)).m42968a();
            c8009e1.f38751d.unlock();
            m42857a(c8009e1);
        } catch (Throwable th2) {
            c8009e1.f38751d.unlock();
            throw th2;
        }
    }
}
