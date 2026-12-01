package com.zijun.zrun;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.AbstractC0890e;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.InterfaceC0891f;
import bm.C1652b;
import bm.C1653b0;
import bm.C1654b1;
import bm.C1655b2;
import bm.C1656b3;
import bm.C1657b4;
import bm.C1658b5;
import bm.C1659b6;
import bm.C1660b7;
import bm.C1661b8;
import bm.C1662b9;
import bm.C1663ba;
import bm.C1664bb;
import bm.C1665bc;
import bm.C1680d;
import bm.C1681d0;
import bm.C1682d1;
import bm.C1683d2;
import bm.C1684d3;
import bm.C1685d4;
import bm.C1686d5;
import bm.C1687d6;
import bm.C1688d7;
import bm.C1689d8;
import bm.C1690d9;
import bm.C1691da;
import bm.C1692db;
import bm.C1693dc;
import bm.C1708f;
import bm.C1709f0;
import bm.C1710f1;
import bm.C1711f2;
import bm.C1712f3;
import bm.C1713f4;
import bm.C1714f5;
import bm.C1715f6;
import bm.C1716f7;
import bm.C1717f8;
import bm.C1718f9;
import bm.C1719fa;
import bm.C1720fb;
import bm.C1721fc;
import bm.C1735gc;
import bm.C1736h;
import bm.C1737h0;
import bm.C1738h1;
import bm.C1739h2;
import bm.C1740h3;
import bm.C1741h4;
import bm.C1742h5;
import bm.C1743h6;
import bm.C1744h7;
import bm.C1745h8;
import bm.C1746h9;
import bm.C1747ha;
import bm.C1748hb;
import bm.C1763ic;
import bm.C1764j;
import bm.C1765j0;
import bm.C1766j1;
import bm.C1767j2;
import bm.C1768j3;
import bm.C1769j4;
import bm.C1770j5;
import bm.C1771j6;
import bm.C1772j7;
import bm.C1773j8;
import bm.C1774j9;
import bm.C1775ja;
import bm.C1776jb;
import bm.C1791kc;
import bm.C1792l;
import bm.C1793l0;
import bm.C1794l1;
import bm.C1795l2;
import bm.C1796l3;
import bm.C1797l4;
import bm.C1798l5;
import bm.C1799l6;
import bm.C1800l7;
import bm.C1801l8;
import bm.C1802l9;
import bm.C1803la;
import bm.C1804lb;
import bm.C1818n;
import bm.C1819n0;
import bm.C1820n1;
import bm.C1821n2;
import bm.C1822n3;
import bm.C1823n4;
import bm.C1824n5;
import bm.C1825n6;
import bm.C1826n7;
import bm.C1827n8;
import bm.C1828n9;
import bm.C1829na;
import bm.C1830nb;
import bm.C1844p;
import bm.C1845p0;
import bm.C1846p1;
import bm.C1847p2;
import bm.C1848p3;
import bm.C1849p4;
import bm.C1850p5;
import bm.C1851p6;
import bm.C1852p7;
import bm.C1853p8;
import bm.C1854p9;
import bm.C1855pa;
import bm.C1856pb;
import bm.C1870r;
import bm.C1871r0;
import bm.C1872r1;
import bm.C1873r2;
import bm.C1874r3;
import bm.C1875r4;
import bm.C1876r5;
import bm.C1877r6;
import bm.C1878r7;
import bm.C1879r8;
import bm.C1880r9;
import bm.C1881ra;
import bm.C1882rb;
import bm.C1896t;
import bm.C1897t0;
import bm.C1898t1;
import bm.C1899t2;
import bm.C1900t3;
import bm.C1901t4;
import bm.C1902t5;
import bm.C1903t6;
import bm.C1904t7;
import bm.C1905t8;
import bm.C1906t9;
import bm.C1907ta;
import bm.C1908tb;
import bm.C1922v;
import bm.C1923v0;
import bm.C1924v1;
import bm.C1925v2;
import bm.C1926v3;
import bm.C1927v4;
import bm.C1928v5;
import bm.C1929v6;
import bm.C1930v7;
import bm.C1931v8;
import bm.C1932v9;
import bm.C1933va;
import bm.C1934vb;
import bm.C1948x;
import bm.C1949x0;
import bm.C1950x1;
import bm.C1951x2;
import bm.C1952x3;
import bm.C1953x4;
import bm.C1954x5;
import bm.C1955x6;
import bm.C1956x7;
import bm.C1957x8;
import bm.C1958x9;
import bm.C1959xa;
import bm.C1960xb;
import bm.C1974z;
import bm.C1975z0;
import bm.C1976z1;
import bm.C1977z2;
import bm.C1978z3;
import bm.C1979z4;
import bm.C1980z5;
import bm.C1981z6;
import bm.C1982z7;
import bm.C1983z8;
import bm.C1984z9;
import bm.C1985za;
import bm.C1986zb;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.C2968b0;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_rcsp.constant.Command;
import com.p259uc.crashsdk.export.ExitType;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import okhttp3.internal.p524ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes5.dex */
public class DataBinderMapperImpl extends AbstractC0890e {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f69525a;

    /* JADX INFO: renamed from: com.zijun.zrun.DataBinderMapperImpl$a */
    public static class C12340a {

        /* JADX INFO: renamed from: a */
        public static final HashMap<String, Integer> f69526a;

