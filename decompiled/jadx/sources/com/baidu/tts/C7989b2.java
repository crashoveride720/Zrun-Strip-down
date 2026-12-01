package com.baidu.tts;

import com.baidu.location.LocationConst;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.MD5;
import com.baidu.tts.tools.StringTool;
import java.io.File;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.baidu.tts.b2 */
/* JADX INFO: loaded from: classes3.dex */
public class C7989b2 {

    /* JADX INFO: renamed from: a */
    public String f38540a;

    /* JADX INFO: renamed from: b */
    public long f38541b;

    /* JADX INFO: renamed from: c */
    public String f38542c;

    /* JADX INFO: renamed from: f */
    public String f38545f;

    /* JADX INFO: renamed from: g */
    public C8116v1 f38546g;

    /* JADX INFO: renamed from: d */
    public volatile int f38543d = 0;

    /* JADX INFO: renamed from: e */
    public volatile int f38544e = 9;

    /* JADX INFO: renamed from: h */
    public CopyOnWriteArraySet<String> f38547h = new CopyOnWriteArraySet<>();

    public C7989b2(String str) {
        this.f38540a = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42850a(C8009e1 c8009e1) {
        C7996c2 c7996c2M42902b = C8010e2.m42900a().m42902b(this.f38545f);
        if (this.f38543d == 0) {
            m42849a(c7996c2M42902b);
            Map<String, String> mapM42899b = c8009e1.m42899b("select * from fsFileInfo where absPath=?", new String[]{this.f38540a});
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            String mapValue = DataTool.getMapValue(mapM42899b, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
            if (StringTool.isEmpty(mapValue)) {
                this.f38544e = 9;
            } else {
                this.f38544e = Integer.parseInt(mapValue);
            }
        } else if (this.f38543d == 8 || this.f38543d == 7) {
            m42849a(c7996c2M42902b);
        }
        if (this.f38543d == 7 && this.f38544e != 7) {
            this.f38544e = 7;
            c8009e1.m42896a(this.f38540a, this.f38544e);
        }
        LoggerProxy.m42870d("FsFileInfoFlyweight", "fileId=" + this.f38545f + "--filestate=" + this.f38543d + "--dbstate=" + this.f38544e);
        return (this.f38543d == 4 || this.f38543d == 5 || this.f38543d == 7) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public int m42849a(C7996c2 c7996c2) {
        File file = new File(this.f38540a);
        if (file.exists()) {
            this.f38541b = file.length();
            if (this.f38541b == Long.parseLong(c7996c2.m42858b())) {
                this.f38542c = MD5.getInstance().getBigFileMd5(file);
                Map<String, String> map = c7996c2.f38565b;
                EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
                if (DataTool.getMapValue(map, "md5").equalsIgnoreCase(this.f38542c)) {
                    this.f38543d = 7;
                } else {
                    this.f38543d = 3;
                }
            } else {
                this.f38543d = 2;
            }
        } else {
            this.f38543d = 1;
        }
        return this.f38543d;
    }
}
