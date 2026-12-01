package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class PermissionActivityIntentHandler {
    private static final String SUB_INTENT_KEY = "sub_intent_key";

    public static Intent addSubIntentForMainIntent(Intent intent, Intent intent2) {
        if (intent == null && intent2 != null) {
            return intent2;
        }
        if (intent2 == null) {
            return intent;
        }
        findDeepIntent(intent).putExtra(SUB_INTENT_KEY, intent2);
        return intent;
    }

    private static Intent findDeepIntent(Intent intent) {
        Intent intentFindSubIntentBySuperIntent = findSubIntentBySuperIntent(intent);
        return intentFindSubIntentBySuperIntent != null ? findDeepIntent(intentFindSubIntentBySuperIntent) : intent;
    }

    private static Intent findSubIntentBySuperIntent(Intent intent) {
        return AndroidVersionTools.isAndroid13() ? (Intent) intent.getParcelableExtra(SUB_INTENT_KEY, Intent.class) : (Intent) intent.getParcelableExtra(SUB_INTENT_KEY);
    }

    public static boolean startActivity(IStartActivityDelegate iStartActivityDelegate, Intent intent) {
        try {
            iStartActivityDelegate.startActivity(intent);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            Intent intentFindSubIntentBySuperIntent = findSubIntentBySuperIntent(intent);
            if (intentFindSubIntentBySuperIntent == null) {
                return false;
            }
            return startActivity(iStartActivityDelegate, intentFindSubIntentBySuperIntent);
        }
    }

    public static boolean startActivityForResult(IStartActivityDelegate iStartActivityDelegate, Intent intent, int i10) {
        try {
            iStartActivityDelegate.startActivityForResult(intent, i10);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            Intent intentFindSubIntentBySuperIntent = findSubIntentBySuperIntent(intent);
            if (intentFindSubIntentBySuperIntent == null) {
                return false;
            }
            return startActivityForResult(iStartActivityDelegate, intentFindSubIntentBySuperIntent, i10);
        }
    }

    public static boolean startActivity(Activity activity, Intent intent) {
        return startActivity(new StartActivityDelegateByActivity(activity), intent);
    }

    public static boolean startActivityForResult(Fragment fragment, Intent intent, int i10) {
        return startActivityForResult(new StartActivityDelegateByFragmentApp(fragment), intent, i10);
    }

    public static boolean startActivity(Fragment fragment, Intent intent) {
        return startActivity(new StartActivityDelegateByFragmentApp(fragment), intent);
    }

    public static boolean startActivityForResult(androidx.fragment.app.Fragment fragment, Intent intent, int i10) {
        return startActivityForResult(new StartActivityDelegateByFragmentSupport(fragment), intent, i10);
    }

    public static boolean startActivity(androidx.fragment.app.Fragment fragment, Intent intent) {
        return startActivity(new StartActivityDelegateByFragmentSupport(fragment), intent);
    }

    public static boolean startActivityForResult(Activity activity, Intent intent, int i10) {
        return startActivityForResult(new StartActivityDelegateByActivity(activity), intent, i10);
    }

    public static boolean startActivity(Context context, Intent intent) {
        return startActivity(new StartActivityDelegateByContext(context), intent);
    }
}
