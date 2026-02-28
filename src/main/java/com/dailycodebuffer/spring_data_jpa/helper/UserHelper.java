package com.dailycodebuffer.spring_data_jpa.helper;

import java.util.UUID;

public class UserHelper {
    public static UUID preseUUID(String userId){
        return UUID.randomUUID();
    }
}
