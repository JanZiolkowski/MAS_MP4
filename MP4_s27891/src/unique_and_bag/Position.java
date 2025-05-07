package unique_and_bag;

import java.time.LocalDateTime;

/**
 * This is an attribute class,and this is a part of the implementation of the association with attribute with history constraint. The business case of that can be explained as:
 * We want to know in our programme, when player was part of which Guild (when start and end date) and also with that what positioned he had at this time.
 * The most important part, end date time defines whether Player has a position (thus membership) in guild. If there is such a position, then we cannot add another position for this player!
 */
public class Position {

    private String name;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Player player;
    private Guild guild;

    public void setName(String name) {
        if (name == null){
            throw new NullPointerException("Position name cannot be nullable!");
        } else if (name.isBlank()) {
            throw new IllegalArgumentException("Position name cannot be blank!");}

        this.name = name;
    }

    /**
     * Start date will be initialized normally, however it can't be in the future and later than end date (if end date exists)!
     * However, for correcting the start date we enable for setting however we like start date to past and present!
     * @param startDate - parameter describing start date, which cannot be nullable!
     */
    public void setStartDate(LocalDateTime startDate) {
        if(startDate == null){
            throw new NullPointerException("We cannot set startDate to null!");
        }
        if(startDate.isAfter(LocalDateTime.now()))
            throw new IllegalArgumentException("The start date of the player position can't be in the future!");
        //When we have a history record,which has an end date, then we permiss only startDates, which are before and do not have the samme values as the end dates!
        if(this.endDate!=null && !this.endDate.isAfter(startDate)){
            throw new IllegalArgumentException("The start date cannot be later or equal the end date!");
        }
        this.startDate = startDate;
    }

    /**
     * Setter for end date, which is important for history as both current positions of the Guild Members.
     * @param endDate
     */
    public void setEndDate(LocalDateTime endDate) {
        //WE DONT HAVE A CHECK FOR NULL,BECAUSE NULL REFERENCE TO END DATE MEANS THE POSITION IS CURRENT!
        if(endDate.isAfter(startDate)){ //We need to check, whether end date which we want to set is after start date!
            this.endDate = endDate;
        }else{
            throw new IllegalArgumentException("We cannot set an end date before the start date!");
        }
    }

    /**
     * Checks if it is current position of player based on the end date. If the end date is null then yes. However, if it is LocalDateTime object with value set, it is history object.
     * This check is important for enabling to create new connections between Player and Guild.
     * @return
     */
    public boolean isCurrentPositionOfPlayer(){
        return endDate==null;
    }



}
