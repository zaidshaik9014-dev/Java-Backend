package com.zaid.payment;

import java.util.List;

public class UserService {
    private List<String> usernames;

    // public UserService(List<String> usernames) {
    //     this.usernames = usernames;
    // }

    // public List<String> getUsernames() {
    //     return usernames;
    // }

    public UserService() {
        System.out.println("User Service Created");
    }

    public void init() {
        System.out.println("Post constructor phase");
    }

    public void cleanup() {
        System.out.println("Pre Destroy phase");
    }
}
