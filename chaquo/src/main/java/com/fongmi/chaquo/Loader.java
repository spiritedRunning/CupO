package com.fongmi.chaquo;

import com.github.catvod.crawler.SpiderNull;

public class Loader {

    public Loader() {
    }

    public com.github.catvod.crawler.Spider spider(String api) {
        return new SpiderNull();
    }
}
