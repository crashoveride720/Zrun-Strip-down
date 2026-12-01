package com.jieli.watchtool.util;

import android.content.Context;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: loaded from: classes4.dex */
public class WLog extends JL_Log {
    public static void configureLog(Context context, boolean z10, boolean z11) {
        JL_Log.setTagPrefix("health");
        JL_Log.configureLog(context, z10, z11);
        com.jieli.bluetooth_connect.util.JL_Log.setLog(z10);
        com.jieli.jl_bt_ota.util.JL_Log.setLog(z10);
        if (z11) {
            com.jieli.bluetooth_connect.util.JL_Log.setLogOutput(new com.jieli.bluetooth_connect.util.JL_Log.ILogOutput() { // from class: ci.a
                @Override // com.jieli.bluetooth_connect.util.JL_Log.ILogOutput
                public final void output(String str) {
                    JL_Log.addLogOutput(str);
                }
            });
            com.jieli.jl_bt_ota.util.JL_Log.setLogOutput(new com.jieli.jl_bt_ota.util.JL_Log.ILogOutput() { // from class: ci.b
                @Override // com.jieli.jl_bt_ota.util.JL_Log.ILogOutput
                public final void output(String str) {
                    JL_Log.addLogOutput(str);
                }
            });
        } else {
            com.jieli.bluetooth_connect.util.JL_Log.setLogOutput(null);
            com.jieli.jl_bt_ota.util.JL_Log.setLogOutput(null);
        }
    }
}
