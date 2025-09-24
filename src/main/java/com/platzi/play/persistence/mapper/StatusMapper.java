package com.platzi.play.persistence.mapper;

import org.mapstruct.Named;

/**
 * StatusMapper
 *
 * @author user
 * @version 1.0
 */
public class StatusMapper
{
    @Named("statusToBoolean")
    public static Boolean statusToBoolean(String status){
        return status.equalsIgnoreCase("D");
    }

    @Named("booleanToStatus")
    public static String booleanToStatus(Boolean status)
    {
        if(status){
            return "D";
        } else {
            return "N";
        }
    }
}
