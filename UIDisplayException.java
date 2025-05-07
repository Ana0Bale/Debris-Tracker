package cs3331System;

import java.io.IOException;

public class UIDisplayException extends IOException{
    public UIDisplayException(String alert){
        super(alert);
    }
}