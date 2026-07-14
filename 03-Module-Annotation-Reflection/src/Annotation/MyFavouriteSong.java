package Annotation;

import java.util.Arrays;

@Song(songName = "PANGRAMIST",
        songAuthor = {"horoscope", "LuzeriA", "trapman", "DETRO", "LisicA"},
        songNumber = 1,
        songTime = 154
)

public class MyFavouriteSong {
    public static void main(String[] args) {
        //获取歌单
        Class<MyFavouriteSong> mfs = MyFavouriteSong.class;
        //获取指定注解
        //boolean result = mfs.isAnnotationPresent(Song.class);
        boolean result = MyFavouriteSong.class.isAnnotationPresent(Song.class);
        if (result) {
            Song song = MyFavouriteSong.class.getAnnotation(Song.class);
            System.out.println(song.songName());
            System.out.println(Arrays.toString(song.songAuthor()));
            System.out.println(song.songNumber());
            System.out.println(song.songTime());
        }
    }
}
