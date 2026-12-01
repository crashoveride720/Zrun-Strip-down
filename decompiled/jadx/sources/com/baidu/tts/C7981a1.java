package com.baidu.tts;

import android.util.Log;
import com.baidu.tts.tools.ResourceTools;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.tts.a1 */
/* JADX INFO: loaded from: classes3.dex */
public class C7981a1 extends AbstractC8115v0 {

    /* JADX INFO: renamed from: b */
    public String f38503b;

    /* JADX INFO: renamed from: c */
    public String f38504c;

    /* JADX INFO: renamed from: d */
    public SimpleDateFormat f38505d;

    /* JADX INFO: renamed from: e */
    public SimpleDateFormat f38506e;

    public C7981a1(C7988b1 c7988b1) {
        super(c7988b1);
        this.f38503b = ResourceTools.getAppExtDir() + "log/";
        this.f38504c = "bdtts";
        this.f38505d = new SimpleDateFormat("yyyy_MM_dd");
        this.f38506e = new SimpleDateFormat("MM-dd_HH-mm-ss_SSS");
    }

    @Override // com.baidu.tts.AbstractC8115v0
    /* JADX INFO: renamed from: a */
    public int mo42837a(C8129x0 c8129x0) {
        if (c8129x0 == null) {
            Log.e("StorageLoggerCloseState", "invalid params!");
            return -1;
        }
        String str = this.f38503b + this.f38505d.format(new Date());
        String str2 = this.f38504c;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, String.format("%s_%s.log", str2, this.f38506e.format(new Date())));
        Log.w("StorageLoggerCloseState", "new log file=" + file2.getName());
        C7988b1 c7988b1 = this.f39291a;
        c7988b1.f38536a = file2;
        C7995c1 c7995c1 = c7988b1.f38539d;
        c7988b1.f38537b = c7995c1;
        return c7995c1.mo42837a(c8129x0);
    }
}
