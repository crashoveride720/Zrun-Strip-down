package com.baidu.tts;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.model.BasicHandler;
import com.baidu.tts.client.model.Conditions;
import com.baidu.tts.client.model.ModelBags;
import com.baidu.tts.client.model.ModelFileBags;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.MD5;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.FutureTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.m3 */
/* JADX INFO: loaded from: classes3.dex */
public class C8065m3 {

    /* JADX INFO: renamed from: a */
    public Context f39022a;

    /* JADX INFO: renamed from: b */
    public C8009e1 f39023b;

    /* JADX INFO: renamed from: c */
    public C8044j1 f39024c;

    /* JADX INFO: renamed from: d */
    public C8124w3 f39025d;

    /* JADX INFO: renamed from: e */
    public C8081p1 f39026e;

    public C8065m3(Context context) {
        this.f39022a = context;
        m42998a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m42999a(String str) throws Throwable {
        C8009e1 c8009e1 = this.f39023b;
        c8009e1.getClass();
        Map<String, String> mapM42899b = c8009e1.m42899b("select * from modelFile where id=?", new String[]{str});
        if (DataTool.isMapEmpty(mapM42899b)) {
            LoggerProxy.m42870d("GetServerModelsWork", "DbManager can not find fileID " + str);
            return false;
        }
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        String str2 = mapM42899b.get("absPath");
        String str3 = mapM42899b.get("length");
        String str4 = mapM42899b.get("md5");
        File file = new File(str2);
        if (!file.exists()) {
            LoggerProxy.m42870d("GetServerModelsWork", "file not exists " + file.getAbsolutePath());
            return false;
        }
        long length = file.length();
        long j10 = Long.parseLong(str3);
        if (length != j10) {
            LoggerProxy.m42870d("GetServerModelsWork", "bad model length expected " + j10 + ", really " + length);
            return false;
        }
        String bigFileMd5 = MD5.getInstance().getBigFileMd5(file);
        if (bigFileMd5.equalsIgnoreCase(str4)) {
            return true;
        }
        LoggerProxy.m42870d("GetServerModelsWork", "bad model md5 expected " + str4 + ", really " + bigFileMd5);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m43001b(String str) throws Throwable {
        Map<String, String> mapM42895a = this.f39023b.m42895a(str);
        if (DataTool.isMapEmpty(mapM42895a)) {
            LoggerProxy.m42870d("GetServerModelsWork", "DbManager can not find modelId " + str);
            return false;
        }
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        String str2 = mapM42895a.get("text_data_id");
        String str3 = mapM42895a.get("speech_data_id");
        boolean zM42999a = m42999a(str2);
        boolean zM42999a2 = m42999a(str3);
        if (zM42999a && zM42999a2) {
            return true;
        }
        String str4 = new String();
        if (!zM42999a) {
            str4 = str4.concat("text resource ");
        }
        if (!zM42999a2) {
            str4 = str4.concat("speech resource ");
        }
        LoggerProxy.m42870d("GetServerModelsWork", str4.concat("is not matched."));
        return false;
    }

    /* JADX INFO: renamed from: c */
    public Map<String, ArrayList> m43002c() {
        C8044j1 c8044j1 = this.f39024c;
        c8044j1.getClass();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c8044j1.f38913e.lock();
        SQLiteDatabase readableDatabase = c8044j1.f38910b.getReadableDatabase();
        Cursor cursorRawQuery = readableDatabase.rawQuery("select * from StatisticsInfo limit 0,100", null);
        while (cursorRawQuery.moveToNext()) {
            try {
                JSONObject jSONObject = new JSONObject();
                try {
                    int i10 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id"));
                    jSONObject.put("uuid", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
                    jSONObject.put("startInfo", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("startInfo")));
                    jSONObject.put("endInfo", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("endInfo")));
                    arrayList2.add(Integer.valueOf(i10));
                    arrayList.add(jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            } catch (Throwable th2) {
                cursorRawQuery.close();
                readableDatabase.close();
                c8044j1.f38913e.unlock();
                throw th2;
            }
        }
        map.put("listId", arrayList2);
        map.put("list", arrayList);
        cursorRawQuery.close();
        readableDatabase.close();
        c8044j1.f38913e.unlock();
        return map;
    }

    /* JADX INFO: renamed from: b */
    public Context m43000b() {
        return this.f39022a;
    }

    /* JADX INFO: renamed from: a */
    public BasicHandler<ModelBags> m42995a(Conditions conditions, boolean z10) {
        C8124w3 c8124w3 = this.f39025d;
        BasicHandler<ModelBags> basicHandler = new BasicHandler<>(new FutureTask(new CallableC8094r3(c8124w3.f39310a.f39023b, conditions, c8124w3.f39310a, z10)));
        basicHandler.start();
        return basicHandler;
    }

    /* JADX INFO: renamed from: a */
    public BasicHandler<ModelFileBags> m42996a(Set<String> set) {
        this.f39025d.getClass();
        BasicHandler<ModelFileBags> basicHandler = new BasicHandler<>(new FutureTask(new CallableC8112u3(set)));
        basicHandler.start();
        return basicHandler;
    }

    /* JADX INFO: renamed from: a */
    public String m42997a(String str, String str2) {
        C8009e1 c8009e1 = this.f39023b;
        c8009e1.getClass();
        Map<String, String> mapM42899b = c8009e1.m42899b("select b.absPath from speechModel a left join modelFile b on a." + str + "=b.id where a.id=?", new String[]{str2});
        if (mapM42899b == null) {
            return null;
        }
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        return mapM42899b.get("absPath");
    }

    /* JADX INFO: renamed from: a */
    public final void m42998a() {
        this.f39023b = new C8009e1(this);
        this.f39024c = new C8044j1(this);
        this.f39025d = new C8124w3(this);
        C8081p1 c8081p1 = new C8081p1();
        this.f39026e = c8081p1;
        c8081p1.f39080c = this;
        C8075o1 c8075o1 = c8081p1.f39078a;
        c8075o1.f39055a = this;
        c8075o1.f39056b.f38509b = this.f39023b;
        c8075o1.f39057c.f39226i = this;
        c8075o1.start();
    }
}
