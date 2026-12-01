package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.lua.LuaMsgListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.fu */
/* JADX INFO: loaded from: classes.dex */
public class C3142fu implements InterfaceC3141ft {
    private Context mContext;

    /* JADX INFO: renamed from: tJ */
    private List<LuaMsgListener> f14927tJ = Collections.synchronizedList(new ArrayList());

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0030 A[Catch: all -> 0x0025, TryCatch #1 {, blocks: (B:5:0x0004, B:7:0x000e, B:9:0x0016, B:18:0x0030, B:19:0x003a, B:24:0x0042, B:26:0x004a, B:29:0x0055, B:33:0x005d, B:35:0x0063, B:37:0x006f, B:39:0x0075, B:14:0x0028), top: B:48:0x0004, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a A[Catch: all -> 0x0025, TryCatch #1 {, blocks: (B:5:0x0004, B:7:0x000e, B:9:0x0016, B:18:0x0030, B:19:0x003a, B:24:0x0042, B:26:0x004a, B:29:0x0055, B:33:0x005d, B:35:0x0063, B:37:0x006f, B:39:0x0075, B:14:0x0028), top: B:48:0x0004, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[Catch: all -> 0x0025, TryCatch #1 {, blocks: (B:5:0x0004, B:7:0x000e, B:9:0x0016, B:18:0x0030, B:19:0x003a, B:24:0x0042, B:26:0x004a, B:29:0x0055, B:33:0x005d, B:35:0x0063, B:37:0x006f, B:39:0x0075, B:14:0x0028), top: B:48:0x0004, inners: #0 }] */
    @Override // com.baidu.p055ar.InterfaceC3141ft
    /* JADX INFO: renamed from: a */
    public synchronized void mo13283a(int i10, int i11, HashMap<String, Object> map) {
        int i12;
        int i13;
        LuaMsgListener luaMsgListener;
        List<String> msgKeyListened;
        int i14;
        String str;
        if (map == null) {
            i12 = 0;
            if (i12 == 9001) {
                new C3144fw(this.mContext).m13758l(map);
            }
            if (this.f14927tJ != null) {
                for (i13 = 0; i13 < this.f14927tJ.size(); i13++) {
                    luaMsgListener = this.f14927tJ.get(i13);
                    if (luaMsgListener != null) {
                        for (i14 = 0; i14 < msgKeyListened.size(); i14++) {
                            str = msgKeyListened.get(i14);
                            if (TextUtils.isEmpty(str)) {
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        try {
            if (map.entrySet().size() <= 0 || !map.containsKey("id")) {
                i12 = 0;
            } else {
                i12 = Integer.parseInt(map.get("id").toString());
            }
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
        if (i12 == 9001) {
            new C3144fw(this.mContext).m13758l(map);
        }
        if (this.f14927tJ != null && map != null) {
            while (i13 < this.f14927tJ.size()) {
                luaMsgListener = this.f14927tJ.get(i13);
                if (luaMsgListener != null && (msgKeyListened = luaMsgListener.getMsgKeyListened()) != null) {
                    while (i14 < msgKeyListened.size()) {
                        str = msgKeyListened.get(i14);
                        if (TextUtils.isEmpty(str) && map.get(str) != null) {
                            luaMsgListener.onLuaMessage(map);
                        }
                    }
                }
            }
            return;
        }
        return;
        throw th;
    }

    public synchronized boolean addLuaMsgListener(LuaMsgListener luaMsgListener) {
        List<LuaMsgListener> list = this.f14927tJ;
        if (list == null) {
            return false;
        }
        for (LuaMsgListener luaMsgListener2 : list) {
            if (luaMsgListener2 != null && luaMsgListener2.equals(luaMsgListener)) {
                return false;
            }
        }
        C3264kf.m14459c("LuaMsgBridge", "addLuaMsgListener luaMsgListener = " + luaMsgListener.hashCode());
        return this.f14927tJ.add(luaMsgListener);
    }

    public synchronized void destroy() {
        List<LuaMsgListener> list = this.f14927tJ;
        if (list != null) {
            list.clear();
            this.f14927tJ = null;
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3141ft
    /* JADX INFO: renamed from: q */
    public List<Integer> mo13284q() {
        return Arrays.asList(1901);
    }

    public synchronized boolean removeLuaMsgListener(LuaMsgListener luaMsgListener) {
        List<LuaMsgListener> list = this.f14927tJ;
        if (list == null) {
            return false;
        }
        for (LuaMsgListener luaMsgListener2 : list) {
            if (luaMsgListener2 != null && luaMsgListener2.equals(luaMsgListener)) {
                C3264kf.m14459c("LuaMsgBridge", "removeLuaMsgListener luaMsgListener = " + luaMsgListener.hashCode());
                return this.f14927tJ.remove(luaMsgListener2);
            }
        }
        return false;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }
}
