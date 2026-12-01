package com.baidu.platform.comapi.wnplatform.p222o;

import android.content.Context;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.MapLanguage;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.o.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7846a {

    /* JADX INFO: renamed from: a */
    protected Context f38238a;

    /* JADX INFO: renamed from: b */
    protected MapLanguage f38239b;

    public AbstractC7846a(Context context, MapLanguage mapLanguage) {
        this.f38238a = context;
        this.f38239b = mapLanguage;
    }

    /* JADX INFO: renamed from: A */
    public int m42253A() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_gps_weak_en : C3594R.string.sdk_gps_weak;
    }

    /* JADX INFO: renamed from: B */
    public int m42254B() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_location_en : C3594R.string.sdk_location;
    }

    /* JADX INFO: renamed from: C */
    public int m42255C() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_map_en : C3594R.string.sdk_map;
    }

    /* JADX INFO: renamed from: D */
    public int m42256D() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_nav_arrive_auto_exit_en : C3594R.string.wsdk_string_rg_nav_arrive_auto_exit;
    }

    /* JADX INFO: renamed from: E */
    public int m42257E() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_current_network_is_abnormal_please_try_again_later_en : C3594R.string.sdk_current_network_is_abnormal_please_try_again_later;
    }

    /* JADX INFO: renamed from: F */
    public int m42258F() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_next_page_en : C3594R.string.sdk_next_page;
    }

    /* JADX INFO: renamed from: G */
    public int m42259G() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_periphery_en : C3594R.string.sdk_periphery;
    }

    /* JADX INFO: renamed from: H */
    public int m42260H() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_quit_en : C3594R.string.sdk_quit;
    }

    /* JADX INFO: renamed from: I */
    public int m42261I() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_re_planning_the_route_en : C3594R.string.sdk_re_planning_the_route;
    }

    /* JADX INFO: renamed from: J */
    public int m42262J() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_remaining_distance_en : C3594R.string.sdk_remaining_distance;
    }

    /* JADX INFO: renamed from: K */
    public int m42263K() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_remaining_throughout_the_process_en : C3594R.string.sdk_remaining_throughout_the_process;
    }

    /* JADX INFO: renamed from: L */
    public int m42264L() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_remaining_time_en : C3594R.string.sdk_remaining_time;
    }

    /* JADX INFO: renamed from: M */
    public int m42265M() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_alert_setting_en : C3594R.string.wsdk_string_rg_alert_setting;
    }

    /* JADX INFO: renamed from: N */
    public int m42266N() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.drawable.icon_start_en : C3594R.drawable.icon_start_walk;
    }

    /* JADX INFO: renamed from: O */
    public int m42267O() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_sure_en : C3594R.string.wsdk_string_rg_sure;
    }

    /* JADX INFO: renamed from: P */
    public int m42268P() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_system_version_en : C3594R.string.sdk_system_version;
    }

    /* JADX INFO: renamed from: Q */
    public int m42269Q() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_system_version_android_en : C3594R.string.sdk_system_version_android;
    }

    /* JADX INFO: renamed from: R */
    public int m42270R() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_system_version_ios_en : C3594R.string.sdk_system_version_ios;
    }

    /* JADX INFO: renamed from: S */
    public int m42271S() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_nav_title_tip_en : C3594R.string.wsdk_string_rg_nav_title_tip;
    }

    /* JADX INFO: renamed from: T */
    public int m42272T() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_top_speed_en : C3594R.string.sdk_top_speed;
    }

    /* JADX INFO: renamed from: U */
    public int m42273U() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_open_gps_en : C3594R.string.wsdk_string_rg_open_gps;
    }

    /* JADX INFO: renamed from: V */
    public int m42274V() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_view_overview_en : C3594R.string.sdk_view_overview;
    }

    /* JADX INFO: renamed from: W */
    public int m42275W() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.drawable.wsdk_drawable_rg_ic_north_walk_bike2d_en : C3594R.drawable.wsdk_drawable_rg_ic_north_walk_bike2d;
    }

    /* JADX INFO: renamed from: X */
    public int m42276X() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.drawable.wsdk_drawable_rg_ic_walk_bike3d_new_en : C3594R.drawable.wsdk_drawable_rg_ic_walk_bike3d_new;
    }

    /* JADX INFO: renamed from: Y */
    public int m42277Y() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_weak_satellite_signal_en : C3594R.string.sdk_weak_satellite_signal;
    }

    /* JADX INFO: renamed from: Z */
    public int m42278Z() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_yaw_planning_en : C3594R.string.sdk_yaw_planning;
    }

    /* JADX INFO: renamed from: a */
    public int m42279a() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_accumulated_climb_en : C3594R.string.sdk_accumulated_climb;
    }

    /* JADX INFO: renamed from: a0 */
    public int m42280a0() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_yaw_planning_success_en : C3594R.string.sdk_yaw_planning_success;
    }

    /* JADX INFO: renamed from: b */
    public int m42281b() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_after_en : C3594R.string.sdk_after;
    }

    /* JADX INFO: renamed from: c */
    public int m42282c() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_already_yaw_en : C3594R.string.sdk_already_yaw;
    }

    /* JADX INFO: renamed from: d */
    public int m42283d() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_android_so_en : C3594R.string.sdk_android_so;
    }

    /* JADX INFO: renamed from: e */
    public int m42284e() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_application_version_en : C3594R.string.sdk_application_version;
    }

    /* JADX INFO: renamed from: f */
    public int m42285f() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_application_version_android_en : C3594R.string.sdk_application_version_android;
    }

    /* JADX INFO: renamed from: g */
    public int m42286g() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_application_version_ios_en : C3594R.string.sdk_application_version_ios;
    }

    /* JADX INFO: renamed from: h */
    public int m42287h() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_average_velocity_en : C3594R.string.sdk_average_velocity;
    }

    /* JADX INFO: renamed from: i */
    public int m42288i() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_nav_dialog_cancel_en : C3594R.string.wsdk_string_rg_nav_dialog_cancel;
    }

    /* JADX INFO: renamed from: j */
    public int m42289j() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_nav_gps_exit_en : C3594R.string.wsdk_string_rg_nav_gps_exit;
    }

    /* JADX INFO: renamed from: k */
    public int m42290k() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_continue_cur_navigation_en : C3594R.string.sdk_continue_cur_navigation;
    }

    /* JADX INFO: renamed from: l */
    public int m42291l() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_current_altitude_en : C3594R.string.sdk_current_altitude;
    }

    /* JADX INFO: renamed from: m */
    public int m42292m() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_current_speed_en : C3594R.string.sdk_current_speed;
    }

    /* JADX INFO: renamed from: n */
    public int m42293n() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_currently_located_en : C3594R.string.sdk_currently_located;
    }

    /* JADX INFO: renamed from: o */
    public int m42294o() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_destination_en : C3594R.string.sdk_destination;
    }

    /* JADX INFO: renamed from: p */
    public int m42295p() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_faraway_en : C3594R.string.wsdk_string_rg_faraway;
    }

    /* JADX INFO: renamed from: q */
    public int m42296q() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_download_failed_please_try_again_later_en : C3594R.string.sdk_download_failed_please_try_again_later;
    }

    /* JADX INFO: renamed from: r */
    public int m42297r() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_equipment_requirements_en : C3594R.string.sdk_equipment_requirements;
    }

    /* JADX INFO: renamed from: s */
    public int m42298s() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_equipment_requirements_android_en : C3594R.string.sdk_equipment_requirements_android;
    }

    /* JADX INFO: renamed from: t */
    public int m42299t() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_equipment_requirements_ios_en : C3594R.string.sdk_equipment_requirements_ios;
    }

    /* JADX INFO: renamed from: u */
    public int m42300u() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_experience_now_en : C3594R.string.sdk_experience_now;
    }

    /* JADX INFO: renamed from: v */
    public int m42301v() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_no_gps_en : C3594R.string.wsdk_string_rg_no_gps;
    }

    /* JADX INFO: renamed from: w */
    public int m42302w() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_front_en : C3594R.string.sdk_front;
    }

    /* JADX INFO: renamed from: x */
    public MapLanguage m42303x() {
        return this.f38239b;
    }

    /* JADX INFO: renamed from: y */
    public int m42304y() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.wsdk_string_rg_gps_not_open_and_set_en : C3594R.string.wsdk_string_rg_gps_not_open_and_set;
    }

    /* JADX INFO: renamed from: z */
    public int m42305z() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_gps_signal_weak_en : C3594R.string.sdk_gps_signal_weak;
    }
}
