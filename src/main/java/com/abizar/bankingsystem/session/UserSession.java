package com.abizar.bankingsystem.session;

import com.abizar.bankingsystem.entities.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
public class UserSession {
    private User currentUser;

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public void login(User user) {
        this.currentUser = user;
    }

    public void logout(){
        this.currentUser = null;
    }

    public String getMiddleInitial() {
        if(this.currentUser == null || currentUser.getMiddleName() == null || currentUser.getMiddleName().isEmpty()){
            return "";
        }
        return String.valueOf(currentUser.getMiddleName().charAt(0));
    }
}
