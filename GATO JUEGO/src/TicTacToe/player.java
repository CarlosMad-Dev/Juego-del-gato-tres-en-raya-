/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package TicTacToe;

public class player {
    
    String nickName;
    char figura;
    
    public player(){
        this.nickName = "Nickname 0";
        this.figura = 'X';
    }
    
    public player(String nick, char fig){
        this.nickName = nick;
        this.figura = fig;
    }
    
    public String getNick(){
        return nickName;
    }
    
    public char getFig(){
        return figura;
    }
    
    public void setNick(String nick){
        this.nickName = nick;
    }
    
    public void setFig(char fig){
        this.figura = fig;
    }   
}
