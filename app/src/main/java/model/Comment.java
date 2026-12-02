package model;

import java.time.LocalDateTime;
import java.util.UUID;

import exceptions.TextExceptions;

import java.time.format.DateTimeFormatter;

public class Comment {
    private final String id;
private final String text;
private final String timestamp;


public Comment(String text) throws TextExceptions {
    this(UUID.randomUUID().toString(), text, LocalDateTime.now().format(FORMATTER));
}
public Comment(String id, String text, String timestamp) throws Exception {
    Post.textRules(text);
    this.id = id;
    this.text = text;
    this.timestamp = timestamp;
}

@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Comment)) return false;
    return id.equals(((Comment) o).id);
}
@Override
public int hashCode() { return id.hashCode(); }

}
