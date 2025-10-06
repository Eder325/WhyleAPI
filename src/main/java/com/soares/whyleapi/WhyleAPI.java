package com.soares.whyleapi;

import com.soares.whyleapi.whyletags.WhyleTags;

public class WhyleAPI {

    private static WhyleTags instance;

    public static WhyleTags getTagsAPI() {
        if (instance == null) {
            throw new RuntimeException();
        }
        return instance;
    }

    public static void set(WhyleTags tagsAPI) {
        instance = tagsAPI;
    }
}
