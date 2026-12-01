package com.zijun.zrun.p266ui.main;

import com.blankj.utilcode.util.C8191c;
import com.zijun.zrun.R;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p034bl.C1637f;
import p765yn.C20803r;
import pk.EnumC17471d;

/* JADX INFO: renamed from: com.zijun.zrun.ui.main.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12739a extends C1637f {
    /* JADX INFO: renamed from: R */
    public final List<DeviceListActivity.C12725a> m68916R() {
        C15526s.m79938b(C8191c.m43374c().getLanguage(), "zh");
        return C20803r.m97728o(new DeviceListActivity.C12725a(EnumC17471d.WATCH, R.string.device_type_smart_watch, R.string.device_desc_smart_watch, null, null, R.mipmap.device_watch_default_icon, null, 88, null), new DeviceListActivity.C12725a(EnumC17471d.ALARM_CLOCK, R.string.device_type_smart_alarm_clock, R.string.device_desc_smart_alarm_clock, null, null, R.mipmap.device_audio_default_icon, null, 88, null), new DeviceListActivity.C12725a(EnumC17471d.BAJI, R.string.device_type_cyber_badge, R.string.device_desc_cyber_badge, null, null, R.mipmap.device_badge_img, null, 88, null));
    }
}
