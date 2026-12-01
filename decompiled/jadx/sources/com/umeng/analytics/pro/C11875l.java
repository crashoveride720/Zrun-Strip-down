package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMLogUtils;

/* JADX INFO: renamed from: com.umeng.analytics.pro.l */
/* JADX INFO: loaded from: classes3.dex */
public class C11875l {

    /* JADX INFO: renamed from: A */
    public static final String f67561A = "MobclickAgent.setSecret方法参数secretkey不能为null，也不能为空字符串。|secretkey参数必须是非空 字符串。";

    /* JADX INFO: renamed from: B */
    public static final String f67562B = "统计SDK常见问题索引贴 详见链接 http://developer.umeng.com/docs/66650/cate/66650";

    /* JADX INFO: renamed from: H */
    public static final String f67568H = "检测到进入页面生命周期时尚未完成SDK初始化，请检查是否未在Application.onCreate函数中执行SDK初始化函数。";

    /* JADX INFO: renamed from: N */
    public static final String f67574N = "MobclickAgent.onDeepLinkReceived方法Context参数不能为null。|参数Context需要指定ApplicationContext值。";

    /* JADX INFO: renamed from: O */
    public static final String f67575O = "MobclickAgent.onDeepLinkReceived方法link参数不能为null，也不能为空字符串。|参数link必须为非空字符串。";

    /* JADX INFO: renamed from: P */
    public static final String f67576P = "MobclickAgent.onDeepLinkReceived方法link参数长度超过限制。|参数link长度不能超过1024字符。";

    /* JADX INFO: renamed from: ar */
    public static final String f67605ar = "请在Application.onCreate函数中使用UMConfigure.preInit函数初始化友盟sdk";

    /* JADX INFO: renamed from: z */
    public static final String f67630z = "MobclickAgent.setSecret方法参数context不能为null|参数Context需要指定ApplicationContext值。";

    /* JADX INFO: renamed from: a */
    public static final String f67587a = "事件属性集合参数为空|onEvent接口必须传入非空的属性集合。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: b */
    public static final String f67606b = "事件ID和保留字冲突|onEvent接口传入的事件ID不能和保留字冲突。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: c */
    public static final String f67607c = "事件ID为null或者为空字符串|onEvent接口传入的事件ID不能为null，也不能为空字符串。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: d */
    public static final String f67608d = "事件属性集合map没有加入K-V值|事件属性集合参数map必须添加K-V值。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: e */
    public static final String f67609e = "事件属性集合map中key值和保留字冲突|事件属性集合map中key值不能和保留字冲突。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: f */
    public static final String f67610f = "事件ID为null或者长度超过限制|事件ID不能为null、空串，且长度不能超过128个字符。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: g */
    public static final String f67611g = "事件属性集合参数为空或者事件属性集合map没有加入K-V值|事件属性集合参数map必须添加K-V值。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: h */
    public static final String f67612h = "事件属性集合map中key非法|事件属性集合参数map中key不能为非法的。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: i */
    public static final String f67613i = "事件属性集合map中value为null|事件属性集合参数map中value不能为null。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: j */
    public static final String f67614j = "事件属性集合map中value长度超过限制|事件属性集合参数map中value如果为字符串时，其长度不能超过256个字符。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: k */
    public static final String f67615k = "事件标签为null或者为空字符串|onEvent接口传入的事件标签不能为null，也不能为空字符串。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: l */
    public static final String f67616l = "事件ID为null或者长度超过限制，或事件标签长度超过限制|事件ID不能为null、空串，且长度不能超过128个字符。事件标签长度不能超过256个字符。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: m */
    public static final String f67617m = "事件ID和保留字冲突|onEvent接口传入的事件ID不能和保留字冲突。详见问题链接 " + UMLogUtils.makeUrl("66946");

    /* JADX INFO: renamed from: n */
    public static final String f67618n = "MobclickAgent.onResume接口参数不能为null|MobclickAgent.onResume接口参数应该传入当前Activity的上下文。详见问题链接 " + UMLogUtils.makeUrl("66948");

    /* JADX INFO: renamed from: o */
    public static final String f67619o = "MobclickAgent.onResume接口参数不是Activity的上下文|MobclickAgent.onResume接口参数应该传入当前Activity的上下文。详见问题链接 " + UMLogUtils.makeUrl("66948");

