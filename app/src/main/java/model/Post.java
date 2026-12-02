package model;
//import java.util.ArrayList;

import exceptions.TextExceptions;

public class Post {
    private String text;
    private int likes;
    private String publishId;
    //private ArrayList<Comment> comments = new ArrayList<>();

public Post(String text, int likes, String publishId) throws TextExceptions{
    textRules(text);
    this.text = text;
    this.likes = 0;
    this.publishId = publishId;
}

public static void textRules(String text) throws TextExceptions{
     if(text.isEmpty() || text == null){
        throw new TextExceptions("Error, the space is not allowed to be empty. ");
    }
    if(text.length() > 280){
       throw new TextExceptions("Error, your text is to0m long");
    }
}

public String getText(){
    return text;
}

public int getLikes(){
    return likes;
}

public String getPublishId(){
    return publishId;
}

public void setPublishId(String publishId){
    this.publishId = publishId;
}

public void editText(String newText)throws TextExceptions{
    textRules(newText);
    this.text = newText;
} 

}
