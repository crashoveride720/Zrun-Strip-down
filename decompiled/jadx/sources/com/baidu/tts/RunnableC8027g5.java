package com.baidu.tts;

import android.database.sqlite.SQLiteDatabase;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;

/* JADX INFO: renamed from: com.baidu.tts.g5 */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC8027g5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38850a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8034h5.a f38851b;

    public RunnableC8027g5(C8034h5.a aVar, int i10) {
        this.f38851b = aVar;
        this.f38850a = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f38850a == 0) {
            C8034h5 c8034h5 = C8034h5.this;
            C8065m3 c8065m3 = c8034h5.f38865b;
            int i10 = c8034h5.f38867d;
            int i11 = c8034h5.f38868e;
            C8044j1 c8044j1 = c8065m3.f39024c;
            c8044j1.f38912d.lock();
            SQLiteDatabase readableDatabase = c8044j1.f38910b.getReadableDatabase();
            try {
                int iDelete = readableDatabase.delete("StatisticsInfo", "id between ? and ?", new String[]{Integer.toString(i10), Integer.toString(i11)});
                LoggerProxy.m42870d("StatisticsDbManager", "delete database=" + iDelete + "=" + i10 + "=" + i11);
                readableDatabase.close();
                c8044j1.f38912d.unlock();
                LoggerProxy.m42870d("UploadStatistics", "delete database code==" + iDelete);
            } catch (Throwable th2) {
                readableDatabase.close();
                c8044j1.f38912d.unlock();
                throw th2;
            }
        }
    }
}
