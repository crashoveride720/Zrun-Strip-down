package com.baidu.navisdk.util.drivertool;

import com.baidu.navisdk.util.http.C7326b;
import java.text.SimpleDateFormat;

/* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7316c {

    /* JADX INFO: renamed from: a */
    public static SimpleDateFormat f34938a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: b */
    public static final String f34939b = C7326b.m38528d().m38530a() + "appnavi.baidu.com/naviServerAdmin/getdttasklist";

    /* JADX INFO: renamed from: c */
    public static final String f34940c = C7326b.m38528d().m38530a() + "appnavi.baidu.com/naviServerAdmin/getdtrouteid";

    /* JADX INFO: renamed from: d */
    public static final String f34941d = C7326b.m38528d().m38530a() + "appnavi.baidu.com/naviServerAdmin/getdtproblemid";

    /* JADX INFO: renamed from: e */
    public static final String f34942e = C7326b.m38528d().m38530a() + "appnavi.baidu.com/naviServerAdmin/getdttaskdetailconfig";

    /* JADX INFO: renamed from: f */
    public static final String f34943f = C7326b.m38528d().m38530a() + "appnavi.baidu.com/naviServerAdmin/submitdtrouteproblem";

    /* JADX INFO: renamed from: g */
    public static final String[] f34944g = {"-  -  -  -  -  -  -  -  -  -  -  -  -  -  -", "客户端", "路线", "路况", "图像", "数据", "定位", "诱导"};

    /* JADX INFO: renamed from: h */
    public static final String[] f34945h = {"-  -  -  -  -  -  -  -  -  -  -  -  -  -  -", "发现问题", "解决中", "延期", "非问题", "暂时无法解决", "已解决"};
}
