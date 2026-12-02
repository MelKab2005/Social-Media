package viewModel;

import exceptions.TextExceptions;
import model.Post;

public class PostManager {
    private Post post;

    public void creatPost(String text)throws TextExceptions{
        if(post != null){
            throw new TextExceptions("You Post already exist");
        }
    }
}
