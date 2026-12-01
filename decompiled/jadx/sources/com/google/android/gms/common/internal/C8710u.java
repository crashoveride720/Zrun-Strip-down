package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.base.R$string;
import com.google.android.gms.common.C8659g;
import java.util.Locale;
import p566q1.C17537g;
import p641te.C18881c;
import p743y0.C20374l;
import se.C18470i;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C8710u {

    /* JADX INFO: renamed from: a */
    public static final C20374l<String, String> f42353a = new C20374l<>();

    /* JADX INFO: renamed from: b */
    public static Locale f42354b;

    /* JADX INFO: renamed from: a */
    public static String m45817a(Context context) {
        String packageName = context.getPackageName();
        try {
            return C18881c.m91789a(context).m91785d(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m45818b(Context context) {
        return context.getResources().getString(R$string.common_google_play_services_notification_channel_name);
    }

    /* JADX INFO: renamed from: c */
    public static String m45819c(Context context, int i10) {
        Resources resources = context.getResources();
        if (i10 == 1) {
            return resources.getString(R$string.common_google_play_services_install_button);
        }
        if (i10 != 2) {
            return i10 != 3 ? resources.getString(R.string.ok) : resources.getString(R$string.common_google_play_services_enable_button);
        }
        return resources.getString(R$string.common_google_play_services_update_button);
    }

    /* JADX INFO: renamed from: d */
    public static String m45820d(Context context, int i10) {
        Resources resources = context.getResources();
        String strM45817a = m45817a(context);
        if (i10 == 1) {
            return resources.getString(R$string.common_google_play_services_install_text, strM45817a);
        }
        if (i10 == 2) {
            return C18470i.m89642f(context) ? resources.getString(R$string.common_google_play_services_wear_update_text) : resources.getString(R$string.common_google_play_services_update_text, strM45817a);
        }
        if (i10 == 3) {
            return resources.getString(R$string.common_google_play_services_enable_text, strM45817a);
        }
        if (i10 == 5) {
            return m45824h(context, "common_google_play_services_invalid_account_text", strM45817a);
        }
        if (i10 == 7) {
            return m45824h(context, "common_google_play_services_network_error_text", strM45817a);
        }
        if (i10 == 9) {
            return resources.getString(R$string.common_google_play_services_unsupported_text, strM45817a);
        }
        if (i10 == 20) {
            return m45824h(context, "common_google_play_services_restricted_profile_text", strM45817a);
        }
        switch (i10) {
            case 16:
                return m45824h(context, "common_google_play_services_api_unavailable_text", strM45817a);
            case 17:
                return m45824h(context, "common_google_play_services_sign_in_failed_text", strM45817a);
            case 18:
                return resources.getString(R$string.common_google_play_services_updating_text, strM45817a);
            default:
                return resources.getString(com.google.android.gms.common.R$string.common_google_play_services_unknown_issue, strM45817a);
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m45821e(Context context, int i10) {
        return (i10 == 6 || i10 == 19) ? m45824h(context, "common_google_play_services_resolution_required_text", m45817a(context)) : m45820d(context, i10);
    }

    /* JADX INFO: renamed from: f */
    public static String m45822f(Context context, int i10) {
        String strM45825i = i10 == 6 ? m45825i(context, "common_google_play_services_resolution_required_title") : m45823g(context, i10);
        return strM45825i == null ? context.getResources().getString(R$string.common_google_play_services_notification_ticker) : strM45825i;
    }

    /* JADX INFO: renamed from: g */
    public static String m45823g(Context context, int i10) {
        Resources resources = context.getResources();
        switch (i10) {
            case 1:
                return resources.getString(R$string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R$string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R$string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m45825i(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m45825i(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                StringBuilder sb2 = new StringBuilder(33);
                sb2.append("Unexpected error code ");
                sb2.append(i10);
                Log.e("GoogleApiAvailability", sb2.toString());
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m45825i(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m45825i(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m45824h(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM45825i = m45825i(context, str);
        if (strM45825i == null) {
            strM45825i = resources.getString(com.google.android.gms.common.R$string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strM45825i, str2);
    }

    /* JADX INFO: renamed from: i */
    public static String m45825i(Context context, String str) {
        C20374l<String, String> c20374l = f42353a;
        synchronized (c20374l) {
            try {
                Locale localeM85587c = C17537g.m85576a(context.getResources().getConfiguration()).m85587c(0);
                if (!localeM85587c.equals(f42354b)) {
                    c20374l.clear();
                    f42354b = localeM85587c;
                }
                String str2 = c20374l.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources resourcesM45670d = C8659g.m45670d(context);
                if (resourcesM45670d == null) {
                    return null;
                }
                int identifier = resourcesM45670d.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", str.length() != 0 ? "Missing resource: ".concat(str) : new String("Missing resource: "));
                    return null;
                }
                String string = resourcesM45670d.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    Log.w("GoogleApiAvailability", str.length() != 0 ? "Got empty resource: ".concat(str) : new String("Got empty resource: "));
                    return null;
                }
                c20374l.put(str, string);
                return string;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
