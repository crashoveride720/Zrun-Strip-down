package com.baidu.p055ar;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.p055ar.arplay.representation.Number3D;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.jm */
/* JADX INFO: loaded from: classes.dex */
public class C3244jm {
    /* JADX INFO: renamed from: a */
    private static C3245jn m14271a(JSONObject jSONObject, String str) {
        C3245jn c3245jn = new C3245jn();
        try {
            if (str.length() > 0) {
                c3245jn.setPath(str.substring(0, str.lastIndexOf(47)));
            }
            if (jSONObject.has("id")) {
                c3245jn.setId(jSONObject.getString("id"));
            }
            if (jSONObject.has("name")) {
                c3245jn.setName(jSONObject.getString("name"));
            }
            if (jSONObject.has("model_path")) {
                c3245jn.m14281bT(jSONObject.getString("model_path"));
            }
            if (jSONObject.has("template_width")) {
                c3245jn.m14278O(jSONObject.getInt("template_width"));
            }
            if (jSONObject.has("template_height")) {
                c3245jn.m14279P(jSONObject.getInt("template_height"));
            }
            if (jSONObject.has("target_width")) {
                c3245jn.setTargetWidth(jSONObject.getInt("target_width"));
            }
            if (jSONObject.has("target_height")) {
                c3245jn.setTargetHeight(jSONObject.getInt("target_height"));
            }
            if (jSONObject.has("centre_pos")) {
                c3245jn.m14280a(m14275bS(jSONObject.getString("centre_pos")));
            }
            return c3245jn;
        } catch (Exception e10) {
            e10.printStackTrace();
            return c3245jn;
        }
    }

    /* JADX INFO: renamed from: bP */
    public static C3247jp m14272bP(String str) {
        File file = new File(str, "res/default.json");
        File file2 = new File(str, "targets.json");
        C3247jp c3247jpM14273bQ = file.exists() ? m14273bQ(file.getAbsolutePath()) : null;
        return (c3247jpM14273bQ == null && file2.exists()) ? m14274bR(file2.getAbsolutePath()) : c3247jpM14273bQ;
    }

