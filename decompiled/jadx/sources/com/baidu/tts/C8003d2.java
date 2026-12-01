package com.baidu.tts;

import android.database.sqlite.SQLiteDatabase;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.model.DownloadHandler;
import com.baidu.tts.client.model.ModelBags;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.StringTool;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.baidu.tts.d2 */
/* JADX INFO: loaded from: classes3.dex */
public class C8003d2 {

    /* JADX INFO: renamed from: a */
    public String f38675a;

    /* JADX INFO: renamed from: b */
    public String f38676b;

    /* JADX INFO: renamed from: c */
    public String f38677c;

    /* JADX INFO: renamed from: d */
    public String f38678d;

    /* JADX INFO: renamed from: e */
    public long f38679e = 0;

    /* JADX INFO: renamed from: f */
    public C7982a2 f38680f = C7982a2.m42838a();

    /* JADX INFO: renamed from: g */
    public CopyOnWriteArraySet<DownloadHandler> f38681g = new CopyOnWriteArraySet<>();

    public C8003d2(String str) {
        this.f38675a = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42883a(C8009e1 c8009e1) {
        Map<String, String> mapM42895a = c8009e1.m42895a(this.f38675a);
        if (!c8009e1.m42898a("speechModel", "speech_ext_data_id")) {
            c8009e1.m42897a("speechModel", "speech_ext_data_id", "integer");
        }
        if (!c8009e1.m42898a("speechModel", "tac_subgan_speaker_attr")) {
            c8009e1.m42897a("speechModel", "tac_subgan_speaker_attr", "varchar(256)");
        }
        if (mapM42895a == null || mapM42895a.isEmpty()) {
            return false;
        }
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        this.f38676b = DataTool.getMapValue(mapM42895a, "text_data_id");
        this.f38677c = DataTool.getMapValue(mapM42895a, "speech_data_id");
        this.f38678d = DataTool.getMapValue(mapM42895a, "speech_ext_data_id");
        boolean zIsEmpty = StringTool.isEmpty(this.f38676b);
        boolean zIsEmpty2 = StringTool.isEmpty(this.f38677c);
        if (!zIsEmpty && !zIsEmpty2) {
            return true;
        }
        String str = this.f38675a;
        c8009e1.f38751d.lock();
        try {
            SQLiteDatabase writableDatabase = c8009e1.f38749b.getWritableDatabase();
            try {
                try {
                    writableDatabase.delete("speechModel", "id=?", new String[]{str});
                    writableDatabase.close();
                } catch (Throwable th2) {
                    writableDatabase.close();
                    throw th2;
                }
            } catch (Exception unused) {
                writableDatabase.close();
            }
            c8009e1.f38751d.unlock();
            return false;
        } catch (Throwable th3) {
            c8009e1.f38751d.unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42884b() {
        if (this.f38679e == 0) {
            C8010e2 c8010e2M42900a = C8010e2.m42900a();
            String strM42858b = c8010e2M42900a.m42902b(this.f38676b).m42858b();
            String strM42858b2 = c8010e2M42900a.m42902b(this.f38677c).m42858b();
            this.f38679e = Long.parseLong(strM42858b) + Long.parseLong(strM42858b2) + (StringTool.isEmpty(this.f38678d) ? 0L : Long.parseLong(c8010e2M42900a.m42902b(this.f38678d).m42858b()));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m42885c() {
        this.f38680f.m42840a(this.f38676b, this.f38675a);
        this.f38680f.m42840a(this.f38677c, this.f38675a);
        if (StringTool.isEmpty(this.f38678d)) {
            return;
        }
        this.f38680f.m42840a(this.f38678d, this.f38675a);
    }

    /* JADX INFO: renamed from: a */
    public Set<String> m42880a() {
        HashSet hashSet = new HashSet();
        C8010e2 c8010e2M42900a = C8010e2.m42900a();
        C7996c2 c7996c2M42902b = c8010e2M42900a.m42902b(this.f38676b);
        C7996c2 c7996c2M42902b2 = c8010e2M42900a.m42902b(this.f38677c);
        String strM42855a = c7996c2M42902b.m42855a();
        String strM42855a2 = c7996c2M42902b2.m42855a();
        hashSet.add(strM42855a);
        hashSet.add(strM42855a2);
        if (!StringTool.isEmpty(this.f38678d)) {
            hashSet.add(c8010e2M42900a.m42902b(this.f38678d).m42855a());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public void m42881a(DownloadHandler downloadHandler) {
        boolean zIsSetEmpty = DataTool.isSetEmpty(this.f38681g);
        LoggerProxy.m42870d("ModelFlyweight", "unregisterListener 1isEmpty=" + zIsSetEmpty);
        if (zIsSetEmpty) {
            return;
        }
        this.f38681g.remove(downloadHandler);
        boolean zIsSetEmpty2 = DataTool.isSetEmpty(this.f38681g);
        LoggerProxy.m42870d("ModelFlyweight", "unregisterListener 2isEmpty=" + zIsSetEmpty2);
        if (zIsSetEmpty2) {
            m42885c();
            return;
        }
        Iterator<DownloadHandler> it = this.f38681g.iterator();
        while (it.hasNext()) {
            LoggerProxy.m42870d("ModelFlyweight", "unregisterListener item=" + it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42882a(ModelBags modelBags, C8009e1 c8009e1) {
        c8009e1.f38751d.lock();
        try {
            new C8051k1(c8009e1.f38749b.getWritableDatabase(), new C8030h1(modelBags)).m42968a();
            c8009e1.f38751d.unlock();
            m42883a(c8009e1);
        } catch (Throwable th2) {
            c8009e1.f38751d.unlock();
            throw th2;
        }
    }
}
