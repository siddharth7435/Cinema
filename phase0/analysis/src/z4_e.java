package z4;
public final synthetic class e implements android.content.SharedPreferences$OnSharedPreferenceChangeListener {

    public final void onSharedPreferenceChanged(android.content.SharedPreferences p1, String p2)
    {
        if (p2 == null) {
            return;
        } else {
            if ((!flix.com.vision.App.I) && ((!p2.equals("last_local_update_timestamp")) && ((!p2.equals("sync_uid_override")) && ((!p2.equals("sync_email_override")) && ((!p2.equals("remote_sync_enabled")) && ((!p2.equals("is_initial_sync_done")) && ((!p2.equals("last_successful_sync")) && ((!p2.equals("actual_menu_index")) && ((!p2.equals("start_count")) && ((!p2.equals("clear_history_pending")) && ((!p2.equals("guid")) && ((!p2.equals("hint_auto_play_best_stream_shown")) && ((!p2.equals("hint_subtitle_addons_shown2")) && ((!p2.equals("hint_stream_addons_shown")) && ((!p2.equals("filter_type_index")) && ((!p2.equals("video_zoom")) && ((!p2.startsWith("sort_")) && ((!p2.startsWith("version")) && ((!p2.startsWith("pref_")) && ((!p2.startsWith("update_")) && ((!p2.startsWith("anime_")) && ((!p2.equals("mandatory_update")) && ((!p2.equals("app_first_start_check")) && ((!p2.equals("discord_check")) && ((!p2.equals("twitter_check")) && ((!p2.equals("app_start_count")) && ((!p2.equals("autoembed_url")) && ((!p2.equals("adult_z_url")) && ((!p2.equals("iptv_url")) && ((!p2.equals("mouse_style")) && ((!p2.equals("mouse_toggle_mode")) && ((!p2.equals("player_index")) && ((!p2.equals("first_open_channel")) && ((!p2.equals("MovieRulzHindi_url")) && ((!p2.equals("live_tv_main_active")) && ((!p2.equals("RD_CLEANED")) && ((!p2.startsWith("hint_")) && ((!p2.startsWith("has_seen_")) && ((!p2.equals("force_sync_overwrite")) && (!p2.equals("data_type10"))))))))))))))))))))))))))))))))))))))))) {
                e5.r.markLocalChanged();
            }
            return;
        }
    }
}
