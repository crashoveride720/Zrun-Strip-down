package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import p402j1.C14715a;
import p614rp.C18220e1;
import p717x1.AbstractC19824c;

/* JADX INFO: renamed from: androidx.appcompat.widget.q0 */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnClickListenerC0634q0 extends AbstractC19824c implements View.OnClickListener {

    /* JADX INFO: renamed from: l */
    public final SearchView f2705l;

    /* JADX INFO: renamed from: m */
    public final SearchableInfo f2706m;

    /* JADX INFO: renamed from: n */
    public final Context f2707n;

    /* JADX INFO: renamed from: o */
    public final WeakHashMap<String, Drawable.ConstantState> f2708o;

    /* JADX INFO: renamed from: p */
    public final int f2709p;

    /* JADX INFO: renamed from: q */
    public boolean f2710q;

    /* JADX INFO: renamed from: r */
    public int f2711r;

    /* JADX INFO: renamed from: s */
    public ColorStateList f2712s;

    /* JADX INFO: renamed from: t */
    public int f2713t;

    /* JADX INFO: renamed from: u */
    public int f2714u;

    /* JADX INFO: renamed from: v */
    public int f2715v;

    /* JADX INFO: renamed from: w */
    public int f2716w;

    /* JADX INFO: renamed from: x */
    public int f2717x;

    /* JADX INFO: renamed from: y */
    public int f2718y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.q0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final TextView f2719a;

        /* JADX INFO: renamed from: b */
        public final TextView f2720b;

        /* JADX INFO: renamed from: c */
        public final ImageView f2721c;

        /* JADX INFO: renamed from: d */
        public final ImageView f2722d;

        /* JADX INFO: renamed from: e */
        public final ImageView f2723e;

        public a(View view) {
            this.f2719a = (TextView) view.findViewById(R.id.text1);
            this.f2720b = (TextView) view.findViewById(R.id.text2);
            this.f2721c = (ImageView) view.findViewById(R.id.icon1);
            this.f2722d = (ImageView) view.findViewById(R.id.icon2);
            this.f2723e = (ImageView) view.findViewById(R$id.edit_query);
        }
    }

    public ViewOnClickListenerC0634q0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f2710q = false;
        this.f2711r = 1;
        this.f2713t = -1;
        this.f2714u = -1;
        this.f2715v = -1;
        this.f2716w = -1;
        this.f2717x = -1;
        this.f2718y = -1;
        this.f2705l = searchView;
        this.f2706m = searchableInfo;
        this.f2709p = searchView.getSuggestionCommitIconResId();
        this.f2707n = context;
        this.f2708o = weakHashMap;
    }

    /* JADX INFO: renamed from: n */
    public static String m2726n(Cursor cursor, String str) {
        return m2727v(cursor, cursor.getColumnIndex(str));
    }

    /* JADX INFO: renamed from: v */
    public static String m2727v(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m2728A(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // p717x1.AbstractC19822a, p717x1.C19823b.a
    /* JADX INFO: renamed from: a */
    public void mo2729a(Cursor cursor) {
        if (this.f2710q) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo2729a(cursor);
            if (cursor != null) {
                this.f2713t = cursor.getColumnIndex("suggest_text_1");
                this.f2714u = cursor.getColumnIndex("suggest_text_2");
                this.f2715v = cursor.getColumnIndex("suggest_text_2_url");
                this.f2716w = cursor.getColumnIndex("suggest_icon_1");
                this.f2717x = cursor.getColumnIndex("suggest_icon_2");
                this.f2718y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e10);
        }
    }

    @Override // p717x1.C19823b.a
    /* JADX INFO: renamed from: b */
    public Cursor mo2730b(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f2705l.getVisibility() == 0 && this.f2705l.getWindowVisibility() == 0) {
            try {
                Cursor cursorM2743u = m2743u(this.f2706m, string, 50);
                if (cursorM2743u != null) {
                    cursorM2743u.getCount();
                    return cursorM2743u;
                }
            } catch (RuntimeException e10) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e10);
            }
        }
        return null;
    }

    @Override // p717x1.C19823b.a
    public CharSequence convertToString(Cursor cursor) {
        String strM2726n;
        String strM2726n2;
        if (cursor == null) {
            return null;
        }
        String strM2726n3 = m2726n(cursor, "suggest_intent_query");
        if (strM2726n3 != null) {
            return strM2726n3;
        }
        if (this.f2706m.shouldRewriteQueryFromData() && (strM2726n2 = m2726n(cursor, "suggest_intent_data")) != null) {
            return strM2726n2;
        }
        if (!this.f2706m.shouldRewriteQueryFromText() || (strM2726n = m2726n(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strM2726n;
    }

    @Override // p717x1.AbstractC19822a
    /* JADX INFO: renamed from: d */
    public void mo2731d(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i10 = this.f2718y;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (aVar.f2719a != null) {
            m2746y(aVar.f2719a, m2727v(cursor, this.f2713t));
        }
        if (aVar.f2720b != null) {
            String strM2727v = m2727v(cursor, this.f2715v);
            CharSequence charSequenceM2734k = strM2727v != null ? m2734k(strM2727v) : m2727v(cursor, this.f2714u);
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceM2734k);
            TextView textView = aVar.f2719a;
            if (zIsEmpty) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f2719a.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                aVar.f2719a.setMaxLines(1);
            }
            m2746y(aVar.f2720b, charSequenceM2734k);
        }
        ImageView imageView = aVar.f2721c;
        if (imageView != null) {
            m2745x(imageView, m2741s(cursor), 4);
        }
        ImageView imageView2 = aVar.f2722d;
        if (imageView2 != null) {
            m2745x(imageView2, m2742t(cursor), 8);
        }
        int i12 = this.f2711r;
        if (i12 != 2 && (i12 != 1 || (i11 & 1) == 0)) {
            aVar.f2723e.setVisibility(8);
            return;
        }
        aVar.f2723e.setVisibility(0);
        aVar.f2723e.setTag(aVar.f2719a.getText());
        aVar.f2723e.setOnClickListener(this);
    }

    @Override // p717x1.AbstractC19824c, p717x1.AbstractC19822a
    /* JADX INFO: renamed from: g */
    public View mo2732g(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewMo2732g = super.mo2732g(context, cursor, viewGroup);
        viewMo2732g.setTag(new a(viewMo2732g));
        ((ImageView) viewMo2732g.findViewById(R$id.edit_query)).setImageResource(this.f2709p);
        return viewMo2732g;
    }

    @Override // p717x1.AbstractC19822a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewMo94492f = mo94492f(this.f2707n, mo94490c(), viewGroup);
            if (viewMo94492f != null) {
                ((a) viewMo94492f.getTag()).f2719a.setText(e10.toString());
            }
            return viewMo94492f;
        }
    }

    @Override // p717x1.AbstractC19822a, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewMo2732g = mo2732g(this.f2707n, mo94490c(), viewGroup);
            if (viewMo2732g != null) {
                ((a) viewMo2732g.getTag()).f2719a.setText(e10.toString());
            }
            return viewMo2732g;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final Drawable m2733j(String str) {
        Drawable.ConstantState constantState = this.f2708o.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* JADX INFO: renamed from: k */
    public final CharSequence m2734k(CharSequence charSequence) {
        if (this.f2712s == null) {
            TypedValue typedValue = new TypedValue();
            this.f2707n.getTheme().resolveAttribute(R$attr.textColorSearchUrl, typedValue, true);
            this.f2712s = this.f2707n.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f2712s, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* JADX INFO: renamed from: l */
    public final Drawable m2735l(ComponentName componentName) {
        PackageManager packageManager = this.f2707n.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("SuggestionsAdapter", e10.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final Drawable m2736m(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f2708o.containsKey(strFlattenToShortString)) {
            Drawable drawableM2735l = m2735l(componentName);
            this.f2708o.put(strFlattenToShortString, drawableM2735l != null ? drawableM2735l.getConstantState() : null);
            return drawableM2735l;
        }
        Drawable.ConstantState constantState = this.f2708o.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f2707n.getResources());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m2728A(mo94490c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m2728A(mo94490c());
    }

    /* JADX INFO: renamed from: o */
    public final Drawable m2737o() {
        Drawable drawableM2736m = m2736m(this.f2706m.getSearchActivity());
        return drawableM2736m != null ? drawableM2736m : this.f2707n.getPackageManager().getDefaultActivityIcon();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f2705l.m2391K((CharSequence) tag);
        }
    }

    /* JADX INFO: renamed from: p */
    public final Drawable m2738p(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m2739q(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f2707n.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                    return drawableCreateFromStream;
                } catch (IOException e10) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e10);
                    return drawableCreateFromStream;
                }
            } catch (Throwable th2) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e11) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e11);
                }
                throw th2;
            }
        } catch (FileNotFoundException e12) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
        return null;
    }

    /* JADX INFO: renamed from: q */
    public Drawable m2739q(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            C18220e1.m88572a("No authority: ", uri);
            return null;
        }
        try {
            Resources resourcesForApplication = this.f2707n.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                C18220e1.m88572a("No path: ", uri);
                return null;
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    C18220e1.m88572a("Single path segment is not a resource ID: ", uri);
                    return null;
                }
            } else {
                if (size != 2) {
                    C18220e1.m88572a("More than two path segments: ", uri);
                    return null;
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            C18220e1.m88572a("No resource found for: ", uri);
            return null;
        } catch (PackageManager.NameNotFoundException unused2) {
            C18220e1.m88572a("No package found for authority: ", uri);
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public final Drawable m2740r(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i10 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f2707n.getPackageName() + WatchConstant.FAT_FS_ROOT + i10;
            Drawable drawableM2733j = m2733j(str2);
            if (drawableM2733j != null) {
                return drawableM2733j;
            }
            Drawable drawableM76423d = C14715a.m76423d(this.f2707n, i10);
            m2747z(str2, drawableM76423d);
            return drawableM76423d;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(str));
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableM2733j2 = m2733j(str);
            if (drawableM2733j2 != null) {
                return drawableM2733j2;
            }
            Drawable drawableM2738p = m2738p(Uri.parse(str));
            m2747z(str, drawableM2738p);
            return drawableM2738p;
        }
    }

    /* JADX INFO: renamed from: s */
    public final Drawable m2741s(Cursor cursor) {
        int i10 = this.f2716w;
        if (i10 == -1) {
            return null;
        }
        Drawable drawableM2740r = m2740r(cursor.getString(i10));
        return drawableM2740r != null ? drawableM2740r : m2737o();
    }

    /* JADX INFO: renamed from: t */
    public final Drawable m2742t(Cursor cursor) {
        int i10 = this.f2717x;
        if (i10 == -1) {
            return null;
        }
        return m2740r(cursor.getString(i10));
    }

    /* JADX INFO: renamed from: u */
    public Cursor m2743u(SearchableInfo searchableInfo, String str, int i10) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i10 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.f2707n.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    /* JADX INFO: renamed from: w */
    public void m2744w(int i10) {
        this.f2711r = i10;
    }

    /* JADX INFO: renamed from: x */
    public final void m2745x(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    /* JADX INFO: renamed from: y */
    public final void m2746y(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m2747z(String str, Drawable drawable) {
        if (drawable != null) {
            this.f2708o.put(str, drawable.getConstantState());
        }
    }
}
