/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package useradministration;

/**
 *
 * @author User
 */
public class Movie {
    private String title;
    private String time;


    public Movie(String title, String time) {
        this.title = title;
        this.time = time;
      
    }

    public String getTitle() {
        return title;
    }

    public String getTime() {
        return time;
    }
    
}