    /* JADX INFO: renamed from: bQ */
    private static C3247jp m14273bQ(String str) {
        String strM14482cm = C3271km.m14482cm(str);
        C3247jp c3247jp = null;
        if (TextUtils.isEmpty(strM14482cm)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM14482cm);
            if (jSONObject.has("ar_configs")) {
                JSONArray jSONArray = jSONObject.getJSONArray("ar_configs");
                if (jSONArray.length() != 0) {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(0);
                    if (jSONObject2.has("ar_target")) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("ar_target");
                        C3247jp c3247jp2 = new C3247jp();
                        try {
                            if (jSONObject3.has("targets")) {
                                JSONArray jSONArray2 = jSONObject3.getJSONArray("targets");
                                ArrayList arrayList = new ArrayList();
                                for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                                    try {
                                        arrayList.add(m14271a((JSONObject) jSONArray2.get(i10), str));
                                    } catch (Exception e10) {
                                        e10.printStackTrace();
                                    }
                                }
                                c3247jp2.m14309l(arrayList);
                            }
                            if (jSONObject3.has("UI")) {
                                c3247jp2.m14304a(m14276m(jSONObject3.getJSONObject("UI")));
                            }
                            if (!jSONObject.has("service")) {
                                return c3247jp2;
                            }
                            c3247jp2.m14305a(m14277n(jSONObject.getJSONObject("service")));
                            return c3247jp2;
                        } catch (Exception e11) {
                            e = e11;
                            c3247jp = c3247jp2;
                            e.printStackTrace();
                            return c3247jp;
                        }
                    }
                }
            }
            return null;
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* JADX INFO: renamed from: bR */
    private static C3247jp m14274bR(String str) {
        String strM14482cm = C3271km.m14482cm(str);
        if (TextUtils.isEmpty(strM14482cm)) {
            return null;
        }
        try {
            C3247jp c3247jp = new C3247jp();
            JSONObject jSONObject = new JSONObject(strM14482cm);
            if (jSONObject.has("targets")) {
                JSONArray jSONArray = jSONObject.getJSONArray("targets");
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    try {
                        arrayList.add(m14271a((JSONObject) jSONArray.get(i10), str));
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                c3247jp.m14309l(arrayList);
            }
            if (jSONObject.has("UI")) {
                c3247jp.m14304a(m14276m(jSONObject.getJSONObject("UI")));
            }
            if (jSONObject.has("service")) {
                c3247jp.m14305a(m14277n(jSONObject.getJSONObject("service")));
            }
            return c3247jp;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: bS */
    private static Number3D m14275bS(String str) {
        Number3D number3D = new Number3D();
        try {
            String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
            number3D.setAll(Float.valueOf(strArrSplit[0]).floatValue(), Float.valueOf(strArrSplit[1]).floatValue(), Float.valueOf(strArrSplit[2]).floatValue());
            return number3D;
        } catch (Exception e10) {
            e10.printStackTrace();
            return number3D;
        }
    }

    /* JADX INFO: renamed from: m */
    private static C3246jo m14276m(JSONObject jSONObject) {
        int i10;
        C3246jo c3246jo = new C3246jo();
        try {
            if (jSONObject.has("udt_tip_simple")) {
                c3246jo.m14289bU(jSONObject.getString("udt_tip_simple"));
            }
            if (jSONObject.has("udt_tip_detail")) {
                c3246jo.m14290bV(jSONObject.getString("udt_tip_detail"));
            }
            if (jSONObject.has("hint")) {
                c3246jo.m14291bW(jSONObject.getString("hint"));
            }
            if (jSONObject.has("too_far_hint")) {
                c3246jo.m14292bX(jSONObject.getString("too_far_hint"));
            }
            if (jSONObject.has("too_near_hint")) {
                c3246jo.m14293bY(jSONObject.getString("too_near_hint"));
            }
            if (jSONObject.has("not_find_hint")) {
                c3246jo.m14294bZ(jSONObject.getString("not_find_hint"));
            }
            if (jSONObject.has("far_threshold")) {
                c3246jo.m14288b(Float.parseFloat(jSONObject.getString("far_threshold")));
            }
            if (jSONObject.has("near_threshold")) {
                c3246jo.m14295c(Float.parseFloat(jSONObject.getString("near_threshold")));
            }
            if (jSONObject.has("case_type") && (i10 = Integer.parseInt(jSONObject.getString("case_type"))) >= 0 && i10 < C3247jp.a.values().length) {
                c3246jo.m14287a(C3247jp.a.values()[i10]);
            }
            if (jSONObject.has("udt_mode")) {
                c3246jo.m14284R(Integer.parseInt(jSONObject.getString("udt_mode")));
            }
            if (jSONObject.has("help_url")) {
                c3246jo.m14296ca(jSONObject.getString("help_url"));
            }
            if (jSONObject.has("help_url_show_once")) {
                c3246jo.m14283Q(Integer.parseInt(jSONObject.getString("help_url_show_once")));
            }
            if (jSONObject.has("help_url_show_once")) {
                c3246jo.m14283Q(Integer.parseInt(jSONObject.getString("help_url_show_once")));
            }
            if (jSONObject.has("slam_texture_tip")) {
                c3246jo.m14297cb(jSONObject.getString("slam_texture_tip"));
            }
            if (jSONObject.has("help_url")) {
                c3246jo.m14298cc(jSONObject.getString("help_url"));
            }
            if (jSONObject.has("slam_device_orientation_tip")) {
                c3246jo.m14299cd(jSONObject.getString("slam_device_orientation_tip"));
            }
            if (jSONObject.has("image_target_path")) {
                c3246jo.m14300ce(jSONObject.getString("image_target_path"));
            }
            if (jSONObject.has("hide_shot_immediately")) {
                c3246jo.m14285S(jSONObject.getInt("hide_shot_immediately"));
            }
            if (jSONObject.has("show_tips_by_case")) {
                c3246jo.m14286T(jSONObject.getInt("show_tips_by_case"));
            }
            return c3246jo;
        } catch (Exception e10) {
            e10.printStackTrace();
            return c3246jo;
        }
    }

    /* JADX INFO: renamed from: n */
    public static C3248jq m14277n(JSONObject jSONObject) {
        C3248jq c3248jq = new C3248jq();
        try {
            if (!jSONObject.has("open_track_service")) {
                return c3248jq;
            }
            c3248jq.m14310U(jSONObject.getInt("open_track_service"));
            return c3248jq;
        } catch (Exception e10) {
            e10.printStackTrace();
            return c3248jq;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX INFO: renamed from: a */
    public static Bitmap m14270a(C3247jp c3247jp, String str) {
        Bitmap bitmapDecodeFile = null;
        if (c3247jp != null) {
            try {
                if (c3247jp.m14307gu() != null) {
                    String strM14303gs = c3247jp.m14307gu().m14303gs();
                    if (TextUtils.isEmpty(strM14303gs)) {
                        return null;
                    }
                    String str2 = str + File.separator + strM14303gs;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    boolean z10 = true;
                    options.inJustDecodeBounds = true;
                    bitmapDecodeFile = BitmapFactory.decodeFile(str2, options);
                    int i10 = options.outWidth;
                    int i11 = options.outHeight;
                    if (i11 > i10) {
                        if (i11 > 900) {
                            options.inJustDecodeBounds = false;
                            bitmapDecodeFile = m14269a(options, false, str2);
                        } else {
                            z10 = false;
                        }
                    } else if (i10 > 500) {
                        options.inJustDecodeBounds = false;
                        bitmapDecodeFile = m14269a(options, true, str2);
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        return bitmapDecodeFile;
                    }
                    options.inJustDecodeBounds = false;
                    return BitmapFactory.decodeFile(str2, options);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return bitmapDecodeFile;
    }

    /* JADX INFO: renamed from: a */
    private static Bitmap m14269a(BitmapFactory.Options options, boolean z10, String str) {
        float f10;
        int i10;
        int i11;
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        float f11 = ((i12 * 1.0f) / i13) * 1.0f;
        if (z10) {
            i11 = 500;
            f10 = i12 / 500;
            i10 = (int) (500 / f11);
        } else {
            f10 = i13 / BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE;
            int i14 = (int) (BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE * f11);
            i10 = 900;
            i11 = i14;
        }
        options.outWidth = i11;
        options.outHeight = i10;
        options.inSampleSize = (int) f10;
        return BitmapFactory.decodeFile(str, options);
    }
}
