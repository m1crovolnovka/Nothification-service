package denchik.notification.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Mail {
    private String[] to;
    private String activity;
    private String username;
    private String password;
    private String email;
}
