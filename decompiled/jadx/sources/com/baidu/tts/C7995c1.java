package com.baidu.tts;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.tts.c1 */
/* JADX INFO: loaded from: classes3.dex */
public class C7995c1 extends AbstractC8115v0 {

    /* JADX INFO: renamed from: b */
    public Date f38561b;

    /* JADX INFO: renamed from: c */
    public SimpleDateFormat f38562c;

    /* JADX INFO: renamed from: d */
    public final String f38563d;

    public C7995c1(C7988b1 c7988b1) {
        super(c7988b1);
        this.f38563d = System.getProperty("line.separator");
        this.f38561b = new Date();
        this.f38562c = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss.SSS");
    }

    @Override // com.baidu.tts.AbstractC8115v0
    /* JADX INFO: renamed from: a */
    public int mo42837a(C8129x0 c8129x0) {
        IOException e10;
        FileWriter fileWriter;
        if (c8129x0 == null) {
            Log.e("StorageLoggerOpenState", "invalid params!");
            return -1;
        }
        File file = this.f39291a.f38536a;
        if (file == null) {
            Log.e("StorageLoggerOpenState", "logfile null!");
            return -2;
        }
        if (file.length() >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            Log.w("StorageLoggerOpenState", "write new log file");
            C7988b1 c7988b1 = this.f39291a;
            C7981a1 c7981a1 = c7988b1.f38538c;
            c7988b1.f38537b = c7981a1;
            return c7981a1.mo42837a(c8129x0);
        }
        StringBuilder sb2 = new StringBuilder();
        this.f38561b.setTime(c8129x0.f39320d);
        sb2.append(this.f38562c.format(this.f38561b));
        sb2.append("---");
        sb2.append(c8129x0.f39318b);
        sb2.append("---");
        sb2.append(c8129x0.f39319c);
        sb2.append(this.f38563d);
        try {
            fileWriter = new FileWriter(this.f39291a.f38536a, true);
            try {
                fileWriter.append((CharSequence) sb2.toString());
                fileWriter.flush();
                fileWriter.close();
                return 0;
            } catch (IOException e11) {
                e10 = e11;
                Log.e("StorageLoggerOpenState", "log write exception! e=" + e10.getMessage());
                e10.printStackTrace();
                if (fileWriter == null) {
                    return -3;
                }
                try {
                    fileWriter.flush();
                    fileWriter.close();
                    return -3;
                } catch (IOException e12) {
                    Log.e("StorageLoggerOpenState", "log flush exception! e=" + e12.getMessage());
                    return -3;
                }
            }
        } catch (IOException e13) {
            e10 = e13;
            fileWriter = null;
        }
    }
}
