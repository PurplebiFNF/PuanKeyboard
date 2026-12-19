package com.liskovsoft.leankeyboard.fragments.settings;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.leanback.widget.GuidedAction;
import androidx.leanback.widget.GuidanceStylist.Guidance;
import com.liskovsoft.leankeyboard.utils.LeanKeyPreferences;
import com.liskovsoft.leankeykeyboard.R;

public class TypingModeFragment extends BaseSettingsFragment {
    private LeanKeyPreferences mPrefs;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);

        mPrefs = LeanKeyPreferences.instance(context);
        addCheckedAction(R.string.typing_mode_abc, R.string.typing_mode_at_least_one,
                mPrefs::isTypingModeAbcEnabled, mPrefs::setTypingModeAbcEnabled);
        addCheckedAction(R.string.typing_mode_symbols, mPrefs::isTypingModeSymbolsEnabled,
                mPrefs::setTypingModeSymbolsEnabled);
        addCheckedAction(R.string.typing_mode_emoji, mPrefs::isTypingModeEmojiEnabled,
                mPrefs::setTypingModeEmojiEnabled);
    }

    @NonNull
    @Override
    public Guidance onCreateGuidance(Bundle savedInstanceState) {
        Drawable icon = ContextCompat.getDrawable(getActivity(), R.drawable.ic_launcher);
        return new Guidance(
                getString(R.string.typing_mode),
                getString(R.string.typing_mode_desc),
                "",
                icon
        );
    }

    @Override
    public void onGuidedActionClicked(GuidedAction action) {
        super.onGuidedActionClicked(action);

        if (!mPrefs.isTypingModeAbcEnabled()
                && !mPrefs.isTypingModeSymbolsEnabled()
                && !mPrefs.isTypingModeEmojiEnabled()) {
            if (action.getId() == 1) {
                mPrefs.setTypingModeSymbolsEnabled(true);
            } else if (action.getId() == 2) {
                mPrefs.setTypingModeEmojiEnabled(true);
            } else {
                mPrefs.setTypingModeAbcEnabled(true);
            }
            action.setChecked(true);
        }
    }
}
