package Annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Song {
    String songName();

    String[] songAuthor();

    int songTime();

    int songNumber() default 5;
}

