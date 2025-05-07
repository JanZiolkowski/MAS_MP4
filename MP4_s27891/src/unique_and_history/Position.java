package unique_and_history;

import javax.management.relation.RoleInfoNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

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

    /**
     * Because of history constraint, I will enable to create only current positions and then by invoking setter, making them past positions.
     * Important part is that we only enable to create Position for a member which doesn't have a current position and the start date of current position has to be later than current!//TODO:MAYBE ORDER CONSTRAINT?
     * @param name
     * @param startDate
     */
    private Position(String name, LocalDateTime startDate,Player player,Guild guild) {
        this.startDate=startDate;
        this.name=name;
        this.player=player;
        this.guild=guild;
    }

    /**
     *Static method for creating an association class, where if position is created it returns an object.
     */
    public static Position CreatePosition(String name, LocalDateTime startDate, Player player , Guild guild){
        if(name==null || startDate == null || player == null || guild == null){
            throw new NullPointerException("Neither name, startDate, player nor guild can be nullable variables!");
        }
        //(Value validation)if statement for name content
        if (name.isBlank()) {
            throw new IllegalArgumentException("Position name cannot be blank!");}
        //(Value validation)if statements for start date without check including end date (it is null!)
        if(startDate.isAfter(LocalDateTime.now()))
            throw new IllegalArgumentException("The start date of the player position can't be in the future!");
        //(Validation of state of other positions and current proposed start date with those other positions)
        CheckStartDateInRelationToPlayerForCreationOfPlayer(startDate,player);

        Position validPosition = new Position(name,startDate,player,guild);
        //Linking mechanism (reflexiveness)
        player.linkPlayerToPosition(validPosition);
        guild.linkGuildToPosition(validPosition);
        return validPosition;
    }

    /**
     * This static method is only used in class method CreatePosition in which we create instance of Position. This method just holds proper checks and logic for checking the relation of
     * our input startDate of new object to current Positions in player (if they are present and already finished, because if there is position without end date we throw an exception that there is current position!)
     * @param startDate
     * @param player
     */
    private static void CheckStartDateInRelationToPlayerForCreationOfPlayer(LocalDateTime startDate,Player player){
        //Check if the player has some positions at all
        if(!player.getPositionsInGuildsWithHistory().isEmpty()){
            //(Player Relation to Position Validation)If player has current position, we throw an exception
            if(player.hasCurrentPosition()){
                throw new RuntimeException("The player has a current position which does not have end date!\n First using setter give end date and after that create new Position!");
            }else{
                //(Value validation with current history positions) We have to check, whether all endDates are before the startDate of new Position!
                List<Position> listOfPositionsForPlayer = player.getPositionsInGuildsWithHistory();
                for (Position position : listOfPositionsForPlayer){
                    if(!position.getEndDate().isBefore(startDate)){
                        throw new IllegalArgumentException("The startDate attribute of the new position must be after all of the end dates!\nWe can't create new Position, which has startDate before or at exactly the same time as the last endDate of position!");
                    }
                }
            }
        }
    }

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
        if(this.endDate!=null){
            //Not Current Position - History
            if(!this.endDate.isAfter(startDate))
                throw new IllegalArgumentException("The start date cannot be later or equal the end date!");
            //We then need to check only if startDate is later than all positions which has date earlier than our end date
            List<Position> positions = player.getPositionsInGuildsWithHistory();
            if(positions.size()>2){
            Optional<LocalDateTime> closestEndBeforeThisEnd = positions.stream().filter(x -> x != this && x.getEndDate()!=null && x.getEndDate().isBefore(this.endDate)).map(Position::getEndDate).max(LocalDateTime::compareTo);

            if (closestEndBeforeThisEnd.isPresent() && !startDate.isAfter(closestEndBeforeThisEnd.get())) {
                throw new IllegalArgumentException("The new start date must be after the closest earlier end date: " + closestEndBeforeThisEnd.get());
            }
            }
        }else{
            //Current Position
            List<Position> positions = player.getPositionsInGuildsWithHistory();
            if(positions.size()>2){
            //Each already existing end date is before start date
            if (positions.stream().filter(x -> x != this).anyMatch(x -> x.getEndDate().isBefore(startDate))) {
                throw new IllegalArgumentException("The start date of the current object cannot be earlier than all end dates of Position objects");
            }
        }
        }
        //todo:Validation in relation to other positions! (we exclude our position


        this.startDate = startDate;
    }

    /**
     * Setter for end date, which is important for history as both current positions of the Guild Members.
     * @param newEndDate
     */
    public void setEndDate(LocalDateTime newEndDate) {
        //WE DONT HAVE A CHECK FOR NULL,BECAUSE NULL REFERENCE TO END DATE MEANS THE POSITION IS CURRENT!
        if(newEndDate.isAfter(startDate)){ //We need to check, whether end date which we want to set is after start date!
            boolean ifTheEndDateExceedsAtLeastOneStartDateOfNextPositions = player.getPositionsInGuildsWithHistory().stream().filter( x -> x.getStartDate().isAfter(this.startDate)).anyMatch(x -> !newEndDate.isBefore(x.getStartDate()));
            if(ifTheEndDateExceedsAtLeastOneStartDateOfNextPositions){
                throw new RuntimeException("We can't set a end date that is overlapping with other positions. Value causing error: "+newEndDate);
            }
            this.endDate = newEndDate;
        }else{
            throw new IllegalArgumentException("We cannot set an end date before the start date!");
        }
    }
    //Dereference:
    public void deletePosition(){
        if(player!=null && player.getPositionsInGuildsWithHistory().contains(this)){
            player.dereferencePosition(this);
        }
        if(guild!=null && guild.getPositionsWithHistory().contains(this)){
            guild.dereferencePosition(this);
        }

        if(player!=null && guild != null){
            this.player=null;
            this.guild=null;
            this.name=null;
            this.startDate=null;
            this.endDate=null;

        }
    }
    //Getters:
    public String getName() {
        return name;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public Player getPlayer() {
        return player;
    }

    public Guild getGuild() {
        return guild;
    }

    /**
     * Checks if it is current position of player based on the end date. If the end date is null then yes. However, if it is LocalDateTime object with value set, it is history object.
     * This check is important for enabling to create new connections between Player and Guild.
     * @return
     */
    public boolean isCurrentPositionOfPlayer(){
        return endDate==null;
    }

    @Override
    public String toString() {
        if(player==null || guild==null){
            return "Removed!";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        String stringRep = "Position{" +
                "name='" + name + '\'' +
                ", startDate=" + startDate.format(formatter);
        if(endDate!=null){
            stringRep+=", endDate=" + endDate.format(formatter);
        }
        stringRep+=", player=" + player.getName() +
                ", guild=" + guild.getName() +
                '}';
        return stringRep;


    }
}
