package iter1.uber.blind;

import java.util.HashSet;
import java.util.Set;

//https://leetcode.com/problems/rotting-oranges/
public class Ex12 {
    record Point(int x, int y){};

    public int orangesRotting(int[][] grid) {
        Set<Point> rotten = new HashSet();
        Set<Point> fresh = new HashSet();

        for(int i = 0; i< grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    fresh.add(new Point(i, j));
                } else if(grid[i][j] == 2){
                    rotten.add(new Point(i, j));
                }
            }
        }

        if(fresh.isEmpty()){
            return 0;
        }
        if(rotten.isEmpty()){
            return -1;
        }



        boolean spreaded = true;
        int timer = 0;
        while(!fresh.isEmpty() && spreaded){
            spreaded = false;
            Set<Point> newRotten = new HashSet<>();

            for(Point r: rotten){
                spreaded = spreaded | spread(new Point(r.x-1, r.y), fresh, newRotten, grid) |
                        spread(new Point(r.x+1, r.y), fresh, newRotten, grid) |
                        spread(new Point(r.x, r.y+1), fresh, newRotten, grid) |
                        spread(new Point(r.x, r.y-1), fresh, newRotten, grid) ;
            }

            rotten = newRotten;

            timer++;
        }

        if(fresh.isEmpty()){
            return timer;
        } else {
            return -1;
        }

    }

    boolean spread(Point r, Set<Point> fresh, Set<Point> newRotten, int[][] grid){
        if(r.x < 0 || r.x >= grid.length || r.y < 0 || r.y >= grid[0].length || !fresh.contains(r)){
            return false;
        }

        fresh.remove(r);
        newRotten.add(r);
        return true;
    }
}
