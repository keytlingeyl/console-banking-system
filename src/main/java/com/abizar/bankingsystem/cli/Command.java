package com.abizar.bankingsystem.cli;

import com.abizar.bankingsystem.session.UserSession;

public interface Command {
    void execute(UserSession userSession);
}
