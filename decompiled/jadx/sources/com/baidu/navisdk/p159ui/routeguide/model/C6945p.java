package com.baidu.navisdk.p159ui.routeguide.model;

import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C6945p {

    /* JADX INFO: renamed from: a */
    public static final C6945p f33752a;

    /* JADX INFO: renamed from: b */
    private static final HashMap<String, Integer> f33753b;

    /* JADX INFO: renamed from: c */
    private static final HashMap<String, Integer> f33754c;

    /* JADX INFO: renamed from: d */
    private static final HashMap<String, String> f33755d;

    /* JADX INFO: renamed from: e */
    private static final C6947r f33756e;

    static {
        C6945p c6945p = new C6945p();
        f33752a = c6945p;
        f33753b = new HashMap<>();
        f33754c = new HashMap<>();
        f33755d = new HashMap<>();
        f33756e = new C6947r();
        c6945p.m36734c();
    }

    private C6945p() {
    }

    /* JADX INFO: renamed from: a */
    private final void m36729a() {
        HashMap<String, Integer> map = f33754c;
        map.put("011000000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_turn_left_90));
        map.put("010000000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_turn_left_90_gray));
        map.put("000110000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_turn_right_90));
        map.put("000100000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_turn_right_90_gray));
        map.put("000001100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_straight));
        map.put("000001000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_straight_gray));
        map.put("000000011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_turn_around_left));
        map.put("000000010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_turn_around_left_gray));
        map.put("010001000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_2cross_left_straight_gray));
        map.put("011001000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_2cross_turn_left));
        map.put("010001100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_2cross_left_straight));
        map.put("011001100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_2cross_left_straight_bright));
        map.put("000101000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_2cross_right_straight_gray));
        map.put("000111000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_2cross_turn_right));
        map.put("000101100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_2cross_right_straight));
        map.put("000111100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_2cross_right_straight_bright));
        map.put("010101000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_3cross_gray));
        map.put("011101000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_3cross_turn_left));
        map.put("010111000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_3cross_turn_right));
        map.put("010101100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_3cross_straight));
        map.put("011111100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_3cross_bright));
        map.put("010000010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_and_left_gray));
        map.put("011000010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_left_and_around));
        map.put("010000011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_and_left));
        map.put("011000011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_and_left_bright));
        map.put("010100000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_left_and_right_gray));
        map.put("011100000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_left_and_right));
        map.put("010110000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_right_and_left));
        map.put("011110000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_left_and_right_bright));
        map.put("000100010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_and_right_gray));
        map.put("000110010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_right_and_around));
        map.put("000100011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_and_right));
        map.put("000110011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_and_right_bright));
        map.put("000001010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_and_straight_gray));
        map.put("000001110", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_straight_and_around));
        map.put("000001011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_and_straight));
        map.put("000001111", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_and_straight_bright));
        map.put("010100010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_left_right_gray));
        map.put("011100010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_left_around_right));
        map.put("010110010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_right_around_left));
        map.put("010100011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_left_right));
        map.put("011110011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_left_right_bright));
        map.put("010001010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_left_straight_gray));
        map.put("011001010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_left_around_straight));
        map.put("010001110", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_straight_left_around));
        map.put("010001011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_left_straight));
        map.put("011001111", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_left_straight_bright));
        map.put("000101010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_right_straight_gray));
        map.put("000111010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_right_around_straight));
        map.put("000101110", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_straight_right_around));
        map.put("000101011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_right_straight));
        map.put("000111111", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_right_straight_bright));
        map.put("010101010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_left_right_straight_gray));
        map.put("011101010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_left_around_right_straight));
        map.put("010111010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_right_around_left_straight));
        map.put("010101110", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_straight_around_left_right));
        map.put("010101011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_left_right_straight));
        map.put("011111111", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_around_left_right_straight_bright));
        map.put("200001000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_straight_gray));
        map.put("100001100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_front));
        map.put("200000010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_turn_around_left_gray));
        map.put("100000011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_back));
        map.put("210000000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_turn_left_90_gray));
        map.put("111000000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_left));
        map.put("200100000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_turn_right_90_gray));
        map.put("100110000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_right));
        map.put("210001000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_left_straight_gray));
        map.put("111001100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_2cross_left_straight_bright));
        map.put("200101000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_right_straight_gray));
        map.put("100111100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_2cross_right_straight_bright));
        map.put("210101000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_3cross_gray));
        map.put("111111100", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_3cross_bright));
        map.put("210000010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_and_left_gray));
        map.put("111000011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_and_left_bright));
        map.put("200100010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_and_right_gray));
        map.put("100110011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_and_right_bright));
        map.put("200001010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_and_straight_gray));
        map.put("100001111", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_and_straight_bright));
        map.put("210100010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_left_right_gray));
        map.put("111110011", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_left_right_bright));
        map.put("210001010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_left_straight_gray));
        map.put("111001111", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_left_straight_bright));
        map.put("200101010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_right_straight_gray));
        map.put("100111111", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_around_right_straight_bright));
        map.put("210100000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_left_and_right_gray));
        map.put("200001000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_straight_gray));
        map.put("200000010", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_turn_around_left_gray));
        map.put("210000000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_turn_left_90_gray));
        map.put("200100000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_turn_right_90_gray));
        map.put("111110000", Integer.valueOf(C4662R.drawable.nsdk_3d_ic_lane_bus_left_and_right_bright));
    }

    /* JADX INFO: renamed from: b */
    private final void m36732b() {
        HashMap<String, String> map = f33755d;
        map.put("011000000", "nsdk_ic_lane_turn_left_90");
        map.put("010000000", "nsdk_ic_lane_turn_left_90_gray");
        map.put("000110000", "nsdk_ic_lane_turn_right_90");
        map.put("000100000", "nsdk_ic_lane_turn_right_90_gray");
        map.put("000001100", "nsdk_ic_lane_straight");
        map.put("000001000", "nsdk_ic_lane_straight_gray");
        map.put("000000011", "nsdk_ic_lane_turn_around_left");
        map.put("000000010", "nsdk_ic_lane_turn_around_left_gray");
        map.put("010001000", "nsdk_ic_lane_2cross_left_straight_gray");
        map.put("011001000", "nsdk_ic_lane_2cross_turn_left");
        map.put("010001100", "nsdk_ic_lane_2cross_left_straight");
        map.put("000101000", "nsdk_ic_lane_2cross_right_straight_gray");
        map.put("000111000", "nsdk_ic_lane_2cross_turn_right");
        map.put("000101100", "nsdk_ic_lane_2cross_right_straight");
        map.put("010101000", "nsdk_ic_lane_3cross_gray");
        map.put("011101000", "nsdk_ic_lane_3cross_turn_left");
        map.put("010111000", "nsdk_ic_lane_3cross_turn_right");
        map.put("010101100", "nsdk_ic_lane_3cross_straight");
        map.put("010000010", "nsdk_ic_lane_around_and_left_gray");
        map.put("011000010", "nsdk_ic_lane_left_and_around");
        map.put("010000011", "nsdk_ic_lane_around_and_left");
        map.put("010100000", "nsdk_ic_lane_left_and_right_gray");
        map.put("011100000", "nsdk_ic_lane_left_and_right");
        map.put("010110000", "nsdk_ic_lane_right_and_left");
        map.put("000100010", "nsdk_ic_lane_around_and_right_gray");
        map.put("000110010", "nsdk_ic_lane_right_and_around");
        map.put("000100011", "nsdk_ic_lane_around_and_right");
        map.put("000001010", "nsdk_ic_lane_around_and_straight_gray");
        map.put("000001110", "nsdk_ic_lane_straight_and_around");
        map.put("000001011", "nsdk_ic_lane_around_and_straight");
        map.put("010100010", "nsdk_ic_lane_around_left_right_gray");
        map.put("011100010", "nsdk_ic_lane_left_around_right");
        map.put("010110010", "nsdk_ic_lane_right_around_left");
        map.put("010100011", "nsdk_ic_lane_around_left_right");
        map.put("010001010", "nsdk_ic_lane_around_left_straight_gray");
        map.put("011001010", "nsdk_ic_lane_left_around_straight");
        map.put("010001110", "nsdk_ic_lane_straight_left_around");
        map.put("010001011", "nsdk_ic_lane_around_left_straight");
        map.put("000101010", "nsdk_ic_lane_around_right_straight_gray");
        map.put("000111010", "nsdk_ic_lane_right_around_straight");
        map.put("000101110", "nsdk_ic_lane_straight_right_around");
        map.put("000101011", "nsdk_ic_lane_around_right_straight");
        map.put("010101010", "nsdk_ic_lane_around_left_right_straight_gray");
        map.put("011101010", "nsdk_ic_lane_left_around_right_straight");
        map.put("010111010", "nsdk_ic_lane_right_around_left_straight");
        map.put("010101110", "nsdk_ic_lane_straight_around_left_right");
        map.put("010101011", "nsdk_ic_lane_around_left_right_straight");
        map.put("111000000", "nsdk_ic_lane_bus_left");
        map.put("100110000", "nsdk_ic_lane_bus_right");
        map.put("100001100", "nsdk_ic_lane_bus_front");
        map.put("100000011", "nsdk_ic_lane_bus_back");
        map.put("210001000", "nsdk_ic_lane_bus_left_straight_gray");
        map.put("200101000", "nsdk_ic_lane_bus_right_straight_gray");
        map.put("210101000", "nsdk_ic_lane_bus_3cross_gray");
        map.put("210000010", "nsdk_ic_lane_bus_around_and_left_gray");
        map.put("200100010", "nsdk_ic_lane_bus_around_and_right_gray");
        map.put("200001010", "nsdk_ic_lane_bus_around_and_straight_gray");
        map.put("210100010", "nsdk_ic_lane_bus_around_left_right_gray");
        map.put("210001010", "nsdk_ic_lane_bus_around_left_straight_gray");
        map.put("200101010", "nsdk_ic_lane_bus_around_right_straight_gray");
        map.put("210100000", "nsdk_ic_lane_bus_left_and_right_gray");
        map.put("200001000", "nsdk_ic_lane_bus_straight_gray");
        map.put("200000010", "nsdk_ic_lane_bus_turn_around_left_gray");
        map.put("210000000", "nsdk_ic_lane_bus_turn_left_90_gray");
        map.put("200100000", "nsdk_ic_lane_bus_turn_right_90_gray");
    }

    /* JADX INFO: renamed from: c */
    private final void m36734c() {
        HashMap<String, Integer> map = f33753b;
        map.put("011000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_left_90));
        map.put("010000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_left_90_gray));
        map.put("000110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_right_90));
        map.put("000100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_right_90_gray));
        map.put("000001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight));
        map.put("000001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_gray));
        map.put("000000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_around_left));
        map.put("000000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_around_left_gray));
        map.put("010001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_left_straight_gray));
        map.put("011001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_turn_left));
        map.put("010001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_left_straight));
        map.put("011001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_left_straight_bright));
        map.put("000101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_right_straight_gray));
        map.put("000111000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_turn_right));
        map.put("000101100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_right_straight));
        map.put("000111100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_right_straight_bright));
        map.put("010101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_gray));
        map.put("011101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_turn_left));
        map.put("010111000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_turn_right));
        map.put("010101100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_straight));
        map.put("011111100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_bright));
        map.put("010000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_left_gray));
        map.put("011000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_and_around));
        map.put("010000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_left));
        map.put("011000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_left_bright));
        map.put("010100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_and_right_gray));
        map.put("011100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_and_right));
        map.put("010110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_and_left));
        map.put("011110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_and_right_bright));
        map.put("000100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_right_gray));
        map.put("000110010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_and_around));
        map.put("000100011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_right));
        map.put("000110011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_right_bright));
        map.put("000001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_straight_gray));
        map.put("000001110", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_and_around));
        map.put("000001011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_straight));
        map.put("000001111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_straight_bright));
        map.put("010100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_gray));
        map.put("011100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_around_right));
        map.put("010110010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_around_left));
        map.put("010100011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right));
        map.put("011110011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_bright));
        map.put("010001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_straight_gray));
        map.put("011001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_around_straight));
        map.put("010001110", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_left_around));
        map.put("010001011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_straight));
        map.put("011001111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_straight_bright));
        map.put("000101010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_right_straight_gray));
        map.put("000111010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_around_straight));
        map.put("000101110", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_right_around));
        map.put("000101011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_right_straight));
        map.put("000111111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_right_straight_bright));
        map.put("010101010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_straight_gray));
        map.put("011101010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_around_right_straight));
        map.put("010111010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_around_left_straight));
        map.put("010101110", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_around_left_right));
        map.put("010101011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_straight));
        map.put("011111111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_straight_bright));
        map.put("200001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_straight_gray));
        map.put("100001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_front));
        map.put("200000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_around_left_gray));
        map.put("100000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_back));
        map.put("210000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_left_90_gray));
        map.put("111000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_left));
        map.put("200100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_right_90_gray));
        map.put("100110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_right));
        map.put("210001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_left_straight_gray));
        map.put("111001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_2cross_left_straight_bright));
        map.put("200101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_right_straight_gray));
        map.put("100111100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_2cross_right_straight_bright));
        map.put("210101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_3cross_gray));
        map.put("111111100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_3cross_bright));
        map.put("210000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_left_gray));
        map.put("111000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_left_bright));
        map.put("200100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_right_gray));
        map.put("100110011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_right_bright));
        map.put("200001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_straight_gray));
        map.put("100001111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_straight_bright));
        map.put("210100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_left_right_gray));
        map.put("111110011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_left_right_bright));
        map.put("210001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_left_straight_gray));
        map.put("111001111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_left_straight_bright));
        map.put("200101010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_right_straight_gray));
        map.put("100111111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_right_straight_bright));
        map.put("210100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_left_and_right_gray));
        map.put("200001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_straight_gray));
        map.put("200000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_around_left_gray));
        map.put("210000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_left_90_gray));
        map.put("200100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_right_90_gray));
        map.put("111110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_left_and_right_bright));
        m36729a();
        m36732b();
    }

    /* JADX INFO: renamed from: b */
    private final int m36730b(RGLineItem rGLineItem, int i10) {
        boolean z10;
        boolean z11;
        if (rGLineItem == null) {
            LogUtil.m37974e("RGLaneInfoHelper", "parseSpecialLaneLine->item = null,return -1!");
            return -1;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneInfoHelper", "parseSpecialLaneLine->RGLineItem:" + rGLineItem);
        }
        if (rGLineItem.isORNLane) {
            return C4662R.drawable.nsdk_ic_lane_winter_olympic_text;
        }
        if (rGLineItem.isBusLaneTextBright) {
            return C4662R.drawable.nsdk_ic_lane_bus_text;
        }
        if (rGLineItem.isVariableBright) {
            if (i10 == 0) {
                return C4662R.drawable.nsdk_ic_lane_variable_bright;
            }
            if (rGLineItem.isLeftBright) {
                return C4662R.drawable.nsdk_ic_lane_changable_left_bright;
            }
            if (rGLineItem.isRightBright) {
                return C4662R.drawable.nsdk_ic_lane_changable_right_bright;
            }
            if (rGLineItem.isFrontBright) {
                return C4662R.drawable.nsdk_ic_lane_changable_front_bright;
            }
            if (rGLineItem.isBackBright) {
                return C4662R.drawable.nsdk_ic_lane_changable_back_bright;
            }
            return C4662R.drawable.nsdk_ic_lane_variable_bright;
        }
        if (rGLineItem.isVariable) {
            if (i10 == 0) {
                return C4662R.drawable.nsdk_ic_lane_variable;
            }
            boolean z12 = rGLineItem.isLeft;
            if ((z12 && rGLineItem.isRight) || ((z12 && rGLineItem.isFront) || ((z12 && rGLineItem.isBack) || (((z10 = rGLineItem.isRight) && rGLineItem.isBack) || ((z10 && rGLineItem.isFront) || ((z11 = rGLineItem.isFront) && rGLineItem.isBack)))))) {
                return C4662R.drawable.nsdk_ic_lane_variable;
            }
            if (z12) {
                return C4662R.drawable.nsdk_ic_lane_changable_left;
            }
            if (z10) {
                return C4662R.drawable.nsdk_ic_lane_changable_right;
            }
            if (z11) {
                return C4662R.drawable.nsdk_ic_lane_changable_front;
            }
            if (rGLineItem.isBack) {
                return C4662R.drawable.nsdk_ic_lane_changable_back;
            }
            return C4662R.drawable.nsdk_ic_lane_variable;
        }
        if (rGLineItem.isHov) {
            return C4662R.drawable.nsdk_ic_lane_hov;
        }
        if (rGLineItem.isHovBright) {
            return C4662R.drawable.nsdk_ic_lane_hov_bright;
        }
        if (rGLineItem.isTidalTextBright) {
            return C4662R.drawable.nsdk_ic_lane_tidal_text_bright;
        }
        if (rGLineItem.isTidalText) {
            return C4662R.drawable.nsdk_ic_lane_tidal_text;
        }
        if (rGLineItem.isTidalAvailableBright) {
            return C4662R.drawable.nsdk_ic_lane_tidal_available_bright;
        }
        if (rGLineItem.isTidalAvailable) {
            return C4662R.drawable.nsdk_ic_lane_tidal_available;
        }
        if (rGLineItem.isTidalFrontBright) {
            if (rGLineItem.isLeft) {
                return C4662R.drawable.nsdk_ic_lane_tidal_left_bright;
            }
            if (rGLineItem.isRight) {
                return C4662R.drawable.nsdk_ic_lane_tidal_right_bright;
            }
            if (rGLineItem.isFront) {
                return C4662R.drawable.nsdk_ic_lane_tidal_front_bright;
            }
            if (rGLineItem.isBack) {
                return C4662R.drawable.nsdk_ic_lane_tidal_back_bright;
            }
        } else if (rGLineItem.isTidalFront) {
            if (rGLineItem.isLeft) {
                return C4662R.drawable.nsdk_ic_lane_tidal_left;
            }
            if (rGLineItem.isRight) {
                return C4662R.drawable.nsdk_ic_lane_tidal_right;
            }
            if (rGLineItem.isFront) {
                return C4662R.drawable.nsdk_ic_lane_tidal_front;
            }
            if (rGLineItem.isBack) {
                return C4662R.drawable.nsdk_ic_lane_tidal_back;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    private final String m36731b(RGLineItem rGLineItem) {
        if (rGLineItem == null) {
            LogUtil.m37974e("RGLaneInfoHelper", "parseSpecialLaneLine->item = null,return -1!");
            return null;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGLaneInfoHelper", "parseSpecialLaneLine->RGLineItem:" + rGLineItem);
        }
        if (rGLineItem.isORNLane) {
            return "nsdk_ic_lane_winter_olympic_text";
        }
        if (rGLineItem.isBusLaneTextBright) {
            return "nsdk_ic_lane_bus_text";
        }
        if (rGLineItem.isVariableBright) {
            return "nsdk_ic_lane_variable_bright";
        }
        if (rGLineItem.isVariable) {
            return "nsdk_ic_lane_variable";
        }
        if (rGLineItem.isHov) {
            return "nsdk_ic_lane_hov";
        }
        if (rGLineItem.isHovBright) {
            return "nsdk_ic_lane_hov_bright";
        }
        if (rGLineItem.isTidalTextBright) {
            return "nsdk_ic_lane_tidal_text_bright";
        }
        if (rGLineItem.isTidalText) {
            return "nsdk_ic_lane_tidal_text";
        }
        if (rGLineItem.isTidalAvailableBright) {
            return "nsdk_ic_lane_tidal_available_bright";
        }
        if (rGLineItem.isTidalAvailable) {
            return "nsdk_ic_lane_tidal_available";
        }
        if (rGLineItem.isTidalFrontBright) {
            if (rGLineItem.isLeft) {
                return "nsdk_ic_lane_tidal_left_bright";
            }
            if (rGLineItem.isRight) {
                return "nsdk_ic_lane_tidal_right_bright";
            }
            if (rGLineItem.isFront) {
                return "nsdk_ic_lane_tidal_front_bright";
            }
            if (rGLineItem.isBack) {
                return "nsdk_ic_lane_tidal_back_bright";
            }
        } else if (rGLineItem.isTidalFront) {
            if (rGLineItem.isLeft) {
                return "nsdk_ic_lane_tidal_left";
            }
            if (rGLineItem.isRight) {
                return "nsdk_ic_lane_tidal_right";
            }
            if (rGLineItem.isFront) {
                return "nsdk_ic_lane_tidal_front";
            }
            if (rGLineItem.isBack) {
                return "nsdk_ic_lane_tidal_back";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final int m36727a(String str, int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneInfoHelper", "getImageID-->itemID = " + str + ", driveHabit = " + i10);
        }
        int iIntValue = 99;
        if (TextUtils.isEmpty(str)) {
            return 99;
        }
        str.getClass();
        if (i10 == 1) {
            str = f33756e.m36763a(str);
            str.getClass();
        }
        if (!z10) {
            HashMap<String, Integer> map = f33753b;
            if ((map != null ? Boolean.valueOf(map.containsKey(str)) : null).booleanValue()) {
                Integer num = map.get(str);
                num.getClass();
                iIntValue = num.intValue();
            }
        } else {
            HashMap<String, Integer> map2 = f33754c;
            if ((map2 != null ? Boolean.valueOf(map2.containsKey(str)) : null).booleanValue()) {
                Integer num2 = map2.get(str);
                num2.getClass();
                iIntValue = num2.intValue();
            }
        }
        LogUtil.m37974e("RGLaneInfoHelper", "getImageID id is " + iIntValue);
        return iIntValue;
    }

    /* JADX INFO: renamed from: c */
    private final int m36733c(RGLineItem rGLineItem, int i10) {
        boolean z10;
        boolean z11;
        if (rGLineItem == null) {
            LogUtil.m37974e("RGLaneInfoHelper", "parseSpecialLaneLine->item = null,return -1!");
            return -1;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneInfoHelper", "parseSpecialLaneLine->RGLineItem:" + rGLineItem);
        }
        if (rGLineItem.isORNLane) {
            return C4662R.drawable.nsdk_3d_ic_lane_winter_olympic_text;
        }
        if (rGLineItem.isBusLaneTextBright) {
            return C4662R.drawable.nsdk_3d_ic_lane_bus_text;
        }
        if (rGLineItem.isVariableBright) {
            if (i10 == 0) {
                return C4662R.drawable.nsdk_3d_ic_lane_variable_bright;
            }
            if (rGLineItem.isLeftBright) {
                return C4662R.drawable.nsdk_3d_ic_lane_changable_left_bright;
            }
            if (rGLineItem.isRightBright) {
                return C4662R.drawable.nsdk_3d_ic_lane_changable_right_bright;
            }
            if (rGLineItem.isFrontBright) {
                return C4662R.drawable.nsdk_3d_ic_lane_changable_front_bright;
            }
            if (rGLineItem.isBackBright) {
                return C4662R.drawable.nsdk_3d_ic_lane_changable_back_bright;
            }
            return C4662R.drawable.nsdk_3d_ic_lane_variable_bright;
        }
        if (rGLineItem.isVariable) {
            if (i10 == 0) {
                return C4662R.drawable.nsdk_3d_ic_lane_variable;
            }
            boolean z12 = rGLineItem.isLeft;
            if ((z12 && rGLineItem.isRight) || ((z12 && rGLineItem.isFront) || ((z12 && rGLineItem.isBack) || (((z10 = rGLineItem.isRight) && rGLineItem.isBack) || ((z10 && rGLineItem.isFront) || ((z11 = rGLineItem.isFront) && rGLineItem.isBack)))))) {
                return C4662R.drawable.nsdk_3d_ic_lane_variable;
            }
            if (z12) {
                return C4662R.drawable.nsdk_3d_ic_lane_changable_left;
            }
            if (z10) {
                return C4662R.drawable.nsdk_3d_ic_lane_changable_right;
            }
            if (z11) {
                return C4662R.drawable.nsdk_3d_ic_lane_changable_front;
            }
            if (rGLineItem.isBack) {
                return C4662R.drawable.nsdk_3d_ic_lane_changable_back;
            }
            return C4662R.drawable.nsdk_3d_ic_lane_variable;
        }
        if (rGLineItem.isHov) {
            return C4662R.drawable.nsdk_3d_ic_lane_hov;
        }
        if (rGLineItem.isHovBright) {
            return C4662R.drawable.nsdk_3d_ic_lane_hov_bright;
        }
        if (rGLineItem.isTidalTextBright) {
            return C4662R.drawable.nsdk_3d_ic_lane_tidal_text_bright;
        }
        if (rGLineItem.isTidalText) {
            return C4662R.drawable.nsdk_3d_ic_lane_tidal_text;
        }
        if (rGLineItem.isTidalAvailableBright) {
            return C4662R.drawable.nsdk_3d_ic_lane_tidal_available_bright;
        }
        if (rGLineItem.isTidalAvailable) {
            return C4662R.drawable.nsdk_3d_ic_lane_tidal_available;
        }
        if (rGLineItem.isTidalFrontBright) {
            if (rGLineItem.isLeft) {
                return C4662R.drawable.nsdk_3d_ic_lane_tidal_left_bright;
            }
            if (rGLineItem.isRight) {
                return C4662R.drawable.nsdk_3d_ic_lane_tidal_right_bright;
            }
            if (rGLineItem.isFront) {
                return C4662R.drawable.nsdk_3d_ic_lane_tidal_front_bright;
            }
            if (rGLineItem.isBack) {
                return C4662R.drawable.nsdk_3d_ic_lane_tidal_back_bright;
            }
        } else if (rGLineItem.isTidalFront) {
            if (rGLineItem.isLeft) {
                return C4662R.drawable.nsdk_3d_ic_lane_tidal_left;
            }
            if (rGLineItem.isRight) {
                return C4662R.drawable.nsdk_3d_ic_lane_tidal_right;
            }
            if (rGLineItem.isFront) {
                return C4662R.drawable.nsdk_3d_ic_lane_tidal_front;
            }
            if (rGLineItem.isBack) {
                return C4662R.drawable.nsdk_3d_ic_lane_tidal_back;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private final String m36728a(String str, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneInfoHelper", "getImageName-->itemID = " + str + ", driveHabit = " + i10);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i10 == 1) {
            str = f33756e.m36763a(str);
        }
        HashMap<String, String> map = f33755d;
        String str2 = (map != null ? Boolean.valueOf(map.containsKey(str)) : null).booleanValue() ? map.get(str) : null;
        LogUtil.m37974e("RGLaneInfoHelper", "getImageID id is " + str2);
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m36736a(RGLineItem rGLineItem) {
        int i10;
        if (rGLineItem == null) {
            return "0";
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = rGLineItem.isBusLaneBright;
        if (z10 && rGLineItem.isBusLine) {
            i10 = 1;
        } else {
            i10 = (!rGLineItem.isBusLine || z10) ? 0 : 2;
        }
        stringBuffer.append(i10);
        stringBuffer.append(rGLineItem.isLeft ? 1 : 0);
        stringBuffer.append(rGLineItem.isLeftBright ? 1 : 0);
        stringBuffer.append(rGLineItem.isRight ? 1 : 0);
        stringBuffer.append(rGLineItem.isRightBright ? 1 : 0);
        stringBuffer.append(rGLineItem.isFront ? 1 : 0);
        stringBuffer.append(rGLineItem.isFrontBright ? 1 : 0);
        stringBuffer.append(rGLineItem.isBack ? 1 : 0);
        stringBuffer.append(rGLineItem.isBackBright ? 1 : 0);
        LogUtil.m37974e("RGLaneInfoNewModel", "parseItemToLong long is " + ((Object) stringBuffer));
        String string = stringBuffer.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: a */
    public final String m36737a(RGLineItem rGLineItem, int i10) {
        String strM36731b = m36731b(rGLineItem);
        return strM36731b != null ? strM36731b : m36728a(m36736a(rGLineItem), i10);
    }

    /* JADX INFO: renamed from: a */
    public final int m36735a(RGLineItem rGLineItem, int i10, int i11, boolean z10) {
        int iM36733c;
        if (!z10) {
            iM36733c = m36730b(rGLineItem, i10);
        } else {
            iM36733c = m36733c(rGLineItem, i10);
        }
        return iM36733c > -1 ? iM36733c : m36727a(m36736a(rGLineItem), i11, z10);
    }
}
