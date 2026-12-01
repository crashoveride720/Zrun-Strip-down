package com.baidu.p055ar.lua;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface LuaMsgListener {
    List<String> getMsgKeyListened();

    void onLuaMessage(HashMap<String, Object> map);
}