    /* JADX INFO: renamed from: p */
    public static final String f67620p = "MobclickAgent.onPause接口参数不能为null|MobclickAgent.onPause接口参数应该传入当前Activity的上下文。详见问题链接 " + UMLogUtils.makeUrl("66948");

    /* JADX INFO: renamed from: q */
    public static final String f67621q = "MobclickAgent.onPause接口参数不是Activity的上下文|MobclickAgent.onPause接口参数应该传入当前Activity的上下文。详见问题链接 " + UMLogUtils.makeUrl("66948");

    /* JADX INFO: renamed from: r */
    public static final String f67622r = "@ 遗漏了Mobclick.onResume函数调用|每个Activity的onResume中都必须调用MobclickAgent.onResume。详见问题链接 " + UMLogUtils.makeUrl("66948");

    /* JADX INFO: renamed from: s */
    public static final String f67623s = "@ 遗漏了Mobclick.onPaused函数调用|每个Activity的onPaused中都必须调用MobclickAgent.onPaused。详见问题链接 " + UMLogUtils.makeUrl("66948");

    /* JADX INFO: renamed from: t */
    public static final String f67624t = "MobclickAgent.onProfileSignIn接口参数 账号ID 不能为null|账号ID不能为空。详见问题链接 " + UMLogUtils.makeUrl("66951");

    /* JADX INFO: renamed from: u */
    public static final String f67625u = "MobclickAgent.onProfileSignIn接口参数 账号ID 长度超过限制|账号ID 长度不能超过64个字符。详见问题链接 " + UMLogUtils.makeUrl("66951");

    /* JADX INFO: renamed from: v */
    public static final String f67626v = "MobclickAgent.onProfileSignIn接口参数 账号来源 长度超过限制|账号来源 长度不能超过32个字符。详见问题链接 " + UMLogUtils.makeUrl("66951");

    /* JADX INFO: renamed from: w */
    public static final String f67627w = "MobclickAgent.reportError方法参数context不能为null|参数Context需要指定ApplicationContext值。详见问题链接 " + UMLogUtils.makeUrl("66971");

    /* JADX INFO: renamed from: x */
    public static final String f67628x = "MobclickAgent.reportError方法参数error不能为null，也不能为空字符串。|error参数必须是非空字符串。详见问题链接 " + UMLogUtils.makeUrl("66971");

    /* JADX INFO: renamed from: y */
    public static final String f67629y = "MobclickAgent.reportError方法 Context和Throwable参数都不能为空。|参数Context需要指定ApplicationContext值，Throwable参数传入捕获到的异常对象。详见问题链接 " + UMLogUtils.makeUrl("66971");

    /* JADX INFO: renamed from: C */
    public static final String f67563C = "MobclickAgent.onPageStart方法参数不能为null，也不能为空字符串。|参数viewName必须为非空字符串。详见链接 " + UMLogUtils.makeUrl("66975");

    /* JADX INFO: renamed from: D */
    public static final String f67564D = "MobclickAgent.onPageEnd方法参数不能为null，也不能为空字符串。|参数viewName必须为非空 字符串。详见链接 " + UMLogUtils.makeUrl("66975");

    /* JADX INFO: renamed from: E */
    public static final String f67565E = "对于页面@，onPageStart和onPageEnd调用对的参数不一致。|对于同一个页面，请先调用onPageStart，再调用onPageEnd。详见链接 " + UMLogUtils.makeUrl("66975");

    /* JADX INFO: renamed from: F */
    public static final String f67566F = "对于页面@，请确保先依序成对调用onPageStart，onPageEnd接口，再调用onPageStart接口对其它页面进行统计。|对于任意一个页面，必须依序成对调用onPageStart以及onPageEnd，不能有遗漏。详见链接 " + UMLogUtils.makeUrl("66975");

    /* JADX INFO: renamed from: G */
    public static final String f67567G = "对于页面@，请检查是否遗漏onPageStart接口调用。|对于任意一个页面，必须依序成对调用onPageStart以及onPageEnd，不能有遗漏。详见链接 " + UMLogUtils.makeUrl("66975");

