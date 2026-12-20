package flix.com.vision.activities;
public final class V2 extends android.os.AsyncTask {
    public final synthetic org.json.JSONObject a;
    public final synthetic flix.com.vision.activities.TraktSignInActivity b;

    public V2(flix.com.vision.activities.TraktSignInActivity p1, org.json.JSONObject p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public varargs Boolean doInBackground(String[] p7)
    {
        Boolean v7_0 = this.a;
        flix.com.vision.activities.TraktSignInActivity v0 = this.b;
        try {
            flix.com.vision.helpers.Constants$TRAKT_TV_EVENT v1_2 = v7_0.getString("access_token");
            Boolean v7_10 = v7_0.getString("refresh_token");
            flix.com.vision.App.getInstance().s.edit().putString("trakt_access_token", v1_2).apply();
            flix.com.vision.App.getInstance().s.edit().putString("trakt_refresh_token", v7_10).apply();
            int v2_8 = new com.uwetrottmann.trakt5.TraktV2(v0.getString(flix.com.vision.R$string.trakt_client_id), "86227e303a08cf769cd77dc1691477f3e24a65f890431115c71369becdfe85b6", "urn:ietf:wg:oauth:2.0:oob");
            v2_8.accessToken(v1_2);
            v2_8.refreshToken(v7_10);
            Boolean v7_3 = v2_8.users().profile(com.uwetrottmann.trakt5.entities.UserSlug.ME, com.uwetrottmann.trakt5.enums.Extended.FULL).execute();
        } catch (Boolean v7_4) {
            v7_4.printStackTrace();
            return Boolean.TRUE;
        }
        if (!v7_3.isSuccessful()) {
            return Boolean.TRUE;
        } else {
            Boolean v7_9 = ((com.uwetrottmann.trakt5.entities.User) v7_3.body()).images.avatar.full;
            flix.com.vision.App.getInstance().s.edit().putString("trakt_user_name", ((com.uwetrottmann.trakt5.entities.User) v7_3.body()).username).apply();
            flix.com.vision.App.getInstance().s.edit().putString("trakt_avatar", v7_9).apply();
            flix.com.vision.App.getInstance().s.edit().putBoolean("trakt_user_logged_in", 1).apply();
            org.greenrobot.eventbus.EventBus.getDefault().post(flix.com.vision.helpers.Constants$TRAKT_TV_EVENT.a);
            v0.x = 1;
            v0.finish();
            v0.c.cancel();
            return Boolean.TRUE;
        }
    }

    public bridge synthetic Object doInBackground(Object[] p1)
    {
        return this.doInBackground(((String[]) p1));
    }
}
