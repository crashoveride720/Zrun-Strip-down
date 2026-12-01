package com.baidu.tts.client.model;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.baidu.tts.C8044j1;
import com.baidu.tts.C8065m3;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.umeng.analytics.AnalyticsConfig;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class RecordData {

    /* JADX INFO: renamed from: a */
    public C8065m3 f38628a;

    /* JADX INFO: renamed from: b */
    public ExecutorService f38629b = Executors.newSingleThreadExecutor();

    public class InsertData implements Callable<Integer> {

        /* JADX INFO: renamed from: a */
        public JSONObject f38630a;

        /* JADX INFO: renamed from: b */
        public String f38631b;

        /* JADX INFO: renamed from: c */
        public String f38632c;

        public InsertData(JSONObject jSONObject, String str, String str2) {
            this.f38630a = jSONObject;
            this.f38631b = str;
            this.f38632c = str2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Integer call() throws Exception {
            JSONObject jSONObject = this.f38630a;
            if (jSONObject == null && this.f38632c == null) {
                C8065m3 c8065m3 = RecordData.this.f38628a;
                String str = this.f38631b;
                C8044j1 c8044j1 = c8065m3.f39024c;
                c8044j1.f38912d.lock();
                SQLiteDatabase writableDatabase = c8044j1.f38910b.getWritableDatabase();
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("uuid", str);
                    writableDatabase.insert("StatisticsInfo", null, contentValues);
                } finally {
                    writableDatabase.close();
                    c8044j1.f38912d.unlock();
                }
            } else if (jSONObject != null) {
                C8065m3 c8065m4 = RecordData.this.f38628a;
                String str2 = this.f38631b;
                String str3 = this.f38632c;
                String string = jSONObject.toString();
                C8044j1 c8044j2 = c8065m4.f39024c;
                c8044j2.f38912d.lock();
                SQLiteDatabase writableDatabase2 = c8044j2.f38910b.getWritableDatabase();
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(str3, string);
                    if (writableDatabase2.update("StatisticsInfo", contentValues2, "uuid=?", new String[]{str2}) == 0) {
                        writableDatabase2.insert("StatisticsInfo", null, contentValues2);
                    }
                } finally {
                    writableDatabase2.close();
                    c8044j2.f38912d.unlock();
                }
            }
            return 0;
        }
    }

    public RecordData(C8065m3 c8065m3) {
        this.f38628a = c8065m3;
    }

    public void setEndInfo(String str, String str2, int i10, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("modeId", str2);
            jSONObject.put("result", i10);
            jSONObject.put("endTime", str3);
            LoggerProxy.m42870d("RecordData", "EndInfo json= " + jSONObject.toString());
            this.f38629b.submit(new InsertData(jSONObject, str, "endInfo"));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public void setStartInfo(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AnalyticsConfig.RTD_START_TIME, str3);
            jSONObject.put("modeId", str2);
            LoggerProxy.m42870d("RecordData", " StartInfo json= " + jSONObject.toString());
            this.f38629b.submit(new InsertData(null, str, null));
            this.f38629b.submit(new InsertData(jSONObject, str, "startInfo"));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }
}