    /* JADX INFO: renamed from: I */
    public static final String f67569I = "当前发送策略为：启动时发送。详见链接 " + UMLogUtils.makeUrl("66976");

    /* JADX INFO: renamed from: J */
    public static final String f67570J = "当前发送策略为: 间隔发送。间隔时间为：@秒。详见链接 " + UMLogUtils.makeUrl("66976");

    /* JADX INFO: renamed from: K */
    public static final String f67571K = "当前发送策略为: 集成测试。但是SDK未切换到调试模式，所以后台设置未生效。|如想切换到集成测试发送策略，请调用UMConfigure.setLogEnabled(true)将SDK切换到调试模式。详见链接 " + UMLogUtils.makeUrl("66976");

    /* JADX INFO: renamed from: L */
    public static final String f67572L = "当前发送策略为：集成测试。详见链接 " + UMLogUtils.makeUrl("66976");

    /* JADX INFO: renamed from: M */
    public static final String f67573M = "当前发送策略为: 准实时发送。间隔时间为：@秒。详见链接 " + UMLogUtils.makeUrl("66976");

    /* JADX INFO: renamed from: Q */
    public static final String f67577Q = "发送数据时发生java.net.UnknownHostException异常|友盟后端对设备端证书验证失败。请确保设备端没有运行抓包代理类程序。详见链接 " + UMLogUtils.makeUrl("66978");

    /* JADX INFO: renamed from: R */
    public static final String f67578R = "发送数据时发生javax.net.sslHandshakeException异常|导致友盟后端域名解析失败。请检查系统DNS服务器配置是否正确。详见链接 " + UMLogUtils.makeUrl("66978");

    /* JADX INFO: renamed from: S */
    public static final String f67579S = "track接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: T */
    public static final String f67580T = "registerSuperProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: U */
    public static final String f67581U = "unregisterSuperProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: V */
    public static final String f67582V = "getSuperProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接: " + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: W */
    public static final String f67583W = "getSuperProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: X */
    public static final String f67584X = "clearSuperProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: Y */
    public static final String f67585Y = "setFirstLaunchEvent接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: Z */
    public static final String f67586Z = "registerPreProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: aa */
    public static final String f67588aa = "unregisterPreProperty接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: ab */
    public static final String f67589ab = "clearPreProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: ac */
    public static final String f67590ac = "getPreProperties接口调用非法。|当前处于非DPLUS场景中，不能使用DPLUS相关接口，详见问题连接：" + UMLogUtils.makeUrl("67310");

    /* JADX INFO: renamed from: ad */
    public static final String f67591ad = "eventName为空，请检查|eventName参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67311");

    /* JADX INFO: renamed from: ae */
    public static final String f67592ae = "请注意：map为空|track接口的参数说明，详见问题连接：" + UMLogUtils.makeUrl("67311");

    /* JADX INFO: renamed from: af */
    public static final String f67593af = "context参数为空｜context参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67312");

    /* JADX INFO: renamed from: ag */
    public static final String f67594ag = "propertyName参数或propertyValue参数为空｜propertyName、propertyValue参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67312");

    /* JADX INFO: renamed from: ah */
    public static final String f67595ah = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67313");

    /* JADX INFO: renamed from: ai */
    public static final String f67596ai = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67316");

    /* JADX INFO: renamed from: aj */
    public static final String f67597aj = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67318");

    /* JADX INFO: renamed from: ak */
    public static final String f67598ak = "trackID参数为空|trackID参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67318");

    /* JADX INFO: renamed from: al */
    public static final String f67599al = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67319");

    /* JADX INFO: renamed from: am */
    public static final String f67600am = "propertics参数为空|propertics参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67319");

    /* JADX INFO: renamed from: an */
    public static final String f67601an = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67320");

    /* JADX INFO: renamed from: ao */
    public static final String f67602ao = "未匹配到您传入的property参数|property参数不能匹配，" + UMLogUtils.makeUrl("67320");

    /* JADX INFO: renamed from: ap */
    public static final String f67603ap = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67321");

    /* JADX INFO: renamed from: aq */
    public static final String f67604aq = "context参数为空|context参数不能为空，详见问题连接：" + UMLogUtils.makeUrl("67322");
}
