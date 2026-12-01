package com.baidu.navisdk.pronavi.style;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b;
import com.baidu.navisdk.pronavi.style.view.C5955a;
import com.baidu.navisdk.util.common.C7264g;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p614rp.C18237m;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5950c implements InterfaceC5953a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f28141a;

    /* JADX INFO: renamed from: b */
    private final List<Integer> f28142b;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<ConcurrentHashMap<String, HashSet<WeakReference<? super View>>>> {

        /* JADX INFO: renamed from: a */
        public static final b f28143a = new b();

        public b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final ConcurrentHashMap<String, HashSet<WeakReference<? super View>>> invoke() {
            return new ConcurrentHashMap<>(8);
        }
    }

    static {
        new a(null);
    }

    public AbstractC5950c(Integer... numArr) {
        numArr.getClass();
        this.f28141a = C20228j.m95603a(b.f28143a);
        this.f28142b = new ArrayList();
        for (Integer num : numArr) {
            if (num != null) {
                this.f28142b.add(num);
            }
        }
        mo24562c();
    }

    /* JADX INFO: renamed from: a */
    private final void m28970a(HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.a aVar) {
        HashMap<String, TextView> textColorViewMap;
        HashMap<String, View> bgViewMap;
        TextView strTextView;
        if (hashSet != null) {
            Iterator<T> it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() instanceof C5955a) {
                    Object obj = weakReference.get();
                    if (obj == null) {
                        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.style.view.RGItemAllStyleView");
                        return;
                    }
                    C5955a c5955a = (C5955a) obj;
                    if (aVar.m29007f() != 0 && (strTextView = c5955a.getStrTextView()) != null) {
                        strTextView.setText(aVar.m29007f());
                    }
                    boolean zMo29000e = mo29000e();
                    if (aVar.m29005d() != 0 && c5955a.getColorTextView() != null) {
                        if (zMo29000e) {
                            C7080b.m37791a(c5955a.getColorTextView(), aVar.m29005d());
                        } else {
                            TextView colorTextView = c5955a.getColorTextView();
                            if (colorTextView != null) {
                                colorTextView.setTextColor(C7080b.m37796b(aVar.m29005d()));
                            }
                        }
                    }
                    if (aVar.m29002a() != 0 && c5955a.getBgView() != null) {
                        if (zMo29000e) {
                            C7080b.m37787a(c5955a.getBgView(), aVar.m29002a());
                        } else {
                            View bgView = c5955a.getBgView();
                            if (bgView != null) {
                                bgView.setBackground(C7080b.m37806f(aVar.m29002a()));
                            }
                        }
                    }
                    HashMap<String, Integer> mapM29003b = aVar.m29003b();
                    if (mapM29003b != null && !mapM29003b.isEmpty() && (bgViewMap = c5955a.getBgViewMap()) != null && !bgViewMap.isEmpty()) {
                        if (zMo29000e) {
                            HashMap<String, Integer> mapM29003b2 = aVar.m29003b();
                            mapM29003b2.getClass();
                            for (Map.Entry<String, Integer> entry : mapM29003b2.entrySet()) {
                                HashMap<String, View> bgViewMap2 = c5955a.getBgViewMap();
                                View view = bgViewMap2 != null ? bgViewMap2.get(entry.getKey()) : null;
                                if (view != null) {
                                    C7080b.m37787a(view, entry.getValue().intValue());
                                }
                            }
                        } else {
                            HashMap<String, Integer> mapM29003b3 = aVar.m29003b();
                            mapM29003b3.getClass();
                            for (Map.Entry<String, Integer> entry2 : mapM29003b3.entrySet()) {
                                HashMap<String, View> bgViewMap3 = c5955a.getBgViewMap();
                                View view2 = bgViewMap3 != null ? bgViewMap3.get(entry2.getKey()) : null;
                                if (view2 != null) {
                                    view2.setBackground(C7080b.m37806f(entry2.getValue().intValue()));
                                }
                            }
                        }
                    }
                    HashMap<String, Integer> mapM29006e = aVar.m29006e();
                    if (mapM29006e != null && !mapM29006e.isEmpty() && (textColorViewMap = c5955a.getTextColorViewMap()) != null && !textColorViewMap.isEmpty()) {
                        if (zMo29000e) {
                            HashMap<String, Integer> mapM29006e2 = aVar.m29006e();
                            mapM29006e2.getClass();
                            for (Map.Entry<String, Integer> entry3 : mapM29006e2.entrySet()) {
                                HashMap<String, TextView> textColorViewMap2 = c5955a.getTextColorViewMap();
                                TextView textView = textColorViewMap2 != null ? textColorViewMap2.get(entry3.getKey()) : null;
                                if (textView != null) {
                                    C7080b.m37791a(textView, entry3.getValue().intValue());
                                }
                            }
                        } else {
                            HashMap<String, Integer> mapM29006e3 = aVar.m29006e();
                            mapM29006e3.getClass();
                            for (Map.Entry<String, Integer> entry4 : mapM29006e3.entrySet()) {
                                HashMap<String, TextView> textColorViewMap3 = c5955a.getTextColorViewMap();
                                TextView textView2 = textColorViewMap3 != null ? textColorViewMap3.get(entry4.getKey()) : null;
                                if (textView2 != null) {
                                    textView2.setTextColor(C7080b.m37796b(entry4.getValue().intValue()));
                                }
                            }
                        }
                    }
                    if (aVar.m29004c() != 0 && c5955a.getImageView() != null) {
                        if (zMo29000e) {
                            C7080b.m37789a(c5955a.getImageView(), aVar.m29004c());
                        } else {
                            ImageView imageView = c5955a.getImageView();
                            if (imageView != null) {
                                imageView.setImageDrawable(C7080b.m37806f(aVar.m29004c()));
                            }
                        }
                    }
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGEnableChangeStyleHelper", "updateItemAllStyle & view not match: " + mo24560a() + "- " + weakReference.get() + " : " + aVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m28975b(HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.b bVar) {
        if (hashSet != null) {
            Iterator<T> it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() instanceof View) {
                    Object obj = weakReference.get();
                    View view = obj instanceof View ? (View) obj : null;
                    Drawable background = view != null ? view.getBackground() : null;
                    if (background != null) {
                        background.setAlpha(bVar.m29008a());
                    }
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGEnableChangeStyleHelper", "updateBgAlpha & view not match: " + weakReference.get() + " : " + bVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m28976c(HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.b bVar) {
        if (hashSet != null) {
            Iterator<T> it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() instanceof ImageView) {
                    Object obj = weakReference.get();
                    ImageView imageView = obj instanceof ImageView ? (ImageView) obj : null;
                    if (imageView != null) {
                        imageView.setImageAlpha(bVar.m29008a());
                    }
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGEnableChangeStyleHelper", "updateImageSrcAlpha & view not match: " + weakReference.get() + " : " + bVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m28977d(HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.b bVar) {
        if (hashSet != null) {
            Iterator<T> it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() instanceof View) {
                    Object obj = weakReference.get();
                    View view = obj instanceof View ? (View) obj : null;
                    if (view != null) {
                        view.setAlpha(bVar.m29008a() / 255.0f);
                    }
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGEnableChangeStyleHelper", "updateViewAlpha & view not match: " + weakReference.get() + " : " + bVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final ConcurrentHashMap<String, HashSet<WeakReference<? super View>>> m28978f() {
        return (ConcurrentHashMap) this.f28141a.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC5951d.a m28999e(String str, HashMap<String, ? super AbstractC5951d> map) {
        str.getClass();
        map.getClass();
        return (AbstractC5951d.a) m28980a(str, map, AbstractC5951d.a.class);
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    public void onDestroy() {
        m28978f().clear();
        this.f28142b.clear();
    }

    public String toString() {
        return super.toString() + this.f28142b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean mo29001f(String str, HashMap<String, ? super AbstractC5951d> map) {
        map.getClass();
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo29000e() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m28995c(String str, View view) {
        str.getClass();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC5951d.e m28993c(String str, HashMap<String, ? super AbstractC5951d> map) {
        str.getClass();
        map.getClass();
        return (AbstractC5951d.e) m28980a(str, map, AbstractC5951d.e.class);
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: c */
    public String mo28994c(String str) {
        return str;
    }

    /* JADX INFO: renamed from: d */
    public final int m28996d(String str, HashMap<String, ? super AbstractC5951d> map) {
        str.getClass();
        map.getClass();
        AbstractC5951d.f fVar = (AbstractC5951d.f) m28980a(str, map, AbstractC5951d.f.class);
        if (fVar != null) {
            return fVar.m29013a();
        }
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: d */
    public List<Integer> mo28998d() {
        return this.f28142b;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC5951d.d m28988b(String str, HashMap<String, ? super AbstractC5951d> map) {
        str.getClass();
        map.getClass();
        return (AbstractC5951d.d) m28980a(str, map, AbstractC5951d.d.class);
    }

    /* JADX INFO: renamed from: d */
    public String mo28997d(String str) {
        return str;
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: b */
    public void mo28991b(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        mo28985a("RGImageView", imageView);
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: b */
    public void mo28989b() {
        for (Map.Entry<String, HashSet<WeakReference<? super View>>> entry : m28978f().entrySet()) {
            m28969a(entry.getValue());
            HashSet<WeakReference<? super View>> value = entry.getValue();
            if (value != null) {
                value.clear();
            }
        }
        m28978f().clear();
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: b */
    public void mo28990b(View view) {
        mo28985a("RGBgAlpha", view);
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: b */
    public <V extends View> void mo28992b(String str, V v10) {
        HashSet<WeakReference<? super View>> hashSet;
        str.getClass();
        if (TextUtils.isEmpty(str) || v10 == null || (hashSet = m28978f().get(str)) == null) {
            return;
        }
        Iterator<WeakReference<? super View>> it = hashSet.iterator();
        it.getClass();
        while (it.hasNext()) {
            View view = it.next().get();
            if (view != null && view.equals(v10)) {
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28971a(HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.b bVar) {
        int iM29009b = bVar.m29009b();
        if (iM29009b == 1) {
            m28975b(hashSet, bVar);
        } else if (iM29009b == 2) {
            m28976c(hashSet, bVar);
        } else {
            if (iM29009b != 3) {
                return;
            }
            m28977d(hashSet, bVar);
        }
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: a */
    public <V extends View> void mo28985a(String str, V v10) {
        str.getClass();
        if (TextUtils.isEmpty(str) || v10 == null) {
            return;
        }
        m28986a(str, v10, 1);
    }

    /* JADX INFO: renamed from: a */
    public <V extends View> void m28986a(String str, V v10, int i10) {
        boolean z10;
        str.getClass();
        if (TextUtils.isEmpty(str) || v10 == null) {
            return;
        }
        v10.setTag(C4662R.id.bnav_rg_view_style_type, Integer.valueOf(i10));
        HashSet<WeakReference<? super View>> hashSet = m28978f().get(str);
        if (hashSet == null) {
            HashSet<WeakReference<? super View>> hashSet2 = new HashSet<>(4);
            m28978f().put(str, hashSet2);
            hashSet2.add(new WeakReference<>(v10));
            return;
        }
        Iterator<WeakReference<? super View>> it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            View view = it.next().get();
            View view2 = view instanceof View ? view : null;
            if (view2 != null) {
                Object tag = view2.getTag(C4662R.id.bnav_rg_view_style_type);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                z10 = true;
                if ((num != null ? num.intValue() : 1) == i10 && C15526s.m79938b(view2, v10)) {
                    break;
                }
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnableChangeStyleHelper", "addNeedChangeStyleView: " + str + " -> " + i10 + " -> " + v10 + ", has same view: " + z10);
        }
        if (z10) {
            return;
        }
        hashSet.add(new WeakReference<>(v10));
    }

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC5951d> T m28980a(String str, HashMap<String, ? super AbstractC5951d> map, Class<T> cls) {
        str.getClass();
        map.getClass();
        cls.getClass();
        AbstractC5951d abstractC5951d = map.get(mo28997d(str));
        if (cls.isInstance(abstractC5951d)) {
            return cls.cast(abstractC5951d);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m28966a(AbstractC5950c abstractC5950c, String str, HashMap map, int i10, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: getColorResId");
            return 0;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return abstractC5950c.m28979a(str, (HashMap<String, ? super AbstractC5951d>) map, i10);
    }

    /* JADX INFO: renamed from: a */
    public final int m28979a(String str, HashMap<String, ? super AbstractC5951d> map, int i10) {
        str.getClass();
        map.getClass();
        AbstractC5951d.e eVarM28993c = m28993c(str, map);
        int iM29012a = eVarM28993c != null ? eVarM28993c.m29012a() : 0;
        return iM29012a == 0 ? i10 : iM29012a;
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: a */
    public void mo28983a(TextView textView) {
        if (textView == null) {
            return;
        }
        mo28985a("RGTextView", textView);
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: a */
    public void mo28981a(View view) {
        if (view == null) {
            return;
        }
        mo28985a("RGCommonBgView", view);
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: a */
    public void mo28984a(String str) {
        InterfaceC5954b interfaceC5954bM37590c = C7050b.m37590c();
        if (interfaceC5954bM37590c == null) {
            mo24561b(str);
        } else {
            interfaceC5954bM37590c.mo28964b(str, this);
        }
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: a */
    public void mo28982a(ImageView imageView) {
        mo28985a("RGImgTintColor", imageView);
    }

    /* JADX INFO: renamed from: a */
    private final void m28969a(HashSet<WeakReference<? super View>> hashSet) {
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        boolean z10 = false;
        for (WeakReference<? super View> weakReference : hashSet) {
            if (weakReference.get() instanceof View) {
                View view = weakReference.get();
                View view2 = view instanceof View ? view : null;
                if (view2 != null) {
                    if (!z10) {
                        Object tag = view2.getTag(C4662R.id.bnav_rg_view_style_type);
                        Integer num = tag instanceof Integer ? (Integer) tag : null;
                        if (num == null || num.intValue() != 2) {
                            return;
                        } else {
                            z10 = true;
                        }
                    }
                    if (view2.getAnimation() != null) {
                        view2.getAnimation().cancel();
                        view2.clearAnimation();
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28967a(String str, HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.c cVar) {
        if (hashSet == null || hashSet.isEmpty() || cVar.m29010a() == null) {
            return;
        }
        for (WeakReference<? super View> weakReference : hashSet) {
            if (weakReference.get() instanceof View) {
                View view = weakReference.get();
                View view2 = view instanceof View ? view : null;
                if (view2 != null && (view2.getAnimation() == null || !view2.getAnimation().hasStarted() || view2.getAnimation().hasEnded())) {
                    if (view2.getVisibility() == 0 && view2.isShown() && m28995c(str, view2)) {
                        if (view2.getAnimation() != null) {
                            view2.getAnimation().cancel();
                            view2.clearAnimation();
                        }
                        view2.startAnimation(cVar.m29010a());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28968a(String str, HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.g gVar) {
        int iM29015b = gVar.m29015b();
        if (iM29015b == 1) {
            if (hashSet != null) {
                Iterator<T> it = hashSet.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference.get() instanceof View) {
                        Object obj = weakReference.get();
                        View view = obj instanceof View ? (View) obj : null;
                        if (view != null) {
                            view.setBackgroundDrawable(C7264g.m38081a(view.getBackground(), gVar.m29014a()));
                        }
                    }
                }
                return;
            }
            return;
        }
        if (iM29015b == 2 && hashSet != null) {
            Iterator<T> it2 = hashSet.iterator();
            while (it2.hasNext()) {
                WeakReference weakReference2 = (WeakReference) it2.next();
                if (weakReference2.get() instanceof ImageView) {
                    Object obj2 = weakReference2.get();
                    ImageView imageView = obj2 instanceof ImageView ? (ImageView) obj2 : null;
                    if (imageView != null) {
                        imageView.setImageDrawable(C7264g.m38081a(imageView.getDrawable(), gVar.m29014a()));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28974a(HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.i iVar) {
        if (hashSet != null) {
            Iterator<T> it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() instanceof TextView) {
                    if (mo29000e()) {
                        Object obj = weakReference.get();
                        if (obj == null) {
                            C3582i.m15514a("null cannot be cast to non-null type android.widget.TextView");
                            return;
                        }
                        C7080b.m37791a((TextView) obj, iVar.m29017a());
                    } else {
                        Object obj2 = weakReference.get();
                        if (obj2 == null) {
                            C3582i.m15514a("null cannot be cast to non-null type android.widget.TextView");
                            return;
                        }
                        ((TextView) obj2).setTextColor(C7080b.m37796b(iVar.m29017a()));
                    }
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGEnableChangeStyleHelper", "updateTextView & view not match: " + weakReference.get() + " : " + iVar);
                    }
                }
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
    /* JADX INFO: renamed from: a */
    public void mo28987a(String str, HashMap<String, ? super AbstractC5951d> map) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnableChangeStyleHelper", "updateStyle: " + this);
        }
        if (map != null && !map.isEmpty()) {
            if (mo29001f(str, map)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGEnableChangeStyleHelper", "updateStyleBySelf: true");
                    return;
                }
                return;
            }
            for (Map.Entry<String, HashSet<WeakReference<? super View>>> entry : m28978f().entrySet()) {
                AbstractC5951d abstractC5951d = map.get(mo28997d(entry.getKey()));
                if (abstractC5951d != null) {
                    if (abstractC5951d instanceof AbstractC5951d.d) {
                        m28972a(entry.getValue(), (AbstractC5951d.d) abstractC5951d);
                    } else if (abstractC5951d instanceof AbstractC5951d.h) {
                        m28973a(entry.getValue(), (AbstractC5951d.h) abstractC5951d);
                    } else if (abstractC5951d instanceof AbstractC5951d.i) {
                        m28974a(entry.getValue(), (AbstractC5951d.i) abstractC5951d);
                    } else if (abstractC5951d instanceof AbstractC5951d.a) {
                        m28970a(entry.getValue(), (AbstractC5951d.a) abstractC5951d);
                    } else if (abstractC5951d instanceof AbstractC5951d.b) {
                        m28971a(entry.getValue(), (AbstractC5951d.b) abstractC5951d);
                    } else if (abstractC5951d instanceof AbstractC5951d.c) {
                        m28967a(entry.getKey(), entry.getValue(), (AbstractC5951d.c) abstractC5951d);
                    } else if (abstractC5951d instanceof AbstractC5951d.g) {
                        m28968a(entry.getKey(), entry.getValue(), (AbstractC5951d.g) abstractC5951d);
                    }
                } else {
                    m28969a(entry.getValue());
                }
            }
            return;
        }
        mo24561b(str);
    }

    /* JADX INFO: renamed from: a */
    private final void m28972a(HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.d dVar) {
        if (hashSet != null) {
            Iterator<T> it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() instanceof View) {
                    if (mo29000e()) {
                        Object obj = weakReference.get();
                        if (obj == null) {
                            C3582i.m15514a("null cannot be cast to non-null type android.view.View");
                            return;
                        }
                        C7080b.m37787a((View) obj, dVar.m29011a());
                    } else {
                        Object obj2 = weakReference.get();
                        if (obj2 == null) {
                            C3582i.m15514a("null cannot be cast to non-null type android.view.View");
                            return;
                        }
                        ((View) obj2).setBackground(C7080b.m37806f(dVar.m29011a()));
                    }
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGEnableChangeStyleHelper", "updateViewBg & view not match: " + weakReference.get() + " : " + dVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28973a(HashSet<WeakReference<? super View>> hashSet, AbstractC5951d.h hVar) {
        if (hashSet != null) {
            Iterator<T> it = hashSet.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() instanceof ImageView) {
                    if (mo29000e()) {
                        Object obj = weakReference.get();
                        C7080b.m37789a(obj instanceof ImageView ? (ImageView) obj : null, hVar.m29016a());
                    } else {
                        Object obj2 = weakReference.get();
                        ImageView imageView = obj2 instanceof ImageView ? (ImageView) obj2 : null;
                        if (imageView != null) {
                            imageView.setImageDrawable(C7080b.m37806f(hVar.m29016a()));
                        }
                    }
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGEnableChangeStyleHelper", "updateImageView & view not match: " + weakReference.get() + " : " + hVar);
                    }
                }
            }
        }
    }
}
