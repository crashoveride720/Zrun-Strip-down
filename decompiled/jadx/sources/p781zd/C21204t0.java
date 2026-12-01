package p781zd;

import ae.C0195o;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.u54;
import com.google.android.gms.internal.ads.w64;
import com.google.android.gms.internal.ads.z43;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;

/* JADX INFO: renamed from: zd.t0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21204t0 {
    /* JADX INFO: renamed from: a */
    public static boolean m98973a(int i10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43423E4)).booleanValue()) {
            return ((Boolean) C19327a0.m93451c().m58502d(b40.f43440F4)).booleanValue() || i10 <= 15299999;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x012e  */
    /* JADX WARN: Code duplicated, block: B:34:0x013b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0150  */
    /* JADX WARN: Code duplicated, block: B:46:0x0158  */
    /* JADX WARN: Code duplicated, block: B:48:0x015e A[Catch: JSONException -> 0x014e, TRY_LEAVE, TryCatch #7 {JSONException -> 0x014e, blocks: (B:31:0x0130, B:40:0x014a, B:48:0x015e, B:47:0x015a), top: B:73:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0181 A[Catch: Exception -> 0x019c, TRY_LEAVE, TryCatch #1 {Exception -> 0x019c, blocks: (B:53:0x017b, B:55:0x0181), top: B:67:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:67:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static JSONObject m98974b(Context context, View view) {
        int i10;
        ViewParent parent;
        String str;
        ViewGroup.LayoutParams layoutParams;
        int iHashCode;
        JSONObject jSONObjectM98984l;
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            int i11 = 1;
            try {
                int[] iArrM98979g = m98979g(view);
                int[] iArr = {view.getMeasuredWidth(), view.getMeasuredHeight()};
                ViewParent parent2 = view.getParent();
                while (parent2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent2;
                    i10 = i11;
                    try {
                        iArr[0] = Math.min(viewGroup.getMeasuredWidth(), iArr[0]);
                        iArr[i10] = Math.min(viewGroup.getMeasuredHeight(), iArr[i10]);
                        parent2 = parent2.getParent();
                        i11 = i10;
                    } catch (Exception unused) {
                        int i12 = C21183m1.f102850b;
                        C0195o.m907f("Unable to get native ad view bounding box");
                        parent = view.getParent();
                        if (parent != null) {
                            try {
                                str = (String) parent.getClass().getMethod("getTemplateTypeName", null).invoke(parent, null);
                            } catch (IllegalAccessException e10) {
                                e = e10;
                                int i13 = C21183m1.f102850b;
                                C0195o.m905d("Cannot access method getTemplateTypeName: ", e);
                                str = "";
                            } catch (NoSuchMethodException unused2) {
                                str = "";
                            } catch (SecurityException e11) {
                                e = e11;
                                int i14 = C21183m1.f102850b;
                                C0195o.m905d("Cannot access method getTemplateTypeName: ", e);
                                str = "";
                            } catch (InvocationTargetException e12) {
                                e = e12;
                                int i15 = C21183m1.f102850b;
                                C0195o.m905d("Cannot access method getTemplateTypeName: ", e);
                                str = "";
                            }
                        } else {
                            str = "";
                        }
                        iHashCode = str.hashCode();
                        if (iHashCode != -2066603854) {
                            if (iHashCode != 2019754500) {
                                jSONObject.put("native_template_type", 0);
                            } else {
                                jSONObject.put("native_template_type", 2);
                            }
                        } else if (str.equals("small_template")) {
                            jSONObject.put("native_template_type", i10);
                        } else {
                            jSONObject.put("native_template_type", 0);
                        }
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44161u9)).booleanValue()) {
                            try {
                                layoutParams = view.getLayoutParams();
                                if (layoutParams != null) {
                                    jSONObject.put("view_width_layout_type", m98985m(layoutParams.width) - 1);
                                    jSONObject.put("view_height_layout_type", m98985m(layoutParams.height) - 1);
                                }
                            } catch (Exception unused3) {
                                C21183m1.m98902k("Unable to get native ad view layout types");
                            }
                        }
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44233y9)).booleanValue()) {
                            try {
                                jSONObject.put("alpha", view.getAlpha());
                            } catch (JSONException e13) {
                                int i16 = C21183m1.f102850b;
                                C0195o.m905d("Could not log container view alpha signal to JSON", e13);
                            }
                        }
                        return jSONObject;
                    }
                }
                i10 = i11;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("width", C19466x.m93622a().m868l(context, view.getMeasuredWidth()));
                jSONObject2.put("height", C19466x.m93622a().m868l(context, view.getMeasuredHeight()));
                jSONObject2.put("x", C19466x.m93622a().m868l(context, iArrM98979g[0]));
                jSONObject2.put("y", C19466x.m93622a().m868l(context, iArrM98979g[i10]));
                jSONObject2.put("maximum_visible_width", C19466x.m93622a().m868l(context, iArr[0]));
                jSONObject2.put("maximum_visible_height", C19466x.m93622a().m868l(context, iArr[i10]));
                jSONObject2.put("relative_to", "window");
                jSONObject.put("frame", jSONObject2);
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    jSONObjectM98984l = m98984l(context, rect);
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("width", 0);
                    jSONObject3.put("height", 0);
                    jSONObject3.put("x", C19466x.m93622a().m868l(context, iArrM98979g[0]));
                    jSONObject3.put("y", C19466x.m93622a().m868l(context, iArrM98979g[i10]));
                    jSONObject3.put("relative_to", "window");
                    jSONObjectM98984l = jSONObject3;
                }
                jSONObject.put("visible_bounds", jSONObjectM98984l);
            } catch (Exception unused4) {
                i10 = i11;
            }
            parent = view.getParent();
            if (parent != null) {
                str = (String) parent.getClass().getMethod("getTemplateTypeName", null).invoke(parent, null);
            } else {
                str = "";
            }
            try {
                iHashCode = str.hashCode();
                if (iHashCode != -2066603854) {
                    if (iHashCode != 2019754500 && str.equals("medium_template")) {
                        jSONObject.put("native_template_type", 2);
                    } else {
                        jSONObject.put("native_template_type", 0);
                    }
                } else if (str.equals("small_template")) {
                    jSONObject.put("native_template_type", i10);
                } else {
                    jSONObject.put("native_template_type", 0);
                }
            } catch (JSONException e14) {
                int i17 = C21183m1.f102850b;
                C0195o.m905d("Could not log native template signal to JSON", e14);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44161u9)).booleanValue()) {
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    jSONObject.put("view_width_layout_type", m98985m(layoutParams.width) - 1);
                    jSONObject.put("view_height_layout_type", m98985m(layoutParams.height) - 1);
                }
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44233y9)).booleanValue()) {
                jSONObject.put("alpha", view.getAlpha());
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m98975c(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44089q9)).booleanValue()) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44107r9)).booleanValue()) {
                        C19070s.m92441g();
                        jSONObject.put("contained_in_scroll_view", C21148d2.m98812a(view) != 0);
                    }
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44125s9)).booleanValue()) {
                        C19070s.m92441g();
                        jSONObject.put("scroll_view_type", C21148d2.m98812a(view));
                        return jSONObject;
                    }
                } else {
                    C19070s.m92441g();
                    ViewParent parent = view.getParent();
                    while (parent != null && !(parent instanceof AdapterView)) {
                        parent = parent.getParent();
                    }
                    jSONObject.put("contained_in_scroll_view", (parent == null ? -1 : ((AdapterView) parent).getPositionForView(view)) != -1);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m98976d(Context context, View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                C19070s.m92441g();
                jSONObject.put("can_show_on_lock_screen", C21148d2.m98811Z(view));
                C19070s.m92441g();
                jSONObject.put("is_keyguard_locked", C21148d2.m98824g(context));
                return jSONObject;
            } catch (JSONException unused) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Unable to get lock screen information");
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: e */
    public static JSONObject m98977e(Context context, Map map, Map map2, View view, ImageView.ScaleType scaleType) {
        String str;
        String str2;
        Iterator it;
        JSONObject jSONObject;
        ViewGroup.LayoutParams layoutParams;
        String str3 = "ad_view";
        String str4 = "relative_to";
        JSONObject jSONObject2 = new JSONObject();
        if (map != null && view != null) {
            int[] iArrM98979g = m98979g(view);
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                View view2 = (View) ((WeakReference) entry.getValue()).get();
                if (view2 != null) {
                    int[] iArrM98979g2 = m98979g(view2);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    int[] iArr = iArrM98979g;
                    try {
                        it = it2;
                        try {
                            jSONObject4.put("width", C19466x.m93622a().m868l(context, view2.getMeasuredWidth()));
                            jSONObject4.put("height", C19466x.m93622a().m868l(context, view2.getMeasuredHeight()));
                            jSONObject4.put("x", C19466x.m93622a().m868l(context, iArrM98979g2[0] - iArr[0]));
                            jSONObject4.put("y", C19466x.m93622a().m868l(context, iArrM98979g2[1] - iArr[1]));
                            jSONObject4.put(str4, str3);
                            jSONObject3.put("frame", jSONObject4);
                            Rect rect = new Rect();
                            if (view2.getLocalVisibleRect(rect)) {
                                jSONObject = m98984l(context, rect);
                            } else {
                                jSONObject = new JSONObject();
                                jSONObject.put("width", 0);
                                jSONObject.put("height", 0);
                                jSONObject.put("x", C19466x.m93622a().m868l(context, iArrM98979g2[0] - iArr[0]));
                                jSONObject.put("y", C19466x.m93622a().m868l(context, iArrM98979g2[1] - iArr[1]));
                                jSONObject.put(str4, str3);
                            }
                            jSONObject3.put("visible_bounds", jSONObject);
                            if (((String) entry.getKey()).equals("3010")) {
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44143t9)).booleanValue()) {
                                    jSONObject3.put("mediaview_graphics_matrix", view2.getMatrix().toShortString());
                                }
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44161u9)).booleanValue() && (layoutParams = view2.getLayoutParams()) != null) {
                                    jSONObject3.put("view_width_layout_type", m98985m(layoutParams.width) - 1);
                                    jSONObject3.put("view_height_layout_type", m98985m(layoutParams.height) - 1);
                                }
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44215x9)).booleanValue()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(Integer.valueOf(view2.getId()));
                                    for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        arrayList.add(Integer.valueOf(((View) parent).getId()));
                                    }
                                    jSONObject3.put("view_path", TextUtils.join(WatchConstant.FAT_FS_ROOT, arrayList));
                                }
                                if (scaleType != null) {
                                    jSONObject3.put("mediaview_scale_type", scaleType.ordinal());
                                }
                            }
                            if (view2 instanceof TextView) {
                                TextView textView = (TextView) view2;
                                jSONObject3.put("text_color", textView.getCurrentTextColor());
                                str = str3;
                                str2 = str4;
                                try {
                                    jSONObject3.put("font_size", textView.getTextSize());
                                    jSONObject3.put(TextBundle.TEXT_ENTRY, textView.getText());
                                } catch (JSONException unused) {
                                    int i10 = C21183m1.f102850b;
                                    C0195o.m907f("Unable to get asset views information");
                                }
                            } else {
                                str = str3;
                                str2 = str4;
                            }
                            jSONObject3.put("is_clickable", map2 != null && map2.containsKey(entry.getKey()) && view2.isClickable());
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44233y9)).booleanValue()) {
                                jSONObject3.put("alpha", view2.getAlpha());
                            }
                            jSONObject2.put((String) entry.getKey(), jSONObject3);
                        } catch (JSONException unused2) {
                            str = str3;
                            str2 = str4;
                        }
                    } catch (JSONException unused3) {
                        str = str3;
                        str2 = str4;
                        it = it2;
                    }
                    it2 = it;
                    iArrM98979g = iArr;
                    str3 = str;
                    str4 = str2;
                }
            }
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: f */
    public static JSONObject m98978f(String str, Context context, Point point, Point point2) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("x", C19466x.m93622a().m868l(context, point2.x));
                    jSONObject3.put("y", C19466x.m93622a().m868l(context, point2.y));
                    jSONObject3.put("start_x", C19466x.m93622a().m868l(context, point.x));
                    jSONObject3.put("start_y", C19466x.m93622a().m868l(context, point.y));
                    jSONObject = jSONObject3;
                } catch (JSONException e10) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m905d("Error occurred while putting signals into JSON object.", e10);
                }
                jSONObject2.put("click_point", jSONObject);
                jSONObject2.put("asset_id", str);
                return jSONObject2;
            } catch (Exception e11) {
                e = e11;
                jSONObject = jSONObject2;
                int i11 = C21183m1.f102850b;
                C0195o.m905d("Error occurred while grabbing click signals.", e);
                return jSONObject;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int[] m98979g(View view) {
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: h */
    public static Point m98980h(MotionEvent motionEvent, View view) {
        int[] iArrM98979g = m98979g(view);
        return new Point(((int) motionEvent.getRawX()) - iArrM98979g[0], ((int) motionEvent.getRawY()) - iArrM98979g[1]);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m98981i(Context context, z43 z43Var) {
        if (!z43Var.f60728N) {
            return false;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44251z9)).booleanValue()) {
            return ((Boolean) C19327a0.m93451c().m58502d(b40.f43411D9)).booleanValue();
        }
        String str = (String) C19327a0.m93451c().m58502d(b40.f43358A9);
        if (!str.isEmpty() && context != null) {
            String packageName = context.getPackageName();
            Iterator it = w64.m57262a(u54.m56421d(';')).m57267f(str).iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(packageName)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static JSONObject m98982j(Context context) {
        JSONObject jSONObject = new JSONObject();
        C19070s.m92441g();
        DisplayMetrics displayMetricsM98825g0 = C21148d2.m98825g0((WindowManager) context.getSystemService("window"));
        try {
            jSONObject.put("width", C19466x.m93622a().m868l(context, displayMetricsM98825g0.widthPixels));
            jSONObject.put("height", C19466x.m93622a().m868l(context, displayMetricsM98825g0.heightPixels));
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static WindowManager.LayoutParams m98983k() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        layoutParams.flags = ((Integer) C19327a0.m93451c().m58502d(b40.f43394C9)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    /* JADX INFO: renamed from: l */
    public static JSONObject m98984l(Context context, Rect rect) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", C19466x.m93622a().m868l(context, rect.right - rect.left));
        jSONObject.put("height", C19466x.m93622a().m868l(context, rect.bottom - rect.top));
        jSONObject.put("x", C19466x.m93622a().m868l(context, rect.left));
        jSONObject.put("y", C19466x.m93622a().m868l(context, rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    /* JADX INFO: renamed from: m */
    public static int m98985m(int i10) {
        if (i10 != -2) {
            return i10 != -1 ? 2 : 3;
        }
        return 4;
    }
}
