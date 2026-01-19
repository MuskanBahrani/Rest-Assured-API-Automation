package model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Person {

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
    @JsonProperty
    public int id;

    @JsonProperty
    public int userId;

    @JsonProperty
    public String title;

    @JsonProperty
    public String body;


}
