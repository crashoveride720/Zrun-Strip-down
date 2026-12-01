package com.google.android.exoplayer2.p251ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import cd.C2168a;
import cd.C2170c;
import cd.C2172e;
import com.google.android.exoplayer2.p251ui.C8596c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kg.AbstractC15348b0;
import p414jd.C14851g;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8596c {

    /* JADX INFO: renamed from: a */
    public static final Pattern f42040a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f42041a;

        /* JADX INFO: renamed from: b */
        public final Map<String, String> f42042b;

        public b(String str, Map<String, String> map) {
            this.f42041a = str;
            this.f42042b = map;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.c$c */
    public static final class c {

        /* JADX INFO: renamed from: e */
        public static final Comparator<c> f42043e = new Comparator() { // from class: jd.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C8596c.c.m45412a((C8596c.c) obj, (C8596c.c) obj2);
            }
        };

        /* JADX INFO: renamed from: f */
        public static final Comparator<c> f42044f = new Comparator() { // from class: jd.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C8596c.c.m45413b((C8596c.c) obj, (C8596c.c) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        public final int f42045a;

        /* JADX INFO: renamed from: b */
        public final int f42046b;

        /* JADX INFO: renamed from: c */
        public final String f42047c;

        /* JADX INFO: renamed from: d */
        public final String f42048d;

        public c(int i10, int i11, String str, String str2) {
            this.f42045a = i10;
            this.f42046b = i11;
            this.f42047c = str;
            this.f42048d = str2;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m45412a(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f42046b, cVar.f42046b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar.f42047c.compareTo(cVar2.f42047c);
            return iCompareTo != 0 ? iCompareTo : cVar.f42048d.compareTo(cVar2.f42048d);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ int m45413b(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f42045a, cVar.f42045a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar2.f42047c.compareTo(cVar.f42047c);
            return iCompareTo != 0 ? iCompareTo : cVar2.f42048d.compareTo(cVar.f42048d);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.c$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final List<c> f42049a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List<c> f42050b = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static b m45404a(CharSequence charSequence, float f10) {
        if (charSequence == null) {
            return new b("", AbstractC15348b0.m79337p());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(m45405b(charSequence), AbstractC15348b0.m79337p());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i10 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            StringBuilder sb2 = new StringBuilder(14);
            sb2.append("bg_");
            sb2.append(iIntValue);
            map.put(C14851g.m77167a(sb2.toString()), C15703m0.m80666z("background-color:%s;", C14851g.m77168b(iIntValue)));
        }
        SparseArray<d> sparseArrayM45406c = m45406c(spanned, f10);
        StringBuilder sb3 = new StringBuilder(spanned.length());
        int i11 = 0;
        while (i10 < sparseArrayM45406c.size()) {
            int iKeyAt = sparseArrayM45406c.keyAt(i10);
            sb3.append(m45405b(spanned.subSequence(i11, iKeyAt)));
            d dVar = sparseArrayM45406c.get(iKeyAt);
            Collections.sort(dVar.f42050b, c.f42044f);
            Iterator it2 = dVar.f42050b.iterator();
            while (it2.hasNext()) {
                sb3.append(((c) it2.next()).f42048d);
            }
            Collections.sort(dVar.f42049a, c.f42043e);
            Iterator it3 = dVar.f42049a.iterator();
            while (it3.hasNext()) {
                sb3.append(((c) it3.next()).f42047c);
            }
            i10++;
            i11 = iKeyAt;
        }
        sb3.append(m45405b(spanned.subSequence(i11, spanned.length())));
        return new b(sb3.toString(), map);
    }

    /* JADX INFO: renamed from: b */
    public static String m45405b(CharSequence charSequence) {
        return f42040a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* JADX INFO: renamed from: c */
    public static SparseArray<d> m45406c(Spanned spanned, float f10) {
        SparseArray<d> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strM45408e = m45408e(obj, f10);
            String strM45407d = m45407d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strM45408e != null) {
                C15678a.m80393e(strM45407d);
                c cVar = new c(spanStart, spanEnd, strM45408e, strM45407d);
                m45409f(sparseArray, spanStart).f42049a.add(cVar);
                m45409f(sparseArray, spanEnd).f42050b.add(cVar);
            }
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: d */
    public static String m45407d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof C2168a) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof C2172e)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof C2170c) {
                String strM45405b = m45405b(((C2170c) obj).f9842a);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strM45405b).length() + 16);
                sb2.append("<rt>");
                sb2.append(strM45405b);
                sb2.append("</rt></ruby>");
                return sb2.toString();
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static String m45408e(Object obj, float f10) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return C15703m0.m80666z("<span style='color:%s;'>", C14851g.m77168b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return C15703m0.m80666z("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof C2168a) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            return C15703m0.m80666z("<span style='font-size:%.2fpx;'>", Float.valueOf(absoluteSizeSpan.getDip() ? absoluteSizeSpan.getSize() : absoluteSizeSpan.getSize() / f10));
        }
        if (obj instanceof RelativeSizeSpan) {
            return C15703m0.m80666z("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return C15703m0.m80666z("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof C2170c)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof C2172e)) {
                return null;
            }
            C2172e c2172e = (C2172e) obj;
            return C15703m0.m80666z("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", m45411h(c2172e.f9844a, c2172e.f9845b), m45410g(c2172e.f9846c));
        }
        int i10 = ((C2170c) obj).f9843b;
        if (i10 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i10 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i10 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    /* JADX INFO: renamed from: f */
    public static d m45409f(SparseArray<d> sparseArray, int i10) {
        d dVar = sparseArray.get(i10);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        sparseArray.put(i10, dVar2);
        return dVar2;
    }

    /* JADX INFO: renamed from: g */
    public static String m45410g(int i10) {
        return i10 != 2 ? "over right" : "under left";
    }

    /* JADX INFO: renamed from: h */
    public static String m45411h(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 1) {
            sb2.append("filled ");
        } else if (i11 == 2) {
            sb2.append("open ");
        }
        if (i10 == 0) {
            sb2.append("none");
        } else if (i10 == 1) {
            sb2.append("circle");
        } else if (i10 == 2) {
            sb2.append("dot");
        } else if (i10 != 3) {
            sb2.append("unset");
        } else {
            sb2.append("sesame");
        }
        return sb2.toString();
    }
}
