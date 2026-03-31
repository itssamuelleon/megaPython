package main;

import java.io.Serializable;

/**
 *
 * @author itssa
 */
class TabData implements Serializable {

    String title;
    String content;
    boolean modified;
    String filepath;

    public TabData(String title, String content, boolean modified, String filepath) {
        this.title = title;
        this.content = content;
        this.modified = modified;
        this.filepath = filepath;
    }
}