        static {
            HashMap<String, Integer> map = new HashMap<>(175);
            f69526a = map;
            map.put("layout/acitivty_bo_details_0", Integer.valueOf(R.layout.acitivty_bo_details));
            map.put("layout/activity_about_0", Integer.valueOf(R.layout.activity_about));
            map.put("layout/activity_add_alarm_clock_0", Integer.valueOf(R.layout.activity_add_alarm_clock));
            map.put("layout/activity_add_contacts_0", Integer.valueOf(R.layout.activity_add_contacts));
            map.put("layout/activity_ai_chat_0", Integer.valueOf(R.layout.activity_ai_chat));
            map.put("layout/activity_ai_creation_0", Integer.valueOf(R.layout.activity_ai_creation));
            map.put("layout/activity_ai_dial_0", Integer.valueOf(R.layout.activity_ai_dial));
            map.put("layout/activity_alarm_clock_0", Integer.valueOf(R.layout.activity_alarm_clock));
            map.put("layout/activity_altitude_0", Integer.valueOf(R.layout.activity_altitude));
            map.put("layout/activity_app_permission_0", Integer.valueOf(R.layout.activity_app_permission));
            map.put("layout/activity_audio_0", Integer.valueOf(R.layout.activity_audio));
            map.put("layout/activity_auto_start_guide_0", Integer.valueOf(R.layout.activity_auto_start_guide));
            map.put("layout/activity_badge_0", Integer.valueOf(R.layout.activity_badge));
            map.put("layout/activity_blood_fat_details_0", Integer.valueOf(R.layout.activity_blood_fat_details));
            map.put("layout/activity_blood_sugar_details_0", Integer.valueOf(R.layout.activity_blood_sugar_details));
            map.put("layout/activity_bp_detail_0", Integer.valueOf(R.layout.activity_bp_detail));
            map.put("layout/activity_camera_0", Integer.valueOf(R.layout.activity_camera));
            map.put("layout/activity_card_0", Integer.valueOf(R.layout.activity_card));
            map.put("layout/activity_card_list_0", Integer.valueOf(R.layout.activity_card_list));
            map.put("layout/activity_card_push_0", Integer.valueOf(R.layout.activity_card_push));
            map.put("layout/activity_connect_0", Integer.valueOf(R.layout.activity_connect));
            map.put("layout/activity_contacts_0", Integer.valueOf(R.layout.activity_contacts));
            map.put("layout/activity_custom_dial_0", Integer.valueOf(R.layout.activity_custom_dial));
            map.put("layout/activity_d_navi_guide_0", Integer.valueOf(R.layout.activity_d_navi_guide));
            map.put("layout/activity_details_data_0", Integer.valueOf(R.layout.activity_details_data));
            map.put("layout/activity_device_list_0", Integer.valueOf(R.layout.activity_device_list));
            map.put("layout/activity_dial_detail_0", Integer.valueOf(R.layout.activity_dial_detail));
            map.put("layout/activity_feedback_0", Integer.valueOf(R.layout.activity_feedback));
            map.put("layout/activity_health_monitor_0", Integer.valueOf(R.layout.activity_health_monitor));
            map.put("layout/activity_heart_rate_detail_0", Integer.valueOf(R.layout.activity_heart_rate_detail));
            map.put("layout/activity_home_badge_0", Integer.valueOf(R.layout.activity_home_badge));
            map.put("layout/activity_info_setting_0", Integer.valueOf(R.layout.activity_info_setting));
            map.put("layout/activity_interpretation_0", Integer.valueOf(R.layout.activity_interpretation));
            map.put("layout/activity_interpretation_details_0", Integer.valueOf(R.layout.activity_interpretation_details));
            map.put("layout/activity_interpretation_history_0", Integer.valueOf(R.layout.activity_interpretation_history));
            map.put("layout/activity_local_music_0", Integer.valueOf(R.layout.activity_local_music));
            map.put("layout/activity_log_setting_0", Integer.valueOf(R.layout.activity_log_setting));
            map.put("layout/activity_main_0", Integer.valueOf(R.layout.activity_main));
            map.put("layout/activity_massive_dial_0", Integer.valueOf(R.layout.activity_massive_dial));
            map.put("layout/activity_massive_dial_more_0", Integer.valueOf(R.layout.activity_massive_dial_more));
            map.put("layout/activity_met_details_0", Integer.valueOf(R.layout.activity_met_details));
            map.put("layout/activity_monitor_setting_0", Integer.valueOf(R.layout.activity_monitor_setting));
            map.put("layout/activity_more_setting_0", Integer.valueOf(R.layout.activity_more_setting));
            map.put("layout/activity_notification_0", Integer.valueOf(R.layout.activity_notification));
            map.put("layout/activity_privacy_policy_0", Integer.valueOf(R.layout.activity_privacy_policy));
            map.put("layout/activity_qrcode_scan_0", Integer.valueOf(R.layout.activity_qrcode_scan));
            map.put("layout/activity_record_list_0", Integer.valueOf(R.layout.activity_record_list));
            map.put("layout/activity_record_summary_0", Integer.valueOf(R.layout.activity_record_summary));
            map.put("layout/activity_remind_setting_0", Integer.valueOf(R.layout.activity_remind_setting));
            map.put("layout/activity_schedule_reminder_0", Integer.valueOf(R.layout.activity_schedule_reminder));
            map.put("layout/activity_schedule_test_0", Integer.valueOf(R.layout.activity_schedule_test));
            map.put("layout/activity_select_ring_0", Integer.valueOf(R.layout.activity_select_ring));
            map.put("layout/activity_sleep_detail_0", Integer.valueOf(R.layout.activity_sleep_detail));
            map.put("layout/activity_smart_remind_0", Integer.valueOf(R.layout.activity_smart_remind));
            map.put("layout/activity_sport_0", Integer.valueOf(R.layout.activity_sport));
            map.put("layout/activity_sport_details_0", Integer.valueOf(R.layout.activity_sport_details));
            map.put("layout/activity_sport_record_details_0", Integer.valueOf(R.layout.activity_sport_record_details));
            map.put("layout/activity_sport_records_0", Integer.valueOf(R.layout.activity_sport_records));
            map.put("layout/activity_sport_setting_0", Integer.valueOf(R.layout.activity_sport_setting));
            map.put("layout/activity_sport_track_list_0", Integer.valueOf(R.layout.activity_sport_track_list));
            map.put("layout/activity_step_details_0", Integer.valueOf(R.layout.activity_step_details));
            map.put("layout/activity_stress_details_0", Integer.valueOf(R.layout.activity_stress_details));
            map.put("layout/activity_temp_details_0", Integer.valueOf(R.layout.activity_temp_details));
            map.put("layout/activity_toolbar_0", Integer.valueOf(R.layout.activity_toolbar));
            map.put("layout/activity_upgrade_0", Integer.valueOf(R.layout.activity_upgrade));
            map.put("layout/activity_uric_acid_details_0", Integer.valueOf(R.layout.activity_uric_acid_details));
            map.put("layout/activity_video_converter_0", Integer.valueOf(R.layout.activity_video_converter));
            map.put("layout/activity_video_dial_0", Integer.valueOf(R.layout.activity_video_dial));
            map.put("layout/activity_video_edit_0", Integer.valueOf(R.layout.activity_video_edit));
            map.put("layout/activity_web_0", Integer.valueOf(R.layout.activity_web));
            map.put("layout/activity_web_view_0", Integer.valueOf(R.layout.activity_web_view));
            map.put("layout/activity_wechat_remind_0", Integer.valueOf(R.layout.activity_wechat_remind));
            map.put("layout/activity_week_repeat_select_0", Integer.valueOf(R.layout.activity_week_repeat_select));
            map.put("layout/activity_welcome_0", Integer.valueOf(R.layout.activity_welcome));
            map.put("layout/activity_whatsapp_remind_0", Integer.valueOf(R.layout.activity_whatsapp_remind));
            map.put("layout/date_picker_layout_0", Integer.valueOf(R.layout.date_picker_layout));
            map.put("layout/fragment_badge_0", Integer.valueOf(R.layout.fragment_badge));
            map.put("layout/fragment_badge_function_0", Integer.valueOf(R.layout.fragment_badge_function));
            map.put("layout/fragment_badge_settings_0", Integer.valueOf(R.layout.fragment_badge_settings));
            map.put("layout/fragment_danmaku_0", Integer.valueOf(R.layout.fragment_danmaku));
            map.put("layout/fragment_device_0", Integer.valueOf(R.layout.fragment_device));
            map.put("layout/fragment_discovery_0", Integer.valueOf(R.layout.fragment_discovery));
            map.put("layout/fragment_drink_remind_0", Integer.valueOf(R.layout.fragment_drink_remind));
            map.put("layout/fragment_gif_0", Integer.valueOf(R.layout.fragment_gif));
            map.put("layout/fragment_home_0", Integer.valueOf(R.layout.fragment_home));
            map.put("layout/fragment_mine_0", Integer.valueOf(R.layout.fragment_mine));
            map.put("layout/fragment_multi_image_0", Integer.valueOf(R.layout.fragment_multi_image));
            map.put("layout/fragment_record_convert_0", Integer.valueOf(R.layout.fragment_record_convert));
            map.put("layout/fragment_record_summary_0", Integer.valueOf(R.layout.fragment_record_summary));
            map.put("layout/fragment_record_summary_new_0", Integer.valueOf(R.layout.fragment_record_summary_new));
            map.put("layout/fragment_sedentary_remind_0", Integer.valueOf(R.layout.fragment_sedentary_remind));
            map.put("layout/fragment_single_image_0", Integer.valueOf(R.layout.fragment_single_image));
            map.put("layout/fragment_sleep_day_0", Integer.valueOf(R.layout.fragment_sleep_day));
            map.put("layout/fragment_sleep_month_0", Integer.valueOf(R.layout.fragment_sleep_month));
            map.put("layout/fragment_sleep_week_0", Integer.valueOf(R.layout.fragment_sleep_week));
            map.put("layout/fragment_sport_home_0", Integer.valueOf(R.layout.fragment_sport_home));
            map.put("layout/fragment_step_day_0", Integer.valueOf(R.layout.fragment_step_day));
            map.put("layout/fragment_step_month_0", Integer.valueOf(R.layout.fragment_step_month));
            map.put("layout/fragment_step_week_0", Integer.valueOf(R.layout.fragment_step_week));
            map.put("layout/fragment_target_step_0", Integer.valueOf(R.layout.fragment_target_step));
            map.put("layout/fragment_video_0", Integer.valueOf(R.layout.fragment_video));
            map.put("layout/h_m_picker_layout_0", Integer.valueOf(R.layout.h_m_picker_layout));
            map.put("layout/home_blood_card_layout_0", Integer.valueOf(R.layout.home_blood_card_layout));
            map.put("layout/home_double_card_layout_0", Integer.valueOf(R.layout.home_double_card_layout));
            map.put("layout/home_general_card_0", Integer.valueOf(R.layout.home_general_card));
            map.put("layout/home_menstrual_period_card_0", Integer.valueOf(R.layout.home_menstrual_period_card));
            map.put("layout/home_met_card_0", Integer.valueOf(R.layout.home_met_card));
            map.put("layout/home_rectangle_card_0", Integer.valueOf(R.layout.home_rectangle_card));
            map.put("layout/home_sport_card_0", Integer.valueOf(R.layout.home_sport_card));
            map.put("layout/home_stress_card_0", Integer.valueOf(R.layout.home_stress_card));
            map.put("layout/home_temp_card_0", Integer.valueOf(R.layout.home_temp_card));
            map.put("layout/home_top_step_card_0", Integer.valueOf(R.layout.home_top_step_card));
            map.put("layout/home_uric_acid_card_0", Integer.valueOf(R.layout.home_uric_acid_card));
            map.put("layout/input_dialog_layout_0", Integer.valueOf(R.layout.input_dialog_layout));
            map.put("layout/item_ai_result_0", Integer.valueOf(R.layout.item_ai_result));
            map.put("layout/item_ai_style_0", Integer.valueOf(R.layout.item_ai_style));
            map.put("layout/item_alarm_clock_0", Integer.valueOf(R.layout.item_alarm_clock));
            map.put("layout/item_app_permission_0", Integer.valueOf(R.layout.item_app_permission));
            map.put("layout/item_audio_function_0", Integer.valueOf(R.layout.item_audio_function));
            map.put("layout/item_auto_start_step_0", Integer.valueOf(R.layout.item_auto_start_step));
            map.put("layout/item_badge_function_0", Integer.valueOf(R.layout.item_badge_function));
            map.put("layout/item_badge_history_0", Integer.valueOf(R.layout.item_badge_history));
            map.put("layout/item_badge_tab_0", Integer.valueOf(R.layout.item_badge_tab));
            map.put("layout/item_card_0", Integer.valueOf(R.layout.item_card));
            map.put("layout/item_color_selector_0", Integer.valueOf(R.layout.item_color_selector));
            map.put("layout/item_contact_0", Integer.valueOf(R.layout.item_contact));
            map.put("layout/item_contact_footer_0", Integer.valueOf(R.layout.item_contact_footer));
            map.put("layout/item_contact_letter_0", Integer.valueOf(R.layout.item_contact_letter));
            map.put("layout/item_controll_0", Integer.valueOf(R.layout.item_controll));
            map.put("layout/item_detail_data_0", Integer.valueOf(R.layout.item_detail_data));
            map.put("layout/item_device_0", Integer.valueOf(R.layout.item_device));
            map.put("layout/item_device_function_0", Integer.valueOf(R.layout.item_device_function));
            map.put("layout/item_device_function1_0", Integer.valueOf(R.layout.item_device_function1));
            map.put("layout/item_device_list_0", Integer.valueOf(R.layout.item_device_list));
            map.put("layout/item_device_type_0", Integer.valueOf(R.layout.item_device_type));
            map.put("layout/item_dial_0", Integer.valueOf(R.layout.item_dial));
            map.put("layout/item_drink_0", Integer.valueOf(R.layout.item_drink));
            map.put("layout/item_drink_head_0", Integer.valueOf(R.layout.item_drink_head));
            map.put("layout/item_drink_setting_0", Integer.valueOf(R.layout.item_drink_setting));
            map.put("layout/item_font_size_selector_0", Integer.valueOf(R.layout.item_font_size_selector));
            map.put("layout/item_head_badge_0", Integer.valueOf(R.layout.item_head_badge));
            map.put("layout/item_image_0", Integer.valueOf(R.layout.item_image));
            map.put("layout/item_info_setting_0", Integer.valueOf(R.layout.item_info_setting));
            map.put("layout/item_interpretation_history_0", Integer.valueOf(R.layout.item_interpretation_history));
            map.put("layout/item_interpretation_language_0", Integer.valueOf(R.layout.item_interpretation_language));
            map.put("layout/item_list_dial_0", Integer.valueOf(R.layout.item_list_dial));
            map.put("layout/item_list_dial_grid_0", Integer.valueOf(R.layout.item_list_dial_grid));
            map.put("layout/item_log_file_0", Integer.valueOf(R.layout.item_log_file));
            map.put("layout/item_msg_left_0", Integer.valueOf(R.layout.item_msg_left));
            map.put("layout/item_msg_right_0", Integer.valueOf(R.layout.item_msg_right));
            map.put("layout/item_music_0", Integer.valueOf(R.layout.item_music));
            map.put("layout/item_nested_horizontal_rv_0", Integer.valueOf(R.layout.item_nested_horizontal_rv));
            map.put("layout/item_notification_0", Integer.valueOf(R.layout.item_notification));
            map.put("layout/item_offline_record_0", Integer.valueOf(R.layout.item_offline_record));
            map.put("layout/item_record_0", Integer.valueOf(R.layout.item_record));
            map.put("layout/item_record_speaker_0", Integer.valueOf(R.layout.item_record_speaker));
            map.put("layout/item_record_speaker_translated_0", Integer.valueOf(R.layout.item_record_speaker_translated));
            map.put("layout/item_schedule_reminder_0", Integer.valueOf(R.layout.item_schedule_reminder));
            map.put("layout/item_sport_0", Integer.valueOf(R.layout.item_sport));
            map.put("layout/item_sport_details_head_0", Integer.valueOf(R.layout.item_sport_details_head));
            map.put("layout/item_sport_record_0", Integer.valueOf(R.layout.item_sport_record));
            map.put("layout/item_sport_track_0", Integer.valueOf(R.layout.item_sport_track));
            map.put("layout/item_subtitle_0", Integer.valueOf(R.layout.item_subtitle));
            map.put("layout/item_video_dial_0", Integer.valueOf(R.layout.item_video_dial));
            map.put("layout/item_video_dial_head_0", Integer.valueOf(R.layout.item_video_dial_head));
            map.put("layout/item_week_0", Integer.valueOf(R.layout.item_week));
            map.put("layout/layout_bottom_dialog_language_selector_0", Integer.valueOf(R.layout.layout_bottom_dialog_language_selector));
            map.put("layout/login_out_dialog_layout_0", Integer.valueOf(R.layout.login_out_dialog_layout));
            map.put("layout/progress_layout_0", Integer.valueOf(R.layout.progress_layout));
            map.put("layout/record_dialog_layout_0", Integer.valueOf(R.layout.record_dialog_layout));
            map.put("layout/single_picker_layout_0", Integer.valueOf(R.layout.single_picker_layout));
            map.put("layout/uf_menstruation_activity0_0", Integer.valueOf(R.layout.uf_menstruation_activity0));
            map.put("layout-v31/uf_menstruation_activity0_0", Integer.valueOf(R.layout.uf_menstruation_activity0));
            map.put("layout/uf_menstsetting_activity1_0", Integer.valueOf(R.layout.uf_menstsetting_activity1));
            map.put("layout/vip_pwd_dialog_layout_0", Integer.valueOf(R.layout.vip_pwd_dialog_layout));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(174);
        f69525a = sparseIntArray;
        sparseIntArray.put(R.layout.acitivty_bo_details, 1);
        sparseIntArray.put(R.layout.activity_about, 2);
        sparseIntArray.put(R.layout.activity_add_alarm_clock, 3);
        sparseIntArray.put(R.layout.activity_add_contacts, 4);
        sparseIntArray.put(R.layout.activity_ai_chat, 5);
        sparseIntArray.put(R.layout.activity_ai_creation, 6);
        sparseIntArray.put(R.layout.activity_ai_dial, 7);
        sparseIntArray.put(R.layout.activity_alarm_clock, 8);
        sparseIntArray.put(R.layout.activity_altitude, 9);
        sparseIntArray.put(R.layout.activity_app_permission, 10);
        sparseIntArray.put(R.layout.activity_audio, 11);
        sparseIntArray.put(R.layout.activity_auto_start_guide, 12);
        sparseIntArray.put(R.layout.activity_badge, 13);
        sparseIntArray.put(R.layout.activity_blood_fat_details, 14);
        sparseIntArray.put(R.layout.activity_blood_sugar_details, 15);
        sparseIntArray.put(R.layout.activity_bp_detail, 16);
        sparseIntArray.put(R.layout.activity_camera, 17);
        sparseIntArray.put(R.layout.activity_card, 18);
        sparseIntArray.put(R.layout.activity_card_list, 19);
        sparseIntArray.put(R.layout.activity_card_push, 20);
        sparseIntArray.put(R.layout.activity_connect, 21);
        sparseIntArray.put(R.layout.activity_contacts, 22);
        sparseIntArray.put(R.layout.activity_custom_dial, 23);
        sparseIntArray.put(R.layout.activity_d_navi_guide, 24);
        sparseIntArray.put(R.layout.activity_details_data, 25);
        sparseIntArray.put(R.layout.activity_device_list, 26);
        sparseIntArray.put(R.layout.activity_dial_detail, 27);
        sparseIntArray.put(R.layout.activity_feedback, 28);
        sparseIntArray.put(R.layout.activity_health_monitor, 29);
        sparseIntArray.put(R.layout.activity_heart_rate_detail, 30);
        sparseIntArray.put(R.layout.activity_home_badge, 31);
        sparseIntArray.put(R.layout.activity_info_setting, 32);
        sparseIntArray.put(R.layout.activity_interpretation, 33);
        sparseIntArray.put(R.layout.activity_interpretation_details, 34);
        sparseIntArray.put(R.layout.activity_interpretation_history, 35);
        sparseIntArray.put(R.layout.activity_local_music, 36);
        sparseIntArray.put(R.layout.activity_log_setting, 37);
        sparseIntArray.put(R.layout.activity_main, 38);
        sparseIntArray.put(R.layout.activity_massive_dial, 39);
        sparseIntArray.put(R.layout.activity_massive_dial_more, 40);
        sparseIntArray.put(R.layout.activity_met_details, 41);
        sparseIntArray.put(R.layout.activity_monitor_setting, 42);
        sparseIntArray.put(R.layout.activity_more_setting, 43);
        sparseIntArray.put(R.layout.activity_notification, 44);
        sparseIntArray.put(R.layout.activity_privacy_policy, 45);
        sparseIntArray.put(R.layout.activity_qrcode_scan, 46);
        sparseIntArray.put(R.layout.activity_record_list, 47);
        sparseIntArray.put(R.layout.activity_record_summary, 48);
        sparseIntArray.put(R.layout.activity_remind_setting, 49);
        sparseIntArray.put(R.layout.activity_schedule_reminder, 50);
        sparseIntArray.put(R.layout.activity_schedule_test, 51);
        sparseIntArray.put(R.layout.activity_select_ring, 52);
        sparseIntArray.put(R.layout.activity_sleep_detail, 53);
        sparseIntArray.put(R.layout.activity_smart_remind, 54);
        sparseIntArray.put(R.layout.activity_sport, 55);
        sparseIntArray.put(R.layout.activity_sport_details, 56);
        sparseIntArray.put(R.layout.activity_sport_record_details, 57);
        sparseIntArray.put(R.layout.activity_sport_records, 58);
        sparseIntArray.put(R.layout.activity_sport_setting, 59);
        sparseIntArray.put(R.layout.activity_sport_track_list, 60);
        sparseIntArray.put(R.layout.activity_step_details, 61);
        sparseIntArray.put(R.layout.activity_stress_details, 62);
        sparseIntArray.put(R.layout.activity_temp_details, 63);
        sparseIntArray.put(R.layout.activity_toolbar, 64);
        sparseIntArray.put(R.layout.activity_upgrade, 65);
        sparseIntArray.put(R.layout.activity_uric_acid_details, 66);
        sparseIntArray.put(R.layout.activity_video_converter, 67);
        sparseIntArray.put(R.layout.activity_video_dial, 68);
        sparseIntArray.put(R.layout.activity_video_edit, 69);
        sparseIntArray.put(R.layout.activity_web, 70);
        sparseIntArray.put(R.layout.activity_web_view, 71);
        sparseIntArray.put(R.layout.activity_wechat_remind, 72);
        sparseIntArray.put(R.layout.activity_week_repeat_select, 73);
        sparseIntArray.put(R.layout.activity_welcome, 74);
        sparseIntArray.put(R.layout.activity_whatsapp_remind, 75);
        sparseIntArray.put(R.layout.date_picker_layout, 76);
        sparseIntArray.put(R.layout.fragment_badge, 77);
        sparseIntArray.put(R.layout.fragment_badge_function, 78);
        sparseIntArray.put(R.layout.fragment_badge_settings, 79);
        sparseIntArray.put(R.layout.fragment_danmaku, 80);
        sparseIntArray.put(R.layout.fragment_device, 81);
        sparseIntArray.put(R.layout.fragment_discovery, 82);
        sparseIntArray.put(R.layout.fragment_drink_remind, 83);
        sparseIntArray.put(R.layout.fragment_gif, 84);
        sparseIntArray.put(R.layout.fragment_home, 85);
        sparseIntArray.put(R.layout.fragment_mine, 86);
        sparseIntArray.put(R.layout.fragment_multi_image, 87);
        sparseIntArray.put(R.layout.fragment_record_convert, 88);
        sparseIntArray.put(R.layout.fragment_record_summary, 89);
        sparseIntArray.put(R.layout.fragment_record_summary_new, 90);
        sparseIntArray.put(R.layout.fragment_sedentary_remind, 91);
        sparseIntArray.put(R.layout.fragment_single_image, 92);
        sparseIntArray.put(R.layout.fragment_sleep_day, 93);
        sparseIntArray.put(R.layout.fragment_sleep_month, 94);
        sparseIntArray.put(R.layout.fragment_sleep_week, 95);
        sparseIntArray.put(R.layout.fragment_sport_home, 96);
        sparseIntArray.put(R.layout.fragment_step_day, 97);
        sparseIntArray.put(R.layout.fragment_step_month, 98);
        sparseIntArray.put(R.layout.fragment_step_week, 99);
        sparseIntArray.put(R.layout.fragment_target_step, 100);
        sparseIntArray.put(R.layout.fragment_video, 101);
        sparseIntArray.put(R.layout.h_m_picker_layout, 102);
        sparseIntArray.put(R.layout.home_blood_card_layout, 103);
        sparseIntArray.put(R.layout.home_double_card_layout, 104);
        sparseIntArray.put(R.layout.home_general_card, 105);
        sparseIntArray.put(R.layout.home_menstrual_period_card, 106);
        sparseIntArray.put(R.layout.home_met_card, 107);
        sparseIntArray.put(R.layout.home_rectangle_card, 108);
        sparseIntArray.put(R.layout.home_sport_card, 109);
        sparseIntArray.put(R.layout.home_stress_card, 110);
        sparseIntArray.put(R.layout.home_temp_card, 111);
        sparseIntArray.put(R.layout.home_top_step_card, 112);
        sparseIntArray.put(R.layout.home_uric_acid_card, 113);
        sparseIntArray.put(R.layout.input_dialog_layout, 114);
        sparseIntArray.put(R.layout.item_ai_result, 115);
        sparseIntArray.put(R.layout.item_ai_style, 116);
        sparseIntArray.put(R.layout.item_alarm_clock, 117);
        sparseIntArray.put(R.layout.item_app_permission, 118);
        sparseIntArray.put(R.layout.item_audio_function, 119);
        sparseIntArray.put(R.layout.item_auto_start_step, UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
        sparseIntArray.put(R.layout.item_badge_function, UMErrorCode.E_UM_BE_EMPTY_URL_PATH);
        sparseIntArray.put(R.layout.item_badge_history, UMErrorCode.E_UM_BE_ERROR_WORK_MODE);
        sparseIntArray.put(R.layout.item_badge_tab, 123);
        sparseIntArray.put(R.layout.item_card, 124);
        sparseIntArray.put(R.layout.item_color_selector, 125);
        sparseIntArray.put(R.layout.item_contact, WebSocketProtocol.PAYLOAD_SHORT);
        sparseIntArray.put(R.layout.item_contact_footer, 127);
        sparseIntArray.put(R.layout.item_contact_letter, 128);
        sparseIntArray.put(R.layout.item_controll, 129);
        sparseIntArray.put(R.layout.item_detail_data, 130);
        sparseIntArray.put(R.layout.item_device, 131);
        sparseIntArray.put(R.layout.item_device_function, 132);
        sparseIntArray.put(R.layout.item_device_function1, 133);
        sparseIntArray.put(R.layout.item_device_list, 134);
        sparseIntArray.put(R.layout.item_device_type, 135);
        sparseIntArray.put(R.layout.item_dial, 136);
        sparseIntArray.put(R.layout.item_drink, 137);
        sparseIntArray.put(R.layout.item_drink_head, 138);
        sparseIntArray.put(R.layout.item_drink_setting, 139);
        sparseIntArray.put(R.layout.item_font_size_selector, 140);
        sparseIntArray.put(R.layout.item_head_badge, 141);
        sparseIntArray.put(R.layout.item_image, 142);
        sparseIntArray.put(R.layout.item_info_setting, 143);
        sparseIntArray.put(R.layout.item_interpretation_history, 144);
        sparseIntArray.put(R.layout.item_interpretation_language, 145);
        sparseIntArray.put(R.layout.item_list_dial, 146);
        sparseIntArray.put(R.layout.item_list_dial_grid, 147);
        sparseIntArray.put(R.layout.item_log_file, 148);
        sparseIntArray.put(R.layout.item_msg_left, 149);
        sparseIntArray.put(R.layout.item_msg_right, BNExpandConstraintLayout.MIN_DISTANCE);
        sparseIntArray.put(R.layout.item_music, 151);
        sparseIntArray.put(R.layout.item_nested_horizontal_rv, 152);
        sparseIntArray.put(R.layout.item_notification, 153);
        sparseIntArray.put(R.layout.item_offline_record, 154);
        sparseIntArray.put(R.layout.item_record, 155);
        sparseIntArray.put(R.layout.item_record_speaker, 156);
        sparseIntArray.put(R.layout.item_record_speaker_translated, 157);
        sparseIntArray.put(R.layout.item_schedule_reminder, 158);
        sparseIntArray.put(R.layout.item_sport, 159);
        sparseIntArray.put(R.layout.item_sport_details_head, 160);
        sparseIntArray.put(R.layout.item_sport_record, 161);
        sparseIntArray.put(R.layout.item_sport_track, 162);
        sparseIntArray.put(R.layout.item_subtitle, Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP);
        sparseIntArray.put(R.layout.item_video_dial, Command.CMD_NFC_OPERATION);
        sparseIntArray.put(R.layout.item_video_dial_head, Command.CMD_HEALTH_SETTING);
        sparseIntArray.put(R.layout.item_week, Command.CMD_SPORTS_INFO_STATUS_SYNC);
        sparseIntArray.put(R.layout.layout_bottom_dialog_language_selector, BDLocation.TypeServerError);
        sparseIntArray.put(R.layout.login_out_dialog_layout, 168);
        sparseIntArray.put(R.layout.progress_layout, 169);
        sparseIntArray.put(R.layout.record_dialog_layout, 170);
        sparseIntArray.put(R.layout.single_picker_layout, 171);
        sparseIntArray.put(R.layout.uf_menstruation_activity0, 172);
        sparseIntArray.put(R.layout.uf_menstsetting_activity1, 173);
        sparseIntArray.put(R.layout.vip_pwd_dialog_layout, 174);
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: a */
    public List<AbstractC0890e> mo4500a() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.drake.brv.DataBinderMapperImpl());
        arrayList.add(new com.zijun.baidu.DataBinderMapperImpl());
        arrayList.add(new com.zijun.videocropliblib.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: b */
    public AbstractC0901o mo4463b(InterfaceC0891f interfaceC0891f, View view, int i10) {
        int i11 = f69525a.get(i10);
        if (i11 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            C3552j.m15396a("view must have a tag");
            return null;
        }
        int i12 = (i11 - 1) / 50;
        if (i12 == 0) {
            return m66863e(interfaceC0891f, view, i11, tag);
        }
        if (i12 == 1) {
            return m66864f(interfaceC0891f, view, i11, tag);
        }
        if (i12 == 2) {
            return m66865g(interfaceC0891f, view, i11, tag);
        }
        if (i12 != 3) {
            return null;
        }
        return m66866h(interfaceC0891f, view, i11, tag);
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: c */
    public AbstractC0901o mo4464c(InterfaceC0891f interfaceC0891f, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || f69525a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        C3552j.m15396a("view must have a tag");
        return null;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: d */
    public int mo4465d(String str) {
        Integer num;
        if (str == null || (num = C12340a.f69526a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC0901o m66863e(InterfaceC0891f interfaceC0891f, View view, int i10, Object obj) {
        switch (i10) {
            case 1:
                if ("layout/acitivty_bo_details_0".equals(obj)) {
                    return new C1652b(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for acitivty_bo_details is invalid. Received: ", obj);
                return null;
            case 2:
                if ("layout/activity_about_0".equals(obj)) {
                    return new C1680d(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_about is invalid. Received: ", obj);
                return null;
            case 3:
                if ("layout/activity_add_alarm_clock_0".equals(obj)) {
                    return new C1708f(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_add_alarm_clock is invalid. Received: ", obj);
                return null;
            case 4:
                if ("layout/activity_add_contacts_0".equals(obj)) {
                    return new C1736h(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_add_contacts is invalid. Received: ", obj);
                return null;
            case 5:
                if ("layout/activity_ai_chat_0".equals(obj)) {
                    return new C1764j(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_ai_chat is invalid. Received: ", obj);
                return null;
            case 6:
                if ("layout/activity_ai_creation_0".equals(obj)) {
                    return new C1792l(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_ai_creation is invalid. Received: ", obj);
                return null;
            case 7:
                if ("layout/activity_ai_dial_0".equals(obj)) {
                    return new C1818n(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_ai_dial is invalid. Received: ", obj);
                return null;
            case 8:
                if ("layout/activity_alarm_clock_0".equals(obj)) {
                    return new C1844p(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_alarm_clock is invalid. Received: ", obj);
                return null;
            case 9:
                if ("layout/activity_altitude_0".equals(obj)) {
                    return new C1870r(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_altitude is invalid. Received: ", obj);
                return null;
            case 10:
                if ("layout/activity_app_permission_0".equals(obj)) {
                    return new C1896t(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_app_permission is invalid. Received: ", obj);
                return null;
            case 11:
                if ("layout/activity_audio_0".equals(obj)) {
                    return new C1922v(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_audio is invalid. Received: ", obj);
                return null;
            case 12:
                if ("layout/activity_auto_start_guide_0".equals(obj)) {
                    return new C1948x(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_auto_start_guide is invalid. Received: ", obj);
                return null;
            case 13:
                if ("layout/activity_badge_0".equals(obj)) {
                    return new C1974z(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_badge is invalid. Received: ", obj);
                return null;
            case 14:
                if ("layout/activity_blood_fat_details_0".equals(obj)) {
                    return new C1653b0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_blood_fat_details is invalid. Received: ", obj);
                return null;
            case 15:
                if ("layout/activity_blood_sugar_details_0".equals(obj)) {
                    return new C1681d0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_blood_sugar_details is invalid. Received: ", obj);
                return null;
            case 16:
                if ("layout/activity_bp_detail_0".equals(obj)) {
                    return new C1709f0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_bp_detail is invalid. Received: ", obj);
                return null;
            case 17:
                if ("layout/activity_camera_0".equals(obj)) {
                    return new C1737h0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_camera is invalid. Received: ", obj);
                return null;
            case 18:
                if ("layout/activity_card_0".equals(obj)) {
                    return new C1765j0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_card is invalid. Received: ", obj);
                return null;
            case 19:
                if ("layout/activity_card_list_0".equals(obj)) {
                    return new C1793l0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_card_list is invalid. Received: ", obj);
                return null;
            case 20:
                if ("layout/activity_card_push_0".equals(obj)) {
                    return new C1819n0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_card_push is invalid. Received: ", obj);
                return null;
            case 21:
                if ("layout/activity_connect_0".equals(obj)) {
                    return new C1845p0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_connect is invalid. Received: ", obj);
                return null;
            case 22:
                if ("layout/activity_contacts_0".equals(obj)) {
                    return new C1871r0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_contacts is invalid. Received: ", obj);
                return null;
            case 23:
                if ("layout/activity_custom_dial_0".equals(obj)) {
                    return new C1897t0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_custom_dial is invalid. Received: ", obj);
                return null;
            case 24:
                if ("layout/activity_d_navi_guide_0".equals(obj)) {
                    return new C1923v0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_d_navi_guide is invalid. Received: ", obj);
                return null;
            case 25:
                if ("layout/activity_details_data_0".equals(obj)) {
                    return new C1949x0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_details_data is invalid. Received: ", obj);
                return null;
            case 26:
                if ("layout/activity_device_list_0".equals(obj)) {
                    return new C1975z0(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_device_list is invalid. Received: ", obj);
                return null;
            case 27:
                if ("layout/activity_dial_detail_0".equals(obj)) {
                    return new C1654b1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_dial_detail is invalid. Received: ", obj);
                return null;
            case 28:
                if ("layout/activity_feedback_0".equals(obj)) {
                    return new C1682d1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_feedback is invalid. Received: ", obj);
                return null;
            case 29:
                if ("layout/activity_health_monitor_0".equals(obj)) {
                    return new C1710f1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_health_monitor is invalid. Received: ", obj);
                return null;
            case 30:
                if ("layout/activity_heart_rate_detail_0".equals(obj)) {
                    return new C1738h1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_heart_rate_detail is invalid. Received: ", obj);
                return null;
            case 31:
                if ("layout/activity_home_badge_0".equals(obj)) {
                    return new C1766j1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_home_badge is invalid. Received: ", obj);
                return null;
            case 32:
                if ("layout/activity_info_setting_0".equals(obj)) {
                    return new C1794l1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_info_setting is invalid. Received: ", obj);
                return null;
            case 33:
                if ("layout/activity_interpretation_0".equals(obj)) {
                    return new C1820n1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_interpretation is invalid. Received: ", obj);
                return null;
            case 34:
                if ("layout/activity_interpretation_details_0".equals(obj)) {
                    return new C1846p1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_interpretation_details is invalid. Received: ", obj);
                return null;
            case 35:
                if ("layout/activity_interpretation_history_0".equals(obj)) {
                    return new C1872r1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_interpretation_history is invalid. Received: ", obj);
                return null;
            case 36:
                if ("layout/activity_local_music_0".equals(obj)) {
                    return new C1898t1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_local_music is invalid. Received: ", obj);
                return null;
            case 37:
                if ("layout/activity_log_setting_0".equals(obj)) {
                    return new C1924v1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_log_setting is invalid. Received: ", obj);
                return null;
            case 38:
                if ("layout/activity_main_0".equals(obj)) {
                    return new C1950x1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_main is invalid. Received: ", obj);
                return null;
            case 39:
                if ("layout/activity_massive_dial_0".equals(obj)) {
                    return new C1976z1(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_massive_dial is invalid. Received: ", obj);
                return null;
            case 40:
                if ("layout/activity_massive_dial_more_0".equals(obj)) {
                    return new C1655b2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_massive_dial_more is invalid. Received: ", obj);
                return null;
            case 41:
                if ("layout/activity_met_details_0".equals(obj)) {
                    return new C1683d2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_met_details is invalid. Received: ", obj);
                return null;
            case 42:
                if ("layout/activity_monitor_setting_0".equals(obj)) {
                    return new C1711f2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_monitor_setting is invalid. Received: ", obj);
                return null;
            case 43:
                if ("layout/activity_more_setting_0".equals(obj)) {
                    return new C1739h2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_more_setting is invalid. Received: ", obj);
                return null;
            case 44:
                if ("layout/activity_notification_0".equals(obj)) {
                    return new C1767j2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_notification is invalid. Received: ", obj);
                return null;
            case 45:
                if ("layout/activity_privacy_policy_0".equals(obj)) {
                    return new C1795l2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_privacy_policy is invalid. Received: ", obj);
                return null;
            case 46:
                if ("layout/activity_qrcode_scan_0".equals(obj)) {
                    return new C1821n2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_qrcode_scan is invalid. Received: ", obj);
                return null;
            case 47:
                if ("layout/activity_record_list_0".equals(obj)) {
                    return new C1847p2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_record_list is invalid. Received: ", obj);
                return null;
            case 48:
                if ("layout/activity_record_summary_0".equals(obj)) {
                    return new C1873r2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_record_summary is invalid. Received: ", obj);
                return null;
            case 49:
                if ("layout/activity_remind_setting_0".equals(obj)) {
                    return new C1899t2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_remind_setting is invalid. Received: ", obj);
                return null;
            case 50:
                if ("layout/activity_schedule_reminder_0".equals(obj)) {
                    return new C1925v2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_schedule_reminder is invalid. Received: ", obj);
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC0901o m66864f(InterfaceC0891f interfaceC0891f, View view, int i10, Object obj) {
        switch (i10) {
            case 51:
                if ("layout/activity_schedule_test_0".equals(obj)) {
                    return new C1951x2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_schedule_test is invalid. Received: ", obj);
                return null;
            case 52:
                if ("layout/activity_select_ring_0".equals(obj)) {
                    return new C1977z2(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_select_ring is invalid. Received: ", obj);
                return null;
            case 53:
                if ("layout/activity_sleep_detail_0".equals(obj)) {
                    return new C1656b3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_sleep_detail is invalid. Received: ", obj);
                return null;
            case 54:
                if ("layout/activity_smart_remind_0".equals(obj)) {
                    return new C1684d3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_smart_remind is invalid. Received: ", obj);
                return null;
            case 55:
                if ("layout/activity_sport_0".equals(obj)) {
                    return new C1712f3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_sport is invalid. Received: ", obj);
                return null;
            case 56:
                if ("layout/activity_sport_details_0".equals(obj)) {
                    return new C1740h3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_sport_details is invalid. Received: ", obj);
                return null;
            case 57:
                if ("layout/activity_sport_record_details_0".equals(obj)) {
                    return new C1768j3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_sport_record_details is invalid. Received: ", obj);
                return null;
            case 58:
                if ("layout/activity_sport_records_0".equals(obj)) {
                    return new C1796l3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_sport_records is invalid. Received: ", obj);
                return null;
            case 59:
                if ("layout/activity_sport_setting_0".equals(obj)) {
                    return new C1822n3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_sport_setting is invalid. Received: ", obj);
                return null;
            case 60:
                if ("layout/activity_sport_track_list_0".equals(obj)) {
                    return new C1848p3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_sport_track_list is invalid. Received: ", obj);
                return null;
            case 61:
                if ("layout/activity_step_details_0".equals(obj)) {
                    return new C1874r3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_step_details is invalid. Received: ", obj);
                return null;
            case 62:
                if ("layout/activity_stress_details_0".equals(obj)) {
                    return new C1900t3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_stress_details is invalid. Received: ", obj);
                return null;
            case 63:
                if ("layout/activity_temp_details_0".equals(obj)) {
                    return new C1926v3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_temp_details is invalid. Received: ", obj);
                return null;
            case 64:
                if ("layout/activity_toolbar_0".equals(obj)) {
                    return new C1952x3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_toolbar is invalid. Received: ", obj);
                return null;
            case 65:
                if ("layout/activity_upgrade_0".equals(obj)) {
                    return new C1978z3(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_upgrade is invalid. Received: ", obj);
                return null;
            case 66:
                if ("layout/activity_uric_acid_details_0".equals(obj)) {
                    return new C1657b4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_uric_acid_details is invalid. Received: ", obj);
                return null;
            case 67:
                if ("layout/activity_video_converter_0".equals(obj)) {
                    return new C1685d4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_video_converter is invalid. Received: ", obj);
                return null;
            case 68:
                if ("layout/activity_video_dial_0".equals(obj)) {
                    return new C1713f4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_video_dial is invalid. Received: ", obj);
                return null;
            case 69:
                if ("layout/activity_video_edit_0".equals(obj)) {
                    return new C1741h4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_video_edit is invalid. Received: ", obj);
                return null;
            case 70:
                if ("layout/activity_web_0".equals(obj)) {
                    return new C1769j4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_web is invalid. Received: ", obj);
                return null;
            case 71:
                if ("layout/activity_web_view_0".equals(obj)) {
                    return new C1797l4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_web_view is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                if ("layout/activity_wechat_remind_0".equals(obj)) {
                    return new C1823n4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_wechat_remind is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                if ("layout/activity_week_repeat_select_0".equals(obj)) {
                    return new C1849p4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_week_repeat_select is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                if ("layout/activity_welcome_0".equals(obj)) {
                    return new C1875r4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_welcome is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER /* 75 */:
                if ("layout/activity_whatsapp_remind_0".equals(obj)) {
                    return new C1901t4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for activity_whatsapp_remind is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER /* 76 */:
                if ("layout/date_picker_layout_0".equals(obj)) {
                    return new C1927v4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for date_picker_layout is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.CARD_TYPE_FIELD_NUMBER /* 77 */:
                if ("layout/fragment_badge_0".equals(obj)) {
                    return new C1953x4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_badge is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                if ("layout/fragment_badge_function_0".equals(obj)) {
                    return new C1979z4(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_badge_function is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER /* 79 */:
                if ("layout/fragment_badge_settings_0".equals(obj)) {
                    return new C1658b5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_badge_settings is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.ADS_DATA_FIELD_NUMBER /* 80 */:
                if ("layout/fragment_danmaku_0".equals(obj)) {
                    return new C1686d5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_danmaku is invalid. Received: ", obj);
                return null;
            case 81:
                if ("layout/fragment_device_0".equals(obj)) {
                    return new C1714f5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_device is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                if ("layout/fragment_discovery_0".equals(obj)) {
                    return new C1742h5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_discovery is invalid. Received: ", obj);
                return null;
            case 83:
                if ("layout/fragment_drink_remind_0".equals(obj)) {
                    return new C1770j5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_drink_remind is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER /* 84 */:
                if ("layout/fragment_gif_0".equals(obj)) {
                    return new C1798l5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_gif is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER /* 85 */:
                if ("layout/fragment_home_0".equals(obj)) {
                    return new C1824n5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_home is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.BOUND_FIELD_NUMBER /* 86 */:
                if ("layout/fragment_mine_0".equals(obj)) {
                    return new C1850p5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_mine is invalid. Received: ", obj);
                return null;
            case 87:
                if ("layout/fragment_multi_image_0".equals(obj)) {
                    return new C1876r5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_multi_image is invalid. Received: ", obj);
                return null;
            case PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER /* 88 */:
                if ("layout/fragment_record_convert_0".equals(obj)) {
                    return new C1902t5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_record_convert is invalid. Received: ", obj);
                return null;
            case 89:
                if ("layout/fragment_record_summary_0".equals(obj)) {
                    return new C1928v5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_record_summary is invalid. Received: ", obj);
                return null;
            case 90:
                if ("layout/fragment_record_summary_new_0".equals(obj)) {
                    return new C1954x5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_record_summary_new is invalid. Received: ", obj);
                return null;
            case 91:
                if ("layout/fragment_sedentary_remind_0".equals(obj)) {
                    return new C1980z5(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_sedentary_remind is invalid. Received: ", obj);
                return null;
            case 92:
                if ("layout/fragment_single_image_0".equals(obj)) {
                    return new C1659b6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_single_image is invalid. Received: ", obj);
                return null;
            case 93:
                if ("layout/fragment_sleep_day_0".equals(obj)) {
                    return new C1687d6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_sleep_day is invalid. Received: ", obj);
                return null;
            case 94:
                if ("layout/fragment_sleep_month_0".equals(obj)) {
                    return new C1715f6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_sleep_month is invalid. Received: ", obj);
                return null;
            case 95:
                if ("layout/fragment_sleep_week_0".equals(obj)) {
                    return new C1743h6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_sleep_week is invalid. Received: ", obj);
                return null;
            case 96:
                if ("layout/fragment_sport_home_0".equals(obj)) {
                    return new C1771j6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_sport_home is invalid. Received: ", obj);
                return null;
            case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                if ("layout/fragment_step_day_0".equals(obj)) {
                    return new C1799l6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_step_day is invalid. Received: ", obj);
                return null;
            case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
                if ("layout/fragment_step_month_0".equals(obj)) {
                    return new C1825n6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_step_month is invalid. Received: ", obj);
                return null;
            case RGLaneInfoModel.DEFAULT_ERROR_ID /* 99 */:
                if ("layout/fragment_step_week_0".equals(obj)) {
                    return new C1851p6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_step_week is invalid. Received: ", obj);
                return null;
            case 100:
                if ("layout/fragment_target_step_0".equals(obj)) {
                    return new C1877r6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_target_step is invalid. Received: ", obj);
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC0901o m66865g(InterfaceC0891f interfaceC0891f, View view, int i10, Object obj) {
        switch (i10) {
            case 101:
                if ("layout/fragment_video_0".equals(obj)) {
                    return new C1903t6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for fragment_video is invalid. Received: ", obj);
                return null;
            case 102:
                if ("layout/h_m_picker_layout_0".equals(obj)) {
                    return new C1929v6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for h_m_picker_layout is invalid. Received: ", obj);
                return null;
            case 103:
                if ("layout/home_blood_card_layout_0".equals(obj)) {
                    return new C1955x6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_blood_card_layout is invalid. Received: ", obj);
                return null;
            case 104:
                if ("layout/home_double_card_layout_0".equals(obj)) {
                    return new C1981z6(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_double_card_layout is invalid. Received: ", obj);
                return null;
            case 105:
                if ("layout/home_general_card_0".equals(obj)) {
                    return new C1660b7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_general_card is invalid. Received: ", obj);
                return null;
            case 106:
                if ("layout/home_menstrual_period_card_0".equals(obj)) {
                    return new C1688d7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_menstrual_period_card is invalid. Received: ", obj);
                return null;
            case 107:
                if ("layout/home_met_card_0".equals(obj)) {
                    return new C1716f7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_met_card is invalid. Received: ", obj);
                return null;
            case 108:
                if ("layout/home_rectangle_card_0".equals(obj)) {
                    return new C1744h7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_rectangle_card is invalid. Received: ", obj);
                return null;
            case 109:
                if ("layout/home_sport_card_0".equals(obj)) {
                    return new C1772j7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_sport_card is invalid. Received: ", obj);
                return null;
            case 110:
                if ("layout/home_stress_card_0".equals(obj)) {
                    return new C1800l7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_stress_card is invalid. Received: ", obj);
                return null;
            case 111:
                if ("layout/home_temp_card_0".equals(obj)) {
                    return new C1826n7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_temp_card is invalid. Received: ", obj);
                return null;
            case 112:
                if ("layout/home_top_step_card_0".equals(obj)) {
                    return new C1852p7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_top_step_card is invalid. Received: ", obj);
                return null;
            case 113:
                if ("layout/home_uric_acid_card_0".equals(obj)) {
                    return new C1878r7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for home_uric_acid_card is invalid. Received: ", obj);
                return null;
            case 114:
                if ("layout/input_dialog_layout_0".equals(obj)) {
                    return new C1904t7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for input_dialog_layout is invalid. Received: ", obj);
                return null;
            case 115:
                if ("layout/item_ai_result_0".equals(obj)) {
                    return new C1930v7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_ai_result is invalid. Received: ", obj);
                return null;
            case 116:
                if ("layout/item_ai_style_0".equals(obj)) {
                    return new C1956x7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_ai_style is invalid. Received: ", obj);
                return null;
            case 117:
                if ("layout/item_alarm_clock_0".equals(obj)) {
                    return new C1982z7(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_alarm_clock is invalid. Received: ", obj);
                return null;
            case 118:
                if ("layout/item_app_permission_0".equals(obj)) {
                    return new C1661b8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_app_permission is invalid. Received: ", obj);
                return null;
            case 119:
                if ("layout/item_audio_function_0".equals(obj)) {
                    return new C1689d8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_audio_function is invalid. Received: ", obj);
                return null;
            case UMErrorCode.E_UM_BE_NOT_MAINPROCESS /* 120 */:
                if ("layout/item_auto_start_step_0".equals(obj)) {
                    return new C1717f8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_auto_start_step is invalid. Received: ", obj);
                return null;
            case UMErrorCode.E_UM_BE_EMPTY_URL_PATH /* 121 */:
                if ("layout/item_badge_function_0".equals(obj)) {
                    return new C1745h8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_badge_function is invalid. Received: ", obj);
                return null;
            case UMErrorCode.E_UM_BE_ERROR_WORK_MODE /* 122 */:
                if ("layout/item_badge_history_0".equals(obj)) {
                    return new C1773j8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_badge_history is invalid. Received: ", obj);
                return null;
            case 123:
                if ("layout/item_badge_tab_0".equals(obj)) {
                    return new C1801l8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_badge_tab is invalid. Received: ", obj);
                return null;
            case 124:
                if ("layout/item_card_0".equals(obj)) {
                    return new C1827n8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_card is invalid. Received: ", obj);
                return null;
            case 125:
                if ("layout/item_color_selector_0".equals(obj)) {
                    return new C1853p8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_color_selector is invalid. Received: ", obj);
                return null;
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                if ("layout/item_contact_0".equals(obj)) {
                    return new C1879r8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_contact is invalid. Received: ", obj);
                return null;
            case 127:
                if ("layout/item_contact_footer_0".equals(obj)) {
                    return new C1905t8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_contact_footer is invalid. Received: ", obj);
                return null;
            case 128:
                if ("layout/item_contact_letter_0".equals(obj)) {
                    return new C1931v8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_contact_letter is invalid. Received: ", obj);
                return null;
            case 129:
                if ("layout/item_controll_0".equals(obj)) {
                    return new C1957x8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_controll is invalid. Received: ", obj);
                return null;
            case 130:
                if ("layout/item_detail_data_0".equals(obj)) {
                    return new C1983z8(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_detail_data is invalid. Received: ", obj);
                return null;
            case 131:
                if ("layout/item_device_0".equals(obj)) {
                    return new C1662b9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_device is invalid. Received: ", obj);
                return null;
            case 132:
                if ("layout/item_device_function_0".equals(obj)) {
                    return new C1718f9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_device_function is invalid. Received: ", obj);
                return null;
            case 133:
                if ("layout/item_device_function1_0".equals(obj)) {
                    return new C1690d9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_device_function1 is invalid. Received: ", obj);
                return null;
            case 134:
                if ("layout/item_device_list_0".equals(obj)) {
                    return new C1746h9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_device_list is invalid. Received: ", obj);
                return null;
            case 135:
                if ("layout/item_device_type_0".equals(obj)) {
                    return new C1774j9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_device_type is invalid. Received: ", obj);
                return null;
            case 136:
                if ("layout/item_dial_0".equals(obj)) {
                    return new C1802l9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_dial is invalid. Received: ", obj);
                return null;
            case 137:
                if ("layout/item_drink_0".equals(obj)) {
                    return new C1828n9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_drink is invalid. Received: ", obj);
                return null;
            case 138:
                if ("layout/item_drink_head_0".equals(obj)) {
                    return new C1854p9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_drink_head is invalid. Received: ", obj);
                return null;
            case 139:
                if ("layout/item_drink_setting_0".equals(obj)) {
                    return new C1880r9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_drink_setting is invalid. Received: ", obj);
                return null;
            case 140:
                if ("layout/item_font_size_selector_0".equals(obj)) {
                    return new C1906t9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_font_size_selector is invalid. Received: ", obj);
                return null;
            case 141:
                if ("layout/item_head_badge_0".equals(obj)) {
                    return new C1932v9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_head_badge is invalid. Received: ", obj);
                return null;
            case 142:
                if ("layout/item_image_0".equals(obj)) {
                    return new C1958x9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_image is invalid. Received: ", obj);
                return null;
            case 143:
                if ("layout/item_info_setting_0".equals(obj)) {
                    return new C1984z9(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_info_setting is invalid. Received: ", obj);
                return null;
            case 144:
                if ("layout/item_interpretation_history_0".equals(obj)) {
                    return new C1663ba(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_interpretation_history is invalid. Received: ", obj);
                return null;
            case 145:
                if ("layout/item_interpretation_language_0".equals(obj)) {
                    return new C1691da(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_interpretation_language is invalid. Received: ", obj);
                return null;
            case 146:
                if ("layout/item_list_dial_0".equals(obj)) {
                    return new C1719fa(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_list_dial is invalid. Received: ", obj);
                return null;
            case 147:
                if ("layout/item_list_dial_grid_0".equals(obj)) {
                    return new C1747ha(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_list_dial_grid is invalid. Received: ", obj);
                return null;
            case 148:
                if ("layout/item_log_file_0".equals(obj)) {
                    return new C1775ja(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_log_file is invalid. Received: ", obj);
                return null;
            case 149:
                if ("layout/item_msg_left_0".equals(obj)) {
                    return new C1803la(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_msg_left is invalid. Received: ", obj);
                return null;
            case BNExpandConstraintLayout.MIN_DISTANCE /* 150 */:
                if ("layout/item_msg_right_0".equals(obj)) {
                    return new C1829na(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_msg_right is invalid. Received: ", obj);
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC0901o m66866h(InterfaceC0891f interfaceC0891f, View view, int i10, Object obj) {
        switch (i10) {
            case 151:
                if ("layout/item_music_0".equals(obj)) {
                    return new C1855pa(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_music is invalid. Received: ", obj);
                return null;
            case 152:
                if ("layout/item_nested_horizontal_rv_0".equals(obj)) {
                    return new C1881ra(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_nested_horizontal_rv is invalid. Received: ", obj);
                return null;
            case 153:
                if ("layout/item_notification_0".equals(obj)) {
                    return new C1907ta(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_notification is invalid. Received: ", obj);
                return null;
            case 154:
                if ("layout/item_offline_record_0".equals(obj)) {
                    return new C1933va(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_offline_record is invalid. Received: ", obj);
                return null;
            case 155:
                if ("layout/item_record_0".equals(obj)) {
                    return new C1959xa(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_record is invalid. Received: ", obj);
                return null;
            case 156:
                if ("layout/item_record_speaker_0".equals(obj)) {
                    return new C1985za(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_record_speaker is invalid. Received: ", obj);
                return null;
            case 157:
                if ("layout/item_record_speaker_translated_0".equals(obj)) {
                    return new C1664bb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_record_speaker_translated is invalid. Received: ", obj);
                return null;
            case 158:
                if ("layout/item_schedule_reminder_0".equals(obj)) {
                    return new C1692db(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_schedule_reminder is invalid. Received: ", obj);
                return null;
            case 159:
                if ("layout/item_sport_0".equals(obj)) {
                    return new C1720fb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_sport is invalid. Received: ", obj);
                return null;
            case 160:
                if ("layout/item_sport_details_head_0".equals(obj)) {
                    return new C1748hb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_sport_details_head is invalid. Received: ", obj);
                return null;
            case 161:
                if ("layout/item_sport_record_0".equals(obj)) {
                    return new C1776jb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_sport_record is invalid. Received: ", obj);
                return null;
            case 162:
                if ("layout/item_sport_track_0".equals(obj)) {
                    return new C1804lb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_sport_track is invalid. Received: ", obj);
                return null;
            case Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP /* 163 */:
                if ("layout/item_subtitle_0".equals(obj)) {
                    return new C1830nb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_subtitle is invalid. Received: ", obj);
                return null;
            case Command.CMD_NFC_OPERATION /* 164 */:
                if ("layout/item_video_dial_0".equals(obj)) {
                    return new C1856pb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_video_dial is invalid. Received: ", obj);
                return null;
            case Command.CMD_HEALTH_SETTING /* 165 */:
                if ("layout/item_video_dial_head_0".equals(obj)) {
                    return new C1882rb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_video_dial_head is invalid. Received: ", obj);
                return null;
            case Command.CMD_SPORTS_INFO_STATUS_SYNC /* 166 */:
                if ("layout/item_week_0".equals(obj)) {
                    return new C1908tb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for item_week is invalid. Received: ", obj);
                return null;
            case BDLocation.TypeServerError /* 167 */:
                if ("layout/layout_bottom_dialog_language_selector_0".equals(obj)) {
                    return new C1934vb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for layout_bottom_dialog_language_selector is invalid. Received: ", obj);
                return null;
            case 168:
                if ("layout/login_out_dialog_layout_0".equals(obj)) {
                    return new C1960xb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for login_out_dialog_layout is invalid. Received: ", obj);
                return null;
            case 169:
                if ("layout/progress_layout_0".equals(obj)) {
                    return new C1986zb(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for progress_layout is invalid. Received: ", obj);
                return null;
            case 170:
                if ("layout/record_dialog_layout_0".equals(obj)) {
                    return new C1665bc(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for record_dialog_layout is invalid. Received: ", obj);
                return null;
            case 171:
                if ("layout/single_picker_layout_0".equals(obj)) {
                    return new C1693dc(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for single_picker_layout is invalid. Received: ", obj);
                return null;
            case 172:
                if ("layout/uf_menstruation_activity0_0".equals(obj)) {
                    return new C1721fc(interfaceC0891f, view);
                }
                if ("layout-v31/uf_menstruation_activity0_0".equals(obj)) {
                    return new C1735gc(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for uf_menstruation_activity0 is invalid. Received: ", obj);
                return null;
            case 173:
                if ("layout/uf_menstsetting_activity1_0".equals(obj)) {
                    return new C1763ic(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for uf_menstsetting_activity1 is invalid. Received: ", obj);
                return null;
            case 174:
                if ("layout/vip_pwd_dialog_layout_0".equals(obj)) {
                    return new C1791kc(interfaceC0891f, view);
                }
                C2968b0.m13077a("The tag for vip_pwd_dialog_layout is invalid. Received: ", obj);
                return null;
            default:
                return null;
        }
    }
}
