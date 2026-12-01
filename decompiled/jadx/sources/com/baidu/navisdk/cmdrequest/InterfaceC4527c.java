package com.baidu.navisdk.cmdrequest;

import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralFunc;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostDataFunc;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc;

/* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.c */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4527c {

    @InterfaceC4533d(CmdGeneralFunc.class)
    public static final String K_COMMAND_KEY_GENERAL_FUNC = "cmd.general.func";

    @InterfaceC4533d(CmdGeneralHttpPostDataFunc.class)
    public static final String K_COMMAND_KEY_GENERAL_HTTPPOST_DATA_FUNC = "cmd.general.http.post.data.func";

    @InterfaceC4533d(CmdGeneralHttpPostFunc.class)
    public static final String K_COMMAND_KEY_GENERAL_HTTPPOST_FUNC = "cmd.general.http.post.func";

    @InterfaceC4533d(CmdGeneralHttpRequestFunc.class)
    public static final String K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC = "cmd.general.httprequest.func";
}
